package in.ac.kce.icecream_coupon.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer couponId;
    @Column(unique = true)
    private String couponName;
    private String couponCode;
    private Integer discount;
    private Date expDate;
}
