package com.feedertech.salesmktg.vesselCharter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface VesselCharterDAO {

	VesselCharterResultBean chartersave(VesselCharterBean charterbean) throws CustomException;

	List<VesselCharterBean> getList(int limit, int offset)throws CustomException;

	VesselCharterBean edit(String smtpid)throws CustomException;

	VesselCharterResultBean update(VesselCharterBean charterbean)throws CustomException;

	boolean delete(String smtpid)throws CustomException;

	int checkVessel(String vesselCode) throws CustomException;

	String savefile(ArrayList<VesselCharterBean> chartbean, VesselCharterBean objFileUploadBean)throws CustomException;

	int uploadFile(String vesselCode, String charterfromdate, String chartertodate)throws CustomException;

	List<VesselCharterBean> getExceldetail(VesselCharterBean reffbean);

	List<VesselCharterBean> viewReport(VesselCharterBean bean);

	String portMemoUploadfile(MultipartFile file);

	public List<Map<String, Object>> generateExcel(VesselCharterBean vesselPerf);

	List<VesselCharterBean> getPortMemolist(int limit, int offset);

	List<Map<String, Object>> generateExcelExport(VesselCharterBean reffbean);

	boolean deletePortMemo(Integer portMemoId);

	VesselCharterResultBean loadList(VesselCharterBean vesselcharterbean)throws CustomException;

	VesselCharterResultBean charterhiresave(VesselCharterBean charterbean);

	List<VesselCharterBean> getCharterDetaillist(int limit, int offset);

	VesselCharterBean getEditCharterDetaillist(String charterid)throws CustomException;

	VesselCharterResultBean UpdateCharterDetaillist(VesselCharterBean charterbean)throws CustomException;

	boolean deleteCharterDetaillist(String charterid)throws CustomException;

	

}
