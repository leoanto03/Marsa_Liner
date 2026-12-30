package com.feedertech.legal.handOverRequest;

import java.util.List;

public interface HandOverRequestService {

	public HandOverRequestBean insert(HandOverRequestBean bean);
	
	public HandOverRequestBean sumbit(HandOverRequestBean bean);
	
	public HandOverRequestBean SaveDraft(HandOverRequestBean bean);

	public List<HandOverRequestBean> getList();

	public HandOverRequestBean getEdit(Integer id);

	public HandOverRequestBean update(HandOverRequestBean bean);

	public boolean delete(Integer id);
	

	public HandOverRequestBean getView(Integer id);

	public List<HandOverRequestBean> getPreActiveAgentList();

	public List<HandOverRequestBean> getActiveAgentList();
	
	public List<HandOverRequestBean> getReasonChangeList();

	public HandOverRequestBean getPreActive(String preAgtId);

	public HandOverRequestBean getActive(String agtId);

	public HandOverRequestBean approve(HandOverRequestBean bean);

	public HandOverRequestBean reject(HandOverRequestBean bean);
	
	public void insertFiles(String dbCode,String  filename,String  path) ;

	public List<HandOverRequestBean> getCountryList();
}
