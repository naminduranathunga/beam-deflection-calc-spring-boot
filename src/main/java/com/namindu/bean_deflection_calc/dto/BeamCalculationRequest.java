package com.namindu.bean_deflection_calc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeamCalculationRequest {
    private double load;              // P in Newtons
    private double length;            // L in Meters
    private double modulusOfElasticity; // E in GPa (will be converted to Pa)
    private double momentOfInertia;   // I in m^4
}
