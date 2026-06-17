package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Product;
import sbi.company_mgnt.repository.ProductRepository;
import sbi.company_mgnt.service.CreateProductService;

@Service
public class CreateProductServiceImple implements CreateProductService {

    @Autowired
    private ProductRepository productRepository;
    

    public CreateProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


	public CreateProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
}