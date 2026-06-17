package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.repository.OrdersRepository;
import sbi.company_mgnt.service.UpdateOrdersService;

@Service
public class UpdateOrdersServiceImple implements UpdateOrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    public UpdateOrdersServiceImple() {
        super();
    }

    public UpdateOrdersServiceImple(OrdersRepository ordersRepository) {
        super();
        this.ordersRepository = ordersRepository;
    }

    @Override
    public Orders updateOrders(Orders orders, int id) {

        Orders o1 = ordersRepository.findById(id).get();

        o1.setName(orders.getName());
        o1.setProducts(orders.getProducts());
        o1.setPaymentMode(orders.getPaymentMode());
        o1.setShippingDetails(orders.getShippingDetails());
        o1.setInvoices(orders.getInvoices());
        o1.setTrackings(orders.getTrackings());

        return ordersRepository.save(o1);
    }
}