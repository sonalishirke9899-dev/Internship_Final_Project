package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.UPI;

public interface UPIRepository extends JpaRepository<UPI, Integer> {

}