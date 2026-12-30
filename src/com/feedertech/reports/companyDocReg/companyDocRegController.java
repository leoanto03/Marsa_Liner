package com.feedertech.reports.companyDocReg;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.File;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.util.CustomException;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;




@RestController
@RequestMapping(value = "/app/companyDocReg")
public class companyDocRegController {
	

	private final static Logger LOGGER = LoggerFactory.getLogger(companyDocRegController.class);

	@Autowired
	private companyDocRegService agencyAgreementService;

	@Autowired
	JdbcTemplate jdbcTemplate;

	
	
		
	@RequestMapping("/companyDoclist")
	public @ResponseBody List<companyDocRegBean> getList() {
		List<companyDocRegBean> companyDoclist = new ArrayList<>();
		try {
			companyDoclist = agencyAgreementService.getagencyAgreementlist();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return companyDoclist;
	}
	
	@RequestMapping(value = "/companyDocSave")		
		public @ResponseBody companyDocRegBean companyDocSave(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {

		companyDocRegBean newBean = new companyDocRegBean();
	    try {
	    	
	    	ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			companyDocRegBean bean = objectMapper.readValue(
				    data, new TypeReference<companyDocRegBean>() {}
			);

	        agencyAgreementService.agencyAgreementSave(bean,fileList);

	        newBean.setSuccess(true);

	    } catch (Exception e) {
	        LOGGER.error("Error", e);
	        throw new CustomException();
	    }
	    return newBean;
	}


	@RequestMapping(value="/delete") 
	public boolean deleteState(@RequestParam("agentAgreementId") String agentAgreementId){
	boolean isDeleted = false;
	try{
	  isDeleted = agencyAgreementService.delete(agentAgreementId);
	}
	catch(Exception e){
		e.printStackTrace();
	}

	return isDeleted;
	}

	@RequestMapping(value="/edit") 
	public companyDocRegBean getedit(@RequestParam("companyDocID") String agentAgreementId) {

		companyDocRegBean bean = new companyDocRegBean();

	         bean=agencyAgreementService.getedit(agentAgreementId);

	return bean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
//	public companyDocRegBean Update(@RequestBody companyDocRegBean agencyAgreementBean) {

		
	public @ResponseBody companyDocRegBean Update(@RequestParam(value = "files", required = false)
	List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
		companyDocRegBean objbranchResultBean = new companyDocRegBean();
		try {

			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			companyDocRegBean agencyAgreementBean = objectMapper.readValue(
				    data, new TypeReference<companyDocRegBean>() {}
			);
			objbranchResultBean = agencyAgreementService.update(agencyAgreementBean,fileList);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objbranchResultBean;

	}
	
	@RequestMapping(value = "/view", method = RequestMethod.POST)
	public @ResponseBody companyDocRegBean view(@RequestParam("documentId") String documentId) {
	    return agencyAgreementService.getedit(documentId);
	}
	


}
