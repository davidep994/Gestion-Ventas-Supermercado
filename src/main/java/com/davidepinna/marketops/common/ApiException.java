package com.davidepinna.marketops.common;
import org.springframework.http.HttpStatus;
public class ApiException extends RuntimeException {
 private final HttpStatus status; private final String code;
 public ApiException(HttpStatus s,String c,String m){super(m);status=s;code=c;}
 public HttpStatus status(){return status;} public String code(){return code;}
 public static ApiException badRequest(String c,String m){return new ApiException(HttpStatus.BAD_REQUEST,c,m);}
 public static ApiException conflict(String c,String m){return new ApiException(HttpStatus.CONFLICT,c,m);}
 public static ApiException notFound(String c,String m){return new ApiException(HttpStatus.NOT_FOUND,c,m);}
}
