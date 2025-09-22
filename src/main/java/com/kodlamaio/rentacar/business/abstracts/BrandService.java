package com.kodlamaio.rentacar.business.abstracts;

import java.util.List;

import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.entities.concretes.Brand;

public interface BrandService {
	DataResult<List<Brand>> getAll();
	Result add(Brand brand);
}
