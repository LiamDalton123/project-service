package com.example.weatherservice.dto;

public class MetricStatResult {
    private String metric;
    private MetricStatistic statistic;
    private Double value;

    public MetricStatResult(String metric, MetricStatistic statistic, Double value) {
        this.metric = metric;
        this.statistic = statistic;
        this.value = value;
    }

    public String getMetric() {
        return metric;
    }

    public MetricStatistic getStatistic() {
        return statistic;
    }

    public Double getValue() {
        return value;
    }
}
