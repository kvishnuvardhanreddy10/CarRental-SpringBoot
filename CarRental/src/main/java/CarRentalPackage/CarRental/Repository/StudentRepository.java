package CarRentalPackage.CarRental.Repository;

import CarRentalPackage.CarRental.Model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentModel, Long> {
    boolean existsByEmail(String email);

}