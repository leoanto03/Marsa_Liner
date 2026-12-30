package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

public interface OneOffDirectRateService {

	public List getCustomerList(String customerName);

	public OneOffDirectRateBean add(OneOffDirectRateBean oneOff, String userId) throws Exception;

	public List<OneOffDirectRateBean> getList(int limit, int offset);

	public OneOffDirectRateBean getEdit(String odrId);
	
	public OneOffDirectRateBean getViewdraft(String odrId);


	public OneOffDirectRateBean update(OneOffDirectRateBean oneOff, String userId) throws Exception;
	
	public OneOffDirectRateBean updatedraft(OneOffDirectRateBean oneOff, HttpServletRequest request) throws Exception;
	
	public OneOffDirectRateBean updateapprovedraft(OneOffDirectRateBean oneOff, HttpServletRequest request) throws Exception;

	public OneOffDirectRateBean rejectdraft(OneOffDirectRateBean oneOff, HttpServletRequest request) throws Exception;



	public boolean delete(String oneOff);

	public List getPortByIso(String portIso);

	public void insertFiles(String odrId, String originalFilename, String filepath);

	public OneOffDirectRateBean getSailingDate(String port, String voyage);

	public List<OneOffDirectRateBean> getPortISoCodeList();

}
