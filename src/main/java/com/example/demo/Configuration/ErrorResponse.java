package com.example.demo.Configuration;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse<T> {
    private  T message;
    private LocalDateTime timestamp;
    private int status;
    private String path;
    private String errorType;
}
