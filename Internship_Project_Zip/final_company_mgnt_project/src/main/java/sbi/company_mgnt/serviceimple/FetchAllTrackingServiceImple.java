package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Tracking;
import sbi.company_mgnt.repository.TrackingRepository;
import sbi.company_mgnt.service.FetchAllTrackingService;

@Service
public class FetchAllTrackingServiceImple implements FetchAllTrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    @Override
    public List<Tracking> fetchAllTrackings() {

        return trackingRepository.findAll();

    }
}