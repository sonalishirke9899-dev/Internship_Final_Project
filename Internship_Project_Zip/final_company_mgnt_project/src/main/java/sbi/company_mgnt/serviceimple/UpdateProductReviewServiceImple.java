package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.repository.ProductReviewRepository;
import sbi.company_mgnt.service.UpdateProductReviewService;

@Service
public class UpdateProductReviewServiceImple
        implements UpdateProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public UpdateProductReviewServiceImple() {
        super();
    }

    public UpdateProductReviewServiceImple(
            ProductReviewRepository productReviewRepository) {
        super();
        this.productReviewRepository = productReviewRepository;
    }

    @Override
    public ProductReview updateProductReview(
            ProductReview productReview, int id) {

        ProductReview pr1 =
                productReviewRepository.findById(id).get();

        pr1.setReview(productReview.getReview());
        pr1.setProduct(productReview.getProduct());

        return productReviewRepository.save(pr1);
    }
}