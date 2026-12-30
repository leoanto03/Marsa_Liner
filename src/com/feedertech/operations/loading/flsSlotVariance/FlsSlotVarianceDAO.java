package com.feedertech.operations.loading.flsSlotVariance;

import java.sql.SQLException;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface FlsSlotVarianceDAO {

	public List<FlsSlotVarianceSlotBean> getViewSlotVarianceSummary(String voyage, String pol, int polSequence, String pod, String slotAc,
			String mlo);
	
	public List<FlsSlotVarianceSlotBean> SlotMessageVarianceCheck(String voyage, String pol, int polSequence, String pod, String slotAc,
			String mlo);
	
	public List<FlsSlotVarianceSlotBean> getViewLsBookVarianceDetails(String voyage, String pol,  String pod, String slotAc,
			String mlo);
	
	public boolean flsSlotVarianceRefresh() throws SQLException;

	public String getVesselName(String voyage);

	public String getLastRefreshed();
	
	public List<CommonUtilityBean> getMLO();

	public boolean checkTaskExcuting();
	
	public List<String> getVarianceDetails(String voyage,String pol,int id);

	
}
