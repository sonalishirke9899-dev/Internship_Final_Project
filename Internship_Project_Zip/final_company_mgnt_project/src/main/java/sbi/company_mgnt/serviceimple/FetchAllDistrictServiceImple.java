package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.District;
import sbi.company_mgnt.repository.DistrictRepository;
import sbi.company_mgnt.service.FetchAllDistrictService;

@Service
public class FetchAllDistrictServiceImple implements FetchAllDistrictService{

	@Autowired
	private DistrictRepository districtRepository;

	public FetchAllDistrictServiceImple() {
		super();
	}

	public FetchAllDistrictServiceImple(DistrictRepository districtRepository) {
		super();
		this.districtRepository = districtRepository;
	}

	@Override
	public List<District> fetchAllDistricts() {

		return districtRepository.findAll();

	}
}