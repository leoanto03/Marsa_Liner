package com.feedertech.operations.documentation;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface FreshBillOfLaddingDAO {
	List<FreshBillOfLaddingBean> getfreshbillOfLaddingList(int limit, int offset) throws Exception;

	public boolean addfresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws Exception;

	public boolean deletefresh(String billNo) throws Exception;

	public FreshBillOfLaddingResultBean getPayer() throws Exception;

	public FreshBillOfLaddingResultBean getMLO();

	public FreshBillOfLaddingResultBean getPol() throws Exception;

	public FreshBillOfLaddingResultBean getPod() throws Exception;

	public List<SelectivityBean> getvoyage() throws Exception;

	public List<SelectivityBean> getvessel() throws Exception;

	FreshBillOfLaddingResultBean getvoyage(String vesselId) throws Exception;

	FreshBillOfLaddingResultBean getservice(String voyageNo) throws Exception;
	
	public boolean updatefresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException;
	public FreshBillOfLaddingBean edit(String blno) throws CustomException ;
	public BillOfLaddingResultBean editbillofladding(String objBlNo) ;
	public List<FreshBlContainerBean> editContainer(String blno) throws CustomException;
}
