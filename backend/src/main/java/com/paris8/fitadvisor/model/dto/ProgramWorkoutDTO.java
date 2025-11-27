package com.paris8.fitadvisor.model.dto;

public class ProgramWorkoutDTO {
	
	private Integer exerciseId;
    private Integer dayNumber;
    private String sets;
    private String reps;
    
	public ProgramWorkoutDTO(Integer exerciseId, Integer dayNumber, String sets, String reps) {
		super();
		this.exerciseId = exerciseId;
		this.dayNumber = dayNumber;
		this.sets = sets;
		this.reps = reps;
	}
	
	public Integer getExerciseId() {
		return exerciseId;
	}
	public void setExerciseId(Integer exerciseId) {
		this.exerciseId = exerciseId;
	}
	public Integer getDayNumber() {
		return dayNumber;
	}
	public void setDayNumber(Integer dayNumber) {
		this.dayNumber = dayNumber;
	}
	public String getSets() {
		return sets;
	}
	public void setSets(String sets) {
		this.sets = sets;
	}
	public String getReps() {
		return reps;
	}
	public void setReps(String reps) {
		this.reps = reps;
	}
    
}
