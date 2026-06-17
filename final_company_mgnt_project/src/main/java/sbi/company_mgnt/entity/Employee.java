package sbi.company_mgnt.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {

    @Id
    private int id;

    private String name;
    private String adhar;
    private String panNo;
    private String mailId;
    private Date doj;
    private String experience;
    private Date dob;
    private String mobileNo;

    @OneToMany(targetEntity = Address.class)
    private List<Address> addresses;

    @OneToOne
    private Company company;

    @ManyToOne
    private Manager manager;

    @OneToOne
    private Dept dept;

    // ✅ Default constructor
    public Employee() {
        super();
    }

    // ✅ Parameterized constructor
    public Employee(int id, String name, String adhar, String panNo,
                    String mailId, Date doj, String experience,
                    Date dob, String mobileNo,
                    List<Address> addresses,
                    Company company,
                    Manager manager,
                    Dept dept) {

        super();
        this.id = id;
        this.name = name;
        this.adhar = adhar;
        this.panNo = panNo;
        this.mailId = mailId;
        this.doj = doj;
        this.experience = experience;
        this.dob = dob;
        this.mobileNo = mobileNo;
        this.addresses = addresses;
        this.company = company;
        this.manager = manager;
        this.dept = dept;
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

    public Date getDoj() {
        return doj;
    }

    public void setDoj(Date doj) {
        this.doj = doj;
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

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public Dept getDept() {
        return dept;
    }

    public void setDept(Dept dept) {
        this.dept = dept;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", adhar=" + adhar +
                ", panNo=" + panNo + ", mailId=" + mailId + ", doj=" + doj +
                ", experience=" + experience + ", dob=" + dob +
                ", mobileNo=" + mobileNo + ", addresses=" + addresses +
                ", company=" + company + ", manager=" + manager +
                ", dept=" + dept + "]";
    }
}