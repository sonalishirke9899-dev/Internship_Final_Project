package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Country;
import sbi.company_mgnt.serviceimple.CreateCountryServiceImple;
import sbi.company_mgnt.serviceimple.DeleteCountryServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllCountryServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdCountryServiceImple;
import sbi.company_mgnt.serviceimple.UpdateCountryServiceImple;

@RestController
@RequestMapping("/country")
public class CountryController {

    @Autowired
    private CreateCountryServiceImple createCountryServiceImple;

    @Autowired
    private UpdateCountryServiceImple updateCountryServiceImple;

    @Autowired
    private DeleteCountryServiceImple deleteCountryServiceImple;

    @Autowired
    private FetchByIdCountryServiceImple fetchByIdCountryServiceImple;

    @Autowired
    private FetchAllCountryServiceImple fetchAllCountryServiceImple;

    @GetMapping("/allCountries")
    public ResponseEntity<List<Country>> getAllCountries(){

        List<Country> list =
                fetchAllCountryServiceImple.fetchAllCountries();

        return new ResponseEntity<List<Country>>(list,HttpStatus.OK);
    }

    @GetMapping("/singleCountry/{id}")
    public ResponseEntity<Country> getCountryById(@PathVariable int id){

        Country country =
                fetchByIdCountryServiceImple.fetchCountryById(id);

        return new ResponseEntity<Country>(country,HttpStatus.OK);
    }

    @PostMapping("/saveCountry")
    public ResponseEntity<Country> saveCountry(
            @RequestBody Country country){

        Country c1 =
                createCountryServiceImple.addCountry(country);

        return new ResponseEntity<Country>(c1,HttpStatus.CREATED);
    }

    @PutMapping("/updateCountry/{id}")
    public ResponseEntity<Country> updateCountry(
            @RequestBody Country country,
            @PathVariable int id){

        Country c1 =
                updateCountryServiceImple.updateCountry(country,id);

        return new ResponseEntity<Country>(c1,HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteCountry/{id}")
    public void deleteCountry(@PathVariable int id){

        deleteCountryServiceImple.deleteCountry(id);
    }
}