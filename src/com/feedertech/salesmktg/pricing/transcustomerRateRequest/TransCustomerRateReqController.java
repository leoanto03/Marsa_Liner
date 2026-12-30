package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqResultBean;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelResultBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelService;

@Controller
@RequestMapping(value = "app/transCustrateReq")
public class TransCustomerRateReqController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransCustomerRateReqController.class);

	@Autowired
	private TransCustomerRateReqService transCustomerRateReqService;
	@Autowired
	private CustomerRateReqService customerRateReqService;
	 
	@Autowired
	TransQuotSelService transQuotService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody QuotationResultBean getCustomerRateReqList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		QuotationResultBean quotationResultBean = new QuotationResultBean();		
		try {
			quotationResultBean.setlQuotationBean(transCustomerRateReqService.getTransCRRList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3736", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}	
		return quotationResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody TransQuotSelResultBean save(@RequestBody TransQuotSelBean bean, HttpServletRequest req) {
		TransQuotSelResultBean quotationResultBean = new TransQuotSelResultBean();
		int count = 0;
		int custCount = 0;
		try {
			boolean payerLinkwithMLOCheck = false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companycode = userDetails.getCompanyCode();
			String alert = "";
			if (!companycode.equals("C0001")) {
				TransQuotSelResultBean rquotationResultBean = new TransQuotSelResultBean();
				rquotationResultBean = transCustomerRateReqService.checkDuplicatQuot(bean, 0);
				if (!rquotationResultBean.isSuccess()) {
					alert = rquotationResultBean.getMessage();
				}
			}

			// ArrayList chargesDetails = bean.getChargesDetails();
			// for (int j = 0; j < chargesDetails.size(); j++) {
			// String pol ="";
			// String fpod ="";
			// int k = j;
			// HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
			// ArrayList handsonData = (ArrayList)
			// objchargesDetails.get("handson");
			// pol = (String) objchargesDetails.get("pol");
			// fpod = (String) objchargesDetails.get("fpod");
			// payerLinkwithMLOCheck =
			// transQuotService.checkPayerLinkStatus(bean.getMlo(),bean.getPayerName(),
			// pol, fpod);
			// if (!payerLinkwithMLOCheck) {
			// break;
			// }
			// }
			//

			count = customerRateReqService.getcentralizedmlo(bean.getMlo());

			if (count != 0) {
				custCount = customerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}

			if (alert.isEmpty()) {

				quotationResultBean.setlTransQuotBean(transCustomerRateReqService.save(bean, 0));

				bean.setReqStatus("A");
				boolean result = transCustomerRateReqService.customerResponse(bean, req);
				if (!result) {
					transCustomerRateReqService.sendMail(bean.getQuotationNo(), req);
				}
				quotationResultBean.setSuccess(true);
				String html = quotationResultBean.getlTransQuotBean().get(0).getCompareRQ();
				if (html != null && !html.isEmpty()) {

					customerRateReqService.rateRequestMail(html);

				}
			} else {
				quotationResultBean.setSuccess(false);

				quotationResultBean.setMessage(alert);
			}

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save data " + e.getMessage());
		}

		return quotationResultBean;
	}
	
	@RequestMapping("/saveIso")
	public @ResponseBody TransQuotSelResultBean saveIso(@RequestBody TransQuotSelBean  bean, HttpServletRequest req) {
		TransQuotSelResultBean quotationResultBean = new TransQuotSelResultBean();
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 			String companycode=userDetails.getCompanyCode();
			String alert="";
			if(!companycode.equals("C0001")){
				TransQuotSelResultBean rquotationResultBean = new TransQuotSelResultBean();
				rquotationResultBean=transCustomerRateReqService.checkDuplicatQuot(bean,1);
				if(!rquotationResultBean.isSuccess()){
					alert=rquotationResultBean.getMessage();
				}
			}
			if(alert.isEmpty()){
			
			quotationResultBean.setlTransQuotBean(transCustomerRateReqService.save(bean,1));
			
			bean.setReqStatus("A");
			boolean result=transCustomerRateReqService.customerResponse(bean, req);
			if(!result){
				transCustomerRateReqService.sendMail(bean.getQuotationNo(),req);
			}
			quotationResultBean.setSuccess(true);
			String html= quotationResultBean.getlTransQuotBean().get(0).getCompareRQ();
			if(html!=null && !html.isEmpty()){
				
				customerRateReqService.rateRequestMail(html);
			
			}
			}else{
				quotationResultBean.setSuccess(false);
				quotationResultBean.setMessage(alert);
			}
			
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save data "+e.getMessage());
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody TransQuotSelResultBean update(@RequestBody TransQuotSelBean  bean, HttpServletRequest req) {
		TransQuotSelResultBean quotationResultBean = new TransQuotSelResultBean();
		int count = 0;
		int custCount = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 			String companycode=userDetails.getCompanyCode();
			String alert="";
			if(!companycode.equals("C0001")){
				TransQuotSelResultBean rquotationResultBean = new TransQuotSelResultBean();
				rquotationResultBean=transCustomerRateReqService.checkDuplicatQuot(bean,0);
				if(!rquotationResultBean.isSuccess()){
					alert=rquotationResultBean.getMessage();
				}
			}
			
			count = customerRateReqService.getcentralizedmlo(bean.getMlo());

			if (count != 0) {
				custCount = customerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			if(alert.isEmpty()){
			quotationResultBean.setlTransQuotBean(transCustomerRateReqService.update(bean,0));
		//	transCustomerRateReqService.sendMail(bean.getQuotationNo(),req);
			bean.setReqStatus("A");
			boolean result=transCustomerRateReqService.customerResponse(bean, req);
			if(!result){
				transCustomerRateReqService.sendMail(bean.getQuotationNo(),req);
			}
			String html= quotationResultBean.getlTransQuotBean().get(0).getCompareRQ();
			if(html!=null && !html.isEmpty()){
				
				customerRateReqService.rateRequestMail(html);
			
			}
			quotationResultBean.setSuccess(true);
		}else{
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage(alert);
		}
		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			quotationResultBean.setMessage("Unable to save data "+e.getMessage());
		}
		
		return quotationResultBean;
	}	
	
	
	@RequestMapping("/edit")
	public @ResponseBody TransQuotSelResultBean edit(@RequestBody String quotationNo) {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		
		try {
			transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.edit(quotationNo));			 
			transQuotSelResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return transQuotSelResultBean;
	}	
	
	@RequestMapping("/view")
	public @ResponseBody TransQuotSelResultBean view(@RequestBody String quotationNo) {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		
		try {
			transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.getSummary(quotationNo));			 
			transQuotSelResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return transQuotSelResultBean;
	}	
			
	@RequestMapping(value = "/acceptorreject", method = RequestMethod.GET)
	public ModelAndView updateCustomerResponse(@RequestParam("customerRate") String quotation, @RequestParam("customerStatus") String status, @RequestParam("portpairid") int portpairid,
			HttpServletRequest req) throws CustomException {
		ModelAndView obj = null;
		try {
			boolean istrade=false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    String userId = userDetails.getUserId();
		    String companycode = userDetails.getCompanyCode();
		    boolean isagent = userDetails.isAgent();
		    if(!companycode.equals("C0001")){
		    	List<String> tradeteam=customerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }else{
		    	List<String> tradeteam=customerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    	 
		    }
			
			
			if(istrade){	
			List<TransQuotSelBean> list = new ArrayList<>();
			list = transCustomerRateReqService.getSummary(quotation);
			TransQuotSelBean bean = list.get(0);
			bean.setReqStatus(status);
			bean.setQpp_id(portpairid);
			String alertmsg ="";
			//String alertmsg=	 transCustomerRateReqService.checkTranspayerinrateReq(bean.getQuotationNo());
			
			TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
			if(alertmsg.isEmpty()){
			
			if(portpairid ==0 ){
				transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.updateCustomerResponse(bean));
			}else{
				transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.updateCustomereachportpairResponse(bean));
			}
		
			transQuotSelResultBean.setSuccess(true);
			transCustomerRateReqService.customerResponse(bean, req);
			obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
			if (status.equals("A")) {
				transQuotSelResultBean.setMessage("Acceptance mail has been sent Successfully");
			} else {
				transQuotSelResultBean.setMessage("Rejection mail has been sent Successfully");
			}
			
			}else{
				transQuotSelResultBean.setMessage(alertmsg);
			}
			obj.addObject("mess", transQuotSelResultBean);
			}else{
				QuotationResultBean quotationResultBean = new QuotationResultBean();
				obj = new ModelAndView("salesmarketing/pricing/customerRateRequest/customerRateReqSuccPage");
				quotationResultBean.setMessage("Don't have rights to Approve/Reject the Customer Rate Request ");
				obj.addObject("mess", quotationResultBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return obj;
	}

	@RequestMapping(value = "/updateCustomerResponse", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean updateCustomerResponse(@RequestBody TransQuotSelBean  bean, HttpServletRequest req)
			throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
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
		    	List<String> tradeteam=customerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }else{
		    	List<String> tradeteam=customerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    	 
		    }
			
		    count = customerRateReqService.getcentralizedmlo(bean.getMlo());

			if (count != 0) {
				custCount = customerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			
		    if(istrade && alert.isEmpty()){	
		    	String alertmsg ="";
		    	
				//String alertmsg=	 transCustomerRateReqService.checkTranspayerinrateReq(bean.getQuotationNo());
				if(alertmsg.isEmpty()){
					// bean.setReqStatus("A");
			transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.updateCustomerResponse(bean));
			transQuotSelResultBean.setSuccess(true);
			transCustomerRateReqService.customerResponse(bean,  req);
				}else{
					transQuotSelResultBean.setSuccess(false);
					transQuotSelResultBean.setMessage(alertmsg);
				}
			}else{
				transQuotSelResultBean.setSuccess(false);
				if(!istrade) {
					transQuotSelResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
					}else {
						transQuotSelResultBean.setMessage(alert);
					}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody QuotationResultBean searchQuoation(@RequestBody QuotationBean quotationBean) throws CustomException {
		QuotationResultBean quotationResultBean = new QuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(transCustomerRateReqService.search(quotationBean));
			quotationResultBean.setSuccess(true);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping(value = "/sinports", method = RequestMethod.GET)
	public @ResponseBody CommonUtilityResultBean getSinPort() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(transCustomerRateReqService.getSinPort());
			commonUtilityResultBean.setSuccess(true);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;

	}
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String  quotation) throws CustomException {
		 
		boolean delete = false;
		try {
			 transCustomerRateReqService.deleteQuotation(quotation) ;
			 delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
			
		}
return delete;
	 

	}
 

	@RequestMapping(value = "/updateCustomereachportpairResponse", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean updateCustomereachportpairResponse(@RequestBody TransQuotSelBean  bean, HttpServletRequest req)
			throws CustomException {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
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
		    	List<String> tradeteam=customerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }else{
		    	List<String> tradeteam=customerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    	 
		    }
			
		    count = customerRateReqService.getcentralizedmlo(bean.getMlo());

			if (count != 0) {
				custCount = customerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			
		    if(istrade && alert.isEmpty()){	
		    	String alertmsg ="";
				//String alertmsg=	 transCustomerRateReqService.checkTranspayerinrateReq(bean.getQuotationNo());
				if(alertmsg.isEmpty()){
					bean.setReqStatus("A");
			transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.updateCustomereachportpairResponse(bean));
			transQuotSelResultBean.setSuccess(true);
			transCustomerRateReqService.customerResponse(bean, req);
			
				}else{
					transQuotSelResultBean.setSuccess(false);
					transQuotSelResultBean.setMessage(alertmsg);
				}
			}else{
				transQuotSelResultBean.setSuccess(false);
				if(!istrade) {
					transQuotSelResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
					}else {
						transQuotSelResultBean.setMessage(alert);
					}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transQuotSelResultBean;
	}
	
	@RequestMapping("/transThcCost")
	public @ResponseBody TransQuotSelResultBean transThcCost(HttpServletRequest req) {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		
		try {
			transQuotSelResultBean.setLdata(transCustomerRateReqService.getTSTHCCOST()); 
			transQuotSelResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return transQuotSelResultBean;
	}	
	
	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody QuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		
		QuotationResultBean quotationResultBean = new QuotationResultBean();
		try {
			quotationResultBean.setlQuotationBean(transCustomerRateReqService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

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
					 result =transCustomerRateReqService.sendBulkMail(bean.getQuotationNo(),semail, request);
				 }
				 rbean.setSuccess(true);
		 
	 }catch(Exception e){
		 e.printStackTrace();
		 rbean.setSuccess(false);
		 rbean.setMessage(e.getMessage());
	 }
	 return rbean;
 }
	
	@RequestMapping("/updateRemarks")
	public @ResponseBody QuotationResultBean checkPayerQuot(@RequestBody List<TransQuotSelBean> list) throws CustomException {
		QuotationResultBean bQuotationResultBean = new QuotationResultBean();
		try {
			transCustomerRateReqService.updateRemarks(list);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}
	
	@RequestMapping(value = "/updateAccept", method = RequestMethod.POST)
	@Transactional
	public @ResponseBody TransQuotSelResultBean updateWithAccept(@RequestBody TransQuotSelBean bean, HttpServletRequest req)   {
		TransQuotSelResultBean transQuotSelResultBean = new TransQuotSelResultBean();
		int count = 0;
		int custCount = 0;
		String alert = "";
		try { 
			boolean istrade=false;
			boolean payerLinkwithMLOCheck=false;

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    String userId = userDetails.getUserId();
		    String companycode = userDetails.getCompanyCode();
		    boolean isagent = userDetails.isAgent();
		    if(!companycode.equals("C0001")){
		    	List<String> tradeteam=customerRateReqService.getTradeTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    }else{
		    	List<String> tradeteam=customerRateReqService.getDubaiTeamData();
				for(int i=0;i<tradeteam.size(); i++){
					if(userId.equals(tradeteam.get(i))){
						istrade=true;
					}
				}
		    	 
		    }
		    
		    count = customerRateReqService.getcentralizedmlo(bean.getMlo());

			if (count != 0) {
				custCount = customerRateReqService.getcentralizedUser(userDetails.getUserId());

				if (custCount == 0) {
					alert = "Rights Not Available To Save Centralized Customer!";
				}
			}
			
			
		    if(istrade && alert.isEmpty()){	
			transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.update(bean,0));
			bean.setReqStatus("A");
			boolean result=transCustomerRateReqService.customerResponse(bean, req);
			
		
			if(!result){
				transCustomerRateReqService.sendMail(bean.getQuotationNo(),req);
			}
			String html= transQuotSelResultBean.getlTransQuotBean().get(0).getCompareRQ();
			if(html!=null && !html.isEmpty()){
				
				customerRateReqService.rateRequestMail(html);
			
			}
			
			String alertmsg ="";
		     // alertmsg= transCustomerRateReqService.checkTranspayerinrateReq(bean.getQuotationNo());
		     
//		     ArrayList chargesDetails = bean.getChargesDetails();
//				for (int j = 0; j < chargesDetails.size(); j++) {
//						String pol =""; 
//						String fpod =""; 
//						int k = j;
//						HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//						ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
//						pol = (String) objchargesDetails.get("pol");
//						fpod = (String) objchargesDetails.get("fpod");
//						payerLinkwithMLOCheck = transQuotService.checkPayerLinkStatus(bean.getMlo(),bean.getPayerName(), pol, fpod);
//						if (!payerLinkwithMLOCheck) {
//							break;
//						}
//				}
				
		//		if (alertmsg.isEmpty() && payerLinkwithMLOCheck == true) {
			
			if (alertmsg.isEmpty() ) {
					transQuotSelResultBean.setlTransQuotBean(transCustomerRateReqService.updateCustomerResponse(bean));
					transQuotSelResultBean.setSuccess(true);
					transCustomerRateReqService.customerResponse(bean, req);
					transQuotSelResultBean.getlTransQuotBean().get(0).setNewQuot(bean.getNewQuot());
				}
			
			else{
//					if(payerLinkwithMLOCheck==false){
//						alertmsg = alertmsg + "Payer is not Linked in Customer master for the port pair. ";
//							}
					transQuotSelResultBean.setSuccess(false);
					transQuotSelResultBean.setMessage(alertmsg);
				}
			}else{
				transQuotSelResultBean.setSuccess(false);
				if(!istrade) {
				transQuotSelResultBean.setMessage("Don't have rights to approve or reject the Customer Rate Request ");
				}else {
					transQuotSelResultBean.setMessage(alert);
				}
			}
			
		} catch (Exception e) {
			transQuotSelResultBean.setSuccess(false);
			transQuotSelResultBean.setMessage("Unable to save "+e.getMessage());
		}
		return transQuotSelResultBean;
	}

	@RequestMapping(value = "/selectQuoation", method = RequestMethod.POST)
	public @ResponseBody TransQuotSelResultBean selectQuoation(@RequestBody TransQuotSelBean quotationBean) throws CustomException {
		TransQuotSelResultBean quotationResultBean = new TransQuotSelResultBean();

		try {
			quotationResultBean.setlTransQuotBean(transCustomerRateReqService.selectQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
}
