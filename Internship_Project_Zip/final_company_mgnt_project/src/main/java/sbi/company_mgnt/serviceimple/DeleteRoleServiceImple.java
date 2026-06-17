package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.RoleRepository;
import sbi.company_mgnt.service.DeleteRoleService;

@Service
public class DeleteRoleServiceImple implements DeleteRoleService {
	@Autowired
	private RoleRepository roleRepository;

	public DeleteRoleServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DeleteRoleServiceImple(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}

	@Override
	public void deleteRole(int id) {
		roleRepository.deleteById(id);
	}
	 

}
