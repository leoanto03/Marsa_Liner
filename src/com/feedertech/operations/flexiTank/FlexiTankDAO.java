package com.feedertech.operations.flexiTank;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

public interface FlexiTankDAO {
	List<FlexiTankBean> getDangerousGoodsList();

	FlexiTankResultBean getAutoGenNo();

	FlexiTankResultBean saveDG(FlexiTankBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	FlexiTankBean getdgDetail(int parseInt);

	FlexiTankBean edit(Integer dgId);

	FlexiTankResultBean edit(FlexiTankBean dgBean, HttpServletRequest request);

	FlexiTankResultBean saveasDraftDG(FlexiTankBean dgBean, HttpServletRequest request);

	FlexiTankResultBean updateasreq(FlexiTankBean dgBean, HttpServletRequest request);

	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception;

	String saveDGRecordUpload(List<FlexiTankBean> dangerousGoodsFileUploadBeanList);

	List<FlexiTankBean> getdetaillist(String voyage, String status);

	FlexiTankResultBean bulkApprove(List<FlexiTankBean> dgBean);

	FlexiTankResultBean bulkApproveReject(List<FlexiTankBean> dgBean);

}
