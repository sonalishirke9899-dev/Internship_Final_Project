package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.FeedbackRepository;
import sbi.company_mgnt.service.DeleteFeedbackService;

@Service
public class DeleteFeedbackServiceImple implements DeleteFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public DeleteFeedbackServiceImple() {
        super();
    }

    public DeleteFeedbackServiceImple(FeedbackRepository feedbackRepository) {
        super();
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public void deleteFeedback(int id) {

        feedbackRepository.deleteById(id);

    }
}