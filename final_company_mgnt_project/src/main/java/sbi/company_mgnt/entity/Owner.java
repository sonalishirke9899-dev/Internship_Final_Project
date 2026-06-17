package sbi.company_mgnt.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Owner {
	@Id
	private int id;
	private String name;
	private String adhar;
	private String panNo;
	private String MailId;
	private double income;
	private String experience;
	private Date dob;
	private String mobileNo;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToOne
	private Company company;
	@OneToMany
	private List<Manager> managers;
	public Owner() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Owner(int id, String name, String adhar, String panNo, String mailId, double income, String experience,
			Date dob, String mobileNo, List<Address> addresses, Company company, List<Manager> managers) {
		super();
		this.id = id;
		this.name = name;
		this.adhar = adhar;
		this.panNo = panNo;
		MailId = mailId;
		this.income = income;
		this.experience = experience;
		this.dob = dob;
		this.mobileNo = mobileNo;
		this.addresses = addresses;
		this.company = company;
		this.managers = managers;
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
	public String getAdhar() {
		return adhar;
	}
	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	public String getMailId() {
		return MailId;
	}
	public void setMailId(String mailId) {
		MailId = mailId;
	}
	public double getIncome() {
		return income;
	}
	public void setIncome(double income) {
		this.income = income;
	}
	public String getExperience() {
		return experience;
	}
	public void setExperience(String experience) {
		this.experience = experience;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public List<Address> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public List<Manager> getManagers() {
		return managers;
	}
	public void setManagers(List<Manager> managers) {
		this.managers = managers;
	}
	@Override
	public String toString() {
		return "Owner [id=" + id + ", name=" + name + ", adhar=" + adhar + ", panNo=" + panNo + ", MailId=" + MailId
				+ ", income=" + income + ", experience=" + experience + ", dob=" + dob + ", mobileNo=" + mobileNo
				+ ", addresses=" + addresses + ", company=" + company + ", managers=" + managers + "]";
	}
	
	

}
