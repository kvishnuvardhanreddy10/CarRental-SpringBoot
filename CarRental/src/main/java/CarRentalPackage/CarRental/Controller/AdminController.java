package CarRentalPackage.CarRental.Controller;

import CarRentalPackage.CarRental.DTO.AdminDto;
import CarRentalPackage.CarRental.Model.AdminModel;
import CarRentalPackage.CarRental.Repository.AdminRepository;
import CarRentalPackage.CarRental.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/register")
    public  String  adminRegister(@RequestBody AdminDto adminDto){
        Optional<AdminModel> find = adminRepository.findByAdminId(adminDto.getAdminId());
        if(find.isPresent()){
            return "This admin id " +adminDto.getAdminId() + " already exists";
        }else {
            return adminService.adminRegister(adminDto);
        }
    }

    @GetMapping("/display")
    public List<AdminDto> displayAll(){
        return adminService.displayAll();
    }

    @GetMapping("/display/{id}")
    public  List<AdminDto> displayById(@PathVariable(name = "id")int id){
        return adminService.displayId(id);
    }
    @GetMapping("/displayByAdminId/{adminId}")
    public  List<AdminDto> displayByAdminId(@PathVariable String adminId){

        return  adminService.displayByAdminId(adminId);
    }

    @PostMapping("/login")
    public String login(@RequestBody AdminDto adminDto){
        boolean result = adminService.login(adminDto);
        if (result){
            return "login successful";
        }else{
            return "login failed";
        }
    }
}
