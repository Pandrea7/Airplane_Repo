package pti.sb_airplanes_mvc.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import pti.sb_airplanes_mvc.db.AirplaneRepository;
import pti.sb_airplanes_mvc.dto.AirplaneDto;
import pti.sb_airplanes_mvc.dto.CaptainDto;
import pti.sb_airplanes_mvc.dto.CaptainFlightTimeDto;
import pti.sb_airplanes_mvc.dto.FlightDto;
import pti.sb_airplanes_mvc.model.Airplane;


@Service
public class AppService {
	
	private AirplaneRepository airplaneRepository;
	

	public AppService(AirplaneRepository airplaneRepository) {
		super();
		this.airplaneRepository = airplaneRepository;
	}



	public List<AirplaneDto> getAirPlanesSortedByDepDate() {
		
		List<AirplaneDto> airplaneDtoList = new ArrayList<>();
				
		Iterable<Airplane> airplanes = airplaneRepository.findAll();
		
		List<Airplane> airplaneList = new ArrayList<>();

		for (Airplane airplane : airplanes) {
		    airplaneList.add(airplane);
		}
		
		sortAirplanesByDepDate(airplaneList);
		
		
		for(Airplane airplane : airplaneList) {
				
			airplaneDtoList.add(airplaneToAirplaneDto(airplane));	
		}
		
		return airplaneDtoList;
	}
	
	
	
	private AirplaneDto airplaneToAirplaneDto(Airplane airplane) {
			
		AirplaneDto airplaneDto = new AirplaneDto(
				airplane.getDepCity(),
				airplane.getDepDate(),
				airplane.getArrCity(),
				airplane.getArrDate(),
				airplane.getFlightNumber(),
				airplane.getCaptain());
		
		return airplaneDto;
	}
	
	
	

	public List<AirplaneDto> getAirplanesWithFlightTime() {
		
		List<AirplaneDto> airplaneDtoList = new ArrayList<>();
		
		Iterable<Airplane> airplanes = airplaneRepository.findAll();
				
		for(Airplane airplane : airplanes) {
				
			airplaneDtoList.add(airplaneToAirplaneDto(airplane));	
		}
		
		return airplaneDtoList;
	}
	
	
	
	
	public List<CaptainFlightTimeDto> getCaptainFlightMinutes(){
		
		List<CaptainFlightTimeDto> captainFlightTimeDtoList = new ArrayList<>();
		
		Iterable<Airplane> airplanes = airplaneRepository.findAll();
		
		for(Airplane airplane : airplanes) {
				
			AirplaneDto airplaneDto = airplaneToAirplaneDto(airplane);
			String captain = airplaneDto.getCaptain();
			long flightMinutes = airplaneDto.getFlightTime();
				
				boolean found = false;
				for(CaptainFlightTimeDto dto : captainFlightTimeDtoList) {
					
					if(dto.getCaptain().equals(captain)) {
						
						dto.setTotalFlightMinutes(dto.getTotalFlightMinutes() + flightMinutes);					
						found = true;
						break;
					}
				}
				
				if(!found) {
					
					captainFlightTimeDtoList.add(new CaptainFlightTimeDto(captain, flightMinutes));
				}
		}
		
		return captainFlightTimeDtoList;
	}
	
	
	
	
	public List<CaptainDto> getCaptainsReturnWithTransfer(){
		
		List<CaptainDto> captainDtoList = new ArrayList<>();
		
		
		Map<String, List<Airplane>> flightsOfCaptain = new HashMap<>();
		
			for (Airplane airplane : airplaneRepository.findAll()) {
				
				String captain = airplane.getCaptain();
				
				if (!flightsOfCaptain.containsKey(captain)) {
					
					flightsOfCaptain.put(captain, new ArrayList<>());
				}
				
				flightsOfCaptain.get(captain).add(airplane);
			}
				
		
		for (String captain : flightsOfCaptain.keySet()) {
			
			List<Airplane> flights = flightsOfCaptain.get(captain);
			
			sortAirplanesByDepDate(flights);
			
			if (flights.size() >= 3) {
				
				String startCity = flights.get(0).getDepCity();
				
				List<String> route = new ArrayList<>();
	            route.add(startCity);
	            
	            for (Airplane flight : flights) {
	            	
	            	route.add(flight.getArrCity());

	                if (route.size() >= 4 && flight.getArrCity().equals(startCity)) {
	                	
	                	captainDtoList.add(new CaptainDto(captain, route));
	                    break;  
	                }		
				}
			}
		}

		return captainDtoList;
	}
	
	
	
	
	private void sortAirplanesByDepDate(List<Airplane> flights) {
	   
		for (int index = 0; index < flights.size() - 1; index++) {
	        
			for (int iteration = 0; iteration < flights.size() - 1 - index; iteration++) {
	            
				if (flights.get(iteration).getDepDate().compareTo(flights.get(iteration + 1).getDepDate()) > 0) {
	                
					Airplane swap = flights.get(iteration);
	                flights.set(iteration, flights.get(iteration + 1));
	                flights.set(iteration + 1, swap);
	            }
	        }
	    }
	}
	
	
	
	
	public List<FlightDto> getRouteFromRomeToAmsterdam(){
		
		List<FlightDto> flightDtoList = new ArrayList<>();
		
		Iterable<Airplane> airplanes = airplaneRepository.findAll();
		
		List<Airplane> airplaneList = new ArrayList<>();

		for (Airplane airplane : airplanes) {
		    airplaneList.add(airplane);
		}
		
		sortAirplanesByDepDate(airplaneList);
				
		String currentCity = "Róma";
	    LocalDateTime arrivalTime = null;

	    while (!currentCity.equals("Amsterdam")) {
	        
	    	Airplane nextFlight = null;

	        for (Airplane airplane : airplaneList) {
	            
	        	if (airplane.getDepCity().equals(currentCity)) {
	                
	        		if (arrivalTime == null || !airplane.getDepDate().isBefore(arrivalTime)) {
	                   
	        			nextFlight = airplane;
	                    break;
	                }
	            }
	        }

	        if (nextFlight == null) {
	            break;
	        }

	        long waitingMinutes = 0;
	        if (arrivalTime != null) {
	            waitingMinutes = java.time.Duration.between(arrivalTime, nextFlight.getDepDate()).toMinutes();
	        }

	        flightDtoList.add(new FlightDto(
	            nextFlight.getDepCity(),
	            nextFlight.getDepDate(),
	            nextFlight.getArrCity(),
	            nextFlight.getArrDate(),
	            waitingMinutes));

	        currentCity = nextFlight.getArrCity();
	        arrivalTime = nextFlight.getArrDate();
	    }
			
		return flightDtoList;		
	}
	
}
