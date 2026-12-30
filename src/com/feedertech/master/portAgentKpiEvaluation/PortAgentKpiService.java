package com.feedertech.master.portAgentKpiEvaluation;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface PortAgentKpiService {

	public List<SelectivityBean> getAgentList();

	public List<PortAgentKpiBean> getSchemeList();

	public PortAgentKpiBean getKpiDetailsByScheme(String schemeCode);

	public PortAgentKpiBean save(PortAgentKpiBean bean)throws Exception;

	public List<PortAgentKpiBean> getList();

	public boolean  getDelete(String agentCode);

	public PortAgentKpiBean getEdit(String id);

	public PortAgentKpiBean update(PortAgentKpiBean bean) throws Exception ;

	public PortAgentKpiBean getView(String id);



}
