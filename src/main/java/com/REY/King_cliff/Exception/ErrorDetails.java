package com.REY.King_cliff.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorDetails {

    private String errorcode;
    private String message;
    private String details;
    private LocalDateTime timeStamp;
}
