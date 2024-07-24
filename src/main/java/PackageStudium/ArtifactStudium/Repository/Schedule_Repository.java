package PackageStudium.ArtifactStudium.Repository;

import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface Schedule_Repository extends  JpaRepository<Schedule_Model,Long>{

    List<Schedule_Model> findBySemestre(int semestre);

    List<Schedule_Model> findByCodigoCurso(Long codigoCurso);

}
