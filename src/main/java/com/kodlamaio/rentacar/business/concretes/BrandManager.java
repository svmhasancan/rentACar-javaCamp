package com.kodlamaio.rentacar.business.concretes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodlamaio.rentacar.business.abstracts.BrandService;
import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.core.utilities.results.SuccessDataResult;
import com.kodlamaio.rentacar.core.utilities.results.SuccessResult;
import com.kodlamaio.rentacar.dataAccess.abstracts.BrandDao;
import com.kodlamaio.rentacar.entities.concretes.Brand;

@Service
public class BrandManager implements BrandService{
	
	private BrandDao brandDao;
	
	@Autowired
	public BrandManager(BrandDao brandDao) {
		super();
		this.brandDao = brandDao;
	}

	@Override
	public DataResult<List<Brand>> getAll() {
		return new SuccessDataResult<List<Brand>>(this.brandDao.findAll(),"Markalar Listelendi");
	}

	@Override
	public Result add(Brand brand) {
		this.brandDao.save(brand);
		return new SuccessResult("Marka Eklendi!");
	}
	
}
