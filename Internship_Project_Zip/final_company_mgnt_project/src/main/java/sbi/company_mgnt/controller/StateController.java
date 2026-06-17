package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.State;
import sbi.company_mgnt.serviceimple.CreateStateServiceImple;
import sbi.company_mgnt.serviceimple.DeleteStateServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllStateServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdStateServiceImple;
import sbi.company_mgnt.serviceimple.UpdateStateServiceImple;

@RestController
@RequestMapping("/state")
public class StateController {

	@Autowired
	private CreateStateServiceImple createStateServiceImple;

	@Autowired
	private UpdateStateServiceImple updateStateServiceImple;

	@Autowired
	private DeleteStateServiceImple deleteStateServiceImple;

	@Autowired
	private FetchByIdStateServiceImple fetchByIdStateServiceImple;

	@Autowired
	private FetchAllStateServiceImple fetchAllStateServiceImple;

	public StateController() {
		super();
	}

	public StateController(CreateStateServiceImple createStateServiceImple,
			UpdateStateServiceImple updateStateServiceImple,
			DeleteStateServiceImple deleteStateServiceImple,
			FetchByIdStateServiceImple fetchByIdStateServiceImple,
			FetchAllStateServiceImple fetchAllStateServiceImple) {

		super();
		this.createStateServiceImple = createStateServiceImple;
		this.updateStateServiceImple = updateStateServiceImple;
		this.deleteStateServiceImple = deleteStateServiceImple;
		this.fetchByIdStateServiceImple = fetchByIdStateServiceImple;
		this.fetchAllStateServiceImple = fetchAllStateServiceImple;
	}

	@GetMapping("/allStates")
	public ResponseEntity<List<State>> getAllStates() {

		List<State> list =
				fetchAllStateServiceImple.fetchAllStates();

		return new ResponseEntity<List<State>>(list, HttpStatus.OK);
	}

	@GetMapping("/singleState/{id}")
	public ResponseEntity<State> getStateById(@PathVariable int id) {

		State state =
				fetchByIdStateServiceImple.fetchStateById(id);

		return new ResponseEntity<State>(state, HttpStatus.OK);
	}

	@PostMapping("/saveState")
	public ResponseEntity<State> saveState(
			@RequestBody State state) {

		State s1 =
				createStateServiceImple.addState(state);

		return new ResponseEntity<State>(s1, HttpStatus.CREATED);
	}

	@PutMapping("/updateState/{id}")
	public ResponseEntity<State> updateState(
			@RequestBody State state,
			@PathVariable int id) {

		State s1 =
				updateStateServiceImple.updateState(state, id);

		return new ResponseEntity<State>(s1, HttpStatus.CREATED);
	}

	@DeleteMapping("/deleteState/{id}")
	public void deleteState(@PathVariable int id) {

		deleteStateServiceImple.deleteState(id);

	}
}