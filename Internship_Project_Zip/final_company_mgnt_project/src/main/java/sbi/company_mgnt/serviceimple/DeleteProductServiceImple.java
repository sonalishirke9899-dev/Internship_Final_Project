package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.ProductRepository;
import sbi.company_mgnt.service.DeleteProductService;

@Service
public class DeleteProductServiceImple implements DeleteProductService {

    @Autowired
    private ProductRepository productRepository;
    

    public DeleteProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


	public DeleteProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }
}