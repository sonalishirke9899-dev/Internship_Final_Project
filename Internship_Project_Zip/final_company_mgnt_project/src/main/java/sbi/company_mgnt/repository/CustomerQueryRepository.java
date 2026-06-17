package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sbi.company_mgnt.entity.CustomerQuery;

public interface CustomerQueryRepository extends JpaRepository<CustomerQuery, Integer> {

}