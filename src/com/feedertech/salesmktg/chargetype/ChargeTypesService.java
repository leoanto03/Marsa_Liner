package com.feedertech.salesmktg.chargetype;

import java.util.List;

public interface ChargeTypesService {
	public List<ChargeTypesBean> getChargesType();

	public boolean checkChargeType(String chargeType);

	public ChargeTypesResultBean insertChargeType(ChargeTypesBean bean);

	public boolean deleteChargeType(String chargecode);

	public ChargeTypesResultBean updateChargeType(ChargeTypesBean bean);

	public List<ChargeTypesBean> editChargeType(String chargeCode);

	public boolean editcheckChargeType(ChargeTypesBean bean);
}
