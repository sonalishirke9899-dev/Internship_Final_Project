package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.ShippingDetails;

public interface FetchByIdShippingDetailsService {

    ShippingDetails fetchShippingDetailsById(int id);

}