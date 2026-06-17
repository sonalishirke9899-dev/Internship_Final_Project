package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Feedback;

public interface FetchByIdFeedbackService {

    Feedback fetchFeedbackById(int id);

}