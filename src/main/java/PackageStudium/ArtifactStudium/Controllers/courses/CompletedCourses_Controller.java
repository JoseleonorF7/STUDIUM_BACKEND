package PackageStudium.ArtifactStudium.Controllers.courses;

import PackageStudium.ArtifactStudium.DataTransferObject.CompletedCourseResponse;
import PackageStudium.ArtifactStudium.Models.*;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.*;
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
@RequestMapping("/cursos_completados")
public class CompletedCourses_Controller {

    private static final Logger logger = LoggerFactory.getLogger(CompletedCourses_Controller.class);

    @Autowired
    private PendingCourses_Services pendingCoursesServices;

    @Autowired
    private CompletedCourses_Services completedCoursesServices;

    @Autowired
    private Curriculum_Services curriculumServices;

    @Autowired
    private Schedule_Services scheduleServices;

    @Autowired
    private Student_Services studentServices;

    @PostMapping("/bulk")
    public ResponseEntity<Response<List<CompletedCourses_Model>>> saveCompletedCourses(@RequestBody List<CompletedCourses_Model> completedCourseRequests) {
        try {
            List<CompletedCourses_Model> savedCompletedCourses = new ArrayList<>();

            for (CompletedCourses_Model completedCourseRequest : completedCourseRequests) {
                CompletedCourses_Model completedCourse = new CompletedCourses_Model();
                completedCourse.setIdHorario(completedCourseRequest.getIdHorario());
                completedCourse.setIdEstudiante(completedCourseRequest.getIdEstudiante());
                completedCourse.setFechaFinalizacion(completedCourseRequest.getFechaFinalizacion());
                completedCourse.setCalificacion1(completedCourseRequest.getCalificacion1());
                completedCourse.setCalificacion2(completedCourseRequest.getCalificacion2());
                completedCourse.setCalificacion3(completedCourseRequest.getCalificacion3());
                completedCourse.setPromedio(completedCourseRequest.getPromedio());

                CompletedCourses_Model savedCompletedCourse = completedCoursesServices.save(completedCourse);
                savedCompletedCourses.add(savedCompletedCourse);
            }

            // Actualizar cursos pendientes después de guardar los completados
            updatePendingCoursesAfterCompletion(completedCourseRequests);

            Response<List<CompletedCourses_Model>> response = new Response<>("200", "Cursos finalizados creados satisfactoriamente", savedCompletedCourses, "COMPLETED_COURSES_INSERT_OK");
            return ResponseEntity.created(new URI("/cursos_finalizados/bulk")).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al crear los cursos finalizados: " + e.getMessage(), null, "COMPLETED_COURSES_INSERT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }

    private void updatePendingCoursesAfterCompletion(List<CompletedCourses_Model> completedCourses) {
        for (CompletedCourses_Model completedCourse : completedCourses) {
            Long studentId = completedCourse.getIdEstudiante();
            List<CompletedCourses_Model> completedCoursesByStudent = completedCoursesServices.findByIdEstudiante(studentId);

            // Filtrar los cursos pendientes que ya no están completados
            List<PendingCourses_Model> pendingCourses = pendingCoursesServices.getPendingCoursesByStudentId(studentId);
            List<Long> completedCourseIds = completedCoursesByStudent.stream()
                    .map(CompletedCourses_Model::getIdHorario)
                    .collect(Collectors.toList());

            pendingCourses.removeIf(pendingCourse -> completedCourseIds.contains(pendingCourse.getId()));

            // Guardar los cursos pendientes actualizados
            pendingCoursesServices.saveAll(pendingCourses);
        }
    }


    @GetMapping("estudiante/{id}")
    public ResponseEntity<List<CompletedCourseResponse>> getCompletedCourseById(@PathVariable Long id) {
        List<CompletedCourses_Model> completedCourses = completedCoursesServices.findByIdEstudiante(id);
        if (!completedCourses.isEmpty()) {
            List<CompletedCourseResponse> responses = completedCourses.stream()
                    .map(this::mapToCompletedCourseResponse)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(responses);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }
    @GetMapping
    public ResponseEntity<List<CompletedCourseResponse>> getAllCompletedCourses() {
        List<CompletedCourses_Model> completedCourses = completedCoursesServices.findAll();
        if (!completedCourses.isEmpty()) {
            List<CompletedCourseResponse> responses = completedCourses.stream()
                    .map(this::mapToCompletedCourseResponse)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(responses);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }

    private CompletedCourseResponse mapToCompletedCourseResponse(CompletedCourses_Model completedCourse) {
        long idCursoCompletado = completedCourse.getId();
        long idHorario = completedCourse.getIdHorario();
        Optional<Schedule_Model> horario = scheduleServices.findById(idHorario);

        long idEstudiante = completedCourse.getIdEstudiante();
        Optional<Student_Model> estudiante = studentServices.findById(idEstudiante);

        String periodo = "N/A";
        try {
            if (horario.isPresent()) {
                periodo = horario.get().getPeriodo();
            }

            logger.info("Curso completado mapeado exitosamente - Curso ID: {}, Estudiante ID: {}, Período: {}", idCursoCompletado, idEstudiante, periodo);
        } catch (Exception e) {
            logger.error("Error al mapear el curso completado con ID: {} - {}", idCursoCompletado, e.getMessage());
        }

        return new CompletedCourseResponse(
                completedCourse.getCalificacion1(),
                completedCourse.getCalificacion2(),
                completedCourse.getCalificacion3(),
                estudiante,
                completedCourse.getFechaFinalizacion(),
                horario,
                completedCourse.getId(),
                completedCourse.getPromedio()
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteCompletedCourse(@PathVariable Long id) {
        try {
            Optional<CompletedCourses_Model> completedCourse = completedCoursesServices.findById(id);
            if (completedCourse.isPresent()) {
                completedCoursesServices.deleteById(id);
                Response<Void> response = new Response<>("200", "Curso finalizado eliminado satisfactoriamente", null, "COMPLETED_COURSE_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "El curso finalizado no fue encontrado", null, "COMPLETED_COURSE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<CompletedCourses_Model>> updateCompletedCourse(@PathVariable Long id, @RequestBody CompletedCourses_Model newCompletedCourse) {
        if (id == null) {
            Response<CompletedCourses_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<CompletedCourses_Model> optionalCompletedCourse = completedCoursesServices.findById(id);

        if (optionalCompletedCourse.isPresent()) {
            CompletedCourses_Model existingCompletedCourse = optionalCompletedCourse.get();
            existingCompletedCourse.setFechaFinalizacion(newCompletedCourse.getFechaFinalizacion());
            existingCompletedCourse.setCalificacion1(newCompletedCourse.getCalificacion1());
            existingCompletedCourse.setCalificacion2(newCompletedCourse.getCalificacion2());
            existingCompletedCourse.setCalificacion3(newCompletedCourse.getCalificacion3());
            existingCompletedCourse.setPromedio(newCompletedCourse.getPromedio());

            CompletedCourses_Model updatedCompletedCourse = completedCoursesServices.save(existingCompletedCourse);
            Response<CompletedCourses_Model> response = new Response<>("200", "Curso finalizado actualizado satisfactoriamente", updatedCompletedCourse, "COMPLETED_COURSE_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            Response<CompletedCourses_Model> response = new Response<>("404", "Curso finalizado no encontrado con ID: " + id, null, "COMPLETED_COURSE_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Response<List<CompletedCourses_Model>>> deleteAllCompletedCourses() {
        completedCoursesServices.deleteAll();
        Response<List<CompletedCourses_Model>> response = new Response<>("200", "Cursos finalizados borrados satisfactoriamente", null, "COMPLETED_COURSES_DELETE_OK");
        return ResponseEntity.ok(response);
    }
}
