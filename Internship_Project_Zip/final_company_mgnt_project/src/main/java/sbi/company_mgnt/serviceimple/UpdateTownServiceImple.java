package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Town;
import sbi.company_mgnt.repository.TownRepository;
import sbi.company_mgnt.service.UpdateTownService;

@Service
public class UpdateTownServiceImple implements UpdateTownService {

	@Autowired
	private TownRepository townRepository;

	@Override
	public Town updateTown(Town town, int id) {

		Town t1 = townRepository.findById(id).get();

		t1.setName(town.getName());
		

		return townRepository.save(t1);
	}
}