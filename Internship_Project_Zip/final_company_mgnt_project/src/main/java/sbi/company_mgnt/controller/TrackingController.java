package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Tracking;
import sbi.company_mgnt.serviceimple.CreateTrackingServiceImple;
import sbi.company_mgnt.serviceimple.DeleteTrackingServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllTrackingServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdTrackingServiceImple;
import sbi.company_mgnt.serviceimple.UpdateTrackingServiceImple;

@RestController
@RequestMapping("/tracking")
public class TrackingController {

    @Autowired
    private CreateTrackingServiceImple createTrackingServiceImple;

    @Autowired
    private UpdateTrackingServiceImple updateTrackingServiceImple;

    @Autowired
    private DeleteTrackingServiceImple deleteTrackingServiceImple;

    @Autowired
    private FetchByIdTrackingServiceImple fetchByIdTrackingServiceImple;

    @Autowired
    private FetchAllTrackingServiceImple fetchAllTrackingServiceImple;

    public TrackingController() {
        super();
    }

    public TrackingController(
            CreateTrackingServiceImple createTrackingServiceImple,
            UpdateTrackingServiceImple updateTrackingServiceImple,
            DeleteTrackingServiceImple deleteTrackingServiceImple,
            FetchByIdTrackingServiceImple fetchByIdTrackingServiceImple,
            FetchAllTrackingServiceImple fetchAllTrackingServiceImple) {

        super();
        this.createTrackingServiceImple = createTrackingServiceImple;
        this.updateTrackingServiceImple = updateTrackingServiceImple;
        this.deleteTrackingServiceImple = deleteTrackingServiceImple;
        this.fetchByIdTrackingServiceImple = fetchByIdTrackingServiceImple;
        this.fetchAllTrackingServiceImple = fetchAllTrackingServiceImple;
    }

    @GetMapping("/allTrackings")
    public ResponseEntity<List<Tracking>> getAllTrackings() {

        List<Tracking> list =
                fetchAllTrackingServiceImple.fetchAllTrackings();

        return new ResponseEntity<List<Tracking>>(list, HttpStatus.OK);
    }

    @GetMapping("/singleTracking/{id}")
    public ResponseEntity<Tracking> getTrackingById(@PathVariable int id) {

        Tracking t1 =
                fetchByIdTrackingServiceImple.fetchTrackingById(id);

        return new ResponseEntity<Tracking>(t1, HttpStatus.OK);
    }

    @PutMapping("/updateTracking/{id}")
    public ResponseEntity<Tracking> updateTracking(
            @RequestBody Tracking tracking,
            @PathVariable int id) {

        Tracking t1 =
                updateTrackingServiceImple.updateTracking(tracking, id);

        return new ResponseEntity<Tracking>(t1, HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteTracking/{id}")
    public void deleteTracking(@PathVariable int id) {

        deleteTrackingServiceImple.deleteTracking(id);

    }

    @PostMapping("/saveTracking")
    public ResponseEntity<Tracking> saveTracking(
            @RequestBody Tracking tracking) {

        Tracking t1 =
                createTrackingServiceImple.addTracking(tracking);

        return new ResponseEntity<Tracking>(t1, HttpStatus.CREATED);
    }
}