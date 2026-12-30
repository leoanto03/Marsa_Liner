package com.feedertech.finance.tax.tds.vendornature;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VendorNatureService {
	List<VendorNatureBean> getTdsNatureList() throws CustomException;

	boolean save(VendorNatureBean tdsNatureBeanObj) throws CustomException;

	VendorNatureBean edit(String tdsNatureCode) throws CustomException;

	boolean updateTds(VendorNatureBean tdsNatureBeanObj) throws CustomException;

	boolean deleteTdsNature(String tdsNatureCode) throws CustomException;

	VendorNatureResultBean getVendorList() throws CustomException;
}
