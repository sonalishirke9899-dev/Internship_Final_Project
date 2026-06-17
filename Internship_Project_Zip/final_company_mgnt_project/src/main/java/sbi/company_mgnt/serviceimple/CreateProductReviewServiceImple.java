package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.repository.ProductReviewRepository;
import sbi.company_mgnt.service.CreateProductReviewService;

@Service
public class CreateProductReviewServiceImple
        implements CreateProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public CreateProductReviewServiceImple() {
        super();
    }

    public CreateProductReviewServiceImple(
            ProductReviewRepository productReviewRepository) {
        super();
        this.productReviewRepository = productReviewRepository;
    }

    @Override
    public ProductReview addProductReview(
            ProductReview productReview) {

        return productReviewRepository.save(productReview);
    }
}