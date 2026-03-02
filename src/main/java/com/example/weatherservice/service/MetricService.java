package com.example.weatherservice.service;

import com.example.weatherservice.dto.MetricIngestItem;
import com.example.weatherservice.dto.MetricIngestRequest;
import com.example.weatherservice.dto.MetricQueryResponse;
import com.example.weatherservice.dto.MetricStatResult;
import com.example.weatherservice.dto.MetricStatistic;
import com.example.weatherservice.entity.SensorMetric;
import com.example.weatherservice.repository.SensorMetricRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MetricService {
    private static final Duration MIN_RANGE = Duration.ofDays(1);
    private static final Duration MAX_RANGE = Duration.ofDays(31);

    private final SensorMetricRepository repository;

    public MetricService(SensorMetricRepository repository) {
        this.repository = repository;
    }

    public void ingest(MetricIngestRequest request) {
        List<SensorMetric> toSave = new ArrayList<>();
        for (MetricIngestItem item : request.getItems()) {
            Instant recordedAt = item.getRecordedAt() == null ? Instant.now() : item.getRecordedAt();
            SensorMetric metric = new SensorMetric(
                    item.getSensorId(),
                    item.getMetric(),
                    item.getValue(),
                    recordedAt
            );
            toSave.add(metric);
        }
        repository.saveAll(toSave);
    }

    public MetricQueryResponse query(List<String> sensors, List<String> metrics, MetricStatistic statistic, Instant start, Instant end) {
        if (metrics == null || metrics.isEmpty()) {
            throw new IllegalArgumentException("At least one metric is required.");
        }

        Instant[] range = resolveRange(start, end);
        Instant resolvedStart = range[0];
        Instant resolvedEnd = range[1];

        List<SensorMetric> data;
        if (sensors == null || sensors.isEmpty()) {
            data = repository.findByMetricNameInAndRecordedAtBetween(metrics, resolvedStart, resolvedEnd);
        } else {
            data = repository.findBySensorIdInAndMetricNameInAndRecordedAtBetween(sensors, metrics, resolvedStart, resolvedEnd);
        }

        Map<String, DoubleSummaryStatistics> summary = data.stream()
                .collect(Collectors.groupingBy(SensorMetric::getMetricName,
                        Collectors.summarizingDouble(SensorMetric::getMetricValue)));

        List<MetricStatResult> results = new ArrayList<>();
        for (String metric : metrics) {
            DoubleSummaryStatistics stats = summary.get(metric);
            Double value = null;
            if (stats != null && stats.getCount() > 0) {
                value = switch (statistic) {
                    case MIN -> stats.getMin();
                    case MAX -> stats.getMax();
                    case SUM -> stats.getSum();
                    case AVG -> stats.getAverage();
                };
            }
            results.add(new MetricStatResult(metric, statistic, value));
        }

        List<String> resolvedSensors = sensors == null ? List.of("ALL") : sensors;
        return new MetricQueryResponse(resolvedSensors, metrics, statistic, resolvedStart, resolvedEnd, results);
    }

    private Instant[] resolveRange(Instant start, Instant end) {
        if (start == null && end == null) {
            SensorMetric latest = repository.findTopByOrderByRecordedAtDesc();
            Instant resolvedEnd = latest == null ? Instant.now() : latest.getRecordedAt();
            Instant resolvedStart = resolvedEnd.minus(1, ChronoUnit.DAYS);
            return new Instant[]{resolvedStart, resolvedEnd};
        }

        if (start == null || end == null) {
            throw new IllegalArgumentException("Both start and end must be provided together.");
        }

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("End must be after start.");
        }

        Duration range = Duration.between(start, end);
        if (range.compareTo(MIN_RANGE) < 0 || range.compareTo(MAX_RANGE) > 0) {
            throw new IllegalArgumentException("Date range must be between 1 and 31 days.");
        }

        return new Instant[]{start, end};
    }
}
