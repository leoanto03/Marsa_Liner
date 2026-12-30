package com.feedertech.edi.ediTemplate;

import java.util.HashMap;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface EdiDAO {
	public List<EdiBean> getTemplateColumn();

	public boolean addEdiTemplateDetails(EdiBean objEDIBean);

	public List<EdiBean> getEdiTemplateData();

	public boolean delete(String id);
	
	public String getVesselCodeByName(String vesselname);

	public List<EdiBean> getEditEdiTemplateData(int id);

	public boolean updateEdiTemplateDetails(EdiBean objEDIBean);

	public String generateEDI(HashMap map);

	public List<EdiBean> generateEdiTemplate(int id);

	public EdiBean getData(String InvoiceNumber);

	public EdiBean getEdiData(String InvoiceNumber);

	public String getUploadFile(MultipartFile file, String filepath);

	public String getPortISO(String portCode);

	public boolean insertintoTable(String fileName, EdiBean objEDIBean, List<HashMap<String, String>> list);
}
