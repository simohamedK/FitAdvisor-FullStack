package com.paris8.fitadvisor.model.dto; // ⚠️ Vérifiez votre package

import java.time.LocalDate;

public class UserHistoryDTO {
    
    // Champs de l'historique
    private Integer historyId;
    private LocalDate date;
    private String performance;
    private String feedback;
    
    // Champs de l'exercice (ceux qui sont lisibles)
    private String exerciseName;
    private String exerciseImageUrl;
    private String exerciseObjectif;
    private String exerciseNiveau;

    // --- Constructeur vide (requis) ---
    public UserHistoryDTO() {}

    // --- Générez tous les Getters et Setters ---
    public Integer getHistoryId() { return historyId; }
    
    public String getPerformance() {
		return performance;
	}

	public void setPerformance(String performance) {
		this.performance = performance;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public String getExerciseName() {
		return exerciseName;
	}

	public void setExerciseName(String exerciseName) {
		this.exerciseName = exerciseName;
	}

	public String getExerciseImageUrl() {
		return exerciseImageUrl;
	}

	public void setExerciseImageUrl(String exerciseImageUrl) {
		this.exerciseImageUrl = exerciseImageUrl;
	}

	public String getExerciseObjectif() {
		return exerciseObjectif;
	}

	public void setExerciseObjectif(String exerciseObjectif) {
		this.exerciseObjectif = exerciseObjectif;
	}

	public String getExerciseNiveau() {
		return exerciseNiveau;
	}

	public void setExerciseNiveau(String exerciseNiveau) {
		this.exerciseNiveau = exerciseNiveau;
	}

	public void setHistoryId(Integer historyId) { this.historyId = historyId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    
}