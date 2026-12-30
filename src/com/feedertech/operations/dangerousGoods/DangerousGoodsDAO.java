package com.feedertech.operations.dangerousGoods;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

public interface DangerousGoodsDAO {
	List<DangerousGoodsBean> getDangerousGoodsList();

	DangerousGoodsResultBean getAutoGenNo();

	DangerousGoodsResultBean saveDG(DangerousGoodsBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	DangerousGoodsBean getdgDetail(int parseInt);

	DangerousGoodsBean edit(Integer dgId);

	DangerousGoodsResultBean edit(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean saveasDraftDG(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean updateasreq(DangerousGoodsBean dgBean, HttpServletRequest request);

	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception;

	String saveDGRecordUpload(List<DangerousGoodsFileUploadBean> dangerousGoodsFileUploadBeanList);

	List<DangerousGoodsFileUploadBean> getdetaillist(String voyage );

	DangerousGoodsResultBean bulkApprove(List<DangerousGoodsFileUploadBean> dgBean);

	DangerousGoodsResultBean bulkApproveReject(List<DangerousGoodsFileUploadBean> dgBean);

	public void insertFiles(String dgno, String fileName, String filepath);

	String uploadfileNew(MultipartFile file);

	DangerousGoodsResultBean updateasAppr(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean updtasreject(DangerousGoodsBean dgBean, HttpServletRequest request);

	String uploadFile(ArrayList<DangerousGoodsBean> slotList, DangerousGoodsBean objFileUploadBean) throws Exception;

	boolean deleteDgGoods(Integer dNo);

	DangerousGoodsResultBean updateCreateTktDG(String fromMailId, String toId, String subject, String recvTime, String openButtonTime, String mailContnt);

	String updatecloseTktDG(String fromMailId, String subject);

	String updateopenTktDG(String fromMailId, String subject);

	DangerousGoodsResultBean TktAutoCreate(List<DangerousGoodsTktBean> tktCreateList);

	List<DangerousGoodsTktBean> tktList(DangerousGoodsTktBean dgBean);

	String closeTktDG(String internetmsgid, String closeby);

	String openTktDG(String openby, String internetmsgid);

	String deleteTktDG(String internetmsgid, String deleteBy);

	boolean deleteTkt(String dNo);

	DangerousGoodsResultBean TktAutoCreateDuringSync(List<DangerousGoodsTktBean> tktCreateList);

	String changeStatus(String updateby,String internetmsgid, String remarks, String actiontype);

	DGstatisticsBean dgstatscnt(DGstatisticsBean objRequestBean);

	DangerousGoodsResultBean getDgPieforAprRejStats(DGstatisticsBean objRequestBean);

	DangerousGoodsResultBean getCountDetails(String status, String month, String year);

	DangerousGoodsResultBean updateRemarks(DangerousGoodsTktBean dgBean);

	DangerousGoodsResultBean getFollowDetails(String tkt);

	DangerousGoodsResultBean getDGstatsLineGraph(DGstatisticsBean objRequestBean);

	List<SelectivityBean> getDgUsersList();

 
}
