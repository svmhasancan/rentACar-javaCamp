package com.kodlamaio.rentacar.api.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kodlamaio.rentacar.business.abstracts.CarService;
import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.entities.concretes.Car;

@RestController
@RequestMapping("api/cars")
public class CarsController {
	private CarService carService;

	@Autowired
	public CarsController(CarService carService) {
		super();
		this.carService = carService;
	}
	
	@GetMapping("/getAll")
	public DataResult<List<Car>> getAll(){
		return this.carService.getAll();
	}
	
	@PostMapping("/add")
	public Result add(@RequestBody Car car) {
		return this.carService.add(car);
	}
	
	@GetMapping("/getByCarName")
	public DataResult<List<Car>> getByCarName(@RequestParam String carName){
		return this.carService.getByCarName(carName);
	}
	
	@GetMapping("/getByCarNameStartsWith")
	public DataResult<List<Car>> getByCarNameStartsWith(@RequestParam String carName){
		return this.carService.getByCarNameStartsWith(carName);
	}
	
	@GetMapping("/getByCarNameContains")
	public DataResult<List<Car>> getByCarNameContains(@RequestParam String carName){
		return this.carService.getByCarNameContains(carName);
	}
	
	@GetMapping("/getByBrandIn")
	public DataResult<List<Car>> getByBrandIn(@RequestParam List<Integer> brands){
		return this.carService.getByBrandIn(brands);
	}
}
