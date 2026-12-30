package com.feedertech.legal.handOverRequest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HandOverRequestServiceImpl implements HandOverRequestService{
	@Autowired
	private HandOverRequestDAO handOverRequestDAO;

	@Override
	public HandOverRequestBean insert(HandOverRequestBean bean) {
		return handOverRequestDAO.insert(bean); 
	}
	
	@Override
	public HandOverRequestBean SaveDraft(HandOverRequestBean bean) {
		return handOverRequestDAO.SaveDraft(bean);
	}
	
	@Override
	public HandOverRequestBean sumbit(HandOverRequestBean bean) {
		return handOverRequestDAO.sumbit(bean); 
	}


	@Override
	public List<HandOverRequestBean> getList() {
		return handOverRequestDAO.getList();

	}

	@Override
	public HandOverRequestBean getEdit(Integer id) {
		return handOverRequestDAO.getEdit(id);
	}

	@Override
	public HandOverRequestBean update(HandOverRequestBean bean) {
		return handOverRequestDAO.update(bean);
	}

	@Override
	public boolean delete(Integer id) {
		return handOverRequestDAO.delete(id);
	}

	@Override
	public HandOverRequestBean getView(Integer id) {
		return handOverRequestDAO.getView(id);
	}

	@Override
	public List<HandOverRequestBean> getPreActiveAgentList() {
		return handOverRequestDAO.getPreActiveAgentList();
	}

	@Override
	public List<HandOverRequestBean> getActiveAgentList() {
		return handOverRequestDAO.getActiveAgentList();
	}
	
	
	@Override
	public List	<HandOverRequestBean> getReasonChangeList() {
		return handOverRequestDAO.getReasonChangeList();
	}


	@Override
	public HandOverRequestBean getPreActive(String preAgtId) {
		return handOverRequestDAO.getPreActive(preAgtId);
	}

	@Override
	public HandOverRequestBean getActive(String agtId) {
		return handOverRequestDAO.getActive(agtId);
	}

	@Override
	public HandOverRequestBean approve(HandOverRequestBean bean) {
		return handOverRequestDAO.approve(bean);
	}

	@Override
	public HandOverRequestBean reject(HandOverRequestBean bean) {
		return handOverRequestDAO.reject(bean);
	}
	
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		handOverRequestDAO.insertFiles(dbCode,filename,path);
		
	}

	@Override
	public List<HandOverRequestBean> getCountryList() {
	    return handOverRequestDAO.getCountryList();
	}


}
