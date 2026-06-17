package sbi.company_mgnt.controller;

import java.util.List;

import sbi.company_mgnt.entity.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sbi.company_mgnt.serviceimple.CreateRoleServiceImple;
import sbi.company_mgnt.serviceimple.DeleteRoleServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllRoleServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdRoleServiceImple;
import sbi.company_mgnt.serviceimple.UpdateRoleServiceImple;

@RestController
@RequestMapping("/Role")
public class RoleController {
	@Autowired
	private CreateRoleServiceImple roleServiceImple;
	@Autowired
	private UpdateRoleServiceImple updateRoleServiceImple;
	@Autowired
	private DeleteRoleServiceImple deleteRoleServiceImple;
	@Autowired
	private FetchByIdRoleServiceImple fetchByIdRoleServiceImple;
	@Autowired
	private FetchAllRoleServiceImple fetchAllRoleServiceImple;
	
	public RoleController() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	public RoleController(CreateRoleServiceImple roleServiceImple, UpdateRoleServiceImple updateRoleServiceImple,
			DeleteRoleServiceImple deleteRoleServiceImple, FetchByIdRoleServiceImple fetchByIdRoleServiceImple,
			FetchAllRoleServiceImple fetchAllRoleServiceImple) {
		super();
		this.roleServiceImple = roleServiceImple;
		this.updateRoleServiceImple = updateRoleServiceImple;
		this.deleteRoleServiceImple = deleteRoleServiceImple;
		this.fetchByIdRoleServiceImple = fetchByIdRoleServiceImple;
		this.fetchAllRoleServiceImple = fetchAllRoleServiceImple;
	}
	@GetMapping("/allRoles")
    public ResponseEntity<List<Role>> getAllRoles(){
    	List<Role> rList = fetchAllRoleServiceImple.fetchAllRoles();
    	return new ResponseEntity<List<Role>>(rList,HttpStatus.OK);
    }
	@GetMapping("/singleRole/{id}")
	public ResponseEntity<Role> getRoleById(@PathVariable int id){
		Role r1 = fetchByIdRoleServiceImple.fetchRoleById(id);
		return new ResponseEntity<Role>(r1,HttpStatus.OK);
	}
	@PutMapping("/updateRole/{id}")
	public ResponseEntity<Role> updateRoleEntity(@RequestBody Role role,@PathVariable int id){
		Role r1 = updateRoleServiceImple.upadateRole(role, id);
		return new ResponseEntity<Role>(r1,HttpStatus.CREATED);
	}
	@DeleteMapping("/deleteRole/{id}")
	public void deleteRoleEntity(@PathVariable int id) {
		deleteRoleServiceImple.deleteRole(id);
	}
	@PostMapping("/saveRole")
	public ResponseEntity<Role> saveRole(@RequestBody Role role){
		Role r1 = roleServiceImple.addRole(role);
		return new ResponseEntity<Role>(r1,HttpStatus.CREATED);
	}

}
