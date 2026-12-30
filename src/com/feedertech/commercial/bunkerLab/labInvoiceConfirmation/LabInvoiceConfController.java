package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/labInvoiceConf")
public class LabInvoiceConfController {
	
	@Autowired
	private LabInvoiceConfService labInvoiceConfService;
	
	@RequestMapping("/list")
	public @ResponseBody LabInvoiceConfResultBean getTenderList() throws Exception {
		LabInvoiceConfResultBean LabInvoiceConfResultBean = new LabInvoiceConfResultBean();
		LabInvoiceConfResultBean.setDataList(labInvoiceConfService.getTenderList());
		LabInvoiceConfResultBean.setlLabInvoiceConfBeanExcel(labInvoiceConfService.getTenderList());
		LabInvoiceConfResultBean.setSuccess(true);
		return LabInvoiceConfResultBean;
	}
	
	@RequestMapping(value = "/saveremarks", method = RequestMethod.POST)
	public @ResponseBody LabInvoiceConfResultBean saveRemarks(@RequestBody LabInvoiceConfResultBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response)
	{
		LabInvoiceConfResultBean objresultBean = new LabInvoiceConfResultBean();
		boolean isSuccess  = false;
		try
		{
			isSuccess = labInvoiceConfService.saveremarks(objChequeDepositCollectionBean,request,response);
			objresultBean.setSuccess(isSuccess);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return objresultBean;
	}
	//@RequestMapping("/updatesurveylist , method = RequestMethod.POST")
	@RequestMapping(value = "/updatesurveylist", method = RequestMethod.POST)

	public @ResponseBody List<LabInvoiceConfBean> getList(@RequestBody LabInvoiceConfBean list) throws CustomException {
		List<LabInvoiceConfBean> bean = new ArrayList<>();

		try {
			bean = labInvoiceConfService.getTenderList1(list);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return bean;
	}
	@RequestMapping("/add")
	public @ResponseBody LabInvoiceConfBean addTender(@RequestBody LabInvoiceConfBean LabInvoiceConfBean) throws Exception {
		boolean isAdded = false;
		LabInvoiceConfBean  bean = new LabInvoiceConfBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = labInvoiceConfService.addTender(LabInvoiceConfBean, userId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	
	@RequestMapping("/edit")
	public @ResponseBody LabInvoiceConfResultBean getTenderCalendar(@RequestBody String bunkerCode) throws Exception{
		LabInvoiceConfResultBean LabInvoiceConfResultBean = new LabInvoiceConfResultBean();
		try {			
		LabInvoiceConfResultBean = labInvoiceConfService.getTenderCalendar(bunkerCode);
		LabInvoiceConfResultBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return LabInvoiceConfResultBean;
	}
	

	@RequestMapping("/fetchDetails")
	public @ResponseBody LabInvoiceConfResultBean getTender(@RequestParam("bunkerconfNumber") String tenderCalendarId) throws Exception {
		LabInvoiceConfResultBean LabInvoiceConfResultBean = new LabInvoiceConfResultBean();
		LabInvoiceConfResultBean = labInvoiceConfService.getTender(tenderCalendarId);
		LabInvoiceConfResultBean.setSuccess(true);
		return LabInvoiceConfResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody LabInvoiceConfBean updateTenderCalendar(@RequestBody LabInvoiceConfBean LabInvoiceConfBean) throws Exception {
		boolean isAdded = false;
		LabInvoiceConfBean bean = new LabInvoiceConfBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = labInvoiceConfService.updateTenderCalendar(LabInvoiceConfBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody LabInvoiceConfBean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		LabInvoiceConfBean bean = new LabInvoiceConfBean();
		bean = labInvoiceConfService.deleteTenderCalendar(tenderCalendarId);
		return bean;
	}
	
	@RequestMapping("/getsurveyor")
	public @ResponseBody LabInvoiceConfResultBean getSurveyor(@RequestParam("port") String port) throws CustomException {
	//	@RequestParam("port") String port
		LabInvoiceConfResultBean commonUtilityResultBean = new LabInvoiceConfResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(labInvoiceConfService.getSurveyor(port));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	@RequestMapping("/getvendorfee")
	public @ResponseBody LabInvoiceConfResultBean getVendorFee(@RequestParam("vendor") String vendor ,@RequestParam("type") String type) throws CustomException {
	//	@RequestParam("port") String port
		LabInvoiceConfResultBean commonUtilityResultBean = new LabInvoiceConfResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(labInvoiceConfService.getVendorFee(vendor, type));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping( value =  "/getSupplierList" , method = RequestMethod.POST)
	public @ResponseBody LabInvoiceConfResultBean getSupplierList() throws CustomException {
		LabInvoiceConfResultBean listVendormaster = null;
		try {
			listVendormaster = labInvoiceConfService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return listVendormaster;
	}

	@RequestMapping("/getbunkerno")
	public @ResponseBody LabInvoiceConfResultBean getSector(@RequestParam("vessel") String vessel) throws CustomException {
		LabInvoiceConfResultBean commonUtilityResultBean = new LabInvoiceConfResultBean();

		try {
			commonUtilityResultBean.setlCommonUtilityBean(labInvoiceConfService.getSector(vessel));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return commonUtilityResultBean;
	}
	

	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("vendorNo") String vendorNo, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
			String filepath = ConfigurationProps.quotationFilesPath+"/"+vendorNo;///LabInvoiceCon
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			labInvoiceConfService.insertFiles(vendorNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping(value = "/exportBunkerValues", method = RequestMethod.POST)
	public @ResponseBody LabInvoiceConfResultBean exportExcel(@RequestBody LabInvoiceConfResultBean objWholeData ,HttpServletRequest request,
			HttpServletResponse response) throws CustomException{
		
		LabInvoiceConfResultBean reportBuilderBean = new LabInvoiceConfResultBean();
		try {
			labInvoiceConfService.excellexport(objWholeData, ConfigurationProps.exportFilesPath,null);
			reportBuilderBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderBean;
	}
 	/*@RequestMapping("/exportBunkerValues")
	public @ResponseBody LabInvoiceConfResultBean exportValues() {
 		LabInvoiceConfResultBean bean = new LabInvoiceConfResultBean();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		try {
			bean.setDataList(labInvoiceConfService.getTenderList());
			if (bean.getDataList().size() > 0) {
				String fName = "/Lab_Invoice_Confirmation.xls";
				String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("List", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Vendor Code","Invoice No","Vessel","Voyage","Port","Date","Vendor","Lab Analysis Type","Vendor Fee","Bunker Confirmation","PO Status");//"Vendor Currency",
					Context context = new Context();
					context.putVar("bunkerList", bean.getDataList());
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,bean.getDataList(),"porefNo,inv,vessel,voyage,port,vendorDate,vendor,type,vendorFee,bunkerconfNumber,remarks", os);//,currencyCode
					bean.setSuccess(true);
				} catch (Exception e) {
					bean.setSuccess(false);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}*/
	

}
