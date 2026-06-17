package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Taluka;
import sbi.company_mgnt.repository.TalukaRepository;
import sbi.company_mgnt.service.FetchByIdTalukaService;

@Service
public class FetchByIdTalukaServiceImple implements FetchByIdTalukaService {

	@Autowired
	private TalukaRepository talukaRepository;

	@Override
	public Taluka fetchTalukaById(int id) {

		return talukaRepository.findById(id).get();

	}
}