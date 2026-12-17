package CarRentalPackage.CarRental.Repository;

import CarRentalPackage.CarRental.Model.AdminModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<AdminModel, Integer> {
    Optional<AdminModel> findByAdminId(String adminId);

    Optional<AdminModel> findByAdminIdAndPassword(String adminId, String password);
}
