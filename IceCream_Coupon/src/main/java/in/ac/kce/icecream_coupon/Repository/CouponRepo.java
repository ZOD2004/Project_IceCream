package in.ac.kce.icecream_coupon.Repository;

import in.ac.kce.icecream_coupon.Model.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CouponRepo extends JpaRepository<Coupon,Integer> {
    public Optional<Coupon> findByCouponCode(String couponCode);
}
