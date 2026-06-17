package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Address;

public interface FetchByIdAddressService {

    Address fetchAddressById(int id);

}