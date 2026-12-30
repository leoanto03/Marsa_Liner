package com.feedertech.operation.dpa.portmsg;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface PortMsgService {
	public List<CommonUtilityBean> getVessel();

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public List<PortMsgBean> searchData(PortMsgBean bean);

	public List<CommonUtilityBean> getSlot();

	public List<PortMsgBean> getPortNetMloData(PortMsgBean bean);

	public List<PortMsgBean> getPortNetMloData();

	public boolean insertPortMsg(List<PortMsgBean> list, PortMsgBean bean);
}
