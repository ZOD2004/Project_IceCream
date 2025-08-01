package in.ac.kce.icecreamorder.Controller;

import in.ac.kce.icecreamorder.Util.ErrorDetails;
import in.ac.kce.icecreamorder.Util.OrderNotFoundException;
import in.ac.kce.icecreamorder.Util.QuantityNotEnoughException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler extends Exception{

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorDetails> orderNotFoundExceptionHandler(Exception ex, WebRequest request){
        ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(),request.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> exceptionHandler(Exception ex, WebRequest request){
        ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(),request.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(QuantityNotEnoughException.class)
    public ResponseEntity<ErrorDetails> quantityNotEnoughExceptionHandler(Exception ex, WebRequest request){
        ErrorDetails errorDetails = new ErrorDetails(ex.getMessage(),request.getDescription(true),new Date());
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }
}
