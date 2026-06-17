package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Tracking;
import sbi.company_mgnt.repository.TrackingRepository;
import sbi.company_mgnt.service.UpdateTrackingService;

@Service
public class UpdateTrackingServiceImple implements UpdateTrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    public UpdateTrackingServiceImple() {
        super();
    }

    public UpdateTrackingServiceImple(TrackingRepository trackingRepository) {
        super();
        this.trackingRepository = trackingRepository;
    }

    @Override
    public Tracking updateTracking(Tracking tracking, int id) {

        Tracking t1 = trackingRepository.findById(id).get();

        t1.setId(tracking.getId());

        return trackingRepository.save(t1);
    }
}