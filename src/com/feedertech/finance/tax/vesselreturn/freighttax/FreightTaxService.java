package com.feedertech.finance.tax.vesselreturn.freighttax;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface FreightTaxService {
	List<FreightTaxBean> getFreightTaxList() throws CustomException;

	boolean save(FreightTaxBean freightTaxBeanObj) throws CustomException;

	FreightTaxBean edit(String freightTaxCode) throws CustomException;

	boolean updateTds(FreightTaxBean freightTaxBeanObj) throws CustomException;

	boolean deleteFreightTax(String freightTaxCode) throws CustomException;

	FreightTaxResultBean getDropDownList() throws CustomException;

	FreightTaxResultBean getTdsNatureList(String vendorCode) throws CustomException;

	FreightTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException;

	List<FreightTaxBean> getVesselList();

	List<FreightTaxBean> getVoyageList(String vesselCode);

	List<FreightTaxBean> getPortList(String voyage);

	FreightTaxBean getDates(FreightTaxBean freightTaxBean);
}
