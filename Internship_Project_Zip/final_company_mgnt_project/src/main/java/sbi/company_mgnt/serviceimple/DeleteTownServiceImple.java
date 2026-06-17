package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.TownRepository;
import sbi.company_mgnt.service.DeleteTownService;

@Service
public class DeleteTownServiceImple implements DeleteTownService {

	@Autowired
	private TownRepository townRepository;

	@Override
	public void deleteTown(int id) {

		townRepository.deleteById(id);

	}
}