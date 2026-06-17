package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Address;

public interface UpdateAddressService {

    Address updateAddress(Address address, int id);

}