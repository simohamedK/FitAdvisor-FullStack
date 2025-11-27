package com.paris8.fitadvisor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "EXERCISES")
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private String name;
    
    private String objectif;
    private String niveau;
    private String muscle;
    private String category;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String imageUrl;

    @Column(name = "average_rating", columnDefinition = "FLOAT DEFAULT 0.0")
    private float averageRating = 0.0f;

    @Column(name = "total_ratings", columnDefinition = "INT DEFAULT 0")
    private int totalRatings = 0;
    
    public Exercise() {
	}
    
	public Exercise(Integer id, String name, String objectif, String niveau, String muscle, String category,
			String description, String imageUrl) {
		super();
		this.id = id;
		this.name = name;
		this.objectif = objectif;
		this.niveau = niveau;
		this.muscle = muscle;
		this.category = category;
		this.description = description;
		this.imageUrl = imageUrl;
	}
	

	public Exercise(Integer id, String name, String objectif, String niveau, String muscle, String category,
			String description, String imageUrl, float averageRating, int totalRatings) {
		super();
		this.id = id;
		this.name = name;
		this.objectif = objectif;
		this.niveau = niveau;
		this.muscle = muscle;
		this.category = category;
		this.description = description;
		this.imageUrl = imageUrl;
		this.averageRating = averageRating;
		this.totalRatings = totalRatings;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getObjectif() {
		return objectif;
	}

	public void setObjectif(String objectif) {
		this.objectif = objectif;
	}

	public String getNiveau() {
		return niveau;
	}

	public void setNiveau(String niveau) {
		this.niveau = niveau;
	}

	public String getMuscle() {
		return muscle;
	}

	public void setMuscle(String muscle) {
		this.muscle = muscle;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public float getAverageRating() {
		return averageRating;
	}

	public void setAverageRating(float averageRating) {
		this.averageRating = averageRating;
	}

	public int getTotalRatings() {
		return totalRatings;
	}

	public void setTotalRatings(int totalRatings) {
		this.totalRatings = totalRatings;
	}
    
    
    
}