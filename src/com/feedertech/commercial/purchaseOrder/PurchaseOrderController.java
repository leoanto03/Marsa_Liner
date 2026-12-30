package com.feedertech.commercial.purchaseOrder;

import com.feedertech.common.util.FileNameUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRequest.BunkerRequestResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "purchaseOrder")
public class PurchaseOrderController {

	@Autowired
	PurchaseOrderService objPurchaseOrderService;

	@RequestMapping(value = "/list")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/confirmList")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderconfirmList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderconfirmList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/voyageList")
	public @ResponseBody PurchaseOrderResultBean getVoyageList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setVoyageList(objPurchaseOrderService.getVoyageList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/getPhysicalSupplierList")
	public @ResponseBody PurchaseOrderResultBean getPhysicalSupplierList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPhysicalSupplierList(objPurchaseOrderService.getPhysicalSupplierList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrder(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrder(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/view")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderView(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderPrint(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody PurchaseOrderResultBean updatePurchaseOrder(@RequestBody PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderService.updatePurchaseOrder(purchaseOrderBean);
		// if (isUpdated) {
		// objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderList());
		objPurchaseOrderResultBean.setSuccess(true);
		// }
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/addPhysicalSupplier")
	public @ResponseBody PurchaseOrderResultBean addPhysicalSupplier(@RequestParam("newPhysicalSupplier") String physicalSupplier) throws CustomException {
		boolean isSuccess = false;
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		isSuccess = objPurchaseOrderService.addPhysicalSupplier(physicalSupplier);
		if (isSuccess)
			objPurchaseOrderResultBean.setSuccess(true);
		else
			objPurchaseOrderResultBean.setSuccess(false);

		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/verifyRemarks")
	// public @ResponseBody PurchaseOrderResultBean
	// verifyRemarks(@RequestParam("purchaseNo") String purchaseNo,
	// @RequestParam("verifyRemarks") String verifyRemarks) throws
	// CustomException {
	public @ResponseBody PurchaseOrderResultBean verifyRemarks(@RequestBody PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.verifyRemarks(purchaseOrderBean));
		objPurchaseOrderResultBean.setSuccess("PO Verified".equals(objPurchaseOrderResultBean.getPurchaseOrderBean().getMsg()));
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/cancelPO")
	public @ResponseBody PurchaseOrderResultBean cancelPO(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.cancelPO(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping("/print")
	public ModelAndView printPurchaseOrder(@RequestParam("purchaseOrderNo") String purchaseOrderNo) throws Exception {
		ModelAndView retObj = null;

		retObj = new ModelAndView("commercial/PurchaseOrder/printPurchaseOrder");

		PurchaseOrderBean purchaseOrderBean = new PurchaseOrderBean();

		purchaseOrderBean = objPurchaseOrderService.getPurchaseOrderPrint(purchaseOrderNo);

		retObj.addObject("puchaseOrder", purchaseOrderBean);

		return retObj;
	}

	// Purchase Order Surveyor

	@RequestMapping(value = "/surveyorlist")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderList1() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderList1());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/updatesurveyor", method = RequestMethod.POST)
	public @ResponseBody PurchaseOrderResultBean updatePurchaseOrder1(@RequestBody PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderService.updatePurchaseOrder1(purchaseOrderBean);
		// if (isUpdated) {
		// objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderList());
		objPurchaseOrderResultBean.setSuccess(true);
		// }
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/editsurveyor")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrder1(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrder1(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/verifyRemarkssurveyor")
	// public @ResponseBody PurchaseOrderResultBean
	// verifyRemarks(@RequestParam("purchaseNo") String purchaseNo,
	// @RequestParam("verifyRemarks") String verifyRemarks) throws
	// CustomException {
	public @ResponseBody PurchaseOrderResultBean verifyRemarksSurveyor(@RequestBody PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.verifyRemarksSurveyor(purchaseOrderBean));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/cancelPOsurevyor")
	public @ResponseBody PurchaseOrderResultBean cancelPOSurveyor(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.cancelPOSurveyor(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/confirmListsurveyor")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderSurveyorconfirmList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseSurveyorOrderconfirmList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/sendMail")
	public @ResponseBody PurchaseOrderResultBean sendMail(@RequestParam("purchaseOrderNo") String purchaseOrderNo) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.sendMail(purchaseOrderNo));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	// Purchase Order Lab Invoice Conf
	@RequestMapping(value = "/labInvConfPOlist")
	public @ResponseBody PurchaseOrderResultBean getPurchaseOrderLabInvConf() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getPurchaseOrderLabInvConf());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}
	
	@RequestMapping(value = "/verifyRemarksLabInvConfPO")
	public @ResponseBody PurchaseOrderResultBean verifyRemarksLabInvConfPO(@RequestBody PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.verifyRemarksLabInvConfPO(purchaseOrderBean));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}
	
	@RequestMapping(value = "/cancelLabInvConfPO")
	public @ResponseBody PurchaseOrderResultBean cancelLabInvConfPO(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.cancelLabInvConfPO(purchaseOrderId));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}
	
	@RequestMapping(value = "/labInvoiceConfirmListPO")
	public @ResponseBody PurchaseOrderResultBean getlabInvoiceConfirmListPO() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getlabInvoiceConfirmListPO());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}
	
	@RequestMapping(value = "/sendMailLabInvConfPO")
	public @ResponseBody PurchaseOrderResultBean sendMailLabInvConfPO(@RequestParam("purchaseOrderNo") String purchaseOrderNo) throws Exception {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.sendMailLabInvConfPO(purchaseOrderNo));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping("/generateExcelReport")
	public @ResponseBody BunkerRequestResultBean generateExcelReport(HttpServletRequest request, HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objPurchaseOrderService.generateExcelReport(ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("PurchaseOrderReport" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}
	
	@RequestMapping(value = "/sendMailPOFeedback")
	public @ResponseBody PurchaseOrderResultBean sendMailPOFeedback(HttpServletRequest request, HttpServletResponse response,@RequestParam("purchaseOrderNo") String purchaseOrderNo) throws Exception {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		try {
			objPurchaseOrderResultBean.setSuccess(objPurchaseOrderService.sentFeedbacktoMaster(request, response, purchaseOrderNo));
		}  catch (Exception e) {
			e.printStackTrace();
		}
		return objPurchaseOrderResultBean;
	}
	
	@RequestMapping(value = "/deleteandreSendMailFeedback")
	public @ResponseBody PurchaseOrderResultBean deleteandreSendMailFeedback(HttpServletRequest request, HttpServletResponse response,@RequestParam("purchaseOrderNo") String purchaseOrderNo) throws Exception {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		try {
			objPurchaseOrderResultBean.setSuccess(objPurchaseOrderService.deleteandreSendMailFeedback(request, response, purchaseOrderNo));
		}  catch (Exception e) {
			e.printStackTrace();
		}
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/viewPOFeedback")
	public @ResponseBody PurchaseOrderResultBean viewPOFeedback(@RequestBody String purchaseOrderId) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		try {
			objPurchaseOrderResultBean.setPurchaseOrderBean(objPurchaseOrderService.viewPOFeedback(purchaseOrderId));
			objPurchaseOrderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/supplierFeedbacklist")
	public @ResponseBody PurchaseOrderResultBean getsupplierFeedbackList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getsupplierFeedbackList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/supplierFeedbackconfirmList")
	public @ResponseBody PurchaseOrderResultBean getsupplierFeedbackConfirmList() throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setlPurchaseOrderBean(objPurchaseOrderService.getsupplierFeedbackConfirmList());
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/supplierMonthlyFeedbacklist")
	public @ResponseBody PurchaseOrderResultBean getsupplierMonthlyFeedbackList(@RequestParam("yearID") String yearID, @RequestParam("port") String portCode) throws CustomException {
		PurchaseOrderResultBean objPurchaseOrderResultBean = new PurchaseOrderResultBean();
		objPurchaseOrderResultBean.setSupplierMonthlyFeedback(objPurchaseOrderService.getsupplierMonthlyFeedbackList(yearID, portCode));
		objPurchaseOrderResultBean.setSuccess(true);
		return objPurchaseOrderResultBean;
	}

	@RequestMapping(value = "/viewOrDownloadFile", method = RequestMethod.GET)
	public void viewOrDownloadFile(@RequestParam("poNumber") String poNumber,
	                               @RequestParam("fileName") String fileName,
	                               HttpServletRequest request,
	                               HttpServletResponse response) {
	    try {
	    	String filepath = ConfigurationProps.purchaseOrderFilesPath + File.separator + poNumber + File.separator + fileName;
	        File file = new File(filepath);

	        if (file.exists()) {
	            String mimeType = request.getServletContext().getMimeType(file.getAbsolutePath());
	            if (mimeType == null) {
	                mimeType = "application/octet-stream";
	            }
	            response.setContentType(mimeType);
	            
	            response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
	            response.setContentLength((int) file.length());

	            InputStream inputStream = new BufferedInputStream(new FileInputStream(file));
	            FileCopyUtils.copy(inputStream, response.getOutputStream());
	            response.flushBuffer();
	        } else {
	            System.out.println("File not found at: " + filepath);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody PurchaseOrderResultBean saveuploadfile(@RequestParam("file") MultipartFile file,
			@RequestParam("purchaseOrderNo") String poNo, HttpServletRequest request) throws CustomException {
		PurchaseOrderResultBean objResultBean = new PurchaseOrderResultBean();
		try {
			long maxSize = (long) (10 * 1024 * 1024);
			if (file.getSize() > maxSize) {
				throw new CustomException("File size exceeds 10 MB");
			}
	        
			String filepath = ConfigurationProps.purchaseOrderFilesPath + "/" + poNo;
			String originalName = FileNameUtil.sanitize(file.getOriginalFilename());
			String extension = originalName.substring(originalName.lastIndexOf(".")).toLowerCase();

			List<String> allowedExtensions = Arrays.asList(".pdf", ".xlsx", ".xls", ".png", ".jpg", ".jpeg", ".msg", ".eml");
			if (!allowedExtensions.contains(extension)) {
				throw new CustomException("Invalid file format.");
			}
	        
			String fileName = originalName.replaceAll("[^A-Za-z0-9.]", ""); 
			fileName = fileName.replaceAll("\\.[^.]+$", "") + extension;

			String path = filepath + "/" + fileName;
	        
			File checkfile = new File(filepath);
			if (!checkfile.exists()) {
				checkfile.mkdirs();
			}
			File convFile = new File(path);
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			objPurchaseOrderService.insertFiles(poNo, fileName, filepath);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}
	
	/** users allowed to run the one-time PO file sync, comma separated (e.g. po.file.sync.allowed.users=E001); empty = nobody */
	@org.springframework.beans.factory.annotation.Value("${po.file.sync.allowed.users:}")
	private String poFileSyncAllowedUsers;

	/**
	 * ONE-TIME: copies the files of POs verified before the verify started copying them to their purchase invoices. Remove after the run.
	 * Dry run by default; it changes data only with dryRun=false&confirm=YES. purchaseOrderNo limits it to one PO.
	 */
	@RequestMapping(value = "/syncOldPOFilesToPurchaseInvoice")
	public @ResponseBody java.util.Map<String, Object> syncOldPOFilesToPurchaseInvoice(
			@RequestParam(value = "purchaseOrderNo", required = false) String purchaseOrderNo,
			@RequestParam(value = "dryRun", required = false, defaultValue = "true") boolean dryRun,
			@RequestParam(value = "confirm", required = false) String confirm) {
		java.util.Map<String, Object> result = new java.util.LinkedHashMap<>();
		com.feedertech.master.user.UserDetail userDetails = (com.feedertech.master.user.UserDetail) org.springframework.security.core.context.SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		boolean allowed = false;
		if (poFileSyncAllowedUsers != null) {
			for (String user : poFileSyncAllowedUsers.split(",")) {
				if (!user.trim().isEmpty() && user.trim().equalsIgnoreCase(userDetails.getUserId())) {
					allowed = true;
				}
			}
		}
		if (!allowed) {
			result.put("success", false);
			result.put("message", "Not allowed: add your user id to po.file.sync.allowed.users");
			return result;
		}
		if (!dryRun && !"YES".equals(confirm)) {
			result.put("success", false);
			result.put("message", "To copy files, call with dryRun=false&confirm=YES");
			return result;
		}
		System.out.println("PO file sync started by " + userDetails.getUserId() + " (dryRun=" + dryRun + ", purchaseOrderNo=" + purchaseOrderNo + ")");
		result.put("success", true);
		result.putAll(objPurchaseOrderService.syncOldPOFilesToPurchaseInvoice(purchaseOrderNo, dryRun));
		return result;
	}

	@RequestMapping(value = "/deleteuploadedFiles")
	public @ResponseBody boolean deleteuploadedFiles(@RequestBody PurchaseOrderBean purchaseOrderBean) {
		boolean isdeleted = false;
		try {
			isdeleted = objPurchaseOrderService.deleteuploadedFiles(purchaseOrderBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
}
