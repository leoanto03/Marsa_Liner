package com.feedertech.finance.tax.vesselreturn.freighttax;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class FreightTaxServiceImpl implements FreightTaxService {
	@Autowired
	FreightTaxDAO freightTaxDAO;

	@Override
	public List<FreightTaxBean> getFreightTaxList() throws CustomException {
		return freightTaxDAO.getFreightTaxList();
	}

	@Override
	public boolean save(FreightTaxBean freightTaxBeanObj) throws CustomException {
		return freightTaxDAO.save(freightTaxBeanObj);
	}

	@Override
	public FreightTaxBean edit(String freightTaxCode) throws CustomException {
		return freightTaxDAO.edit(freightTaxCode);
	}

	@Override
	public boolean updateTds(FreightTaxBean freightTaxBeanObj) throws CustomException {
		return freightTaxDAO.updateTds(freightTaxBeanObj);
	}

	@Override
	public boolean deleteFreightTax(String freightTaxCode) throws CustomException {
		return freightTaxDAO.deleteFreightTax(freightTaxCode);
	}

	@Override
	public FreightTaxResultBean getDropDownList() throws CustomException {
		return freightTaxDAO.getDropDownList();
	}

	@Override
	public FreightTaxResultBean getTdsNatureList(String vendorCode) throws CustomException {
		return freightTaxDAO.getTdsNatureList(vendorCode);
	}

	@Override
	public FreightTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException {
		return freightTaxDAO.getTdsNatureData(vendorCode, tdsNatureCode);
	}

	@Override
	public List<FreightTaxBean> getVesselList() {
		return freightTaxDAO.getVesselList();
	}

	@Override
	public List<FreightTaxBean> getVoyageList(String vesselCode) {
		return freightTaxDAO.getVoyageList(vesselCode);
	}

	@Override
	public List<FreightTaxBean> getPortList(String voyage) {
		return freightTaxDAO.getPortList(voyage);
	}

	@Override
	public FreightTaxBean getDates(FreightTaxBean freightTaxBean) {
		return freightTaxDAO.getDates(freightTaxBean);
	}
}
