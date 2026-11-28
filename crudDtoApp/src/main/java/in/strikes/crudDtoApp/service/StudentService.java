package in.strikes.crudDtoApp.service;

import in.strikes.crudDtoApp.entity.Student;
import in.strikes.crudDtoApp.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    //create
    public Student createStudent(Student studentReq){
        studentReq.setDeleted(false);
        Student studentResp=studentRepository.save(studentReq);
        return studentResp;
    }
    //read
    public Optional<Student> getStudent(Long id){
        Optional<Student> studentResp = studentRepository.getStudentByIdAndDeletedFalse(id);
        return studentResp;
    }
    //read All
    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findAllByDeletedFalse();
        return studentList;
    }
    //update
    public Student updateStudent(Student studentReq,Long id){
        //get existing student
        Optional<Student> existingStudent = studentRepository.getStudentByIdAndDeletedFalse(id);
        if(existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setAge(studentReq.getAge());
            student.setName(studentReq.getName());
            student.setEmail(studentReq.getEmail());
            student.setRoll(studentReq.getRoll());
            student.setSubject(studentReq.getSubject());
            student.setDeleted(false);
            //save the new data to existing student
            Student savedStudent = studentRepository.save(student);
            return savedStudent;
        }

        return null;
    }
    //delete
    public Boolean deleteStudent(Long id){
        Optional<Student> studentToBeDeleted = studentRepository.findById(id);
        if(studentToBeDeleted.isPresent()){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
    //soft delete

    public void softDelete(Long id){
        Student softDeleteStudent = studentRepository.findByIdAndDeletedFalse(id);
        if(softDeleteStudent.getDeleted() != true){
            softDeleteStudent.setDeleted(true);
            studentRepository.save(softDeleteStudent);
        }
    }


}
