package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}
