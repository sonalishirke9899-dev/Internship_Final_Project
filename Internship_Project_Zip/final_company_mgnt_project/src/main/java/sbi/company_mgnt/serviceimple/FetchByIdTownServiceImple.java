package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Town;
import sbi.company_mgnt.repository.TownRepository;
import sbi.company_mgnt.service.FetchByIdTownService;

@Service
public class FetchByIdTownServiceImple implements FetchByIdTownService {

	@Autowired
	private TownRepository townRepository;

	@Override
	public Town fetchTownById(int id) {

		return townRepository.findById(id).get();

	}
}