package com.feedertech.finance.invoice.pcsinvoicegenerate;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.commercial.bunkerType.BunkerTypeController;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "pcsInvoiceGenerate")
public class PcsInvoiceGenerateController {

	private static Logger LOGGER = LoggerFactory.getLogger(BunkerTypeController.class);

	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Autowired
	PcsInvoiceGenerateService invoiceGenerateService;
	
	@RequestMapping(value = "/view")
	public @ResponseBody InvoiceGenerateResultBean getViewList(@RequestBody InvoiceGenerationValue viewlist) throws CustomException {

		InvoiceGenerationValue invoiceGenerationValue = new InvoiceGenerationValue();
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

//			invoiceGenerateResultBean.setSubmitVesselName(invoiceGenerateService.getVesselName(viewlist.getVesselCode()));

//			invoiceGenerateResultBean.setSubmitVoyageId(viewlist.getVoyageId());

			invoiceGenerationValue.setCompany_code(userDetails.getCompanyCode());
//			invoiceGenerateResultBean.setCountryPayment(viewlist.getCompany_code());

//			String comanycode = invoiceGenerateService.getcompcodebysector(invoiceGenerateResultBean.getSubmitVoyageId());
//			invoiceGenerateResultBean.setCompany(comanycode);

//			List countryForInvoicePaymentList = invoiceGenerateService.getcountryListForPaymentTermsService();
//			invoiceGenerateResultBean.setlCountryCodeForInvoice(countryForInvoicePaymentList);

//			invoiceGenerateResultBean.setTaxStatus(invoiceGenerateService.getTaxStatuse(viewlist.getVoyageId()));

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
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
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
//			for(int i=0;i<generateListall.size();i++){
//				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BTL") && invoiceGen){
//					String bl= generateListall.get(i).getSubmitBlno();
//					String relBl = "";
//					for(int j=generateListall.size()-1;j>=0;j--){
//						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BTL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
//								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
//								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
//								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
//									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
//										invoiceGen = false;
//										break;
//									}else{
//										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
//										generateListall.remove(j);
//								}
//						}
//					}
//					generateListall.get(i).setReverseBlno(relBl);
//				}
//			}
//			for(int i=0;i<generateListall.size();i++){
//				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("BOX") && invoiceGen){
//					String bl= generateListall.get(i).getSubmitBlno();
//					String relBl = "";
//					for(int j=generateListall.size()-1;j>=0;j--){
//						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("BOX") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
//								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
//								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
//								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
//									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
//										invoiceGen = false;
//										break;
//									}else{
//										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
//										generateListall.remove(j);
//								}
//						}
//					}
//					generateListall.get(i).setReverseBlno(relBl);
//				}
//			}
//			for(int i=0;i<generateListall.size();i++){
//				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("XPF") && invoiceGen){
//					String bl= generateListall.get(i).getSubmitBlno();
//					String relBl = "";
//					for(int j=generateListall.size()-1;j>=0;j--){
//						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("XPF") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
//								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
//								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
//								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
//									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
//										invoiceGen = false;
//										break;
//									}else{
//										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
//										generateListall.remove(j);
//								}
//						}
//					}
//					generateListall.get(i).setReverseBlno(relBl);
//				}
//			}
//			for(int i=0;i<generateListall.size();i++){
//				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("FPL") && invoiceGen){
//					String bl= generateListall.get(i).getSubmitBlno();
//					String relBl = "";
//					for(int j=generateListall.size()-1;j>=0;j--){
//						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("FPL") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
//								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
//								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
//								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
//									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
//										invoiceGen = false;
//										break;
//									}else{
//										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
//										generateListall.remove(j);
//								}
//						}
//					}
//					generateListall.get(i).setReverseBlno(relBl);
//				}
//			}
//			for(int i=0;i<generateListall.size();i++){
//				if(generateListall.get(i).getSubmitSubSlot().equalsIgnoreCase("TWF") && invoiceGen){
//					String bl= generateListall.get(i).getSubmitBlno();
//					String relBl = "";
//					for(int j=generateListall.size()-1;j>=0;j--){
//						if(generateListall.get(j).getSubmitSubSlot().equalsIgnoreCase("TWF") && generateListall.get(i).getSubmitPol().equalsIgnoreCase(generateListall.get(j).getSubmitPol()) &&
//								generateListall.get(i).getSubmitPod().equalsIgnoreCase(generateListall.get(j).getSubmitPod()) &&
//								generateListall.get(i).getSubmitPayer().equalsIgnoreCase(generateListall.get(j).getSubmitPayer()) &&
//								!generateListall.get(i).getSubmitBlno().equalsIgnoreCase(generateListall.get(j).getSubmitBlno())){
//									if(relBl.contains(generateListall.get(j).getSubmitBlno())){
//										invoiceGen = false;
//										break;
//									}else{
//										relBl= relBl.equalsIgnoreCase("")? generateListall.get(j).getSubmitBlno():relBl+","+generateListall.get(j).getSubmitBlno();
//										generateListall.remove(j);
//								}
//						}
//					}
//					generateListall.get(i).setReverseBlno(relBl);
//				}
//			}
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
				invoiceList = invoiceGenerateService.showListOfInvoices(generateList, userId, invoiceGenerateResultBean.getSubmitVoyageId(),
						invoiceGenerateResultBean.getSubmitVesselName(), invoiceGenerateResultBean.getCompany(),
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
}
