package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sbi.company_mgnt.entity.CompanyResponse;

public interface CompanyResponseRepository extends JpaRepository<CompanyResponse, Integer> {

}