package com.feedertech.finance.controlscreen.accounthead;

import java.util.List;

import com.feedertech.finance.controlscreen.attributes.AttributeBean;

public interface AccountHeadMasterDAO {

	public AccountHeadMasterResultBean getSubGroupHead();

	List<AccountHeadMasterBean> getAcctHeadMasterList(int limit, int offset) throws Exception;

	public boolean addAcctHeadMaster(AccountHeadMasterBean objSubGroupAccountBean, String userId) throws Exception;

	public AccountHeadMasterBean getAccountHeadValues(int subGrpAcctCode) throws Exception;

	public boolean updateAcctHeadMaster(AccountHeadMasterBean objSubGroupAccountBean) throws Exception;

	public boolean deleteAcctHeadMaster(String subGrpAcctCode) throws Exception;

	public List<AttributeBean> getAttributeList();

	public List<String> getSGAttributeList(String sSubGroupCode);
	
	public AccountHeadMasterResultBean getSubGroupHeadsgrp();

	public boolean checkAccHeadNameExist(AccountHeadMasterBean accountHeadMasterBean) throws Exception;

	//public AccountHeadMasterBean getAccountHeadValue(String AccountHeadCode) throws Exception;
}
