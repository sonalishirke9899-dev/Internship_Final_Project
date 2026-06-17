package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Manager;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/manager")
public class ManagerController {

    @Autowired
    private CreateManagerServiceImple createManagerServiceImple;

    @Autowired
    private FetchAllManagerServiceImple fetchAllManagerServiceImple;

    @Autowired
    private FetchByIdManagerServiceImple fetchByIdManagerServiceImple;

    @Autowired
    private UpdateManagerServiceImple updateManagerServiceImple;

    @Autowired
    private DeleteManagerServiceImple deleteManagerServiceImple;
    
    

    public ManagerController(CreateManagerServiceImple createManagerServiceImple,
			FetchAllManagerServiceImple fetchAllManagerServiceImple,
			FetchByIdManagerServiceImple fetchByIdManagerServiceImple,
			UpdateManagerServiceImple updateManagerServiceImple, DeleteManagerServiceImple deleteManagerServiceImple) {
		super();
		this.createManagerServiceImple = createManagerServiceImple;
		this.fetchAllManagerServiceImple = fetchAllManagerServiceImple;
		this.fetchByIdManagerServiceImple = fetchByIdManagerServiceImple;
		this.updateManagerServiceImple = updateManagerServiceImple;
		this.deleteManagerServiceImple = deleteManagerServiceImple;
	}

	public ManagerController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Manager>> getAllManagers() {
        return new ResponseEntity<>(
                fetchAllManagerServiceImple.fetchAllManagers(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Manager> getManagerById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdManagerServiceImple.fetchManagerById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Manager> saveManager(@RequestBody Manager manager) {
        return new ResponseEntity<>(
                createManagerServiceImple.addManager(manager),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Manager> updateManager(
            @RequestBody Manager manager,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateManagerServiceImple.updateManager(manager, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteManager(@PathVariable int id) {
        deleteManagerServiceImple.deleteManager(id);
    }
}