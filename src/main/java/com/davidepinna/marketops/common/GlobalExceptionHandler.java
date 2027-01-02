package com.davidepinna.marketops.common;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
 public record ApiError(String code,String message){}
 @ExceptionHandler(ApiException.class)
 ResponseEntity<ApiError> api(ApiException e){return ResponseEntity.status(e.status()).body(new ApiError(e.code(),e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<ApiError> validation(MethodArgumentNotValidException e){
  String m=e.getBindingResult().getFieldErrors().stream().map(f->f.getField()+": "+f.getDefaultMessage()).collect(Collectors.joining("; "));
  return ResponseEntity.badRequest().body(new ApiError("VALIDATION_FAILED",m));}
}
