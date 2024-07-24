package PackageStudium.ArtifactStudium.Controllers.inicio;

import PackageStudium.ArtifactStudium.Models.Student_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Student_Services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudiante")
public class Student_Controller {

    private static final Logger logger = LoggerFactory.getLogger(Student_Controller.class);

    @Autowired
    private Student_Services studentService;

    @GetMapping
    public ResponseEntity<Response<List<Student_Model>>> getAllEstudiantes() {
        List<Student_Model> estudiantes = studentService.findAll();
        Response<List<Student_Model>> response = new Response<>("200", "Estudiantes obtenidos satisfactoriamente", estudiantes, "ESTUDIANTES_GET_OK");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Response<Student_Model>> getEstudianteByUsuarioId(@PathVariable Long usuarioId) {
        try {
            Optional<Student_Model> estudiante = studentService.findByUsuarioId(usuarioId);

            if (estudiante.isPresent()) {
                Response<Student_Model> response = new Response<>("200", "Estudiante obtenido satisfactoriamente", estudiante.get(), "ESTUDIANTE_GET_OK");
                return ResponseEntity.ok(response);
            } else {
                Response<Student_Model> response = new Response<>("404", "Estudiante no encontrado", null, "ESTUDIANTE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            // Loguea el error para tener un registro
            logger.error("Error al obtener el estudiante por usuarioId {}: {}", usuarioId, e.getMessage());

            // Construye la respuesta de error genérica para el cliente
            Response<Student_Model> response = new Response<>("500", "Error interno del servidor", null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Response<Student_Model>> saveEstudiante(@RequestBody Student_Model estudiante) {
        try {
            Student_Model estudianteNuevo = studentService.save(estudiante);
            Response<Student_Model> response = new Response<>("200", "Estudiante creado satisfactoriamente", estudianteNuevo, "ESTUDIANTE_INSERT_OK");
            return ResponseEntity.created(new URI("/estudiante/" + estudianteNuevo.getId())).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al crear estudiante: " + e.getMessage(), null, "ESTUDIANTE_INSERT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteEstudiante(@PathVariable Long id) {
        try {
            Optional<Student_Model> estudiante = studentService.findById(id);
            if (estudiante.isPresent()) {
                studentService.deleteById(id);
                Response<Void> response = new Response<>("200", "Estudiante eliminado satisfactoriamente", null, "ESTUDIANTE_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "Estudiante no encontrado", null, "ESTUDIANTE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<Student_Model>> updateEstudiante(@PathVariable Long id, @RequestBody Student_Model newEstudiante) {
        if (id == null) {
            Response<Student_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<Student_Model> optionalEstudiante = studentService.findById(id);

        if (optionalEstudiante.isPresent()) {
            Student_Model existingEstudiante = optionalEstudiante.get();
            existingEstudiante.setNombre(newEstudiante.getNombre());
            existingEstudiante.setCarrera(newEstudiante.getCarrera());
            existingEstudiante.setSemestre(newEstudiante.getSemestre());
            existingEstudiante.setUsuarioId(newEstudiante.getUsuarioId());

            Student_Model updatedEstudiante = studentService.save(existingEstudiante);

            Response<Student_Model> response = new Response<>("200", "Estudiante actualizado satisfactoriamente", updatedEstudiante, "ESTUDIANTE_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            Response<Student_Model> response = new Response<>("404", "Estudiante no encontrado con ID: " + id, null, "ESTUDIANTE_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
