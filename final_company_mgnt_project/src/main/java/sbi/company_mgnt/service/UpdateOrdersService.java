package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Orders;

public interface UpdateOrdersService {

    Orders updateOrders(Orders orders, int id);

}