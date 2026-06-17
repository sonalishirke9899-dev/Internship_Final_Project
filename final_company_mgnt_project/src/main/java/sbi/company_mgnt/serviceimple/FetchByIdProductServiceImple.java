package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Product;
import sbi.company_mgnt.repository.ProductRepository;
import sbi.company_mgnt.service.FetchByIdProductService;

@Service
public class FetchByIdProductServiceImple implements FetchByIdProductService {

    @Autowired
    private ProductRepository productRepository;
    

    public FetchByIdProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


	public FetchByIdProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Product fetchProductById(int id) {
        return productRepository.findById(id).get();
    }
}