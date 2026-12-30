package com.feedertech.salesmktg.stackusage;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/stackUsage")
public class StackUsageController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(StackUsageController.class);

	@Autowired
	StackUsageService objStackUsageService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody StackUsageResultBean viewData(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

		try {
			stackCostResultBean.setlStackUsageBean(objStackUsageService.viewData(limit, offset));
			stackCostResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;
	}
	
	@RequestMapping("/search")
	public @ResponseBody StackUsageResultBean search(@RequestBody StackUsageBean bean) {
		StackUsageResultBean rbean = new StackUsageResultBean();
		 
		try {
			rbean.setlStackUsageBean(objStackUsageService.search(bean));
			rbean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setMessage("Unable to save" + e.getMessage());
			rbean.setSuccess(false);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3495", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rbean;
	}

	@RequestMapping("/add")
	public @ResponseBody StackUsageResultBean save(@RequestBody StackUsageBean bean) {
		StackUsageResultBean rbean = new StackUsageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			rbean.setSuccess(objStackUsageService.save(bean, userId));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setMessage("Unable to save" + e.getMessage());
			rbean.setSuccess(false);
		}

		return rbean;
	}

	@RequestMapping("/update")
	public @ResponseBody StackUsageResultBean update(@RequestBody StackUsageBean bean) {
		StackUsageResultBean rbean = new StackUsageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			rbean.setSuccess(objStackUsageService.update(bean, userId));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setMessage("Unable to save" + e.getMessage());
			rbean.setSuccess(false);
		}

		return rbean;
	}

	@RequestMapping(value = "/getCustomerList")
	public @ResponseBody StackUsageResultBean getcustomerList() throws CustomException {
		StackUsageResultBean objStackUsageResultBean = null;
		try {
			objStackUsageResultBean = new StackUsageResultBean();
			objStackUsageResultBean.setLcustomerlist(objStackUsageService.getcustomerList());
			objStackUsageResultBean.setSuccess(true);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objStackUsageResultBean;

	}

	// delete
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestParam String stackUsageId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objStackUsageService.delete(stackUsageId);
		return isDeleted;
	}

	@RequestMapping(value = "/editStackUsage")
	public @ResponseBody StackUsageBean editStackUsage(@RequestBody String stackUsageId) throws Exception {
		try {

			return objStackUsageService.editStackUsage(stackUsageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping("/getContainerDetails")
	public @ResponseBody StackUsageResultBean getStackData(@RequestBody String stackusageid) {

		StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

		try {
			stackCostResultBean.setlStackUsageBean(objStackUsageService.getStackData(stackusageid));
			stackCostResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;

	}
	
	
	@RequestMapping("/getContainerDetailsdelete")
	public @ResponseBody StackUsageResultBean getContainerDetailsdelete(@RequestBody String stackusageid) {

		StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

		try {
			stackCostResultBean.setlStackUsageBean(objStackUsageService.getContainerDetailsdelete(stackusageid));
			stackCostResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;

	}
	

	@RequestMapping("/editCurrvoyage")
	public @ResponseBody StackUsageResultBean editCurrvoyage(@RequestBody String stackusageid) {

		StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

		try {
			stackCostResultBean.setlStackUsageBean(objStackUsageService.editCurrvoyage(stackusageid));
			stackCostResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;

	}
	
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody boolean excellexport(@RequestBody StackUsageBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean result=false;
		try {
			objStackUsageService.excellexport(objWholeData, ConfigurationProps.exportFilesPath);
			result=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/stackvsinvoiceexcel", method = RequestMethod.POST)
	public @ResponseBody boolean stackvsinvoiceexcel(@RequestBody StackUsageBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean result=false;
		try {
			objStackUsageService.stackvsinvoiceexcel(objWholeData, ConfigurationProps.exportFilesPath);
			result=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/closestack", method = RequestMethod.POST)
	public @ResponseBody StackUsageResultBean closestack(@RequestBody StackUsageResultBean bean) throws CustomException {
		StackUsageResultBean rbean=new StackUsageResultBean();
		try {
			rbean.setSuccess(objStackUsageService.closestack(bean.getlStackUsageBean()));
		 
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	
	@RequestMapping(value = "/updateCurrDetails", method = RequestMethod.POST)
	public @ResponseBody StackUsageResultBean updateCurrDetails(@RequestBody StackUsageResultBean bean) throws CustomException {
		StackUsageResultBean rbean=new StackUsageResultBean();
		try {
			rbean.setSuccess(objStackUsageService.updateCurrDetails(bean.getlStackUsageBean()));
		 
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	@RequestMapping(value = "/updateconLoad", method = RequestMethod.POST)
	public @ResponseBody StackUsageResultBean updateconLoad(@RequestBody StackUsageBean bean) throws CustomException {
		StackUsageResultBean rbean=new StackUsageResultBean();
		try {
			rbean.setSuccess(objStackUsageService.updateconLoad(bean));
		 
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	@RequestMapping(value = "/approveDetails", method = RequestMethod.POST)
	public @ResponseBody StackUsageResultBean approveDetails(@RequestBody StackUsageResultBean bean) throws CustomException {
		StackUsageResultBean rbean=new StackUsageResultBean();
		try {
			rbean.setSuccess(objStackUsageService.approveDetails(bean.getlStackUsageBean()));
		 
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	@RequestMapping(value = "/reverseapproveDetails", method = RequestMethod.POST)
	public @ResponseBody StackUsageResultBean reverseapproveDetails(@RequestBody StackUsageResultBean bean) throws CustomException {
		StackUsageResultBean rbean=new StackUsageResultBean();
		try {
			rbean.setSuccess(objStackUsageService.reverseapproveDetails(bean.getlStackUsageBean()));
		 
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	
	// excel
		@RequestMapping(value = "/generateExcel", method = RequestMethod.GET)
		public @ResponseBody StackUsageResultBean exportExcel(@RequestParam ("stackUsageId") String objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			StackUsageResultBean reportBuilderResultBean = new StackUsageResultBean();
			try {
				objStackUsageService.excelcontainerdetail(objWholeData, ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}
		
		//upload
		@RequestMapping("/uploadfile")
		public @ResponseBody StackUsageResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("stackid") String objWholeData, HttpServletRequest request) throws CustomException {

			StackUsageResultBean objQuotationResultBean = new StackUsageResultBean();
			try {
				if (!file.isEmpty()) {
					String fileName = file.getOriginalFilename();
					if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

						String msg = objStackUsageService.uploadFile(file,objWholeData);
						if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
							objQuotationResultBean.setSuccess(true);
							objQuotationResultBean.setMessage(msg);
						} else {
							
							if(msg != null){
								objQuotationResultBean.setSuccess(false);
								objQuotationResultBean.setMessage(msg);
							}else{
								objQuotationResultBean.setSuccess(false);
								objQuotationResultBean.setMessage("Please try again");
							}
							
						}

					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage("Not a valid file format");
						System.out.println("Not a valid file format");
					}

				} else {
					objQuotationResultBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objQuotationResultBean;
		}
		
		
		@RequestMapping("/uploadlistfile")
		public @ResponseBody StackUsageResultBean uploadlistfile(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws CustomException {

			StackUsageResultBean objQuotationResultBean = new StackUsageResultBean();
			try {
				if (!file.isEmpty()) {
					String fileName = file.getOriginalFilename();
					if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

						String msg = objStackUsageService.uploadlistfile(file);
						if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
							objQuotationResultBean.setSuccess(true);
							objQuotationResultBean.setMessage(msg);
						} else {
							
							if(msg != null){
								objQuotationResultBean.setSuccess(false);
								objQuotationResultBean.setMessage(msg);
							}else{
								objQuotationResultBean.setSuccess(false);
								objQuotationResultBean.setMessage("Please try again");
							}
							
						}

					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage("Not a valid file format");
						System.out.println("Not a valid file format");
					}

				} else {
					objQuotationResultBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objQuotationResultBean;
		}

		@RequestMapping("/stackusagereverse")
		public @ResponseBody StackUsageResultBean sendMail(@RequestParam("stackusageId") String stackusage,@RequestParam("reason") String reason) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

			try {
				stackCostResultBean.setMessage(objStackUsageService.sendMail(stackusage,reason));
				stackCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}

			return stackCostResultBean;
		}
		
		
		@RequestMapping("/bulkDelete")
		public @ResponseBody boolean bulkDelete(@RequestBody StackUsageResultBean rbean) throws Exception {
			boolean isDeleted = false;
			try{
		
			 List<StackUsageBean> list=rbean.getlStackUsageBean();
			 for(StackUsageBean bean:list){
				 isDeleted = objStackUsageService.delete(bean.getStackUsageId());
			 }
			 isDeleted = true;
			}catch(Exception e){
				 isDeleted = false;
			}
			return isDeleted;
		}
		

		@RequestMapping("/getApprovalContDetails")
		public @ResponseBody StackUsageResultBean getApprovalStackData(@RequestBody String stackusageid) {

			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();

			try {
				stackCostResultBean.setlStackUsageBean(objStackUsageService.getApprovalStackData(stackusageid));
				stackCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}

			return stackCostResultBean;

		}
		
		@Transactional
		@RequestMapping("/autoapproval")
		public @ResponseBody StackUsageResultBean autoapproval() {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.autoapproval();
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		//TGX start//
		
		@RequestMapping("/tgxdiscr")
		public @ResponseBody StackUsageResultBean tgxdiscr() {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.tgxdiscr();
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		//TGX end//
		
		//TASS start//
		
		@RequestMapping("/tassdiscr")
		public @ResponseBody StackUsageResultBean tassdiscr() {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.tassdiscr();
		 		} catch (Exception e) {
			//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
				
		//TASS end//
		
		@RequestMapping("/getCorrectionTDLList")
		public @ResponseBody StackUsageResultBean getCATDLList(@RequestBody String stackusageid) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean.setStackUsageHdr(objStackUsageService.getCATDLHDR(stackusageid));
				stackCostResultBean.setTdlCaList(objStackUsageService.getCATDLList(stackusageid));
				stackCostResultBean.setSuccess(true);
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		@RequestMapping("/stckCorrectionRequest")
		public @ResponseBody StackUsageResultBean stckCorrectionRequest(@RequestBody StackUsageResultBean rsltBean) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.stckCorrectionRequest(rsltBean);
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		@RequestMapping("/viewStCorrectionApprove")
		public @ResponseBody StackUsageResultBean viewStCorrectionApprove(@RequestBody String stackusageid) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.viewStCorrectionApprove(stackusageid);
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		@RequestMapping("/stckCorrectionApprove")
		public @ResponseBody StackUsageResultBean stckCorrectionApprove(@RequestBody StackUsageResultBean rsltBean) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.stckCorrectionApprove(rsltBean);
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		@RequestMapping("/stckCorrectionReject")
		public @ResponseBody StackUsageResultBean stckCorrectionReject(@RequestBody StackUsageResultBean rsltBean) {
			StackUsageResultBean stackCostResultBean = new StackUsageResultBean();
			try {
				stackCostResultBean = objStackUsageService.stckCorrectionReject(rsltBean);
 			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return stackCostResultBean;
		}
		
		@RequestMapping(value = "/deleteContainerPopUp" )
		public @ResponseBody StackUsageResultBean deleteContainerInStackUsage(@RequestBody List<StackUsageBean> list)  {
			StackUsageResultBean rbean = new StackUsageResultBean();
			try {
				rbean = objStackUsageService.deleteContainerInStackUsage(list );
	 		} catch (Exception e) {
				e.printStackTrace();
			}
			return rbean;
		}
		
		@RequestMapping("/getRefList")
		public @ResponseBody List<StackUsageBean> getPortNameList() throws CustomException {
			List<StackUsageBean> lPortNameList = new ArrayList<>();
			try {
				lPortNameList = objStackUsageService.getPortNameList();
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return lPortNameList;
		}
}
