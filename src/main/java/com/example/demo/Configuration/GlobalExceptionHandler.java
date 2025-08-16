package com.example.demo.Configuration;

import com.example.demo.Response.ExceptionDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ExceptionDto>> handleSystemException(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        List<ExceptionDto> exceptionDtos = new ArrayList<>();

        for (FieldError error : fieldErrors) {
            String messageKey = error.getDefaultMessage();

            // 💡 اجلب الرسالة من ملف الرسائل باللغتين
            String messageAr = messageSource.getMessage(messageKey, null, messageKey, new Locale("ar"));
            String messageEn = messageSource.getMessage(messageKey, null, messageKey, new Locale("en"));

            exceptionDtos.add(new ExceptionDto(messageAr, messageEn));
        }

        return ResponseEntity.badRequest().body(exceptionDtos);
    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponse<String>> handleUsernameNotFoundException(
            UsernameNotFoundException ex,
            HttpServletRequest request) {

        ErrorResponse<String> errorResponse = ErrorResponse.<String>builder()
                .message(ex.getMessage())
                .errorType(ex.getClass().getSimpleName())
                .path(request.getRequestURI()) // جايب الـ path من الـ request
                .status(HttpStatus.NOT_FOUND.value())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

}

