package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.util.List;

public interface OneOffDirectRateDAO {

	public List getCustomerList(String customerName);

	public OneOffDirectRateBean add(OneOffDirectRateBean oneOff, String userId) throws Exception;

	public List<OneOffDirectRateBean> getCustomerList(int limit, int offset);

	public OneOffDirectRateBean getEdit(String odrId);
	
	public OneOffDirectRateBean getViewdraft(String odrId);


	public OneOffDirectRateBean update(OneOffDirectRateBean oneOff, String userId) throws Exception;
	
	public OneOffDirectRateBean updatedraft(OneOffDirectRateBean oneOff) throws Exception;
	
	
	public OneOffDirectRateBean updateapprove(OneOffDirectRateBean oneOff) throws Exception;

	public OneOffDirectRateBean updatereject(OneOffDirectRateBean oneOff) throws Exception;


	public boolean delete(String oneOff);

	public List getPortByIso(String portIso);

	public void insertFiles(String odrId, String filename, String path);

	public OneOffDirectRateBean getSailingDate(String port, String voyage);

	public String getcustomername(String customerName);
	
	public String getemail(String userId);

	public List<OneOffDirectRateBean> getPortISoCodeList();

	public String getccmail(String odrid);

	public String getccmodifymail(String odrId);


}
