package br.com.raizes.raizes_nordeste.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleRuntime(
           RuntimeException ex,
           HttpServletRequest request){
        
        ApiError error = new ApiError(
            "ERRO_DE_NEGOCIO", 
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.status(409).body(error);
        }
}
