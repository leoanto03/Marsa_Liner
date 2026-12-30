package com.feedertech.salesmktg.banbaplie;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

public interface BanIdService {

	public List getList(String userId);

	BanIdResultBean getUploadFile(MultipartFile file, BanIdbean bean, String exportFilesPath);

	String getExcelFile(BanIdbean bean, String filepath, String fileNme);

	BanIdResultBean getUploadFileNew(MultipartFile file, BanIdbean bean, String exportFilesPath);

	String getExcelFileNew(BanIdbean bean, String filepath, String fileNme);

	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList);

}