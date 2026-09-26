package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import proyectointegradorcesde3.domain.model.Course;

public interface JpaCourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCode(String code);
}
