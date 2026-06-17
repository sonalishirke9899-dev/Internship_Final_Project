package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Integer> {

}
