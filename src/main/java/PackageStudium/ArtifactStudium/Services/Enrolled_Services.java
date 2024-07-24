package PackageStudium.ArtifactStudium.Services;
import PackageStudium.ArtifactStudium.Models.EnrolledCourses_Model;

import PackageStudium.ArtifactStudium.Repository.Enrolled_Repository;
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
public class Enrolled_Services implements Enrolled_Repository {

    private final  Enrolled_Repository enrolledRepository;

    public Enrolled_Services(Enrolled_Repository enrolledRepository) {
        this.enrolledRepository = enrolledRepository;
    }

    @Override
    public <S extends EnrolledCourses_Model> S save(S entity) {
        return enrolledRepository.save(entity);
    }

    @Override
    public List<EnrolledCourses_Model> findAll() {
        return enrolledRepository.findAll();
    }

    @Override
    public Optional<EnrolledCourses_Model> findById(Long aLong) {
        return enrolledRepository.findById(aLong);
    }

    @Override
    public List<EnrolledCourses_Model> findByIdEstudiante(Long idEstudiante) {
        return enrolledRepository.findByIdEstudiante(idEstudiante);
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends EnrolledCourses_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends EnrolledCourses_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<EnrolledCourses_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public EnrolledCourses_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public EnrolledCourses_Model getById(Long aLong) {
        return null;
    }

    @Override
    public EnrolledCourses_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends EnrolledCourses_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends EnrolledCourses_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends EnrolledCourses_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends EnrolledCourses_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends EnrolledCourses_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends EnrolledCourses_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends EnrolledCourses_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }



    @Override
    public <S extends EnrolledCourses_Model> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }



    @Override
    public boolean existsById(Long aLong) {
        return false;
    }


    @Override
    public List<EnrolledCourses_Model> findAllById(Iterable<Long> longs) {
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
    public void delete(EnrolledCourses_Model entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends EnrolledCourses_Model> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<EnrolledCourses_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<EnrolledCourses_Model> findAll(Pageable pageable) {
        return null;
    }


}
