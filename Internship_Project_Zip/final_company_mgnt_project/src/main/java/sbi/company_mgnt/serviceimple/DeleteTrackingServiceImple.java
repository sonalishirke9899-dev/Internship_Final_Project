package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.TrackingRepository;
import sbi.company_mgnt.service.DeleteTrackingService;

@Service
public class DeleteTrackingServiceImple implements DeleteTrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    @Override
    public void deleteTracking(int id) {

        trackingRepository.deleteById(id);

    }
}