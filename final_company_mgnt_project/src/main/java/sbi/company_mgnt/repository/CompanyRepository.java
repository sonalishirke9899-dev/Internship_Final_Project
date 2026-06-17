package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Integer> {

}
