package PackageStudium.ArtifactStudium.Services;

import PackageStudium.ArtifactStudium.Models.CompletedCourses_Model;
import PackageStudium.ArtifactStudium.Repository.CompletedCourses_Repository;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class CompletedCourses_Services implements CompletedCourses_Repository{

    private final CompletedCourses_Repository completedCoursesRepository;

    public CompletedCourses_Services(CompletedCourses_Repository completedCoursesRepository) {
        this.completedCoursesRepository = completedCoursesRepository;
    }

    @Override
    public List<CompletedCourses_Model> findAll() {
        return completedCoursesRepository.findAll();
    }

    @Override
    public <S extends CompletedCourses_Model> S save(S entity) {
        return completedCoursesRepository.save(entity);
    }

    @Override
    public Optional<CompletedCourses_Model> findById(Long aLong) {
        return completedCoursesRepository.findById(aLong);
    }

    @Override
    public List<CompletedCourses_Model> findByIdEstudiante(Long idEstudiante) {
        return completedCoursesRepository.findByIdEstudiante(idEstudiante);
    }
    @Override
    public void delete(CompletedCourses_Model entity) {

        completedCoursesRepository.delete(entity);
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }


    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends CompletedCourses_Model> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public <S extends CompletedCourses_Model> List<S> saveAll(Iterable<S> entities) {
        return completedCoursesRepository.saveAll(entities);
    }

    @Override
    public List<CompletedCourses_Model> findAllById(Iterable<Long> longs) {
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
    public void flush() {

    }

    @Override
    public <S extends CompletedCourses_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends CompletedCourses_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<CompletedCourses_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public CompletedCourses_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public CompletedCourses_Model getById(Long aLong) {
        return null;
    }

    @Override
    public CompletedCourses_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends CompletedCourses_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends CompletedCourses_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends CompletedCourses_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends CompletedCourses_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends CompletedCourses_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends CompletedCourses_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends CompletedCourses_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<CompletedCourses_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<CompletedCourses_Model> findAll(Pageable pageable) {
        return null;
    }
}
