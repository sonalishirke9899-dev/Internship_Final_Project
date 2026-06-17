package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/type")
public class TypeController {

    @Autowired
    private CreateTypeServiceImple createTypeServiceImple;

    @Autowired
    private UpdateTypeServiceImple updateTypeServiceImple;

    @Autowired
    private DeleteTypeServiceImple deleteTypeServiceImple;

    @Autowired
    private FetchByIdTypeServiceImple fetchByIdTypeServiceImple;

    @Autowired
    private FetchAllTypeServiceImple fetchAllTypeServiceImple;

    @GetMapping("/allTypes")
    public ResponseEntity<List<Type>> getAllTypes() {

        List<Type> list =
                fetchAllTypeServiceImple.fetchAllTypes();

        return new ResponseEntity<>(
                list, HttpStatus.OK);
    }

    @GetMapping("/singleType/{id}")
    public ResponseEntity<Type> getTypeById(
            @PathVariable int id) {

        Type t1 =
                fetchByIdTypeServiceImple.fetchTypeById(id);

        return new ResponseEntity<>(
                t1, HttpStatus.OK);
    }

    @PostMapping("/saveType")
    public ResponseEntity<Type> saveType(
            @RequestBody Type type) {

        Type t1 =
                createTypeServiceImple.addType(type);

        return new ResponseEntity<>(
                t1, HttpStatus.CREATED);
    }

    @PutMapping("/updateType/{id}")
    public ResponseEntity<Type> updateType(
            @RequestBody Type type,
            @PathVariable int id) {

        Type t1 =
                updateTypeServiceImple.updateType(type, id);

        return new ResponseEntity<>(
                t1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteType/{id}")
    public void deleteType(
            @PathVariable int id) {

        deleteTypeServiceImple.deleteType(id);
    }
}