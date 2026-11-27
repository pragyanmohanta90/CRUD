package in.strikes.crudDtoApp.repository;

import in.strikes.crudDtoApp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
