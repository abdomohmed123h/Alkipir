package com.example.demo.Configuration;

import com.example.demo.Response.ExceptionDto;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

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
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionDto> handleRuntimeException(RuntimeException ex) {

        String messageKey = ex.getMessage(); // هنا نستخدم key بدل النص

        String messageAr = messageSource.getMessage(
                messageKey, null, messageKey, new Locale("ar"));

        String messageEn = messageSource.getMessage(
                messageKey, null, messageKey, new Locale("en"));

        ExceptionDto dto = new ExceptionDto(messageAr, messageEn);

        return ResponseEntity.status(401).body(dto);
    }



}

