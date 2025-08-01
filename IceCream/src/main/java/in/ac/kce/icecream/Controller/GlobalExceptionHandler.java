package in.ac.kce.icecream.Controller;

import in.ac.kce.icecream.Util.CouponNotFoundException;
import in.ac.kce.icecream.Util.ErrorDetails;
import in.ac.kce.icecream.Util.IceCreamNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IceCreamNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleIceCreamNotFoundException(IceCreamNotFoundException e, WebRequest req) {
        ErrorDetails errorDetails = new ErrorDetails(e.getMessage(), req.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleException(Exception e, WebRequest req) {
        ErrorDetails errorDetails = new ErrorDetails(e.getMessage(), req.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(CouponNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleCouponNotFoundException(CouponNotFoundException e, WebRequest req) {
        ErrorDetails errorDetails = new ErrorDetails(e.getMessage(), req.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
    }
}
