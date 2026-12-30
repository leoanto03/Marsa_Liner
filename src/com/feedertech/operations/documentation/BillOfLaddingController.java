package com.feedertech.operations.documentation;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfWriter;

@Controller
@RequestMapping(value = "app/billofladding")
public class BillOfLaddingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BillOfLaddingController.class);
	@Autowired
	private BillOfLaddingService billOfLaddingService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody BillOfLaddingResultBean getbillOfLaddingList(@RequestBody BillOfLaddingBean objbill)
			throws CustomException, InterruptedException {
		System.out.println("inside control" + objbill.getVoyageNo());
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {
			objBillOfLaddingResultBean.setlBillOfLaddingResultBean(billOfLaddingService.getbillOfLaddingList(objbill));
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0072", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping("/shipperList")
	public @ResponseBody BillOfLaddingResultBean getShipperList()
			throws CustomException, InterruptedException {
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {
			objBillOfLaddingResultBean = billOfLaddingService.getShipperList();
			objBillOfLaddingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updatebillooladding(@RequestBody BillOfLaddingBean objBlNo) throws Exception {
		boolean isAdded = false;
		isAdded = billOfLaddingService.updatebillooladding(objBlNo);
		return isAdded;
	}

	@RequestMapping("/edit")
	public @ResponseBody BillOfLaddingResultBean editbillofladding(@RequestParam("blNo") String blNo) throws Exception {
		BillOfLaddingResultBean objResult = new BillOfLaddingResultBean();
		objResult = billOfLaddingService.editbillofladding(blNo);
		objResult.setSuccess(true);
		return objResult;
	}

	@RequestMapping(value = "/GeneratedBLPDFformat")
	public @ResponseBody BillOfLaddingResultBean generateExcel(@RequestBody BillOfLaddingBean objbean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {

			// objWeeklyPerformances.getSECTOR_ID();
			String ob;
			ServletContext context = request.getServletContext();
			String image1 = context.getRealPath("/MARSALINER/img/marsalogo.png");
			ob = billOfLaddingService.GeneratedBLPDFformat(objbean, ConfigurationProps.exportFilesPath, image1);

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
	
	@RequestMapping("/blno")
	public @ResponseBody BillOfLaddingResultBean getBlno(@RequestParam("formCode") String formCode) throws CustomException {
		BillOfLaddingResultBean objBillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {
			objBillOfLaddingResultBean = billOfLaddingService.getBlno(formCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}
	
	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody BillOfLaddingResultBean exportToExcel(@RequestBody BillOfLaddingBean filter) throws CustomException {
		BillOfLaddingResultBean rBean = new BillOfLaddingResultBean();
	    try {
	    	rBean = billOfLaddingService.excelExportList(filter, ConfigurationProps.exportFilesPath, "BillOfLaddingExport");
	    	rBean.setFilePath(ConfigurationProps.exportFilesPath);
	    	rBean.setFileName("BillOfLaddingExport.xlsx");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return rBean;
	}
		
	@RequestMapping(value = "/pdfExport")
	public @ResponseBody BillOfLaddingResultBean pdfExport(@RequestBody List<BillOfLaddingBean> selectedFilters, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
	    BillOfLaddingResultBean rBean = new BillOfLaddingResultBean();
	    try {
	    	
	    	ServletContext context = request.getServletContext();
			String image1 = context.getRealPath("/MARSALINER/img/marsalogo.png");
			String path2 = "C://invoice//";
			
			File fc = new File(path2);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}
			
			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/BillOfLadding.pdf"));
			document.open();
			
	    	for(BillOfLaddingBean bean:selectedFilters) {
	        String ob = billOfLaddingService.GeneratedBLPDFformatList(bean,document,image1,path2);
	    	}
	    	
			document.close();
	    	
	        rBean.setSuccess(true);
	        rBean.setFilePath(ConfigurationProps.exportFilesPath);
	        rBean.setFileName("BillOfLadding.pdf");
	    } catch (Exception e) {
	        e.printStackTrace();
	        rBean.setSuccess(false);
	    }
	    return rBean;
	}
	
}
