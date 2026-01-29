package com.example.traffic_light_demo.controller;

import com.example.traffic_light_demo.dto.StateChange;
import com.example.traffic_light_demo.model.Direction;
import com.example.traffic_light_demo.model.LightState;
import com.example.traffic_light_demo.service.TrafficService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/traffic")
public class TrafficController {

    private final TrafficService trafficService;

    public TrafficController(TrafficService trafficService) {
        this.trafficService = trafficService;
    }

    /**
     * Apply new traffic light states
     */
    @PostMapping("/state")
    public ResponseEntity<String> updateState(
            @RequestBody Map<Direction, LightState> newState) {

        if (newState == null || newState.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Traffic state cannot be null or empty");
        }

        trafficService.applyState(newState);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Traffic state updated successfully");
    }

    /**
     * Get current traffic light state
     */
    @GetMapping("/state")
    public ResponseEntity<Map<Direction, LightState>> getCurrentState() {
        return ResponseEntity.ok(trafficService.getCurrentState());
    }

    /**
     * Pause traffic system
     */
    @PostMapping("/pause")
    public ResponseEntity<String> pause() {
        trafficService.pause();
        return ResponseEntity.ok("Traffic system paused");
    }

    /**
     * Resume traffic system
     */
    @PostMapping("/resume")
    public ResponseEntity<String> resume() {
        trafficService.resume();
        return ResponseEntity.ok("Traffic system resumed");
    }

    /**
     * Get traffic state change history
     */
    @GetMapping("/history")
    public ResponseEntity<List<StateChange>> history() {
        return ResponseEntity.ok(trafficService.getHistory());
    }
}
