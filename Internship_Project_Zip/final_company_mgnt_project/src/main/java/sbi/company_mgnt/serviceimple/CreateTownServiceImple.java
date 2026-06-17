package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Town;
import sbi.company_mgnt.repository.TownRepository;
import sbi.company_mgnt.service.CreateTownService;

@Service
public class CreateTownServiceImple implements CreateTownService {

	@Autowired
	private TownRepository townRepository;

	@Override
	public Town addTown(Town town) {

		return townRepository.save(town);

	}
}