package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "pensum")

public class Curriculum_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long codigoCurso;

    private String NombreCurso;
    private int creditos;
    private String requisitos;
    private int semestre;

    public Curriculum_Model(long codigoCurso, int creditos, String nombreCurso, String requisitos, int semestre) {
        this.codigoCurso = codigoCurso;
        this.creditos = creditos;
        this.NombreCurso = nombreCurso;
        this.requisitos = requisitos;
        this.semestre = semestre;
    }

    public Curriculum_Model() {
        // Constructor por defecto vacío para quee l hibernate no mande error
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(long codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getNombreCurso() {
        return NombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        NombreCurso = nombreCurso;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(String requisitos) {
        this.requisitos = requisitos;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
