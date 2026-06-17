package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Taluka;
import sbi.company_mgnt.repository.TalukaRepository;
import sbi.company_mgnt.service.UpdateTalukaService;

@Service
public class UpdateTalukaServiceImple implements UpdateTalukaService {

	@Autowired
	private TalukaRepository talukaRepository;

	@Override
	public Taluka updateTaluka(Taluka taluka, int id) {

		Taluka t1 = talukaRepository.findById(id).get();

		t1.setName(taluka.getName());
		t1.setTowns(taluka.getTowns());
		
		return talukaRepository.save(t1);
	}
}