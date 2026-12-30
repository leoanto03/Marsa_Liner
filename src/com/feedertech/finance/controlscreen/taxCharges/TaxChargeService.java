package com.feedertech.finance.controlscreen.taxCharges;

import java.util.List;

public interface TaxChargeService {
	
	List<TaxChargeBean> getTaxList() throws Exception;

	TaxChargeResultBean getValueList() throws Exception;

	TaxChargeResultBean getTypeList() throws Exception;

	TaxChargeResultBean getSubTaxList() throws Exception;

	public TaxChargeResultBean insertManageTax(TaxChargeBean taxchargeBean) throws Exception;

	public boolean deleteTax(Integer taxId) throws Exception;

	public TaxChargeBean editManageTax(Integer taxId) throws Exception;

	public boolean updateManageTax(TaxChargeBean taxchargeBean) throws Exception;

	TaxChargeResultBean getAcctList(String subGrp);

	String checkAccount(int taxTypeId, String formCode);

	TaxChargeBean getChildTaxDetails(int subTaxId);

}
