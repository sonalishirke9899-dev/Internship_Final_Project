package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Tracking;

public interface UpdateTrackingService {

    Tracking updateTracking(Tracking tracking, int id);

}