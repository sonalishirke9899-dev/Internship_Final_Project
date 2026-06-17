package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.StateRepository;
import sbi.company_mgnt.service.DeleteStateService;

@Service
public class DeleteStateServiceImple implements DeleteStateService {

	@Autowired
	private StateRepository stateRepository;

	public DeleteStateServiceImple() {
		super();
	}

	public DeleteStateServiceImple(StateRepository stateRepository) {
		super();
		this.stateRepository = stateRepository;
	}

	@Override
	public void deleteState(int id) {

		stateRepository.deleteById(id);

	}
}