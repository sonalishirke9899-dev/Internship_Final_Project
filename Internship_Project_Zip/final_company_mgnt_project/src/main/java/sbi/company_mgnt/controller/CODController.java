package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.COD;
import sbi.company_mgnt.serviceimple.CreateCODServiceImple;
import sbi.company_mgnt.serviceimple.DeleteCODServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllCODServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdCODServiceImple;
import sbi.company_mgnt.serviceimple.UpdateCODServiceImple;

@RestController
@RequestMapping("/cod")
public class CODController {

    @Autowired
    private CreateCODServiceImple createCODServiceImple;

    @Autowired
    private UpdateCODServiceImple updateCODServiceImple;

    @Autowired
    private DeleteCODServiceImple deleteCODServiceImple;

    @Autowired
    private FetchByIdCODServiceImple fetchByIdCODServiceImple;

    @Autowired
    private FetchAllCODServiceImple fetchAllCODServiceImple;

    public CODController() {
        super();
    }

    public CODController(
            CreateCODServiceImple createCODServiceImple,
            UpdateCODServiceImple updateCODServiceImple,
            DeleteCODServiceImple deleteCODServiceImple,
            FetchByIdCODServiceImple fetchByIdCODServiceImple,
            FetchAllCODServiceImple fetchAllCODServiceImple) {

        super();
        this.createCODServiceImple = createCODServiceImple;
        this.updateCODServiceImple = updateCODServiceImple;
        this.deleteCODServiceImple = deleteCODServiceImple;
        this.fetchByIdCODServiceImple = fetchByIdCODServiceImple;
        this.fetchAllCODServiceImple = fetchAllCODServiceImple;
    }

    @GetMapping("/allCODs")
    public ResponseEntity<List<COD>> getAllCODs() {

        List<COD> list =
                fetchAllCODServiceImple.fetchAllCODs();

        return new ResponseEntity<List<COD>>(
                list,
                HttpStatus.OK);
    }

    @GetMapping("/singleCOD/{id}")
    public ResponseEntity<COD> getCODById(
            @PathVariable int id) {

        COD c1 =
                fetchByIdCODServiceImple.fetchCODById(id);

        return new ResponseEntity<COD>(
                c1,
                HttpStatus.OK);
    }

    @PostMapping("/saveCOD")
    public ResponseEntity<COD> saveCOD(
            @RequestBody COD cod) {

        COD c1 =
                createCODServiceImple.addCOD(cod);

        return new ResponseEntity<COD>(
                c1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateCOD/{id}")
    public ResponseEntity<COD> updateCOD(
            @RequestBody COD cod,
            @PathVariable int id) {

        COD c1 =
                updateCODServiceImple.updateCOD(cod, id);

        return new ResponseEntity<COD>(
                c1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteCOD/{id}")
    public void deleteCOD(
            @PathVariable int id) {

        deleteCODServiceImple.deleteCOD(id);
    }
}