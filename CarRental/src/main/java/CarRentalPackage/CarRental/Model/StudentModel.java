package CarRentalPackage.CarRental.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Student_Details")
public class StudentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String studentName;
    private int age;
    @Column(unique = true)
    private String email;
    private String department;

    public StudentModel(String studentName, int age, String email, String department) {
        this.studentName = studentName;
        this.age = age;
        this.email = email;
        this.department = department;
    }

    public StudentModel() {
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
