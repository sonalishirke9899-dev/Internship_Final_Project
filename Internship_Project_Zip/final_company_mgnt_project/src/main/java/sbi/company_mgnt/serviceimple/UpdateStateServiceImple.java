package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.State;
import sbi.company_mgnt.repository.StateRepository;
import sbi.company_mgnt.service.UpdateStateService;

@Service
public class UpdateStateServiceImple implements UpdateStateService {

	@Autowired
	private StateRepository stateRepository;

	public UpdateStateServiceImple() {
		super();
	}

	public UpdateStateServiceImple(StateRepository stateRepository) {
		super();
		this.stateRepository = stateRepository;
	}

	@Override
	public State updateState(State state, int id) {

		State s1 = stateRepository.findById(id).get();

		s1.setName(state.getName());
		s1.setDistricts(state.getDistricts());

		return stateRepository.save(s1);
	}
}