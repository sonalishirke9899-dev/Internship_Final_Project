package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Owner;
import sbi.company_mgnt.serviceimple.CreateOwnerServiceImple;
import sbi.company_mgnt.serviceimple.DeleteOwnerServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllOwnerServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdOwnerServiceImple;
import sbi.company_mgnt.serviceimple.UpdateOwnerServiceImple;

@RestController
@RequestMapping("/owner")
public class OwnerController {

    @Autowired
    private CreateOwnerServiceImple createOwnerServiceImple;

    @Autowired
    private FetchAllOwnerServiceImple fetchAllOwnerServiceImple;

    @Autowired
    private FetchByIdOwnerServiceImple fetchByIdOwnerServiceImple;

    @Autowired
    private UpdateOwnerServiceImple updateOwnerServiceImple;

    @Autowired
    private DeleteOwnerServiceImple deleteOwnerServiceImple;

    // Default Constructor
    public OwnerController() {
        super();
    }

    // Parameterized Constructor
    public OwnerController(
            CreateOwnerServiceImple createOwnerServiceImple,
            FetchAllOwnerServiceImple fetchAllOwnerServiceImple,
            FetchByIdOwnerServiceImple fetchByIdOwnerServiceImple,
            UpdateOwnerServiceImple updateOwnerServiceImple,
            DeleteOwnerServiceImple deleteOwnerServiceImple) {

        super();
        this.createOwnerServiceImple = createOwnerServiceImple;
        this.fetchAllOwnerServiceImple = fetchAllOwnerServiceImple;
        this.fetchByIdOwnerServiceImple = fetchByIdOwnerServiceImple;
        this.updateOwnerServiceImple = updateOwnerServiceImple;
        this.deleteOwnerServiceImple = deleteOwnerServiceImple;
    }

    @GetMapping("/allOwners")
    public ResponseEntity<List<Owner>> getAllOwners() {

        List<Owner> ownerList = fetchAllOwnerServiceImple.fetchAllOwners();

        return new ResponseEntity<List<Owner>>(
                ownerList,
                HttpStatus.OK);
    }

    @GetMapping("/singleOwner/{id}")
    public ResponseEntity<Owner> getOwnerById(@PathVariable int id) {

        Owner owner = fetchByIdOwnerServiceImple.fetchOwnerById(id);

        return new ResponseEntity<Owner>(
                owner,
                HttpStatus.OK);
    }

    @PostMapping("/saveOwner")
    public ResponseEntity<Owner> saveOwner(
            @RequestBody Owner owner) {

        Owner o1 = createOwnerServiceImple.addOwner(owner);

        return new ResponseEntity<Owner>(
                o1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateOwner/{id}")
    public ResponseEntity<Owner> updateOwner(
            @RequestBody Owner owner,
            @PathVariable int id) {

        Owner o1 = updateOwnerServiceImple.updateOwner(owner, id);

        return new ResponseEntity<Owner>(
                o1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteOwner/{id}")
    public void deleteOwner(@PathVariable int id) {

        deleteOwnerServiceImple.deleteOwner(id);
    }
}