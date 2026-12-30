package com.feedertech.operation.dpa.portmsg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;

@Transactional
@Service
public class PortMsgServiceImpl implements PortMsgService {

	@Autowired
	PortMsgDAO objPortMsgDAO;

	@Override
	public List<CommonUtilityBean> getVessel() {
		return objPortMsgDAO.getVessel();
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		return objPortMsgDAO.getVoyage(vessel);
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		return objPortMsgDAO.getVoyagePort(voyage);
	}

	@Override
	public List<PortMsgBean> searchData(PortMsgBean bean) {

		int count = objPortMsgDAO.portMsgExist(bean);

		if (count > 0) {
			return objPortMsgDAO.getportMsgData(bean);
		} else {
			return objPortMsgDAO.getPortNetData(bean);
		}

	}

	@Override
	public List<CommonUtilityBean> getSlot() {
		return objPortMsgDAO.getSlot();
	}

	@Override
	public List<PortMsgBean> getPortNetMloData(PortMsgBean bean) {
		return objPortMsgDAO.getPortNetMloData(bean);
	}

	@Override
	public boolean insertPortMsg(List<PortMsgBean> list, PortMsgBean bean) {
		return objPortMsgDAO.insertPortMsg(list, bean);
	}

	@Override
	public List<PortMsgBean> getPortNetMloData() {
		return objPortMsgDAO.getPortNetMloData();
	}

}
