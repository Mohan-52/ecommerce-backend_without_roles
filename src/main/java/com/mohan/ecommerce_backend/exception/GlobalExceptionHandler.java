package com.mohan.ecommerce_backend.exception;

import com.mohan.ecommerce_backend.dto.ErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public ResponseEntity<ErrorResponseDto> buildErrorResponse(Exception ex, HttpStatus status, String path){
        ErrorResponseDto errorResponse=new ErrorResponseDto(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                path
        );

        return new ResponseEntity<>(errorResponse,status);
    }


    @ExceptionHandler(ResourceAlreadyExistsEx.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotEx(Exception ex, HttpServletRequest request){
        return buildErrorResponse(ex,HttpStatus.BAD_REQUEST,request.getRequestURI());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFoundException(Exception ex, HttpServletRequest request){
        return buildErrorResponse(ex,HttpStatus.NOT_FOUND,request.getRequestURI());
    }

    @ExceptionHandler(InvalidCredentialsEx.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidCredentials(Exception ex, HttpServletRequest request){
        return buildErrorResponse(ex,HttpStatus.UNAUTHORIZED,request.getRequestURI());
    }

    @ExceptionHandler(JwtTokenException.class)
    public ResponseEntity<ErrorResponseDto> handleJwtTokenException(Exception ex, HttpServletRequest request){
        return buildErrorResponse(ex,HttpStatus.UNAUTHORIZED,request.getRequestURI());
    }
}
