package com.project;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Car {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String carname;
private String model;
private String owner;
private int price;
private String carno;
private String status="available";

public Car(String carname, String model, String owner, int price, String carno) {
	super();
	this.carname = carname;
	this.model = model;
	this.owner = owner;
	this.price = price;
	this.carno = carno;
}
public Car() {
	super();
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCarname() {
	return carname;
}
public void setCarname(String carname) {
	this.carname = carname;
}
public String getModel() {
	return model;
}
public void setModel(String model) {
	this.model = model;
}
public String getOwner() {
	return owner;
}
public void setOwner(String owner) {
	this.owner = owner;
}

public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
@Override
public String toString() {
	return "Car [id=" + id + ", carname=" + carname + ", model=" + model + ", owner=" + owner + ", price=" + price
			+ ", carno=" + carno + "]";
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public String getCarno() {
	return carno;
}
public void setCarno(String carno) {
	this.carno = carno;
}


}
