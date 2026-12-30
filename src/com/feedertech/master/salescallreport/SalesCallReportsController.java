package com.feedertech.master.salescallreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.dashboardscreen.DashBoardResultBean;



@RestController
@RequestMapping(value = "api/salesCallReports")
public class SalesCallReportsController {
	
	@Autowired
	private SalesCallReportsService objBookingReportService;
	
	@RequestMapping(value="/list", method = RequestMethod.POST)
	
	public @ResponseBody List<SalesCallReportsBean> getList() throws CustomException{
		List<SalesCallReportsBean> bean = new ArrayList<SalesCallReportsBean>();
		
		try{
			
			bean = objBookingReportService.getList();
			
		}catch(Exception e){
			
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping(value="/searchonhireDtl", method = RequestMethod.POST)
	public@ResponseBody SalesCallReportsResultBean searchportDtl(@RequestBody SalesCallReportsBean objBookingReportBean)throws Exception{
		SalesCallReportsResultBean objBookingReportResultBean = new SalesCallReportsResultBean();
		objBookingReportResultBean.setSearchList(objBookingReportService.searchportDtl(objBookingReportBean));
		objBookingReportResultBean.setSuccess(true);
		return objBookingReportResultBean;

	}
	
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody SalesCallReportsResultBean getExcelReportExportList(
			@RequestBody SalesCallReportsBean objBookingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		SalesCallReportsResultBean objBookingReportResultBean = new SalesCallReportsResultBean();
		List<SalesCallReportsBean> bean = new ArrayList<SalesCallReportsBean>();
		try {
	//		//System.out.println("List Of  fee excel");
			objBookingReportResultBean.setSearchList(objBookingReportService.searchportDtl(objBookingReportBean));
			bean = objBookingReportService.getList();
			objBookingReportService.excellExport(objBookingReportResultBean, objBookingReportBean,ConfigurationProps.exportFilesPath) ;

			objBookingReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//System.out.println(e);

		}
		return objBookingReportResultBean;
	}
	
	@RequestMapping("/getDrpdownlist")
	public SalesCallReportsResultBean getDrpdownlist() {
		
		SalesCallReportsResultBean ResultBean = new SalesCallReportsResultBean();
		
		ResultBean=objBookingReportService.getDrpdownlist();

		return ResultBean;
	}
	
	@RequestMapping(value = "/donutList", method = RequestMethod.POST)
	public @ResponseBody List<DashBoardResultBean> getdonutList(@RequestBody SalesCallReportsBean objBookingReportBean) {
		//System.out.println("Get Donut list...");

		List<DashBoardResultBean> list2 = new ArrayList<>();
		
		list2=objBookingReportService.getdonutList(objBookingReportBean);

		return list2;
	}
	

}
