package CarRentalPackage.CarRental.Service;

import CarRentalPackage.CarRental.DTO.StudentDTO;
import CarRentalPackage.CarRental.Model.StudentModel;
import CarRentalPackage.CarRental.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String studentRegister(StudentDTO studentDTO){

        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            return "This email is already registered!";
        }

        StudentModel student = new StudentModel(studentDTO.getStudentName(),studentDTO.getAge(),studentDTO
                .getEmail(), studentDTO.getDepartment());
        studentRepository.save(student);
        return "Student details added successful";
    }
}
