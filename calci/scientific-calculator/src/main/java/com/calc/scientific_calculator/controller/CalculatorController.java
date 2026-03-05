package com.calc.scientific_calculator.controller;

import com.calc.scientific_calculator.model.CalculationRequest;
import com.calc.scientific_calculator.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/calc")
public class CalculatorController {

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @PostMapping("/compute")
    public double compute(@RequestBody CalculationRequest request) {

        return service.calculate(
                request.getNum1(),
                request.getNum2(),
                request.getOperation()
        );
    }
}