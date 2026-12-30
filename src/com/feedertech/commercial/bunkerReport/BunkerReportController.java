package com.feedertech.commercial.bunkerReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jxl.write.WritableWorkbook;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;

@RestController
@RequestMapping("app/bunkerReport")
public class BunkerReportController {

	@Autowired
	BunkerReportService bunkerReportService;
	
	@Autowired
	ExportLogDAO exportdao;

	@RequestMapping("/getBunkerCostHeaders")
	public BunkerReportResultBean getBunkerHeaderForCost(HttpServletRequest request,
			HttpServletResponse response) {
		ServletContext context =request.getServletContext();
		BunkerReportResultBean bunkerReportResultBean = new BunkerReportResultBean();
		try {
			bunkerReportResultBean.setReportHeaderList(XmlDomParser.getReportHeader(context, "bunkerReportHeader.xml"));
			bunkerReportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bunkerReportResultBean.setSuccess(false);
		}

		return bunkerReportResultBean;
	}

	@RequestMapping("/getBunkerQtyHeaders")
	public BunkerReportResultBean getBunkerHeaderForQty(HttpServletRequest request,
			HttpServletResponse response) {
		ServletContext context =request.getServletContext();
		BunkerReportResultBean bunkerReportResultBean = new BunkerReportResultBean();
		try {
			bunkerReportResultBean.setReportHeaderList(XmlDomParser.getReportHeader(context, "bunkerQty.xml"));
			bunkerReportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bunkerReportResultBean.setSuccess(false);
		}

		return bunkerReportResultBean;
	}

	@RequestMapping("/getBunkerCostValues")
	public BunkerReportResultBean getBunkerCostList(@RequestBody BunkerReportDTOBean bunkerReportDTOBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setBunkerList(bunkerReportService.getBunkerCostList(bunkerReportDTOBean.getReportHeaderList(),bunkerReportDTOBean.getFinYear()));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/exportBunkerCostValues")
	public BunkerReportResultBean exportBunkerCostValues(@RequestBody BunkerReportDTOBean bunkerReportDTOBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		List<BunkerReportBean> lBunkerReportList = new ArrayList<BunkerReportBean>();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		
		
		String Formcode = "F0356";
		String Exporttype=".xls";
		String ExportName="lBunkerReportList";
		
		try {
			lBunkerReportList=bunkerReportService.getBunkerCostList(bunkerReportDTOBean.getReportHeaderList(),bunkerReportDTOBean.getFinYear());
			Date date = new Date();
			if (lBunkerReportList.size() > 0) {
				String fName = "/bunkerRate.xls";
				String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Supplier","Vessel","Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec","Total");
					Context context = new Context();
					context.putVar("lBunkerReportList", lBunkerReportList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,lBunkerReportList,"supplierName,vesselName,jan,feb,mar,apr,may,jun,jul,aug,sep,oct,nov,dec,total", os);
					reportResultBean.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
				} catch (Exception e) {
					reportResultBean.setSuccess(false);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return reportResultBean;
	}
 	 @RequestMapping(value = "/getBunkerQtyValues", method = RequestMethod.POST)	 
	public  BunkerReportResultBean getBunkerQtyValues(@RequestBody BunkerReportDTOBean bunkerReportDTOBean )  {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setBunkerList(bunkerReportService.getBunkerQtyList(bunkerReportDTOBean.getReportHeaderList(),bunkerReportDTOBean.getFinYear()));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
 	
 	@RequestMapping("/exportBunkerQtyValues")
	public BunkerReportResultBean exportBunkerQtyValues(@RequestBody BunkerReportDTOBean bunkerReportDTOBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		List<BunkerReportBean> lBunkerQtyList = new ArrayList<BunkerReportBean>();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		
		
		String Formcode = "F0355";
		String Exporttype=".xls";
		String ExportName="lBunkerReportList";
		
		try {
			lBunkerQtyList=bunkerReportService.getBunkerQtyList(bunkerReportDTOBean.getReportHeaderList(),bunkerReportDTOBean.getFinYear());
			Date date = new Date();
			if (lBunkerQtyList.size() > 0) {
				String fName = "/bunkerQty.xls";
				String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Supplier","Vessel","Port","Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec","Total");
					Context context = new Context();
					context.putVar("lBunkerReportList", lBunkerQtyList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,lBunkerQtyList,"supplierName,vesselName,port,jan,feb,mar,apr,may,jun,jul,aug,sep,oct,nov,dec,total", os);
					reportResultBean.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
				} catch (Exception e) {
					reportResultBean.setSuccess(false);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return reportResultBean;
	}
	@RequestMapping(value = "/getBunkerPlattsRateValues" , method = RequestMethod.POST)
	public BunkerReportResultBean getBunkerPlattsRateValues(@RequestParam String year,@RequestParam String port) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setBunkerList(bunkerReportService.getBunkerPlattsRateValues(year,port));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerRegionReportValues")
	public @ResponseBody BunkerReportResultBean getBunkerRegionReportValues(@RequestParam("year") String year, @RequestParam("bunkerType") String bunkerType) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setBunkerList(bunkerReportService.getBunkerRegionReportValues(year,bunkerType));
		reportResultBean.setBunkerRateList(bunkerReportService.getBunkerRegionReportRateValues(year, bunkerType));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	//export excel
		@RequestMapping(value = "/exportRegionWiseBunkerForQty", method = RequestMethod.POST)
		public @ResponseBody boolean exportRegionWiseBunkerForQty(@RequestParam("year") String year, @RequestParam("bunkerType") String bunkerType,
				HttpServletRequest request, HttpServletResponse response) {
			boolean isSuccess = false;
			try {

				isSuccess = bunkerReportService.exportRegionWiseBunkerForQty(ConfigurationProps.exportFilesPath, year, bunkerType);
			}catch(Exception e){
				e.printStackTrace();
			}
			return isSuccess;
		}
		
		//export excel
	   @RequestMapping(value = "/exportRegionWiseBunkerForUSD", method = RequestMethod.POST)
				public @ResponseBody boolean exportRegionWiseBunkerForUSD(@RequestParam("year") String year, @RequestParam("bunkerType") String bunkerType,
						HttpServletRequest request, HttpServletResponse response) {
					boolean isSuccess = false;
					try {

						isSuccess = bunkerReportService.exportRegionWiseBunkerForUSD(ConfigurationProps.exportFilesPath, year, bunkerType);
					}catch(Exception e){
						e.printStackTrace();
					}
					return isSuccess;
				}
	
	@RequestMapping("/getBunkerRegionQtyValues" )
	public @ResponseBody BunkerReportResultBean getBunkerRegionQtyValues(@RequestParam String year, @RequestParam("bunkerType") String bunkerType) {
		System.out.println("year :"+year);
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.getFoBunkerRptValues(year, bunkerType));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerRateGarphValues" )
	public @ResponseBody BunkerReportResultBean getBunkerRateGarphValues(@RequestParam String year,@RequestParam String port,@RequestParam String portIsoCode,
			@RequestParam String bunkerType) {
		System.out.println("year :"+year);
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.getBunkerRateGarphValues(year,port,portIsoCode,bunkerType));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerQtySupplierWise" )
	public @ResponseBody BunkerReportResultBean getBunkerQtySupplierWise(@RequestParam String year, @RequestParam String bunkerType) {
		System.out.println("year :"+year);
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.getBunkerQtySupplierWise(year, bunkerType));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping("/getBunkerRateSupplierWise" )
	public @ResponseBody BunkerReportResultBean getBunkerRateSupplierWise(@RequestParam String year, @RequestParam String bunkerType) {
		System.out.println("year :"+year);
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.getBunkerRateSupplierWise(year, bunkerType));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	}
	
	@RequestMapping(value = "/bunkerVesselReportGraphVal")
	public @ResponseBody   BunkerReportResultBean bunkerVesselReportGraphVal(@RequestBody BunkerReportBean bunkerReportBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.bunkerVesselReportGraphVal(bunkerReportBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	 
	}
	
	@RequestMapping(value = "/bunkerVesselFoRateGraph")
	public @ResponseBody   BunkerReportResultBean bunkerVesselFoRateGraph(@RequestBody BunkerReportBean bunkerReportBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.bunkerVesselFoRateGraph(bunkerReportBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	 
	}
	
	@RequestMapping(value = "/bunkerVesselRateGraph")
	public @ResponseBody   BunkerReportResultBean bunkerVesselRateGraph(@RequestBody BunkerReportBean bunkerReportBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.bunkerVesselRateGraph(bunkerReportBean));
		reportResultBean.setSuccess(true);
		return reportResultBean;
	 
	}
	
	@RequestMapping("/vessel")
	public @ResponseBody BunkerReportResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		BunkerReportResultBean objBean = new BunkerReportResultBean();

		try {
			objBean = bunkerReportService.getvessel(formCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@RequestMapping(value = "/getBunkerConsumptionValues")
	public @ResponseBody   BunkerReportResultBean bunkerConsumptionValues(@RequestBody BunkerReportBean bunkerReportBean) {
		BunkerReportResultBean reportResultBean = new BunkerReportResultBean();
		reportResultBean.setChartBean(bunkerReportService.bunkerConsumptionValues(bunkerReportBean));
		/*for(int i=0;i<reportResultBean.getChartBean().getlFinalList().size();i++){
			String k = reportResultBean.getChartBean().getlFinalList().get(i)
		}*/
		reportResultBean.setSuccess(true);
		return reportResultBean;
	 
	}

	
}
