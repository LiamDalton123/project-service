package com.example.weatherservice.repository;

import com.example.weatherservice.entity.SensorMetric;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface SensorMetricRepository extends JpaRepository<SensorMetric, Long> {
    List<SensorMetric> findByMetricNameInAndRecordedAtBetween(List<String> metricNames, Instant start, Instant end);

    List<SensorMetric> findBySensorIdInAndMetricNameInAndRecordedAtBetween(List<String> sensorIds, List<String> metricNames, Instant start, Instant end);

    SensorMetric findTopByOrderByRecordedAtDesc();
}
