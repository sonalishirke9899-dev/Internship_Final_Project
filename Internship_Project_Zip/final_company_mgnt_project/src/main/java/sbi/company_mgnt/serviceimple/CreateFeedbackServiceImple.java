package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Feedback;
import sbi.company_mgnt.repository.FeedbackRepository;
import sbi.company_mgnt.service.CreateFeedbackService;

@Service
public class CreateFeedbackServiceImple implements CreateFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public CreateFeedbackServiceImple() {
        super();
    }

    public CreateFeedbackServiceImple(FeedbackRepository feedbackRepository) {
        super();
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public Feedback addFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }
}