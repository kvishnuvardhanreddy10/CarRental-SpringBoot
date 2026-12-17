package CarRentalPackage.CarRental.DTO;

public class AdminDto {

    private int serialNo;
    private String adminId;
    private String role;
    private String password;

    public AdminDto(int serialNo, String adminId, String role, String password) {
        this.serialNo = serialNo;
        this.adminId = adminId;
        this.role = role;
        this.password = password;
    }

    public AdminDto(String adminId, String role, String password) {
        this.adminId = adminId;
        this.role = role;
        this.password = password;
    }

    public AdminDto() {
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
