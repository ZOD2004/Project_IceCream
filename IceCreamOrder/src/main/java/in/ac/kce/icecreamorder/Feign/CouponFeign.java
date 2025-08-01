package in.ac.kce.icecreamorder.Feign;

import in.ac.kce.icecreamorder.DTO.Coupon;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COUPON-SERVICE")
public interface CouponFeign {
    @GetMapping("/api/coupon/find/{couponCode}")
    ResponseEntity<Coupon> findCoupon(@PathVariable("couponCode") String couponCode);
}

