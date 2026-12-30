package com.feedertech.salesmktg.transquotnew;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

////import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;

@Controller
@RequestMapping(value = "app/TransQuotSel")
public class TransQuotSelController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransQuotSelController.class);

	@Autowired
	TransQuotSelService transQuotService;
	@Autowired
	private CustomerRateReqService objCustomerRateReqService;

	@RequestMapping("/list")
	public @ResponseBody TransQuotSelResultBean getCodeStandardList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();
		System.out.println(new Date());
		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.gettransQuotList(limit, offset, "gettransQuotList"));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return transQuotResultBean;
	}

	@RequestMapping("/getQuotation")
	public @ResponseBody List getQuotation(@RequestParam String quotation) throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getQuotation(quotation);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List getVessel() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getVessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody TransQuotSelResultBean getDropDownValue() throws CustomException {
		TransQuotSelResultBean bTransQuotResultBean = new TransQuotSelResultBean();
		try {
			bTransQuotResultBean.setLdata(transQuotService.getDropDownValue());
			bTransQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bTransQuotResultBean;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List getVoyage() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getVoyage();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getPotPort")
	public @ResponseBody List getPotPort() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getPotPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getMloMaster")
	public @ResponseBody List getMloMaster() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getMloMaster();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List getPort() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	
	@RequestMapping("/getPortIsoCode")
	public @ResponseBody List getPortIsoCode() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getPortIsoCode();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getServicePort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getVesselVoyage")
	public @ResponseBody List getVesselVoyage(@RequestBody String vessel) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getVesselVoyage(vessel);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getSurcharge")
	public @ResponseBody List getSurcharge() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurcharge();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getColumnType")
	public @ResponseBody List getColumnType() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getColumnType();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getContainer")
	public @ResponseBody List getContainer() throws CustomException {
		List scontainer = new ArrayList();

		try {
			scontainer = transQuotService.getContainer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return scontainer;
	}
	
	@RequestMapping(value = "/searchTransQuot", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean searchTransQuot(@RequestBody TransQuotSelBean transQuotBean) throws CustomException {
		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.searchTransQuot(transQuotBean));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}
	
	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean saveQuotation(@RequestBody TransQuotSelBean transQuotBean)  {
		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();
		boolean payerLinkwithMLOCheck = false;
		int count = 0;
		int custCount = 0;
		String alert = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ArrayList chargesDetails = transQuotBean.getChargesDetails();
			for (int j = 0; j < chargesDetails.size(); j++) {
					String pol =""; 
					String fpod =""; 
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					pol = (String) objchargesDetails.get("pol");
					fpod = (String) objchargesDetails.get("fpod");
					payerLinkwithMLOCheck = transQuotService.checkPayerLinkStatus(transQuotBean.getMlo(),transQuotBean.getPayerName(), pol, fpod);
					if (!payerLinkwithMLOCheck) {
						break;
					}
			}
			
			count = objCustomerRateReqService.getcentralizedmlo(transQuotBean.getMlo());

			if (count != 0) {
				custCount = objCustomerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if (payerLinkwithMLOCheck && alert.isEmpty()) {
			transQuotResultBean.setlTransQuotBean(transQuotService.saveQuotationHeader(transQuotBean,0));
			transQuotResultBean.setSuccess(true);
			String html= transQuotResultBean.getlTransQuotBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				
					objCustomerRateReqService.rateRequestMail(html);
				
			}
			
		} else {
			transQuotResultBean.setSuccess(false);
				if(!payerLinkwithMLOCheck) {
					transQuotResultBean.setMessage("Payer is not Linked in Customer master for the port pair. ");
				}else {
					transQuotResultBean.setMessage(alert);
				}
			}
		} catch (Exception e) {
			transQuotResultBean.setSuccess(false);
			transQuotResultBean.setMessage("Unable to save quotation. " + e.getMessage());
			//LOGGER.error("Error", e);
			
			
		}
		return transQuotResultBean;
	}
	
	@RequestMapping(value = "/saveQuotationIso", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean saveQuotationIso(@RequestBody TransQuotSelBean transQuotBean)  {
		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();
		try {

			transQuotResultBean.setlTransQuotBean(transQuotService.saveQuotationHeader(transQuotBean,1));
			transQuotResultBean.setSuccess(true);
			String html= transQuotResultBean.getlTransQuotBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				
					objCustomerRateReqService.rateRequestMail(html);
				
				
			}
		} catch (Exception e) {
			transQuotResultBean.setSuccess(false);
			transQuotResultBean.setMessage("Unable to save quotation. " + e.getMessage());
			//LOGGER.error("Error", e);
			
			
		}
		return transQuotResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean updateQuotation(@RequestBody TransQuotSelBean transQuotBean)  {
		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
			count = objCustomerRateReqService.getcentralizedmlo(transQuotBean.getMlo());

			if (count != 0) {
				custCount = objCustomerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if(alert.isEmpty()) {

			transQuotResultBean.setlTransQuotBean(transQuotService.updateQuotationHeader(transQuotBean,0));
			transQuotResultBean.setSuccess(true);
			String html= transQuotResultBean.getlTransQuotBean().get(0).getCompareRQ();
			if(html!=null && !html.isEmpty()){
				
				objCustomerRateReqService.rateRequestMail(html);
			
			
		}
			}else {
				transQuotResultBean.setSuccess(false);
				transQuotResultBean.setMessage(alert);
			}
		} catch (Exception e) {
			transQuotResultBean.setSuccess(false);
			transQuotResultBean.setMessage("Unable to update quotation. " + e.getMessage());
			//LOGGER.error("Error", e);
			
		}
		return transQuotResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody TransQuotSelResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.getQuotationSummary(quotationNo));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody TransQuotSelResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.editQuotationSummary(quotationNo));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}
	
	@RequestMapping("/saveAsQuotDetails")
	public @ResponseBody TransQuotSelResultBean saveAsQuotDetails(@RequestBody String quotationNo) throws CustomException {

		TransQuotSelResultBean transQuotResultBean = new TransQuotSelResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.saveAsQuotSummary(quotationNo));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}

	@RequestMapping("/getSurchargeDefault")
	public @ResponseBody List getSurchargeDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurchargeDefault();
			System.out.println(lSurcharge.toString());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getSurchargeNOTDefault")
	public @ResponseBody List getSurchargeNOTDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurchargeNOTDefault();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestParam String quotationNo,@RequestParam String qppid) throws CustomException {
		boolean delete = false;
		try {
			transQuotService.deleteQuotation(quotationNo,qppid);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("quotationNo") String quotationNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("salesmarketing/pricing/transhipmentquotprint");

		List<TransQuotSelBean> objQuotationBean = new ArrayList<>();

		objQuotationBean = transQuotService.getQuotationSummary(quotationNo);

		obj.addObject("lQuotationobj", objQuotationBean);
		obj.addObject("userName", userName);

		return obj;
	}

	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean selectQuoation(@RequestBody TransQuotSelBean quotationBean) throws CustomException {
		TransQuotSelResultBean quotationResultBean = new TransQuotSelResultBean();

		try {
			quotationResultBean.setlTransQuotBean(transQuotService.selectQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/sendMail")
	public @ResponseBody TransQuotSelResultBean sendMail(@RequestBody String quotationNo, HttpServletRequest request) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();

		try {
			 transQuotSelResultBean.setSuccess(transQuotService.sendMail(quotationNo));

		} catch (Exception e) {
			transQuotSelResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return transQuotSelResultBean;
	}
	@RequestMapping("/checkDuplicatQuot")
	public @ResponseBody TransQuotSelResultBean checkDuplicatQuot(@RequestBody TransQuotSelBean transQuotSelBean) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		try {
			transQuotSelResultBean =transQuotService.checkDuplicatQuot(transQuotSelBean,0);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping("/checkDuplicatQuotIso")
	public @ResponseBody TransQuotSelResultBean checkDuplicatQuotIso(@RequestBody TransQuotSelBean transQuotSelBean) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		try {
			transQuotSelResultBean =transQuotService.checkDuplicatQuot(transQuotSelBean,1);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping("/checkDiffPayer")
	public @ResponseBody TransQuotSelResultBean checkDiffPayer(@RequestBody TransQuotSelBean transQuotSelBean) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		try {
			transQuotSelResultBean =transQuotService.checkDiffPayer(transQuotSelBean,0);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping("/checkDiffPayerIso")
	public @ResponseBody TransQuotSelResultBean checkDiffPayerIso(@RequestBody TransQuotSelBean transQuotSelBean) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		try {
			transQuotSelResultBean =transQuotService.checkDiffPayer(transQuotSelBean,1);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping("/popupQuotationCheck")
	public @ResponseBody TransQuotSelResultBean popupQuotationCheck(@RequestBody String transQuotSelBean) throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		try {
			transQuotSelResultBean =transQuotService.popupQuotationCheck(transQuotSelBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return transQuotSelResultBean;
	}
}
