package CarRentalPackage.CarRental.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Admin_Details")
public class AdminModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int serialNo;
    @Column(unique = true)
    private String adminId;
    private String role;
    @Column(nullable = false)
    private String password;

    public AdminModel(String adminId, String role, String password) {
        this.adminId = adminId;
        this.role = role;
        this.password = password;
    }

    public AdminModel() {
    }

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
