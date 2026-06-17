package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.COD;
import sbi.company_mgnt.repository.CODRepository;
import sbi.company_mgnt.service.UpdateCODService;

@Service
public class UpdateCODServiceImple implements UpdateCODService {

	@Autowired
	private CODRepository codRepository;

	public UpdateCODServiceImple() {
		super();
	}

	public UpdateCODServiceImple(CODRepository codRepository) {
		super();
		this.codRepository = codRepository;
	}

	@Override
	public COD updateCOD(COD cod, int id) {

		COD c1 = codRepository.findById(id).get();

		c1.setAmount(cod.getAmount());
		c1.setUser(cod.getUser());

		return codRepository.save(c1);
	}
}