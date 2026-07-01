package com.fitnessapp.fitness_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fitnessapp.fitness_app.model.Exercise;
import com.fitnessapp.fitness_app.repository.ExerciseRepository;

@Service
public class ExerciseService {
	
	 private final ExerciseRepository exerciseRepository;

	 public ExerciseService(ExerciseRepository exerciseRepository) {
       this.exerciseRepository = exerciseRepository;
     }	    

	 public Exercise saveExercise(Exercise exercise) {
	   return exerciseRepository.save(exercise);
	 }

	 public List<Exercise> getAllExercises() {
	   return exerciseRepository.findAll();
	 }

	 public Exercise getExerciseById(Long id) {
	   return exerciseRepository.findById(id).orElseThrow();
	 }

	 public void deleteExercise(Long id) {
	   exerciseRepository.deleteById(id);
	 }
	 
}
