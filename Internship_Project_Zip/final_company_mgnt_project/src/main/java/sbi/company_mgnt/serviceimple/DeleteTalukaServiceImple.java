package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.TalukaRepository;
import sbi.company_mgnt.service.DeleteTalukaService;

@Service
public class DeleteTalukaServiceImple implements DeleteTalukaService {

	@Autowired
	private TalukaRepository talukaRepository;

	@Override
	public void deleteTaluka(int id) {

		talukaRepository.deleteById(id);

	}
}