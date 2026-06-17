package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Taluka;
import sbi.company_mgnt.repository.TalukaRepository;
import sbi.company_mgnt.service.FetchAllTalukaService;

@Service
public class FetchAllTalukaServiceImple implements FetchAllTalukaService {

	@Autowired
	private TalukaRepository talukaRepository;

	@Override
	public List<Taluka> fetchAllTalukas() {

		return talukaRepository.findAll();

	}
}