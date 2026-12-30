package com.feedertech.master.agencyAgreement;

import java.io.File;
import java.util.List;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;


@RestController
@RequestMapping(value = "/app/agencyAgreement")

public class agencyAgreementController {
	

	private final static Logger LOGGER = LoggerFactory.getLogger(agencyAgreementController.class);

	@Autowired
	private agencyAgreementService agencyAgreementService;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@RequestMapping(value = "/agencyAgreementPDF", method = RequestMethod.POST)
	public agencyAgreementBean agencyAgreementPDF(@RequestBody agencyAgreementBean bean, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String pdfPath = ConfigurationProps.exportFilesPath;

		File legalNoticeFolder = new File(pdfPath, "AgencyAgreement");
		if (!legalNoticeFolder.exists()) {
			legalNoticeFolder.mkdirs();
		}

		String pdfName = new File(legalNoticeFolder, "AgencyAgreement" + ".pdf").getAbsolutePath();
		try {
		agencyAgreementService.pdfExport(bean, pdfName, pdfPath,request);
		bean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	@RequestMapping("/getagentCode")
	public @ResponseBody agencyAgreementResultBean getagentCode(@RequestParam("agentCode") String agentCode)
			throws CustomException {
		agencyAgreementResultBean agencyAgreementResultBean = new agencyAgreementResultBean();
		try {
			agencyAgreementResultBean = agencyAgreementService.getagentCode(agentCode);
			agencyAgreementResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return agencyAgreementResultBean;
	}
	
	
	
	
	
		
	@RequestMapping("/agencyAgreementlist")
	public @ResponseBody List<agencyAgreementBean> getList() {
		List<agencyAgreementBean> agencyAgreementlist = new ArrayList<>();
		try {
			agencyAgreementlist = agencyAgreementService.getagencyAgreementlist();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return agencyAgreementlist;
	}
	
	@RequestMapping(value = "/agencyAgreementSave", method = RequestMethod.POST)
	public agencyAgreementBean agencyAgreementSave(@RequestBody agencyAgreementBean bean, HttpServletRequest request, HttpServletResponse response) throws Exception {

		try {
		agencyAgreementService.agencyAgreementSave(bean,request);
		bean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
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
	public agencyAgreementBean getedit(@RequestParam("agentAgreementId") String agentAgreementId) {

		agencyAgreementBean bean = new agencyAgreementBean();

	         bean=agencyAgreementService.getedit(agentAgreementId);

	return bean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public agencyAgreementBean Update(@RequestBody agencyAgreementBean agencyAgreementBean) {
		agencyAgreementBean objbranchResultBean = new agencyAgreementBean();
		try {

			objbranchResultBean = agencyAgreementService.update(agencyAgreementBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objbranchResultBean;

	}
	//NVO
	
//	@RequestMapping("/agencyAgreementlistNVO")
//	public @ResponseBody List<agencyAgreementBean> getListNVO() {
//		List<agencyAgreementBean> agencyAgreementlist = new ArrayList<>();
//		try {
//			agencyAgreementlist = agencyAgreementService.getagencyAgreementlistNVO();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return agencyAgreementlist;
//	}
	
	@RequestMapping("/agencyAgreementlistNVO")
	public @ResponseBody List<agencyAgreementBean> getListNVO() {
	    List<agencyAgreementBean> agencyAgreementlist = new ArrayList<>();
	    try {
	        agencyAgreementlist = agencyAgreementService.getagencyAgreementlistNVO();
	        System.out.println("List Size: " + agencyAgreementlist.size()); // Check pannikka console-la print panni paarunga
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return agencyAgreementlist;
	}
	

	@RequestMapping(value = "/agencyAgreementSaveNVO", method = RequestMethod.POST)
	public agencyAgreementBean agencyAgreementSaveNVO(@RequestBody agencyAgreementBean bean, HttpServletRequest request, HttpServletResponse response) throws Exception {

		try {
		agencyAgreementService.agencyAgreementSaveNVO(bean,request);
		bean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping(value="/deleteNVO") 
	public boolean delete(@RequestParam("agentAgreementId") String agentAgreementId){
	boolean isDeleted = false;
	try{
	  isDeleted = agencyAgreementService.deleteNVO(agentAgreementId);
	}
	catch(Exception e){
		e.printStackTrace();
	}

	return isDeleted;
	}

	@RequestMapping(value="/editNVO") 
	public agencyAgreementBean geteditNVO(@RequestParam("agentAgreementId") String agentAgreementId) {

		agencyAgreementBean bean = new agencyAgreementBean();

	         bean=agencyAgreementService.geteditNVO(agentAgreementId);

	return bean;
	}
	
	@RequestMapping(value = "/updateNVO", method = RequestMethod.POST)
	public agencyAgreementBean UpdateNVO(@RequestBody agencyAgreementBean agencyAgreementBean) {
		agencyAgreementBean objbranchResultBean = new agencyAgreementBean();
		try {

			objbranchResultBean = agencyAgreementService.updateNVO(agencyAgreementBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objbranchResultBean;

	}
	@RequestMapping(value = "/agencyAgreementdraftPDF", method = RequestMethod.POST)
	public agencyAgreementBean agencyAgreementdraftPDF(@RequestBody agencyAgreementBean bean, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String pdfPath = ConfigurationProps.exportFilesPath;

		File legalNoticeFolder = new File(pdfPath, "agencyAgreementdraftPDF");
		if (!legalNoticeFolder.exists()) {
			legalNoticeFolder.mkdirs();
		}

		String pdfName = new File(legalNoticeFolder, "agencyAgreementdraftPDF" ).getAbsolutePath();
		try {
		agencyAgreementService.agencyAgreementdraftPDF(bean, pdfName, pdfPath,request);
		bean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping("/getAgentList")
	public @ResponseBody List<agencyAgreementResultBean> getAgentList() {
	    List<agencyAgreementResultBean> lAgentList = new ArrayList<>();
	    try {
	        lAgentList = agencyAgreementService.getAgentList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return lAgentList;
	}

	// -----------------------------------------------------------------
	// Upload Signed Copy (MULTIPLE) + view/delete — agency_agreement_NVO_addendum.
	// Files are written under exportFilesPath/AgencyAgreementSigned/<id>/ and the
	// RELATIVE path is stored so the browser can open it via filePath/<relative>.
	// -----------------------------------------------------------------
	@RequestMapping("/uploadAddendum")
	public @ResponseBody agencyAgreementBean uploadAddendum(
			@RequestParam("file") MultipartFile file,
			@RequestParam("agentAgreementId") String agentAgreementId,
			@RequestParam(value = "notes", required = false) String notes) {
		agencyAgreementBean bean = new agencyAgreementBean();
		try {
			Long agreementId = Long.parseLong(agentAgreementId);
			File directory = new File(ConfigurationProps.exportFilesPath, "AgencyAgreementSigned" + File.separator + agreementId);
			if (!directory.exists()) {
				directory.mkdirs();
			}
			String fileName = file.getOriginalFilename();
			File convFile = new File(directory, fileName);
			try (FileOutputStream fos = new FileOutputStream(convFile)) {
				fos.write(file.getBytes());
			}
			String relPath = "AgencyAgreementSigned/" + agreementId + "/" + fileName;
			jdbcTemplate.update(agencyAgreementQueryUtil.INSERT_ADDENDUM,
					agreementId, fileName, relPath, currentUserId(), notes);
			bean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("uploadAddendum error", e);
			bean.setSuccess(false);
		}
		return bean;
	}

	@RequestMapping("/getAddendums")
	public @ResponseBody List<agencyAgreementAddendumBean> getAddendums(@RequestParam("agentAgreementId") String agentAgreementId) {
		List<agencyAgreementAddendumBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(agencyAgreementQueryUtil.GET_ADDENDUMS,
					new BeanPropertyRowMapper<>(agencyAgreementAddendumBean.class),
					Long.parseLong(agentAgreementId));
		} catch (Exception e) {
			LOGGER.error("getAddendums error", e);
		}
		return list;
	}

	@RequestMapping("/deleteAddendum")
	public @ResponseBody boolean deleteAddendum(@RequestParam("addendumId") String addendumId) {
		try {
			jdbcTemplate.update(agencyAgreementQueryUtil.DELETE_ADDENDUM, Long.parseLong(addendumId));
			return true;
		} catch (Exception e) {
			LOGGER.error("deleteAddendum error", e);
			return false;
		}
	}

	private String currentUserId() {
		try {
			UserDetail ud = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			return ud != null ? ud.getUserId() : null;
		} catch (Exception e) {
			return null;
		}
	}

}
