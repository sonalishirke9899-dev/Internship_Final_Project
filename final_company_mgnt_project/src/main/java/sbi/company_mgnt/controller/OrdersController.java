package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.serviceimple.CreateOrdersServiceImple;
import sbi.company_mgnt.serviceimple.DeleteOrdersServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllOrdersServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdOrdersServiceImple;
import sbi.company_mgnt.serviceimple.UpdateOrdersServiceImple;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    @Autowired
    private CreateOrdersServiceImple createOrdersServiceImple;

    @Autowired
    private FetchAllOrdersServiceImple fetchAllOrdersServiceImple;

    @Autowired
    private FetchByIdOrdersServiceImple fetchByIdOrdersServiceImple;

    @Autowired
    private UpdateOrdersServiceImple updateOrdersServiceImple;

    @Autowired
    private DeleteOrdersServiceImple deleteOrdersServiceImple;

    public OrdersController() {
        super();
    }

    public OrdersController(
            CreateOrdersServiceImple createOrdersServiceImple,
            FetchAllOrdersServiceImple fetchAllOrdersServiceImple,
            FetchByIdOrdersServiceImple fetchByIdOrdersServiceImple,
            UpdateOrdersServiceImple updateOrdersServiceImple,
            DeleteOrdersServiceImple deleteOrdersServiceImple) {

        super();
        this.createOrdersServiceImple = createOrdersServiceImple;
        this.fetchAllOrdersServiceImple = fetchAllOrdersServiceImple;
        this.fetchByIdOrdersServiceImple = fetchByIdOrdersServiceImple;
        this.updateOrdersServiceImple = updateOrdersServiceImple;
        this.deleteOrdersServiceImple = deleteOrdersServiceImple;
    }

    @GetMapping("/allOrders")
    public ResponseEntity<List<Orders>> getAllOrders() {

        List<Orders> list = fetchAllOrdersServiceImple.fetchAllOrders();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singleOrder/{id}")
    public ResponseEntity<Orders> getOrderById(@PathVariable int id) {

        Orders orders = fetchByIdOrdersServiceImple.fetchOrdersById(id);

        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @PostMapping("/saveOrder")
    public ResponseEntity<Orders> saveOrder(@RequestBody Orders orders) {

        Orders o1 = createOrdersServiceImple.addOrders(orders);

        return new ResponseEntity<>(o1, HttpStatus.CREATED);
    }

    @PutMapping("/updateOrder/{id}")
    public ResponseEntity<Orders> updateOrder(
            @RequestBody Orders orders,
            @PathVariable int id) {

        Orders o1 = updateOrdersServiceImple.updateOrders(orders, id);

        return new ResponseEntity<>(o1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteOrder/{id}")
    public void deleteOrder(@PathVariable int id) {

        deleteOrdersServiceImple.deleteOrders(id);
    }
}