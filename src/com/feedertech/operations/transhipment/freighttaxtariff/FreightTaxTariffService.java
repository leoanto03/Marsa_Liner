package com.feedertech.operations.transhipment.freighttaxtariff;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface FreightTaxTariffService {

	boolean addFreightTax(FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException;

	List<FreightTaxTariffBean> getList(int limit, int offset);

	FreightTaxTariffBean getRateControlEditList(String rateControlCode);

	boolean updateRateControl(FreightTaxTariffBean objFreightTaxTariffBean);

	boolean deleteTax(String rCode);

	boolean CheckAgfDateRange(FreightTaxTariffBean objFreightTaxTariffBean);

}
