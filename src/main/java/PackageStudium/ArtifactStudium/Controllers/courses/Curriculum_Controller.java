package PackageStudium.ArtifactStudium.Controllers.courses;

import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Curriculum_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/pensum")
public class Curriculum_Controller {

    private static final Logger logger = LoggerFactory.getLogger(Curriculum_Controller.class);

    @Autowired
    private Curriculum_Services curriculumServices;

    @GetMapping
    public ResponseEntity<List<Curriculum_Model>> getAllCurricula() {
        List<Curriculum_Model> curricula = curriculumServices.findAll();
        logger.info("Currículos encontrados: {}", curricula); // Esto loguea los currículos (si están presentes) o null
        return ResponseEntity.ok(curricula);
    }

    @PostMapping
    public ResponseEntity<Response<List<Curriculum_Model>>> saveCurriculums(@RequestBody List<Curriculum_Model> curriculums) {
        try {
            List<Curriculum_Model> savedCurriculums = new ArrayList<>();
            for (Curriculum_Model curriculum : curriculums) {
                Curriculum_Model savedCurriculum = curriculumServices.save(curriculum);
                savedCurriculums.add(savedCurriculum);
            }
            Response<List<Curriculum_Model>> response = new Response<>("200", "Curriculums creados satisfactoriamente", savedCurriculums, "CURRICULUMS_INSERT_OK");
            return ResponseEntity.created(new URI("/curriculums")).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al crear curriculums: " + e.getMessage(), null, "CURRICULUMS_INSERT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteCurriculum(@PathVariable Long id) {
        try {
            Optional<Curriculum_Model> curriculum = curriculumServices.findById(id);
            if (curriculum.isPresent()) {
                curriculumServices.deleteById(id);
                Response<Void> response = new Response<>("200", "Curriculum eliminado satisfactoriamente", null, "CURRICULUM_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "El curriculum no fue encontrado", null, "CURRICULUM_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<Curriculum_Model>> update(@PathVariable Long id, @RequestBody Curriculum_Model newCurriculum) {
        if (id == null) {
            Response<Curriculum_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<Curriculum_Model> optionalCurriculum = curriculumServices.findById(id);

        if (optionalCurriculum.isPresent()) {
            Curriculum_Model existingCurriculum = optionalCurriculum.get();
            existingCurriculum.setNombreCurso(newCurriculum.getNombreCurso());
            existingCurriculum.setCreditos(newCurriculum.getCreditos());
            existingCurriculum.setRequisitos(newCurriculum.getRequisitos());
            // Actualiza otros campos según sea necesario

            Curriculum_Model updatedCurriculum = curriculumServices.save(existingCurriculum);
            Response<Curriculum_Model> response = new Response<>("200", "Curriculum actualizado satisfactoriamente", updatedCurriculum, "CURRICULUM_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            Response<Curriculum_Model> response = new Response<>("404", "Curriculum no encontrado con ID: " + id, null, "CURRICULUM_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Response<List<Curriculum_Model>>> deleteAllCurriculums() {

        curriculumServices.deleteAll();
        Response<List<Curriculum_Model>> response = new Response<>("200", "Curricula borrados satisfactoriamente", null, "CURRICULA_DELETE_OK");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<Curriculum_Model>> findById(@PathVariable Long id) {
        try {
            Optional<Curriculum_Model> curriculumOptional = curriculumServices.findById(id);
            if (curriculumOptional.isPresent()) {
                Curriculum_Model curriculum = curriculumOptional.get();
                Response<Curriculum_Model> response = new Response<>("200", "Currículum encontrado", curriculum, "CURRICULUM_FOUND");
                return ResponseEntity.ok(response);
            } else {
                Response<Curriculum_Model> response = new Response<>("404", "Currículum no encontrado con ID: " + id, null, "CURRICULUM_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Curriculum_Model> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/codigoCurso/{codigoCurso}")
    public ResponseEntity<Response<List<Curriculum_Model>>> findByCodigoCurso(@PathVariable Long codigoCurso) {
        try {
            List<Curriculum_Model> curricula = curriculumServices.findByCodigoCurso(codigoCurso);
            if (!curricula.isEmpty()) {
                Response<List<Curriculum_Model>> response = new Response<>("200", "Currículos encontrados por código de curso: " + codigoCurso, curricula, "CURRICULUMS_BY_CODIGO_CURSO");
                return ResponseEntity.ok(response);
            } else {
                Response<List<Curriculum_Model>> response = new Response<>("404", "No se encontraron currículos con código de curso: " + codigoCurso, null, "CURRICULUMS_NOT_FOUND_BY_CODIGO_CURSO");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<List<Curriculum_Model>> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
