package com.feedertech.commercial.bunkerRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping("bunkerRequest")
public class bunkerRequestController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(bunkerRequestController.class);
	@Autowired
	BunkerRequestService bunkerRequestService;

	@RequestMapping("list")
	public @ResponseBody BunkerRequestResultBean getBunkerRequestList() {
		BunkerRequestResultBean bunkerRequestBean = new BunkerRequestResultBean();
		try {
			bunkerRequestBean.setlBunkerRequest(bunkerRequestService.getBunkerRequestList());
			bunkerRequestBean.setSuccess(true);
		} catch (CustomException e) {

			e.printStackTrace();
		}

		return bunkerRequestBean;

	}
	

	@RequestMapping("confirmList")
	public @ResponseBody BunkerRequestResultBean getBunkerRequestConfirmList() {
		BunkerRequestResultBean bunkerRequestBean = new BunkerRequestResultBean();
		try {
			bunkerRequestBean.setlBunkerRequest(bunkerRequestService.getBunkerRequestConfirmList());
			bunkerRequestBean.setSuccess(true);
		} catch (CustomException e) {

			e.printStackTrace();
		}

		return bunkerRequestBean;

	}


	@RequestMapping("/getVessel")
	public @ResponseBody List getVessel() throws CustomException {
		List sVessel = new ArrayList();
		try {
			sVessel = bunkerRequestService.getVessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVessel;
	}

	@RequestMapping("/getFlag")
	public @ResponseBody BunkerRequestBean getFlag(@RequestBody String VesselId) throws CustomException {

		BunkerRequestBean requestbean = new BunkerRequestBean();

		String flagList = "";
		try {
			flagList = bunkerRequestService.getFlag(VesselId);
			requestbean.setVesselType(flagList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return requestbean;

	}

	@RequestMapping("/checkETDofPort")
	public @ResponseBody boolean checkETDofPort(@RequestParam("voyage") String voyage, @RequestParam("port") String port, @RequestParam("requiredDateFrom") String requiredDateFrom) throws CustomException {
		boolean flag = false;
		try {
			flag = bunkerRequestService.checkETDofPort(voyage, port, requiredDateFrom);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return flag;
	}

	/*
	 * @RequestMapping("/getvoyage") public @ResponseBody List getVoyage()
	 * throws CustomException {
	 * 
	 * List voyageList = new ArrayList<>(); try { voyageList =
	 * bunkerRequestService.getVoyage();
	 * 
	 * } catch (Exception e) { //LOGGER.error("Error", e); throw new
	 * CustomException(); }
	 * 
	 * return voyageList;
	 * 
	 * }
	 */

	@RequestMapping("/getport")
	public @ResponseBody BunkerRequestResultBean getPort() throws CustomException {
		// List sPort = new ArrayList();
		BunkerRequestResultBean objListBean = new BunkerRequestResultBean();

		try {
			objListBean = bunkerRequestService.getPortList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objListBean;

	}

	@RequestMapping("/add")
	public @ResponseBody BunkerRequestResultBean saveRequest(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request)
			throws CustomException {
		BunkerRequestResultBean objBunkerRequestResultBean = new BunkerRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();

		try {
			objBunkerRequestResultBean.setObjBunkerBean(bunkerRequestService.saveRequest(objRequestBean, userId, companyCode, request));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			//throw new CustomException();
		}

		return objBunkerRequestResultBean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody BunkerRequestResultBean getVesselList(@RequestParam("formCode") String fromCode) throws Exception {
		System.out.println("getVesselListgetVesselList");
		BunkerRequestResultBean objListBean = new BunkerRequestResultBean();

		try {
			objListBean = bunkerRequestService.getVesselList(fromCode);

			// objListBean.setVesselList(vesselList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println("objListBeanobjListBean" + objListBean);

		return objListBean;

	}

	@RequestMapping("/voyage")
	public @ResponseBody BunkerRequestResultBean getVoyageList(@RequestBody String vesselCode) throws Exception {
		System.out.println("getVoyageListgetVoyageListgetVoyageListgetVoyageList:::" + vesselCode);
		BunkerRequestResultBean objListBean = new BunkerRequestResultBean();
		try {
			objListBean = bunkerRequestService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objListBean;

	}

	@RequestMapping("/edit")
	public @ResponseBody BunkerRequestBean editdata(@RequestBody String requestid) throws Exception {
		System.out.println("ediiiiiiittttttttttttttt" + requestid);
		BunkerRequestBean bunkerRequestBean = new BunkerRequestBean();
		bunkerRequestBean = bunkerRequestService.editdata(requestid);
		System.out.println("bunkerRequestBeanResssssss" + bunkerRequestBean);
		return bunkerRequestBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateData(@RequestBody BunkerRequestBean objRequestBean) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		boolean isSucess = false;
		try {
			isSucess = bunkerRequestService.updateData(objRequestBean, userId, companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSucess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteData(@RequestParam("bunkerId") String requestid) throws Exception {
		System.out.println("ddd" + requestid);
		boolean isDeleted = false;
		try {
			isDeleted = bunkerRequestService.deleteData(requestid);
			System.out.println("isDeletedisDeletedisDeleted" + isDeleted);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;

	}

	@RequestMapping("/approve")
	public @ResponseBody boolean approveBunker(@RequestBody String requestId) throws Exception {
		boolean isApprove = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		try {

			isApprove = bunkerRequestService.approveBunker(requestId, userId, companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isApprove;
	}

	@RequestMapping("/unlock")
	public @ResponseBody boolean unlockBunker(@RequestBody String requestid) throws Exception {
		boolean isApprove = false;
		System.out.println("aproveeeee" + requestid);
		try {

			isApprove = bunkerRequestService.unlockBunker(requestid);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isApprove;
	}

	@RequestMapping("/generateExcelReport")
	public @ResponseBody BunkerRequestResultBean generateExcelReport(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			bunkerRequestService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("BunkerReport" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}

	@RequestMapping("/approveBunkerMail")
	public ModelAndView approveBunkerMail(@RequestParam("requestid") String requestid, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		ModelAndView obj = null;
		boolean flag = false;
		BunkerRequestBean requestbean = new BunkerRequestBean();
		try {
			String request_Id = bunkerRequestService.approveBunkerMail(requestid);
			requestbean.setRequestNo(request_Id);
			obj = new ModelAndView("commercial/bunkerRequest/BunkerRequestApprovalMail");
			requestbean = bunkerRequestService.editdata(request_Id);
			obj.addObject("bunkerrequestbeanList", requestbean);
			obj.addObject("FLAG", flag);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return obj;

	}
	
	@RequestMapping("/approveBunker")
	public @ResponseBody boolean approveBunkerRow(@RequestParam("bunkerId") String requestid) throws Exception {
		System.out.println("ddd" + requestid);
		boolean isApproved = false;
		try {
			isApproved = bunkerRequestService.approveBunkerRow(requestid);
			System.out.println("isApproved" + isApproved);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isApproved;

	}
	
	@RequestMapping("/generateBunkerDueReport")
	public @ResponseBody BunkerRequestResultBean generateBunkerDueReport(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
		 	String fileName = bunkerRequestService.generateBunkerDueReport(objRequestBean, ConfigurationProps.exportFilesPath);
			objresultBean.setFileName(fileName);
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}
	
	@RequestMapping("/generateBunkerDueReportNew")
	public @ResponseBody BunkerRequestResultBean generateBunkerDueReportNew(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
		 	String fileName = bunkerRequestService.generateBunkerDueReportNew(objRequestBean, ConfigurationProps.exportFilesPath);
			objresultBean.setFileName(fileName);
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}
	
	@RequestMapping("/sendBunekrDueMail")
	public @ResponseBody BunkerRequestResultBean sendBunekrDueMail(@RequestBody BunkerRequestBean objRequestBean) {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			objresultBean = bunkerRequestService.sendBunekrDueMail(objRequestBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objresultBean;
	}
	
	@RequestMapping("/generatePaidSuppliedReport")
	public @ResponseBody BunkerRequestResultBean generatePaidSuppliedReport(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
		 	String fileName = bunkerRequestService.generatePaidSuppliedReport(objRequestBean, ConfigurationProps.exportFilesPath);
			objresultBean.setFileName(fileName);
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}
	
	// Bunker ROB methods
	
	//save
	@RequestMapping("/saveBunkerROB")
	public @ResponseBody BunkerRequestResultBean saveBunkerROB(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request)
			throws CustomException {
		BunkerRequestResultBean objBunkerRequestResultBean = new BunkerRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();  
		try {
			objBunkerRequestResultBean.setObjBunkerBean(bunkerRequestService.saveBunkerROB(objRequestBean, userId, request));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBunkerRequestResultBean;
	}
	
	@RequestMapping("bunkerRobEntrylist")
	public @ResponseBody BunkerRequestResultBean getbunkerRobEntrylist() {
		BunkerRequestResultBean bunkerRequestBean = new BunkerRequestResultBean();
		try {
			bunkerRequestBean.setlBunkerRequest(bunkerRequestService.getbunkerRobEntrylist());
			bunkerRequestBean.setSuccess(true);
		} catch (Exception e) {

			e.printStackTrace();
		}

		return bunkerRequestBean;

	}
	
	@RequestMapping("/getLastPort")
	public @ResponseBody BunkerRequestResultBean getLastPort(@RequestParam("voyage") String voyage) throws Exception {
		BunkerRequestResultBean bunkerRequestBean = new BunkerRequestResultBean();
		try {
			bunkerRequestBean = bunkerRequestService.getLastPort(voyage);
			 

		} catch (Exception e) {
 			throw new CustomException();
		}

		return bunkerRequestBean;

	}
	
	@RequestMapping("/bunkerRObEdit")
	public @ResponseBody BunkerRequestBean bunkerRObEdit(@RequestBody String requestid) throws Exception {
 		BunkerRequestBean bunkerRequestBean = new BunkerRequestBean();
		bunkerRequestBean = bunkerRequestService.bunkerRObEdit(requestid);
 		return bunkerRequestBean;
	}
	
	//save
		@RequestMapping("/updateBunkerROB")
		public @ResponseBody BunkerRequestResultBean updateBunkerROB(@RequestBody BunkerRequestBean objRequestBean, HttpServletRequest request)
				throws CustomException {
			BunkerRequestResultBean objBunkerRequestResultBean = new BunkerRequestResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();  
			try {
				objBunkerRequestResultBean.setObjBunkerBean(bunkerRequestService.updateBunkerROB(objRequestBean, userId, request));
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objBunkerRequestResultBean;
		}
		
		@RequestMapping("/deleteBunkerRob")
		public @ResponseBody boolean deleteBunkerRob(@RequestBody String requestid) throws Exception {
				boolean isDeleted = false;
			try {
				isDeleted = bunkerRequestService.deleteBunkerRob(requestid);

			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return isDeleted;

		}
		
		@RequestMapping("/sendPriceEnquiry")
		public @ResponseBody boolean sendPriceEnquiry(@RequestBody BunkerRequestBean bean) throws Exception {
		    return bunkerRequestService.sendPriceEnquiry(bean);
		}

}
