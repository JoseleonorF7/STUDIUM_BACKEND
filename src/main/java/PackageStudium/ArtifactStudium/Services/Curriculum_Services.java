package PackageStudium.ArtifactStudium.Services;

import PackageStudium.ArtifactStudium.Models.Curriculum_Model;
import PackageStudium.ArtifactStudium.Repository.Curriculum_Repository;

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
public class Curriculum_Services implements Curriculum_Repository{

    private final Curriculum_Repository curriculumRepository;

    public Curriculum_Services(Curriculum_Repository curriculumRepository) {
        this.curriculumRepository = curriculumRepository;
    }

    @Override
    public List<Curriculum_Model> findAll() {
        return curriculumRepository.findAll();
    }

    @Override
    public List<Curriculum_Model> findAllById(Iterable<Long> longs) {
        return curriculumRepository.findAllById(longs);
    }

    @Override
    public <S extends Curriculum_Model> S save(S entity) {
        return curriculumRepository.save(entity);
    }
    @Override
    public Optional<Curriculum_Model> findById(Long aLong) {
        return curriculumRepository.findById(aLong);
    }

    @Override
    public List<Curriculum_Model> findByCodigoCurso(Long codigoCurso) {
        return curriculumRepository.findByCodigoCurso(codigoCurso);
}
    @Override
    public void delete(Curriculum_Model entity) {
        curriculumRepository.delete(entity);
    }


    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

        curriculumRepository.deleteAllById(longs);
    }


    @Override
    public void deleteAll(Iterable<? extends Curriculum_Model> entities) {

    }

    @Override
    public void deleteAll() {

        curriculumRepository.deleteAll();
    }


    @Override
    public <S extends Curriculum_Model> List<S> saveAll(Iterable<S> entities) {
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
    public void flush() {

    }

    @Override
    public <S extends Curriculum_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Curriculum_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Curriculum_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Curriculum_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public Curriculum_Model getById(Long aLong) {
        return null;
    }

    @Override
    public Curriculum_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Curriculum_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Curriculum_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Curriculum_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Curriculum_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Curriculum_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Curriculum_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Curriculum_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<Curriculum_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Curriculum_Model> findAll(Pageable pageable) {
        return null;
    }


}
