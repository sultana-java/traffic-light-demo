package com.example.traffic_light_demo.util;

import com.example.traffic_light_demo.model.LightState;

import java.time.Instant;
import java.time.LocalDateTime;

public class TrafficLight {
    private LightState state;
    private LocalDateTime lastChangedAt;

    public TrafficLight() {
        this.state = LightState.RED;
        this.lastChangedAt = LocalDateTime.now();
    }

    public LightState getState() {
        return state;
    }

    public LocalDateTime getLastChangedAt() {
        return lastChangedAt;
    }

    public void changeTo(LightState newState) {
        if (state == newState) {
            return;
        }
        this.state = newState;
        this.lastChangedAt = LocalDateTime.now();
    }
}
