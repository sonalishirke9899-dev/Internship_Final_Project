package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Dept;

public interface DeptRepository extends JpaRepository<Dept, Integer> {

}
