package in.ac.kce.icecream_coupon.Service;

import in.ac.kce.icecream_coupon.Model.Coupon;
import in.ac.kce.icecream_coupon.Repository.CouponRepo;
import in.ac.kce.icecream_coupon.Util.CouponNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CouponService {
    private CouponRepo couponRepo;

    @Autowired
    public CouponService(CouponRepo couponRepo) {
        this.couponRepo = couponRepo;
    }

    public Coupon addCoupon(Coupon coupon) {
        return couponRepo.save(coupon);
    }


    public Coupon findCoupon(String couponCode) {
        return couponRepo.findByCouponCode(couponCode).get();
    }

    public Coupon updateCoupon(Coupon coupon) {
        Optional<Coupon> curr=couponRepo.findById(coupon.getCouponId());

        if(curr.isPresent()) {
            Coupon c = curr.get();
            c.setCouponCode(coupon.getCouponCode());
            c.setCouponName(coupon.getCouponName());
            c.setExpDate(coupon.getExpDate());

            return couponRepo.save(c);
        }
        else{
            throw new CouponNotFoundException("No Coupon Found with couponCode: "+coupon.getCouponCode());
        }
    }

    public List<Coupon> findAll() {
        return couponRepo.findAll();
    }

    public Coupon deleteCoupon(String id) {
        Optional<Coupon>coupon=couponRepo.findByCouponCode(id);
        if(coupon.isPresent()) {
            couponRepo.delete(coupon.get());
            return coupon.get();
        }
        else{
            throw new CouponNotFoundException("No Coupon Found with couponCode: "+id);
        }
    }
}
