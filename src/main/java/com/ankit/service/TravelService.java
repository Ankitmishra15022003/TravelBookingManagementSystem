package com.ankit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ankit.entity.Travel;
import com.ankit.repository.TravelRepository;

@Service
public class TravelService implements ITravelService {

	@Autowired
	private TravelRepository travelRepository;

	@Override
	public void addTravel(Travel travel) {
		travelRepository.save(travel);

	}

	@Override
	public Iterable<Travel> getAllTravels() {
		Iterable<Travel> all = travelRepository.findAll();
		return all ;
	}

	@Override
	public Optional<Travel> findTravelById(Long id) {
		Optional<Travel> byId = travelRepository.findById(id);
		return byId ;
	}

}
