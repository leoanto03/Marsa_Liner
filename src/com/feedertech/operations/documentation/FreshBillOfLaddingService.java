package com.feedertech.operations.documentation;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface FreshBillOfLaddingService {
	List<FreshBillOfLaddingBean> getfreshbillOfLaddingList(int limit, int offset) throws Exception;

	public boolean deletefresh(String billNo) throws Exception;

	public boolean addfresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws Exception;

	public FreshBillOfLaddingResultBean getMLO() throws Exception;

	public FreshBillOfLaddingResultBean getPayer() throws Exception;

	public FreshBillOfLaddingResultBean getPol() throws Exception;

	public FreshBillOfLaddingResultBean getPod() throws Exception;

	public List<SelectivityBean> getvessel() throws Exception;

	public FreshBillOfLaddingResultBean getvoyage(String vesselId) throws Exception;

	public FreshBillOfLaddingResultBean getservice(String voyageNo) throws Exception;
	
	public boolean updatefresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException;
	public FreshBillOfLaddingBean edit(String blno) throws CustomException ;
	
	public String GeneratedBLPDFformat(BillOfLaddingBean objbean, String pdfFile, String image1);
	
	public BillOfLaddingResultBean editbillofladding(String objBlNo) ;
}
