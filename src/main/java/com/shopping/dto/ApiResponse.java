package com.shopping.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiResponse<T>{

    private boolean success;
    private T data;
    private long timestamp = System.currentTimeMillis();

    public ApiResponse(T data) {
        this.success = true;
        this.data = data;
    }
}
