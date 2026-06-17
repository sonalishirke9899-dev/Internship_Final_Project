package sbi.company_mgnt.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Manager {

    @Id
    private int id;

    private String name;
    private String adhar;
    private String panNo;
    private String mailId;
    private String experience;
    private float salary;
    private Date dob;
    private Date doj;
    private String mobileNo;

    @OneToMany(targetEntity = Address.class)
    private List<Address> addresses;

    @OneToOne
    private Company company;

    @OneToOne
    private Dept dept;

    @OneToMany(mappedBy = "manager")
    private List<Employee> employees;

    // Default constructor
    public Manager() {
        super();
    }

    // Parameterized constructor
    public Manager(int id, String name, String adhar, String panNo,
                   String mailId, String experience, float salary,
                   Date dob, Date doj, String mobileNo,
                   List<Address> addresses,
                   Company company,
                   Dept dept,
                   List<Employee> employees) {

        super();
        this.id = id;
        this.name = name;
        this.adhar = adhar;
        this.panNo = panNo;
        this.mailId = mailId;
        this.experience = experience;
        this.salary = salary;
        this.dob = dob;
        this.doj = doj;
        this.mobileNo = mobileNo;
        this.addresses = addresses;
        this.company = company;
        this.dept = dept;
        this.employees = employees;
    }

    // getters & setters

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
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public Date getDoj() {
        return doj;
    }

    public void setDoj(Date doj) {
        this.doj = doj;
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

    public Dept getDept() {
        return dept;
    }

    public void setDept(Dept dept) {
        this.dept = dept;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public String toString() {
        return "Manager [id=" + id + ", name=" + name + ", adhar=" + adhar +
                ", panNo=" + panNo + ", mailId=" + mailId +
                ", experience=" + experience + ", salary=" + salary +
                ", dob=" + dob + ", doj=" + doj + ", mobileNo=" + mobileNo +
                ", addresses=" + addresses + ", company=" + company +
                ", dept=" + dept + ", employees=" + employees + "]";
    }
}