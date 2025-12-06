package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestDto {
    
    @NotBlank(message = "Pickup location cannot be blank")
    private String pickupLocation;
    
    @NotBlank(message = "Drop location cannot be blank")
    private String dropLocation;
}
