package pti.sb_airplanes_mvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import pti.sb_airplanes_mvc.dto.AirplaneDto;
import pti.sb_airplanes_mvc.dto.CaptainDto;
import pti.sb_airplanes_mvc.dto.CaptainFlightTimeDto;
import pti.sb_airplanes_mvc.dto.FlightDto;
import pti.sb_airplanes_mvc.service.AppService;


@Controller
public class AppController {

	private AppService service;

	@Autowired
	public AppController(AppService service) {
		super();
		this.service = service;
	}
	
	
	
	@GetMapping("/airplanes/sorted")
	public String getAirplanesSortedByDepartureDate(Model model) {
		
		List<AirplaneDto> airPlaneDtoList = service.getAirPlanesSortedByDepDate();	
		model.addAttribute("airPlaneDtoList", airPlaneDtoList);
		
		return "airplanes_sorted.html";
	}
	
	
	
	@GetMapping("/airplanes/flighttime")
	public String getAirplanesWithFlightTime(Model model) {
		
		List<AirplaneDto> airPlaneDtoList = service.getAirplanesWithFlightTime();	
		model.addAttribute("airPlaneDtoList", airPlaneDtoList);
			
		return "airplanes_flighttimes.html";
	}
	
	
	
	@GetMapping("/captains/flightminutes")
	public String getCaptainsFlightMinutes(Model model) {
		
		List<CaptainFlightTimeDto> captainFlightTimeDtoList = service.getCaptainFlightMinutes();
		model.addAttribute("captainFlightTimeDtoList", captainFlightTimeDtoList);
		
		return "captains_flightminutes.html";
	}
	
	
	
	@GetMapping("/captains/transfer")
	public String getRoundTripCaptains(Model model) {
	    
		List<CaptainDto> captainDtoList = service.getCaptainsReturnWithTransfer();
	    model.addAttribute("captainDtoList", captainDtoList);
	    
	    return "captains_transfer.html";
	}
	
	
	
	@GetMapping("/route/rome-to-amsterdam")
	public String getRomeToAmsterdamRoute(Model model) {
	    
		List<FlightDto> flighDtoList = service.getRouteFromRomeToAmsterdam();
	    model.addAttribute("flighDtoList", flighDtoList);
	    
	    return "route_rome_to_amsterdam.html";
	}
}
