package com.feedertech.operation.dpa.portnet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface PortNetDAO {

	List<CommonUtilityBean> getVoyage(String voyage);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public HashMap<String, String> getPortMaster();

	public HashMap<String, String> getSlotAct();

	public HashMap<String, String> getStack();

	public HashMap<String, String> getPortNetData();

	public String insertPortNetData(ArrayList<PortNetBean> list, String path) throws Exception;

	public List<PortNetBean> getGridPortNetData();

	public boolean deletePortNet(PortNetBean bean);

	public List<PortNetBean> searchGridPortNetData(PortNetBean obj);

	public boolean checkVesselVoyage(String vessel, String voyage);

	public HashMap<String, String> getSubSlotAct();

	List<String> getContainerNoList(String voyage, String pol, int parseInt);
}
