package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.OrdersRepository;
import sbi.company_mgnt.service.DeleteOrdersService;

@Service
public class DeleteOrdersServiceImple implements DeleteOrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    public DeleteOrdersServiceImple() {
        super();
    }

    public DeleteOrdersServiceImple(OrdersRepository ordersRepository) {
        super();
        this.ordersRepository = ordersRepository;
    }

    @Override
    public void deleteOrders(int id) {
        ordersRepository.deleteById(id);
    }
}