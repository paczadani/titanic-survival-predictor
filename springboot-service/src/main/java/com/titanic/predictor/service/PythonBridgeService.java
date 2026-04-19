package com.titanic.predictor.service;

import com.titanic.predictor.dto.HealthResponse;
import com.titanic.predictor.dto.PassengerRequest;
import com.titanic.predictor.dto.PredictionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class PythonBridgeService {

    private final RestTemplate restTemplate;
    private final String pythonBaseUrl;

    public PythonBridgeService(RestTemplate restTemplate,
                               @Value("${python.service.base-url}") String pythonBaseUrl) {
        this.restTemplate = restTemplate;
        this.pythonBaseUrl = pythonBaseUrl;
    }

    public PredictionResponse predict(PassengerRequest request) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<PassengerRequest> entity = new HttpEntity<>(request, headers);
            return restTemplate.postForObject(pythonBaseUrl + "/predict", entity, PredictionResponse.class);
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Python ML service is unavailable: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    public HealthResponse checkHealth() {
        HealthResponse response = new HealthResponse();
        response.setSpringBootStatus("ok");
        try {
            Map<String, Object> pythonHealth = restTemplate.getForObject(
                    pythonBaseUrl + "/health", Map.class);
            response.setPythonServiceStatus("ok");
            response.setModelLoaded(Boolean.TRUE.equals(
                    pythonHealth != null ? pythonHealth.get("model_loaded") : false));
        } catch (RestClientException e) {
            response.setPythonServiceStatus("unreachable");
            response.setModelLoaded(false);
        }
        return response;
    }
}
