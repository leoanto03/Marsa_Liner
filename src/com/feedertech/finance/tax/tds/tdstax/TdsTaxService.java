package com.feedertech.finance.tax.tds.tdstax;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TdsTaxService {
	List<TdsTaxBean> getTdsNatureList() throws CustomException;

	boolean save(TdsTaxBean tdsNatureBeanObj) throws CustomException;

	TdsTaxBean edit(String tdsNatureCode) throws CustomException;

	boolean updateTds(TdsTaxBean tdsNatureBeanObj) throws CustomException;

	boolean deleteTdsNature(String tdsNatureCode) throws CustomException;

	TdsTaxResultBean getVendorList() throws CustomException;

	TdsTaxResultBean getTdsNatureList(String vendorCode) throws CustomException;

	TdsTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException;
}
