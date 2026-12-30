package com.feedertech.finance.tax.tds.tdstax;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class TdsTaxServiceImpl implements TdsTaxService {
	@Autowired
	TdsTaxDAO tdsTaxDAO;

	@Override
	public List<TdsTaxBean> getTdsNatureList() throws CustomException {
		return tdsTaxDAO.getTdsNatureList();
	}

	@Override
	public boolean save(TdsTaxBean tdsNatureBeanObj) throws CustomException {
		return tdsTaxDAO.save(tdsNatureBeanObj);
	}

	@Override
	public TdsTaxBean edit(String tdsNatureCode) throws CustomException {
		return tdsTaxDAO.edit(tdsNatureCode);
	}

	@Override
	public boolean updateTds(TdsTaxBean tdsNatureBeanObj) throws CustomException {
		return tdsTaxDAO.updateTds(tdsNatureBeanObj);
	}

	@Override
	public boolean deleteTdsNature(String tdsNatureCode) throws CustomException {
		return tdsTaxDAO.deleteTdsNature(tdsNatureCode);
	}

	@Override
	public TdsTaxResultBean getVendorList() throws CustomException {
		return tdsTaxDAO.getVendorList();
	}

	@Override
	public TdsTaxResultBean getTdsNatureList(String vendorCode) throws CustomException {
		return tdsTaxDAO.getTdsNatureList(vendorCode);
	}

	@Override
	public TdsTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException {
		return tdsTaxDAO.getTdsNatureData(vendorCode, tdsNatureCode);
	}
}
