package com.namindu.bean_deflection_calc.service;

import com.namindu.bean_deflection_calc.dto.BeamCalculationRequest;
import com.namindu.bean_deflection_calc.dto.BeamCalculationResponse;
import org.springframework.stereotype.Service;

@Service
public class BeamDeflectionService {

    /**
     * Calculates the maximum deflection for a simply supported beam with a center point load.
     * Formula: δ_max = PL³/(48EI)
     * 
     * @param request The beam calculation parameters
     * @return BeamCalculationResponse with deflection result and safety status
     */
    public BeamCalculationResponse calculateDeflection(BeamCalculationRequest request) {
        // Convert E from GPa to Pascal (1 GPa = 10^9 Pa)
        double E = request.getModulusOfElasticity() * 1e9;
        
        // Extract parameters
        double P = request.getLoad();           // Force in Newtons
        double L = request.getLength();        // Length in Meters
        double I = request.getMomentOfInertia(); // Moment of Inertia in m^4
        
        // Calculate maximum deflection: δ_max = PL³/(48EI)
        double maxDeflection = (P * Math.pow(L, 3)) / (48 * E * I);
        
        // Standard deflection limit: L/250
        double deflectionLimit = L / 250.0;
        
        // Check if deflection is within safe bounds
        boolean withinLimits = maxDeflection <= deflectionLimit;
        
        String statusMessage = withinLimits 
            ? "✅ Deflection is within safe bounds." 
            : "⚠️ Warning: Deflection exceeds standard limits (L/250)";
        
        return new BeamCalculationResponse(
            maxDeflection,
            deflectionLimit,
            withinLimits,
            statusMessage
        );
    }
}
