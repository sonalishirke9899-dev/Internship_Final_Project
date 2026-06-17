package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Tracking;
import sbi.company_mgnt.repository.TrackingRepository;
import sbi.company_mgnt.service.CreateTrackingService;

@Service
public class CreateTrackingServiceImple implements CreateTrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    public CreateTrackingServiceImple() {
        super();
    }

    public CreateTrackingServiceImple(TrackingRepository trackingRepository) {
        super();
        this.trackingRepository = trackingRepository;
    }

    @Override
    public Tracking addTracking(Tracking tracking) {

        return trackingRepository.save(tracking);

    }
}