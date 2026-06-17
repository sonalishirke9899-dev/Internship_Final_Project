package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.ShippingDetails;

public interface FetchAllShippingDetailsService {

    List<ShippingDetails> fetchAllShippingDetails();

}