package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.State;
import sbi.company_mgnt.repository.StateRepository;
import sbi.company_mgnt.service.FetchAllStateService;

@Service
public class FetchAllStateServiceImple implements FetchAllStateService {

	@Autowired
	private StateRepository stateRepository;

	public FetchAllStateServiceImple() {
		super();
	}

	public FetchAllStateServiceImple(StateRepository stateRepository) {
		super();
		this.stateRepository = stateRepository;
	}

	@Override
	public List<State> fetchAllStates() {

		return stateRepository.findAll();

	}
}