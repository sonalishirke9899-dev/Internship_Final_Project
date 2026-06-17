package sbi.company_mgnt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

}