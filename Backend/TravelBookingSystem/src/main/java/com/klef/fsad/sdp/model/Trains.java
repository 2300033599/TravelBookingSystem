package com.klef.fsad.sdp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "trains")

public class Trains {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(nullable = false, name = "trainName")
	private String trainName;
	@Column(nullable = false, name = "trainNumber")
	private String trainNumber;
	@Column(nullable = false, name = "source")
	private String source;
	@Column(nullable = false, name = "destination")
	private String destination;
	@Column(nullable = false, name = "departureTime")
	private LocalDateTime departureTime;
	@Column(nullable = false, name = "arrivalTime")
	private LocalDateTime arrivalTime;
	@Column(nullable = false, name = "price")
	private double price;
	@Column(nullable = false, name = "classType")
	private String classType; // e.g., Sleeper, AC 3-Tier, AC 2-Tier, First
	@Column(nullable = false, name = "totalSeats")
	private int totalSeats;
	@Column(nullable = false, name = "availableSeats")
	private int availableSeats;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTrainName() {
		return trainName;
	}

	public void setTrainName(String trainName) {
		this.trainName = trainName;
	}

	public String getTrainNumber() {
		return trainNumber;
	}

	public void setTrainNumber(String trainNumber) {
		this.trainNumber = trainNumber;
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

	public String getClassType() {
		return classType;
	}

	public void setClassType(String classType) {
		this.classType = classType;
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
		return "Trains [id=" + id + ", trainName=" + trainName + ", trainNumber=" + trainNumber + ", source=" + source
				+ ", destination=" + destination + ", departureTime=" + departureTime + ", arrivalTime=" + arrivalTime
				+ ", price=" + price + ", classType=" + classType + ", totalSeats=" + totalSeats + ", availableSeats="
				+ availableSeats + "]";
	}
}
