package CarRentalPackage.CarRental.Controller;

import CarRentalPackage.CarRental.DTO.StudentDTO;

import CarRentalPackage.CarRental.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @PostMapping("/register")
    public String studentRegister(@RequestBody StudentDTO studentDTO){
        return studentService.studentRegister(studentDTO);
    }
}
