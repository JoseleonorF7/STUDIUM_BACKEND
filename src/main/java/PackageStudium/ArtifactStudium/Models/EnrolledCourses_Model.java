package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;

@Entity
@Table (name= " cursosMatriculados")
public class EnrolledCourses_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idEstudiante;
    private long idHorario;

    public EnrolledCourses_Model(long idEstudiante, long idHorario) {
        this.idEstudiante = idEstudiante;
        this.idHorario = idHorario;
    }
    public EnrolledCourses_Model(){}


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public long getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(long idHorario) {
        this.idHorario = idHorario;
    }
}
