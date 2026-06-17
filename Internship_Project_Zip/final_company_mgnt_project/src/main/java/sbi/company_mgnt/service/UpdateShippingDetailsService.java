package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.ShippingDetails;

public interface UpdateShippingDetailsService {

    ShippingDetails updateShippingDetails(ShippingDetails shippingDetails, int id);

}