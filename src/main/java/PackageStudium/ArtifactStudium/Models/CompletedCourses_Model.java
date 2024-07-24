package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cursosCompletados")

public class CompletedCourses_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idHorario;
    private long idEstudiante;
    private LocalDate fechaFinalizacion;
    private BigDecimal calificacion1;
    private BigDecimal calificacion2;
    private BigDecimal calificacion3;
    private BigDecimal promedio;


    public CompletedCourses_Model(BigDecimal calificacion1, BigDecimal calificacion2, BigDecimal calificacion3, LocalDate fechaFinalizacion, long idEstudiante, long idHorario, BigDecimal promedio) {
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
        this.fechaFinalizacion = fechaFinalizacion;
        this.idEstudiante = idEstudiante;
        this.idHorario = idHorario;
        this.promedio = promedio;
    }

    public CompletedCourses_Model(){

    }

    public long getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(long idHorario) {
        this.idHorario = idHorario;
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

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }


    public long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public BigDecimal getPromedio() {
        return promedio;
    }

    public void setPromedio(BigDecimal promedio) {
        this.promedio = promedio;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
