package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.COD;
import sbi.company_mgnt.repository.CODRepository;
import sbi.company_mgnt.service.FetchByIdCODService;

@Service
public class FetchByIdCODServiceImple implements FetchByIdCODService {

	@Autowired
	private CODRepository codRepository;

	public FetchByIdCODServiceImple() {
		super();
	}

	public FetchByIdCODServiceImple(CODRepository codRepository) {
		super();
		this.codRepository = codRepository;
	}

	@Override
	public COD fetchCODById(int id) {
		return codRepository.findById(id).get();
	}
}