package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Tracking;

public interface FetchAllTrackingService {

    List<Tracking> fetchAllTrackings();

}