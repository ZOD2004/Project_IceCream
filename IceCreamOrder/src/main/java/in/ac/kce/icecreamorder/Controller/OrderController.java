package in.ac.kce.icecreamorder.Controller;

import in.ac.kce.icecreamorder.Model.Order;
import in.ac.kce.icecreamorder.Repository.OrderRepository;
import in.ac.kce.icecreamorder.Service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/add")
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        return new ResponseEntity<>(orderService.addOrder(order), HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Order> findById(@PathVariable Integer id) {
        return new ResponseEntity<>(orderService.findById(id),HttpStatus.FOUND);
    }

    @GetMapping("/find")
    public ResponseEntity<List<Order>> findAll() {
        return new ResponseEntity<>(orderService.findAll(),HttpStatus.FOUND);
    }
}
