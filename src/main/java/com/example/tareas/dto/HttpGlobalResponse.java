package com.example.tareas.dto;

import lombok.Data;

@Data
public class HttpGlobalResponse<T> {

    private T data;
    private String mensaje;
    private int statusCode;
}
