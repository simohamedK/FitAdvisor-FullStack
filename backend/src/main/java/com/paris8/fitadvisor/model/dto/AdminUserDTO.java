package com.paris8.fitadvisor.model.dto;


//Cette classe simple transporte les données de l'utilisateur
public class AdminUserDTO {
 private String name;
 private String email;
 private String password; // Optionnel, seulement pour la création
 private String role; // "ADMIN" ou "USER"
 private String objectif;
 private String niveau;
 private Float poids;
 private Float taille;
 
 public AdminUserDTO() {
	// TODO Auto-generated constructor stub
}
 
 

 public AdminUserDTO(String name, String email, String password, String role, String objectif, String niveau,
		Float poids, Float taille) {
	super();
	this.name = name;
	this.email = email;
	this.password = password;
	this.role = role;
	this.objectif = objectif;
	this.niveau = niveau;
	this.poids = poids;
	this.taille = taille;
}



 // --- Générez les Getters et Setters pour tous les champs ---
 // (Exemple)
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }

 public String getEmail() { return email; }
 public void setEmail(String email) { this.email = email; }

 public String getPassword() { return password; }
 public void setPassword(String password) { this.password = password; }

 public String getRole() { return role; }
 public void setRole(String role) { this.role = role; }

 public String getObjectif() { return objectif; }
 public void setObjectif(String objectif) { this.objectif = objectif; }

 public String getNiveau() { return niveau; }
 public void setNiveau(String niveau) { this.niveau = niveau; }



 public Float getPoids() {
	return poids;
 }

 public void setPoids(Float poids) {
	this.poids = poids;
 }

 public Float getTaille() {
	return taille;
 }

 public void setTaille(Float taille) {
	this.taille = taille;
 }
 
 
}