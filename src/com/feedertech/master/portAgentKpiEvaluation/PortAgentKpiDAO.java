package com.feedertech.master.portAgentKpiEvaluation;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface PortAgentKpiDAO {

	List<SelectivityBean> getAgentList();

	List<PortAgentKpiBean> getSchemeList();

	public PortAgentKpiBean getKpiDetailsByScheme(String schemeCode);

	public PortAgentKpiBean save(PortAgentKpiBean bean) throws Exception;

	List<PortAgentKpiBean> getList();

	public  boolean  getDelete(String agentCode);

	PortAgentKpiBean getEdit(String id);

	PortAgentKpiBean update(PortAgentKpiBean bean);

	PortAgentKpiBean getView(String id);

	


}
