package sbi.company_mgnt.serviceimple;

import sbi.company_mgnt.entity.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.RoleRepository;
import sbi.company_mgnt.service.FetchByIdRoleService;

@Service
public class FetchByIdRoleServiceImple implements FetchByIdRoleService {
	@Autowired
	private RoleRepository roleRepository;
	
	public FetchByIdRoleServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FetchByIdRoleServiceImple(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}


	@Override
	public Role fetchRoleById(int id) {
		Role r1 = roleRepository.findById(id).get();
		return r1;
	}

}
