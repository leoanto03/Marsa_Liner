package com.feedertech.operations.opsreports.offhire;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface OffHireDao {

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception;

	public List<SelectivityBean> getStreamFromPort(String voyageCode) throws Exception;

	public List<SelectivityBean> getStreamToPort(String voyageCode) throws Exception;

	public OffHireBean editOffHire(String offHireId) throws Exception;

	public boolean deleteOffHire(String hireId) throws Exception;

	public OffHireResultBean saveOffHire(OffHireBean offHireBean) throws Exception;

	public boolean updateOffHire(OffHireBean offHireBean) throws Exception;

	public List<OffHireBean> offHireList() throws Exception;

	public List<SelectivityBean> getPortOfCall() throws Exception;

	public OffHireBean viewOffHire(String offHireId) throws Exception;
	
	public OffHireBean viewOffHire(String voyage,Integer portSeq) throws Exception;
	
	public void insertFiles(String offHireNumber, String  filename,String  path);

	public OffHireResultBean getOffhireList() throws CustomException;
	
	List<OffHireBean> getOffHireExcelReportList(OffHireBean offHireBean);

}
