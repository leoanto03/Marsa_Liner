package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface GFSVesselCargoIncidentSummaryService {

	List<String> getCustomerList();

	List<GFSVesselCargoIncidentSummaryBean> getList(int limit, int offset);

	GFSVesselCargoIncidentSummaryResultBean save(GFSVesselCargoIncidentSummaryBean bean);

	GFSVesselCargoIncidentSummaryBean getBySlNo(int slno);

	boolean update(GFSVesselCargoIncidentSummaryBean bean);

	boolean delete(int slno);

	GFSVesselCargoIncidentSummaryResultBean excelExport(GFSVesselCargoIncidentSummaryFilterBean filter,
			String exportFilesPath, String string);

	String uploadFile(MultipartFile file) throws Exception;

	void insertFiles(int slno, String originalFilename, String filepath);

}
