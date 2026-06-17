package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Brand;
import sbi.company_mgnt.repository.BrandRepository;
import sbi.company_mgnt.service.CreateBrandService;

@Service
public class CreateBrandServiceImple implements CreateBrandService {

    @Autowired
    private BrandRepository brandRepository;
    

    public CreateBrandServiceImple(BrandRepository brandRepository) {
		super();
		this.brandRepository = brandRepository;
	}


	public CreateBrandServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Brand addBrand(Brand brand) {
        return brandRepository.save(brand);
    }
}