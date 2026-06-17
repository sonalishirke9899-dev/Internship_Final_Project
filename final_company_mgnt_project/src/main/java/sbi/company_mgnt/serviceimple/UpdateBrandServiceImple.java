package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Brand;
import sbi.company_mgnt.repository.BrandRepository;
import sbi.company_mgnt.service.UpdateBrandService;

@Service
public class UpdateBrandServiceImple implements UpdateBrandService {

    @Autowired
    private BrandRepository brandRepository;
    

    public UpdateBrandServiceImple(BrandRepository brandRepository) {
		super();
		this.brandRepository = brandRepository;
	}


	public UpdateBrandServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Brand updateBrand(Brand brand, int id) {

        Brand b1 = brandRepository.findById(id).get();

        b1.setName(brand.getName());
        b1.setProducts(brand.getProducts());
        b1.setCategory(brand.getCategory());

        return brandRepository.save(b1);
    }
}