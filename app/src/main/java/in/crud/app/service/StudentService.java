package in.crud.app.service;

import in.crud.app.entity.Student;
import in.crud.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;

    //create service
    public Student create(Student studentReq){
        //businees logic
        Student studentResponse = studentRepository.save(studentReq);
        return studentResponse;
    }
    //read service
    //update service
    //delete service
}
