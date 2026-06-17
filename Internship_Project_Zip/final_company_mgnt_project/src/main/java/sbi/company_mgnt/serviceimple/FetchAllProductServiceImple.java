package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Product;
import sbi.company_mgnt.repository.ProductRepository;
import sbi.company_mgnt.service.FetchAllProductService;

@Service
public class FetchAllProductServiceImple implements FetchAllProductService {

    @Autowired
    private ProductRepository productRepository;
    

    public FetchAllProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


	public FetchAllProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Product> fetchAllProducts() {
        return productRepository.findAll();
    }
}