package com.example.demo.Response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FieldValidationError {
    private String field;
    private String message;
    private Object rejectedValue;
}

