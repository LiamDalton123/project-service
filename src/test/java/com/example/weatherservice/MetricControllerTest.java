package com.example.weatherservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MetricControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void ingestAndQueryMetrics() throws Exception {
        String body = """
                {
                  \"items\": [
                    {\"sensorId\": \"sensor-1\", \"metric\": \"temperature\", \"value\": 20.0, \"recordedAt\": \"2026-03-01T00:00:00Z\"},
                    {\"sensorId\": \"sensor-1\", \"metric\": \"temperature\", \"value\": 22.0, \"recordedAt\": \"2026-03-01T12:00:00Z\"},
                    {\"sensorId\": \"sensor-1\", \"metric\": \"humidity\", \"value\": 40.0, \"recordedAt\": \"2026-03-01T00:00:00Z\"}
                  ]
                }
                """;

        mockMvc.perform(post("/api/metrics")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/metrics/query")
                        .param("metrics", "temperature,humidity")
                        .param("statistic", "AVG")
                        .param("sensors", "sensor-1")
                        .param("start", "2026-03-01T00:00:00Z")
                        .param("end", "2026-03-02T00:00:00Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results[0].metric").value("temperature"))
                .andExpect(jsonPath("$.results[0].value").value(21.0));
    }
}
