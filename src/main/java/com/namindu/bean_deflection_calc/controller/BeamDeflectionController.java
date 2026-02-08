package com.namindu.bean_deflection_calc.controller;

import com.namindu.bean_deflection_calc.dto.BeamCalculationRequest;
import com.namindu.bean_deflection_calc.dto.BeamCalculationResponse;
import com.namindu.bean_deflection_calc.service.BeamDeflectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class BeamDeflectionController {

    private final BeamDeflectionService beamDeflectionService;

    @GetMapping("/")
    public String index(Model model) {
        // Set default values
        BeamCalculationRequest defaultRequest = new BeamCalculationRequest(
            1000.0,    // Load: 1000 N
            5.0,       // Length: 5 m
            210.0,     // Modulus of Elasticity: 210 GPa (steel)
            0.0001     // Moment of Inertia: 0.0001 m^4
        );
        
        model.addAttribute("request", defaultRequest);
        
        // Calculate with default values
        BeamCalculationResponse response = beamDeflectionService.calculateDeflection(defaultRequest);
        model.addAttribute("response", response);
        
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@ModelAttribute BeamCalculationRequest request, Model model) {
        BeamCalculationResponse response = beamDeflectionService.calculateDeflection(request);
        model.addAttribute("request", request);
        model.addAttribute("response", response);
        return "index";
    }
}
