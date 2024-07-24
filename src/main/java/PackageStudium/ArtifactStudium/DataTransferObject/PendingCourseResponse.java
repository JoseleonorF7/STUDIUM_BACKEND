package PackageStudium.ArtifactStudium.DataTransferObject;

import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Models.Student_Model;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public class PendingCourseResponse {

    private long idCursoPendiente;

    @JsonProperty("cursos")
    private Optional<Curriculum_Model> cursos;

    @JsonProperty("estudiante")
    private Optional<Student_Model> estudiante;

    public Optional<Student_Model> getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Optional<Student_Model> estudiante) {
        this.estudiante = estudiante;
    }

    public Optional<Curriculum_Model> getCursos() {
        return cursos;
    }

    public void setCursos(Optional<Curriculum_Model> cursos) {
        this.cursos = cursos;
    }

    public long getIdCursoPendiente() {
        return idCursoPendiente;
    }

    public void setIdCursoPendiente(long idCursoPendiente) {
        this.idCursoPendiente = idCursoPendiente;
    }
}
