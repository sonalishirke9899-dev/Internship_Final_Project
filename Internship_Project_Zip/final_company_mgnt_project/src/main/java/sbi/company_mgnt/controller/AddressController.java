package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Address;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private CreateAddressServiceImple
            createAddressServiceImple;

    @Autowired
    private UpdateAddressServiceImple
            updateAddressServiceImple;

    @Autowired
    private DeleteAddressServiceImple
            deleteAddressServiceImple;

    @Autowired
    private FetchByIdAddressServiceImple
            fetchByIdAddressServiceImple;

    @Autowired
    private FetchAllAddressServiceImple
            fetchAllAddressServiceImple;

    @GetMapping("/allAddresses")
    public ResponseEntity<List<Address>>
    getAllAddresses() {

        List<Address> addressList =
                fetchAllAddressServiceImple
                        .fetchAllAddresses();

        return new ResponseEntity<>(
                addressList,
                HttpStatus.OK);
    }

    @GetMapping("/singleAddress/{id}")
    public ResponseEntity<Address>
    getAddressById(
            @PathVariable int id) {

        Address a1 =
                fetchByIdAddressServiceImple
                        .fetchAddressById(id);

        return new ResponseEntity<>(
                a1,
                HttpStatus.OK);
    }

    @PostMapping("/saveAddress")
    public ResponseEntity<Address>
    saveAddress(
            @RequestBody Address address) {

        Address a1 =
                createAddressServiceImple
                        .addAddress(address);

        return new ResponseEntity<>(
                a1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateAddress/{id}")
    public ResponseEntity<Address>
    updateAddress(
            @RequestBody Address address,
            @PathVariable int id) {

        Address a1 =
                updateAddressServiceImple
                        .updateAddress(address, id);

        return new ResponseEntity<>(
                a1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteAddress/{id}")
    public void deleteAddress(
            @PathVariable int id) {

        deleteAddressServiceImple
                .deleteAddress(id);
    }
}