package notification.api.notificationApiService.exception;

import lombok.Getter;

public class ValidationException extends RuntimeException implements AbstractException{

    Integer statusCode;

    @Override
    public int getStatusCode() {
        return statusCode;
    }

    @Override
    public String getErrorMessage() {
        return getMessage();
    }

    public ValidationException(String message){
        super(message);
    }

    public ValidationException(String message,Integer statusCode){
        super(message);
        this.statusCode = statusCode;
    }
}
