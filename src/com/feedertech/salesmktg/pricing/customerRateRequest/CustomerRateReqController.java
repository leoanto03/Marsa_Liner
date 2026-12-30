package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.BeanCompareUtility;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;
import com.feedertech.salesmktg.quotation.QuotationService;

@Controller
@RequestMapping(value = "app/customerRateRequest")
public class CustomerRateReqController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CustomerRateReqController.class);

	@Autowired
	private CustomerRateReqService CustomerRateReqService;

	@Autowired
	QuotationService objQuotationService;
	
	@RequestMapping("/list")
	public @ResponseBody QuotationResultBean getCustomerRateReqList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
	 
		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.getCustomerRateReqList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		 
		return quotationResultBean;
	}

	@RequestMapping("/getSector")
	public @ResponseBody CommonUtilityResultBean getSector() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(CustomerRateReqService.getSector());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	@RequestMapping("/quotType")
	public @ResponseBody CommonUtilityResultBean getQuotType() {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		 
		try {
			commonUtilityResultBean.setCommonUtilityBean(CustomerRateReqService.getQuotType());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		 
		return commonUtilityResultBean;
	}

	@RequestMapping("/polport")
	public @ResponseBody CommonUtilityResultBean getPolPort() {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		 
		try {
			commonUtilityResultBean.setCommonUtilityBean(CustomerRateReqService.getPort());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		 
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/trandeId")
	public @ResponseBody CustomerRateReqResultBean getTradeTeamData() {
		CustomerRateReqResultBean customerRateReqResultBean = new CustomerRateReqResultBean();	 
		try {
			customerRateReqResultBean.setList(CustomerRateReqService.getTradeTeamData());
			customerRateReqResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		 
		return customerRateReqResultBean;
	}
	
	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody QuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = CustomerRateReqService.getServicePort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	@RequestMapping("/insertQuotation")
	public @ResponseBody QuotationResultBean getCustomerRateReqList(@RequestBody QuotationBean bean) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setSuccess(CustomerRateReqService.updateCustomerQy(bean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return quotationResultBean;
	}

	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean searchQuoation(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean selectQuoation(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.selectQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/handsonData")
	public @ResponseBody QuotationResultBean getDropDownValue() throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
		try {
			bQuotationResultBean.setLdata(CustomerRateReqService.getDropDownValue());
			bQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody QuotationResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.getQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	//@Transactional
	@RequestMapping(value = "/savCustomerRateRequest", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean savCustomerRateRequest(@RequestBody QuotationBean quotationBean, HttpServletRequest req)
			  {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		try {
//			boolean payerLinkwithMLOCheck = false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String companycode=userDetails.getCompanyCode();
			String alert="";
			if(!companycode.equals("C0001")){
				QuotationResultBean rquotationResultBean = new QuotationResultBean();
				rquotationResultBean=CustomerRateReqService.checkDuplicatQuot(quotationBean);
				if(!rquotationResultBean.isSuccess()){
					alert=rquotationResultBean.getMessage();
				}
			}
//			ArrayList tableData = quotationBean.getCharges();
//			for (int i = 0; i < tableData.size(); i++) {
//				HashMap map = (HashMap) tableData.get(i);
//				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//				for (int j = 0; j < chargesDetails.size(); j++) {
//					String pol =""; 
//					String pod =""; 
//					String fpod =""; 
//					String payer =""; 
//					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
//					pol = (String) objchargesDetails.get("pol");
//					pod = (String) objchargesDetails.get("pod");
//					fpod = (String) objchargesDetails.get("fpod");
//					payer = (String) objchargesDetails.get("payer");
//					payerLinkwithMLOCheck = objQuotationService.checkPayerLinkStatus(quotationBean.getMloCode(),payer, pol, pod);
//					if (!payerLinkwithMLOCheck) {
//						break;
//					}
//				}
//			}
			
			count = CustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());
			
			if(count != 0) {
				custCount = CustomerRateReqService.getcentralizedUser(userId);
				
				if(custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if(alert.isEmpty() ){
			
			quotationResultBean.setlQuotationBean(CustomerRateReqService.saveCustomerRateReqHeader(quotationBean));
			quotationResultBean.setSuccess(true);
			
			String servicecompany=CustomerRateReqService.getCustomerRateCompCode(quotationBean.getQuotationNo());
			
			if(BeanCompareUtility.checkNullData(servicecompany).equals("C0028")  && !userId.equals("E640") && !userId.equals("E1447") && 
					 !userId.equals("E557") && !userId.equals("E461") 
					 && !userId.equals("E276")  && !userId.equals("E792")  && !userId.equals("E807")){			 	 	
				quotationBean.setReqStatus("A");
				CustomerRateReqService.sendMail(quotationBean, "A", req);
			}else{
				CustomerRateReqService.sendMail(quotationBean, "W", req);
			}
			String html= quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				CustomerRateReqService.rateRequestMail(html);
			}
			
			}
//			else{
//				quotationResultBean.setSuccess(false);
////				if(payerLinkwithMLOCheck==false){
////					alert = alert + "Payer is not Linked in Customer master for the port pair. ";
////				}
//				quotationResultBean.setMessage(alert);
//			}
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save "+e.getMessage());
		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean saveQuotation(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		try {

			quotationResultBean.setlQuotationBean(CustomerRateReqService.saveQuotationHeader(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save "+e.getMessage());
		}
		return quotationResultBean;
	}


	@RequestMapping(value = "/createnewQuote", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean saveQuotation(@RequestBody QuotationResultBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		try {

			quotationResultBean.setMessage(CustomerRateReqService.saveQuotationHeaderBulk(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			throw new CustomException();
		}
		return quotationResultBean;
	}

	@RequestMapping("/deleteCustomerRateReq")
	public @ResponseBody boolean deleteQuotation(@RequestBody String quotationNo) throws CustomException {
		boolean delete = false;
		try {
			CustomerRateReqService.deleteCustomerRateReq(quotationNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/viewModifyRateforCustomer")
	public @ResponseBody QuotationResultBean viewModifyRateforCustomer(@RequestBody String quotationNo) throws CustomException {

		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.modifyRateSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/updateRateforCustomer", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean updateRateforCustomer(@RequestBody QuotationBean quotationBean, HttpServletRequest req)   {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String companycode=userDetails.getCompanyCode();
			String alert="";String updateUser="";
			if(!companycode.equals("C0001")){
				QuotationResultBean rquotationResultBean = new QuotationResultBean();
				rquotationResultBean=CustomerRateReqService.checkDuplicatQuot(quotationBean);
				if(!rquotationResultBean.isSuccess()){
					alert=rquotationResultBean.getMessage();
				}
			}

			count = CustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

			if (count != 0) {
				custCount = CustomerRateReqService.getcentralizedUser(userId);

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if(alert.isEmpty()){
			
		    if(quotationBean.getQuotationType().equals("ONEOFF")) {
		    	updateUser = CustomerRateReqService.getOneoffCheckUser(quotationBean.getQuotationNo(),quotationBean.getQuotationType());
		    }
		    if (updateUser.isEmpty()) {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerRateReqHeader(quotationBean));
			quotationResultBean.setSuccess(true);		
			 
			String servicecompany=CustomerRateReqService.getCustomerRateCompCode(quotationBean.getQuotationNo());			
			if(BeanCompareUtility.checkNullData(servicecompany).equals("C0003") && !userId.equals("E640") && !userId.equals("E1447") && 
					 !userId.equals("E557") && !userId.equals("E461") 
					 && !userId.equals("E276")  && !userId.equals("E792")  && !userId.equals("E807")){			 	 	
				quotationBean.setReqStatus("A");
				CustomerRateReqService.sendMail(quotationBean, "A", req);
			}else{
				CustomerRateReqService.sendMail(quotationBean, "W", req);
			}
			String html= quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
			System.out.println(html);
			if(html!=null && !html.isEmpty()){
				CustomerRateReqService.rateRequestMail(html);
			}
		} else {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(updateUser);
		}
			
			}else{
				quotationResultBean.setSuccess(false);
				quotationResultBean.setMessage(alert);
			}
			
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save "+e.getMessage());
		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/acceptorreject", method = RequestMethod.GET)
	public ModelAndView updateCustomerResponse(@RequestParam("customerRate") String quotation, 
			@RequestParam("customerStatus") String status, @RequestParam("portpairid" ) int portpairid,
			HttpServletRequest req ) throws CustomException {
		ModelAndView obj = null;
		try {	
			boolean istrade=false;
			 
			 UserDetail userDetails = new UserDetail();
			 String customer="";
			 try{
				  userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }catch(Exception userex){
				 customer= (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }
			 
				String servicecompany=CustomerRateReqService.getCustomerRateCompCode(quotation);			
				if(BeanCompareUtility.checkNullData(servicecompany).equals("C0001")){
					
					
			 		List<QuotationBean> list = new ArrayList<>();
					list = CustomerRateReqService.getQuotationSummary(quotation);
					QuotationBean bean = list.get(0);
					bean.setReqStatus(status);
					bean.setQpp_id(portpairid);
					QuotationResultBean quotationResultBean = new QuotationResultBean();
					
					if(portpairid ==0 ){
						quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerResponse(bean));
					}else{
						quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomereachportpairResponse(bean));
					}
					quotationResultBean.setSuccess(true);
					CustomerRateReqService.sendMail(bean, "D", req);
					obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
					if (status.equals("A")) {
						quotationResultBean.setMessage("Acceptance mail has been sent Successfully");
					} else {
						quotationResultBean.setMessage("Rejection mail has been sent Successfully");
					}
					
				
					
					obj.addObject("mess", quotationResultBean);
					
					
				}else{
		 	if(customer.equals("anonymousUser")){
		 		 	
				
					QuotationResultBean quotationResultBean = new QuotationResultBean();
					obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
					quotationResultBean.setMessage("Don't have rights to approve/reject the Customer Rate Request ");
					obj.addObject("mess", quotationResultBean);
				 
				 
		 	}
		 	else{
		    String userId = userDetails.getUserId();
		    String companycode = userDetails.getCompanyCode();
		    boolean isagent = userDetails.isAgent();
		    
		    	List<String> tradeteam=CustomerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    if(!istrade){
		    	tradeteam=CustomerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }
		    	 
		    
			
			if(istrade){			
				String alertmsg="";
				QuotationBean quotationBean =new QuotationBean();
				quotationBean.setReqStatus(status);
				quotationBean.setQuotationNo(quotation);
				quotationBean.setQpp_id(portpairid);
				   String custResponse = quotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";
				 if(!companycode.equals("C0001") && alertmsg.isEmpty() && custResponse.equals("ACCEPTED")){
					 alertmsg=	 CustomerRateReqService.SINOldQuotation(quotationBean.getQuotationNo(), 0);
				 }
				 obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
				 QuotationResultBean quotationResultBean = new QuotationResultBean();
			if(alertmsg.isEmpty()){
				
			List<QuotationBean> list = new ArrayList<>();
			list = CustomerRateReqService.getQuotationSummary(quotation);
			QuotationBean bean = list.get(0);
			bean.setReqStatus(status);
			bean.setQpp_id(portpairid);
			if(portpairid ==0 ){
				quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerResponse(bean));
			}else{
				quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomereachportpairResponse(bean));
			}
			
		
			CustomerRateReqService.sendMail(bean, "R", req);
			
		
			if (status.equals("A")) {
				if(!companycode.equals("C0001") && alertmsg.isEmpty() && custResponse.equals("ACCEPTED")){
					 alertmsg=	 CustomerRateReqService.SINQuotationPayer(quotationBean.getQuotationNo(), 0);
				 }
				quotationResultBean.setMessage("Acceptance mail has been sent Successfully. " +alertmsg );
			} else {
				quotationResultBean.setMessage("Rejection mail has been sent Successfully");
			}

			}else{
				quotationResultBean.setMessage(alertmsg);
			}
			quotationResultBean.setSuccess(true);
			obj.addObject("mess", quotationResultBean);
			
			}else{
				QuotationResultBean quotationResultBean = new QuotationResultBean();
				obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
				quotationResultBean.setMessage("Don't have rights to approve/reject the Customer Rate Request ");
				obj.addObject("mess", quotationResultBean);
			}
		 	}
		}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return obj;
	}
	@RequestMapping(value = "/raterequest", method = RequestMethod.POST)
	public void raterequest(@RequestBody String text)   {
		 
		try {
		 
			  CustomerRateReqService.rateRequestMail(text);
		 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		 
		}
		
	}
	@RequestMapping(value = "/updateCustomerResponse", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean updateCustomerResponse(@RequestBody QuotationBean quotationBean, HttpServletRequest req)
			throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		try {
			boolean istrade=false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    String userId = userDetails.getUserId();
		    String companycode = userDetails.getCompanyCode();
		    boolean isagent = userDetails.isAgent();
		    if(!companycode.equals("C0001")){
		    	List<String> tradeteam=CustomerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }else{
		    	List<String> tradeteam=CustomerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    	 
		    }
		    String custResponse = quotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";
		    
		    
		    count = CustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

			if (count != 0) {
				custCount = CustomerRateReqService.getcentralizedUser(userId);

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}

			if (istrade && alert.isEmpty()) {	
				String alertmsg="";
			// String alertmsg=	 CustomerRateReqService.checkpayerinrateReq(quotationBean.getQuotationNo(), 0);
			 if(!companycode.equals("C0001") && alertmsg.isEmpty() && custResponse.equals("ACCEPTED")){
				 alertmsg=	 CustomerRateReqService.SINOldQuotation(quotationBean.getQuotationNo(), 0);
			 }

//				ArrayList tableData = quotationBean.getCharges();
//				boolean payerLinkwithMLOCheck = false;
//				for (int i = 0; i < tableData.size(); i++) {
//					HashMap map = (HashMap) tableData.get(i);
//					ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//					for (int j = 0; j < chargesDetails.size(); j++) {
//						String pol =""; 
//						String pod =""; 
//						String fpod =""; 
//						String payer =""; 
//						HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//						ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
//						pol = (String) objchargesDetails.get("pol");
//						pod = (String) objchargesDetails.get("pod");
//						fpod = (String) objchargesDetails.get("fpod");
//						payer = checkData((String) objchargesDetails.get("payer")).isEmpty()? (String) objchargesDetails.get("payerCode"): (String) objchargesDetails.get("payer");
//						payerLinkwithMLOCheck = objQuotationService.checkPayerLinkStatus(quotationBean.getMloCode(),payer, pol, pod);
//						if (!payerLinkwithMLOCheck) {
//							break;
//						}
//					}
//				}
			 
			// if(alertmsg.isEmpty() && payerLinkwithMLOCheck == true){
			 if (alertmsg.isEmpty() ) {
				quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerResponse(quotationBean));
				quotationResultBean.setSuccess(true);
				CustomerRateReqService.sendMail(quotationBean, "R", req);
				quotationResultBean.setSuccess(true);
			}
//			 else{
////				if (payerLinkwithMLOCheck == false) {
////					alertmsg = alertmsg + "Payer is not Linked in Customer master for the port pair. ";
////				}
//				quotationResultBean.setMessage(alertmsg);
//				quotationResultBean.setSuccess(false);
//			}
			}else{
				quotationResultBean.setSuccess(false);
				if (!istrade) {
					quotationResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
				} else {
					quotationResultBean.setMessage(alert);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;
	}
	
	

	@RequestMapping(value = "/updateCustomereachportpairResponse", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean updateCustomereachportpairResponse(@RequestBody QuotationBean quotationBean, HttpServletRequest req)
			throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		try {
			boolean istrade=false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    String userId = userDetails.getUserId();
		    String companycode = userDetails.getCompanyCode();
		    boolean isagent = userDetails.isAgent();
		 
		    	List<String> tradeteam=CustomerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
			 if(!istrade){
				  tradeteam=CustomerRateReqService.getDubaiTeamData();
					for(int j=0;j<tradeteam.size();j++){
						if(userId.equals(tradeteam.get(j))){
							istrade=true;
						}
					}
			 }
		    	
		    	 
		   
			
			 String custResponse = quotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";
			 
			 count = CustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

				if (count != 0) {
					custCount = CustomerRateReqService.getcentralizedUser(userId);

					if (custCount == 0) {
						alert = "Rights Not Available To Save Centralized Customer!";
					}
				}

				if (istrade && alert.isEmpty()) {
					String alertmsg ="";
					
			//String alertmsg=	 CustomerRateReqService.checkpayerinrateReq(quotationBean.getQuotationNo(), quotationBean.getQpp_id());
			 if(!companycode.equals("C0001") && alertmsg.isEmpty() && custResponse.equals("ACCEPTED")){
				 alertmsg=	 CustomerRateReqService.SINOldQuotation(quotationBean.getQuotationNo(), quotationBean.getQpp_id());
			 }

//				ArrayList tableData = quotationBean.getCharges();
//				boolean payerLinkwithMLOCheck = false;
//				for (int i = 0; i < tableData.size(); i++) {
//					HashMap map = (HashMap) tableData.get(i);
//					ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//					for (int j = 0; j < chargesDetails.size(); j++) {
//						String pol =""; 
//						String pod =""; 
//						String fpod =""; 
//						String payer =""; 
//						HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//						ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
//						pol = (String) objchargesDetails.get("pol");
//						pod = (String) objchargesDetails.get("pod");
//						fpod = (String) objchargesDetails.get("fpod");
//						payer = checkData((String) objchargesDetails.get("payer")).isEmpty()? (String) objchargesDetails.get("payerCode"): (String) objchargesDetails.get("payer");
//						payerLinkwithMLOCheck = objQuotationService.checkPayerLinkStatus(quotationBean.getMloCode(),payer, pol, pod);
//						if (!payerLinkwithMLOCheck) {
//							break;
//						}
//					}
//				}
				
			 
		//	if(alertmsg.isEmpty() && payerLinkwithMLOCheck == true){
				if (alertmsg.isEmpty() ) {	
				quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomereachportpairResponse(quotationBean));
				quotationResultBean.setSuccess(true);
				CustomerRateReqService.sendMail(quotationBean, "R", req);
			}
//				else{
////				if (payerLinkwithMLOCheck == false) {
////					alertmsg = alertmsg + "Payer is not Linked in Customer master for the port pair. ";
////				}
//				quotationResultBean.setMessage(alertmsg);
//				quotationResultBean.setSuccess(false);
//			}
			
			}else{
				quotationResultBean.setSuccess(false);
				if (!istrade) {
					quotationResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
				} else {
					quotationResultBean.setMessage(alert);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;
	}

	@RequestMapping("/mailview")
	public ModelAndView print(@RequestParam("customerRate") String customerRate) throws Exception {
		System.out.println("mailview");
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqPrint");

		List<QuotationBean> objQuotationBean = new ArrayList<>();

		objQuotationBean = CustomerRateReqService.getQuotationSummary(customerRate);

		obj.addObject("lQuotationobj", objQuotationBean);
		obj.addObject("userName", userName);

		return obj;
	}
	
	@RequestMapping("/checkData")
	public @ResponseBody CustomerRateReqResultBean checkrate(@RequestBody QuotationBean bean) {
		CustomerRateReqResultBean customerRateReqResultBean = new CustomerRateReqResultBean();

		try {
			customerRateReqResultBean.setSuccess(true);
			customerRateReqResultBean.setbCustomerRateReqBean(CustomerRateReqService.checkRateControl(bean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return customerRateReqResultBean;
	}
	@RequestMapping("/getPerviousCustomerRateReq")
	public @ResponseBody QuotationResultBean getPerviousCustomerRateReq(@RequestBody QuotationBean bean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setLdata(CustomerRateReqService.getPerviousCustomerRateReq(bean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody CustomerRateReqResultBean excelExport(@RequestBody QuotationBean bean)
			throws CustomException {
		CustomerRateReqResultBean bCustomerRateReqResultBean = new CustomerRateReqResultBean();
		try {
			CustomerRateReqService.excellexport(bean, ConfigurationProps.exportFilesPath,bean.getFilename() );
			bCustomerRateReqResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bCustomerRateReqResultBean;
	}
	
	@RequestMapping("/extendcrr")
	public @ResponseBody QuotationResultBean extendcrr(@RequestBody QuotationBean bean) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setCode(CustomerRateReqService.extendRate(bean));
			quotationResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(" Unable to Save Data"+e.getMessage());
		}

		return quotationResultBean;
	}
	
	@RequestMapping("/updateExtendCRR")
	public @ResponseBody QuotationResultBean updateExtendCRR(@RequestBody QuotationResultBean bean) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setMessage(CustomerRateReqService.updateExtendCRR(bean));
			quotationResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(" Unable to Save Data"+e.getMessage());
		}

		return quotationResultBean;
	}
	
	@RequestMapping("/getPhcPort")
	public @ResponseBody QuotationResultBean getPayerFromPort(@RequestBody String customer) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		
		try {
			quotationResultBean.setlQuotationBean(CustomerRateReqService.getPhcPort(customer));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/bulkuploadfile")
	public @ResponseBody QuotationResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = CustomerRateReqService.bulkUploadFile(file,request);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objQuotationResultBean.setSuccess(true);
						objQuotationResultBean.setMessage(msg);
					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage(msg);
					}

				} else {
					objQuotationResultBean.setSuccess(false);
					objQuotationResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objQuotationResultBean.setSuccess(false);
			}
			writeExcel(msg, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/bulkuploadfileNew")
	public @ResponseBody QuotationResultBean bulkuploadfileNew(MultipartFile file, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = CustomerRateReqService.bulkUploadFileNew(file,request);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objQuotationResultBean.setSuccess(true);
						objQuotationResultBean.setMessage(msg);
					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage(msg);
					}

				} else {
					objQuotationResultBean.setSuccess(false);
					objQuotationResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objQuotationResultBean.setSuccess(false);
			}
			writeExcelNew(msg, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	private void writeExcel(String alert, String path) {
		String l_str_file_out = path + "/bulkuploadresult.txt";
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	private void writeExcelNew(String alert, String path) {
		String l_str_file_out = path + "/bulkuploadresultNew.txt";
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	@RequestMapping(value = "/imagepath.jpg", method = RequestMethod.GET)
	public void imagePath(HttpServletRequest request,HttpServletResponse response){
		System.out.println("imagepath");
		try{
		
		String contextPath = request.getServletContext().getRealPath("/MARSALINER/img");
	File file = new File(contextPath + "/marsalogo.png");

	response.setContentType("image/jpg");
	response.addHeader("Content-Disposition", "attachment; filename=" + "marsalogo.png");
    ServletOutputStream out;  
    out = response.getOutputStream();  
 System.out.println(file);
	  FileInputStream fin = new FileInputStream(file);  
      
	    BufferedInputStream bin = new BufferedInputStream(fin);  
	    BufferedOutputStream bout = new BufferedOutputStream(out);  
	    int ch =0; ;  
	    while((ch=bin.read())!=-1)  
	    {  
	    bout.write(ch);  
	    }  
	      
	    bin.close();  
	    fin.close();  
	    bout.close();  
	    out.close();  

	
		}catch(Exception e){
			e.printStackTrace();
		}
}
	

	@RequestMapping(value = "/sendBulkMail", method = RequestMethod.POST)
	public @ResponseBody CustomerRateReqResultBean sendBulkMail(@RequestBody QuotationResultBean resultbean,HttpServletRequest request){
	 CustomerRateReqResultBean rbean=new CustomerRateReqResultBean();
	 try{
		 boolean result=false;
		 Email email = new Email();
		 String semail=resultbean.getEmailids();
		  
		 List<QuotationBean> lbean= resultbean.getlQuotationBean();
				 for(QuotationBean bean:lbean){
					 result =CustomerRateReqService.sendBulkMail(bean.getQuotationNo(),semail, email, request);
				 }
				 rbean.setSuccess(true);
		 
	 }catch(Exception e){
		 e.printStackTrace();
		 rbean.setSuccess(false);
		 rbean.setMessage(e.getMessage());
	 }
	 return rbean;
 }
	
	@RequestMapping("/checkPayerQuot")
	public @ResponseBody QuotationResultBean checkPayerQuot(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
		try {
			bQuotationResultBean =CustomerRateReqService.checkPayerQuot(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	@RequestMapping("/updateRemarks")
	public @ResponseBody QuotationResultBean checkPayerQuot(@RequestBody List<QuotationBean> list) throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
		try {
			CustomerRateReqService.updateRemarks(list);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}

	@RequestMapping(value = "/updateWithAccept", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean updateWithAccept(@RequestBody QuotationBean quotationBean, HttpServletRequest req) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean istrade = false;
			String companycode = userDetails.getCompanyCode();
			if (!companycode.equals("C0001")) {
				List<String> tradeteam = CustomerRateReqService.getTradeTeamData();
				for (int i = 0; i < tradeteam.size(); i++) {
					if (userId.equals(tradeteam.get(i))) {
						istrade = true;
					}
				}
			} else {
				List<String> tradeteam = CustomerRateReqService.getDubaiTeamData();
				for (int i = 0; i < tradeteam.size(); i++) {
					if (userId.equals(tradeteam.get(i))) {
						istrade = true;
					}
				}

			}

			count = CustomerRateReqService.getcentralizedmlo(quotationBean.getMloCode());

			if (count != 0) {
				custCount = CustomerRateReqService.getcentralizedUser(userId);

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}

			if (istrade && alert.isEmpty()) {

				// quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerRateReqHeader(quotationBean));
				quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerRateReqHeaderAccept(quotationBean));
				quotationResultBean.setSuccess(true);

				String html = quotationResultBean.getlQuotationBean().get(0).getCompareRQ();
				String alertmsg="";
				System.out.println(html);
				if (html != null && !html.isEmpty()) {
					CustomerRateReqService.rateRequestMail(html);
				}
				quotationBean.setReqStatus("A");
				// alertmsg = CustomerRateReqService.checkpayerinrateReq(quotationBean.getQuotationNo(), 0);

				ArrayList tableData = quotationBean.getCharges();
//				boolean payerLinkwithMLOCheck = false;
//				for (int i = 0; i < tableData.size(); i++) {
//					HashMap map = (HashMap) tableData.get(i);
//					ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//					for (int j = 0; j < chargesDetails.size(); j++) {
//						String pol = "";
//						String pod = "";
//						String fpod = "";
//						String payer = "";
//						HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//						ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
//						pol = (String) objchargesDetails.get("pol");
//						pod = (String) objchargesDetails.get("pod");
//						fpod = (String) objchargesDetails.get("fpod");
//						payer = (String) objchargesDetails.get("payer");
//						payerLinkwithMLOCheck = objQuotationService.checkPayerLinkStatus(quotationBean.getMloCode(), payer, pol, pod);
//						if (!payerLinkwithMLOCheck) {
//							break;
//						}
//					}
//				}

			//	if (alertmsg.isEmpty() && payerLinkwithMLOCheck == true) {
				if (alertmsg.isEmpty() ) {
					quotationResultBean.setlQuotationBean(CustomerRateReqService.updateCustomerResponse(quotationBean));
					quotationResultBean.setSuccess(true);
					CustomerRateReqService.sendMail(quotationBean, "R", req);
					quotationResultBean.setSuccess(true);
				} 
				
//				else {
//
//					if (payerLinkwithMLOCheck == false) {
//						alertmsg = alertmsg + "Payer is not Linked in Customer master for the port pair. ";
//					}
//					quotationResultBean.setMessage(alertmsg);
//					quotationResultBean.setSuccess(false);
//				}
				
			} else {
				quotationResultBean.setSuccess(false);
				if (!istrade) {
					quotationResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
				} else {
					quotationResultBean.setMessage(alert);
				}
			}

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save " + e.getMessage());
		}
		return quotationResultBean;
	}

	@RequestMapping("/getCustCategory")
	public @ResponseBody boolean getCustCategory(@RequestBody String customer) throws CustomException {
		boolean category =false;
		
		try {
			category =CustomerRateReqService.getCustCategory(customer);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return category;
	}
	
	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.trim() == "null" || value.trim().equals("''")  ? "" : value.trim();
		} catch (Exception e) {
			return "";
		}
		return value;
	}
	
	
	@RequestMapping("/getValidDateRange")
	public @ResponseBody CustomerRateReqBean getValidDateRange(@RequestBody String voyageCode,@RequestBody String pol) throws CustomException {
		CustomerRateReqBean quotationResultBean = new CustomerRateReqBean();

		try {
			quotationResultBean = CustomerRateReqService.getValidDateRange(voyageCode,pol);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return quotationResultBean;
	}
	
	
	@RequestMapping(value = "/getValidDateRange", method = RequestMethod.POST)
	public @ResponseBody CustomerRateReqBean getValidDateRange(@RequestBody CustomerRateReqBean request)
			throws CustomException {
		CustomerRateReqBean quotationResultBean = new CustomerRateReqBean();

		try {
			quotationResultBean = CustomerRateReqService.getValidDateRange(request.getVoyage(), request.getPol());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return quotationResultBean;
	}
	
	@RequestMapping(value = "/getSector", method = RequestMethod.POST)
	public @ResponseBody CustomerRateReqBean getSector(@RequestBody CustomerRateReqBean request)
			throws CustomException {
		CustomerRateReqBean quotationResultBean = new CustomerRateReqBean();

		try {
			quotationResultBean = CustomerRateReqService.getSector(request.getVoyage());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return quotationResultBean;
	}
	
	@RequestMapping("/getPodPorts")
	public @ResponseBody CommonUtilityResultBean getPodPorts(@RequestBody CustomerRateReqBean bean) {

	    CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

	    try {

	        commonUtilityResultBean.setCommonUtilityBean(
	                CustomerRateReqService.getPodPorts(
	                        bean.getService(),
	                        bean.getPol()
	                )
	        );

	        commonUtilityResultBean.setSuccess(true);

	    } catch (Exception e) {

	        e.printStackTrace();
	        commonUtilityResultBean.setSuccess(false);

	    }

	    return commonUtilityResultBean;
	}
	
	@RequestMapping("/checkDuplicateCRR")
	public @ResponseBody QuotationResultBean checkDuplicateCRR(@RequestBody QuotationBean quotationBean) throws CustomException {
	    return CustomerRateReqService.checkDuplicateCRR(quotationBean);
	}
	
}
