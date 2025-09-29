package pti.sb_airplanes_mvc.dto;

public class CaptainFlightTimeDto {

	private String captain;
	private long totalFlightMinutes;
	
	
	public CaptainFlightTimeDto(String captain, long totalFlightMinutes) {
		super();
		this.captain = captain;
		this.totalFlightMinutes = totalFlightMinutes;
	}
	
	
	public String getCaptain() {
		return captain;
	}
	
	public void setCaptain(String captain) {
		this.captain = captain;
	}
	
	public long getTotalFlightMinutes() {
		return totalFlightMinutes;
	}
	
	public void setTotalFlightMinutes(long totalFlightMinutes) {
		this.totalFlightMinutes = totalFlightMinutes;
	}
	
}
