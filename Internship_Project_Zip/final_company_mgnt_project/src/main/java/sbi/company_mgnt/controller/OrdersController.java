package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Orders;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    @Autowired
    private CreateOrdersServiceImple createOrdersServiceImple;

    @Autowired
    private UpdateOrdersServiceImple updateOrdersServiceImple;

    @Autowired
    private DeleteOrdersServiceImple deleteOrdersServiceImple;

    @Autowired
    private FetchByIdOrdersServiceImple fetchByIdOrdersServiceImple;

    @Autowired
    private FetchAllOrdersServiceImple fetchAllOrdersServiceImple;

    @GetMapping("/allOrders")
    public ResponseEntity<List<Orders>>
    getAllOrders() {

        List<Orders> list =
                fetchAllOrdersServiceImple
                        .fetchAllOrders();

        return new ResponseEntity<>(
                list,
                HttpStatus.OK);
    }

    @GetMapping("/singleOrder/{id}")
    public ResponseEntity<Orders>
    getOrderById(
            @PathVariable int id) {

        Orders o1 =
                fetchByIdOrdersServiceImple
                        .fetchOrdersById(id);

        return new ResponseEntity<>(
                o1,
                HttpStatus.OK);
    }

    @PostMapping("/saveOrder")
    public ResponseEntity<Orders>
    saveOrder(
            @RequestBody Orders orders) {

        Orders o1 =
                createOrdersServiceImple
                        .addOrders(orders);

        return new ResponseEntity<>(
                o1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateOrder/{id}")
    public ResponseEntity<Orders>
    updateOrder(
            @RequestBody Orders orders,
            @PathVariable int id) {

        Orders o1 =
                updateOrdersServiceImple
                        .updateOrders(orders, id);

        return new ResponseEntity<>(
                o1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteOrder/{id}")
    public void deleteOrder(
            @PathVariable int id) {

        deleteOrdersServiceImple
                .deleteOrders(id);
    }
}