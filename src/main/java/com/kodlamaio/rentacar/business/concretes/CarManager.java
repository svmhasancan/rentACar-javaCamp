package com.kodlamaio.rentacar.business.concretes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodlamaio.rentacar.business.abstracts.CarService;
import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.core.utilities.results.SuccessDataResult;
import com.kodlamaio.rentacar.core.utilities.results.SuccessResult;
import com.kodlamaio.rentacar.dataAccess.abstracts.CarDao;
import com.kodlamaio.rentacar.entities.concretes.Car;

@Service
public class CarManager implements CarService{

	private CarDao carDao;
	
	@Autowired
	public CarManager(CarDao carDao) {
		super();
		this.carDao = carDao;
	}

	@Override
	public DataResult<List<Car>> getAll() {
		return new SuccessDataResult<List<Car>>(this.carDao.findAll(),"Araçlar Listelendi");
	}

	@Override
	public Result add(Car car) {
		this.carDao.save(car);
		return new SuccessResult("Araç Eklendi");
	}

	@Override
	public DataResult<List<Car>> getByCarName(String carName) {
		return new SuccessDataResult<List<Car>>(this.carDao.getByName(carName));
	}

	@Override
	public DataResult<List<Car>> getByCarNameContains(String carName) {
		return new SuccessDataResult<List<Car>>(this.carDao.getByNameContains(carName));
	}

	@Override
	public DataResult<List<Car>> getByCarNameStartsWith(String carName) {
		return new SuccessDataResult<List<Car>>(this.carDao.getByNameStartsWith(carName));
	}

	@Override
	public DataResult<List<Car>> getByBrandIn(List<Integer> brands) {
		return new SuccessDataResult<List<Car>>(this.carDao.getByBrandIn(brands));
	}
}
