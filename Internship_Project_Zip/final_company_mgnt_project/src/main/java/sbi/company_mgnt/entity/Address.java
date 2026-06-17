package sbi.company_mgnt.entity;


import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Entity;

@Entity
public class Address {
	@Id
    private int id;
    private int flatNo;
    private String area;

    @ManyToOne
    private Town town;

    private String city;
    private int pincode;

    @ManyToOne
    private Taluka taluka;

    @ManyToOne
    private District district;

    @ManyToOne
    private State state;

    @ManyToOne
    private Country country;

    public Address() {
        super();
    }

    public Address(int id, int flatNo, String area, Town town, String city, int pincode, Taluka taluka,
            District district, State state, Country country) {
        super();
        this.id = id;
        this.flatNo = flatNo;
        this.area = area;
        this.town = town;
        this.city = city;
        this.pincode = pincode;
        this.taluka = taluka;
        this.district = district;
        this.state = state;
        this.country = country;
    }
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getFlatNo() {
		return flatNo;
	}
	public void setFlatNo(int flatNo) {
		this.flatNo = flatNo;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Town getTown() {
		return town;
	}
	public void setTown(Town town) {
		this.town = town;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public Taluka getTaluka() {
		return taluka;
	}
	public void setTaluka(Taluka taluka) {
		this.taluka = taluka;
	}
	public District getDistrict() {
		return district;
	}
	public void setDistrict(District district) {
		this.district = district;
	}
	public State getState() {
		return state;
	}
	public void setState(State state) {
		this.state = state;
	}
	public Country getCountry() {
		return country;
	}
	public void setCountry(Country country) {
		this.country = country;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", flatNo=" + flatNo + ", area=" + area + ", town=" + town + ", city=" + city
				+ ", pincode=" + pincode + ", taluka=" + taluka + ", district=" + district + ", state=" + state
				+ ", country=" + country + "]";
	}
	
	
}
