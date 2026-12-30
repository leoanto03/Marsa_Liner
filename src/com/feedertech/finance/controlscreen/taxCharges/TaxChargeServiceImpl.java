package com.feedertech.finance.controlscreen.taxCharges;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaxChargeServiceImpl implements TaxChargeService{

	@Autowired
	TaxChargeDAO manageTaxDAO;

	@Override
	public List<TaxChargeBean> getTaxList() throws Exception {
		return manageTaxDAO.getTaxList();
	}

	@Override
	public TaxChargeResultBean getValueList() throws Exception {
		// TODO Auto-generated method stub
		return manageTaxDAO.getValueList();

	}

	@Override
	public TaxChargeResultBean getTypeList() throws Exception {
		// TODO Auto-generated method stub return manageSubTaxDAO.getTypeList();
		return manageTaxDAO.getTypeList();
	}

	@Override
	public TaxChargeResultBean getSubTaxList() throws Exception {
		// TODO Auto-generated method stub return manageSubTaxDAO.getTypeList();
		return manageTaxDAO.getSubTaxList();
	}

	@Override
	public TaxChargeResultBean insertManageTax(TaxChargeBean taxchargeBean) throws Exception {
		// TODO Auto-generated method stub
		return manageTaxDAO.insertManageTax(taxchargeBean);
	}

	@Override
	public boolean deleteTax(Integer taxId) throws Exception {
		return manageTaxDAO.deleteTax(taxId);

	}

	@Override
	public TaxChargeBean editManageTax(Integer taxId) throws Exception {
		// TODO Auto-generated method stub
		return manageTaxDAO.editManageTax(taxId);
	}

	@Override
	public boolean updateManageTax(TaxChargeBean taxchargeBean) throws Exception {
		// TODO Auto-generated method stub
		return manageTaxDAO.updateManageTax(taxchargeBean);
	}

	@Override
	public TaxChargeResultBean getAcctList(String subGrp) {
		// TODO Auto-generated method stub
		return manageTaxDAO.getAcctList(subGrp);
	}

	@Override
	public String checkAccount(int taxTypeId, String formCode) {
		return manageTaxDAO.checkAccount(taxTypeId, formCode);
	}

	@Override
	public TaxChargeBean getChildTaxDetails(int subTaxId) {
		return manageTaxDAO.getChildTaxDetails(subTaxId);
	}
	
	
	
}
