package CarRentalPackage.CarRental.Service;

import CarRentalPackage.CarRental.DTO.AdminDto;
import CarRentalPackage.CarRental.Model.AdminModel;
import CarRentalPackage.CarRental.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public  String adminRegister(AdminDto adminDto){
        AdminModel saveData = new AdminModel(adminDto.getAdminId(),adminDto.getRole(),adminDto.getPassword());
        adminRepository.save(saveData);
        return "Admin data stored successfull";
    }

    public List<AdminDto> displayAll(){
        List<AdminModel> getAllData = adminRepository.findAll();
        List<AdminDto> transfer = new ArrayList<>();
        for(AdminModel getdata:getAllData){
            AdminDto adminDto = new AdminDto();
            adminDto.setSerialNo(getdata.getSerialNo());
            adminDto.setAdminId(getdata.getAdminId());
            adminDto.setRole(getdata.getRole());
            adminDto.setPassword("not provided");
            transfer.add(adminDto);
        }
        return  transfer;
    }


    public List<AdminDto> displayByAdminId(String adminId){
        Optional<AdminModel> getAllData = adminRepository.findByAdminId(adminId);//1
        List<AdminDto> transfer= new ArrayList<>();
        System.out.println("result:"+getAllData.isPresent());
        if(getAllData.isPresent()){
            AdminModel adminModel = getAllData.get();// get
            AdminDto data = new AdminDto(adminModel.getSerialNo(),adminModel.getAdminId(), adminModel.getRole(), "not provide");
            transfer.add(data);
        }
        else {
            AdminDto data = new AdminDto(0,"not get data", "not get data", "not get data");
            transfer.add(data);
        }
        return  transfer;

    }


    public List<AdminDto> displayId(int id){
        Optional<AdminModel> getAllData = adminRepository.findById(id);
        List<AdminDto> transfer = new ArrayList<>();
        System.out.println("result : " + getAllData.isPresent());
        if(getAllData.isPresent()){
            AdminModel adminModel = getAllData.get();// get
            AdminDto data= new AdminDto(adminModel.getSerialNo(),adminModel.getAdminId(),adminModel.getRole(), "not provide");
            transfer.add(data);
        }
        else {
            AdminDto data = new AdminDto(0,"not get data", "not get data", "not get data");
            transfer.add(data);
        }
        return  transfer;
    }

    public boolean login(AdminDto adminDto){
        Optional<AdminModel> check = adminRepository.findByAdminIdAndPassword(adminDto.getAdminId(), adminDto.getPassword());
        return check.isPresent();
    }
}
