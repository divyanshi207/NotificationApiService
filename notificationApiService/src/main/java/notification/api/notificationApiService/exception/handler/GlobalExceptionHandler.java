package notification.api.notificationApiService.exception.handler;

import notification.api.notificationApiService.exception.AbstractException;
import notification.api.notificationApiService.exception.ResourceNotFoundException;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.utils.CommonUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.function.Supplier;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<String> handleValidationException(ValidationException ve){
        return genericExceptionHandler(ve, ()->
                ResponseEntity.status(HttpStatus.NOT_FOUND).body(ve.getMessage()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ve){
        return genericExceptionHandler(ve, ()->
                ResponseEntity.status(HttpStatus.NOT_FOUND).body(ve.getMessage()));
    }

// by using this genericExceptionHanlder we are hand;ing code duplicacy using abstraction
    public ResponseEntity<String> genericExceptionHandler(final AbstractException abstractException,
             final Supplier<ResponseEntity<String>> responseEntitySupplier){
        if(CommonUtils.isNotEmpty(abstractException.getStatusCode())){
            return ResponseEntity.status(abstractException.getStatusCode()).body(abstractException.getErrorMessage());
        }
        return responseEntitySupplier.get();
    }
}
