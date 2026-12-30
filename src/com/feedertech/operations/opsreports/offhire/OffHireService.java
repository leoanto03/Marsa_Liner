package com.feedertech.operations.opsreports.offhire;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface OffHireService {

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesslCode) throws Exception;

	public List<SelectivityBean> getStreamFromPort(String voyageCode) throws Exception;

	public List<SelectivityBean> getStreamToPort(String voyageCode) throws Exception;

	public OffHireBean editOffHire(String offHireId) throws Exception;

	public boolean deleteOffHire(String hireId) throws Exception;

	public OffHireResultBean saveOffHire(OffHireBean offHireBean) throws Exception;

	public boolean updateOffHire(OffHireBean offHireBean) throws Exception;

	public List<OffHireBean> offHireList() throws Exception;

	public List<SelectivityBean> getPortOfCall() throws Exception;

	public OffHireBean viewDetailOffHireBean(String offHireId) throws Exception;
	
	public OffHireResultBean uploadFile(MultipartFile file, String fileName);
	
	public OffHireResultBean uploadOffhireFile(MultipartFile file, String fileName, String offfHireID);

	public void insertFiles(String offHireNumber, String  filename,String  path);

	public OffHireResultBean getOffhireList() throws CustomException;

	public String exportOffhireExcel(List<OffHireBean> ob, String path)  throws IOException;
	
	List<OffHireBean> getOffHireExcelReportList(OffHireBean offHireBean);

}
