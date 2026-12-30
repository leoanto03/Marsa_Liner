package com.feedertech.commercial.bunkerRateEnquiry;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface BunkerEnquiryDAO {

	public List<BunkerEnquiry> getBunkerEnquireList() throws CustomException;

	public List<BunkerEnquiry> getSupplierName() throws CustomException;

	public boolean addBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws CustomException, Exception;

	public BunkerEnquiry onChangeSupplier(String supplierName) throws CustomException;

	public BunkerEnquiry delete(String quotationId) throws CustomException;

	public BunkerEnquiry edit(String quotationId) throws CustomException;

	public boolean updateBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws CustomException;

	public BunkerEnquiryResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException;

	List<BunkerEnquiry> getBunkerRequest() throws CustomException;

	public List<BunkerEnquiry> getBunkerReqDetails(String bunkerReqNo);

	public List<BunkerEnquiry> getBunkerRequestDetails() throws Exception;

	public BunkerEnquiryResultBean mail(String quotationId) throws Exception;

}
