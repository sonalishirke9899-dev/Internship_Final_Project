package sbi.company_mgnt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Town {
	@Id
	private int id;
	private String name;
	@ManyToOne
	private Taluka taluka;
	public Town() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Town(int id, String name) {
		super();
		this.id = id;
		this.name = name;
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
	@Override
	public String toString() {
		return "Town [id=" + id + ", name=" + name + "]";
	}
	

}
