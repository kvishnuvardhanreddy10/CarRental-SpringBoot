package CarRentalPackage.CarRental.Repository;

import CarRentalPackage.CarRental.Model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<StudentModel, Long> {
    boolean existsByEmail(String email);
}