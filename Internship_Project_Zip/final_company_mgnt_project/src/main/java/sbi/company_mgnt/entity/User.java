package sbi.company_mgnt.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class User {
	@Id
	private int id;
	private String name;
	private String adhar;
	private String panNo;
	private String MailId;
	private Date dob;
	private String mobileNo;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToOne
	private Role role;
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(int id, String name, String adhar, String panNo, String mailId, Date dob, String mobileNo,
			List<Address> addresses, Role role) {
		super();
		this.id = id;
		this.name = name;
		this.adhar = adhar;
		this.panNo = panNo;
		MailId = mailId;
		this.dob = dob;
		this.mobileNo = mobileNo;
		this.addresses = addresses;
		this.role = role;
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
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", adhar=" + adhar + ", panNo=" + panNo + ", MailId=" + MailId
				+ ", dob=" + dob + ", mobileNo=" + mobileNo + ", addresses=" + addresses + ", role=" + role + "]";
	}
	

}
