package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.List;

public interface CustPayCodeService {

	public CustPayCodeResultBean save(CustPayCodeBean objBean);

	public List<CustPayCodeBean> getList(int limit, int offset);

	public CustPayCodeBean getEditList(String customercode);

	public CustPayCodeResultBean update(CustPayCodeBean objBean);

	public boolean sendMailToLegal(CustPayCodeBean objBean);

	public CustPayCodeResultBean insertFiles(String customercode, String originalFilename, String filepath, Integer refCode, String refId);

	public boolean sendMailToPricing(CustPayCodeBean objBean);

	public boolean reqMoreInformation(CustPayCodeBean objBean);

	public CustPayCodeResultBean delete(String customercode);

	public CustPayCodeResultBean deleteFiles(String file, String refCode, String customercode);
	
}
