package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.ShippingDetails;
import sbi.company_mgnt.serviceimple.CreateShippingDetailsServiceImple;
import sbi.company_mgnt.serviceimple.DeleteShippingDetailsServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllShippingDetailsServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdShippingDetailsServiceImple;
import sbi.company_mgnt.serviceimple.UpdateShippingDetailsServiceImple;

@RestController
@RequestMapping("/shippingDetails")
public class ShippingDetailsController {

    @Autowired
    private CreateShippingDetailsServiceImple createShippingDetailsServiceImple;

    @Autowired
    private UpdateShippingDetailsServiceImple updateShippingDetailsServiceImple;

    @Autowired
    private DeleteShippingDetailsServiceImple deleteShippingDetailsServiceImple;

    @Autowired
    private FetchByIdShippingDetailsServiceImple fetchByIdShippingDetailsServiceImple;

    @Autowired
    private FetchAllShippingDetailsServiceImple fetchAllShippingDetailsServiceImple;

    public ShippingDetailsController() {
        super();
    }

    public ShippingDetailsController(
            CreateShippingDetailsServiceImple createShippingDetailsServiceImple,
            UpdateShippingDetailsServiceImple updateShippingDetailsServiceImple,
            DeleteShippingDetailsServiceImple deleteShippingDetailsServiceImple,
            FetchByIdShippingDetailsServiceImple fetchByIdShippingDetailsServiceImple,
            FetchAllShippingDetailsServiceImple fetchAllShippingDetailsServiceImple) {

        super();
        this.createShippingDetailsServiceImple = createShippingDetailsServiceImple;
        this.updateShippingDetailsServiceImple = updateShippingDetailsServiceImple;
        this.deleteShippingDetailsServiceImple = deleteShippingDetailsServiceImple;
        this.fetchByIdShippingDetailsServiceImple = fetchByIdShippingDetailsServiceImple;
        this.fetchAllShippingDetailsServiceImple = fetchAllShippingDetailsServiceImple;
    }

    @GetMapping("/allShippingDetails")
    public ResponseEntity<List<ShippingDetails>> getAllShippingDetails() {

        List<ShippingDetails> list =
                fetchAllShippingDetailsServiceImple.fetchAllShippingDetails();

        return new ResponseEntity<List<ShippingDetails>>(list, HttpStatus.OK);
    }

    @GetMapping("/singleShippingDetails/{id}")
    public ResponseEntity<ShippingDetails> getShippingDetailsById(@PathVariable int id) {

        ShippingDetails s1 =
                fetchByIdShippingDetailsServiceImple.fetchShippingDetailsById(id);

        return new ResponseEntity<ShippingDetails>(s1, HttpStatus.OK);
    }

    @PutMapping("/updateShippingDetails/{id}")
    public ResponseEntity<ShippingDetails> updateShippingDetails(
            @RequestBody ShippingDetails shippingDetails,
            @PathVariable int id) {

        ShippingDetails s1 =
                updateShippingDetailsServiceImple.updateShippingDetails(shippingDetails, id);

        return new ResponseEntity<ShippingDetails>(s1, HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteShippingDetails/{id}")
    public void deleteShippingDetails(@PathVariable int id) {

        deleteShippingDetailsServiceImple.deleteShippingDetails(id);

    }

    @PostMapping("/saveShippingDetails")
    public ResponseEntity<ShippingDetails> saveShippingDetails(
            @RequestBody ShippingDetails shippingDetails) {

        ShippingDetails s1 =
                createShippingDetailsServiceImple.addShippingDetails(shippingDetails);

        return new ResponseEntity<ShippingDetails>(s1, HttpStatus.CREATED);
    }
}