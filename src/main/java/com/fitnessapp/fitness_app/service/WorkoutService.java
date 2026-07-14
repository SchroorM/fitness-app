package com.fitnessapp.fitness_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fitnessapp.fitness_app.model.Workout;
import com.fitnessapp.fitness_app.repository.WorkoutRepository;

@Service
public class WorkoutService {

	private final WorkoutRepository workoutRepository;
	
	public WorkoutService(WorkoutRepository workoutRepository) {
		this.workoutRepository = workoutRepository;
	}
	
	public List<Workout> getAllWorkouts() {
		return workoutRepository.findAll();
	}
	
	public Workout getWorkoutById(Long id) {
		return workoutRepository.findById(id).orElseThrow();
	}
	
	public Workout saveWorkout(Workout workout) {
		return workoutRepository.save(workout);
	}
	
	public void deleteWorkout(Long id) {
		workoutRepository.deleteById(id);
	}
	
	public Workout updateWorkout(Long id, Workout workoutToUpdate) {
		Workout workout = workoutRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("workout not found"));

		workout.setName(workoutToUpdate.getName());
		workout.setType(workoutToUpdate.getType());
		workout.setWorkoutDate(workoutToUpdate.getWorkoutDate());
		
		return workoutRepository.save(workout);
	}
}
