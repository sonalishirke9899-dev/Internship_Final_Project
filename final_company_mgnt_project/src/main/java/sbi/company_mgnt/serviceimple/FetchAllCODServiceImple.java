package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.COD;
import sbi.company_mgnt.repository.CODRepository;
import sbi.company_mgnt.service.FetchAllCODService;

@Service
public class FetchAllCODServiceImple implements FetchAllCODService {

	@Autowired
	private CODRepository codRepository;

	public FetchAllCODServiceImple() {
		super();
	}

	public FetchAllCODServiceImple(CODRepository codRepository) {
		super();
		this.codRepository = codRepository;
	}

	@Override
	public List<COD> fetchAllCODs() {
		return codRepository.findAll();
	}
}