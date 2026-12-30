package com.feedertech.finance.controlscreen.creditgroup;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.sector.VesselSectorResultBean;

public interface CreditGroupService {

	VesselSectorResultBean getCustomer() throws CustomException;

	public boolean saveCredit(CreditGroupBean saveBean) throws CustomException;

	public CreditGroupResultBean getList();

	public CreditGroupBean getEditList(String id) throws Exception;

	boolean updateData(CreditGroupBean updateBean) throws Exception;

	boolean deleteData(String groupId) throws Exception;

	boolean nameCheck(String name) throws Exception;

}
