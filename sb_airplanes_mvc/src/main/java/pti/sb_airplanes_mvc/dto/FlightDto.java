package pti.sb_airplanes_mvc.dto;

import java.time.LocalDateTime;

public class FlightDto {

	private String depCity;
    private LocalDateTime depDate;
    private String arrCity;  
    private LocalDateTime arrDate;
    private long waitingMinutes;
	
    
    public FlightDto(String depCity, LocalDateTime depDate, String arrCity, LocalDateTime arrDate,
			long waitingMinutes) {
		super();
		this.depCity = depCity;
		this.depDate = depDate;
		this.arrCity = arrCity;
		this.arrDate = arrDate;
		this.waitingMinutes = waitingMinutes;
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
	
	public long getWaitingMinutes() {
		return waitingMinutes;
	}
	
	public void setWaitingMinutes(long waitingMinutes) {
		this.waitingMinutes = waitingMinutes;
	}
  
}
