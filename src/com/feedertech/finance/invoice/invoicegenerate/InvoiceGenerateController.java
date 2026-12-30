package com.feedertech.finance.invoice.invoicegenerate;

import java.io.BufferedWriter;
import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerType.BunkerTypeController;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "invoiceGenerate")
public class InvoiceGenerateController {

	private static Logger LOGGER = LoggerFactory.getLogger(BunkerTypeController.class);

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	// static ArrayList totList = new ArrayList();

	@RequestMapping(value = "/listService")
	public @ResponseBody InvoiceGenerateResultBean geSectorList() throws CustomException {

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			invoiceGenerateResultBean.setlInvoiceGenarateService(invoiceGenerateService.getInvoiceSectorList());
			invoiceGenerateResultBean.setSuccess(true);
		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return invoiceGenerateResultBean;

	}

	@RequestMapping(value = "/listVessel")
	public @ResponseBody InvoiceGenerateResultBean geVesselList() throws CustomException {

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			invoiceGenerateResultBean.setlInvoiceGenarateVessel(invoiceGenerateService.getInvoiceVesselList());
			invoiceGenerateResultBean.setSuccess(true);
		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return invoiceGenerateResultBean;

	}

	@RequestMapping(value = "/listVoyage")
	public @ResponseBody InvoiceGenerateResultBean geVesselList(@RequestParam("vesselCode") String vesselcode) throws CustomException {

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			invoiceGenerateResultBean.setlInvoiceGenarateVoyage(invoiceGenerateService.getInvoiceVoyageList(vesselcode));
			invoiceGenerateResultBean.setSuccess(true);
		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return invoiceGenerateResultBean;

	}

	@RequestMapping(value = "/listDefaultVoyage")
	public @ResponseBody InvoiceGenerateResultBean geDefaultVoyageList() throws CustomException {

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			invoiceGenerateResultBean.setlInvoiceGenarateDefaultVoyage(invoiceGenerateService.getInvoiceDefaultVoyageList());
			invoiceGenerateResultBean.setSuccess(true);
		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return invoiceGenerateResultBean;

	}

	@RequestMapping(value = "/listPolPod")
	public @ResponseBody InvoiceGenerateResultBean getPolPodList(@RequestParam("voyageId") String voyageId) throws CustomException {

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();

		try {
			invoiceGenerateResultBean.setlInvoiceGenaratePol(invoiceGenerateService.getInvoicePolList(voyageId,invoiceGenerateResultBean));
			invoiceGenerateResultBean.setlInvoiceGenaratePod(invoiceGenerateService.getInvoicePodList(voyageId));
			invoiceGenerateResultBean.setlInvoiceGenarateSlot(invoiceGenerateService.getInvoiceSlotList(voyageId));
			invoiceGenerateResultBean.setlInvoiceGenarateCustomer(invoiceGenerateService.getInvoiceCustomerList(voyageId));

			invoiceGenerateResultBean.setSuccess(true);
		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();
		} 
		return invoiceGenerateResultBean;
	}
	
	
	@RequestMapping(value = "/agentcheck")
	public @ResponseBody boolean agentcheck() throws CustomException {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails.isAgent();
	}
	

	@RequestMapping(value = "/activityList")
	public @ResponseBody InvoiceGenerateResultBean geDefaultActivityList(@RequestParam("voyageId") String voyageId) throws CustomException {
		ArrayList activityList = new ArrayList();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			activityList = invoiceGenerateService.getActivityList(voyageId);
			invoiceGenerateResultBean.setService(activityList.get(0).toString());
			invoiceGenerateResultBean.setActivity(activityList.get(1).toString());
			invoiceGenerateResultBean.setCompanyName(activityList.get(2).toString());

		} catch (Exception e) {
			invoiceGenerateResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return invoiceGenerateResultBean;

	}

	@RequestMapping(value = "/view")
	public @ResponseBody InvoiceGenerateResultBean getViewList(@RequestBody InvoiceGenerationValue viewlist) throws CustomException {

		InvoiceGenerationValue invoiceGenerationValue = new InvoiceGenerationValue();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			invoiceGenerateResultBean.setSubmitVesselName(invoiceGenerateService.getVesselName(viewlist.getVesselCode()));

			invoiceGenerateResultBean.setSubmitVoyageId(viewlist.getVoyageId());

			invoiceGenerationValue.setCompany_code(userDetails.getCompanyCode());
			invoiceGenerateResultBean.setCountryPayment(viewlist.getCompany_code());

			String comanycode = invoiceGenerateService.getcompcodebysector(invoiceGenerateResultBean.getSubmitVoyageId());
			invoiceGenerateResultBean.setCompany(comanycode);

			List countryForInvoicePaymentList = invoiceGenerateService.getcountryListForPaymentTermsService();
			invoiceGenerateResultBean.setlCountryCodeForInvoice(countryForInvoicePaymentList);

			invoiceGenerateResultBean.setTaxStatus(invoiceGenerateService.getTaxStatuse(viewlist.getVoyageId()));

			ArrayList invoiceList = invoiceGenerateService.showInvoiceList(viewlist,"M");

			if (invoiceList.isEmpty()) {
				invoiceGenerateResultBean.setSubmitInvoceGenerateList(new ArrayList());
			} else {

				invoiceGenerateResultBean.setSubmitInvoceGenerateList(invoiceList);
			}
			invoiceGenerateResultBean.setlInvoiceGenarateShowList((ArrayList) invoiceList.get(0));
			invoiceGenerateResultBean.setMessages(invoiceList.get(1).toString());
			invoiceGenerateResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0012", "", "VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return invoiceGenerateResultBean;
	}
	
	@RequestMapping(value = "/bulkView")
	public @ResponseBody boolean getBulkViewList(@RequestBody InvoiceGenerationValue viewlist, HttpServletRequest httpServletRequest) throws CustomException {

		InvoiceGenerationValue invoiceGenerationValue = new InvoiceGenerationValue();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrayList invoiceList = new ArrayList();
		String sessionId = "invoiceBulk-" + userDetails.getUserId();
		boolean success = false;
		
		ArrayList totList = new ArrayList();
		try {
			httpServletRequest.getSession().removeAttribute(sessionId);
			viewlist.setUserId(userDetails.getUserId());
			totList = invoiceGenerateService.showBulkInvoice(viewlist);
			
			if (totList.size() > 0) {
				success = true;
			}
			httpServletRequest.getSession().setAttribute(sessionId, totList);
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0012", "", "BULKVIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return success;
	}
	
	

	@RequestMapping(value = "/List")
	public @ResponseBody boolean printList(@RequestBody List<InvoiceGenerationList> generateListall, HttpServletRequest httpServletRequest)
			throws CustomException {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		ArrayList invoiceList = new ArrayList();
		String sessionId = "invoice-" + userDetails.getUserId();
		boolean success = false;
		ArrayList totList = new ArrayList();
		Boolean invoiceGen = true;
		try {
			httpServletRequest.getSession().removeAttribute(sessionId);
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BTL") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BTL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BOX") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BOX") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("XPF") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("XPF") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("FPL") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("FPL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("TWF") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("TWF") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			if(invoiceGen){
			System.out.println("Invoice start-" +System.currentTimeMillis());
			for (InvoiceGenerationList generateList : generateListall) {
				String userId = userDetails.getUserId();int i =0;
				System.out.println("Loop-"+i+"-"+generateList.getSubmitVoyageId());
//				String comanycode = invoiceGenerateService.getcompcodebysector(generateList.getSubmitVoyageId());
				String comanycode = invoiceGenerateService.getcompcodebyVoyage(generateList.getSubmitVoyageId());
				System.out.println("comanycode" + comanycode);
				invoiceGenerateResultBean.setCompany(comanycode);
				
				System.out.println(generateList.getCompanyCode());
				invoiceList = invoiceGenerateService.showListOfInvoices(generateList, userId, generateList.getSubmitVoyageId(),
						generateList.getSubmitVesselName(), invoiceGenerateResultBean.getCompany(),
						
						invoiceGenerateResultBean.getChecked(),"M");
				
				i++;
				if(invoiceList.size() >0){
					totList.add(invoiceList);
				}
			}
			System.out.println("Invoice end-" +System.currentTimeMillis());
			if (totList.size() > 0) {
				success = true;
			}
		}
			httpServletRequest.getSession().setAttribute(sessionId, totList);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return success;
	}
	
	//print preview
	
	
	
	@RequestMapping(value = "/ListPrintPreview")
	public @ResponseBody InvoiceGenerateResultBean printPreviewList(@RequestBody List<InvoiceGenerationList> generateListall, HttpServletRequest httpServletRequest)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		ArrayList<InvoiceGenerationList> invoiceList = new ArrayList();
		String sessionId = "invoice-" + userDetails.getUserId();
		boolean success = false;
		ArrayList totList = new ArrayList();
		Boolean invoiceGen = true;
		try {
			httpServletRequest.getSession().removeAttribute(sessionId);
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BTL") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BTL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BOX") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BOX") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("XPF") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("XPF") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			for(int i=0;i<generateListall.size();i++){
				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("FPL") && invoiceGen){
					String bl= generateListall.get(i).getSubmitBlno();
					String relBl = "";
					for(int j=generateListall.size()-1;j>=0;j--){
						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("FPL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
										invoiceGen = false;
										break;
									}else{
										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
										generateListall.remove(j);
								}
						}
					}
					generateListall.get(i).setReverseBlno(relBl);
				}
			}
			if(invoiceGen){
			System.out.println("Invoice start-" +System.currentTimeMillis());
			for (InvoiceGenerationList generateList : generateListall) {
				String userId = userDetails.getUserId();int i =0;
				System.out.println("Loop-"+i+"-"+generateList.getSubmitVoyageId());
				
//				String comanycode = invoiceGenerateService.getcompcodebysector(generateList.getSubmitVoyageId());
				String comanycode = invoiceGenerateService.getcompcodebyVoyage(generateList.getSubmitVoyageId());
                System.out.println("comanycode" + comanycode);
				invoiceGenerateResultBean.setCompany(comanycode);
				System.out.println(generateList.getCompanyCode());
				invoiceList = invoiceGenerateService.showListOfInvoicesPreview(generateList, userId, invoiceGenerateResultBean.getSubmitVoyageId(),
						invoiceGenerateResultBean.getSubmitVesselName(), invoiceGenerateResultBean.getCompany(),
						invoiceGenerateResultBean.getChecked(),"M");
				i++;
				
				if(invoiceList.size() >0){
					//String invno =  invoiceList.get(0).getInvoiceNumber();
					totList.add(invoiceList);
				}
			}
			System.out.println("Invoice Preview end-" +System.currentTimeMillis());
			if (totList.size() > 0) {
			
				invoiceGenerateResultBean.setInvoiceNumber(invoiceList.get(0).getInvoiceNumber());
				success = true;
			}
		}
			httpServletRequest.getSession().setAttribute(sessionId, totList);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
	}

	@RequestMapping(value = "/showList")
	public @ResponseBody InvoiceGenerateResultBean showList(HttpServletRequest httpServletRequest) throws CustomException {
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sessionId = "invoice-" + userDetails.getUserId();
		try {
			invoiceGenerateResultBean.setInvoceList((ArrayList) httpServletRequest.getSession().getAttribute(sessionId));
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
	}
	
	@RequestMapping(value = "/showBulkList")
	public @ResponseBody InvoiceGenerateResultBean showBulkList(HttpServletRequest httpServletRequest) throws CustomException {
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sessionId = "invoiceBulk-" + userDetails.getUserId();
		try {
			invoiceGenerateResultBean.setInvoceList((ArrayList) httpServletRequest.getSession().getAttribute(sessionId));
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
	}

	@RequestMapping(value = "/summary")
	public @ResponseBody InvoiceGenerateResultBean summaryList(@RequestBody InvoiceSummary summaryList) throws CustomException {

		InvoiceGenerationValue invoiceGenerationValue = new InvoiceGenerationValue();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();

		try {

			// 12.1.16

			boolean portChange = false;
			boolean isPolChange = false;
			String polQuot = "";
			String podQuot = "";
			String pol = summaryList.getSummryPol();
			String pod = summaryList.getSummryPod();

			// End

			invoiceGenerateResultBean = invoiceGenerateService.gettingShowingDetails(summaryList, invoiceGenerateResultBean);
			invoiceGenerateResultBean.setSummaryPol(summaryList.getSummryPol());
			invoiceGenerateResultBean.setSummaryPod(summaryList.getSummryPod());

			// 12.1.15

			if (polQuot != null && !polQuot.equals("")) {
				if (!polQuot.equals(pol)) {
					pol = polQuot;
					portChange = true;
					isPolChange = true;

				}
			}

			if (podQuot != null && !podQuot.equals("")) {
				if (!podQuot.equals(pod)) {
					pod = podQuot;
					portChange = true;

				}
			}

			invoiceGenerateResultBean.setSumaryQuotationNo(summaryList.getSummryQuotationNo());
			invoiceGenerateResultBean.setCurrencyName(summaryList.getSummaryCurrency());
			invoiceGenerateResultBean.setExchangeRate(summaryList.getSummryex_rate());

			if (portChange) {
				invoiceGenerateResultBean.setSummaryValidTill(invoiceGenerateService.getValidTillPortChange(summaryList.getSummryQuotationNo(),
						summaryList.getSummryBlno(), isPolChange));
			} else {
				invoiceGenerateResultBean.setSummaryValidTill(invoiceGenerateService.getValidTill(summaryList.getSummryQuotationNo(),
						summaryList.getSummryBlno()));
			}

			ArrayList container = invoiceGenerateService.container();
			invoiceGenerateResultBean.setContainerList(container);

			ArrayList containervallist = invoiceGenerateService.getContainerValList(summaryList.getSummryQuotationNo(), summaryList.getSummryBlno(),
					pol, pod);
			System.out.println("containervallist" + containervallist.size());
			invoiceGenerateResultBean.setSearchContainerValueList(containervallist);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
	}

	// //////////////////print function//to be
	// checked.............../////////////////////
	@RequestMapping("/print")
	public ModelAndView printInvoice(@RequestParam("invoiceno") String invoice) throws Exception {
		ModelAndView obj = new ModelAndView("finance/invoice/printInvoice");
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		// invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,""));
		invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		return obj;
	}

	//

	@RequestMapping("/sendMail")
	public @ResponseBody InvoiceResultBean sendMail(@RequestParam("invoiceno") String invoice,
			@RequestParam("selectedDropDown") String selectedDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String[] emailIds = null;
		String attach_file_format;

		String compLoc = userDetails.getCompanyCode();

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setSuccess(false);
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));

		File fc = null;
		String path = ConfigurationProps.exportFilesPath;

		Email email = null;
		attach_file_format = invoiceService.getattachedformat(invoice);
		// fc = new File(path);

		BufferedWriter fileOut = null;
		
		String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);

		String userMailId = invoiceService.getUserMailId(userDetails.getUserId(), "user");
		String fromEmail = userMailId;
 		System.out.println("Payer Id = " + invoiceResultBean.getInvoice().getPayerId());
		String payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");

		String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
		String customerId = invoiceResultBean.getInvoice().getCustomerId();
 
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		if (Integer.parseInt(month) < 9) {
			month = "0" + month;
		}
		if (Integer.parseInt(day) < 9) {
			day = "0" + day;
		}

		String currentdate = year + "" + month + "" + day;
		String refNo =invoiceResultBean.getInvoice().getReferenceNo();
		if (!payerMailId.isEmpty()) {
			if (!payerMailId.isEmpty()) {
				if(refNo !=null && !refNo.isEmpty() && refNo.contains("GSIN")){
					payerMailId = payerMailId+","+"appsupport@marsaocean.com" + "," + userMailId;
				}else if(refNo !=null && !refNo.isEmpty() && refNo.contains("GMIN")){
					payerMailId = payerMailId+","+"appsupport@marsaocean.com"+"," +   userMailId;
				}else{
					payerMailId = payerMailId + "," + userMailId;
				}
				
				if(invoiceResultBean.getInvoice().getPayerCountryId().equals("C0002")){
					payerMailId = payerMailId;
				}
				if(invoiceResultBean.getSearchList().get(0).getPol().matches("CNCWN|CNYTN|CNSHK|CNDLC|CNLYG|CNYNT|CNHUA|CNXGG|CNXGA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA")){
					payerMailId = payerMailId+",appsupport@marsaocean.com" ;
				}
				 
				 
				String id = new String(userMailId);

				int index = id.indexOf('@');

				String ext = id.substring(index + 1);

				System.out.println(ext);

				 
 					userMailId = "appsupport@marsaocean.com";
				  
				emailIds = payerMailId.split(",");
				email = new Email();
				email.setFromEmailAddress(userMailId);
				email.setToEmailAddress(emailIds);
				
 				String toCCMailIds = "";
				if(invoice.contains("MIN")|| invoice.contains("SSI")){
					toCCMailIds =  "appsupport@marsaocean.com";
				}else{
					toCCMailIds =  "appsupport@marsaocean.com";
				}
				if(paymentCenter.equals("C0002")){
					toCCMailIds = toCCMailIds + "," + "appsupport@marsaocean.com";	
				}
				//IDJKT PORTS CC MAILS
				if(invoiceResultBean.getSearchList().get(0).getPol().matches("IDJKT")||paymentCenter.equals("C0016")){
					toCCMailIds = toCCMailIds+",appsupport@marsaocean.com" ;
				}
				String[] ccEmailAddress = toCCMailIds.split(",");
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
				email.setCcEmailAddress(ccEmailAddress);

			}}

		if ("EDI".equals(attach_file_format)) {

			email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());

			email.setBodyText("Invoice NO: " + invoice + "\nInvoice details :");
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
		} else {

			if(refNo !=null && !refNo.isEmpty()){
				 email.setSubject("Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					email.setBodyText("Invoice details :"); 
			 }
			 else{
				 email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					email.setBodyText("Invoice details :"); 
			 }
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
			
			//email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage() + " - Resending");
			//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
		}
		System.out.println("payerNameId" + payerNameId);

		if (!"".equals(userMailId) && !"".equals(emailIds)) {

			if ("HTML".equals(attach_file_format)) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq);
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && ((payerNameId.equals("TRIDENT") || payerNameId.equals("HMM-DUBAI")))  && paymentCenter.equals("C0001")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
				String fullPath = invoiceService.generateInvoicDINEdiTextDocument(invoiceResultBean, path);
				path = path + "/" +fullPath;

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			}else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("HMM") || payerNameId.equals("HMM-SIN")) ) {
				if(!invoice.substring(0,3).equals("SIN")){
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
					String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, path);
					path = path + "/" +fullPath;

					invoiceService.sendmail(email, seq, path);
				}
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && payerNameId.equals("WHL")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.GeneratedEDIformat(invoice, path);
				path = path + "/" + invoice + ".edi";

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				path = invoiceService.GeneratedinvoiceEDIformat(invoice);

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			}  else if ("PDF".equals(attach_file_format)) {
				if (!(customerId.equals("CMAE0001") && invoiceResultBean.getSearchList().get(0).getPolcheck().matches("EGPSE|EGPSD") && invoiceResultBean.getSearchList().get(0).getPodcheck().matches("EGPSE|EGPSD"))) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
				invoiceResultBean.setSuccess(true);
				}
				if(customerId.equals("CHYU0001") && !invoice.substring(0,3).equals("SIN")){/*
					
				String HMMEmail = "logistics_sgedi@mailing.hmm21.com"+ "," + fromEmail+ "," + "appsupport@marsaocean.com";
			    String[] emailIdsHMM = null;	
			    emailIdsHMM = HMMEmail.split(",");
				Email email1 = new Email();	
				email1.setFromEmailAddress(userMailId);
				email1.setToEmailAddress(emailIdsHMM);
				
				
				email1.setSubject("EDI-Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
				email1.setBodyText("EDI-Invoice details :");	
				String toCCMailIds = "";
				if(invoice.contains("DIN")){
					toCCMailIds = "appsupport@marsaocean.com";
				}else{
					toCCMailIds = "appsupport@marsaocean.com";
				}
				if(paymentCenter.equals("C0002")){
					toCCMailIds = toCCMailIds + "," + "appsupport@marsaocean.com";	
				}
				String[] ccEmailAddress = toCCMailIds.split(",");
				email1.setCcEmailAddress(ccEmailAddress);
				
				
				int seq1 = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), "HMMEDI", userMailId,
						HMMEmail);	
					
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
				String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, ediFileUploadPath);
				fullPath= ediFileUploadPath+ "/"+fullPath;
				
				final Email emailDtl1 = email1;
				final String emailAttachment1 = fullPath;
				final int emailSeq1 = seq1;

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(emailDtl1, emailAttachment1);
							if (emailSeq1 != 0) {
								invoiceService.updateMailSentDetails(emailSeq1);
							}
						} catch (Exception e) {
							
							String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
							
							try {
								invoiceService.updateMailSentErrorDetails(emailSeq1,error[0] + "-" + error[1]);
							} catch (Exception e1) {
								e1.printStackTrace();
							}
							e.printStackTrace();
							
						}

					}
				}).start();
				
				*/}

			}

		}

		return invoiceResultBean;

	}

	public boolean sendmailInvoice(@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean mailexits = false;
		StringBuffer str = new StringBuffer();
		String expString = "";
		InvoicePrint invoice = new InvoicePrint();
		boolean error = false;
		String attach_file_format = "";
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		if (Integer.parseInt(month) < 9) {
			month = "0" + month;
		}
		if (Integer.parseInt(day) < 9) {
			day = "0" + day;
		}

		String currentdate = year + "" + month + "" + day;
		try {
			String compLoc = "BA0003";
			invoice = invoiceGenerateService.printInvoice(invoiceNo, compLoc);
			attach_file_format = invoiceGenerateService.getattachedformat(invoiceNo);
			Properties pr = System.getProperties();
			String path = pr.getProperty("file.invoicepath");
			if ("HTML".equals(attach_file_format)) {

				path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/" + invoiceNo + "Both.html";
			} else if ("EDI".equals(attach_file_format)) {
				path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/" + invoiceNo + ".xlsx";
			} else if ("PDF".equals(attach_file_format)) {
				path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/" + invoiceNo + ".pdf";
			}
			String scheme = request.getScheme();
			int serverPort = request.getServerPort();
			String contextPath = request.getContextPath();

			InetAddress serverIp = InetAddress.getLocalHost();
			String url = scheme + "://" + serverIp.getHostAddress();
			String compLocs = request.getSession().getAttribute("compLoc").toString();
			if ("HTML".equals(attach_file_format)) {
				invoiceGenerateService.Generatedinvoicedocument(invoiceNo, compLocs);
			} else if ("EDI".equals(attach_file_format)) {
				invoiceGenerateService.GeneratedinvoiceEDIformat(invoiceNo);
			} else if ("PDF".equals(attach_file_format)) {
				invoiceGenerateService.GeneratedinvoicePDFformat(invoiceNo, compLocs);
			}

			Email email = new Email();
			String userId = userDetails.getUserId();

			String from = invoiceGenerateService.getmail(userId, "user");
			String toAdd = "";
			toAdd = invoiceGenerateService.getmail(invoice.getPayerId(), "payer");

			if (toAdd != null && !"".equals(toAdd)) {

				toAdd = toAdd + "," + from;

				String[] to = invoiceGenerateService.separtormail(toAdd);
				mailexits = true;

				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				
				String toCCMailIds = "";
				if(invoiceNo.contains("DIN")){
					toCCMailIds = "appsupport@marsaocean.com";
				}else{
					toCCMailIds = "appsupport@marsaocean.com";
				}
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
				email.setCcEmailAddress(ccEmailAddress);
				
				if ("EDI".equals(attach_file_format)) {

					email.setSubject("AESIM-" + currentdate + "Voyage" + invoice.getVoyageId());

					email.setBodyText("Invoice NO:" + invoiceNo + "\nInvoice details :");
				} else {

					email.setSubject("Invoice NO:" + invoiceNo + "Voyage" + invoice.getVoyageId());
					email.setBodyText("Invoice details :");
					
					//email.setSubject("Invoice NO: " + invoiceNo + " Voyage :" + invoice.getVoyageId() + " - Resending");
					//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
				}

				if (!"".equals(from) && !"".equals(toAdd)) {
					try {
						error = true;
						invoiceGenerateService.mailSend(email, path);
					} catch (Exception e) {

						error = false;
						e.printStackTrace();
						int temp = expString.indexOf("MessagingException");
						if (temp > 0) {
							String temp1 = expString.substring(temp, 400);

							expString = temp1;
						} else {

						}
					}
					if (error == false) {
						email.setFromEmailAddress(from);
						String[] to2 = invoiceGenerateService.separtormail(from);
						email.setToEmailAddress(to2);
						email.setSubject("Invoice NO:" + invoiceNo + "# Mail Not sent");
						str.append("Mail Server throws the below Error Please Check with IT Department. \n");
						str.append(expString);
						email.setBodyText(str.toString());
						invoiceGenerateService.mailSend(email, "");
					}
				}
			} else {
				mailexits = false;
				error = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * if (mailexits == true && error == true) {
		 * 
		 * ActionMessages messages = new ActionMessages(); ActionMessage
		 * msgDelete = new ActionMessage("data.mail"); messages.add("message1",
		 * msgDelete); saveMessages(request, messages); } else if (mailexits ==
		 * false && error == true) { ActionMessages messages = new
		 * ActionMessages(); ActionMessage msgDelete = new
		 * ActionMessage("data.mailnotexist"); messages.add("message1",
		 * msgDelete); saveMessages(request, messages); } else if (mailexits ==
		 * true && error == false) { ActionMessages messages = new
		 * ActionMessages(); ActionMessage msgDelete = new
		 * ActionMessage("data.mailnotsent"); messages.add("message1",
		 * msgDelete); saveMessages(request, messages); }
		 */
		// to be deleted
		return true;

	}
	
	
	
	// Harsha
		@RequestMapping(value = "/getInvoiceSendList")
		public @ResponseBody List getInvoiceSendList(@RequestBody InvoiceBean bean, HttpServletRequest httpServletRequest) throws CustomException {
			List dataList = new ArrayList();
			InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
			try {
				dataList = invoiceService.getInvoiceSendList(bean);

				invoiceGenerateResultBean.setlInvoiceGenarateShowList(dataList);
			} catch (Exception e) {
				invoiceGenerateResultBean.setSuccess(true);
				//LOGGER.error("Error", e);
				throw new CustomException();

			}finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3438", "", "SEARCH");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}

			return dataList;

		}

		@RequestMapping("/sendMailByUser")
		public @ResponseBody InvoiceResultBean sendMailByUser(@RequestParam("invoiceno") String invoice,
				@RequestParam("selectedDropDown") String selectedDropDown, @RequestParam("createdBy") String createdBy, HttpServletRequest request,
				HttpServletResponse response) throws Exception {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String[] emailIds = null;
			String payerMailId ="";
			String attach_file_format;

			String compLoc = userDetails.getCompanyCode();

			InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
			invoiceResultBean.setSuccess(false);
			invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
			invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));

			File fc = null;
			String path = ConfigurationProps.exportFilesPath;

			Email email = null;
			attach_file_format = invoiceService.getattachedformat(invoice);
			// fc = new File(path);

			BufferedWriter fileOut = null;
			
			String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);
			String customerId = invoiceResultBean.getInvoice().getCustomerId();

			 String userMailId = invoiceService.getUserMailId(userDetails.getUserId(), "user");
 			String fromEmail = userMailId;
			System.out.println("Payer Id = " + invoiceResultBean.getInvoice().getPayerId());
			 payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");
 
			
			String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");

			Calendar calendar = Calendar.getInstance();
			String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
			String year = String.valueOf(calendar.get(Calendar.YEAR));
			String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
			if (Integer.parseInt(month) < 9) {
				month = "0" + month;
			}
			if (Integer.parseInt(day) < 9) {
				day = "0" + day;
			}

			String currentdate = year + "" + month + "" + day;
			String refNo =invoiceResultBean.getInvoice().getReferenceNo();
			if (!payerMailId.isEmpty()) {

				if(refNo !=null && !refNo.isEmpty() && refNo.contains("GSIN")){
					payerMailId = "appsupport@marsaocean.com"  + "," + userMailId;
				}else if(refNo !=null && !refNo.isEmpty() && refNo.contains("GMIN")){
					payerMailId = "appsupport@marsaocean.com"+","+"appsupport@marsaocean.com" + "," + userMailId;
				}else{
					payerMailId = payerMailId + "," + userMailId;
				}
				String id = new String(userMailId);

				int index = id.indexOf('@');

				String ext = id.substring(index + 1);

				System.out.println(ext);

				emailIds = payerMailId.split(",");
				email = new Email();
 				email.setFromEmailAddress("appsupport@marsaocean.com");
				email.setToEmailAddress(emailIds);
				
				String toCCMailIds =  fromEmail;
				if(invoice.contains("DIN")){
					toCCMailIds = toCCMailIds+","+"appsupport@marsaocean.com";
				}else{
					toCCMailIds = toCCMailIds+","+"appsupport@marsaocean.com";
				}
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
				email.setCcEmailAddress(ccEmailAddress);
				
				String toBCCMailIds = "marsafeeders@gmail.com";
				String[] bccEmailAddress = getMailIdSeparate(toBCCMailIds);
				System.out.println("bccEmailAddress:::::::::::::::" + bccEmailAddress);
				email.setBccEmailAddress(bccEmailAddress); 

			}

			if ("EDI".equals(attach_file_format)) {

				email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());

				email.setBodyText("Invoice NO: " + invoice + "\nInvoice details :");
			} else {

				email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
				email.setBodyText("Invoice details :");
				
				//email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage() + " - Resending");
				//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
			}
			System.out.println("payerNameId" + payerNameId);

			if (!"".equals(userMailId) && !"".equals(emailIds)) {

				if ("HTML".equals(attach_file_format)) {
					int seq = invoiceService.insertMailSentDetails(invoice, createdBy, attach_file_format + selectedDropDown, userMailId, payerMailId);
					invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown.trim(), email, seq);
					invoiceResultBean.setSuccess(true);

				} else if ("EDI".equals(attach_file_format) && payerNameId.equals("WHL")) {
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceService.GeneratedEDIformat(invoice, path);
					path = path + "/" + invoice + ".edi";

					invoiceService.sendmail(email, seq, path);
					invoiceResultBean.setSuccess(true);

				} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("TRIDENT") || payerNameId.equals("HMM-DUBAI"))    && paymentCenter.equals("C0001")) {
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
					String fullPath = invoiceService.generateInvoicDINEdiTextDocument(invoiceResultBean, path);
					path = path + "/" +fullPath;

					invoiceService.sendmail(email, seq, path);
					invoiceResultBean.setSuccess(true);

				} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("HMM") || payerNameId.equals("HMM-SIN")) ) {
					if(!invoice.substring(0,3).equals("SIN")){
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
					String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, path);
					path = path + "/" +fullPath;

					invoiceService.sendmail(email, seq, path);
					}
					invoiceResultBean.setSuccess(true);

				} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
					int seq = invoiceService.insertMailSentDetails(invoice, createdBy, attach_file_format + selectedDropDown, userMailId, payerMailId);
					path = invoiceService.GeneratedinvoiceEDIformat(invoice);

					invoiceService.sendmail(email, seq, path);
					invoiceResultBean.setSuccess(true);

				} else if ("PDF".equals(attach_file_format)) {
					if (!(customerId.equals("CMAE0001") && invoiceResultBean.getSearchList().get(0).getPolcheck().matches("EGPSE|EGPSD") && invoiceResultBean.getSearchList().get(0).getPodcheck().matches("EGPSE|EGPSD"))) {
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
					invoiceResultBean.setSuccess(true);
					}
					if(customerId.equals("CHYU0001") && !invoice.substring(0,3).equals("SIN")){ }

				}

			}

			return invoiceResultBean;

		}
		
		private String[] getMailIdSeparate(String emailids1) {
			String[] toIds = emailids1.split(",");
			return toIds;
		}
	
	
	

}
