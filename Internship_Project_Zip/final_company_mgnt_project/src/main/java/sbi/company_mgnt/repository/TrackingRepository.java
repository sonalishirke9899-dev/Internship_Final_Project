package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Tracking;

public interface TrackingRepository extends JpaRepository<Tracking, Integer> {

}