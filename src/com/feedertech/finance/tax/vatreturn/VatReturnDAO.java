package com.feedertech.finance.tax.vatreturn;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;


public interface VatReturnDAO {
	
	VatReturnResultBean vatReturnPDFExport(String fromDate,String toDate);

	VatReturnBean getVATAmountDetails(VatReturnBean vatReturnBean);

	List<SelectivityBean> getYearList();

	ArrayList<VatReturnBean> getSRAmount(VatReturnBean vatReturnBean, String param);

	ArrayList<VatReturnBean> getRCAmount(VatReturnBean vatReturnBean);

	ArrayList<VatReturnBean> getOSAmount(VatReturnBean vatReturnBean);
	
	ArrayList<VatReturnBean> getZRAmount(VatReturnBean vatReturnBean);
	
ArrayList<VatReturnBean> getSST0Amount(VatReturnBean vatReturnBean);
	
	ArrayList<VatReturnBean> getSST6Amount(VatReturnBean vatReturnBean);
	
	

	ArrayList<VatReturnBean> getSRExpAmount(VatReturnBean vatReturnBean);

	ArrayList<VatReturnBean> getRCExpAmount(VatReturnBean vatReturnBean);

	ArrayList<VatReturnBean> getSRAmountJEA(VatReturnBean vatReturnBean);

	ArrayList<VatReturnBean> getZRExpAmount(VatReturnBean vatReturnBean);

	String finalizeVatReturn(VatReturnBean vatReturnBean);

	List<VatReturnBean> getVatReturnList();

	int deleteVatReturn(String docNo);

	Map<String, Object> getVatReturnByDocNo(String docNo);

	

}
