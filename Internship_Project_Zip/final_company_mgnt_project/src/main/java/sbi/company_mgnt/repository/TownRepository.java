package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sbi.company_mgnt.entity.Town;

public interface TownRepository extends JpaRepository<Town, Integer> {

}