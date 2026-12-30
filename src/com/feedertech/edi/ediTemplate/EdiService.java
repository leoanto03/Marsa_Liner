package com.feedertech.edi.ediTemplate;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface EdiService {
	public boolean addEdiTemplateDetails(EdiBean objEDIBean);

	public List<EdiBean> getTemplateColumn();

	public List<EdiBean> getEdiTemplateData();

	public boolean delete(String id);

	public List<EdiBean> getEditEdiTemplateData(int id);

	public boolean updateEdiTemplateDetails(EdiBean objEDIBean);

	public List<EdiBean> generateEdiTemplate(int id);
	
	public String uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	public String generateEDI(HashMap map);

	public String generateInvoiceEDI(String InvoiceNumber, String filepath);

	public boolean getUploadFile(MultipartFile file, EdiBean bean, String filepath);

	public EdiResultBean uploadCompFile(MultipartFile bailefile, MultipartFile dpafile, String port, String filepath);

}
