package com.paris8.fitadvisor.model.dto;

public class ProgramDTO {
	private String name;
    private String description;
    private String level;
    
    public ProgramDTO() {
	}
    
    
	public ProgramDTO(String name, String description, String level) {
		super();
		this.name = name;
		this.description = description;
		this.level = level;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
	}
    
    
}
