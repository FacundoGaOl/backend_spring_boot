package com.kakure.backend_spring_boot.repository;

import com.kakure.backend_spring_boot.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
}
