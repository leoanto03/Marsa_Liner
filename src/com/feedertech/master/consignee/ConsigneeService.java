package com.feedertech.master.consignee;

import java.util.List;

public interface ConsigneeService {

	List<ConsigneeBean> getConsigneeList(int limit, int offset) throws Exception;

	public boolean addconsignee(ConsigneeBean objConsigneeBean) throws Exception;

	public boolean deleteConfigee(String conId) throws Exception;

	public boolean updateConsignee(ConsigneeBean objConsigneeBean) throws Exception;

}
