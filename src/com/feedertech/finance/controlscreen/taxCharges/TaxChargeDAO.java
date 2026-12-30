package com.feedertech.finance.controlscreen.taxCharges;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TaxChargeDAO {

	public List<TaxChargeBean> getTaxList() throws CustomException;

	public TaxChargeResultBean getValueList() throws CustomException;

	public TaxChargeResultBean getTypeList() throws CustomException;

	public TaxChargeResultBean getSubTaxList() throws CustomException;

	public TaxChargeResultBean insertManageTax(TaxChargeBean objManage) throws CustomException;

	public boolean deleteTax(Integer taxId) throws CustomException;

	public TaxChargeBean editManageTax(Integer taxId) throws CustomException;

	public boolean updateManageTax(TaxChargeBean objManage) throws CustomException;

	public TaxChargeResultBean getAcctList(String subGrp);

	public String checkAccount(int taxTypeId, String formCode);

	public TaxChargeBean getChildTaxDetails(int subTaxId);
}
