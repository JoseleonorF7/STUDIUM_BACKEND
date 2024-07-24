package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "horario")
public class Schedule_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long codigoCurso;
    private String nombreCurso;
    private int creditos;
    private String dia;
    private LocalTime horaInicio; // Cambiado de String a LocalTime
    private LocalTime horaFin; // Cambiado de String a LocalTime
    private String grupo;
    private String lugar;
    private String docente;
    private int semestre;
    private String periodo;

    public Schedule_Model(long codigoCurso, int creditos, String dia, String docente, String grupo, LocalTime horaFin, LocalTime horaInicio, String lugar, String nombreCurso, String periodo, int semestre) {
        this.codigoCurso = codigoCurso;
        this.creditos = creditos;
        this.dia = dia;
        this.docente = docente;
        this.grupo = grupo;
        this.horaFin = horaFin;
        this.horaInicio = horaInicio;
        this.lugar = lugar;
        this.nombreCurso = nombreCurso;
        this.periodo = periodo;
        this.semestre = semestre;
    }

    public Schedule_Model(){

    }

    // Getters y Setters

    public long getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(long codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
}
