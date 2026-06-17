package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Brand {
	@Id
	private int bId;
	private String name;
	@OneToMany
	private List<Product> products;
	@OneToMany
	private List <Category>category;
	public Brand() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Brand(int bId, String name, List<Product> products, List<Category> category) {
		super();
		this.bId = bId;
		this.name = name;
		this.products = products;
		this.category = category;
	}
	public int getbId() {
		return bId;
	}
	public void setbId(int bId) {
		this.bId = bId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Product> getProducts() {
		return products;
	}
	public void setProducts(List<Product> products) {
		this.products = products;
	}
	public List<Category> getCategory() {
		return category;
	}
	public void setCategory(List<Category> category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "Brand [bId=" + bId + ", name=" + name + ", products=" + products + ", category=" + category + "]";
	}
	
	

}
