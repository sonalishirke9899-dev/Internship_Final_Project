package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Taluka;
import sbi.company_mgnt.repository.TalukaRepository;
import sbi.company_mgnt.service.CreateTalukaService;

@Service
public class CreateTalukaServiceImple implements CreateTalukaService {

	@Autowired
	private TalukaRepository talukaRepository;

	@Override
	public Taluka addTaluka(Taluka taluka) {
		return talukaRepository.save(taluka);
	}
}