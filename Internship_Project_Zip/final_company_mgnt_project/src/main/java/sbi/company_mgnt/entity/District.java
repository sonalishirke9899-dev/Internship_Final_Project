package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class District {
	@Id
	private int id;
	private String name;
	@OneToMany
	private List<Taluka> talukas;
	@ManyToOne
	private State state;
	public District() {
		super();
		// TODO Auto-generated constructor stub
	}
	public District(int id, String name, List<Taluka> talukas, State state) {
		super();
		this.id = id;
		this.name = name;
		this.talukas = talukas;
		this.state = state;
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
	public List<Taluka> getTalukas() {
		return talukas;
	}
	public void setTalukas(List<Taluka> talukas) {
		this.talukas = talukas;
	}
	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}
	@Override
	public String toString() {
		return "District [id=" + id + ", name=" + name + ", talukas=" + talukas + "]";
	}
	

}
