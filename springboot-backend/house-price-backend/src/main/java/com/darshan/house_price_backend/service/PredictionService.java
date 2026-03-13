package com.darshan.house_price_backend.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.darshan.house_price_backend.dto.PredictionRequest;
import com.darshan.house_price_backend.entity.Prediction;
import com.darshan.house_price_backend.repository.PredictionRepository;

@Service
public class PredictionService {
    @Autowired
    private PredictionRepository predictionRepository;

    public Object getPrediction(PredictionRequest request) {

        String pythonApiUrl = "http://localhost:8000/predict";
        RestTemplate restTemplate = new RestTemplate();

        Map response = restTemplate.postForObject(pythonApiUrl, request, Map.class);

        double predictedPrice = (double) response.get("predicted_price");

        Prediction prediction = new Prediction();
        prediction.setLocation(request.getLocation());
        prediction.setTotalSqft(request.getTotal_sqft());
        prediction.setBath(request.getBath());
        prediction.setBalcony(request.getBalcony());
        prediction.setBedrooms(request.getBedrooms());
        prediction.setPredictedPrice(predictedPrice);

        predictionRepository.save(prediction);

        return response;
    }

    public Object getPredictionHistory() {
        return predictionRepository.findAll();
    }
}
