package com.abhi.flightBooking.dto;
import com.abhi.flightBooking.entity.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDTO {
    private Integer id; 
    @NotBlank
    private String name;
    @NotNull
    private Integer age;
    @NotNull
    private Gender gender;
    @NotBlank
    private String contactInfo;
    @NotBlank
    private String seatNumber;
}
