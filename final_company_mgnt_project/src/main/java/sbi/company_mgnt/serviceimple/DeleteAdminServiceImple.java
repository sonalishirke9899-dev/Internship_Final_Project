package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.AdminRepository;
import sbi.company_mgnt.service.DeleteAdminService;

@Service
public class DeleteAdminServiceImple implements DeleteAdminService {

    @Autowired
    private AdminRepository adminRepository;
    

    public DeleteAdminServiceImple(AdminRepository adminRepository) {
		super();
		this.adminRepository = adminRepository;
	}


	public DeleteAdminServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteAdmin(int id) {
        adminRepository.deleteById(id);
    }
}