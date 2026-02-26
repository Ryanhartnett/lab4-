package com.example.lab1abackend.repository;

import com.example.lab1abackend.domain.Location;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, String> {

}
