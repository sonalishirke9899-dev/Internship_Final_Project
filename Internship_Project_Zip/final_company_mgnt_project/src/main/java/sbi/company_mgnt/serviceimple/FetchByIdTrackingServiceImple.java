package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Tracking;
import sbi.company_mgnt.repository.TrackingRepository;
import sbi.company_mgnt.service.FetchByIdTrackingService;

@Service
public class FetchByIdTrackingServiceImple implements FetchByIdTrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    @Override
    public Tracking fetchTrackingById(int id) {

        return trackingRepository.findById(id).get();

    }
}