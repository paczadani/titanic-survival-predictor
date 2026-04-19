package com.titanic.predictor.controller;

import com.titanic.predictor.dto.HealthResponse;
import com.titanic.predictor.dto.PassengerRequest;
import com.titanic.predictor.dto.PredictionResponse;
import com.titanic.predictor.service.PythonBridgeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PredictorController {

    private final PythonBridgeService pythonBridgeService;

    public PredictorController(PythonBridgeService pythonBridgeService) {
        this.pythonBridgeService = pythonBridgeService;
    }

    @PostMapping("/predict")
    public ResponseEntity<PredictionResponse> predict(@Valid @RequestBody PassengerRequest request) {
        return ResponseEntity.ok(pythonBridgeService.predict(request));
    }

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(pythonBridgeService.checkHealth());
    }
}
