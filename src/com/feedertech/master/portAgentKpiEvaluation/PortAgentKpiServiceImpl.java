package com.feedertech.master.portAgentKpiEvaluation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Service
public class PortAgentKpiServiceImpl implements PortAgentKpiService{

	@Autowired
	private PortAgentKpiDAO portdao;

	// Trade-team notification recipient (placeholder until the distribution list is finalised)
	private static final String TRADE_TEAM_EMAIL = "gowtham@paragondynamics.in";

	@Override
	public List<SelectivityBean> getAgentList() {
		// TODO Auto-generated method stub
		return portdao.getAgentList();
	}

	@Override
	public List<PortAgentKpiBean> getSchemeList() {
		// TODO Auto-generated method stub
		return portdao.getSchemeList();
	}

	@Override
	public PortAgentKpiBean getKpiDetailsByScheme(String schemeCode) {
		// TODO Auto-generated method stub
		return portdao.getKpiDetailsByScheme(schemeCode);
	}

	
	@Override
	public PortAgentKpiBean save(PortAgentKpiBean bean)throws Exception {

		PortAgentKpiBean result = portdao.save(bean);
		notifyTradeTeam(bean);
		return result;
	}

	// Email the trade team when a Port Agent KPI Evaluation is submitted.
	// Uses the standard MailUtility.sendMail (disabled in dev, enabled in production);
	// a mail failure must never break the save, hence the swallowed try/catch.
	private void notifyTradeTeam(PortAgentKpiBean bean) {
		try {
			String agent  = (bean.getAgentName()  != null) ? bean.getAgentName()  : bean.getAgentCode();
			String scheme = (bean.getSchemeName() != null) ? bean.getSchemeName() : bean.getSchemeCode();
			String score  = (bean.getFinalScore() != null) ? String.valueOf(bean.getFinalScore()) : "-";

			StringBuilder body = new StringBuilder();
			body.append("A new Port Agent KPI Evaluation has been submitted.\n\n");
			body.append("Agent           : ").append(agent  != null ? agent  : "-").append("\n");
			body.append("Scheme          : ").append(scheme != null ? scheme : "-").append("\n");
			body.append("Evaluation Freq : ").append(bean.getEvalFreq() != null ? bean.getEvalFreq() : "-").append("\n");
			body.append("Final Score     : ").append(score).append("\n\n");
			body.append("Please review it in the Port Agent KPI Evaluation screen.");

			Email email = new Email();
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(new String[] { TRADE_TEAM_EMAIL });
			email.setSubject("New Port Agent KPI Evaluation Submitted");
			email.setBodyText(body.toString());

			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<PortAgentKpiBean> getList() {
		// TODO Auto-generated method stub
		return portdao.getList();
	}

	@Override
	public boolean  getDelete(String agentCode) {
		// TODO Auto-generated method stub
		return portdao.getDelete(agentCode);
	}

	@Override
	public PortAgentKpiBean getEdit(String id) {
		// TODO Auto-generated method stub
		return portdao.getEdit(id);
	}

	@Override
	public PortAgentKpiBean update(PortAgentKpiBean bean) throws Exception {
		// TODO Auto-generated method stub
		return portdao.update(bean);
		
	}

	@Override
	public PortAgentKpiBean getView(String id) {
		// TODO Auto-generated method stub
		return portdao.getView(id);
	}


}
