package br.com.raizes.raizes_nordeste.exception;

import java.time.LocalDateTime;

public class ApiError {

    private String error;
    private String message;
    private LocalDateTime timestamp;
    private String path;

    public ApiError(String error, String message, String path){
        this.error = error;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }
    public String getError(){
        return error;
    }
    public String getMessage(){
        return message;
    }
    public LocalDateTime getTimestamp(){
        return timestamp;
    }
    public String getPath(){
        return path;
    }

}
