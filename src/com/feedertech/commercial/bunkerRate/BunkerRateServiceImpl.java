package com.feedertech.commercial.bunkerRate;

import java.util.List;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Transactional
@Service
public class BunkerRateServiceImpl implements BunkerRateService {

	@Autowired
	BunkerRateDAO objBunkerRateDAO;

	@Override
	public List<BunkerRateBean> getBunkerRateList() throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.getBunkerRateList();
	}

	@Override
	public List<BunkerRateBean> getSupplierName() throws CustomException {

		return objBunkerRateDAO.getSupplierName();
	}

	@Override
	public List<BunkerRateBean> getBunkerRequest() throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.getBunkerRequest();
	}
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		objBunkerRateDAO.insertFiles(dbCode,filename,path);
		
	}

	@Override
	public boolean addBunkerRate(BunkerRateBean objBunkerRateBean) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.addBunkerRate(objBunkerRateBean);
	}

	@Override
	public BunkerRateBean onChangeSupplier(String supplierName) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.onChangeSupplier(supplierName);
	}

	@Override
	public BunkerRateBean delete(String quotationId) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.delete(quotationId);
	}

	@Override
	public BunkerRateBean edit(String quotationId) throws CustomException {
		return objBunkerRateDAO.edit(quotationId);
	}

	@Override
	public boolean updateBunkerRate(BunkerRateBean objBunkerRateBean) throws CustomException {
		return objBunkerRateDAO.updateBunkerRate(objBunkerRateBean);
	}
	
	@Override
	public boolean draftupdate(BunkerRateBean objBunkerRateBean) throws CustomException {
		return objBunkerRateDAO.draftupdate(objBunkerRateBean);
	}

	@Override
	public BunkerRateResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException {
		return objBunkerRateDAO.uploadBunkerFile(file, filePath);
	}

	@Override
	public BunkerRateBean getBargingFuelType(String bunkerNo) throws CustomException {
		return objBunkerRateDAO.getBargingFuelType(bunkerNo);
	}

	@Override
	public BunkerRateResultBean getPolList() throws CustomException {
		return objBunkerRateDAO.getPolList();
	}

	@Override
	@Transactional
	public BunkerRateBean approveBunker(BunkerRateBean bunkerRateBean) throws CustomException {
		return objBunkerRateDAO.approveBunker(bunkerRateBean);
	}

	@Override
	public BunkerRateResultBean getBunkerConfirmList() {
		return objBunkerRateDAO.getBunkerConfirmList();
	}

	@Override
	public BunkerRateBean printBunkerConfirmation(String bunkerRequestNo, String quotationId) {
		return objBunkerRateDAO.printBunkerConfirmation(bunkerRequestNo, quotationId);
	}

	@Override
	public boolean draftapproveBunker(BunkerRateBean bunkerRateBean) {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.draftApproveBunker(bunkerRateBean);
	}

	@Override
	public BunkerRateBean getBunkerRequestDetails(String bunkerRequestNo) {
		return objBunkerRateDAO.getBunkerRequestDetails(bunkerRequestNo);
	}

	@Override
	public BunkerRateResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception {
		return objBunkerRateDAO.sendMailToBunkerSupplier(bunkerConfRefNo, context);
	}

	@Override
	public BunkerRateResultBean searchlist(BunkerRateBean refbean) {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.searchlist(refbean);
	}

	@Override
	public BunkerRateResultBean getallbunkerQuoteList() {
		return objBunkerRateDAO.getallbunkerQuoteList();
	}

	@Override
	public BunkerRateResultBean requestSurvey(BunkerRateBean objBunkerRateBean) throws CustomException {
		return objBunkerRateDAO.requestSurvey(objBunkerRateBean);
	}

}
