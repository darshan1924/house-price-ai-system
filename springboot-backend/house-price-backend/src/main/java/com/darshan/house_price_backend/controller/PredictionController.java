package com.darshan.house_price_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.darshan.house_price_backend.dto.PredictionRequest;
import com.darshan.house_price_backend.service.PredictionService;

@RestController
@RequestMapping("/api")
public class PredictionController {

    @Autowired
    private PredictionService predictionService;

    @PostMapping("/predict")
    public Object predict(@RequestBody PredictionRequest request) {
        return predictionService.getPrediction(request);
    }

    @GetMapping("/history")
    public Object getHistory() {
        return predictionService.getPredictionHistory();
    }
}
