package PackageStudium.ArtifactStudium.Controllers.enroll;

import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Schedule_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/horario")
public class Schedule_Controller {

    private static final Logger logger = LoggerFactory.getLogger(Schedule_Controller.class);

    @Autowired
    private Schedule_Services scheduleServices;

    @GetMapping
    public ResponseEntity<List<Schedule_Model>> getAllSchedules() {
        List<Schedule_Model> schedules = scheduleServices.findAll();

        // Ordenar primero por semestre, luego por día de la semana y finalmente por hora de inicio
        schedules.sort(Comparator.comparingInt(Schedule_Model::getSemestre)
                .thenComparing(schedule -> {
                    // Comparar por día de la semana
                    String dia = schedule.getDia();
                    switch (dia) {
                        case "Lunes": return 1;
                        case "Martes": return 2;
                        case "Miercoles": return 3;
                        case "Jueves": return 4;
                        case "Viernes": return 5;
                        default: return 6; // Otros días, ordenar al final
                    }
                }).thenComparing(schedule -> {
                    // Comparar por hora de inicio (convertir LocalTime a String)
                    return schedule.getHoraInicio();
                })
        );

        return ResponseEntity.ok(schedules);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Schedule_Model> findById(@PathVariable Long id) {
        try {
            Optional<Schedule_Model> schedule = scheduleServices.findById(id);
            return schedule.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/semestre/{semestre}")
    public ResponseEntity<List<Schedule_Model>> getSchedulesBySemestre(@PathVariable int semestre) {
        try {
            List<Schedule_Model> schedules = scheduleServices.findBySemestre(semestre);

            // Ordenar por día de lunes a viernes y luego por hora de inicio
            schedules.sort(Comparator.comparingInt((Schedule_Model schedule) -> {
                String dia = schedule.getDia(); // Obtener el día de la semana como String
                // Asignar un valor de orden según el día de la semana (lunes a viernes)
                switch (dia) {
                    case "Lunes": return 1;
                    case "Martes": return 2;
                    case "Miercoles": return 3;
                    case "Jueves": return 4;
                    case "Viernes": return 5;
                    default: return 6; // Otros días, ordenar al final
                }
            }).thenComparing(schedule -> {
                // Comparar por hora de inicio
                return schedule.getHoraInicio().toString(); // Convertir LocalTime a String
            }));

            return ResponseEntity.ok(schedules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/codigoCurso/{codigoCurso}")
    public ResponseEntity<List<Schedule_Model>> getSchedulesByCodigoCurso(@PathVariable Long codigoCurso) {
        try {
            List<Schedule_Model> schedules = scheduleServices.findByCodigoCurso(codigoCurso);

            // Ordenar por día de lunes a viernes y luego por hora de inicio
            schedules.sort(Comparator.comparingInt((Schedule_Model schedule) -> {
                String dia = schedule.getDia(); // Obtener el día de la semana como String
                // Asignar un valor de orden según el día de la semana (lunes a viernes)
                switch (dia) {
                    case "Lunes": return 1;
                    case "Martes": return 2;
                    case "Miercoles": return 3;
                    case "Jueves": return 4;
                    case "Viernes": return 5;
                    default: return 6; // Otros días, ordenar al final
                }
            }).thenComparing(schedule -> {
                // Comparar por hora de inicio
                return schedule.getHoraInicio().toString(); // Convertir LocalTime a String
            }));

            return ResponseEntity.ok(schedules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Response<List<Schedule_Model>>> saveSchedules(@RequestBody List<Schedule_Model> schedules) {
        try {
            List<Schedule_Model> savedSchedules = new ArrayList<>();
            for (Schedule_Model schedule : schedules) {
                Schedule_Model savedSchedule = scheduleServices.save(schedule);
                savedSchedules.add(savedSchedule);
            }
            Response<List<Schedule_Model>> response = new Response<>("200", "Horarios creados satisfactoriamente", savedSchedules, "SCHEDULES_INSERT_OK");
            return ResponseEntity.created(new URI("/horario")).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al crear horarios: " + e.getMessage(), null, "SCHEDULES_INSERT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteSchedule(@PathVariable Long id) {
        try {
            Optional<Schedule_Model> schedule = scheduleServices.findById(id);
            if (schedule.isPresent()) {
                scheduleServices.deleteById(id);
                Response<Void> response = new Response<>("200", "Horario eliminado satisfactoriamente", null, "SCHEDULE_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                Response<Void> response = new Response<>("404", "El horario no fue encontrado", null, "SCHEDULE_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<Schedule_Model>> update(@PathVariable Long id, @RequestBody Schedule_Model newSchedule) {
        if (id == null) {
            Response<Schedule_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<Schedule_Model> optionalSchedule = scheduleServices.findById(id);

        if (optionalSchedule.isPresent()) {
            Schedule_Model existingSchedule = optionalSchedule.get();
            existingSchedule.setNombreCurso(newSchedule.getNombreCurso());
            existingSchedule.setCreditos(newSchedule.getCreditos());
            existingSchedule.setDia(newSchedule.getDia());
            existingSchedule.setHoraInicio(newSchedule.getHoraInicio());
            existingSchedule.setHoraFin(newSchedule.getHoraFin());
            existingSchedule.setLugar(newSchedule.getLugar());
            existingSchedule.setDocente(newSchedule.getDocente());

            Schedule_Model updatedSchedule = scheduleServices.save(existingSchedule);
            Response<Schedule_Model> response = new Response<>("200", "Horario actualizado satisfactoriamente", updatedSchedule, "SCHEDULE_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            Response<Schedule_Model> response = new Response<>("404", "Horario no encontrado con ID: " + id, null, "SCHEDULE_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Response<List<Schedule_Model>>> deleteAllSchedules() {
        scheduleServices.deleteAll();
        Response<List<Schedule_Model>> response = new Response<>("200", "Horarios borrados satisfactoriamente", null, "SCHEDULES_DELETE_OK");
        return ResponseEntity.ok(response);
    }
}
