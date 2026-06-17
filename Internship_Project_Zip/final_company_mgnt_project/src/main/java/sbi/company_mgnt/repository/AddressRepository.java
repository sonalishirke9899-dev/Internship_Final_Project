package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}