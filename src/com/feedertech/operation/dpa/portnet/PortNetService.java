package com.feedertech.operation.dpa.portnet;

import java.util.HashMap;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;

public interface PortNetService {

	List<CommonUtilityBean> getVoyage(String voyage);

	public List<CommonUtilityBean> getVoyagePort(String voyage);

	public HashMap<String, String> getPortMaster();

	public String getUploadFile(MultipartFile file, String filepath) throws Exception;

	public HashMap<String, String> getSlotAct();

	public HashMap<String, String> getStack();

	public HashMap<String, String> getPortNetData();

	public List<PortNetBean> getGridPortNetData();

	public boolean deletePortNet(PortNetBean bean);

	public HashMap<String, String> getSubSlotAct();

	public List<PortNetBean> searchGridPortNetData(PortNetBean obj);

}
