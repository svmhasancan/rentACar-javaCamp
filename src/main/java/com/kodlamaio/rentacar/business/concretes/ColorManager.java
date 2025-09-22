package com.kodlamaio.rentacar.business.concretes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodlamaio.rentacar.business.abstracts.ColorService;
import com.kodlamaio.rentacar.core.utilities.results.DataResult;
import com.kodlamaio.rentacar.core.utilities.results.Result;
import com.kodlamaio.rentacar.core.utilities.results.SuccessDataResult;
import com.kodlamaio.rentacar.core.utilities.results.SuccessResult;
import com.kodlamaio.rentacar.dataAccess.abstracts.ColorDao;
import com.kodlamaio.rentacar.entities.concretes.Color;

@Service
public class ColorManager implements ColorService{
	private ColorDao colorDao;

	@Autowired
	public ColorManager(ColorDao colorDao) {
		super();
		this.colorDao = colorDao;
	}

	@Override
	public DataResult<List<Color>> getAll() {
		return new SuccessDataResult<List<Color>>(this.colorDao.findAll(),"Renkler Listelendi");
	}

	@Override
	public Result add(Color color) {
		this.colorDao.save(color);
		return new SuccessResult("Renk Eklendi");
	}
}
