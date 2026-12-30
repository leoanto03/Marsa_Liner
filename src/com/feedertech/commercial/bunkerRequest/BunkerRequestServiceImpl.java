package com.feedertech.commercial.bunkerRequest;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class BunkerRequestServiceImpl implements BunkerRequestService {

	@Autowired
	BunkerRequestDAO bunkerRequestdao;

	@Override
	public List<BunkerRequestBean> getBunkerRequestList() throws CustomException {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getBunkerRequestList();
	}
	

	@Override
	public List<BunkerRequestBean> getBunkerRequestConfirmList() throws CustomException {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getBunkerRequestConfirmList();
	}


	@Override
	public List getVessel() {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getVessel();

	}

	@Override
	public String getFlag(String vesselId) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getFlag(vesselId);
	}

	@Override
	public boolean checkETDofPort(String voyage, String port, String requiredDateFrom) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.checkETDofPort(voyage, port, requiredDateFrom);
	}

	@Override
	public List getVoyage() {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getVoyage();

	}

	@Override
	public BunkerRequestResultBean getPortList() {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getPortList();
	}

	@Override
	public BunkerRequestBean saveRequest(BunkerRequestBean objRequestBean, String userId, String companyCode, HttpServletRequest request)
			throws CustomException {
		return bunkerRequestdao.saveRequest(objRequestBean, userId, companyCode, request);
	}

	@Override
	public BunkerRequestBean editdata(String requestid) throws CustomException {

		return bunkerRequestdao.editdata(requestid);
	}

	@Override
	public BunkerRequestResultBean getVesselList(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return bunkerRequestdao.getVesselList(formCode, userDetails.getUserId());
	}

	@Override
	public BunkerRequestResultBean getVoyageList(String vesselCode) throws Exception {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getVoyageList(vesselCode);
	}

	@Override
	public boolean updateData(BunkerRequestBean objRequestBean, String userId, String companyCode) throws Exception {
		return bunkerRequestdao.updateData(objRequestBean, userId, companyCode);
	}

	@Override
	public boolean deleteData(String requestid) throws Exception {
		// TODO Auto-generated method stub
		return bunkerRequestdao.deleteData(requestid);
	}

	@Override
	public boolean approveBunker(String requestid, String userId, String companyCode) throws Exception {
		return bunkerRequestdao.approveBunker(requestid, userId, companyCode);
	}

	@Override
	public boolean unlockBunker(String requestid) throws Exception {
		// TODO Auto-generated method stub
		return bunkerRequestdao.unlockBunker(requestid);
	}

	@Override
	public String generateExcelReport(BunkerRequestBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return bunkerRequestdao.generateExcelReport(objRequestBean, path, number);
	}

	@Override
	public String approveBunkerMail(String requestid) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.approveBunkerMail(requestid);
	}

	@Override
	public boolean approveBunkerRow(String requestid) throws Exception {
		return bunkerRequestdao.approveBunkerRow(requestid);
	}
	
	@Override
	public String generateBunkerDueReport(BunkerRequestBean objRequestBean, String exportFilesPath) {
		return bunkerRequestdao.generateBunkerDueReport( objRequestBean,  exportFilesPath) ;
	}
	
	@Override
	public BunkerRequestResultBean sendBunekrDueMail(BunkerRequestBean objRequestBean) {
		return bunkerRequestdao.sendBunekrDueMail(objRequestBean);
	}


	@Override
	public String generateBunkerDueReportNew(BunkerRequestBean objRequestBean, String exportFilesPath) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.generateBunkerDueReportNew( objRequestBean,  exportFilesPath);
	}
	
	@Override
	public String generatePaidSuppliedReport(BunkerRequestBean objRequestBean, String exportFilesPath) {
		return bunkerRequestdao.generatePaidSuppliedReport( objRequestBean,  exportFilesPath) ;
	}


	@Override
	public BunkerRequestBean saveBunkerROB(BunkerRequestBean objRequestBean, String userId, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.saveBunkerROB( objRequestBean,  userId, request) ;
	}


	@Override
	public List<BunkerRequestBean> getbunkerRobEntrylist() {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getbunkerRobEntrylist() ;
	}


	@Override
	public BunkerRequestResultBean getLastPort(String voyage) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.getLastPort(voyage) ;
	}


	@Override
	public BunkerRequestBean bunkerRObEdit(String requestid) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.bunkerRObEdit(requestid) ;
	}


	@Override
	public BunkerRequestBean updateBunkerROB(BunkerRequestBean objRequestBean, String userId, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.updateBunkerROB(objRequestBean,userId) ;
	}


	@Override
	public boolean deleteBunkerRob(String requestid) {
		// TODO Auto-generated method stub
		return bunkerRequestdao.deleteBunkerRob(requestid);
	}


	@Override
	public boolean sendPriceEnquiry(BunkerRequestBean bean) throws Exception {
		// TODO Auto-generated method stub
		return bunkerRequestdao.sendPriceEnquiry(bean);
	}
}
