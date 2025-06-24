package com.Assignment.CandidatePositionManagement.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PositionDTO {

    @NotBlank(message = "Position name is required")
    @Size(max = 50, message = "Position name must be at most 50 characters")
    private String positionName;

}
