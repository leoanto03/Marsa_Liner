package com.feedertech.finance.controlscreen.estimates.breakupservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;

@Service
public class BreakupServiceImpl implements BreakupService {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public void addBreakup(BreakupBean breakupBean) {
		
		String accountHeadCode = breakupBean.getAccountHeadCode();
		List<String> otherCostAccountHeadCodes = new ArrayList<>();
		
		if(accountHeadCode.equals("20050005")) {
			
			// Port Tariff Breakup
			jdbcTemplate.update(PortTariffDetailsQueryUtil.PORT_TARIFF_CHARGE_SAVE,
					breakupBean.getVoyageId(), breakupBean.getPortCode().trim(), breakupBean.getPortSeq(),
					breakupBean.getChargeType(), CommonUtil.round(breakupBean.getBcAmount(), 2),
					CommonUtil.round(breakupBean.getTcAmount(), 2), breakupBean.getTax(), breakupBean.getExchangeRate());
			
		} else if (accountHeadCode.equals("20050001")) {
			
			// Agency Tariff Breakup
			jdbcTemplate.update(EstimatesQueryUtil.AGENCY_TARIFF_CHARGE_SAVE, breakupBean.getVoyageId(), breakupBean.getPortCode(), breakupBean.getPortSeq(),
					breakupBean.getChargeType(), breakupBean.getBcAmount(), breakupBean.getUserId());
			
		} else if (accountHeadCode.endsWith("20050004")) {
			
			// THC Tariff Breakup
			jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { breakupBean.getVoyageId(), breakupBean.getPortCode(), breakupBean.getPortSeq(), breakupBean.getChargeType(), breakupBean.getBcAmount(), breakupBean.getUserId()  });
			
		} else if (otherCostAccountHeadCodes.contains(accountHeadCode)) {
			
			// Other Cost Breakup
			jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
					new Object[] { breakupBean.getVoyageId(), breakupBean.getPortCode(), breakupBean.getPortSeq(),
							breakupBean.getChargeType(), breakupBean.getBcAmount(), breakupBean.getUserId() });
			
		}
	
		
	}

}
