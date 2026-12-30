package com.feedertech.finance.tax.tds.tdsnature;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TdsNatureService {

	List<TdsNatureBean> getTdsNatureList() throws CustomException;

	boolean save(TdsNatureBean tdsNatureBeanObj) throws CustomException;

	TdsNatureBean edit(String tdsNatureCode) throws CustomException;

	boolean updateTds(TdsNatureBean tdsNatureBeanObj) throws CustomException;

	boolean deleteTdsNature(String tdsNatureCode) throws CustomException;
}
