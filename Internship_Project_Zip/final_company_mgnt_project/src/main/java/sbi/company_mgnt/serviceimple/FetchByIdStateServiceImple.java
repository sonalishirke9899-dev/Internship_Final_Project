package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.State;
import sbi.company_mgnt.repository.StateRepository;
import sbi.company_mgnt.service.FetchByIdStateService;

@Service
public class FetchByIdStateServiceImple implements FetchByIdStateService {

	@Autowired
	private StateRepository stateRepository;

	public FetchByIdStateServiceImple() {
		super();
	}

	public FetchByIdStateServiceImple(StateRepository stateRepository) {
		super();
		this.stateRepository = stateRepository;
	}

	@Override
	public State fetchStateById(int id) {

		return stateRepository.findById(id).get();

	}
}