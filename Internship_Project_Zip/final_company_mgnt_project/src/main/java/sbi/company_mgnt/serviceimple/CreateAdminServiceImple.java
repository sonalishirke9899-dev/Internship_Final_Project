package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Admin;
import sbi.company_mgnt.repository.AdminRepository;
import sbi.company_mgnt.service.CreateAdminService;

@Service
public class CreateAdminServiceImple implements CreateAdminService {

    @Autowired
    private AdminRepository adminRepository;
    

    public CreateAdminServiceImple(AdminRepository adminRepository) {
		super();
		this.adminRepository = adminRepository;
	}


	public CreateAdminServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Admin addAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
}