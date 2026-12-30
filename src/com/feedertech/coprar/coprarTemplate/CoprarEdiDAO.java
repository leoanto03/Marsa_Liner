package com.feedertech.coprar.coprarTemplate;

import com.feedertech.common.util.CustomException;

public interface CoprarEdiDAO {

	public CoprarEdiResultBean getVoyageList();

	public CoprarEdiResultBean getVoyagePolList(String voyage) throws CustomException;

	public CoprarEdiResultBean getVoyagePodList(String voyage);
	
	public CoprarEdiResultBean getCoprarList(String voyage,String pol,String shipmentterms,String loadrotno);
	
	

	public CoprarEdiResultBean getCoprardischrageList(String voyage, String pod,String shipmentterms,String disrotno);
	
	public String generatecoprarEdiTextDocument(CoprarEdiResultBean coprarResultBean, String ediFileUploadPath);

	}
