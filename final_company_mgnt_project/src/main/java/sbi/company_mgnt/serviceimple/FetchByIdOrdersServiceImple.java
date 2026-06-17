package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.repository.OrdersRepository;
import sbi.company_mgnt.service.FetchByIdOrdersService;

@Service
public class FetchByIdOrdersServiceImple implements FetchByIdOrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    public FetchByIdOrdersServiceImple() {
        super();
    }

    public FetchByIdOrdersServiceImple(OrdersRepository ordersRepository) {
        super();
        this.ordersRepository = ordersRepository;
    }

    @Override
    public Orders fetchOrdersById(int id) {
        return ordersRepository.findById(id).get();
    }
}