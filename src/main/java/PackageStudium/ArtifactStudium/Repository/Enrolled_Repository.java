package PackageStudium.ArtifactStudium.Repository;

import PackageStudium.ArtifactStudium.Models.EnrolledCourses_Model;
import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Enrolled_Repository extends JpaRepository<EnrolledCourses_Model,Long> {

    List<EnrolledCourses_Model> findByIdEstudiante(Long idEstudiante);
}
