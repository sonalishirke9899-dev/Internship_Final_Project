package sbi.company_mgnt.entity;

import java.util.List;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Orders {
	@Id
	private int oId;
	private String name;
	@OneToMany
	private List<Product> products;
	@ManyToOne
	private PaymentMode paymentMode;
	@ManyToMany(targetEntity = ShippingDetails.class)
    private Set<ShippingDetails> shippingDetails;
	@ManyToMany(targetEntity = Invoice.class)
    private Set<Invoice> invoices;
	@ManyToMany(targetEntity = Tracking.class)
    private Set<Tracking> trackings;
	public Orders() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Orders(int oId, String name, List<Product> products, PaymentMode paymentMode,
			Set<ShippingDetails> shippingDetails, Set<Invoice> invoices, Set<Tracking> trackings) {
		super();
		this.oId = oId;
		this.name = name;
		this.products = products;
		this.paymentMode = paymentMode;
		this.shippingDetails = shippingDetails;
		this.invoices = invoices;
		this.trackings = trackings;
	}
	public int getoId() {
		return oId;
	}
	public void setoId(int oId) {
		this.oId = oId;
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
	public PaymentMode getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(PaymentMode paymentMode) {
		this.paymentMode = paymentMode;
	}
	public Set<ShippingDetails> getShippingDetails() {
		return shippingDetails;
	}
	public void setShippingDetails(Set<ShippingDetails> shippingDetails) {
		this.shippingDetails = shippingDetails;
	}
	public Set<Invoice> getInvoices() {
		return invoices;
	}
	public void setInvoices(Set<Invoice> invoices) {
		this.invoices = invoices;
	}
	public Set<Tracking> getTrackings() {
		return trackings;
	}
	public void setTrackings(Set<Tracking> trackings) {
		this.trackings = trackings;
	}
	@Override
	public String toString() {
		return "Order [oId=" + oId + ", name=" + name + ", products=" + products + ", paymentMode=" + paymentMode
				+ ", shippingDetails=" + shippingDetails + ", invoices=" + invoices + ", trackings=" + trackings + "]";
	}
	

}
