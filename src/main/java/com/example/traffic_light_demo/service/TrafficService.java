package com.example.traffic_light_demo.service;

import com.example.traffic_light_demo.dto.StateChange;
import com.example.traffic_light_demo.model.Direction;
import com.example.traffic_light_demo.model.LightState;

import java.util.List;
import java.util.Map;

public interface TrafficService {
    void applyState(Map<Direction, LightState> newStates);
    Map<Direction, LightState> getCurrentState();
    void pause();
    void resume();
    boolean isPaused();
    List<StateChange> getHistory();

}
