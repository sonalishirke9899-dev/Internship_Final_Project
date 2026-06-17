package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.District;
import sbi.company_mgnt.repository.DistrictRepository;
import sbi.company_mgnt.service.FetchByIdDistrictService;

@Service
public class FetchByIdDistrictServiceImple implements FetchByIdDistrictService{

	@Autowired
	private DistrictRepository districtRepository;

	public FetchByIdDistrictServiceImple() {
		super();
	}

	public FetchByIdDistrictServiceImple(DistrictRepository districtRepository) {
		super();
		this.districtRepository = districtRepository;
	}

	@Override
	public District fetchDistrictById(int id) {

		return districtRepository.findById(id).get();

	}
}