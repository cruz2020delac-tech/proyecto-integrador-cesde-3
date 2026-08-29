package ProyectoIntegradorCesde3.domain.repositories;

import ProyectoIntegradorCesde3.domain.model.Student;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service

public  class  StudentRepositoryService {
    private final  StudentRepository studentRepository;
    public StudentRepositoryService(StudentRepository studentRepository, StudentRepository studentRepository1){


        this.studentRepository = studentRepository1;
    }


    public Student save(Student student) {
        return null;
    }


    public Optional<Student> findById(Long id) {
        return Optional.empty();
    }


    public List saveAll(Iterable entities) {
        return List.of();
    }


    public Object save(Object entity) {
        return null;
    }


    public Optional findById(Object o) {
        return Optional.empty();
    }


    public boolean existsById(Object o) {
        return false;
    }


    public List<Student> findAll() {
        return List.of();
    }


    public List findAllById(Iterable iterable) {
        return List.of();
    }


    public long count() {
        return 0;
    }


    public void deleteById(Object o) {

    }


    public void delete(Object entity) {

    }


    public void deleteAllById(Iterable iterable) {

    }


    public void deleteAll(Iterable entities) {

    }

    public void deleteAll() {

    }

    public Student update(Student student) {
        return null;
    }


    public void deleteById(Long id) {

    }


    public boolean existsById(Long id) {
        return false;
    }


    public boolean existsByEmail(String email) {
        return false;
    }


    public void flush() {

    }





    public void deleteAllByIdInBatch(Iterable iterable) {

    }


    public void deleteAllInBatch() {

    }

    public Student getOne(Object o) {
        return null;
    }


    public Student getById(Object o) {
        return null;
    }


    public Student getReferenceById(Object o) {
        return null;
    }


    public List findAll(Example example, Sort sort) {
        return List.of();
    }


    public List findAll(Example example) {
        return List.of();
    }


    public void deleteAllInBatch(Iterable entities) {

    }


    public List saveAllAndFlush(Iterable entities) {
        return List.of();
    }


    public Student saveAndFlush(Object entity) {
        return null;
    }

    public List findAll(Sort sort) {
        return List.of();
    }


    public Page findAll(Pageable pageable) {
        return null;
    }


    public Optional findOne(Example example) {
        return Optional.empty();
    }


    public Page findAll(Example example, Pageable pageable) {
        return null;
    }


    public long count(Example example) {
        return 0;
    }


    public boolean exists(Example example) {
        return false;
    }


    public @Nullable Object findBy(Example example, Function queryFunction) {
        return null;
    }
}
