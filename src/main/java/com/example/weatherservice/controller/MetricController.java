package com.example.weatherservice.controller;

import com.example.weatherservice.dto.MetricIngestRequest;
import com.example.weatherservice.dto.MetricQueryResponse;
import com.example.weatherservice.dto.MetricStatistic;
import com.example.weatherservice.service.MetricService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/metrics")
public class MetricController {
    private final MetricService metricService;

    public MetricController(MetricService metricService) {
        this.metricService = metricService;
    }

    @PostMapping
    public ResponseEntity<Void> ingest(@Valid @RequestBody MetricIngestRequest request) {
        metricService.ingest(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/query")
    public ResponseEntity<MetricQueryResponse> query(
            @RequestParam(required = false) List<String> sensors,
            @RequestParam List<String> metrics,
            @RequestParam MetricStatistic statistic,
            @RequestParam(required = false) Instant start,
            @RequestParam(required = false) Instant end) {
        MetricQueryResponse response = metricService.query(sensors, metrics, statistic, start, end);
        return ResponseEntity.ok(response);
    }
}
