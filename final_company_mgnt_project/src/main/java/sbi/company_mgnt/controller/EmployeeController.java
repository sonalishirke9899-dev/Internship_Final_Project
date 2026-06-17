package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Employee;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private CreateEmployeeServiceImple createEmployeeServiceImple;

    @Autowired
    private FetchAllEmployeeServiceImple fetchAllEmployeeServiceImple;

    @Autowired
    private FetchByIdEmployeeServiceImple fetchByIdEmployeeServiceImple;

    @Autowired
    private UpdateEmployeeServiceImple updateEmployeeServiceImple;

    @Autowired
    private DeleteEmployeeServiceImple deleteEmployeeServiceImple;
    

    public EmployeeController() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmployeeController(CreateEmployeeServiceImple createEmployeeServiceImple,
			FetchAllEmployeeServiceImple fetchAllEmployeeServiceImple,
			FetchByIdEmployeeServiceImple fetchByIdEmployeeServiceImple,
			UpdateEmployeeServiceImple updateEmployeeServiceImple,
			DeleteEmployeeServiceImple deleteEmployeeServiceImple) {
		super();
		this.createEmployeeServiceImple = createEmployeeServiceImple;
		this.fetchAllEmployeeServiceImple = fetchAllEmployeeServiceImple;
		this.fetchByIdEmployeeServiceImple = fetchByIdEmployeeServiceImple;
		this.updateEmployeeServiceImple = updateEmployeeServiceImple;
		this.deleteEmployeeServiceImple = deleteEmployeeServiceImple;
	}

	@GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return new ResponseEntity<>(
                fetchAllEmployeeServiceImple.fetchAllEmployees(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdEmployeeServiceImple.fetchEmployeeById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
        return new ResponseEntity<>(
                createEmployeeServiceImple.addEmployee(employee),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @RequestBody Employee employee,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateEmployeeServiceImple.updateEmployee(employee, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable int id) {
        deleteEmployeeServiceImple.deleteEmployee(id);
    }
}