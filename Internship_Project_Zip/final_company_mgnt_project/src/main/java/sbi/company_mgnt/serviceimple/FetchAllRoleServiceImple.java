package sbi.company_mgnt.serviceimple;

import java.util.List;

import sbi.company_mgnt.entity.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.RoleRepository;
import sbi.company_mgnt.service.FetchAllRoleService;
@Service
public class FetchAllRoleServiceImple implements FetchAllRoleService {
	@Autowired
	private RoleRepository roleRepository;

	public FetchAllRoleServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FetchAllRoleServiceImple(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}

	@Override
	public List<Role> fetchAllRoles() {
        List<Role> roles = roleRepository.findAll();
		return roles;
	}

}
