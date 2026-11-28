package in.strikes.crudDtoApp.repository;

import in.strikes.crudDtoApp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    Student findByIdAndDeletedFalse(Long id);
    Optional<Student> getStudentByIdAndDeletedFalse(Long id);
    List<Student> findAllByDeletedFalse();


}
