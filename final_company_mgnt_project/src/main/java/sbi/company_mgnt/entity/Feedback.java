package sbi.company_mgnt.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Feedback {
	@Id
	private int id;
	@OneToMany
	private List<CustomerQuery> cQuery;
	@OneToMany
	private List<CompanyResponse> aResponses;
	public Feedback() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Feedback(int id, List<CustomerQuery> cQuery, List<CompanyResponse> aResponses) {
		super();
		this.id = id;
		this.cQuery = cQuery;
		this.aResponses = aResponses;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public List<CustomerQuery> getcQuery() {
		return cQuery;
	}
	public void setcQuery(List<CustomerQuery> cQuery) {
		this.cQuery = cQuery;
	}
	public List<CompanyResponse> getaResponses() {
		return aResponses;
	}
	public void setaResponses(List<CompanyResponse> aResponses) {
		this.aResponses = aResponses;
	}
	@Override
	public String toString() {
		return "Feedback [id=" + id + ", cQuery=" + cQuery + ", aResponses=" + aResponses + "]";
	}
	

}
