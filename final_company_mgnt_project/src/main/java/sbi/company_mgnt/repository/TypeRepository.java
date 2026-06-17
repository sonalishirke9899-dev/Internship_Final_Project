package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sbi.company_mgnt.entity.Type;

public interface TypeRepository extends JpaRepository<Type, Integer> {

}
