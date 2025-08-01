package in.ac.kce.icecream_coupon.Controller;

import in.ac.kce.icecream_coupon.Util.CouponNotFoundException;
import in.ac.kce.icecream_coupon.Util.ErrorDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler extends Exception {

    @ExceptionHandler(CouponNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleCouponNotFoundException(CouponNotFoundException ex, WebRequest request) {
        ErrorDetails errorDetail = new ErrorDetails(ex.getMessage(),new Date(),request.getDescription(true));
        return new ResponseEntity<>(errorDetail, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleException(Exception ex, WebRequest request) {
        ErrorDetails errorDetail = new ErrorDetails(ex.getMessage(),new Date(),request.getDescription(true));
        return new ResponseEntity<>(errorDetail, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
