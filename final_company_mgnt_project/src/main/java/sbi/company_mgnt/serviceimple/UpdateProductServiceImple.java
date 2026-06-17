package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Product;
import sbi.company_mgnt.repository.ProductRepository;
import sbi.company_mgnt.service.UpdateProductService;

@Service
public class UpdateProductServiceImple implements UpdateProductService {

    @Autowired
    private ProductRepository productRepository;
    

    public UpdateProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


	public UpdateProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Product updateProduct(Product product, int id) {

        Product p1 = productRepository.findById(id).get();

        p1.setName(product.getName());
        p1.setPrice(product.getPrice());
        p1.setBrands(product.getBrands());
        p1.setCategory(product.getCategory());
        p1.setProductReviews(product.getProductReviews());

        return productRepository.save(p1);
    }
}