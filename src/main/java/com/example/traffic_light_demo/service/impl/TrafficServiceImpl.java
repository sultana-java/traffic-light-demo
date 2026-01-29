package com.example.traffic_light_demo.service.impl;

import com.example.traffic_light_demo.dto.StateChange;
import com.example.traffic_light_demo.exception.ConflictDirectionException;
import com.example.traffic_light_demo.exception.InvalidTrafficStateException;
import com.example.traffic_light_demo.exception.TrafficPausedException;
import com.example.traffic_light_demo.model.Direction;
import com.example.traffic_light_demo.model.LightState;
import com.example.traffic_light_demo.service.TrafficService;
import com.example.traffic_light_demo.util.TrafficLight;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class TrafficServiceImpl implements TrafficService {

    private final Map<Direction, TrafficLight> lights;
    private final List<StateChange> history = new ArrayList<>();

    private volatile boolean paused = false;

    public TrafficServiceImpl() {
        this.lights = createLights();
    }

    @Override
    public synchronized void applyState(Map<Direction, LightState> newStates) {

        if (paused) {
            throw new TrafficPausedException(
                    "Traffic system is currently paused"
            );
        }

        if (newStates == null || newStates.isEmpty()) {
            throw new InvalidTrafficStateException(
                    "State map cannot be null or empty"
            );
        }

        ensureSingleGreen(newStates);

        newStates.forEach(this::updateLight);
    }

    @Override
    public Map<Direction, LightState> getCurrentState() {
        Map<Direction, LightState> currentState = new EnumMap<>(Direction.class);
        lights.forEach((direction, light) ->
                currentState.put(direction, light.getState())
        );
        return currentState;
    }

    @Override
    public void pause() {
        paused = true;
    }

    @Override
    public void resume() {
        paused = false;
    }

    @Override
    public boolean isPaused() {
        return paused;
    }

    @Override
    public List<StateChange> getHistory() {
        return List.copyOf(history);
    }

    /* ---------- Initialization ---------- */

    private Map<Direction, TrafficLight> createLights() {
        Map<Direction, TrafficLight> map = new EnumMap<>(Direction.class);
        for (Direction direction : Direction.values()) {
            map.put(direction, new TrafficLight());
        }
        return map;
    }

    /* ---------- State changes ---------- */

    private void updateLight(Direction direction, LightState state) {

        if (state == null) {
            throw new InvalidTrafficStateException(
                    "Light state cannot be null for direction: " + direction
            );
        }

        lights.get(direction).changeTo(state);
        history.add(new StateChange(direction, state, LocalDateTime.now()));
    }

    private void ensureSingleGreen(Map<Direction, LightState> states) {

        long greenLights = states.values().stream()
                .filter(LightState.GREEN::equals)
                .count();

        if (greenLights > 1) {
            throw new ConflictDirectionException(
                    "More than one direction cannot be GREEN at the same time"
            );
        }
    }
}
