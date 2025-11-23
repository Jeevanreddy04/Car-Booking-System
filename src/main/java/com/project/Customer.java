package com.project;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Customer
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	int id;
private	String name;
private	long phon_no;
private	String FromDate;
private	String toDate;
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
public long getPhon_no() {
	return phon_no;
}
public void setPhon_no(long phon_no) {
	this.phon_no = phon_no;
}
public String getFromDate() {
	return FromDate;
}
public void setFromDate(String fromDate) {
	FromDate = fromDate;
}
public String getToDate() {
	return toDate;
}
public void setToDate(String toDate) {
	this.toDate = toDate;
}
public Customer(String name, long phon_no, String fromDate, String toDate) {
	super();

	this.name = name;
	this.phon_no = phon_no;
	FromDate = fromDate;
	this.toDate = toDate;
}
public Customer() {
	super();
}


}

