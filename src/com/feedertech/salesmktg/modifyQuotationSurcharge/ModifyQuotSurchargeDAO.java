package com.feedertech.salesmktg.modifyQuotationSurcharge;

import java.util.ArrayList;
import java.util.List;

public interface ModifyQuotSurchargeDAO {
	public List<ModifyQuotSurchargeBean> getSurcharges();

	public ArrayList getquotationsRecords(ModifyQuotSurchargeBean bean);
	
	public ArrayList getquotationsRecordsForModify(ModifyQuotSurchargeBean bean);
	
	public ArrayList getDefaultList(ModifyQuotSurchargeBean bean);

	public ModifyQuotSurchargeResultBean increaseQuotSurcharges(ModifyQuotSurchargeBean lbean)throws Exception;
	
	public ModifyQuotSurchargeResultBean grincreamentCreateNew(ModifyQuotSurchargeBean lbean)throws Exception;
	
	public List<ModifyQuotSurchargeBean> getCustomerList(String category);
	
}
