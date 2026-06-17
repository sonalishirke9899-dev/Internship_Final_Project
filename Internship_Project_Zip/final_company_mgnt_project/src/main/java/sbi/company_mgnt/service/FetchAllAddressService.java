package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Address;

public interface FetchAllAddressService {

    List<Address> fetchAllAddresses();

}