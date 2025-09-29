package pti.sb_airplanes_mvc.dto;

import java.time.Duration;
import java.time.LocalDateTime;

public class AirplaneDto {
		
	private String depCity;
	private LocalDateTime depDate;
	private String arrCity;
	private LocalDateTime arrDate;
	private String flightNumber;
	private String captain;
	
	
	public AirplaneDto(String depCity, LocalDateTime depDate, 
			String arrCity, LocalDateTime arrDate,
			String flightNumber, String captain) {
		super();
		this.depCity = depCity;
		this.depDate = depDate;
		this.arrCity = arrCity;
		this.arrDate = arrDate;
		this.flightNumber = flightNumber;
		this.captain = captain;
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
	
	public long getFlightTime() {
		Duration duration = Duration.between(depDate, arrDate);
        
	    return duration.toMinutes();
	}
	
}
