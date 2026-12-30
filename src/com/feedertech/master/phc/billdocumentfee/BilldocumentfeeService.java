package com.feedertech.master.phc.billdocumentfee;

import java.util.List;

public interface BilldocumentfeeService {

	List<BilldocumentfeeBean> getBillList(int limit, int offset) throws Exception;

	public boolean addBilldoc(BilldocumentfeeBean objBilldocumentfeeBean) throws Exception;

	public BilldocumentfeeResultBean getLocationName() throws Exception;

	public BilldocumentfeeResultBean getMLO() throws Exception;

	public boolean deletebill(String feeId) throws Exception;

	public boolean updatebill(BilldocumentfeeBean objBilldocumentfeeBean) throws Exception;

	public BilldocumentfeeBean getbillValues(String feeId) throws Exception;

}
