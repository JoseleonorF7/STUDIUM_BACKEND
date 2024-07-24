package PackageStudium.ArtifactStudium;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class config implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/usuario/**") // Especifica las rutas que quieres permitir CORS
                .allowedOrigins("http://localhost:4200") // Permite solicitudes desde este origen
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Permite estos métodos HTTP
                .allowedHeaders("*"); // Permite todos los encabezados

        // Agregar una segunda asignación para la tabla de pensum
                registry.addMapping("/pensum/**") // Especifica las rutas de la tabla de pensum
                .allowedOrigins("http://localhost:4200") // Permite solicitudes desde este origen
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Permite estos métodos HTTP
                .allowedHeaders("*"); // Permite todos los encabezados

        registry.addMapping("/estudiante/**") // Especifica las rutas de la tabla de pensum
                .allowedOrigins("http://localhost:4200") // Permite solicitudes desde este origen
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Permite estos métodos HTTP
                .allowedHeaders("*"); // Permite todos los encabezados

            registry.addMapping("/**").allowedOrigins("http://localhost:4200");
        }

}
