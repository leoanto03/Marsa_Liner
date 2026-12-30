package com.feedertech.operation.dpa.portmsg;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface PortMsgDAO {
	public List<CommonUtilityBean> getVessel();

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public List<CommonUtilityBean> getSlot();

	public int portMsgExist(PortMsgBean bean);

	public List<PortMsgBean> getportMsgData(PortMsgBean bean);

	public List<PortMsgBean> getPortNetData(PortMsgBean bean);

	public List<PortMsgBean> getPortNetMloData(PortMsgBean bean);

	public boolean insertPortMsg(List<PortMsgBean> list, PortMsgBean bean);

	public boolean deleteData(PortMsgBean bean);

	public List<PortMsgBean> getPortNetMloData();
}
