package com.klef.fsad.sdp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="buses")
public class Buses {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	@Column(nullable = false,name="operatorName")
	private String operatorName;
	@Column(nullable = false,name="busNumber")
	private String busNumber;
	@Column(nullable = false,name="source")
	private String source;
	@Column(nullable = false,name="destination")
	private String destination;
	@Column(nullable = false,name="departureTime")
	private LocalDateTime departureTime;
	@Column(nullable = false,name="arrivalTime")
	private LocalDateTime arrivalTime;
	@Column(nullable = false,name="price")
	private double price;
	@Column(nullable = false,name="busType")
	private String busType; 
	@Column(nullable = false,name="totalSeats")
	private int totalSeats;
	@Column(nullable = false,name="availableSeats")
	private int availableSeats;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOperatorName() {
		return operatorName;
	}

	public void setOperatorName(String operatorName) {
		this.operatorName = operatorName;
	}

	public String getBusNumber() {
		return busNumber;
	}

	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getBusType() {
		return busType;
	}

	public void setBusType(String busType) {
		this.busType = busType;
	}

	public int getTotalSeats() {
		return totalSeats;
	}

	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}

	@Override
	public String toString() {
		return "Trains [id=" + id + ", operatorName=" + operatorName + ", busNumber=" + busNumber + ", source=" + source
				+ ", destination=" + destination + ", departureTime=" + departureTime + ", arrivalTime=" + arrivalTime
				+ ", price=" + price + ", busType=" + busType + ", totalSeats=" + totalSeats + ", availableSeats="
				+ availableSeats + "]";
	}

}
