package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Card;

public interface CardRepository
        extends JpaRepository<Card, Integer>{

}