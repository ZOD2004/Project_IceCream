package in.ac.kce.icecream_coupon.Util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ErrorDetails {
    String errorMessage;
    Date timestamp;
    String description;
}
