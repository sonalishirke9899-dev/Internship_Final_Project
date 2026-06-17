package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Brand;
import sbi.company_mgnt.repository.BrandRepository;
import sbi.company_mgnt.service.FetchByIdBrandService;

@Service
public class FetchByIdBrandServiceImple implements FetchByIdBrandService {

    @Autowired
    private BrandRepository brandRepository;
    

    public FetchByIdBrandServiceImple(BrandRepository brandRepository) {
		super();
		this.brandRepository = brandRepository;
	}


	public FetchByIdBrandServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Brand fetchBrandById(int id) {
        return brandRepository.findById(id).get();
    }
}