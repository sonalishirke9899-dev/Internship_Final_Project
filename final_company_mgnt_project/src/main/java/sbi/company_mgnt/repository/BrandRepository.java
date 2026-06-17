package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Brand;

public interface BrandRepository extends JpaRepository<Brand, Integer> {

}
