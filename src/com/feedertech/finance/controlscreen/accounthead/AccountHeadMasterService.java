package com.feedertech.finance.controlscreen.accounthead;

import java.util.List;

import com.feedertech.finance.controlscreen.attributes.AttributeBean;

public interface AccountHeadMasterService {

	public AccountHeadMasterResultBean getSubGroupHead();

	List<AccountHeadMasterBean> getAcctHeadMasterList(int limit, int offset) throws Exception;

	public boolean addAcctHeadMaster(AccountHeadMasterBean objAccountHeadMasterBean, String userId) throws Exception;

	public AccountHeadMasterBean getAccountHeadValues(int subGrpAcctCode) throws Exception;

	public boolean updateAcctHeadMaster(AccountHeadMasterBean objAccountHeadMasterBean) throws Exception;

	public boolean deleteAcctHeadMaster(String subAcctHeadMstrCode) throws Exception;

	public List<AttributeBean> getAttributeList();

	public List<String> getSGAttributeList(String sSubGroupCode);
	
	public AccountHeadMasterResultBean getSubGroupHeadsgrp();
	
	public boolean checkAccHeadNameExist(AccountHeadMasterBean objAccountHeadMasterBean) throws Exception;

}
