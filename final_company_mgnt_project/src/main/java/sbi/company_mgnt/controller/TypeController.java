package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.serviceimple.CreateTypeServiceImple;
import sbi.company_mgnt.serviceimple.DeleteTypeServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllTypeServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdTypeServiceImple;
import sbi.company_mgnt.serviceimple.UpdateTypeServiceImple;

@RestController
@RequestMapping("/type")
public class TypeController {

    @Autowired
    private CreateTypeServiceImple createTypeServiceImple;

    @Autowired
    private FetchAllTypeServiceImple fetchAllTypeServiceImple;

    @Autowired
    private FetchByIdTypeServiceImple fetchByIdTypeServiceImple;

    @Autowired
    private UpdateTypeServiceImple updateTypeServiceImple;

    @Autowired
    private DeleteTypeServiceImple deleteTypeServiceImple;
    

    public TypeController(CreateTypeServiceImple createTypeServiceImple,
			FetchAllTypeServiceImple fetchAllTypeServiceImple, FetchByIdTypeServiceImple fetchByIdTypeServiceImple,
			UpdateTypeServiceImple updateTypeServiceImple, DeleteTypeServiceImple deleteTypeServiceImple) {
		super();
		this.createTypeServiceImple = createTypeServiceImple;
		this.fetchAllTypeServiceImple = fetchAllTypeServiceImple;
		this.fetchByIdTypeServiceImple = fetchByIdTypeServiceImple;
		this.updateTypeServiceImple = updateTypeServiceImple;
		this.deleteTypeServiceImple = deleteTypeServiceImple;
	}

	public TypeController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Type>> getAllTypes() {
        List<Type> list = fetchAllTypeServiceImple.fetchAllTypes();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Type> getTypeById(@PathVariable int id) {
        Type type = fetchByIdTypeServiceImple.fetchTypeById(id);
        return new ResponseEntity<>(type, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Type> saveType(@RequestBody Type type) {
        Type t1 = createTypeServiceImple.addType(type);
        return new ResponseEntity<>(t1, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Type> updateType(
            @RequestBody Type type,
            @PathVariable int id) {

        Type t1 = updateTypeServiceImple.updateType(type, id);
        return new ResponseEntity<>(t1, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteType(@PathVariable int id) {
        deleteTypeServiceImple.deleteType(id);
    }
}