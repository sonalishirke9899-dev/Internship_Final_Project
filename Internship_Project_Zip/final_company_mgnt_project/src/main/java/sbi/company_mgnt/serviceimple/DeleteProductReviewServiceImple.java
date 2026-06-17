package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.ProductReviewRepository;
import sbi.company_mgnt.service.DeleteProductReviewService;

@Service
public class DeleteProductReviewServiceImple
        implements DeleteProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public DeleteProductReviewServiceImple() {
        super();
    }

    public DeleteProductReviewServiceImple(
            ProductReviewRepository productReviewRepository) {
        super();
        this.productReviewRepository = productReviewRepository;
    }

    @Override
    public void deleteProductReview(int id) {
        productReviewRepository.deleteById(id);
    }
}