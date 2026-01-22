package com.AirBnb.AirBnbClone.advices;

import java.time.LocalDateTime;

public class ApiResponse<T> {
    LocalDateTime timestamp;
    T Data;

    ApiError error;

    public ApiResponse(){
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(T Data){
        this();
        this.Data = Data;
    }

    public ApiResponse(ApiError error){
        this();
        this.error = error;
    }

}
