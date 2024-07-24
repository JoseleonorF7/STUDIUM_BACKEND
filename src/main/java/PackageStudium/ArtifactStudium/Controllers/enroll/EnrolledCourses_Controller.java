package PackageStudium.ArtifactStudium.Controllers.enroll;

import PackageStudium.ArtifactStudium.DataTransferObject.EnrolledCourseResponse;
import PackageStudium.ArtifactStudium.Models.EnrolledCourses_Model;
import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Models.Student_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Enrolled_Services;
import PackageStudium.ArtifactStudium.Services.Schedule_Services;
import PackageStudium.ArtifactStudium.Services.Student_Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

@RestController
@RequestMapping("/cursos_matriculados")
public class EnrolledCourses_Controller {

    @Autowired
    private Enrolled_Services enrolledServices;

    @Autowired
    private Schedule_Services scheduleServices;

    @Autowired
    private Student_Services studentServices;

    private static final Logger logger = LoggerFactory.getLogger(EnrolledCourses_Controller.class);

    @PostMapping
    public ResponseEntity<Response<List<EnrolledCourses_Model>>> saveEnrollStudents(@RequestBody List<EnrolledCourses_Model> enrolledModels) {
        try {
            List<EnrolledCourses_Model> savedEnrollments = new ArrayList<>();
            for (EnrolledCourses_Model enrolledModel : enrolledModels) {
                EnrolledCourses_Model savedEnrollment = enrolledServices.save(enrolledModel);
                savedEnrollments.add(savedEnrollment);
            }

            Response<List<EnrolledCourses_Model>> response = new Response<>("200", "Estudiantes matriculados correctamente", savedEnrollments, "ENROLLMENT_SUCCESS");
            return ResponseEntity.created(new URI("/enrollments")).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al matricular estudiantes: " + e.getMessage(), null, "ENROLLMENT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<EnrolledCourseResponse>> getEnrollmentById(@PathVariable Long id) {
        List<EnrolledCourses_Model> enrolledModels = enrolledServices.findByIdEstudiante(id);
        if (!enrolledModels.isEmpty()) {
            List<EnrolledCourseResponse> responses = enrolledModels.stream()
                    .map(this::mapToEnrolledCourseResponse)
                    .filter(Objects::nonNull) // Filtrar nulos si mapToEnrolledCourseResponse retorna null
                    .collect(Collectors.toList());

            return ResponseEntity.ok(responses);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }

    private EnrolledCourseResponse mapToEnrolledCourseResponse(EnrolledCourses_Model enrolledCourse) {
        try {
            long idMatricula = enrolledCourse.getId();
            long idHorario = enrolledCourse.getIdHorario();
            Optional<Schedule_Model> schedule = scheduleServices.findById(idHorario);

            long idEstudiante = enrolledCourse.getIdEstudiante();
            Optional<Student_Model> student = studentServices.findById(idEstudiante);

            if (schedule.isPresent()) {
                EnrolledCourseResponse response = new EnrolledCourseResponse();
                response.setIdMatricula(idMatricula);
                response.setEstudiante(student);
                response.setHorario(schedule);

                return response;
            } else {
                return null;
            }
        } catch (Exception e) {
            // Manejar el error según sea necesario
            return null;
        }
    }




    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteEnrollment(@PathVariable Long id) {
        try {
            Optional<EnrolledCourses_Model> enrolledModel = enrolledServices.findById(id);
            if (enrolledModel.isPresent()) {
                enrolledServices.deleteById(id);
                Response<Void> response = new Response<>("200", "Matrícula eliminada satisfactoriamente", null, "ENROLLMENT_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "Matrícula no encontrada con ID: " + id, null, "ENROLLMENT_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/Ñ")
    public ResponseEntity<List<EnrolledCourses_Model>> getAllEnrollments() {
        List<EnrolledCourses_Model> enrollments = enrolledServices.findAll();
        return ResponseEntity.ok(enrollments);
    }
}
