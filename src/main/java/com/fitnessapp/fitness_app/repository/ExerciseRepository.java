package com.fitnessapp.fitness_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fitnessapp.fitness_app.model.Exercise;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, Long>{
}
