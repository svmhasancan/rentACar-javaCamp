package com.kodlamaio.rentacar.business.abstracts;

import java.util.List;

import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.entities.concretes.Car;

public interface CarService {
	DataResult<List<Car>> getAll();
	Result add(Car car);
	
	DataResult<List<Car>> getByCarName(String carName);
	DataResult<List<Car>> getByCarNameContains(String carName);
	DataResult<List<Car>> getByCarNameStartsWith(String carName);
	DataResult<List<Car>> getByBrandIn(List<Integer> brands);
}