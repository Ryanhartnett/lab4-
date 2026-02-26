package com.example.lab1abackend.service;

import com.example.lab1abackend.domain.Location;
import com.example.lab1abackend.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class LocationService {

    private LocationRepository repo;
    public LocationService(LocationRepository repo) {
        this.repo = repo;
    }
    public List<Location> findAll() {
        return repo.findAll();
    }
    public Location findById(String locationId) {
        return repo.findById(locationId).orElse(null);
    }
    public Location createLocation(Location location) {
        return repo.save(location);
    }
    public Location deleteLocation(String locationId)
    {
        if (repo.existsById(locationId))
        {
            repo.deleteById(locationId);
        }

        return null;
    }

    public Location save(Location location) {
        return repo.save(location);
    }
}
