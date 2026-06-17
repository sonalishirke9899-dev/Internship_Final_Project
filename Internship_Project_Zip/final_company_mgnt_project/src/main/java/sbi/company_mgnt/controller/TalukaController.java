package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sbi.company_mgnt.entity.Taluka;
import sbi.company_mgnt.serviceimple.CreateTalukaServiceImple;
import sbi.company_mgnt.serviceimple.DeleteTalukaServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllTalukaServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdTalukaServiceImple;
import sbi.company_mgnt.serviceimple.UpdateTalukaServiceImple;

@RestController
@RequestMapping("/Taluka")
public class TalukaController {

	@Autowired
	private CreateTalukaServiceImple createTalukaServiceImple;

	@Autowired
	private UpdateTalukaServiceImple updateTalukaServiceImple;

	@Autowired
	private DeleteTalukaServiceImple deleteTalukaServiceImple;

	@Autowired
	private FetchByIdTalukaServiceImple fetchByIdTalukaServiceImple;

	@Autowired
	private FetchAllTalukaServiceImple fetchAllTalukaServiceImple;

	@GetMapping("/allTalukas")
	public ResponseEntity<List<Taluka>> getAllTalukas() {

		List<Taluka> talukas = fetchAllTalukaServiceImple.fetchAllTalukas();

		return new ResponseEntity<List<Taluka>>(talukas, HttpStatus.OK);
	}

	@GetMapping("/singleTaluka/{id}")
	public ResponseEntity<Taluka> getTalukaById(@PathVariable int id) {

		Taluka taluka = fetchByIdTalukaServiceImple.fetchTalukaById(id);

		return new ResponseEntity<Taluka>(taluka, HttpStatus.OK);
	}

	@PostMapping("/saveTaluka")
	public ResponseEntity<Taluka> saveTaluka(@RequestBody Taluka taluka) {

		Taluka t1 = createTalukaServiceImple.addTaluka(taluka);

		return new ResponseEntity<Taluka>(t1, HttpStatus.CREATED);
	}

	@PutMapping("/updateTaluka/{id}")
	public ResponseEntity<Taluka> updateTaluka(
			@RequestBody Taluka taluka,
			@PathVariable int id) {

		Taluka t1 = updateTalukaServiceImple.updateTaluka(taluka, id);

		return new ResponseEntity<Taluka>(t1, HttpStatus.CREATED);
	}

	@DeleteMapping("/deleteTaluka/{id}")
	public void deleteTaluka(@PathVariable int id) {

		deleteTalukaServiceImple.deleteTaluka(id);

	}
}