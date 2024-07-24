package PackageStudium.ArtifactStudium.Controllers.courses;

import PackageStudium.ArtifactStudium.DataTransferObject.PendingCourseResponse;
import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Models.PendingCourses_Model;
import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Models.Student_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Curriculum_Services;
import PackageStudium.ArtifactStudium.Services.PendingCourses_Services;
import PackageStudium.ArtifactStudium.Services.Student_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Objects;
import java.util.Collections;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/cursos_pendientes")
public class PendingCourses_Controller {

    private static final Logger logger = LoggerFactory.getLogger(PendingCourses_Controller.class);

    @Autowired
    private PendingCourses_Services pendingCoursesServices;

    @Autowired
    private Student_Services studentServices;

    @Autowired
    private Curriculum_Services curriculumServices;

    @GetMapping("/estudiante/{id}")
    public ResponseEntity<List<PendingCourseResponse>> getPendingCoursesByStudentId(@PathVariable Long id) {
        List<PendingCourses_Model> pendingCourses = pendingCoursesServices.findByIdEstudiante(id);
        List<PendingCourseResponse> responses = pendingCourses.stream()
                .map(this::mapToPendingCourseResponse)
                .filter(Objects::nonNull) // Filtra los resultados no nulos
                .collect(Collectors.toList());

        if (!responses.isEmpty()) {
            return ResponseEntity.ok(responses);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }

    private PendingCourseResponse mapToPendingCourseResponse(PendingCourses_Model pendingCourse) {
        try {
            Long idPendingCourse = pendingCourse.getId();
            Long codigoCurso = pendingCourse.getIdCurso(); // Asumiendo que tienes el código del curso en PendingCourses_Model

            List<Curriculum_Model> curriculums = curriculumServices.findByCodigoCurso((codigoCurso));
            if (curriculums.isEmpty()) {
                logger.warn("No se encontró curriculum con código: " + codigoCurso);
                return null; // Retorna null si no se encuentra el curriculum
            }
            Curriculum_Model curriculum = curriculums.get(0); // Suponiendo que hay al menos un curriculum

            Long idStudent = pendingCourse.getIdEstudiante();
            Optional<Student_Model> optionalStudent = studentServices.findById(idStudent);
            Student_Model student = optionalStudent.orElseThrow(() -> new RuntimeException("No se encontró estudiante con id: " + idStudent));

            PendingCourseResponse response = new PendingCourseResponse();
            response.setIdCursoPendiente(idPendingCourse);
            response.setCursos(Optional.of(curriculum));
            response.setEstudiante(Optional.of(student));

            return response;
        } catch (Exception e) {
            logger.error("Error al mapear curso pendiente con ID: " + pendingCourse.getId(), e);
            return null; // Maneja errores devolviendo null
        }
    }



    @GetMapping
    public ResponseEntity<List<PendingCourses_Model>> getAllPendingCourses() {
        List<PendingCourses_Model> pendingCourses = pendingCoursesServices.findAll();
        logger.info("Cursos pendientes encontrados: {}", pendingCourses); // Loguea los cursos pendientes encontrados
        return ResponseEntity.ok(pendingCourses);
    }

    @PostMapping
    public ResponseEntity<List<Response<PendingCourses_Model>>> savePendingCourses(@RequestBody List<PendingCourses_Model> pendingCourses) {
        try {
            List<PendingCourses_Model> savedPendingCourses = new ArrayList<>();

            // Guardar cada curso pendiente y añadirlo a la lista de cursos guardados
            for (PendingCourses_Model pendingCourse : pendingCourses) {
                PendingCourses_Model savedPendingCourse = pendingCoursesServices.save(pendingCourse);
                savedPendingCourses.add(savedPendingCourse);
            }

            // Crear respuestas para cada curso pendiente guardado
            List<Response<PendingCourses_Model>> responses = new ArrayList<>();
            for (PendingCourses_Model savedPendingCourse : savedPendingCourses) {
                Response<PendingCourses_Model> response = new Response<>("200", "Curso pendiente creado satisfactoriamente", savedPendingCourse, "PENDING_COURSE_INSERT_OK");
                responses.add(response);
            }

            // Retornar la lista de respuestas con los cursos pendientes guardados correctamente
            return ResponseEntity.created(new URI("/cursos_pendientes")).body(responses);

        } catch (DataIntegrityViolationException e) {
            // Manejar excepciones de integridad de datos
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonList(new Response<>("400", "Error al crear curso pendiente: " + e.getMessage(), null, "PENDING_COURSE_INSERT_ERROR")));
        } catch (Exception e) {
            // Manejar otras excepciones generales
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonList(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR")));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deletePendingCourse(@PathVariable Long id) {
        try {
            Optional<PendingCourses_Model> pendingCourse = pendingCoursesServices.findById(id);
            if (pendingCourse.isPresent()) {
                pendingCoursesServices.deleteById(id);
                Response<Void> response = new Response<>("200", "Curso pendiente eliminado satisfactoriamente", null, "PENDING_COURSE_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "Curso pendiente no encontrado", null, "PENDING_COURSE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<PendingCourses_Model>> updatePendingCourse(@PathVariable Long id, @RequestBody PendingCourses_Model newPendingCourse) {
        if (id == null) {
            Response<PendingCourses_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<PendingCourses_Model> optionalPendingCourse = pendingCoursesServices.findById(id);

        if (optionalPendingCourse.isPresent()) {
            PendingCourses_Model existingPendingCourse = optionalPendingCourse.get();
            existingPendingCourse.setIdCurso(newPendingCourse.getIdCurso());
            // Actualiza otros campos según sea necesario

            PendingCourses_Model updatedPendingCourse = pendingCoursesServices.save(existingPendingCourse);
            Response<PendingCourses_Model> response = new Response<>("200", "Curso pendiente actualizado satisfactoriamente", updatedPendingCourse, "PENDING_COURSE_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            Response<PendingCourses_Model> response = new Response<>("404", "Curso pendiente no encontrado con ID: " + id, null, "PENDING_COURSE_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Response<Void>> deleteAllPendingCourses() {
        pendingCoursesServices.deleteAll();
        Response<Void> response = new Response<>("200", "Cursos pendientes borrados satisfactoriamente", null, "PENDING_COURSES_DELETE_OK");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<PendingCourses_Model>> findPendingCourseById(@PathVariable Long id) {
        try {
            Optional<PendingCourses_Model> pendingCourseOptional = pendingCoursesServices.findById(id);
            if (pendingCourseOptional.isPresent()) {
                PendingCourses_Model pendingCourse = pendingCourseOptional.get();
                Response<PendingCourses_Model> response = new Response<>("200", "Curso pendiente encontrado", pendingCourse, "PENDING_COURSE_FOUND");
                return ResponseEntity.ok(response);
            } else {
                Response<PendingCourses_Model> response = new Response<>("404", "Curso pendiente no encontrado con ID: " + id, null, "PENDING_COURSE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<PendingCourses_Model> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
