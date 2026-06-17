package sbi.company_mgnt.repository;

import sbi.company_mgnt.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager, Integer> {

}
