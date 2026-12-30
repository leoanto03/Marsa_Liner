package com.feedertech.operation.report.voyageCostingOptimized;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCosting.VoyageCostingResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "voyageCostingOptmzd")
public class VoyageCostingControllerOptmzd {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageCostingController.class);

	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
	
	@Autowired
	VoyageCostingDAOOptmzd VoyageCostingDAO;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/refreshCosting")
	public @ResponseBody VoyageCostingResultBean refreshCosting(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, 
			@RequestParam("writeExcelCheck") boolean writeExcelCheck, HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			
			String service=VoyageCostingDAO.getService(voyage);
			
			if(!service.equals("KJU") && !service.equals("UAE-UMQ")){	
				String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("Refresh Port Tariff calculation start"+timeStamp);
				//if (writeExcelCheck) {
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, false);	
				//}		
				timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("Refresh Port Tariff calculation end"+timeStamp);
				String timeStampTariff = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("Refresh Data start"+timeStampTariff);
				PortTariffDetailsService.refreshdata(objlist,vessel, voyage);
				timeStampTariff = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("Refresh Data end"+timeStampTariff);
			}
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}

	@RequestMapping(value = "/exportExcelOptmzd")
	public @ResponseBody VoyageCostingResultBeanOptmzd exportExcel(@RequestParam("voyage") String voyage, @RequestParam("revenueParam") String revenueParam, HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBeanOptmzd objVoyageCostingResultBean = new VoyageCostingResultBeanOptmzd();
		String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
		try {
			System.out.println("exportExcel start"+timeStamp);
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img"); 
			String fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, imgPath, voyage, revenueParam, "NO");
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("exportExcel end"+timeStamp);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT TO EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objVoyageCostingResultBean;
	}

	// "Export Voyage Performance" — used by the Voyage Financial Report screen.
	// In Phase 1 this returns the same workbook content as /exportExcelOptmzd
	// under a separate filename (VoyagePerformance-{voyage}.xlsx) so the new
	// button works end-to-end without affecting the existing Export-to-Excel
	// download. Subsequent phases will customise the produced workbook
	// (Freight Manifest sheet, OPS Remarks sheet, Pending BL sheet, and
	// proforma values from Pre-Voyage Estimation).
	@RequestMapping(value = "/exportVoyagePerformance")
	public @ResponseBody VoyageCostingResultBeanOptmzd exportVoyagePerformance(@RequestParam("voyage") String voyage, @RequestParam("revenueParam") String revenueParam, HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBeanOptmzd objVoyageCostingResultBean = new VoyageCostingResultBeanOptmzd();
		String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
		try {
			System.out.println("exportVoyagePerformance start"+timeStamp);
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			String fileName = VoyageCostingServiceOptmzd.exportVoyagePerformance(ConfigurationProps.exportFilesPath, imgPath, voyage, revenueParam, "NO");
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("exportVoyagePerformance end"+timeStamp);
		} catch (Exception e) {
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT VOYAGE PERFORMANCE");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return objVoyageCostingResultBean;
	}
	
	 @RequestMapping(value = "/frighttaxExcelExport")
		public @ResponseBody VoyageCostingResultBeanOptmzd frighttaxExcelExport(@RequestParam("voyage") String voyage, 
				HttpServletRequest request, HttpServletResponse response) throws Exception {
		 VoyageCostingResultBeanOptmzd objfrighttaxResultBean = new VoyageCostingResultBeanOptmzd();
			try {

				VoyageCostingServiceOptmzd.frighttaxExcelExport(ConfigurationProps.exportFilesPath, voyage );

				objfrighttaxResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				objfrighttaxResultBean.setSuccess(false);
				throw new CustomException();
				
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F0199","","FRIGHT TAX BREAKUP EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objfrighttaxResultBean;
		}
	 
	 
	 @RequestMapping(value = "/rebateExcelExport")
		public @ResponseBody VoyageCostingResultBeanOptmzd rebateExcelExport(@RequestParam("voyage") String voyage, 
				HttpServletRequest request, HttpServletResponse response) throws Exception {
		 VoyageCostingResultBeanOptmzd objfrighttaxResultBean = new VoyageCostingResultBeanOptmzd();
			try {

				VoyageCostingServiceOptmzd.rebateExcelExport(ConfigurationProps.exportFilesPath, voyage );

				objfrighttaxResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				objfrighttaxResultBean.setSuccess(false);
				throw new CustomException();
				
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F0199","","REBATE CALCULATION BREAKUP");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objfrighttaxResultBean;
		}
	 
	 
	 @RequestMapping(value = "/bunkerConsumptionExportExcel")
		public @ResponseBody VoyageCostingResultBeanOptmzd exportBunkerConsumptionExport(@RequestParam("voyage") String voyage, 
				HttpServletRequest request, HttpServletResponse response) throws Exception {
		 VoyageCostingResultBeanOptmzd objbunkerConsumptionResultBean = new VoyageCostingResultBeanOptmzd();
			try {

				VoyageCostingServiceOptmzd.exportBunkerConsumptionExport(ConfigurationProps.exportFilesPath, voyage );

				objbunkerConsumptionResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				objbunkerConsumptionResultBean.setSuccess(false);
				throw new CustomException();
				
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F0199","","BUNKER CONSUMPTION");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objbunkerConsumptionResultBean;
		}
	 
	 
	
}
