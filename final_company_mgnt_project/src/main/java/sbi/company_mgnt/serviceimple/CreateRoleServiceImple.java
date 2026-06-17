package sbi.company_mgnt.serviceimple;

import sbi.company_mgnt.entity.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.RoleRepository;
import sbi.company_mgnt.service.CreateRoleService;

@Service
public class CreateRoleServiceImple implements CreateRoleService {
	@Autowired
	private RoleRepository roleRepository;

	public CreateRoleServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CreateRoleServiceImple(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}


	@Override
	public Role addRole(Role role) {
		return roleRepository.save(role);
	}

}
