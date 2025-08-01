package com.example.router_troubleshooting_service.repository;

import com.example.router_troubleshooting_service.collections.Marker;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MarkerRepository extends MongoRepository<Marker, String> {
}
