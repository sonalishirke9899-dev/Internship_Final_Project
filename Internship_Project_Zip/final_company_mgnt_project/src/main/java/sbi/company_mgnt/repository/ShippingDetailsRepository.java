package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.ShippingDetails;

public interface ShippingDetailsRepository extends JpaRepository<ShippingDetails, Integer> {

}