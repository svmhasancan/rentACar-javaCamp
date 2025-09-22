package com.kodlamaio.rentacar.dataAccess.abstracts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodlamaio.rentacar.entities.concretes.Car;

public interface CarDao extends JpaRepository<Car, Integer>{
	List<Car> getByName(String carName);
	List<Car> getByNameContains(String carName);
	List<Car> getByNameStartsWith(String carName);
	List<Car> getByBrandIn(List<Integer> brands);
}