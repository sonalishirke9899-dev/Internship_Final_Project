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

import sbi.company_mgnt.entity.Town;
import sbi.company_mgnt.serviceimple.CreateTownServiceImple;
import sbi.company_mgnt.serviceimple.DeleteTownServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllTownServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdTownServiceImple;
import sbi.company_mgnt.serviceimple.UpdateTownServiceImple;

@RestController
@RequestMapping("/Town")
public class TownController {

	@Autowired
	private CreateTownServiceImple createTownServiceImple;

	@Autowired
	private UpdateTownServiceImple updateTownServiceImple;

	@Autowired
	private DeleteTownServiceImple deleteTownServiceImple;

	@Autowired
	private FetchByIdTownServiceImple fetchByIdTownServiceImple;

	@Autowired
	private FetchAllTownServiceImple fetchAllTownServiceImple;

	@GetMapping("/allTowns")
	public ResponseEntity<List<Town>> getAllTowns() {

		List<Town> towns = fetchAllTownServiceImple.fetchAllTowns();

		return new ResponseEntity<List<Town>>(towns, HttpStatus.OK);
	}

	@GetMapping("/singleTown/{id}")
	public ResponseEntity<Town> getTownById(@PathVariable int id) {

		Town town = fetchByIdTownServiceImple.fetchTownById(id);

		return new ResponseEntity<Town>(town, HttpStatus.OK);
	}

	@PostMapping("/saveTown")
	public ResponseEntity<Town> saveTown(@RequestBody Town town) {

		Town t1 = createTownServiceImple.addTown(town);

		return new ResponseEntity<Town>(t1, HttpStatus.CREATED);
	}

	@PutMapping("/updateTown/{id}")
	public ResponseEntity<Town> updateTown(
			@RequestBody Town town,
			@PathVariable int id) {

		Town t1 = updateTownServiceImple.updateTown(town, id);

		return new ResponseEntity<Town>(t1, HttpStatus.CREATED);
	}

	@DeleteMapping("/deleteTown/{id}")
	public void deleteTown(@PathVariable int id) {

		deleteTownServiceImple.deleteTown(id);

	}
}