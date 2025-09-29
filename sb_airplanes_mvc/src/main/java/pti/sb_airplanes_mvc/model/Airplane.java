package pti.sb_airplanes_mvc.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "airplanes")
public class Airplane {

	@Id
	@Column(value = "id")
	private Integer id;
	
	@Column(value = "departure_city")
	private String depCity;
	
	@Column(value = "departure_date")
	private LocalDateTime depDate;
	
	@Column(value = "arrival_city")
	private String arrCity;
	
	@Column(value = "arrival_date")
	private LocalDateTime arrDate;
	
	@Column(value = "flight_number")
	private String flightNumber;
	
	@Column(value = "captain")
	private String captain;

	
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDepCity() {
		return depCity;
	}

	public void setDepCity(String depCity) {
		this.depCity = depCity;
	}

	public LocalDateTime getDepDate() {
		return depDate;
	}

	public void setDepDate(LocalDateTime depDate) {
		this.depDate = depDate;
	}

	public String getArrCity() {
		return arrCity;
	}

	public void setArrCity(String arrCity) {
		this.arrCity = arrCity;
	}

	public LocalDateTime getArrDate() {
		return arrDate;
	}

	public void setArrDate(LocalDateTime arrDate) {
		this.arrDate = arrDate;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public String getCaptain() {
		return captain;
	}

	public void setCaptain(String captain) {
		this.captain = captain;
	}
	
	
}
