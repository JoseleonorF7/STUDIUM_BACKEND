package PackageStudium.ArtifactStudium.Services;

import PackageStudium.ArtifactStudium.Models.Users_Model;
import PackageStudium.ArtifactStudium.Repository.Users_Repository;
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
public class Users_Services implements Users_Repository{


    private final Users_Repository usersRepository;

    public Users_Services(Users_Repository usersRepository) {
    this.usersRepository = usersRepository;
    }

    @Override
    public List<Users_Model> findAll() {
        return usersRepository.findAll();
    }

    @Override
    public Optional<Users_Model> findByUsername(String username) {
        return usersRepository.findByUsername(username);
    }

    @Override
    public <S extends Users_Model> S save(S entity) {

        return usersRepository.save(entity);
    }

    @Override
    public void delete(Users_Model entity) {

        usersRepository.delete(entity);
    }

    @Override
    public void deleteById(Long aLong) {

        usersRepository.deleteById(aLong);
    }

    @Override
    public Optional<Users_Model> findById(Long id) {

        return usersRepository.findById(id);
    }

    @Override
    public List<Users_Model> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Users_Model> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Users_Model> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Users_Model> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Users_Model getOne(Long aLong) {
        return null;
    }

    @Override
    public Users_Model getById(Long aLong) {
        return null;
    }

    @Override
    public Users_Model getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Users_Model> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Users_Model> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Users_Model> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Users_Model> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Users_Model> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Users_Model> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Users_Model, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }



    @Override
    public <S extends Users_Model> List<S> saveAll(Iterable<S> entities) {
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
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Users_Model> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Users_Model> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Users_Model> findAll(Pageable pageable) {
        return null;
    }


}
