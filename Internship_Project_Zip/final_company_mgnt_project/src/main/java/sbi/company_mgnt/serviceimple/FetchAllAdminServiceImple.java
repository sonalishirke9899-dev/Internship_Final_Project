package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Admin;
import sbi.company_mgnt.repository.AdminRepository;
import sbi.company_mgnt.service.FetchAllAdminService;

@Service
public class FetchAllAdminServiceImple implements FetchAllAdminService {

    @Autowired
    private AdminRepository adminRepository;
    

    public FetchAllAdminServiceImple(AdminRepository adminRepository) {
		super();
		this.adminRepository = adminRepository;
	}


	public FetchAllAdminServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Admin> fetchAllAdmins() {
        return adminRepository.findAll();
    }
}