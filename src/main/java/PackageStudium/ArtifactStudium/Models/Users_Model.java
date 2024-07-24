package PackageStudium.ArtifactStudium.Models;

import jakarta.persistence.*;

@Entity
@Table (name = "usuario")
public class Users_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// esto es para que el id se encrementre
    private long id;
    private String username;
    private String password;
    private String nombreCompleto;
    private String correoElectronico;
    private String rol;

    public Users_Model(String rol, String correoElectronico, String nombreCompleto, String password, String username) {
        this.rol = rol;
        this.correoElectronico = correoElectronico;
        this.nombreCompleto = nombreCompleto;
        this.password = password;
        this.username = username;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Users_Model() {
        // Constructor por defecto vacío para quee l hibernate no mande error
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
