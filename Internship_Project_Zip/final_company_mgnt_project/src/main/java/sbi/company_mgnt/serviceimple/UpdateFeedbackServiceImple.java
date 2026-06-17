package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Feedback;
import sbi.company_mgnt.repository.FeedbackRepository;
import sbi.company_mgnt.service.UpdateFeedbackService;

@Service
public class UpdateFeedbackServiceImple implements UpdateFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public UpdateFeedbackServiceImple() {
        super();
    }

    public UpdateFeedbackServiceImple(FeedbackRepository feedbackRepository) {
        super();
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public Feedback updateFeedback(Feedback feedback, int id) {

        Feedback f1 = feedbackRepository.findById(id).get();

        f1.setcQuery(feedback.getcQuery());
        f1.setaResponses(feedback.getaResponses());

        return feedbackRepository.save(f1);
    }
}