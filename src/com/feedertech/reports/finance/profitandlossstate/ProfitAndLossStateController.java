package com.feedertech.reports.finance.profitandlossstate;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/profitlossstate")
public class ProfitAndLossStateController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProfitandLossController.class);

	@Autowired
	ProfitAndLossStateService objProfitAndLossService;

	@RequestMapping("/getWeeklist")
	public @ResponseBody List<ProfitAndLossStateBean> getWeekList() throws CustomException {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objProfitAndLossService.getWeekList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping("/getWeeklistmonthwise")
	public @ResponseBody List<ProfitAndLossStateBean> getWeeklistmonthwise(@RequestParam ("month") String vessel) throws CustomException {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objProfitAndLossService.getWeeklistmonthwise(vessel);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	
	@RequestMapping("/getVesselList")
	public @ResponseBody List<ProfitAndLossStateBean> getVesselList(@RequestBody ProfitAndLossStateBean bean) throws CustomException {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objProfitAndLossService.getVesselList(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping("/getSectorlist" )
	public @ResponseBody List<ProfitAndLossStateBean> getSectorList(@RequestBody ProfitAndLossStateBean bean) throws CustomException {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objProfitAndLossService.getSectorList(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping("/getSectorlistall" )
	public @ResponseBody List<ProfitAndLossStateBean> getSectorlistall() throws CustomException {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objProfitAndLossService.getSectorlistall(); 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	
	@RequestMapping("/getvoyagelist")
	public @ResponseBody List<ProfitAndLossStateBean> generatePLReport(@RequestBody ProfitAndLossStateBean bean) throws CustomException {
		List<ProfitAndLossStateBean> lBalanceSheetList = new ArrayList<>();
		try {
			lBalanceSheetList = objProfitAndLossService.getvoyagelist(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}
	
	@RequestMapping("/getvoyagelistsectorwise")
	public @ResponseBody List<ProfitAndLossStateBean> generatePLReportwise(@RequestParam ("vesselcode") String vessel) throws CustomException {
		List<ProfitAndLossStateBean> lBalanceSheetList = new ArrayList<>();
		try {
			lBalanceSheetList = objProfitAndLossService.getvoyagelistsectorwise(vessel);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}
	
	

	
	/*@RequestMapping(value ="/viewPLcompExcel" ) 
	public @ResponseBody ProfitLossStateResultBean generaterevandcostDetails(@RequestBody ProfitAndLossStateBean bean)
	      throws CustomException {
		ProfitLossStateResultBean objFinalLoadingSummaryResultBean = new ProfitLossStateResultBean();
		try {
			objFinalLoadingSummaryResultBean = objProfitAndLossService.getviewreportcomp(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}*/
	
	@RequestMapping("/exportPLExcel")
	public @ResponseBody boolean exportPLExcel(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLExcel(ConfigurationProps.exportFilesPath, objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@RequestMapping("/exportPLsectorcompExcel")
	public @ResponseBody boolean exportPLsectorcompExcel(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLsectorcompExcel(ConfigurationProps.exportFilesPath, objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@RequestMapping("/exportPLsectorcompExcelCumulative")
	public @ResponseBody boolean exportPLsectorcompExcelCum(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLsectorcompExcelCumulative(ConfigurationProps.exportFilesPath, objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	
	@RequestMapping("/viewPLcompExcel")
	public @ResponseBody ProfitLossStateResultBean viewPLExcel(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		ProfitLossStateResultBean resultBean = new ProfitLossStateResultBean();
		try {
			//isSuccess = objProfitAndLossService.exportPLsectorcompExcel(objProfitAndLossBean);
			resultBean= objProfitAndLossService.viewPLExcel(objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return resultBean;
	}
	
	@RequestMapping("/countcheck")
	public @ResponseBody ProfitLossStateResultBean countcheck(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		ProfitLossStateResultBean resultBean = new ProfitLossStateResultBean();
		try {
			//isSuccess = objProfitAndLossService.exportPLsectorcompExcel(objProfitAndLossBean);
			resultBean= objProfitAndLossService.countcheck(objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return resultBean;
	}
	
	@RequestMapping("/closeaccount")
	public @ResponseBody ProfitLossStateResultBean save(@RequestBody ProfitAndLossStateBean objAccountingYearCloseBean) throws CustomException {

		ProfitLossStateResultBean objAccountingYearCloseResultBean;
		Object isSuccess;
		try {

			objAccountingYearCloseResultBean = new ProfitLossStateResultBean();

			objAccountingYearCloseResultBean = objProfitAndLossService.save(objAccountingYearCloseBean);

		} catch (Exception e) {
			//LOGGER.error("error on closing account" + e);
			throw new CustomException();
		}

		return objAccountingYearCloseResultBean;

	}
	
	
	@RequestMapping("/exportPLExcelvoyage")
	public @ResponseBody boolean exportPLExcelvoyage(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLExcelvoyage(ConfigurationProps.exportFilesPath, objProfitAndLossBean); 

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@RequestMapping("/exportPLExcelvoyagewise")
	public @ResponseBody boolean exportPLExcelvoyagewise(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLExcelvoyagewise(ConfigurationProps.exportFilesPath, objProfitAndLossBean); 

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	
	@RequestMapping("/countcheckaccount")
	public @ResponseBody ProfitLossStateResultBean countcheckaccount(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		ProfitLossStateResultBean resultBean = new ProfitLossStateResultBean();
		try {
			//isSuccess = objProfitAndLossService.exportPLsectorcompExcel(objProfitAndLossBean);
			resultBean= objProfitAndLossService.countcheckaccount(objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return resultBean;
	}
	
	@RequestMapping("/countcheckaccountvoyage")
	public @ResponseBody ProfitLossStateResultBean countcheckaccountvoyage(@RequestBody ProfitAndLossStateBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		ProfitLossStateResultBean resultBean = new ProfitLossStateResultBean();
		try {
			//isSuccess = objProfitAndLossService.exportPLsectorcompExcel(objProfitAndLossBean);
			resultBean= objProfitAndLossService.countcheckaccountvoyage(objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return resultBean;
	}
	

	/*RequestMapping("/generatePLReport")
	public @ResponseBody List<ProfitAndLossBean> generatePLReport(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReport(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generatePLReportNew")
	public @ResponseBody ProfitLossResultBean generatePLReportNew(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		ProfitLossResultBean objProfitLossResultBean = new ProfitLossResultBean();
		try {
			objProfitLossResultBean = objProfitAndLossService.generatePLReportNew(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objProfitLossResultBean;
	}
	
	
	@RequestMapping("/generatePLReportDtl")
	public @ResponseBody List<ProfitAndLossBean> generatePLReportDtl(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReportDtl(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generatePLReportAHDtl")
	public @ResponseBody List<ProfitAndLossBean> generatePLReportAHDtl(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReportAHDtl(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	*/
	
	

}

