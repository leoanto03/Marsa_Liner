package com.feedertech.operations.oog;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/oog")
public class OOGController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(OOGController.class);
	@Autowired
	private OOGService dangerousGoodsService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody OOGResultBean getbillOfLaddingList()
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
		try {
			objBillOfLaddingResultBean.setlBillOfLaddingResultBean(dangerousGoodsService.getDangerousGoodsList());
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	
	@RequestMapping("/getdetails")
	public @ResponseBody OOGResultBean getdetaillist(@RequestParam String voyage,@RequestParam String status )
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
		try {
			objBillOfLaddingResultBean.setlBillOfLaddingResultBean(dangerousGoodsService.getdetaillist(voyage,status));
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody OOGResultBean getbillOfLaddingList(@RequestParam("dgId") Integer dgId)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
		try {
			objBillOfLaddingResultBean.setSetEditData(dangerousGoodsService.edit(dgId));
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}

	@RequestMapping("/getAutoGenNo")
	public @ResponseBody OOGResultBean getAutoGenNo()
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
	public @ResponseBody OOGResultBean saveDG(@RequestBody OOGBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
	public @ResponseBody OOGResultBean saveasDraftDG(@RequestBody OOGBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
	public @ResponseBody OOGResultBean updateDG(@RequestBody OOGBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
	public @ResponseBody OOGResultBean updateasreq(@RequestBody OOGBean dgBean,HttpServletRequest request)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
		try {
			objBillOfLaddingResultBean=dangerousGoodsService.updateasreq(dgBean,request);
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
		
		OOGResultBean ResultBean = new OOGResultBean();
		ModelAndView objModelAndView =  null;
		OOGBean bean = new OOGBean();
		
		
		try {
			String request_Id = dangerousGoodsService.approve(id);
			objModelAndView = new ModelAndView("operations/dangerousgoods/dangerousgoodsview");
			bean =  dangerousGoodsService.getdgDetail(Integer.parseInt(id));		
			ResultBean.setSetEditData(bean);
			objModelAndView.addObject("dangerousGoodsList", ResultBean);			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objModelAndView;

	}
	
	@RequestMapping("/reject")
	public ModelAndView reject(@RequestParam("id") String id, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {	
		
		OOGResultBean ResultBean = new OOGResultBean();
		ModelAndView objModelAndView =  null;
		OOGBean bean = new OOGBean();
		
		try {
			String request_Id = dangerousGoodsService.reject(id);	
			objModelAndView = new ModelAndView("operations/dangerousgoods/dangerousgoodsview");
			bean =  dangerousGoodsService.getdgDetail(Integer.parseInt(id));		
			ResultBean.setSetEditData(bean);
			objModelAndView.addObject("dangerousGoodsList", ResultBean);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objModelAndView;

	}
	
	

	@RequestMapping("/bulkApprove")
	public @ResponseBody OOGResultBean bulkApprove(@RequestBody List<OOGBean> dgBean)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
	public @ResponseBody OOGResultBean bulkApproveReject(@RequestBody List<OOGBean> dgBean)
			throws CustomException, InterruptedException {
		OOGResultBean objBillOfLaddingResultBean = new OOGResultBean();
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
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3543", "", "Upload");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return slotMessageResultBean;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody SlotMessageResultBean uploadFile(MultipartFile file) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {
			System.out.println("slot msg file upload method");
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				System.out.println("file name=" + fileName);
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = dangerousGoodsService.uploadFile(file);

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

}
