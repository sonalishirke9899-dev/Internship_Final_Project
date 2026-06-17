package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.District;
import sbi.company_mgnt.repository.DistrictRepository;
import sbi.company_mgnt.service.CreateDistrictService;

@Service
public class CreateDistrictServiceImple implements CreateDistrictService{

	@Autowired
	private DistrictRepository districtRepository;

	public CreateDistrictServiceImple() {
		super();
	}

	public CreateDistrictServiceImple(DistrictRepository districtRepository) {
		super();
		this.districtRepository = districtRepository;
	}

	@Override
	public District addDistrict(District district) {

		return districtRepository.save(district);

	}
}