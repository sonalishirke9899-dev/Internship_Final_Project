package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.BrandRepository;
import sbi.company_mgnt.service.DeleteBrandService;

@Service
public class DeleteBrandServiceImple implements DeleteBrandService {

    @Autowired
    private BrandRepository brandRepository;
    

    public DeleteBrandServiceImple(BrandRepository brandRepository) {
		super();
		this.brandRepository = brandRepository;
	}


	public DeleteBrandServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteBrand(int id) {
        brandRepository.deleteById(id);
    }
}