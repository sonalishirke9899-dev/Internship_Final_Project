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
	private FetchAllCODServiceImple fetchAllCODServiceImple;

	@Autowired
	private FetchByIdCODServiceImple fetchByIdCODServiceImple;

	@Autowired
	private UpdateCODServiceImple updateCODServiceImple;

	@Autowired
	private DeleteCODServiceImple deleteCODServiceImple;

	public CODController() {
		super();
	}

	public CODController(
			CreateCODServiceImple createCODServiceImple,
			FetchAllCODServiceImple fetchAllCODServiceImple,
			FetchByIdCODServiceImple fetchByIdCODServiceImple,
			UpdateCODServiceImple updateCODServiceImple,
			DeleteCODServiceImple deleteCODServiceImple) {

		super();
		this.createCODServiceImple = createCODServiceImple;
		this.fetchAllCODServiceImple = fetchAllCODServiceImple;
		this.fetchByIdCODServiceImple = fetchByIdCODServiceImple;
		this.updateCODServiceImple = updateCODServiceImple;
		this.deleteCODServiceImple = deleteCODServiceImple;
	}

	@GetMapping("/all")
	public ResponseEntity<List<COD>> getAllCODs() {
		List<COD> list = fetchAllCODServiceImple.fetchAllCODs();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<COD> getCODById(@PathVariable int id) {
		COD cod = fetchByIdCODServiceImple.fetchCODById(id);
		return new ResponseEntity<>(cod, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<COD> saveCOD(@RequestBody COD cod) {
		COD c1 = createCODServiceImple.addCOD(cod);
		return new ResponseEntity<>(c1, HttpStatus.CREATED);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<COD> updateCOD(
			@RequestBody COD cod,
			@PathVariable int id) {

		COD c1 = updateCODServiceImple.updateCOD(cod, id);
		return new ResponseEntity<>(c1, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteCOD(@PathVariable int id) {
		deleteCODServiceImple.deleteCOD(id);
	}
}