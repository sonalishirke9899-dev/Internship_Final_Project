package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sbi.company_mgnt.entity.Country;

public interface CountryRepository extends JpaRepository<Country, Integer>{

}