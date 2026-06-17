package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class State {
	@Id
	private int id;
	private String name;
	@OneToMany
	private List<District> districts;
	 @ManyToOne
	 private Country country;

	public State() {
		super();
		// TODO Auto-generated constructor stub
	}
	public State(int id, String name, List<District> districts) {
		super();
		this.id = id;
		this.name = name;
		this.districts = districts;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<District> getDistricts() {
		return districts;
	}
	public void setDistricts(List<District> districts) {
		this.districts = districts;
	}
	@Override
	public String toString() {
		return "State [id=" + id + ", name=" + name + ", districts=" + districts + "]";
	}
	

}
