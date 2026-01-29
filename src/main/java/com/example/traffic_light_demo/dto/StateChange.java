package com.example.traffic_light_demo.dto;

import com.example.traffic_light_demo.model.Direction;
import com.example.traffic_light_demo.model.LightState;

import java.time.LocalDateTime;

public record StateChange(
        Direction direction,
        LightState state,
        LocalDateTime changedAt
) {}

