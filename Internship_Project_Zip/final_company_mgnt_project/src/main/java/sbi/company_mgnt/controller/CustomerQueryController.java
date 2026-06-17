package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.CustomerQuery;
import sbi.company_mgnt.serviceimple.CreateCustomerQueryServiceImple;
import sbi.company_mgnt.serviceimple.DeleteCustomerQueryServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllCustomerQueryServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdCustomerQueryServiceImple;
import sbi.company_mgnt.serviceimple.UpdateCustomerQueryServiceImple;

@RestController
@RequestMapping("/CustomerQuery")
public class CustomerQueryController {

	@Autowired
	private CreateCustomerQueryServiceImple createCustomerQueryServiceImple;

	@Autowired
	private UpdateCustomerQueryServiceImple updateCustomerQueryServiceImple;

	@Autowired
	private DeleteCustomerQueryServiceImple deleteCustomerQueryServiceImple;

	@Autowired
	private FetchByIdCustomerQueryServiceImple fetchByIdCustomerQueryServiceImple;

	@Autowired
	private FetchAllCustomerQueryServiceImple fetchAllCustomerQueryServiceImple;

	@GetMapping("/allCustomerQueries")
	public ResponseEntity<List<CustomerQuery>> getAllCustomerQueries() {

		return new ResponseEntity<>(
				fetchAllCustomerQueryServiceImple.fetchAllCustomerQueries(),
				HttpStatus.OK);
	}

	@GetMapping("/singleCustomerQuery/{id}")
	public ResponseEntity<CustomerQuery> getCustomerQueryById(@PathVariable int id) {

		return new ResponseEntity<>(
				fetchByIdCustomerQueryServiceImple.fetchCustomerQueryById(id),
				HttpStatus.OK);
	}

	@PostMapping("/saveCustomerQuery")
	public ResponseEntity<CustomerQuery> saveCustomerQuery(@RequestBody CustomerQuery customerQuery) {

		return new ResponseEntity<>(
				createCustomerQueryServiceImple.addCustomerQuery(customerQuery),
				HttpStatus.CREATED);
	}

	@PutMapping("/updateCustomerQuery/{id}")
	public ResponseEntity<CustomerQuery> updateCustomerQuery(
			@RequestBody CustomerQuery customerQuery,
			@PathVariable int id) {

		return new ResponseEntity<>(
				updateCustomerQueryServiceImple.updateCustomerQuery(customerQuery, id),
				HttpStatus.CREATED);
	}

	@DeleteMapping("/deleteCustomerQuery/{id}")
	public void deleteCustomerQuery(@PathVariable int id) {

		deleteCustomerQueryServiceImple.deleteCustomerQuery(id);
	}
}