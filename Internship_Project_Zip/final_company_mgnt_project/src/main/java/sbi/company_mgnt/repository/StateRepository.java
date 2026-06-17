package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.State;

public interface StateRepository extends JpaRepository<State, Integer>{

}