package PackageStudium.ArtifactStudium.Repository;

import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Models.PendingCourses_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PendingCourses_Repository extends JpaRepository<PendingCourses_Model,Long> {


    List<PendingCourses_Model> findByIdEstudiante(Long id);
}
