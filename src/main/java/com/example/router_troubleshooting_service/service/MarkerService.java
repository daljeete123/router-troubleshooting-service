package com.example.router_troubleshooting_service.service;

import com.example.router_troubleshooting_service.collections.Marker;
import com.example.router_troubleshooting_service.collections.MarkerResponse;
import com.example.router_troubleshooting_service.mapper.MarkerMapper;
import com.example.router_troubleshooting_service.repository.MarkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkerService {
    private final MarkerRepository markerRepository;
    private final MarkerMapper markerMapper;

    @Autowired
    public MarkerService(MarkerRepository markerRepository, MarkerMapper markerMapper) {
        this.markerRepository = markerRepository;
        this.markerMapper = markerMapper;
    }

    public List<Marker> saveMarkers(List<Marker> marker) {
        return markerRepository.saveAll(marker);
    }

    public List<MarkerResponse> getMarkers() {
        List<Marker> markerList = markerRepository.findAll();
        return markerMapper.getMarkerResponseList(markerList);
    }

}
