package com.feedertech.salesmktg.chargetype;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class ChargeTypesServiceImpl implements ChargeTypesService {

	@Autowired
	ChargeTypesDAO objChargeTypesDAO;

	@Override
	public List<ChargeTypesBean> getChargesType() {
		return objChargeTypesDAO.getChargesType();
	}

	@Override
	public boolean checkChargeType(String chargeType) {

		return objChargeTypesDAO.checkChargeType(chargeType);
	}

	@Override
	public ChargeTypesResultBean insertChargeType(ChargeTypesBean bean) {
		return objChargeTypesDAO.insertChargeType(bean);
	}

	@Override
	public boolean deleteChargeType(String chargecode) {
		return objChargeTypesDAO.deleteChargeType(chargecode);
	}

	@Override
	public ChargeTypesResultBean updateChargeType(ChargeTypesBean bean) {
		return objChargeTypesDAO.updateChargeType(bean);
	}

	@Override
	public List<ChargeTypesBean> editChargeType(String chargeCode) {
		return objChargeTypesDAO.editChargeType(chargeCode);
	}

	@Override
	public boolean editcheckChargeType(ChargeTypesBean bean) {
		return objChargeTypesDAO.editcheckChargeType(bean);
	}

}
