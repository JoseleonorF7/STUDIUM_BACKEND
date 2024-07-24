package PackageStudium.ArtifactStudium.DataTransferObject;

import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Models.Student_Model;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public class CompletedCourseResponse {
    private long idCursoCompletado;
    private LocalDate fechaFinalizacion;
    private BigDecimal calificacion1;
    private BigDecimal calificacion2;
    private BigDecimal calificacion3;
    private BigDecimal promedio;

    @JsonProperty("horario")
    private Optional<Schedule_Model> horario;

    @JsonProperty("estudiante")
    private Optional<Student_Model> estudiante;

    // Getters y Setters

    public CompletedCourseResponse(BigDecimal calificacion1, BigDecimal calificacion2, BigDecimal calificacion3, Optional<Student_Model> estudiante, LocalDate fechaFinalizacion, Optional<Schedule_Model> horario, long idCursoCompletado, BigDecimal promedio) {
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
        this.estudiante = estudiante;
        this.fechaFinalizacion = fechaFinalizacion;
        this.horario = horario;
        this.idCursoCompletado = idCursoCompletado;
        this.promedio = promedio;
    }

    public Optional<Student_Model> getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Optional<Student_Model> estudiante) {
        this.estudiante = estudiante;
    }

    public Optional<Schedule_Model> getHorario() {
        return horario;
    }

    public void setHorario(Optional<Schedule_Model> horario) {
        this.horario = horario;
    }

    public long getIdCursoCompletado() {
        return idCursoCompletado;
    }

    public void setIdCursoCompletado(long idCursoCompletado) {
        this.idCursoCompletado = idCursoCompletado;
    }

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public BigDecimal getCalificacion1() {
        return calificacion1;
    }

    public void setCalificacion1(BigDecimal calificacion1) {
        this.calificacion1 = calificacion1;
    }

    public BigDecimal getCalificacion2() {
        return calificacion2;
    }

    public void setCalificacion2(BigDecimal calificacion2) {
        this.calificacion2 = calificacion2;
    }

    public BigDecimal getCalificacion3() {
        return calificacion3;
    }

    public void setCalificacion3(BigDecimal calificacion3) {
        this.calificacion3 = calificacion3;
    }

    public BigDecimal getPromedio() {
        return promedio;
    }

    public void setPromedio(BigDecimal promedio) {
        this.promedio = promedio;
    }
}
