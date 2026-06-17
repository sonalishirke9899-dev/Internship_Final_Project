package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Admin;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CreateAdminServiceImple createAdminServiceImple;

    @Autowired
    private FetchAllAdminServiceImple fetchAllAdminServiceImple;

    @Autowired
    private FetchByIdAdminServiceImple fetchByIdAdminServiceImple;

    @Autowired
    private UpdateAdminServiceImple updateAdminServiceImple;

    @Autowired
    private DeleteAdminServiceImple deleteAdminServiceImple;
    

    public AdminController(CreateAdminServiceImple createAdminServiceImple,
			FetchAllAdminServiceImple fetchAllAdminServiceImple, FetchByIdAdminServiceImple fetchByIdAdminServiceImple,
			UpdateAdminServiceImple updateAdminServiceImple, DeleteAdminServiceImple deleteAdminServiceImple) {
		super();
		this.createAdminServiceImple = createAdminServiceImple;
		this.fetchAllAdminServiceImple = fetchAllAdminServiceImple;
		this.fetchByIdAdminServiceImple = fetchByIdAdminServiceImple;
		this.updateAdminServiceImple = updateAdminServiceImple;
		this.deleteAdminServiceImple = deleteAdminServiceImple;
	}

	public AdminController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return new ResponseEntity<>(
                fetchAllAdminServiceImple.fetchAllAdmins(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdAdminServiceImple.fetchAdminById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Admin> saveAdmin(@RequestBody Admin admin) {
        return new ResponseEntity<>(
                createAdminServiceImple.addAdmin(admin),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Admin> updateAdmin(
            @RequestBody Admin admin,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateAdminServiceImple.updateAdmin(admin, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAdmin(@PathVariable int id) {
        deleteAdminServiceImple.deleteAdmin(id);
    }
}