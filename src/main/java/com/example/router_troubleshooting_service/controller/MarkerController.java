package com.example.router_troubleshooting_service.controller;

import com.example.router_troubleshooting_service.collections.Marker;
import com.example.router_troubleshooting_service.collections.MarkerResponse;
import com.example.router_troubleshooting_service.service.MarkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/markers")
public class MarkerController {

    @Autowired
    private MarkerService markerService;

    @PostMapping
    public ResponseEntity<List<Marker>> saveMarker(@RequestBody List<Marker> marker) {
        List<Marker> savedMarker = markerService.saveMarkers(marker);
        return ResponseEntity.ok(savedMarker);
    }

    @GetMapping
    public ResponseEntity<List<MarkerResponse>> getMarkers() {
        List<MarkerResponse> savedMarker = markerService.getMarkers();
        return ResponseEntity.ok(savedMarker);
    }

}