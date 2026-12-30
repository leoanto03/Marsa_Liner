package com.feedertech.salesmktg.chargetype;

import java.util.List;

public interface ChargeTypesDAO {
	public List<ChargeTypesBean> getChargesType();

	public boolean checkChargeType(String chargeType);

	public ChargeTypesResultBean insertChargeType(ChargeTypesBean bean);

	public ChargeTypesResultBean updateChargeType(ChargeTypesBean bean);

	public boolean deleteChargeType(String chargecode);

	public List<ChargeTypesBean> editChargeType(String chargeCode);

	public boolean editcheckChargeType(ChargeTypesBean bean);
}
