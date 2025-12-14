package com.abhi.flightBooking.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseStructure<T> {
    private int statusCode;
    private String message;
    private T data;
}
