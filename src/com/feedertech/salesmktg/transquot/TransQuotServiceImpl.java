package com.feedertech.salesmktg.transquot;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;

@Transactional
@Service
public class TransQuotServiceImpl implements TransQuotService {

	@Autowired
	TransQuotDAO transQuotDAO;

	@Override
	@Cacheable(value = "defaultCache", key = "#gettransQuotList")
	public List<TransQuotBean> gettransQuotList(int limit, int offset, String gettransQuotList) throws Exception {
		System.out.println("inside getTransQuotList");
		return transQuotDAO.getTransQuotList(limit, offset);
	}

	@Override
	public List getQuotation() {

		return transQuotDAO.getQuotation();
	}

	@Override
	public List getPort() {
		return transQuotDAO.getPort();
	}
	
	@Override
	public List getPod() {
		return transQuotDAO.getPod();
	} 
	
	@Override
	public List<CommonUtilityBean> getPortISoCodeList() {
		return transQuotDAO.getPortISoCodeList();
	}

	@Override
	public List getServicePort(String service) {
		return transQuotDAO.getServicePort(service);
	}

	@Override
	public List<TransQuotBean> searchTransQuot(TransQuotBean transQuotBean) {
		return transQuotDAO.searchTransQuot(transQuotBean);

	}

	@Override
	public List getSurcharge() {
		return transQuotDAO.getSurcharge();
	}

	@Override
	public List getContainer() {
		return transQuotDAO.getContainer();
	}

	@Override
	public List getMloMaster() {
		return transQuotDAO.getMloMaster();
	}

	@Override
	public List getColumnType() {
		return transQuotDAO.getColumnType();
	}

	@Override
	public List<TransQuotBean> saveQuotationHeader(TransQuotBean lTransQuotBean) {
		return transQuotDAO.saveQuotationHeader(lTransQuotBean);

	}

	@Override
	public List<TransQuotBean> getQuotationSummary(String quotation) {
		return transQuotDAO.getQuotationSummary(quotation);
	}

	@Override
	public List<TransQuotBean> editQuotationSummary(String quotation) {
		return transQuotDAO.editQuotationSummary(quotation);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return transQuotDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return transQuotDAO.getSurchargeDefault();
	}

	@Override
	public void deleteQuotation(String quotation,String qppid) {
		transQuotDAO.deleteQuotation(quotation,qppid);

	}

	@Override
	public List<TransQuotBean> updateQuotationHeader(TransQuotBean lTransQuotBean) {
		return transQuotDAO.updateQuotationHeader(lTransQuotBean);
	}

	@Override
	public List<TransQuotBean> getVessel() {
		return transQuotDAO.getVessel();
	}

	@Override
	public List<TransQuotBean> getVoyage() {
		return transQuotDAO.getVoyage();
	}

	@Override
	public List getDropDownValue() {
		return transQuotDAO.getDropDownValue();
	}

	@Override
	public List<TransQuotBean> getVesselVoyage(String vessel) {
		return transQuotDAO.getVesselVoyage(vessel);
	}

	@Override
	public List getPotPort() {
		return transQuotDAO.getPotPort();
	}

	@Override
	public TransQuotResultBean popupcontrolctrl(TransQuotBean quotationBean) throws Exception {
		// TODO Auto-generated method stub
		return transQuotDAO.popupcontrolctrl(quotationBean);
	}

}
