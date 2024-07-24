package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;

@Entity
@Table (name = "estudiante")
public class Student_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// esto es para que el id se encrementre
    private long id;
    private long usuarioId;
    private String nombre;
    private String carrera;
    private int semestre;

    public Student_Model(String carrera, String nombre, int semestre, long usuarioId) {
        this.carrera = carrera;
        this.nombre = nombre;
        this.semestre = semestre;
        this.usuarioId = usuarioId;
    }
    public Student_Model(){

    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
