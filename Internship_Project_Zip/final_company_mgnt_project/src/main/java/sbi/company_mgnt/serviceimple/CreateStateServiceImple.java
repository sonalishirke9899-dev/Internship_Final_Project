package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.State;
import sbi.company_mgnt.repository.StateRepository;
import sbi.company_mgnt.service.CreateStateService;

@Service
public class CreateStateServiceImple implements CreateStateService {

	@Autowired
	private StateRepository stateRepository;

	public CreateStateServiceImple() {
		super();
	}

	public CreateStateServiceImple(StateRepository stateRepository) {
		super();
		this.stateRepository = stateRepository;
	}

	@Override
	public State addState(State state) {
		return stateRepository.save(state);
	}
}