package PackageStudium.ArtifactStudium.Repository;
import PackageStudium.ArtifactStudium.Models.CompletedCourses_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompletedCourses_Repository extends JpaRepository<CompletedCourses_Model,Long> {


    List<CompletedCourses_Model> findByIdEstudiante(Long idEstudiante);
}
