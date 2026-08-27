package dev.aditya.orders;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,String> notFound(IllegalArgumentException ex){return Map.of("error",ex.getMessage());}
}