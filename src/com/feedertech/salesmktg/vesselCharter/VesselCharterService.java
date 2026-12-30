package com.feedertech.salesmktg.vesselCharter;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface VesselCharterService {

	VesselCharterResultBean chartersave(VesselCharterBean charterbean) throws CustomException;

	List<VesselCharterBean> getList(int limit, int offset)throws CustomException;

	VesselCharterBean edit(String charterid)throws CustomException;

	VesselCharterResultBean update(VesselCharterBean charterbean)throws CustomException;

	boolean delete(String charterid)throws CustomException;

	String uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	List<VesselCharterBean> getExceldetail(VesselCharterBean reffbean);

	List<VesselCharterBean> viewReport(VesselCharterBean bean);
	
	
	String portMemoUploadfile(MultipartFile file);

	boolean exportExcel(String exportFilesPath, VesselCharterBean vesselPerf) throws Exception;

	List<VesselCharterBean> getPortMemolist(int limit, int offset);

	void excellexport(String exportFilesPath, String fileNme, VesselCharterBean reffbean);

	boolean deletePortMemo(Integer portMemoId);

	VesselCharterResultBean loadList(VesselCharterBean vesselcharterbean)throws Exception;

	VesselCharterResultBean charterhiresave(VesselCharterBean charterbean)throws Exception;

	List<VesselCharterBean> getCharterDetaillist(int limit, int offset);

	VesselCharterBean getEditCharterDetaillist(String charterid)throws Exception;

	VesselCharterResultBean UpdateCharterDetaillist(VesselCharterBean charterbean)throws Exception;

	boolean deleteCharterDetaillist(String charterid)throws Exception;

 
	

}
