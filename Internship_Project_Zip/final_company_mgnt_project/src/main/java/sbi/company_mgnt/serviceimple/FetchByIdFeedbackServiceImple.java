package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Feedback;
import sbi.company_mgnt.repository.FeedbackRepository;
import sbi.company_mgnt.service.FetchByIdFeedbackService;

@Service
public class FetchByIdFeedbackServiceImple implements FetchByIdFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public FetchByIdFeedbackServiceImple() {
        super();
    }

    public FetchByIdFeedbackServiceImple(FeedbackRepository feedbackRepository) {
        super();
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public Feedback fetchFeedbackById(int id) {

        return feedbackRepository.findById(id).get();

    }
}