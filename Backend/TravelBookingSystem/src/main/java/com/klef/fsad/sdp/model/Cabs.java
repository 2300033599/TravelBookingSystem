package com.klef.fsad.sdp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Cabs {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	@Column(nullable = false,name="provider")
	private String provider;
	@Column(nullable = false,name="cabType")
	private String cabType;
	@Column(nullable = false,name="price")
	private double price;
	@Column(nullable = false,name="location")
	private String location;
	@Column(name = "cab_number") // optional if DB column name differs
	private String cabNumber;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getCabType() {
		return cabType;
	}

	public void setCabType(String cabType) {
		this.cabType = cabType;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	public String getCabNumber() {
	    return cabNumber;
	}

	public void setCabNumber(String cabNumber) {
	    this.cabNumber = cabNumber;
	}

	@Override
	public String toString() {
		return "Cabs [id=" + id + ", provider=" + provider + ", cabType=" + cabType + ", price=" + price + ", location="
				+ location + ", cabNumber=" + cabNumber + "]";
	}


	
}
