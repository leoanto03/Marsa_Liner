package com.feedertech.finance.tax.tds.tdsnature;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class TdsNatureServiceImpl implements TdsNatureService {

	@Autowired
	TdsNatureDAO tdsNatureDAO;

	@Override
	public List<TdsNatureBean> getTdsNatureList() throws CustomException {
		return tdsNatureDAO.getTdsNatureList();
	}

	@Override
	public boolean save(TdsNatureBean tdsNatureBeanObj) throws CustomException {
		return tdsNatureDAO.save(tdsNatureBeanObj);
	}

	@Override
	public TdsNatureBean edit(String tdsNatureCode) throws CustomException {
		return tdsNatureDAO.edit(tdsNatureCode);
	}

	@Override
	public boolean updateTds(TdsNatureBean tdsNatureBeanObj) throws CustomException {
		return tdsNatureDAO.updateTds(tdsNatureBeanObj);
	}

	@Override
	public boolean deleteTdsNature(String tdsNatureCode) throws CustomException {
		return tdsNatureDAO.deleteTdsNature(tdsNatureCode);
	}
}
