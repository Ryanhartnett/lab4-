package com.example.lab1abackend.api;

import com.example.lab1abackend.domain.Location;
import com.example.lab1abackend.service.LocationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//controller
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins="http://localhost:5173")
public class AdminController {


    private final LocationService locationService;

    public AdminController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping
    public List<Location> findAll() {
        return locationService.findAll();
    }

    @GetMapping("/{locationId}")
    public Location findById(@PathVariable Long locationId) {
        return locationService.findById(String.valueOf(locationId));
    }

    @PostMapping
    public Location create(@RequestBody Location location) {
        return locationService.save(location);
    }


}
