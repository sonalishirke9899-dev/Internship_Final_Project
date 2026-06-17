package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
