package PackageStudium.ArtifactStudium.DataTransferObject;


import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Models.Student_Model;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public class EnrolledCourseResponse {

    private long idMatricula;
    @JsonProperty("horario")
    private Optional<Schedule_Model> horario;

    @JsonProperty("estudiante")
    private Optional<Student_Model> estudiante;

    // Getters y Setters

    public Optional<Student_Model> getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Optional<Student_Model> estudiante) {
        this.estudiante = estudiante;
    }

    public long getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(long idMatricula) {
        this.idMatricula = idMatricula;
    }

    public Optional<Schedule_Model> getHorario() {
        return horario;
    }

    public void setHorario(Optional<Schedule_Model> horario) {
        this.horario = horario;
    }
}
