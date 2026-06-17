package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.ProductReview;

public interface UpdateProductReviewService {

    ProductReview updateProductReview(
            ProductReview productReview, int id);

}