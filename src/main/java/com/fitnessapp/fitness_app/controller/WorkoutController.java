package com.fitnessapp.fitness_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fitnessapp.fitness_app.model.Workout;
import com.fitnessapp.fitness_app.service.WorkoutService;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

	private final WorkoutService workoutService;
	
	public WorkoutController(WorkoutService workoutService) {
		this.workoutService = workoutService;
	}
	
	@GetMapping
	public List<Workout> getAllWorkouts() {
		return workoutService.getAllWorkouts();
	}

	@GetMapping("/{id}")
	public Workout getWorkoutById(@PathVariable Long id) {
		return workoutService.getWorkoutById(id);
	}
	
	@PostMapping
	public Workout saveWorkout(@RequestBody Workout workout) {
		return workoutService.saveWorkout(workout);
	}
	
	@DeleteMapping("/{id}")
	public void deleteWorkoutById(@PathVariable Long id) {
		workoutService.deleteWorkout(id);
	}
	
	@PutMapping("/{id}")
	public Workout updateWorkout(@PathVariable Long id, @RequestBody Workout workout) {
		return workoutService.updateWorkout(id, workout);
	}
	
}
