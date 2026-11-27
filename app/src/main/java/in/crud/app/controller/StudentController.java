package in.crud.app.controller;
import in.crud.app.entity.Student;
import in.crud.app.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    StudentService studentService;
    //constructor
    StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //create api
    @PostMapping("/create")
    Student create(@RequestBody Student studentRequest){
        Student studentResponse = studentService.create(studentRequest);
        return studentResponse;
    }

    //read api
    //update api
    //delete api
}
