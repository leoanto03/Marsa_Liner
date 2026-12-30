package com.feedertech.operations.dangerousGoods;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface DangerousGoodsService {

	List<DangerousGoodsBean> getDangerousGoodsList();

	DangerousGoodsResultBean getAutoGenNo();

	DangerousGoodsResultBean saveDG(DangerousGoodsBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	DangerousGoodsBean getdgDetail(int parseInt);

	DangerousGoodsBean edit(Integer dgId);

	DangerousGoodsResultBean updateDG(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean saveasDraftDG(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean updateasreq(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	String bulkUploadfile(MultipartFile file) throws IOException;

	List<DangerousGoodsFileUploadBean> getdetaillist(String voyage );

	DangerousGoodsResultBean bulkApprove(List<DangerousGoodsFileUploadBean> dgBean);

	DangerousGoodsResultBean bulkApproveReject(List<DangerousGoodsFileUploadBean> dgBean);

	public void insertFiles(String dgno, String fileName, String filepath);

	String uploadfileNew(MultipartFile file);
	

	DangerousGoodsResultBean updateasAppr(DangerousGoodsBean dgBean, HttpServletRequest request);

	DangerousGoodsResultBean updtasreject(DangerousGoodsBean dgBean, HttpServletRequest request);

	boolean deleteDgGoods(Integer dNo);

	public DangerousGoodsResultBean getDGTicketsync() throws Exception;

	DangerousGoodsResultBean updateCreateTktDG(String fromMailId, String toId, String subject, String recvTime, String openButtonTime, String mailContnt);

	String updatecloseTktDG(String fromMailId, String subject);

	String updateopenTktDG(String fromMailId, String subject);

	List<DangerousGoodsTktBean> tktList(DangerousGoodsTktBean dgBean);

	String closeTktDG(String internetmsgid , String closeby);

	String openTktDG(String openby, String internetmsgid);

	public String generateExcelReport(DangerousGoodsTktBean objRequestBean, String exportFilesPath, String number);

	String deleteTktDG(String internetmsgid, String deleteBy);

 
	boolean deleteTkt(String dNo);

String changeStatus(String updateby,String internetmsgid, String remarks, String actiontype);

DGstatisticsBean dgstatscnt(DGstatisticsBean objRequestBean);

DangerousGoodsResultBean getDgPieforAprRejStats(DGstatisticsBean objRequestBean);

DangerousGoodsResultBean getCountDetails(String status, String month, String year);

String generateCountDetailsExcel(DangerousGoodsTktBean objRequestBean, String exportFilesPath, String number);

DangerousGoodsResultBean updateRemarks(DangerousGoodsTktBean dgBean);

DangerousGoodsResultBean getFollowDetails(String tkt);

Integer gettesttat();

DangerousGoodsResultBean getDGstatsLineGraph(DGstatisticsBean objRequestBean);

List<SelectivityBean> getDgUsersList();

}
