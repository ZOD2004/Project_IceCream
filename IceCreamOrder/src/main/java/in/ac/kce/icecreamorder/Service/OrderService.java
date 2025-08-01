package in.ac.kce.icecreamorder.Service;

import in.ac.kce.icecreamorder.DTO.Coupon;
import in.ac.kce.icecreamorder.DTO.IceCream;
import in.ac.kce.icecreamorder.Feign.CouponFeign;
import in.ac.kce.icecreamorder.Feign.IceCreamFeign;
import in.ac.kce.icecreamorder.Model.Order;
import in.ac.kce.icecreamorder.Repository.OrderRepository;
import in.ac.kce.icecreamorder.Util.OrderNotFoundException;
import in.ac.kce.icecreamorder.Util.QuantityNotEnoughException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private OrderRepository orderRepository;
    private CouponFeign couponFeign;
    private IceCreamFeign iceCreamFeign;

    public OrderService(OrderRepository orderRepository,IceCreamFeign iceCreamFeign,CouponFeign couponFeign) {
        this.orderRepository = orderRepository;
        this.iceCreamFeign = iceCreamFeign;
        this.couponFeign = couponFeign;
    }
    public Order addOrder(Order order) {

        Coupon coupon = couponFeign.findCoupon(order.getCoupon_code()).getBody();
        IceCream iceCream = iceCreamFeign.findIceCreamByName(order.getIcecream_name()).getBody();

        if(iceCream.getQuantity() >= order.getQuantity()){
            order.setPrice((iceCream.getPrice() * order.getQuantity()) - coupon.getDiscount());
            return orderRepository.save(order);
        }
        else{
            throw new QuantityNotEnoughException(order.getQuantity()+" is not there order less than "+ iceCream.getQuantity());
        }


    }

    public Order findById(Integer id) {
        Optional<Order> order =  orderRepository.findById(id);
        if (order.isPresent()) {
            return order.get();
        }
        else{
            throw new OrderNotFoundException("Order not found with id: " + id);
        }
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
