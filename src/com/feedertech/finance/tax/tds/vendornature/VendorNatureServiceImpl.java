package com.feedertech.finance.tax.tds.vendornature;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class VendorNatureServiceImpl implements VendorNatureService {
	@Autowired
	VendorNatureDAO vendorNatureDAO;

	@Override
	public List<VendorNatureBean> getTdsNatureList() throws CustomException {
		return vendorNatureDAO.getTdsNatureList();
	}

	@Override
	public boolean save(VendorNatureBean tdsNatureBeanObj) throws CustomException {
		return vendorNatureDAO.save(tdsNatureBeanObj);
	}

	@Override
	public VendorNatureBean edit(String tdsNatureCode) throws CustomException {
		return vendorNatureDAO.edit(tdsNatureCode);
	}

	@Override
	public boolean updateTds(VendorNatureBean tdsNatureBeanObj) throws CustomException {
		return vendorNatureDAO.updateTds(tdsNatureBeanObj);
	}

	@Override
	public boolean deleteTdsNature(String tdsNatureCode) throws CustomException {
		return vendorNatureDAO.deleteTdsNature(tdsNatureCode);
	}

	@Override
	public VendorNatureResultBean getVendorList() throws CustomException {
		return vendorNatureDAO.getVendorList();
	}
}
