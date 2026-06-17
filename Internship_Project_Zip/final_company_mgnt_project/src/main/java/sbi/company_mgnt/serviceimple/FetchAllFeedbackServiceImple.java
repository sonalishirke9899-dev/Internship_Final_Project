package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Feedback;
import sbi.company_mgnt.repository.FeedbackRepository;
import sbi.company_mgnt.service.FetchAllFeedbackService;

@Service
public class FetchAllFeedbackServiceImple implements FetchAllFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public FetchAllFeedbackServiceImple() {
        super();
    }

    public FetchAllFeedbackServiceImple(FeedbackRepository feedbackRepository) {
        super();
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public List<Feedback> fetchAllFeedbacks() {

        return feedbackRepository.findAll();

    }
}