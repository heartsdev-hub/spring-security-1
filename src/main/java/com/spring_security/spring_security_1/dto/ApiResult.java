package com.spring_security.spring_security_1.dto;

import lombok.Data;

public record ApiResult<T>(
        boolean success,
        String message,
        T data
){}
