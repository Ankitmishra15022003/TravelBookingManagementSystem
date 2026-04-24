package com.ankit.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ankit.entity.Travel;

@Repository
public interface TravelRepository extends CrudRepository<Travel, Long>{

}
