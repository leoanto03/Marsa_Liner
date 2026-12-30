package com.feedertech.master.legal;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jxls.common.Context;
import org.springframework.security.core.context.SecurityContextHolder;
import com.feedertech.master.user.UserDetail;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;



@RestController
@RequestMapping("/app/legal") 

public class LegalController {


	@Autowired
	JdbcTemplate jdbcTemplate; 
	
	@Autowired
	LegalService legalService;
	
	@RequestMapping("/getBlDetails")
	public @ResponseBody LegalResultBean getBlDetails(@RequestBody LegalBean bean) {
		LegalResultBean rsltBean = new LegalResultBean();
		try{
			rsltBean = legalService.getBlDetails(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsltBean;
	}
	
	@RequestMapping("/getVoyageDropDown")
	public @ResponseBody List<SelectivityBean> getVoyageDropDown(@RequestParam("blNo") String blNo, @RequestParam("vessel") String vessel) {
		List<SelectivityBean> voyageList = new ArrayList<>();
		try{
			voyageList = legalService.getVoyageDropDown(blNo, vessel);
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageList;
	}
	
	@RequestMapping("/getDetails")
	public @ResponseBody LegalResultBean getDetails(@RequestBody LegalBean bean) {
		LegalResultBean rsltBean = new LegalResultBean();
		try{
			rsltBean = legalService.getDetails(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsltBean;
	}
	
	
	@RequestMapping("/claimTypeDropDown")
	public @ResponseBody List<SelectivityBean> claimTypeDropDown() {
		List<SelectivityBean> claimTypeDropDown = new ArrayList<>();
		try{
			claimTypeDropDown = legalService.claimTypeDropDown();
		}catch(Exception e){
			e.printStackTrace();
		}
		return claimTypeDropDown;
	}
	
	@RequestMapping("/getTerminalList")
	public @ResponseBody List<SelectivityBean> getTerminalList() {
		List<SelectivityBean> terminalList = new ArrayList<>();
		try{
			terminalList = legalService.getTerminalList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return terminalList;
	}
	
	@RequestMapping("/saveTariff")
	public @ResponseBody LegalResultBean saveTariff(@RequestBody LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.saveTariff(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/saveDocumentType")
	public @ResponseBody LegalResultBean saveDocumentType(@RequestBody LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.saveDocumentType(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/updateTariff")
	public @ResponseBody LegalResultBean updateTariff(@RequestBody LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.updateTariff(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/updateDocumentType")
	public @ResponseBody LegalResultBean updateDocumentType(@RequestBody LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.updateDocumentType(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody LegalResultBean save(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			LegalBean bean = objectMapper.readValue(
				    data, new TypeReference<LegalBean>() {}
			);
			
			rBean = legalService.save(bean, fileList);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody LegalResultBean update(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			LegalBean bean = objectMapper.readValue(
				    data, new TypeReference<LegalBean>() {}
			);
			
			rBean = legalService.update(bean, fileList);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody LegalResultBean edit(@RequestParam("legalClaimId") String legalClaimId) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.edit(legalClaimId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping(value = "/list")
	public @ResponseBody List<LegalBean> list(@RequestBody LegalBean bean) {
		List<LegalBean> list = new ArrayList<>();
		try {
			list = legalService.list(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	@RequestMapping(value = "/tariffList")
	public @ResponseBody List<LegalTariffBean> tariffList(@RequestBody LegalTariffBean bean) {
		List<LegalTariffBean> list = new ArrayList<>();
		try {
			list = legalService.tariffList(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	@RequestMapping("/editTariff")
	public @ResponseBody LegalTariffBean editTariff(@RequestParam("lctcCode") String lctcCode) {
		LegalTariffBean rBean = new LegalTariffBean();
		try{
			rBean = legalService.editTariff(lctcCode);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/editdocumentType")
	public @ResponseBody LegalTariffBean editdocumentType(@RequestParam("lctcCode") String lctcCode) {
		LegalTariffBean rBean = new LegalTariffBean();
		try{
			rBean = legalService.editdocumentType(lctcCode);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	
	@RequestMapping("/getContainerCost")
	public @ResponseBody LegalContainerBean getContainerCost(@RequestParam("containerType") String containerType, @RequestParam("claimType") String claimType, @RequestParam("stcDate") String stcDate, @RequestParam("terminal") String terminal, @RequestParam("agent") String agent) {
		LegalContainerBean rBean = new LegalContainerBean();
		try{
			rBean = legalService.getContainerCost(containerType, claimType, stcDate, terminal, agent);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/zipCovert")
	public @ResponseBody LegalResultBean zipCovert(@RequestParam("legalClaimId") String legalClaimId) throws IOException {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.zipCovert(legalClaimId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping(value = "/getBlList")
	public @ResponseBody List<SelectivityBean> getBlList(@RequestParam String blno) {

		List<SelectivityBean> blList = new ArrayList<>();
		try {
			blList = legalService.getBlList(blno);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blList;

	}
	
	@RequestMapping("/getlegalStageList")
	public @ResponseBody List<SelectivityBean> getlegalStageList() {
		List<SelectivityBean> legalStageList = new ArrayList<>();
		try{
			legalStageList = legalService.getlegalStageList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return legalStageList;
	}
	
	@RequestMapping("/getBlDetailsfromcd")
	public @ResponseBody LegalResultBean getBlDetailsfromcd(@RequestParam("claimingcode") String claimingcode) {
		LegalResultBean rsltBean = new LegalResultBean();
		try{
			rsltBean = legalService.getBlDetailsfromcd(claimingcode);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsltBean;
	}
	
	//excel
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody LegalBean legalBean, HttpServletRequest request,
	        HttpServletResponse response) {

	    boolean isSuccess = false;
	    try {
	        isSuccess = legalService.exportExcel(ConfigurationProps.exportFilesPath, legalBean);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isSuccess;
	}
	
	@RequestMapping("/getDetailsByBlNo")
	public @ResponseBody LegalResultBean getBlDetailsByBlNo(
	        @RequestParam("blNo") String blNo, 
	        @RequestParam("containerNo") String containerNo) { 
	    
	    LegalResultBean rsltBean = new LegalResultBean();
	    try {
	        rsltBean = legalService.getBlDetailsByBlNo(blNo, containerNo);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return rsltBean;
	}
	
	@RequestMapping(value = "/evidenceReadinessTrackerList")
	public @ResponseBody List<LegalBean> evidenceReadinessTrackerList(@RequestBody LegalBean bean) {
		List<LegalBean> list = new ArrayList<>();
		try {
			list = legalService.evidenceReadinessTrackerList(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	
	@RequestMapping(value = "/ertExportExcel")
	public @ResponseBody boolean ertExportExcel(@RequestBody LegalBean bean) throws Exception {
		boolean success = false;
		List<LegalBean> list = new ArrayList<>();
		try {

			list = legalService.evidenceReadinessTrackerList(bean);
			System.out.println(list.size());
			if (list.size() == 0) {
				LegalBean listBean = new LegalBean();
				list.add(listBean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/" + "ertReport.xls";
			
				
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Evidence_Readiness_Tracker", 0);

				WritableSheet excelSheet = workbook.createSheet("Evidence_Readiness_Tracker", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Claim Code", "Claim Type", "Required Doc Type", "Mandatory Doc Type", "Uploaded Doc Type", "Pending Doc Type", "Claim Status");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list,
							"claimCode,claimType,requiredDocType,mandatoryDocType,uploadedDocType,pendingDocType,claimStatus", os);

					success = true;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return success;

	}
	
	@RequestMapping(value = "/documentTypeList")
	public @ResponseBody List<LegalTariffBean> documentTypeList(@RequestBody LegalTariffBean bean) {
		List<LegalTariffBean> list = new ArrayList<>();
		try {
			list = legalService.documentTypeList(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	

	@RequestMapping(value = "/documentTypeExportExcel")
	public @ResponseBody boolean documentTypeExportExcel(@RequestBody LegalTariffBean bean) throws Exception {
		boolean success = false;
		List<LegalTariffBean> list = new ArrayList<>();
		try {

			list = legalService.documentTypeList(bean);
			System.out.println(list.size());
			if (list.size() == 0) {
				LegalTariffBean listBean = new LegalTariffBean();
				list.add(listBean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/" + "documentType.xls";
			
				
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Document Type", 0);

				WritableSheet excelSheet = workbook.createSheet("Document_Type", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Document Type", "Claim Type", "Mandatory", "Created By", "Created Date", "Modified By", "Modified Date");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list,
							"documentType,claimType,mandatory,createdBy,createdDate,modifiedBy,modifiedDate", os);

					success = true;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return success;

	}
	
	@RequestMapping("/deleteDocumentType")
	public @ResponseBody LegalResultBean deleteDocumentType(@RequestParam("legalClaimId") String legalClaimId) {
		LegalResultBean rBean = new LegalResultBean();
		try{
			rBean = legalService.deleteDocumentType(legalClaimId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getAgentList")
	public @ResponseBody List<SelectivityBean> getAgentList() {
		List<SelectivityBean> agentList = new ArrayList<>();
		try{
			agentList = legalService.getAgentList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return agentList;
	}

	@RequestMapping("/getCurrencyList")
	public @ResponseBody List<SelectivityBean> getCurrencyList() {
		List<SelectivityBean> currencyList = new ArrayList<>();
		try{
			currencyList = legalService.getCurrencyList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return currencyList;
	}

	@RequestMapping("/getContainerTypeList")
	public @ResponseBody List<SelectivityBean> getContainerTypeList() {
		List<SelectivityBean> containerTypeList = new ArrayList<>();
		try{
			containerTypeList = legalService.getContainerTypeList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return containerTypeList;
	}

	// Item 12: lookup container info (type, owner) by container number for the manual + Add flow
	@RequestMapping("/getContainerInfo")
	public @ResponseBody LegalContainerBean getContainerInfo(@RequestParam("containerNo") String containerNo) {
		LegalContainerBean bean = new LegalContainerBean();
		try {
			bean = legalService.getContainerInfo(containerNo);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	// Item 10 (Option A): list of currently-active insurance policies for the Legal Claim dropdown.
	@RequestMapping("/getInsurancePolicyList")
	public @ResponseBody List<SelectivityBean> getInsurancePolicyList() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = legalService.getInsurancePolicyList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	// Item 10 (Option A): given a (policy, claim type), return the deductible (USD).
	// Returns 0.0 when nothing matches so the caller can clear the field cleanly.
	@RequestMapping("/getDeductibleByPolicyAndClaim")
	public @ResponseBody Double getDeductibleByPolicyAndClaim(
			@RequestParam("policyNumber") String policyNumber,
			@RequestParam("claimType") String claimType) {
		try {
			Double d = legalService.getDeductibleByPolicyAndClaimType(policyNumber, claimType);
			return d != null ? d : 0.0;
		} catch (Exception e) {
			e.printStackTrace();
			return 0.0;
		}
	}

	// Manager approval routing (2026-05-08)
	@RequestMapping("/getEmployeeList")
	public @ResponseBody List<SelectivityBean> getEmployeeList() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = legalService.getEmployeeList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@RequestMapping(value = "/approveClaim", method = RequestMethod.POST)
	public @ResponseBody LegalResultBean approveClaim(
			@RequestParam("claimCode") String claimCode,
			@RequestParam(value = "remarks", required = false) String remarks) {
		LegalResultBean result = new LegalResultBean();
		try {
			result = legalService.approveClaim(claimCode, remarks);
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error during approval.");
		}
		return result;
	}

	@RequestMapping(value = "/rejectClaim", method = RequestMethod.POST)
	public @ResponseBody LegalResultBean rejectClaim(
			@RequestParam("claimCode") String claimCode,
			@RequestParam("remarks") String remarks) {
		LegalResultBean result = new LegalResultBean();
		try {
			result = legalService.rejectClaim(claimCode, remarks);
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error during rejection.");
		}
		return result;
	}

	// Returns the logged-in user id so the front-end can decide whether to render
	// Approve/Reject / Generate Receipt buttons (the backend still enforces the actual permission).
	@RequestMapping("/getCurrentUser")
	public @ResponseBody Map<String, String> getCurrentUser() {
		Map<String, String> m = new HashMap<>();
		try {
			UserDetail u = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			m.put("userId", u.getUserId());
		} catch (Exception e) {
			m.put("userId", "");
		}
		return m;
	}


}
