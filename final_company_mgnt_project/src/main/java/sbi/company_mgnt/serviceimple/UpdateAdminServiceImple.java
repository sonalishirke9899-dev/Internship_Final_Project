package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Admin;
import sbi.company_mgnt.repository.AdminRepository;
import sbi.company_mgnt.service.UpdateAdminService;

@Service
public class UpdateAdminServiceImple implements UpdateAdminService {

    @Autowired
    private AdminRepository adminRepository;
    

    public UpdateAdminServiceImple(AdminRepository adminRepository) {
		super();
		this.adminRepository = adminRepository;
	}


	public UpdateAdminServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Admin updateAdmin(Admin admin, int id) {

        Admin a1 = adminRepository.findById(id).get();

        a1.setName(admin.getName());
        a1.setAdhar(admin.getAdhar());
        a1.setPanNo(admin.getPanNo());
        a1.setMailId(admin.getMailId());
        a1.setExperience(admin.getExperience());
        a1.setDob(admin.getDob());
        a1.setDoj(admin.getDoj());
        a1.setMobileNo(admin.getMobileNo());
        a1.setAddresses(admin.getAddresses());
        a1.setCompany(admin.getCompany());
        a1.setDept(admin.getDept());
        a1.setRole(admin.getRole());

        return adminRepository.save(a1);
    }
}