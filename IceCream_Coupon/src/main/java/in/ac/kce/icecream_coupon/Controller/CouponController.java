package in.ac.kce.icecream_coupon.Controller;

import in.ac.kce.icecream_coupon.Model.Coupon;
import in.ac.kce.icecream_coupon.Service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coupon")

public class CouponController {
    private CouponService couponService;

    @Autowired
    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping("/add")
    public ResponseEntity<Coupon> addCoupon(@RequestBody Coupon coupon) {
        return new ResponseEntity<>(couponService.addCoupon(coupon), HttpStatus.CREATED);
    }
    @GetMapping("/find/{couponCode}")
    public ResponseEntity<Coupon> findCoupon(@PathVariable String couponCode) {
        return new ResponseEntity<>(couponService.findCoupon(couponCode),HttpStatus.ACCEPTED);
    }

    @PostMapping("/update")
    public ResponseEntity<Coupon> Update(@RequestBody Coupon coupon) {
        return new ResponseEntity<>(couponService.updateCoupon(coupon), HttpStatus.ACCEPTED);
    }
    @GetMapping("/find")
    public ResponseEntity<List<Coupon>> findAll() {
        return new ResponseEntity<>(couponService.findAll(),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Coupon> deleteCoupon(@PathVariable String id) {
        return new ResponseEntity<>(couponService.deleteCoupon(id),HttpStatus.FOUND);
    }
}
