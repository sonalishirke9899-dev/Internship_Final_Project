package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Product {
	@Id
	private int pId;
	private String name;
	@OneToMany
	private List<Brand> brands;
	private float price;
	@OneToOne
	private Category category;
	@OneToMany
	private List<ProductReview> productReviews;
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Product(int pId, String name, List<Brand> brands, float price, Category category,
			List<ProductReview> productReviews) {
		super();
		this.pId = pId;
		this.name = name;
		this.brands = brands;
		this.price = price;
		this.category = category;
		this.productReviews = productReviews;
	}

	public int getpId() {
		return pId;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Brand> getBrands() {
		return brands;
	}
	public void setBrands(List<Brand> brands) {
		this.brands = brands;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	public List<ProductReview> getProductReviews() {
		return productReviews;
	}
	public void setProductReviews(List<ProductReview> productReviews) {
		this.productReviews = productReviews;
	}

	@Override
	public String toString() {
		return "Product [pId=" + pId + ", name=" + name + ", brands=" + brands + ", price=" + price + ", category="
				+ category + ", productReviews=" + productReviews + "]";
	}
	

}
