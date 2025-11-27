package com.paris8.fitadvisor.model.dto;



// Créez une classe DTO ProfileUpdateRequest(objectif, niveau, poids, taille)

public class ProfileUpdateRequest {

	private String objectif;
	private String  niveau;
	private float  poids;
	private float taille;
	
	
	public ProfileUpdateRequest(String objectif, String niveau, float poids, float taille) {
		super();
		this.objectif = objectif;
		this.niveau = niveau;
		this.poids = poids;
		this.taille = taille;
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


	public float getPoids() {
		return poids;
	}


	public void setPoids(float poids) {
		this.poids = poids;
	}


	public float getTaille() {
		return taille;
	}


	public void setTaille(float taille) {
		this.taille = taille;
	}
	
	
}
