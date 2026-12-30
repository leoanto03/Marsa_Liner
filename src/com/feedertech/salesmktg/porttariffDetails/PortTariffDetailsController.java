package com.feedertech.salesmktg.porttariffDetails;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCosting.VoyageCostingDAO;
import com.feedertech.operation.report.voyageCosting.VoyageCostingResultBean;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;

@Controller
@RequestMapping(value = "app/portTariffDetails")
public class PortTariffDetailsController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortTariffDetailsController.class);

	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	VoyageCostingDAO VoyageCostingDAO;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody PortTariffDetailsResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getVessel(formCode));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/getportCostAmt")
	public @ResponseBody PortTariffDetailsBean getportCostAmt(@RequestParam("port") String port, @RequestParam("vesselID") String vesselID) {
		PortTariffDetailsBean objPortTariffDetailsBean = new PortTariffDetailsBean();
		try {
			objPortTariffDetailsBean= PortTariffDetailsService.getportCostAmt(port, vesselID);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objPortTariffDetailsBean;
	}
	
	
	@RequestMapping("/voyage")
	public @ResponseBody PortTariffDetailsResultBean getVoyage(@RequestBody String vessel) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getVoyage(vessel));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/port")
	public @ResponseBody PortTariffDetailsResultBean getPort(@RequestBody String voyage) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getPort(voyage));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/portSeq")
	public @ResponseBody PortTariffDetailsResultBean getPortSeq(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getPortSeq(bean.getVoyageCode(), bean.getPortCode()));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/vesseldetails")
	public @ResponseBody PortTariffDetailsResultBean getDetails(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getDetails(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/CalculationPortdetails")
	public @ResponseBody PortTariffDetailsResultBean getCalculationPortdetails(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setListData(PortTariffDetailsService.getNewPorttariff(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/testCalculation")
	public @ResponseBody PortTariffDetailsResultBean testCalculation(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.testCalculation(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody PortTariffDetailsResultBean doSearch(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlCalcTariffBean(PortTariffDetailsService.doSearch(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	
	@RequestMapping("/searchPortTariffCalcNew")
	public @ResponseBody PortTariffDetailsResultBean searchPortTariffCalcNew(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlCalcTariffBean(PortTariffDetailsService.searchPortTariffCalcNew(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	
	@RequestMapping("/insert")
	public @ResponseBody PortTariffDetailsResultBean insertPortTariff(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.insertPortTariff(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	
	@RequestMapping("/insertPortTariffCalc")
	public @ResponseBody PortTariffDetailsResultBean insertPortTariffCalc(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.insertPortTariffCalc(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/editDetails")
	public @ResponseBody PortTariffDetailsResultBean editDetails(@RequestBody String tariffcode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.editDetails(tariffcode));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}@RequestMapping("/editDetails1")
	public @ResponseBody PortTariffDetailsResultBean editDetails1(@RequestBody PortTariffDetailsBean obj) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.editDetails1(obj));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	
	@RequestMapping("/editDetailsNew")
	public @ResponseBody PortTariffDetailsResultBean editDetailsNew(@RequestBody String tariffcode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.editDetailsNew(tariffcode));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/getPortDetails")
	public @ResponseBody PortTariffDetailsResultBean getPortDetails(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getPortDetails(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/getPortDetailsOld")
	public @ResponseBody PortTariffDetailsResultBean getPortDetailsOld(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getPortDetailsOld(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody PortTariffDetailsResultBean updatePortTariff(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.updatePortTariff(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping("/updatePortTariffCalc")
	public @ResponseBody PortTariffDetailsResultBean updatePortTariffCalc(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.updatePortTariffCalc(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/deletePortTariff")
	public @ResponseBody boolean deletePortTariff(@RequestBody String code) throws CustomException {
		boolean delete = false;
		try {
			PortTariffDetailsService.deletePortTariff(code);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/deletePortTariffNew")
	public @ResponseBody boolean deletePortTariffNew(@RequestBody String code) throws CustomException {
		boolean delete = false;
		try {
			PortTariffDetailsService.deletePortTariffNew(code);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping(value = "/portTariffExcelExport")
	public @ResponseBody VoyageCostingResultBeanOptmzd portTariffExcelExport(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, @RequestParam("manaulCalcParam") String manaulCalcParam,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBeanOptmzd objVoyageCostingResultBean = new VoyageCostingResultBeanOptmzd();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			String fileName = PortTariffDetailExcelService.portTariffExcelExport(ConfigurationProps.exportFilesPath, voyage, vessel,manaulCalcParam, objlist);
			
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT PORT TARIFF");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/portTariffExcelExportApprove")
	public @ResponseBody VoyageCostingResultBean portTariffExcelExportApprove(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			//PortTariffDetailExcelService.portTariffExcelExportapprove(ConfigurationProps.exportFilesPath, voyage, vessel, objlist);

			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/portTariffExcelExportDA")
	public @ResponseBody VoyageCostingResultBean portTariffExcelExportDA(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, @RequestParam("port") String port,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		PortTariffDetailsBean PortTariffDetailsBeanObj = new PortTariffDetailsBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			PortTariffDetailsBeanObj=PortTariffDetailExcelService.portTariffExcelExportDA(ConfigurationProps.exportFilesPath, voyage, vessel,port, objlist);

			objVoyageCostingResultBean.setSuccess(true);
			objVoyageCostingResultBean.setAmount(PortTariffDetailsBeanObj.getAmount());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/refresh")
	public @ResponseBody VoyageCostingResultBean refresh(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			
			String service=VoyageCostingDAO.getService(voyage);
			
			/*if(!service.equals("KJU") && !service.equals("UAE-UMQ")){*/	
			objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, false);			
			PortTariffDetailsService.refreshdata(objlist,vessel, voyage);
			/*}*/
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/refreshCosting")
	public @ResponseBody VoyageCostingResultBean refreshCosting(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			
			String service=VoyageCostingDAO.getService(voyage);
			
			if(!service.equals("KJU") && !service.equals("UAE-UMQ")){	
				String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				 
				 System.out.println("Port Cost calculation start"+timeStamp);
			objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, false);			
			PortTariffDetailsService.refreshdata(objlist,vessel, voyage);
			
	           timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			 
			 System.out.println("Port Cost calculation end"+timeStamp);
			}
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/chargesData")
	public @ResponseBody PortTariffDetailsResultBean ChargesData(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, false);	
			objPortTariffDetailsResultBean.setlPortTariffBean(objlist);
			objPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPortTariffDetailsResultBean;
	}
/*	@RequestMapping(value = "/portTariffTest123")
	public @ResponseBody PortTariffDetailsResultBean portTariffTest123(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			@RequestParam("port") String port, @RequestParam("portseq") String portseq,	HttpServletRequest request, HttpServletResponse response)  {
		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			
			objPortTariffDetailsResultBean.setListData(PortTariffDetailExcelService.portTariffTest123(voyage, vessel,port,portseq));

			objPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
		}
		return objPortTariffDetailsResultBean;
	}
	*/

	@RequestMapping(value = "/portTariffTest")
	public @ResponseBody PortTariffDetailsResultBean portTariffTest(@RequestParam("acctHdCode") String acctHdCode,@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			@RequestParam("port") String port, @RequestParam("portseq") String portseq,@RequestParam("flag") String flag,@RequestParam("manaulCalcParam") String manaulCalcParam,	HttpServletRequest request, HttpServletResponse response)  {
		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			objPortTariffDetailsResultBean.setListData(PortTariffDetailExcelService.portTariffTest( flag,acctHdCode,voyage, vessel,port,portseq,manaulCalcParam));

			objPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
		}
		return objPortTariffDetailsResultBean;
	}
	@RequestMapping(value = "/portTariffTest1")
	public @ResponseBody PortTariffDetailsResultBean portTariffTest1(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			@RequestParam("port") String port, @RequestParam("portseq") String portseq,@RequestParam("expense1") String expense1,	HttpServletRequest request, HttpServletResponse response)  {
		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			  String str =expense1 ;
			   String expense = str.replace("@","&");

			objPortTariffDetailsResultBean.setListData(PortTariffDetailExcelService.portTariffTest1(voyage, vessel,port,portseq,expense));

			objPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
		}
		return objPortTariffDetailsResultBean;
	}
	
	@RequestMapping(value = "/portTariffTestNew")
	public @ResponseBody PortTariffDetailsResultBean portTariffTestNew(@RequestBody PortTariffDetailsBean bean)  {
		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			objPortTariffDetailsResultBean.setListData(PortTariffDetailExcelService.portTariffTestNew(bean));

			objPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
		}
		return objPortTariffDetailsResultBean;
	}
	
	
	
	@RequestMapping("/saveEstimate")
	public @ResponseBody PortTariffDetailsResultBean saveEstimate(@RequestBody CalcTariffBean tariffcode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean=PortTariffDetailsService.saveEstimate(tariffcode);
			 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping("/vesseldetailsNew")
	public @ResponseBody PortTariffDetailsResultBean getDetailsNew(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getDetailsNew(bean));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping("/vesselNew")
	public @ResponseBody PortTariffDetailsResultBean getVesselNew(@RequestParam("formCode") String formCode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getVesselNew(formCode));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/voyageNew")
	public @ResponseBody PortTariffDetailsResultBean getVoyageNew(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getVoyageNew(vesselCode));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

	@RequestMapping("/portNew")
	public @ResponseBody PortTariffDetailsResultBean getPortNew(@RequestBody String voyage) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.getPortNew(voyage));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	 
	@RequestMapping(value = "/portTariffCalcExcelExport")
	public @ResponseBody VoyageCostingResultBean portTariffCalcExcelExport(@RequestParam("tariffCode") String tariffCode ,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			PortTariffDetailExcelService.portTariffCalcExcelExport(ConfigurationProps.exportFilesPath, tariffCode,  objlist);

			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}

	
	@RequestMapping("/thcCalc")
	public @ResponseBody PortTariffDetailsResultBean doSearch(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlCalcTariffBean(PortTariffDetailsService.thcCalc(vessel, voyage));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping("/saveEstimateTHC")
	public @ResponseBody PortTariffDetailsResultBean saveEstimateTHC(@RequestBody CalcTariffBean tariffcode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean=PortTariffDetailsService.saveEstimateTHC(tariffcode);
			 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	
	@RequestMapping("/otherCostCalc")
	public @ResponseBody PortTariffDetailsResultBean otherCostCalc(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean.setlCalcTariffBean(PortTariffDetailsService.otherCostCalc(vessel, voyage));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping("/saveEstimateOtherCost")
	public @ResponseBody PortTariffDetailsResultBean saveEstimateOtherCost(@RequestBody CalcTariffBean tariffcode) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {
			bPortTariffDetailsResultBean=PortTariffDetailsService.saveEstimateOtherCost(tariffcode);
			 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	@RequestMapping(value = "/portTariffRefreshDA")
	public @ResponseBody PortTariffDetailsResultBean portTariffRefreshDA(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, @RequestParam("portCode") String port,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		PortTariffDetailsResultBean objVoyageCostingResultBean = new PortTariffDetailsResultBean();
		try {
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			objlist = PortTariffDetailExcelService.portTariffRefreshDA(voyage, vessel,port, objlist);
			objVoyageCostingResultBean.setlPortTariffBean(objlist);
			objVoyageCostingResultBean.setSuccess(true);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/checkShiftBooking")
	public @ResponseBody PortTariffDetailsResultBean checkShiftBooking(@RequestBody CalcTariffBean tariffcode) throws CustomException {
		boolean isSuccess = false;
		PortTariffDetailsResultBean estimatesResultBean = new PortTariffDetailsResultBean();
		try {
			estimatesResultBean = PortTariffDetailsService.checkShiftBooking(tariffcode,"");
			/*if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates Approved successfully!"+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Estimates Approved successfully!");
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates not Approved!"+estimatesResultBean.getMessage());
					else
				  estimatesResultBean.setMessage("Estimates not Approved !");
			}*/
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
}
