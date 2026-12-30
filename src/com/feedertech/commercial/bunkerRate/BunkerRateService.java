package com.feedertech.commercial.bunkerRate;

import java.util.List;

import javax.servlet.ServletContext;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface BunkerRateService {

	public List<BunkerRateBean> getBunkerRateList() throws CustomException;

	public List<BunkerRateBean> getSupplierName() throws CustomException;
	public void insertFiles(String dbCode,String  filename,String  path) ;
	public List<BunkerRateBean> getBunkerRequest() throws CustomException;

	public boolean addBunkerRate(BunkerRateBean objBunkerRateResultBean) throws CustomException;

	public BunkerRateBean onChangeSupplier(String supplierName) throws CustomException;

	public BunkerRateBean delete(String quotationId) throws CustomException;

	public BunkerRateBean edit(String quotationId) throws CustomException;

	public boolean updateBunkerRate(BunkerRateBean objBunkerRateBean) throws CustomException;
	
	public boolean draftupdate(BunkerRateBean objBunkerRateBean) throws CustomException;

	public BunkerRateResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException;

	public BunkerRateBean getBargingFuelType(String bunkerNo) throws CustomException;

	public BunkerRateResultBean getPolList() throws CustomException;

	public BunkerRateBean approveBunker(BunkerRateBean bunkerRateBean) throws CustomException;

	public BunkerRateResultBean getBunkerConfirmList();

	public BunkerRateBean printBunkerConfirmation(String bunkerRequestNo, String quotationId);

	public boolean draftapproveBunker(BunkerRateBean bunkerRateBean);

	public BunkerRateBean getBunkerRequestDetails(String bunkerRequestNo);
	
	public BunkerRateResultBean searchlist(BunkerRateBean refbean);

	public BunkerRateResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception;

	public BunkerRateResultBean getallbunkerQuoteList();

	public BunkerRateResultBean requestSurvey(BunkerRateBean objBunkerRateBean) throws CustomException;

}
