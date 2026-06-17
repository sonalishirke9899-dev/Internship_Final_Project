package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.District;
import sbi.company_mgnt.serviceimple.CreateDistrictServiceImple;
import sbi.company_mgnt.serviceimple.DeleteDistrictServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllDistrictServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdDistrictServiceImple;
import sbi.company_mgnt.serviceimple.UpdateDistrictServiceImple;

@RestController
@RequestMapping("/district")
public class DistrictController {

	@Autowired
	private CreateDistrictServiceImple createDistrictServiceImple;

	@Autowired
	private UpdateDistrictServiceImple updateDistrictServiceImple;

	@Autowired
	private DeleteDistrictServiceImple deleteDistrictServiceImple;

	@Autowired
	private FetchByIdDistrictServiceImple fetchByIdDistrictServiceImple;

	@Autowired
	private FetchAllDistrictServiceImple fetchAllDistrictServiceImple;

	public DistrictController() {
		super();
	}

	public DistrictController(
			CreateDistrictServiceImple createDistrictServiceImple,
			UpdateDistrictServiceImple updateDistrictServiceImple,
			DeleteDistrictServiceImple deleteDistrictServiceImple,
			FetchByIdDistrictServiceImple fetchByIdDistrictServiceImple,
			FetchAllDistrictServiceImple fetchAllDistrictServiceImple) {

		super();
		this.createDistrictServiceImple = createDistrictServiceImple;
		this.updateDistrictServiceImple = updateDistrictServiceImple;
		this.deleteDistrictServiceImple = deleteDistrictServiceImple;
		this.fetchByIdDistrictServiceImple = fetchByIdDistrictServiceImple;
		this.fetchAllDistrictServiceImple = fetchAllDistrictServiceImple;
	}

	@GetMapping("/allDistricts")
	public ResponseEntity<List<District>> getAllDistricts() {

		List<District> list =
				fetchAllDistrictServiceImple.fetchAllDistricts();

		return new ResponseEntity<List<District>>(list,HttpStatus.OK);
	}

	@GetMapping("/singleDistrict/{id}")
	public ResponseEntity<District> getDistrictById(
			@PathVariable int id) {

		District district =
				fetchByIdDistrictServiceImple.fetchDistrictById(id);

		return new ResponseEntity<District>(district,HttpStatus.OK);
	}

	@PostMapping("/saveDistrict")
	public ResponseEntity<District> saveDistrict(
			@RequestBody District district) {

		District d1 =
				createDistrictServiceImple.addDistrict(district);

		return new ResponseEntity<District>(d1,HttpStatus.CREATED);
	}

	@PutMapping("/updateDistrict/{id}")
	public ResponseEntity<District> updateDistrict(
			@RequestBody District district,
			@PathVariable int id) {

		District d1 =
				updateDistrictServiceImple.updateDistrict(district,id);

		return new ResponseEntity<District>(d1,HttpStatus.CREATED);
	}

	@DeleteMapping("/deleteDistrict/{id}")
	public void deleteDistrict(@PathVariable int id) {

		deleteDistrictServiceImple.deleteDistrict(id);

	}
}