package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.DistrictRepository;
import sbi.company_mgnt.service.DeleteDistrictService;

@Service
public class DeleteDistrictServiceImple implements DeleteDistrictService{

	@Autowired
	private DistrictRepository districtRepository;

	public DeleteDistrictServiceImple() {
		super();
	}

	public DeleteDistrictServiceImple(DistrictRepository districtRepository) {
		super();
		this.districtRepository = districtRepository;
	}

	@Override
	public void deleteDistrict(int id) {

		districtRepository.deleteById(id);

	}
}