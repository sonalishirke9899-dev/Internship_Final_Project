package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.repository.OrdersRepository;
import sbi.company_mgnt.service.CreateOrdersService;

@Service
public class CreateOrdersServiceImple
        implements CreateOrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    public CreateOrdersServiceImple() {
        super();
    }

    public CreateOrdersServiceImple(
            OrdersRepository ordersRepository) {
        super();
        this.ordersRepository = ordersRepository;
    }

    @Override
    public Orders addOrders(Orders orders) {
        return ordersRepository.save(orders);
    }
}