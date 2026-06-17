package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.repository.ProductReviewRepository;
import sbi.company_mgnt.service.FetchAllProductReviewService;

@Service
public class FetchAllProductReviewServiceImple
        implements FetchAllProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public FetchAllProductReviewServiceImple() {
        super();
    }

    public FetchAllProductReviewServiceImple(
            ProductReviewRepository productReviewRepository) {
        super();
        this.productReviewRepository = productReviewRepository;
    }

    @Override
    public List<ProductReview> fetchAllProductReviews() {
        return productReviewRepository.findAll();
    }
}