package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.List;

public interface CustPayCodeDAO {

	public CustPayCodeResultBean save(CustPayCodeBean objBean);

	public List<CustPayCodeBean> getList(int limit, int offset);

	public CustPayCodeBean getEditList(String customercode);

	public CustPayCodeResultBean update(CustPayCodeBean objBean);

	public CustPayCodeResultBean insertFiles(String customercode, String filename, String path, Integer refCode, String refId);
	
	public boolean updateRequestDate(CustPayCodeBean objBean);

	public boolean updateAppRejDate(CustPayCodeBean objBean);

	public boolean reqMoreInformation(CustPayCodeBean objBean);

	public CustPayCodeResultBean delete(String customercode);

	public CustPayCodeResultBean deleteFiles(String file, String refCode, String customercode);
	
}
