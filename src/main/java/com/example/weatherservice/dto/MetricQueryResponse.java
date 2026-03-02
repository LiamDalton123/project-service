package com.example.weatherservice.dto;

import java.time.Instant;
import java.util.List;

public class MetricQueryResponse {
    private List<String> sensors;
    private List<String> metrics;
    private MetricStatistic statistic;
    private Instant start;
    private Instant end;
    private List<MetricStatResult> results;

    public MetricQueryResponse(List<String> sensors, List<String> metrics, MetricStatistic statistic, Instant start, Instant end, List<MetricStatResult> results) {
        this.sensors = sensors;
        this.metrics = metrics;
        this.statistic = statistic;
        this.start = start;
        this.end = end;
        this.results = results;
    }

    public List<String> getSensors() {
        return sensors;
    }

    public List<String> getMetrics() {
        return metrics;
    }

    public MetricStatistic getStatistic() {
        return statistic;
    }

    public Instant getStart() {
        return start;
    }

    public Instant getEnd() {
        return end;
    }

    public List<MetricStatResult> getResults() {
        return results;
    }
}
