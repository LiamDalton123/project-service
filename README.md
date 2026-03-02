# Weather Sensor Metrics Service

Spring Boot REST API for ingesting and querying weather sensor metrics.

## Requirements Covered
- Ingest metric values from sensors
- Query metrics with statistics (min, max, sum, avg)
- Filter by sensors and date range
- H2 persistence with JPA
- Input validation and error handling
- Basic integration test

## Run Locally

### Build and test
```
mvn test
```

### Run the service
```
mvn spring-boot:run
```

The API runs on http://localhost:8080.

## API

### Ingest metrics
`POST /api/metrics`

Body:
```
{
  "items": [
    {
      "sensorId": "sensor-1",
      "metric": "temperature",
      "value": 21.5,
      "recordedAt": "2026-03-01T10:15:30Z"
    }
  ]
}
```

`recordedAt` is optional (defaults to current time).

### Query metrics
`GET /api/metrics/query`

Query parameters:
- `metrics` (required, comma-separated)
- `statistic` (required: MIN, MAX, SUM, AVG)
- `sensors` (optional, comma-separated; omit for all sensors)
- `start` and `end` (optional; ISO-8601 Instants). If both are omitted, the service uses the latest timestamp and queries the prior 24 hours.

Example:
```
GET /api/metrics/query?metrics=temperature,humidity&statistic=AVG&sensors=sensor-1&start=2026-03-01T00:00:00Z&end=2026-03-02T00:00:00Z
```

## Notes
- Date ranges must be between 1 and 31 days when provided.
