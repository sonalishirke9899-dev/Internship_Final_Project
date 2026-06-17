package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.repository.ProductReviewRepository;
import sbi.company_mgnt.service.FetchByIdProductReviewService;

@Service
public class FetchByIdProductReviewServiceImple
        implements FetchByIdProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public FetchByIdProductReviewServiceImple() {
        super();
    }

    public FetchByIdProductReviewServiceImple(
            ProductReviewRepository productReviewRepository) {
        super();
        this.productReviewRepository = productReviewRepository;
    }

    @Override
    public ProductReview fetchProductReviewById(int id) {
        return productReviewRepository.findById(id).get();
    }
}