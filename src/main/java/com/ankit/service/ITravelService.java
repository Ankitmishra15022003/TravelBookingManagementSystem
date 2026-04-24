package com.ankit.service;

import java.util.Optional;

import com.ankit.entity.Travel;

public interface ITravelService {
	
	void addTravel(Travel travel);
	Iterable<Travel> getAllTravels();
	Optional<Travel> findTravelById(Long id);

}
