package com.example.weatherservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class MetricIngestRequest {
    @NotEmpty
    @Valid
    private List<MetricIngestItem> items;

    public List<MetricIngestItem> getItems() {
        return items;
    }

    public void setItems(List<MetricIngestItem> items) {
        this.items = items;
    }
}
