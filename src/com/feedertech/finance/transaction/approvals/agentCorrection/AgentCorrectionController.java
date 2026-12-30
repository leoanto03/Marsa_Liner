	package com.feedertech.finance.transaction.approvals.agentCorrection;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterResultBean;

@RestController
@RequestMapping(value = "app/agent")
public class AgentCorrectionController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(AgentCorrectionController.class);

	@Value("${export.files.absolutePath}")
	private String local;

	@Autowired
	private AgentCorrectionService agentCorrectionService;
	
	@Autowired
	private CommonUtilityService commonUtilityService;

	@RequestMapping("/getlist")
	public AgentCorrectionResultBean getSoaCustomerList() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		//test
		objSoaCustomerResultBean.setSoaCustomerList(agentCorrectionService.getList());
		objSoaCustomerResultBean.setUserId(userDetails.getEmail());
		objSoaCustomerResultBean.setEmpId(userDetails.getUserId());
		objSoaCustomerResultBean.setUserAgent(isAgent);
		objSoaCustomerResultBean.setSuccess(true);
		return objSoaCustomerResultBean;
	}
	
	@RequestMapping(value = "/save")
	public @ResponseBody AgentCorrectionResultBean save(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			agentCorrectionResultBean = agentCorrectionService.save(agentCorrectionBean,request);
		//	agentCorrectionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	@RequestMapping(value = "/searchFilter")
	public @ResponseBody AgentCorrectionResultBean searchFilter(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		List<AgentCorrectionBean> bean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			bean = agentCorrectionService.getList1(agentCorrectionBean);
			agentCorrectionResultBean.setSoaCustomerList(bean);
			agentCorrectionResultBean.setUserId(userDetails.getEmail());
			agentCorrectionResultBean.setEmpId(userDetails.getUserId());
			agentCorrectionResultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody AgentCorrectionResultBean saveuploadfile(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean objQuotationResultBean= new AgentCorrectionResultBean();
		AgentCorrectionResultBean forfile= new AgentCorrectionResultBean();
		try {
			
			// CHECKING MISSING FILE LEVEL 2
			if(file == null || file.length == 0) {
				throw new FileNotFoundException();
			}
			
			// --------------------------------
			
			String quote = null, filename = "";
		/*	if(agentCorrectionId.contains(",")){
				String[] quotearray = agentCorrectionId.split(",");
				quote = quotearray[0];
			}else{
				 quote = agentCorrectionId;
			}*/
//			 objQuotationResultBean = agentCorrectionService.getmax();
			 
//			 quote=Integer.toString(objQuotationResultBean.getAgentCorrectionId());
			 objQuotationResultBean.setAgentCorrectionId(Integer.parseInt(agentCorrectionId));
		     quote = agentCorrectionId;
			 
			 List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			// ADDED BY SUNDAR FOR PREVIOUS DUPLICATION REMOVED (Attachment Download Error)

			//agentCorrectionService.claimFilesDeleteExists(objQuotationResultBean.getAgentCorrectionId());

			// END
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
			
//		      String fileName = local + "/" + quote +"/"+FileNameUtil.sanitize(jam.getOriginalFilename());
				
			filename = FileNameUtil.sanitize(jam.getOriginalFilename()).trim().replaceAll("[#@&;$:'\"\\(\\)]", "_");
				
			String fileName = local + "/" + quote +"/"+ filename;
			
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
		
			File convFile = new File(fileName);

			FileOutputStream fos = new FileOutputStream(convFile);
			
			check.add(filename);
			
			fos.write(jam.getBytes());
			fos.close();
			
			}
			
			forfile = agentCorrectionService.insertFilescorrection(agentCorrectionId,check,filepath);
			objQuotationResultBean.setFilePath(filepath);
			objQuotationResultBean.setSuccess(forfile.isSuccess());
			

		} catch (Exception e) {
			agentCorrectionService.deleteClaim(agentCorrectionId);
			objQuotationResultBean.setSuccess(false);
			objQuotationResultBean.setMessage("Error while uploading Files! Cannot save claim");
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	
	
	@RequestMapping(value = "/sendMailAgent")
	public @ResponseBody AgentCorrectionResultBean sendMail(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			agentCorrectionResultBean = agentCorrectionService.sendMail(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	
	@RequestMapping(value = "/sendMailAgentl1")
	public @ResponseBody AgentCorrectionResultBean sendMaill1(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			agentCorrectionResultBean = agentCorrectionService.sendMaill1(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	@RequestMapping(value = "/sendMailAgentl2")
	public @ResponseBody AgentCorrectionResultBean sendMaill2(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			agentCorrectionResultBean = agentCorrectionService.sendMaill2(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	
	@RequestMapping(value = "/view")
	public @ResponseBody AgentCorrectionResultBean view(@RequestBody Integer agentCorrectionId) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {

			agentCorrectionResultBean = agentCorrectionService.view(agentCorrectionId);
			agentCorrectionResultBean.setSuccess(true);
			agentCorrectionResultBean.setUserId(userDetails.getUserId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	
	
	

	@RequestMapping(value = "/approveLevel1")
	public ModelAndView  approveLevel1(@RequestParam ("id") Integer agentCorrectionId,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.approveLevel1(agentCorrectionId,request);
			agentCorrectionResultBean.setSuccess(true);
			
			if(agentCorrectionResultBean.getErrorMessage() == null){
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			else{
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/rejectLevel1")
	public ModelAndView rejectLevel1(@RequestParam ("id") Integer agentCorrectionId,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.rejectLevel1(agentCorrectionId,request);
			agentCorrectionResultBean.setSuccess(true);
			
			
			if(agentCorrectionResultBean.getErrorMessage() == null){

				
			obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
			obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			else{
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	
	@RequestMapping(value = "/approveLevel2")
	public ModelAndView  approveLevel2(@RequestParam ("id") Integer agentCorrectionId,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.approveLevel2(agentCorrectionId,request);
			agentCorrectionResultBean.setSuccess(true);
			
			if(agentCorrectionResultBean.getErrorMessage() == null){

			obj = new ModelAndView("finance/approvals/aggentCorrectionApprove");
			obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			
			}
			else{
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/rejectLevel2")
	public ModelAndView rejectLevel2(@RequestParam ("id") Integer agentCorrectionId,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.rejectLevel2(agentCorrectionId,request);
			agentCorrectionResultBean.setSuccess(true);
			
			
			if(agentCorrectionResultBean.getErrorMessage() == null){

				obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
				
				}
				else{
					obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
					obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
				}
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/getApproverName")
	public AgentCorrectionResultBean getApproverName(@RequestParam ("agentCorrectionId") Integer agentCorrectionId) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.getApproverName(agentCorrectionId);
			agentCorrectionResultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean update(@RequestBody AgentCorrectionBean objChequeDepositCollectionBean) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = agentCorrectionService.update(objChequeDepositCollectionBean);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	
	@RequestMapping(value = "/updatelevel1", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean updatelevel1(@RequestBody AgentCorrectionBean objChequeDepositCollectionBean) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = agentCorrectionService.updatelevel1(objChequeDepositCollectionBean);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	
	@RequestMapping(value = "/updatelevel2", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean updatelevel2(@RequestBody AgentCorrectionBean objChequeDepositCollectionBean) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = agentCorrectionService.updatelevel2(objChequeDepositCollectionBean);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	
	@RequestMapping("/getCompanyList")
	public List<SelectivityBean> getCompanyList() throws Exception {

		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = agentCorrectionService.getCompanyList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCompanyList;
	}
	
	@RequestMapping("/getSupplierCur")
	public @ResponseBody List<PurchaseInvoiceListBean> getSupplierCur(@RequestBody String supplierCode) throws CustomException {
		List<PurchaseInvoiceListBean> supplierCur = new ArrayList<>();
		try {
			supplierCur = agentCorrectionService.getSupplierCur(supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return supplierCur;
	}
	
	/*@RequestMapping(value = "/getPort")
	public @ResponseBody List<AgentCorrectionBean> getPort(@RequestParam String voyageCode,@RequestParam String supplierCode) {
		List<AgentCorrectionBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.getPort(supplierCode,voyageCode);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}*/
	
	
	@RequestMapping(value = "/getPort")
	public @ResponseBody List<AgentCorrectionBean> getPort() {
		List<AgentCorrectionBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.getPort();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	
	@RequestMapping("/getAccountList")
	public @ResponseBody List<SelectivityBean> getPurchaseInvoiceAccountListDrpDwn() throws CustomException {
		List<SelectivityBean> acctLst = new ArrayList<>();
		try {
			acctLst = agentCorrectionService.getAccountListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}
	
	@RequestMapping("/getSubAccountList")
	public @ResponseBody List<SelectivityBean> getSubAccountListDrpDwn() throws CustomException {
		List<SelectivityBean> acctLst = new ArrayList<>();
		try {
			acctLst = agentCorrectionService.getSubAccountListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	
	@RequestMapping(value = "/departmentList")
	public @ResponseBody List<SelectivityBean> departmentList() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.departmentList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	
	
	@RequestMapping(value = "/departmentList1")
	public @ResponseBody List<SelectivityBean> departmentList1() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.departmentList1();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	
	@RequestMapping(value="/getEmpDtl") 
	  public @ResponseBody List<SelectivityBean> getEmpDtl(@RequestParam String empId,@RequestParam String department) {
			List<SelectivityBean> lgetEmpDtlList = new ArrayList<>();
		  try { 
			  lgetEmpDtlList = agentCorrectionService.getEmpDtl(empId,department);

		  }catch (Exception e) { 
			  e.printStackTrace(); 
			  } 
		  return lgetEmpDtlList;
	  }
	
	@RequestMapping("/userlist")
	public @ResponseBody UserMasterResultBean userCompModList(@RequestParam String department,@RequestParam String claimId) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		System.out.println("department=>"+department);
		objUserMasterResultBean.setlUserMasterBean(agentCorrectionService.getUserList(department,claimId));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}
	
	@RequestMapping("/userlist1")
	public @ResponseBody UserMasterResultBean userCompModList1(@RequestParam String department) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		System.out.println("department=>"+department);
		objUserMasterResultBean.setlUserMasterBean(agentCorrectionService.getUserList1(department));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}
	
	@RequestMapping(value = "/getUserDetail", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean getUserDetail(@RequestParam String mail) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		//boolean isSuccess = false;
		try {
			System.out.println(mail);
			objSoaCustomerResultBean = agentCorrectionService.getUserDetail(mail);
			//objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	
	
	@RequestMapping(value = "/getUserDetaill", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean getUserDetaill(@RequestParam String mail,@RequestParam String level) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		//boolean isSuccess = false;
		try {
			System.out.println(mail);
			objSoaCustomerResultBean = agentCorrectionService.getUserDetaill(mail,level);
			//objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	
	
	@RequestMapping("/mailList")
	public @ResponseBody List getMailList(@RequestParam("department") String department) throws CustomException {
		List mailList = new ArrayList();

		try {
			mailList = agentCorrectionService.getMailList(department);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return mailList;
	}
	
	
	
	
	
	@RequestMapping(value = "/agentList")
	public @ResponseBody List<SelectivityBean> agentList() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.agentList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	
	@RequestMapping(value = "/agentList1")
	public @ResponseBody List<SelectivityBean> agentList1() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = agentCorrectionService.agentList1();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	
	
	@RequestMapping(value = "/updateAC", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean updateAC(@RequestBody AgentCorrectionBean objChequeDepositCollectionBean) {
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			objSoaCustomerResultBean = agentCorrectionService.updateAC(objChequeDepositCollectionBean);
			//objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	@RequestMapping(value = "/approveLevelManual")
	public AgentCorrectionResultBean  approveLevel1(@RequestBody AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		ModelAndView obj = null;

		try {

		
			
			//If the first level and department head same
			
			String toMail = agentCorrectionBean.getApprovedBy();
			
			String deptHeadIEmail = agentCorrectionService.getDepMailId(agentCorrectionBean.getDepartment()); 
			
			
			String[] depMail = deptHeadIEmail.split(",");
			boolean flag2Level = false;
			
			
			

			
			for(String mailId : depMail){
				
				if(mailId.trim().equalsIgnoreCase(toMail.trim())){
					flag2Level =true;
				}
			}
			
			if(flag2Level){
				
				agentCorrectionResultBean = agentCorrectionService.approveLevel2(agentCorrectionBean,request);
				agentCorrectionResultBean.setSuccess(true);

			}else{
				
				agentCorrectionResultBean = agentCorrectionService.approveLevelManual(agentCorrectionBean,request);

			}
			
			
			
			/*if(agentCorrectionResultBean.getErrorMessage() == null){
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			else{
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}*/

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevelManual")
	public AgentCorrectionResultBean rejectLevel1(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.rejectLevelManual(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
			
			
			/*if(agentCorrectionResultBean.getErrorMessage() == null){

				
			obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
			obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			else{
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}*/
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	
	}
	
	@RequestMapping(value = "/approveLevelManual2")
	public AgentCorrectionResultBean  approveLevel2(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		//ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.approveLevel2(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
			
			/*if(agentCorrectionResultBean.getErrorMessage() == null){

			obj = new ModelAndView("finance/approvals/aggentCorrectionApprove");
			obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			
			}
			else{
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
*/

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevelManual2")
	public AgentCorrectionResultBean rejectLevel2(@RequestBody AgentCorrectionBean agentCorrectionBean,HttpServletRequest request){
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			agentCorrectionResultBean = agentCorrectionService.rejectLevel2(agentCorrectionBean,request);
			agentCorrectionResultBean.setSuccess(true);
			
			
		/*	if(agentCorrectionResultBean.getErrorMessage() == null){

				obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
				
				}
				else{
					obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
					obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
				}
			
			*/

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	
	}
	
	@RequestMapping("/updateuploadfile" )
	public @ResponseBody AgentCorrectionResultBean updateuploadfile(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId,@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean resultBean= new AgentCorrectionResultBean();
		try {
			
			String quote = null, filename = "";
			if(agentCorrectionId.contains(",")){
				String[] quotearray = agentCorrectionId.split(",");
				quote = quotearray[0];
			}else{
				 quote = agentCorrectionId;
			}
			
			
			List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
				
				filename = jam.getOriginalFilename().trim().replaceAll("[#@&;$:'\"\\(\\)]", "_");
				
				String fileName = local + "/" + quote +"/"+ filename;
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();
			
				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);
				
				check.add(filename);
				
				fos.write(jam.getBytes());
				fos.close();
				
				
			}
			
			
			agentCorrectionService.updateFiles(agentCorrectionId, check, filepath, filepaths);
			resultBean.setSuccess(true);

		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/updateuploadfilel1" )
	public @ResponseBody AgentCorrectionResultBean updateuploadfilel1(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId,@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean resultBean= new AgentCorrectionResultBean();
		try {
			
			String quote = null, filename = "";
			if(agentCorrectionId.contains(",")){
				String[] quotearray = agentCorrectionId.split(",");
				quote = quotearray[0];
			}else{
				 quote = agentCorrectionId;
			}
			
			
			List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
				
				filename = jam.getOriginalFilename().trim().replaceAll("[#@&;$:'\"\\(\\)]", "_");
				
				String fileName = local + "/" + quote +"/"+ filename;
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();
			
				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);
				
				check.add(filename);
				
				fos.write(jam.getBytes());
				fos.close();
				
				
			}
			
			
			agentCorrectionService.updateFilesl1(agentCorrectionId, check, filepath, filepaths);
			resultBean.setSuccess(true);

		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/updateuploadfilel2" )
	public @ResponseBody AgentCorrectionResultBean updateuploadfilel2(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId,@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean resultBean= new AgentCorrectionResultBean();
		try {
			
			String quote = null, filename = "";
			if(agentCorrectionId.contains(",")){
				String[] quotearray = agentCorrectionId.split(",");
				quote = quotearray[0];
			}else{
				 quote = agentCorrectionId;
			}
			
			
			List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
				
				filename = jam.getOriginalFilename().trim().replaceAll("[#@&;$:'\"\\(\\)]", "_");
				
				String fileName = local + "/" + quote +"/"+ filename;
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();
			
				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);
				
				check.add(filename);
				
				fos.write(jam.getBytes());
				fos.close();
				
				
			}
			
			
			agentCorrectionService.updateFilesl2(agentCorrectionId, check, filepath, filepaths);
			resultBean.setSuccess(true);

		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean getExcelReportExportList(
			@RequestBody AgentCorrectionBean objAgentCorrectionBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		AgentCorrectionResultBean objAgentCorrectionResultBean = new AgentCorrectionResultBean();
		List<AgentCorrectionBean> bean = new ArrayList<>();
		try {
	//		System.out.println("List Of  fee excel");
			bean = agentCorrectionService.getList1(objAgentCorrectionBean);
			agentCorrectionService.excellExport(objAgentCorrectionResultBean, objAgentCorrectionBean,ConfigurationProps.exportFilesPath) ;

			objAgentCorrectionResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		}
		return objAgentCorrectionResultBean;
	}
	
	@RequestMapping(value = "/getAgentList")
	public @ResponseBody List<SelectivityBean> getAgentList(@RequestParam String companyCode) {
		List<SelectivityBean> lgetAgentList = new ArrayList<>();
		try {
			lgetAgentList = agentCorrectionService.getAgentList(companyCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lgetAgentList;
	}
	
	@RequestMapping("/getFinanceUserList")
	public @ResponseBody List<AgentCorrectionBean> getFinanceUserList() throws CustomException {
		List<AgentCorrectionBean> listVendormaster = new ArrayList<>();
		try {
			listVendormaster = agentCorrectionService.getFinanceUserList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return listVendormaster;
	}
	
	@RequestMapping(value = "/getVesselList")
	public @ResponseBody List<SelectivityBean> getVesselList(@RequestParam String companyCode) {
		List<SelectivityBean> lgetVesselList = new ArrayList<>();
		try {
			lgetVesselList = agentCorrectionService.getVesselList(companyCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lgetVesselList;
	}
	
	@RequestMapping("/searchText")
	public AgentCorrectionResultBean filterSearchText(@RequestParam("searchText") String searchText) throws Exception {
		
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		objSoaCustomerResultBean.setSoaCustomerList(agentCorrectionService.filterSearchText(searchText));
		objSoaCustomerResultBean.setSuccess(true);
		return objSoaCustomerResultBean;
	}
	
	@RequestMapping(value = "/saveWithFile")
	public @ResponseBody AgentCorrectionResultBean saveWithFile(@RequestPart("agentCorrectionBean") AgentCorrectionBean agentCorrectionBean,
	        @RequestPart(value = "file", required = false) MultipartFile[] files,
	        HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		try {
			
			if(files == null || files.length == 0) return agentCorrectionResultBean;

			agentCorrectionResultBean = agentCorrectionService.save(agentCorrectionBean,request);
			if(agentCorrectionResultBean.isSuccess() == false) {
				throw new Exception("Error while saving claims");
			}
			
			String folderPath = local + "/" + agentCorrectionResultBean.getAgentCorrectionId();
			List<String> fileNames = commonUtilityService.saveUploadFiles(files, folderPath, true);
			agentCorrectionService.insertFilescorrection(String.valueOf(agentCorrectionResultBean.getAgentCorrectionId()), fileNames, folderPath);
			
			
		} catch (Exception e) {
			agentCorrectionService.deleteClaim(String.valueOf(agentCorrectionResultBean.getAgentCorrectionId()));
			agentCorrectionResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	@RequestMapping(value = "/updateWithFile", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean updateWithFile(@RequestPart("agentCorrectionBean") AgentCorrectionBean agentCorrectionBean,
	        @RequestPart(value = "file", required = false) MultipartFile[] files,
	        HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = agentCorrectionService.update(agentCorrectionBean);
			agentCorrectionResultBean.setSuccess(isSuccess);
			
			String folderPath = local + "/" + agentCorrectionBean.getAgentCorrectionId();
			List<String> fileNames = commonUtilityService.saveUploadFiles(files, folderPath, true);
			agentCorrectionService.insertFilescorrection(String.valueOf(agentCorrectionBean.getAgentCorrectionId()), fileNames, folderPath);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}
	
	@RequestMapping(value = "/updateACWithFile", method = RequestMethod.POST)
	public @ResponseBody AgentCorrectionResultBean updateAC(@RequestPart("agentCorrectionBean") AgentCorrectionBean agentCorrectionBean,
	        @RequestPart(value = "file", required = false) MultipartFile[] files,
	        HttpServletRequest request) {
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		try {

			agentCorrectionResultBean = agentCorrectionService.updateAC(agentCorrectionBean);
			
			String folderPath = local + "/" + agentCorrectionBean.getAgentCorrectionId();
			List<String> fileNames = commonUtilityService.saveUploadFiles(files, folderPath, true);
			agentCorrectionService.insertFilescorrection(String.valueOf(agentCorrectionBean.getAgentCorrectionId()), fileNames, folderPath);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionResultBean;
	}


}
