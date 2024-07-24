package PackageStudium.ArtifactStudium.Services;

import PackageStudium.ArtifactStudium.Models.Schedule_Model;
import PackageStudium.ArtifactStudium.Repository.Schedule_Repository;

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
public class Schedule_Services implements Schedule_Repository{


    private final Schedule_Repository scheduleRepository;

    public Schedule_Services(Schedule_Repository scheduleRepository) {

        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public List<Schedule_Model> findAll() {
        return scheduleRepository.findAll();
    }

    @Override
    public List<Schedule_Model> findAllById(Iterable<Long> longs) {
        return scheduleRepository.findAllById(longs);
    }

    @Override
    public <S extends Schedule_Model> S save(S entity) {
        return null;
    }

    @Override
    public Optional<Schedule_Model> findById(Long aLong) {
        return scheduleRepository.findById(aLong);
    }

    @Override
    public List<Schedule_Model> findBySemestre(int semestre) {
        return scheduleRepository.findBySemestre(semestre);
    }
    @Override
    public List<Schedule_Model> findByCodigoCurso(Long codigoCurso) {
        return scheduleRepository.findByCodigoCurso(codigoCurso);
    }
    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }


    @Override
    public void flush() {

    }

    @Override
    public <S extends Schedule_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Schedule_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Schedule_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Schedule_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public Schedule_Model getById(Long aLong) {
        return null;
    }

    @Override
    public Schedule_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Schedule_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Schedule_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Schedule_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Schedule_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Schedule_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Schedule_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Schedule_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }



    @Override
    public <S extends Schedule_Model> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }



    @Override
    public boolean existsById(Long aLong) {
        return false;
    }



    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(Schedule_Model entity) {

    }



    @Override
    public void deleteAll(Iterable<? extends Schedule_Model> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Schedule_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Schedule_Model> findAll(Pageable pageable) {
        return null;
    }
}
