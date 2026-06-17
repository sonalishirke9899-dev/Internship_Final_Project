package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Feedback;
import sbi.company_mgnt.serviceimple.CreateFeedbackServiceImple;
import sbi.company_mgnt.serviceimple.DeleteFeedbackServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllFeedbackServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdFeedbackServiceImple;
import sbi.company_mgnt.serviceimple.UpdateFeedbackServiceImple;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private CreateFeedbackServiceImple createFeedbackServiceImple;

    @Autowired
    private UpdateFeedbackServiceImple updateFeedbackServiceImple;

    @Autowired
    private DeleteFeedbackServiceImple deleteFeedbackServiceImple;

    @Autowired
    private FetchByIdFeedbackServiceImple fetchByIdFeedbackServiceImple;

    @Autowired
    private FetchAllFeedbackServiceImple fetchAllFeedbackServiceImple;

    public FeedbackController() {
        super();
    }

    public FeedbackController(
            CreateFeedbackServiceImple createFeedbackServiceImple,
            UpdateFeedbackServiceImple updateFeedbackServiceImple,
            DeleteFeedbackServiceImple deleteFeedbackServiceImple,
            FetchByIdFeedbackServiceImple fetchByIdFeedbackServiceImple,
            FetchAllFeedbackServiceImple fetchAllFeedbackServiceImple) {

        super();
        this.createFeedbackServiceImple = createFeedbackServiceImple;
        this.updateFeedbackServiceImple = updateFeedbackServiceImple;
        this.deleteFeedbackServiceImple = deleteFeedbackServiceImple;
        this.fetchByIdFeedbackServiceImple = fetchByIdFeedbackServiceImple;
        this.fetchAllFeedbackServiceImple = fetchAllFeedbackServiceImple;
    }

    @GetMapping("/allFeedbacks")
    public ResponseEntity<List<Feedback>> getAllFeedbacks() {

        List<Feedback> list =
                fetchAllFeedbackServiceImple.fetchAllFeedbacks();

        return new ResponseEntity<List<Feedback>>(list, HttpStatus.OK);
    }

    @GetMapping("/singleFeedback/{id}")
    public ResponseEntity<Feedback> getFeedbackById(
            @PathVariable int id) {

        Feedback feedback =
                fetchByIdFeedbackServiceImple.fetchFeedbackById(id);

        return new ResponseEntity<Feedback>(feedback, HttpStatus.OK);
    }

    @PostMapping("/saveFeedback")
    public ResponseEntity<Feedback> saveFeedback(
            @RequestBody Feedback feedback) {

        Feedback f1 =
                createFeedbackServiceImple.addFeedback(feedback);

        return new ResponseEntity<Feedback>(f1, HttpStatus.CREATED);
    }

    @PutMapping("/updateFeedback/{id}")
    public ResponseEntity<Feedback> updateFeedback(
            @RequestBody Feedback feedback,
            @PathVariable int id) {

        Feedback f1 =
                updateFeedbackServiceImple.updateFeedback(feedback, id);

        return new ResponseEntity<Feedback>(f1, HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteFeedback/{id}")
    public void deleteFeedback(@PathVariable int id) {

        deleteFeedbackServiceImple.deleteFeedback(id);

    }
}