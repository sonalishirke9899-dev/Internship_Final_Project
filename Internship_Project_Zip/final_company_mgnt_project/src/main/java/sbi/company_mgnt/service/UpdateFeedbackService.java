package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Feedback;

public interface UpdateFeedbackService {

    Feedback updateFeedback(Feedback feedback,int id);

}