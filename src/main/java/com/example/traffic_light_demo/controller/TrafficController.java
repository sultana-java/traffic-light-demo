package com.example.traffic_light_demo.controller;

import com.example.traffic_light_demo.dto.StateChange;
import com.example.traffic_light_demo.model.Direction;
import com.example.traffic_light_demo.model.LightState;
import com.example.traffic_light_demo.service.TrafficService;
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

    @PostMapping("/state")
    public void updateState(@RequestBody Map<Direction, LightState> newState) {
        trafficService.applyState(newState);
    }

    @GetMapping("/state")
    public Map<Direction, LightState> getCurrentState() {
        return trafficService.getCurrentState();
    }

    @PostMapping("/pause")
    public void pause() {
        trafficService.pause();
    }

    @PostMapping("/resume")
    public void resume() {
        trafficService.resume();
    }

    @GetMapping("/history")
    public List<StateChange> history() {
        return trafficService.getHistory();
    }


}
