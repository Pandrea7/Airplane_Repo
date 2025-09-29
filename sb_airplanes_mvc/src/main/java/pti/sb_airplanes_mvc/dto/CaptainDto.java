package pti.sb_airplanes_mvc.dto;

import java.util.List;

public class CaptainDto {

	private String name;
	private List<String> route;
	
	
	public CaptainDto(String name, List<String> route) {
		super();
		this.name = name;
		this.route = route;
	}
	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public List<String> getRoute() {
		return route;
	}
	
	public void setRoute(List<String> route) {
		this.route = route;
	}
	
}
