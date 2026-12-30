package com.feedertech.salesmktg.ratecontrol;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface RateControlService {

	public List<RateControlBean> getRateControlList(int limit, int offset) throws Exception;

	public List getContainerTypeList() throws Exception;

	public boolean addRateControl(RateControlBean objRateControlBean) throws Exception;

	public RateControlBean getRateControlEditList(String rateControlCode) throws Exception;

	public boolean deleteRateControl(String rCode) throws Exception;

	public boolean updateRateControl(RateControlBean objRateControlBean) throws Exception;
	
	public boolean savePayerDetail(RateControlBean objRateControlBean,String mlocode) throws Exception;


	public List getPort() throws CustomException;
	
	public List<RateControlBean> getRateControlValidList(int limit, int offset) throws Exception;
	public int checkRateControl(RateControlBean ibean);
	public String bulkUploadFile(MultipartFile file, HttpServletRequest request);
	
	public void exportExcel(String filename,String path);

	public RateControlResultBean selectExtend(RateControlBean bean);

	public RateControlResultBean extendRate(RateControlResultBean bean);

	 

}
