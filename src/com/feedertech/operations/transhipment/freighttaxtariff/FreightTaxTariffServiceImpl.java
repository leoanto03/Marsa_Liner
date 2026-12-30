package com.feedertech.operations.transhipment.freighttaxtariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class FreightTaxTariffServiceImpl implements FreightTaxTariffService {
	
	@Autowired
	FreightTaxTariffDAO FreightTaxTariffDAO;

	@Override
	public boolean addFreightTax(FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException {
		return FreightTaxTariffDAO.addFreightTax(objFreightTaxTariffBean);
	}

	@Override
	public List<FreightTaxTariffBean> getList(int limit, int offset) {
		return FreightTaxTariffDAO.getList(limit, offset);
	}

	@Override
	public FreightTaxTariffBean getRateControlEditList(String rateControlCode) {
		return FreightTaxTariffDAO.getRateControlEditList(rateControlCode);
	}

	@Override
	public boolean updateRateControl(FreightTaxTariffBean objFreightTaxTariffBean) {
		return FreightTaxTariffDAO.updateRateControl(objFreightTaxTariffBean);
	}

	@Override
	public boolean deleteTax(String rCode) {
		return FreightTaxTariffDAO.deleteTax(rCode);
	}

	@Override
	public boolean CheckAgfDateRange(FreightTaxTariffBean objFreightTaxTariffBean) {
		return FreightTaxTariffDAO.CheckAgfDateRange(objFreightTaxTariffBean);
	}

}
