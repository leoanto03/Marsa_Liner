package com.feedertech.salesmktg.porttariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;

@Transactional
@Service
public class PortTariffServiceImpl implements PortTariffService {

	@Autowired
	PortTariffDAO objPortTariffDAO;

	@Override
	public List<PortTariffBean> searchPortTariff(PortTariffBean bean) {
		return objPortTariffDAO.searchPortTariff(bean);
	}

	@Override
	public List<PortTariffBean> getChargesType() {
		return objPortTariffDAO.getChargesType();
	}

	@Override
	public void copyPorttariff(PortTariffBean bean) {
		objPortTariffDAO.copyPorttariff(bean);

	}

	@Override
	public List<PortTariffBean> getCurrency() {
		return objPortTariffDAO.getCurrency();

	}

	@Override
	public List<PortTariffBean> getSlabOn() {
		return objPortTariffDAO.getSlabOn();
	}

	@Override
	public CommonUtilityBean insertPorttariff(PortTariffBean bean) {
		return objPortTariffDAO.insertPorttariff(bean);

	}
  @Override
	public void updatePorttariff(PortTariffBean bean) {
		objPortTariffDAO.updatePorttariff(bean);

	}

	@Override
	public List editPortTariff(String id) {
		return objPortTariffDAO.editPortTariff(id);

	}

	@Override
	public List<PortTariffBean> viewPortTariff(PortTariffBean bean) {
		return objPortTariffDAO.viewPortTariff(bean);
	}

	@Override
	public void deletePortTariff(int id) {
		objPortTariffDAO.deletePortTariff(id);
	}

	@Override
	public List getDropDownValue() {

		return objPortTariffDAO.getDropDownValue();
	}

	@Override
	public boolean checkChargeType(String chargeType) {

		return objPortTariffDAO.checkChargeType(chargeType);
	}

	@Override
	public PortTariffResultBean insertChargeType(PortTariffBean bean) {
		return objPortTariffDAO.insertChargeType(bean);
	}

}
