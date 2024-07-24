package PackageStudium.ArtifactStudium.Repository;

import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface Curriculum_Repository extends JpaRepository<Curriculum_Model,Long> {


    List<Curriculum_Model> findByCodigoCurso(Long codigoCurso);

}
