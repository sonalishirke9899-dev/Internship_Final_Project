package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.ProductReview;

public interface ProductReviewRepository extends JpaRepository<ProductReview, Integer> {

}