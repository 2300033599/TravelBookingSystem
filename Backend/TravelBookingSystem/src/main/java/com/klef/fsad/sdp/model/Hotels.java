package com.klef.fsad.sdp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Hotels {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	@Column(nullable = false,name="location")
	private String location;
	@Column(nullable = false,name="pricePerNight")
	private double pricePerNight;
	@Column(nullable = false,name="starRating")
	private int starRating;
	@Column(nullable = false,name="Type")
	private String Type;
	@Column(name = "hotel_name") // or the actual column name
	private String hotelName;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getPricePerNight() {
		return pricePerNight;
	}

	public void setPricePerNight(double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	public int getStarRating() {
		return starRating;
	}

	public void setStarRating(int starRating) {
		this.starRating = starRating;
	}

	public String getType() {
		return Type;
	}

	public void setType(String type) {
		Type = type;
	}


	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	@Override
	public String toString() {
		return "Hotels [id=" + id + " location=" + location + ", pricePerNight=" + pricePerNight
				+ ", starRating=" + starRating + ", Type=" + Type + ", hotelName=" + hotelName + "]";
	}

}
