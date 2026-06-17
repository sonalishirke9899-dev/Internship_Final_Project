package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

}
