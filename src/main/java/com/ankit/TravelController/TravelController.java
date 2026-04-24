package com.ankit.TravelController;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.ankit.entity.Travel;
import com.ankit.service.ITravelService;

@Controller
public class TravelController {

	@Autowired
	private ITravelService travelService;

	public void addTravel(Travel travel) {
		travelService.addTravel(travel);
		System.out.println("Travel booking added successfully.");
	}

	public void retrieveAllTravels() {
		Iterable<Travel> travels = travelService.getAllTravels();

		for (Travel travel : travels) {
			System.out.println(travel);
		}
	}

	public void findTravelById(Long id) {
		Optional<Travel> travel = travelService.findTravelById(id);

		if (travel.isPresent()) {
			System.out.println(travel.get());
		} else {
			System.out.println("Travel booking not found.");
		}
	}

}
