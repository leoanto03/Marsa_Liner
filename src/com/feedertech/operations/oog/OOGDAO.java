package com.feedertech.operations.oog;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

public interface OOGDAO {
	List<OOGBean> getDangerousGoodsList();

	OOGResultBean getAutoGenNo();

	OOGResultBean saveDG(OOGBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	OOGBean getdgDetail(int parseInt);

	OOGBean edit(Integer dgId);

	OOGResultBean edit(OOGBean dgBean, HttpServletRequest request);

	OOGResultBean saveasDraftDG(OOGBean dgBean, HttpServletRequest request);

	OOGResultBean updateasreq(OOGBean dgBean, HttpServletRequest request);

	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception;

	String saveDGRecordUpload(List<OOGBean> dangerousGoodsFileUploadBeanList);

	List<OOGBean> getdetaillist(String voyage, String status);

	OOGResultBean bulkApprove(List<OOGBean> dgBean);

	OOGResultBean bulkApproveReject(List<OOGBean> dgBean);

}
