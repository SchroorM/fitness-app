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

	 public List<Exercise> getAllExercises() {
		 return exerciseRepository.findAll();
	 }

	 public Exercise getExerciseById(Long id) {
		 return exerciseRepository.findById(id).orElseThrow();
	 }
	 
	 public Exercise saveExercise(Exercise exercise) {
		 return exerciseRepository.save(exercise);
	 }
	 
	 public void deleteExercise(Long id) {
		   exerciseRepository.deleteById(id);
	 }
	 
	 public Exercise updateExercise(Long id, Exercise exerciseToUpdate) {
	 Exercise exercise = exerciseRepository.findById(id)
	           .orElseThrow(() -> new RuntimeException("Exercise not found"));

	 exercise.setExerciseName(exerciseToUpdate.getExerciseName());
	 exercise.setReps(exerciseToUpdate.getReps());
	 exercise.setSets(exerciseToUpdate.getSets());
	 exercise.setWeight(exerciseToUpdate.getWeight());
	 return exerciseRepository.save(exercise); 
	 }	 

}
