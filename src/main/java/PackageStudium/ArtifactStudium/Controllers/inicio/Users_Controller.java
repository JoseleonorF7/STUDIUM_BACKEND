package PackageStudium.ArtifactStudium.Controllers.inicio;

import PackageStudium.ArtifactStudium.Models.Users_Model;
import PackageStudium.ArtifactStudium.Response;
import PackageStudium.ArtifactStudium.Services.Users_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/usuario")

public class Users_Controller {

    private static final Logger logger = LoggerFactory.getLogger(Users_Controller.class);

    @Autowired
    private Users_Services usersServices;

    @GetMapping
    public ResponseEntity<Response<List<Users_Model>>> getAllUsuarios() {
        List<Users_Model> usuarios = usersServices.findAll();
        Response<List<Users_Model>> response = new Response<>("200", "Usuarios obtenidos satisfactoriamente", usuarios, "USUARIOS_GET_OK");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Response<Users_Model>> login(@RequestBody Users_Model loginRequest) {
        Optional<Users_Model> usuario = usersServices.findByUsername(loginRequest.getUsername());

        logger.info("Usuario encontrado: {}", usuario.orElse(null)); // Esto loguea el usuario (si está presente) o null
        logger.info("¿Usuario y contraseña coinciden?: {}", usuario.isPresent() && usuario.get().getPassword().equals(loginRequest.getPassword()));

        if (usuario.isPresent() && usuario.get().getPassword().equals(loginRequest.getPassword())) {
            Response<Users_Model> response = new Response<>("200", "Login exitoso", usuario.get(), "LOGIN_SUCCESS");
            return ResponseEntity.ok(response);
        } else {
            Response<Users_Model> response = new Response<>("401", "Usuario o contraseña incorrectos", null, "LOGIN_FAILURE");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Response<Users_Model>> saveUsuarios(@RequestBody Users_Model usuario) {
        try {
            Users_Model usuarioNuevo = usersServices.save(usuario);
            Response<Users_Model> response = new Response<>("200", "Usuario creado satisfactoriamente", usuarioNuevo, "USUARIO_INSERT_OK");
            return ResponseEntity.created(new URI("/usuario/" + usuarioNuevo.getId())).body(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response<>("400", "Error al crear usuario: " + e.getMessage(), null, "USUARIO_INSERT_ERROR"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteUsuario(@PathVariable Long id) {
        try {
            Optional<Users_Model> usuario = usersServices.findById(id);
            if (usuario.isPresent()) {
                usersServices.deleteById(id);
                // Si la eliminación fue exitosa, devolvemos un mensaje indicando que fue exitosa
                Response<Void> response = new Response<>("200", "Usuario eliminado satisfactoriamente", null, "USER_DELETE_OK");
                return ResponseEntity.ok().body(response);
            } else {
                // Si el usuario no fue encontrado, devolvemos un mensaje específico
                Response<Void> response = new Response<>("404", "El usuario no fue encontrado", null, "USER_NOT_FOUND");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            // Si ocurre un error inesperado, devolvemos un mensaje de error interno del servidor
            Response<Void> response = new Response<>("500", "Error interno del servidor: " + e.getMessage(), null, "INTERNAL_SERVER_ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<Users_Model>> update(@PathVariable Long id, @RequestBody Users_Model newUser) {
        // Verificar si el ID no es nulo
        if (id == null) {
            // Si el ID es nulo, retornar un ResponseEntity con un mensaje de error
            Response<Users_Model> response = new Response<>("400", "El ID no puede ser nulo", null, "ID_NULL_ERROR");
            return ResponseEntity.badRequest().body(response);
        }

        // Recuperar el usuario existente por su ID
        Optional<Users_Model> optionalUser = usersServices.findById(id);

        if (optionalUser.isPresent()) {
            Users_Model existingUser = optionalUser.get();

            // Actualizar los atributos del usuario existente con los nuevos valores
            existingUser.setUsername(newUser.getUsername());
            existingUser.setPassword(newUser.getPassword());

            // Guardar el usuario actualizado en el repositorio
            Users_Model updatedUser = usersServices.save(existingUser);

            // Crear un objeto Response con el usuario actualizado y retornarlo
            Response<Users_Model> response = new Response<>("200", "Usuario actualizado satisfactoriamente", updatedUser, "USUARIO_UPDATE_OK");
            return ResponseEntity.ok(response);
        } else {
            // Si el usuario no existe, retornar un ResponseEntity con un mensaje de error
            Response<Users_Model> response = new Response<>("404", "Usuario no encontrado con ID: " + id, null, "USER_NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }










}

