package PackageStudium.ArtifactStudium.Repository;

import PackageStudium.ArtifactStudium.Models.Users_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // IMPORTANTE ESPARA INDICAR QUE ESTA CLASE CUMPLE
// EL PAPEL DE REPOSITORIO

public interface Users_Repository extends JpaRepository<Users_Model,Long> {


    Optional<Users_Model> findByUsername(String username);
}
