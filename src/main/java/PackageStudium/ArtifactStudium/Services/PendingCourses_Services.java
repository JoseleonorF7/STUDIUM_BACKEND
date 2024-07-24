package PackageStudium.ArtifactStudium.Services;

import PackageStudium.ArtifactStudium.Models.CompletedCourses_Model;
import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Models.PendingCourses_Model;
import PackageStudium.ArtifactStudium.Models.PendingCourses_Model;
import PackageStudium.ArtifactStudium.Repository.CompletedCourses_Repository;
import PackageStudium.ArtifactStudium.Repository.PendingCourses_Repository;

import PackageStudium.ArtifactStudium.Repository.PendingCourses_Repository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import org.springframework.stereotype.Service;

@Service
public class PendingCourses_Services implements PendingCourses_Repository{

    private final PendingCourses_Repository pendingCoursesRepository;
    private static final Logger logger = LoggerFactory.getLogger(PendingCourses_Services.class);

    @Autowired
    public PendingCourses_Services(PendingCourses_Repository pendingCoursesRepository
                       ) {
        this.pendingCoursesRepository = pendingCoursesRepository;
    }
    @Override
    public List<PendingCourses_Model> findByIdEstudiante(Long id) {
        return pendingCoursesRepository.findByIdEstudiante(id);
    }

    @Override
    public List<PendingCourses_Model> findAll() {
        return pendingCoursesRepository.findAll();
    }

    @Override
    public <S extends PendingCourses_Model> S save(S entity) {
        return pendingCoursesRepository.save(entity);
    }

    public List<PendingCourses_Model> getPendingCoursesByStudentId(Long studentId) {
        logger.info("Fetching pending courses for student with ID: {}", studentId);

        List<PendingCourses_Model> allCourses = findAll(); // Obtener todos los cursos

        // Aquí iría la lógica para filtrar los cursos pendientes por estudiante
        // Debes implementar la lógica adecuada según tu modelo de datos y relaciones

        logger.info("Pending courses for student with ID {}: {}", studentId, allCourses);
        return allCourses;
    }
    @Override
    public <S extends PendingCourses_Model> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<PendingCourses_Model> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<PendingCourses_Model> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(PendingCourses_Model entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends PendingCourses_Model> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends PendingCourses_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends PendingCourses_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<PendingCourses_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public PendingCourses_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public PendingCourses_Model getById(Long aLong) {
        return null;
    }

    @Override
    public PendingCourses_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends PendingCourses_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends PendingCourses_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends PendingCourses_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends PendingCourses_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends PendingCourses_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends PendingCourses_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends PendingCourses_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<PendingCourses_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<PendingCourses_Model> findAll(Pageable pageable) {
        return null;
    }


}
