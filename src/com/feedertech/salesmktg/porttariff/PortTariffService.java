package com.feedertech.salesmktg.porttariff;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface PortTariffService {
	public List<PortTariffBean> getChargesType();

	public List<PortTariffBean> getCurrency();

	public List<PortTariffBean> getSlabOn();

	public List<PortTariffBean> searchPortTariff(PortTariffBean bean);

	public void copyPorttariff(PortTariffBean bean);

	public CommonUtilityBean insertPorttariff(PortTariffBean bean);
  public void updatePorttariff(PortTariffBean bean);

	public List editPortTariff(String id);

	public List<PortTariffBean> viewPortTariff(PortTariffBean bean);

	public void deletePortTariff(int id);

	public List getDropDownValue();

	public boolean checkChargeType(String chargeType);

	public PortTariffResultBean insertChargeType(PortTariffBean bean);
}
