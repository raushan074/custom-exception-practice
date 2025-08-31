package com.hackerrank.restcontrolleradvice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.hackerrank.restcontrolleradvice.dto.BuzzException;
import com.hackerrank.restcontrolleradvice.dto.FizzBuzzException;
import com.hackerrank.restcontrolleradvice.dto.FizzBuzzResponse;
import com.hackerrank.restcontrolleradvice.dto.FizzException;
import com.hackerrank.restcontrolleradvice.dto.GlobalError;

@RestControllerAdvice
public class FizzBuzzExceptionHandler extends ResponseEntityExceptionHandler {

  //TODO:: implement handler methods for FizzException, BuzzException and FizzBuzzException

    @ExceptionHandler(FizzException.class)
    public ResponseEntity<GlobalError>handleFizzException(FizzException ex){

       GlobalError er=new GlobalError(ex.getMessage(),ex.getErrorReason());
         
        return ResponseEntity.internalServerError().body(er);

    }


        @ExceptionHandler(BuzzException.class)
    public ResponseEntity<GlobalError>handleBuzzException(BuzzException ex){

       GlobalError er=new GlobalError(ex.getMessage(),ex.getErrorReason());
         
        return ResponseEntity.badRequest().body(er);

    }


       @ExceptionHandler(FizzBuzzException.class)
    public ResponseEntity<GlobalError>handleFizzBuzzException(FizzBuzzException ex){

       GlobalError er=new GlobalError(ex.getMessage(),ex.getErrorReason());
         
        return ResponseEntity.status(507).body(er);

    }







}
