package com.darshan.house_price_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.darshan.house_price_backend.entity.Prediction;

public interface PredictionRepository extends JpaRepository<Prediction, Long> {
}