package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.repository.OrdersRepository;
import sbi.company_mgnt.service.FetchAllOrdersService;

@Service
public class FetchAllOrdersServiceImple implements FetchAllOrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    public FetchAllOrdersServiceImple() {
        super();
    }

    public FetchAllOrdersServiceImple(OrdersRepository ordersRepository) {
        super();
        this.ordersRepository = ordersRepository;
    }

    @Override
    public List<Orders> fetchAllOrders() {
        return ordersRepository.findAll();
    }
}