package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Town;
import sbi.company_mgnt.repository.TownRepository;
import sbi.company_mgnt.service.FetchAllTownService;

@Service
public class FetchAllTownServiceImple implements FetchAllTownService {

	@Autowired
	private TownRepository townRepository;

	@Override
	public List<Town> fetchAllTowns() {

		return townRepository.findAll();

	}
}