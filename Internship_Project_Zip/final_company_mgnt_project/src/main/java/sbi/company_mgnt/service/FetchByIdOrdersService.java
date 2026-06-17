package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Orders;

public interface FetchByIdOrdersService {

    Orders fetchOrdersById(int id);

}