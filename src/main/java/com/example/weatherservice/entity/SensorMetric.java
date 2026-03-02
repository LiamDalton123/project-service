package com.example.weatherservice.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "sensor_metrics")
public class SensorMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sensorId;

    @Column(nullable = false)
    private String metricName;

    @Column(nullable = false)
    private Double metricValue;

    @Column(nullable = false)
    private Instant recordedAt;

    public SensorMetric() {
    }

    public SensorMetric(String sensorId, String metricName, Double metricValue, Instant recordedAt) {
        this.sensorId = sensorId;
        this.metricName = metricName;
        this.metricValue = metricValue;
        this.recordedAt = recordedAt;
    }

    public Long getId() {
        return id;
    }

    public String getSensorId() {
        return sensorId;
    }

    public void setSensorId(String sensorId) {
        this.sensorId = sensorId;
    }

    public String getMetricName() {
        return metricName;
    }

    public void setMetricName(String metricName) {
        this.metricName = metricName;
    }

    public Double getMetricValue() {
        return metricValue;
    }

    public void setMetricValue(Double metricValue) {
        this.metricValue = metricValue;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(Instant recordedAt) {
        this.recordedAt = recordedAt;
    }
}
