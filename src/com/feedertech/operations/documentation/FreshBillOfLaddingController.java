package com.feedertech.operations.documentation;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;

@Controller
@RequestMapping(value = "app/freshbillofladding")
public class FreshBillOfLaddingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreshBillOfLaddingController.class);
	@Autowired
	private FreshBillOfLaddingService FreshBillOfLaddingService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody FreshBillOfLaddingResultBean getfreshbillOfLaddingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		FreshBillOfLaddingResultBean objFreshBillOfLaddingResultBean = new FreshBillOfLaddingResultBean();

		if (offset < 5000) {
			try {
				objFreshBillOfLaddingResultBean.setlFreshBillOfLaddingResultBean(FreshBillOfLaddingService.getfreshbillOfLaddingList(limit, offset));
				objFreshBillOfLaddingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F0073", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		return objFreshBillOfLaddingResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deletefresh(@RequestBody String billNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = FreshBillOfLaddingService.deletefresh(billNo);
		return isDeleted;
	}

	// Type Drop Down

	@RequestMapping("/getMLO")
	public @ResponseBody FreshBillOfLaddingResultBean getMLO() throws CustomException {
		FreshBillOfLaddingResultBean objBean = null;
		try {
			objBean = FreshBillOfLaddingService.getMLO();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Type Drop Down

	@RequestMapping("/getPayer")
	public @ResponseBody FreshBillOfLaddingResultBean getPayer() throws CustomException {
		FreshBillOfLaddingResultBean objBean = null;
		try {
			objBean = FreshBillOfLaddingService.getPayer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Type Drop Down

	@RequestMapping("/getPol")
	public @ResponseBody FreshBillOfLaddingResultBean getPol() throws CustomException {
		FreshBillOfLaddingResultBean objBean = null;
		try {
			objBean = FreshBillOfLaddingService.getPol();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Type Drop Down

	@RequestMapping("/getPod")
	public @ResponseBody FreshBillOfLaddingResultBean getPod() throws CustomException {
		FreshBillOfLaddingResultBean objBean = null;
		try {
			objBean = FreshBillOfLaddingService.getPod();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody FreshBillOfLaddingResultBean getvessel() throws CustomException {
		FreshBillOfLaddingResultBean FreshBillOfLaddingResultBean = new FreshBillOfLaddingResultBean();
		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
		try {
			vesselList = FreshBillOfLaddingService.getvessel();
			FreshBillOfLaddingResultBean.setVesselList(vesselList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return FreshBillOfLaddingResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody FreshBillOfLaddingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		FreshBillOfLaddingResultBean objBean = new FreshBillOfLaddingResultBean();

		try {
			objBean = FreshBillOfLaddingService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/service")
	public @ResponseBody FreshBillOfLaddingResultBean getservice(@RequestBody String voyageNo) throws CustomException {
		FreshBillOfLaddingResultBean objBean = new FreshBillOfLaddingResultBean();

		try {
			objBean = FreshBillOfLaddingService.getservice(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addfresh(@RequestBody FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException {
		boolean isSuccess = false;
		FreshBillOfLaddingResultBean objFreshBillOfLaddingResultBean = new FreshBillOfLaddingResultBean();
		try {

			isSuccess = FreshBillOfLaddingService.addfresh(objFreshBillOfLaddingBean);
			System.out.println("Result" + isSuccess);
			objFreshBillOfLaddingResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updatefresh(@RequestBody FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException {
		boolean isSuccess = false;
		FreshBillOfLaddingResultBean objFreshBillOfLaddingResultBean = new FreshBillOfLaddingResultBean();
		try {

			isSuccess = FreshBillOfLaddingService.updatefresh(objFreshBillOfLaddingBean);
			System.out.println("Result" + isSuccess);
			objFreshBillOfLaddingResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody FreshBillOfLaddingBean edit(@RequestBody String blno) throws CustomException {
 		FreshBillOfLaddingBean bean = new FreshBillOfLaddingBean();
		try {

			bean = FreshBillOfLaddingService.edit(blno);
			 

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return bean;
	}
	
	@RequestMapping(value = "/GeneratedBLPDFformat")
	public @ResponseBody BillOfLaddingResultBean generateExcel(@RequestBody FreshBillOfLaddingBean objbean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {

			// objWeeklyPerformances.getSECTOR_ID();
			
			objBillOfLaddingResultBean =FreshBillOfLaddingService.editbillofladding(objbean.getBillNo());
			String ob;
			ServletContext context = request.getServletContext();
			String image1 = context.getRealPath("/MARSALINER/img/marsalogo.png");
			ob = FreshBillOfLaddingService.GeneratedBLPDFformat(objBillOfLaddingResultBean.getSetEditData(), ConfigurationProps.exportFilesPath, image1);

			Document document = new Document();
			document.setPageSize(PageSize.A4);
			// PdfWriter.getInstance(document, new FileOutputStream(pdfFile +
			// "/BillOfLadding.pdf"));

			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBillOfLaddingResultBean;

	}
	
	@RequestMapping(value = "/samplePDF")
	public @ResponseBody BillOfLaddingResultBean samplePDF(@RequestBody BillOfLaddingBean objbean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {

			// objWeeklyPerformances.getSECTOR_ID();
			//  objbean=new BillOfLaddingBean();
 			String ob;
			ServletContext context = request.getServletContext();
			String image1 = context.getRealPath("/MARSALINER/img/marsalogo.png");
			ob = FreshBillOfLaddingService.GeneratedBLPDFformat(objbean, ConfigurationProps.exportFilesPath, image1);

			Document document = new Document();
			document.setPageSize(PageSize.A4);
			// PdfWriter.getInstance(document, new FileOutputStream(pdfFile +
			// "/BillOfLadding.pdf"));

			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBillOfLaddingResultBean;

	}
}
