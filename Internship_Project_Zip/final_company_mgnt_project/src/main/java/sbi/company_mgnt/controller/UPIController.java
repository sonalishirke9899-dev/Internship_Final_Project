package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.UPI;
import sbi.company_mgnt.serviceimple.CreateUPIServiceImple;
import sbi.company_mgnt.serviceimple.DeleteUPIServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllUPIServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdUPIServiceImple;
import sbi.company_mgnt.serviceimple.UpdateUPIServiceImple;

@RestController
@RequestMapping("/upi")
public class UPIController {

    @Autowired
    private CreateUPIServiceImple createUPIServiceImple;

    @Autowired
    private UpdateUPIServiceImple updateUPIServiceImple;

    @Autowired
    private DeleteUPIServiceImple deleteUPIServiceImple;

    @Autowired
    private FetchByIdUPIServiceImple fetchByIdUPIServiceImple;

    @Autowired
    private FetchAllUPIServiceImple fetchAllUPIServiceImple;

    public UPIController() {
        super();
    }

    public UPIController(CreateUPIServiceImple createUPIServiceImple,
                         UpdateUPIServiceImple updateUPIServiceImple,
                         DeleteUPIServiceImple deleteUPIServiceImple,
                         FetchByIdUPIServiceImple fetchByIdUPIServiceImple,
                         FetchAllUPIServiceImple fetchAllUPIServiceImple) {
        super();
        this.createUPIServiceImple = createUPIServiceImple;
        this.updateUPIServiceImple = updateUPIServiceImple;
        this.deleteUPIServiceImple = deleteUPIServiceImple;
        this.fetchByIdUPIServiceImple = fetchByIdUPIServiceImple;
        this.fetchAllUPIServiceImple = fetchAllUPIServiceImple;
    }

    @GetMapping("/allUPIs")
    public ResponseEntity<List<UPI>> getAllUPIs() {

        List<UPI> list = fetchAllUPIServiceImple.fetchAllUPIs();

        return new ResponseEntity<List<UPI>>(list, HttpStatus.OK);
    }

    @GetMapping("/singleUPI/{id}")
    public ResponseEntity<UPI> getUPIById(@PathVariable int id) {

        UPI u1 = fetchByIdUPIServiceImple.fetchUPIById(id);

        return new ResponseEntity<UPI>(u1, HttpStatus.OK);
    }

    @PostMapping("/saveUPI")
    public ResponseEntity<UPI> saveUPI(@RequestBody UPI upi) {

        UPI u1 = createUPIServiceImple.addUPI(upi);

        return new ResponseEntity<UPI>(u1, HttpStatus.CREATED);
    }

    @PutMapping("/updateUPI/{id}")
    public ResponseEntity<UPI> updateUPI(
            @RequestBody UPI upi,
            @PathVariable int id) {

        UPI u1 = updateUPIServiceImple.updateUPI(upi, id);

        return new ResponseEntity<UPI>(u1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteUPI/{id}")
    public void deleteUPI(@PathVariable int id) {

        deleteUPIServiceImple.deleteUPI(id);
    }
}