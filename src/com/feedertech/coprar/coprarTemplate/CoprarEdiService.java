package com.feedertech.coprar.coprarTemplate;

import com.feedertech.common.util.CustomException;

public interface CoprarEdiService {

	public CoprarEdiResultBean getVoyageList();



	public CoprarEdiResultBean getVoyagePolList(String voyage) throws CustomException;



	public CoprarEdiResultBean getVoyagePodList(String voyage);



	public String generatecoprarEdiTextDocument(CoprarEdiResultBean coprarResultBean, String ediFileUploadPath);



	public CoprarEdiResultBean getCoprarList(String voyage,String pol, String shipmentterms,String loadrotno);



	public String generatecoprarEdidischrageTextDocument(CoprarEdiResultBean coprarResultBean, String ediFileUploadPath);



	public CoprarEdiResultBean getCoprardischrageList(String voyage, String pod, String shipmentterms,String disrotno);
	

}
