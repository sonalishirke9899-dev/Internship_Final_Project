package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Admin;
import sbi.company_mgnt.repository.AdminRepository;
import sbi.company_mgnt.service.FetchByIdAdminService;

@Service
public class FetchByIdAdminServiceImple implements FetchByIdAdminService {

    @Autowired
    private AdminRepository adminRepository;
    

    public FetchByIdAdminServiceImple(AdminRepository adminRepository) {
		super();
		this.adminRepository = adminRepository;
	}


	public FetchByIdAdminServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Admin fetchAdminById(int id) {
        return adminRepository.findById(id).get();
    }
}