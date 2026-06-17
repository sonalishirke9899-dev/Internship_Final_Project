package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Brand;
import sbi.company_mgnt.repository.BrandRepository;
import sbi.company_mgnt.service.FetchAllBrandService;

@Service
public class FetchAllBrandServiceImple implements FetchAllBrandService {

    @Autowired
    private BrandRepository brandRepository;
    

    public FetchAllBrandServiceImple(BrandRepository brandRepository) {
		super();
		this.brandRepository = brandRepository;
	}


	public FetchAllBrandServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Brand> fetchAllBrands() {
        return brandRepository.findAll();
    }
}