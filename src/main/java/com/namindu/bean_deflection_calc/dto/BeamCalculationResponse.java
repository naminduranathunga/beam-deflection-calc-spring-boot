package com.namindu.bean_deflection_calc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeamCalculationResponse {
    private double maxDeflection;     // δ_max in meters
    private double deflectionLimit;   // L/250 in meters
    private boolean withinLimits;     // true if deflection <= L/250
    private String statusMessage;     // Success or warning message
}
