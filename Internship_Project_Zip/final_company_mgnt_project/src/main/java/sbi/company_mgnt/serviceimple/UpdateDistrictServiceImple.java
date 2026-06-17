package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.District;
import sbi.company_mgnt.repository.DistrictRepository;
import sbi.company_mgnt.service.UpdateDistrictService;

@Service
public class UpdateDistrictServiceImple implements UpdateDistrictService{

	@Autowired
	private DistrictRepository districtRepository;

	public UpdateDistrictServiceImple() {
		super();
	}

	public UpdateDistrictServiceImple(DistrictRepository districtRepository) {
		super();
		this.districtRepository = districtRepository;
	}

	@Override
	public District updateDistrict(District district, int id) {

		District d1 = districtRepository.findById(id).get();

		d1.setName(district.getName());
		d1.setTalukas(district.getTalukas());
		d1.setState(district.getState());

		return districtRepository.save(d1);
	}
}