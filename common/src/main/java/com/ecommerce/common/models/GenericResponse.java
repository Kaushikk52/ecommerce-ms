package com.ecommerce.common.models;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public class GenericResponse<T> {

    private T data;
    private List<T> bulkData;
    private String message;
    private boolean success;
    private String type;
    private LocalDateTime timestamp;


}
