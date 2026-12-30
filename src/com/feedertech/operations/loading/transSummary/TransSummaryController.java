package com.feedertech.operations.loading.transSummary;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadResultBean;
import com.feedertech.operations.loading.transhipmentLoadingSummary.TransshipmentLoadingSummaryResultBean;

@RestController
@RequestMapping(value = "app/transSummary")
public class TransSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransSummaryController.class);
	@Autowired
	private TransSummaryService objTransSummaryService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/reportDesign")
	public @ResponseBody TransDischargeLoadResultBean reportDesign() throws CustomException {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

		try {
			transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transsummary.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transDischargeLoadResultBean;
	}

	@RequestMapping("/emails")
	public @ResponseBody TransSummaryBean getEmailData() throws CustomException {
		TransSummaryBean transSummaryBean = new TransSummaryBean();

		try {
			transSummaryBean = objTransSummaryService.getEmailData();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transSummaryBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody CommonUtilityResultBean getVoyage(@RequestBody String vessel) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objTransSummaryService.getVoyage(vessel));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getStackusageid")
	public @ResponseBody TransSummaryResultBean getStackusageid() throws CustomException{
		TransSummaryResultBean objTransSummaryResultBean = new TransSummaryResultBean();
		List<TransSummaryBean> stackususageidList = new ArrayList<>();
		//System.out.println(new Date());
		try {

			stackususageidList = objTransSummaryService.getStackusageid();			
			objTransSummaryResultBean.setStackusageid(stackususageidList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		//System.out.println(new Date());
		return objTransSummaryResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody TransSummaryResultBean getDischargeData(@RequestBody TransSummaryBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransSummaryDtlBean(objTransSummaryService.getDischargeData(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}
	
	@RequestMapping("/list1")
	public @ResponseBody TransSummaryResultBean getTSDLReport(@RequestBody TransSummaryBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransSummaryDtlBean(objTransSummaryService.getTSDLReport(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3457", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}
	
	
	@RequestMapping("/updateETA")
	public @ResponseBody TransSummaryResultBean updateETA(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		 
		try {

			transDischargeLoadResultBean.setTransSummaryDtlBean(objTransSummaryService.updateETA(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			transDischargeLoadResultBean.setSuccess(false);
			transDischargeLoadResultBean.setMessage("Unable to save date "+e.getMessage());
			//LOGGER.error("Error", e);
		}
		 
		return transDischargeLoadResultBean;
	}
	@RequestMapping("/updateActType")
	public @ResponseBody TransSummaryResultBean updateActType(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		 
		try {

			transDischargeLoadResultBean.setSuccess(objTransSummaryService.updateActType(bean));
 		} catch (Exception e) {
			transDischargeLoadResultBean.setSuccess(false);
			transDischargeLoadResultBean.setMessage("Unable to save date "+e.getMessage());
			//LOGGER.error("Error", e);
		}
		 
		return transDischargeLoadResultBean;
	}
	
	
	

	@RequestMapping("/pendalloca")
	public @ResponseBody TransSummaryResultBean getPendingAllocationData(@RequestBody TransSummaryBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransSummaryDtlBean(objTransSummaryService.getPendingAllocationData(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	@RequestMapping("/transSummary")
	public @ResponseBody TransSummaryResultBean getTransSummary(@RequestBody TransSummaryBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransSummaryBean(objTransSummaryService.getTransSummary(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	@RequestMapping("/insert")
	public @ResponseBody TransSummaryResultBean insertBooking(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setMessage(objTransSummaryService.insertBooking(bean.getTransSummaryBean(), bean.getTransbean(),
					ConfigurationProps.exportFilesPath));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			transDischargeLoadResultBean.setSuccess(false);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	@RequestMapping("/insertStackUsage")
	public @ResponseBody TransSummaryResultBean insertStackUsage(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transDischargeLoadResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setMessage(objTransSummaryService.insertStackUsage(bean.getTransSummaryBean(), bean.getTransbean()));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			transDischargeLoadResultBean.setSuccess(false);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}
	@RequestMapping("/update1")
	public @ResponseBody boolean update1(@RequestBody TransSummaryBean  bean) {
		boolean isSuccess = false;

		try {

			objTransSummaryService.update1(bean);
			isSuccess = true;
		} catch (Exception e) {
		  e.printStackTrace();
		}
		 
		return isSuccess;
	}
	@RequestMapping("/exportCSVcheck")
	public @ResponseBody TransSummaryResultBean exportCSVcheck(@RequestBody TransSummaryBean bean) throws CustomException {
		TransSummaryResultBean objBean = new TransSummaryResultBean();
		try {

			 objBean = objTransSummaryService.exportCSVcheck(bean);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}
	@RequestMapping("/exportCSV")
	public @ResponseBody TransshipmentLoadingSummaryResultBean exportCSV(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.exportCSV(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);

if(sFileName.startsWith("@")) {
				objBean.setFileName(sFileName);
			}

			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/exportLoadlistCSV")
	public @ResponseBody TransshipmentLoadingSummaryResultBean exportLoadlistCSV(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.exportLoadListCSV(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/manifestfile")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getmanifestFile(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.getmanifestFile(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/tblfile")
	public @ResponseBody TransshipmentLoadingSummaryResultBean generateTransSummaryexcel(@RequestBody TransSummaryBean bean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.generateTransSummaryexcel(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/loadtblfile")
	public @ResponseBody TransshipmentLoadingSummaryResultBean generateLoadTransSummaryexcel(@RequestBody TransSummaryBean bean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.generateLoadTransSummaryexcel(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}
	@RequestMapping("/traceDischargeFiling")
	public @ResponseBody TransshipmentLoadingSummaryResultBean traceDischargeFiling(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.traceDischargeFiling(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}
	
	@RequestMapping("/traceLoadFiling")
	public @ResponseBody TransshipmentLoadingSummaryResultBean traceLoadFiling(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransSummaryService.traceLoadFiling(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}
	
	// insert via pdf
			@RequestMapping("/uploadpdffile")
			public @ResponseBody TransSummaryBean uploadPdfFile(MultipartFile file) throws CustomException {
				TransSummaryBean TransSummaryBean = new TransSummaryBean();
				try {
					if (!file.isEmpty()) {
						String fileName = file.getOriginalFilename();
						if (fileName.endsWith("pdf")) {
							TransSummaryBean = (objTransSummaryService.uploadPdfFile(file));
							String fName = fileName.substring(0,8);
							TransSummaryBean.setFilename(fName);

						} else {
							TransSummaryBean.setSuccess(false);
							System.out.println("Not a valid file format");
						}
						//TransSummaryBean.setFilename(fileName);

					} else {
						TransSummaryBean.setSuccess(false);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				return TransSummaryBean;
			}
			
			
			// excel
					@RequestMapping(value = "/downloadPortInvoice", method = RequestMethod.POST)
					public @ResponseBody TransSummaryBean exportExcel(@RequestBody TransSummaryBean objWholeData, HttpServletRequest request,
							HttpServletResponse response) throws CustomException {
						TransSummaryBean reportBuilderResultBean = new TransSummaryBean();
						try {
							objTransSummaryService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
							reportBuilderResultBean.setSuccess(true);
						} catch (Exception e) {
							e.printStackTrace();
						}
						return reportBuilderResultBean;
					}
					
					@RequestMapping("/checkPortRotation")
					public @ResponseBody TransSummaryBean checkPortRotation(@RequestBody TransSummaryBean bean) {
						TransSummaryBean TransSummaryBean = new TransSummaryBean();		
						try {

							TransSummaryBean = objTransSummaryService.checkPortRotation(bean);
						} catch (Exception e) {
							//LOGGER.error("Error", e);
						}
						return TransSummaryBean;
					}
}
