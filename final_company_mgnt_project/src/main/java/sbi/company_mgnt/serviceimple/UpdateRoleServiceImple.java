package sbi.company_mgnt.serviceimple;

import sbi.company_mgnt.entity.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.RoleRepository;
import sbi.company_mgnt.service.UpdateRoleService;

@Service
public class UpdateRoleServiceImple implements UpdateRoleService {
	@Autowired
	private RoleRepository roleRepository;
	
	public UpdateRoleServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UpdateRoleServiceImple(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}

	@Override
	public Role upadateRole(Role role, int id) {
		Role r1 = roleRepository.findById(id).get();
		r1.setName(role.getName());
		return roleRepository.save(r1);
	}

}
