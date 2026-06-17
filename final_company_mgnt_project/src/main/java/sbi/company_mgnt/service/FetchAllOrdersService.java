package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Orders;

public interface FetchAllOrdersService {

    List<Orders> fetchAllOrders();

}