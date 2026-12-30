package com.feedertech.master.portform;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;





public interface PortService {
	
	public List<PortBean> getPortformList();

	public List<PortBean> getdepotptilist();

	public PortBean insert(PortBean portform) throws Exception;

	public PortBean update(PortBean portform) throws Exception;
	
	public PortBean approve(PortBean portform) throws Exception;

	public PortBean deactivate(PortBean portform) throws Exception;

	public boolean delete(String portcode);

	public PortBean getEdit(String portcode);
	
    public PortFreeDaysBean exportQueryEditor(String exportFilesPath, PortBean objWholeData);    
	
	public List<SelectivityBean> getDropdown();

	public boolean exportExcel(String filePath,PortBean objPortBean,String formCode);
	
	public PortFreeDaysBean queryMasterInfo(PortBean bean, String userId);

	public PortBean uploadFile(MultipartFile file);

	public PortBean insertImport(List<PortBean>  portList) throws Exception;

	public List<SelectivityBean> getCountry(String region);
	
	public List<SelectivityBean> getPortcodeList();

	public List<SelectivityBean> getPortcslDepot();

}
