package com.feedertech.master.portform;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;



public interface PortDAO {
	
	public List<PortBean> getPortformList();

	public List<PortBean> getdepotptilist();

	public List<SelectivityBean> getDropdown();
   

	public PortBean insert(PortBean portform) throws Exception;

	public PortBean update(PortBean portform) throws Exception;
	
	public PortBean approve(PortBean portform) throws Exception;

	public PortBean deactivate(PortBean portform) throws Exception;

	public boolean delete(String portcode);

	public PortBean getEdit(String portcode);
	
	List<Map<String, Object>>  list(PortBean portMasterBean);
	
	public List<PortBean> portList(PortBean objPortBean,String formCode);

	public PortFreeDaysBean queryMasterInfo(PortBean objPortMasterInfo, String userId);
	
	public PortBean insertImport(List<PortBean>  portList) throws Exception;

	public List<SelectivityBean> getCountry(String region);

	public List<SelectivityBean> getPortcodeList();

	public List<SelectivityBean> getPortcslDepot();
}
