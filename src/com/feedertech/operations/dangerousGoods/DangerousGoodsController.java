package com.feedertech.operations.dangerousGoods;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.service.ServiceMasterBean;
import com.feedertech.master.service.ServiceMasterResultBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/dangerousGoods")
public class DangerousGoodsController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DangerousGoodsController.class);
	@Autowired
	private DangerousGoodsService dangerousGoodsService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody DangerousGoodsResultBean getbillOfLaddingList()
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean.setlBillOfLaddingResultBean(dangerousGoodsService.getDangerousGoodsList());
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/tktList")
	public @ResponseBody DangerousGoodsResultBean tktList(@RequestBody DangerousGoodsTktBean dgBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean.setTktList(dangerousGoodsService.tktList(dgBean));
			
		Integer	tattest =dangerousGoodsService.gettesttat();
 		objBillOfLaddingResultBean.setTestVal(tattest);
			
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}  finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3541", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/getdetails")
	public @ResponseBody DangerousGoodsResultBean getdetaillist(@RequestParam String voyage )
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean.setDangerousGoodsFileUploadBeanList(dangerousGoodsService.getdetaillist(voyage));
			objBillOfLaddingResultBean.setSuccess(true);
			
 			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/SyncMailGenTkt")
	public @ResponseBody DangerousGoodsResultBean SyncMailGenTkt()
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
		 
			
			objBillOfLaddingResultBean =	dangerousGoodsService.getDGTicketsync();
			
		} catch (Exception e) {
			e.printStackTrace();
			objBillOfLaddingResultBean.setSuccess(false);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody DangerousGoodsResultBean getbillOfLaddingList(@RequestParam("dgId") Integer dgId)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean.setSetEditData(dangerousGoodsService.edit(dgId));
			objBillOfLaddingResultBean.setFiles(objBillOfLaddingResultBean.setEditData.getFiles());
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDgGoods(@RequestBody Integer dNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = dangerousGoodsService.deleteDgGoods(dNo);
		return isDeleted;
	}

	@RequestMapping("/getAutoGenNo")
	public @ResponseBody DangerousGoodsResultBean getAutoGenNo()
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.getAutoGenNo();
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	

	@RequestMapping("/save")
	public @ResponseBody DangerousGoodsResultBean saveDG(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.saveDG(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/saveasDraft")
	public @ResponseBody DangerousGoodsResultBean saveasDraftDG(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.saveasDraftDG(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/updateasdraft")
	public @ResponseBody DangerousGoodsResultBean updateDG(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updateDG(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/updateasreq")
	public @ResponseBody DangerousGoodsResultBean updateasreq(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updateasreq(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	

	@RequestMapping("/updateasAppr")
	public @ResponseBody DangerousGoodsResultBean updateasAppr(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updateasAppr(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/updtasreject")
	public @ResponseBody DangerousGoodsResultBean updtasreject(@RequestBody DangerousGoodsBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updtasreject(dgBean,request);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	
	@RequestMapping("/approve")
	public ModelAndView approve(@RequestParam("id") String id, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		
		DangerousGoodsResultBean ResultBean = new DangerousGoodsResultBean();
		ModelAndView objModelAndView =  null;
		DangerousGoodsBean bean = new DangerousGoodsBean();
		
		
		try {
			String request_Id = dangerousGoodsService.approve(id);
			objModelAndView = new ModelAndView("operations/dangerousgoods/dangerousMVCApprovalView");
			bean =  dangerousGoodsService.edit(Integer.parseInt(id));		
			ResultBean.setSetEditData(bean);
			objModelAndView.addObject("dangerousGoodsList", bean);			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objModelAndView;

	}
	
	@RequestMapping("/reject")
	public ModelAndView reject(@RequestParam("id") String id, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {	
		
		DangerousGoodsResultBean ResultBean = new DangerousGoodsResultBean();
		ModelAndView objModelAndView =  null;
		DangerousGoodsBean bean = new DangerousGoodsBean();
		
		try {
			String request_Id = dangerousGoodsService.reject(id);	
			objModelAndView = new ModelAndView("operations/dangerousgoods/dangerousMVCRejectedView");
			bean =  dangerousGoodsService.edit(Integer.parseInt(id));		
			ResultBean.setSetEditData(bean);
			objModelAndView.addObject("dangerousGoodsList", bean);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objModelAndView;

	}
	
	

	@RequestMapping("/bulkApprove")
	public @ResponseBody DangerousGoodsResultBean bulkApprove(@RequestBody List<DangerousGoodsFileUploadBean> dgBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.bulkApprove(dgBean);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/bulkApproveReject")
	public @ResponseBody DangerousGoodsResultBean bulkApproveReject(@RequestBody List<DangerousGoodsFileUploadBean> dgBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.bulkApproveReject(dgBean);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/bulkUploadfile")
	public @ResponseBody SlotMessageResultBean bulkUploadfile(MultipartFile file) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {
			System.out.println("slot msg file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = dangerousGoodsService.bulkUploadfile(file);

					if (message.contains("uploaded successfully!")) {
						slotMessageResultBean.setSuccess(true);
					} else {
						slotMessageResultBean.setSuccess(false);
					}

					slotMessageResultBean.setMessage(message);
				} else {
					slotMessageResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					slotMessageResultBean.setMessage(message);
				}

			} else {
				slotMessageResultBean.setMessage("Not a valid file Content");
				slotMessageResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return slotMessageResultBean;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody DangerousGoodsResultBean uploadFile(MultipartFile file) throws CustomException {
		DangerousGoodsResultBean slotMessageResultBean = new DangerousGoodsResultBean();
		String message = "";
		try {
			System.out.println("slot msg file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					
					slotMessageResultBean = dangerousGoodsService.uploadFile(file);

					if (!slotMessageResultBean.isSuccess()) {
 						slotMessageResultBean.setSuccess(false);
					} else {
				    if (slotMessageResultBean.isSuccess()) {
 	 						
					        slotMessageResultBean.setSuccess(true);
							slotMessageResultBean.setMessage("Uploaded Successfully");
							
						}
						
					}
 
				} else {
					slotMessageResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					slotMessageResultBean.setMessage(message);
				}

			} else {
				slotMessageResultBean.setMessage("Not a valid file Content");
				slotMessageResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return slotMessageResultBean;
	}
	
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("dgno") String dgno, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		String fileName = "";
		String serverfileName = "";
		FileOutputStream out = null;
		try { 
 			fileName = FileNameUtil.sanitize(file.getOriginalFilename());
 			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy").format(Calendar.getInstance().getTime());
			
			String filename1 = dateTime + "_" + FileNameUtil.sanitize(file.getOriginalFilename());


			String filePath = ConfigurationProps.uploadPath;
			String serverfilePath = ConfigurationProps.viewLibraryFiles;
			
			fileName = filePath + "dangerous_goods/" +filename1;
			
			serverfileName = serverfilePath + "/dangerous_goods/" +filename1;
			
			File f = new File(fileName);
			
			

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "dangerous_goods/"  + dateTime + "_" + randNo + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
				serverfileName = serverfilePath + "/dangerous_goods/" + dateTime + "_" + randNo + "_" + FileNameUtil.sanitize(file.getOriginalFilename());
			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);
			
			System.out.println("serverfileName = "+serverfileName);
			System.out.println("filename1 = "+filename1);

			dangerousGoodsService.insertFiles(dgno, filename1,serverfileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/uploadfileNew")
	public @ResponseBody ServiceMasterResultBean uploadfileNew(@RequestParam("file") MultipartFile file) throws CustomException {
		ServiceMasterBean objAgencyTariffBean = new ServiceMasterBean();
		ServiceMasterResultBean objagencyTariffResultBean = new ServiceMasterResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					String message  = dangerousGoodsService.uploadfileNew(file);
					objagencyTariffResultBean.setMessage(message);
					objagencyTariffResultBean.setSuccess(true);
				} else {
					objagencyTariffResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objagencyTariffResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objagencyTariffResultBean;
	}
	
	
	@RequestMapping("/updateCreateTktDG")
	public @ResponseBody DangerousGoodsResultBean updateOpenTktDG(@RequestParam("fromMailId") String  fromMailId,
			@RequestParam("toId") String  toId,@RequestParam("subject") String  subject, @RequestParam("recvTime") String  recvTime,@RequestParam("openButtonTime") String  openButtonTime,@RequestParam("mailContnt") String  mailContnt)
	
			throws CustomException, InterruptedException {
 		
		DangerousGoodsResultBean rstbean = new DangerousGoodsResultBean();
		
		System.out.println("DG Ticket create Starts...."+fromMailId+subject);
		
		try {
  
			rstbean =dangerousGoodsService.updateCreateTktDG(fromMailId,toId,subject,recvTime,openButtonTime,mailContnt);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return rstbean;
	}
	
	@RequestMapping("/updatecloseTktDG")
	public @ResponseBody String updatecloseTktDG(@RequestParam("mailid") String  mailid,@RequestParam("subject") String  subject)
	
			throws CustomException, InterruptedException {
 		
        String message = "";	
        
		System.out.println("DG Ticket close Starts...."+mailid+subject);
		
		try {
  
			message =dangerousGoodsService.updatecloseTktDG(mailid, subject);
			
			
		} catch (Exception e) {
			e.printStackTrace();
 			message = "Error in Ticket closure"+e.getMessage();
  			throw new CustomException();
		}

		return message;
	}
	
	
	@RequestMapping("/updateopenTktDG")
	public @ResponseBody String updateopenTktDG(@RequestParam("mailid") String  mailid,@RequestParam("subject") String  subject)
	
			throws CustomException, InterruptedException {
		
		String message = "";
 		
 		
		System.out.println("DG Ticket open Starts...."+mailid+subject);
		
		try {
  
			message =dangerousGoodsService.updateopenTktDG(mailid, subject);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return message;
	}
	
	
	
	@RequestMapping("/closeTktDG")
	public @ResponseBody String closeTktDG( @RequestParam("closeby") String  closeby,@RequestParam("internetmsgid") String internetmsgid)
	
			throws CustomException, InterruptedException {
 		
        String message = "";	
		  String internetmsgidNew =	internetmsgid.replaceAll("\\s+","+");
		System.out.println("DG Ticket close Starts...."+internetmsgid+closeby);
		
		try {
			
        
			message = "Ticket Close Button will not work as per  current system logic...Please  contact Support  Team";   //dangerousGoodsService.closeTktDG(internetmsgidNew ,closeby);
			
			
		} catch (Exception e) {
			e.printStackTrace();
 			message = "Error in Ticket closure"+e.getMessage();
  			throw new CustomException();
		}

		return message;
	}
	
	
	@RequestMapping("/openTktDG")
	public @ResponseBody String openTktDG(@RequestParam("openby") String  openby, @RequestParam("internetmsgid") String internetmsgid, HttpServletRequest request, HttpServletResponse response)
	
			throws CustomException, InterruptedException {
		
		String message = "";
 		
 
		  String internetmsgidNew =	internetmsgid.replaceAll("\\s+","+");
		
		System.out.println("DG Ticket open Starts...."+internetmsgidNew+openby);
		
		try {
			 
			

			
           if (internetmsgid  == null ||  internetmsgid.isEmpty() || internetmsgid == "null" || internetmsgid.equalsIgnoreCase("Undefined"))  {
				
				return message = " Message ID of this Mail is missing...";
			}
           
           
           if (openby  == null ||  openby.isEmpty() || openby == "null" || openby.equalsIgnoreCase("Undefined"))  {
				
				return message = " Mail Open By details is missing...";
			}
			
				
			message =dangerousGoodsService.openTktDG(openby,internetmsgidNew);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return message;
	}
	
	
	
	@RequestMapping("/deleteTktDG")
	public @ResponseBody String deleteTktDG( @RequestParam("deleteby") String  deleteBy, @RequestParam("internetmsgid") String  internetmsgid)
	
			throws CustomException, InterruptedException {
		
		String message = "";
 		
		  String internetmsgidNew =	internetmsgid.replaceAll("\\s+","+");
		System.out.println("DG Ticket Delete Starts...."+internetmsgidNew+deleteBy);
		
		try {
  
			if (internetmsgid  == null ||  internetmsgid.isEmpty() || internetmsgid == "null" || internetmsgid.equalsIgnoreCase("Undefined"))  {
				
				return message = " Message  ID is missing...";
			}
			
          
           
           if (deleteBy  == null ||  deleteBy.isEmpty() || deleteBy == "null" || deleteBy.equalsIgnoreCase("Undefined"))  {
				
				return message = " Mail Deleted By details is missing...";
			}
			
				
			message =dangerousGoodsService.deleteTktDG(internetmsgidNew,deleteBy);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return message;
	}

	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody DangerousGoodsResultBean generateExcelReport(@RequestBody DangerousGoodsTktBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DangerousGoodsResultBean objresultBean = new DangerousGoodsResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			dangerousGoodsService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("DG_Ticket_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
	
	@RequestMapping("/deleteTkt")
	public @ResponseBody boolean deleteTkt(@RequestBody String dNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = dangerousGoodsService.deleteTkt(dNo);
		return isDeleted;
	}
	
	
	
	@RequestMapping("/changeStatus")
	public @ResponseBody String changeStatus(@RequestParam("updateby") String  updateby, @RequestParam("internetmsgid") String  internetmsgid, @RequestParam("remarks") String remarks,@RequestParam("actiontype") String actiontype )
	
			throws CustomException, InterruptedException {
		String message = "";
		 
		
		try {
			 
			String internetmsgidNew =	internetmsgid.replaceAll("\\s+","+");
			System.out.println("DG Ticket Delete Starts...."+internetmsgidNew);

			 
           
           //if (openby  == null ||  openby.isEmpty() || openby == "null" || openby.equalsIgnoreCase("Undefined"))  {
				
		//		return message = " Mail Open By details is missing...";
		//	}
			
				
			message =dangerousGoodsService.changeStatus(updateby,internetmsgidNew,remarks,actiontype);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return message;
	}
	
	


	@RequestMapping("/dgOnloadstatscnt")
	public @ResponseBody DGstatisticsBean dgstatscnt(@RequestBody DGstatisticsBean objRequestBean)
			throws CustomException, InterruptedException {
		DGstatisticsBean res = new DGstatisticsBean();
		try {
			res=dangerousGoodsService.dgstatscnt(objRequestBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return res;
	}

	
	@RequestMapping("/getDgPieforAprRejStats")
	public @ResponseBody DangerousGoodsResultBean getDgPieforAprRejStats(@RequestBody DGstatisticsBean objRequestBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean = dangerousGoodsService.getDgPieforAprRejStats(objRequestBean);
 			
 			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}  finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3542", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBillOfLaddingResultBean;
	}
	
	
	
	@RequestMapping("/getDGstatsLineGraph")
	public @ResponseBody DangerousGoodsResultBean getDGstatsLineGraph(@RequestBody DGstatisticsBean objRequestBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean = dangerousGoodsService.getDGstatsLineGraph(objRequestBean);
 			
 			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}  finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3805", "", "Show");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBillOfLaddingResultBean;
	}
	

	@RequestMapping("/getCountDetails")
	public @ResponseBody DangerousGoodsResultBean getCountDetails(@RequestParam String status,@RequestParam String month ,@RequestParam String year  )
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean =  dangerousGoodsService.getCountDetails(status,month,year) ;
 			
 			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	

	@RequestMapping("/generateCountDetailsExcel")
	public @ResponseBody DangerousGoodsResultBean generateCountDetailsExcel(@RequestBody DangerousGoodsTktBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DangerousGoodsResultBean objresultBean = new DangerousGoodsResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			dangerousGoodsService.generateCountDetailsExcel(objRequestBean, ConfigurationProps.exportFilesPath, number);
			
			objresultBean.setFileName("DG_STATS"+objRequestBean.getStatus()+ number+".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
	
	

	@RequestMapping("/updateRemarks")
	public @ResponseBody DangerousGoodsResultBean updateRemarks(@RequestBody DangerousGoodsTktBean dgBean)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updateRemarks(dgBean);
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	

	@RequestMapping("/getFollowDetails")
	public @ResponseBody DangerousGoodsResultBean getFollowDetails(@RequestParam String tkt)
			throws CustomException, InterruptedException {
		DangerousGoodsResultBean objBillOfLaddingResultBean = new DangerousGoodsResultBean();
		try {
			objBillOfLaddingResultBean =  dangerousGoodsService.getFollowDetails(tkt) ;
 			
 			
		} catch (Exception e) {
			e.printStackTrace();

		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/getDgUsersList")
	public @ResponseBody List<SelectivityBean> getDgUsersList()   {
		List<SelectivityBean> userList = new ArrayList<>();
		try {
			userList = dangerousGoodsService.getDgUsersList();
		} catch (Exception e) {
			e.printStackTrace();
			
		}

		return userList;
	}
	
	
}
