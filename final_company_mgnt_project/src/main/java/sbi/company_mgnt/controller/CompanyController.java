package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Company;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private CreateCompanyServiceImple createCompanyServiceImple;

    @Autowired
    private FetchAllCompanyServiceImple fetchAllCompanyServiceImple;

    @Autowired
    private FetchByIdCompanyServiceImple fetchByIdCompanyServiceImple;

    @Autowired
    private UpdateCompanyServiceImple updateCompanyServiceImple;

    @Autowired
    private DeleteCompanyServiceImple deleteCompanyServiceImple;
    

    public CompanyController(CreateCompanyServiceImple createCompanyServiceImple,
			FetchAllCompanyServiceImple fetchAllCompanyServiceImple,
			FetchByIdCompanyServiceImple fetchByIdCompanyServiceImple,
			UpdateCompanyServiceImple updateCompanyServiceImple, DeleteCompanyServiceImple deleteCompanyServiceImple) {
		super();
		this.createCompanyServiceImple = createCompanyServiceImple;
		this.fetchAllCompanyServiceImple = fetchAllCompanyServiceImple;
		this.fetchByIdCompanyServiceImple = fetchByIdCompanyServiceImple;
		this.updateCompanyServiceImple = updateCompanyServiceImple;
		this.deleteCompanyServiceImple = deleteCompanyServiceImple;
	}

	public CompanyController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Company>> getAllCompanies() {
        return new ResponseEntity<>(
                fetchAllCompanyServiceImple.fetchAllCompanies(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdCompanyServiceImple.fetchCompanyById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Company> saveCompany(@RequestBody Company company) {
        return new ResponseEntity<>(
                createCompanyServiceImple.addCompany(company),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Company> updateCompany(
            @RequestBody Company company,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateCompanyServiceImple.updateCompany(company, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCompany(@PathVariable int id) {
        deleteCompanyServiceImple.deleteCompany(id);
    }
}