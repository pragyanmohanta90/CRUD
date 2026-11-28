package in.strikes.crudDtoApp.controller;

import in.strikes.crudDtoApp.entity.Student;
import in.strikes.crudDtoApp.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //create
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq ){
        studentReq.setDeleted(false);
        Student studentResp= studentService.createStudent(studentReq);
        return ResponseEntity.ok(studentResp);
    }
    //read
    @GetMapping("/get")
    public ResponseEntity<Optional<Student>> getStudent(@RequestParam Long id){
        Optional<Student> studentResp=studentService.getStudent(id);
        return ResponseEntity.ok(studentResp);
    }
    //read all
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentResp = studentService.getAllStudent();
        return ResponseEntity.ok(studentResp);
    }
    //update
    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestBody Student studentReq, @RequestParam Long id){
        Student studentResp = studentService.updateStudent(studentReq,id);
        return ResponseEntity.ok(studentResp);
    }
    //delete
    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteStudent(@RequestParam Long id){
        Boolean studentResp = studentService.deleteStudent(id);
        return ResponseEntity.ok(studentResp);
    }

    //soft delete
    @PatchMapping("{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id){
        studentService.softDelete(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }


}
