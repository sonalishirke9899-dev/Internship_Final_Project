package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Dept;
import sbi.company_mgnt.serviceimple.CreateDeptServiceImple;
import sbi.company_mgnt.serviceimple.DeleteDeptServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllDeptServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdDeptServiceImple;
import sbi.company_mgnt.serviceimple.UpdateDeptServiceImple;

@RestController
@RequestMapping("/dept")
public class DeptController {

    @Autowired
    private CreateDeptServiceImple createDeptServiceImple;

    @Autowired
    private UpdateDeptServiceImple updateDeptServiceImple;

    @Autowired
    private DeleteDeptServiceImple deleteDeptServiceImple;

    @Autowired
    private FetchByIdDeptServiceImple fetchByIdDeptServiceImple;

    @Autowired
    private FetchAllDeptServiceImple fetchAllDeptServiceImple;
    

    public DeptController() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DeptController(CreateDeptServiceImple createDeptServiceImple, UpdateDeptServiceImple updateDeptServiceImple,
			DeleteDeptServiceImple deleteDeptServiceImple, FetchByIdDeptServiceImple fetchByIdDeptServiceImple,
			FetchAllDeptServiceImple fetchAllDeptServiceImple) {
		super();
		this.createDeptServiceImple = createDeptServiceImple;
		this.updateDeptServiceImple = updateDeptServiceImple;
		this.deleteDeptServiceImple = deleteDeptServiceImple;
		this.fetchByIdDeptServiceImple = fetchByIdDeptServiceImple;
		this.fetchAllDeptServiceImple = fetchAllDeptServiceImple;
	}

	@GetMapping("/allDept")
    public ResponseEntity<List<Dept>> getAllDept(){

        List<Dept> deptList = fetchAllDeptServiceImple.fetchAllDept();

        return new ResponseEntity<>(deptList,HttpStatus.OK);
    }

    @GetMapping("/singleDept/{id}")
    public ResponseEntity<Dept> getDeptById(@PathVariable int id){

        Dept d1 = fetchByIdDeptServiceImple.fetchDeptById(id);

        return new ResponseEntity<>(d1,HttpStatus.OK);
    }

    @PostMapping("/saveDept")
    public ResponseEntity<Dept> saveDept(@RequestBody Dept dept){

        Dept d1 = createDeptServiceImple.addDept(dept);

        return new ResponseEntity<>(d1,HttpStatus.CREATED);
    }

    @PutMapping("/updateDept/{id}")
    public ResponseEntity<Dept> updateDept(
            @RequestBody Dept dept,
            @PathVariable int id){

        Dept d1 = updateDeptServiceImple.updateDept(dept,id);

        return new ResponseEntity<>(d1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteDept/{id}")
    public void deleteDept(@PathVariable int id){

        deleteDeptServiceImple.deleteDept(id);
    }
}