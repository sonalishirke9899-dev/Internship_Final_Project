package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.User;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private CreateUserServiceImple createUserServiceImple;

    @Autowired
    private FetchAllUserServiceImple fetchAllUserServiceImple;

    @Autowired
    private FetchByIdUserServiceImple fetchByIdUserServiceImple;

    @Autowired
    private UpdateUserServiceImple updateUserServiceImple;

    @Autowired
    private DeleteUserServiceImple deleteUserServiceImple;
    

    public UserController(CreateUserServiceImple createUserServiceImple,
			FetchAllUserServiceImple fetchAllUserServiceImple, FetchByIdUserServiceImple fetchByIdUserServiceImple,
			UpdateUserServiceImple updateUserServiceImple, DeleteUserServiceImple deleteUserServiceImple) {
		super();
		this.createUserServiceImple = createUserServiceImple;
		this.fetchAllUserServiceImple = fetchAllUserServiceImple;
		this.fetchByIdUserServiceImple = fetchByIdUserServiceImple;
		this.updateUserServiceImple = updateUserServiceImple;
		this.deleteUserServiceImple = deleteUserServiceImple;
	}

	public UserController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(
                fetchAllUserServiceImple.fetchAllUsers(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdUserServiceImple.fetchUserById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<User> saveUser(@RequestBody User user) {
        return new ResponseEntity<>(
                createUserServiceImple.addUser(user),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateUser(
            @RequestBody User user,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateUserServiceImple.updateUser(user, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable int id) {
        deleteUserServiceImple.deleteUser(id);
    }
}