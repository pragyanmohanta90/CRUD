package in.crud.app.controller;
import in.crud.app.entity.Student;
import in.crud.app.service.StudentServices;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentControiler {
    //create api

    @PostMapping("/create")
    Student create(@RequestBody Student studentRequest){
        Student studentResponse = StudentServices.create(studentRequest);
        return studentResponse;
    }

    //read api
    //update api
    //delete api
}
