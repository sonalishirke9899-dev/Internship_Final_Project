package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Feedback;

public interface FetchAllFeedbackService {

    List<Feedback> fetchAllFeedbacks();

}