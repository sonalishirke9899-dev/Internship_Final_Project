package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Company {
	@Id
	private int regNo;
	private String name;
	@OneToMany
	private List<Address> addresses;
	@OneToOne
	private Owner owner;
	@OneToMany
	private List<Manager> managers;
	@OneToMany
	private List<Admin> admins;
	@OneToMany
	private List<Employee> employees;
	@OneToMany
	private List<Dept> depts;
	@OneToMany
	private List<Type> types;
	public Company() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Company(int regNo, String name, List<Address> addresses, Owner owner, List<Manager> managers,
			List<Admin> admins, List<Employee> employees, List<Dept> depts, List<Type> types) {
		super();
		this.regNo = regNo;
		this.name = name;
		this.addresses = addresses;
		this.owner = owner;
		this.managers = managers;
		this.admins = admins;
		this.employees = employees;
		this.depts = depts;
		this.types = types;
	}
	public int getRegNo() {
		return regNo;
	}
	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Address> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}
	public Owner getOwner() {
		return owner;
	}
	public void setOwner(Owner owner) {
		this.owner = owner;
	}
	public List<Manager> getManagers() {
		return managers;
	}
	public void setManagers(List<Manager> managers) {
		this.managers = managers;
	}
	public List<Admin> getAdmins() {
		return admins;
	}
	public void setAdmins(List<Admin> admins) {
		this.admins = admins;
	}
	public List<Employee> getEmployees() {
		return employees;
	}
	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}
	public List<Dept> getDepts() {
		return depts;
	}
	public void setDepts(List<Dept> depts) {
		this.depts = depts;
	}
	public List<Type> getTypes() {
		return types;
	}
	public void setTypes(List<Type> types) {
		this.types = types;
	}
	@Override
	public String toString() {
		return "Company [regNo=" + regNo + ", name=" + name + ", addresses=" + addresses + ", owner=" + owner
				+ ", managers=" + managers + ", admins=" + admins + ", employees=" + employees + ", depts=" + depts
				+ ", types=" + types + "]";
	}
	

}
