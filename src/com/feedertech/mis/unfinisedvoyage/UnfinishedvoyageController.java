package com.feedertech.mis.unfinisedvoyage;




import java.util.Date;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/unfinisedvoyagereport")
public class UnfinishedvoyageController {
	
	@Autowired
	private UnfinishedvoyageService UnfinisedvoyageReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value ="/viewReport" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generaterevandcostDetails(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.getrevandcostDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","View Report");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	
	
	@RequestMapping(value ="/viewReportrevenue" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generateviewrevDetails(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.getviewrevDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3772","","Income");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value ="/viewReportrevenuesummary" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generateviewReportrevenuesummary(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.generateviewReportrevenuesummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","View Revenue Summary");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value ="/viewReportcostsummary" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generateviewReportcostsummary(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.generateviewReportcostsummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","View Cost Summary");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	
	@RequestMapping(value ="/viewReportcost" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generateviewcostDetails(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.getviewcostDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3772","","View Cost");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	
	@RequestMapping(value ="/viewReportincome" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean generateviewincomeDetails(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.generateviewincomeDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3766","","Income");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	
	@RequestMapping(value ="/viewReportexpense" , method = RequestMethod.POST)
	public @ResponseBody UnfinishedvoyageResultBean getviewexpenseDetails(@RequestBody UnfinishedvoyageBean bean)
	      throws CustomException {
		UnfinishedvoyageResultBean objFinalLoadingSummaryResultBean = new UnfinishedvoyageResultBean();
		try {
			objFinalLoadingSummaryResultBean = UnfinisedvoyageReportService.getviewexpenseDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3766","","Expense");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	
	@RequestMapping(value = "/getSubReportrevenue")
	public @ResponseBody UnfinishedvoyageResultBean getSubReportrevenue(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean=UnfinisedvoyageReportService.getSubReportrevenue(expensesBean);
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	@RequestMapping(value = "/getSubReportrevenuecomp")
	public @ResponseBody UnfinishedvoyageResultBean getSubReportrevenuecomp(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean=UnfinisedvoyageReportService.getSubReportrevenuecomp(expensesBean);
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	@RequestMapping(value = "/getSubReportcost")
	public @ResponseBody UnfinishedvoyageResultBean getSubReportcost(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean=UnfinisedvoyageReportService.getSubReportcost(expensesBean); 
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	@RequestMapping(value = "/getSubReportcostcomp")
	public @ResponseBody UnfinishedvoyageResultBean getSubReportcostcomp(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean=UnfinisedvoyageReportService.getSubReportcostcomp(expensesBean); 
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	
	@RequestMapping(value = "/getSubReport")
	public  @ResponseBody UnfinishedvoyageResultBean getSubReport(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean.setSubReport(UnfinisedvoyageReportService.getSubReport(expensesBean)); 
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	@RequestMapping(value = "/getSubReportuf")
	public  @ResponseBody UnfinishedvoyageResultBean getSubReportuf(@RequestBody UnfinishedvoyageBean expensesBean) {
		UnfinishedvoyageResultBean expensesResultBean = new UnfinishedvoyageResultBean();
		try {
			expensesResultBean.setSubReport(UnfinisedvoyageReportService.getSubReportuf(expensesBean));  
			expensesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error in getSubReport", e);
		}
		return expensesResultBean;
	}
	
	 @RequestMapping("/generateExcelReportComp")
		public @ResponseBody UnfinishedvoyageResultBean generateExcelReportComp(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
			try {
				Random r = new Random();
				String number = String.valueOf(r.nextInt()).substring(1, 3);
				//objRequestBean.setNumber(number);
				UnfinisedvoyageReportService.generateExcelReportComp(objRequestBean, ConfigurationProps.exportFilesPath, number); 
				objresultBean.setFileName("Completedvoyage_Report" + number + ".xlsx");
				objresultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			}finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(beanLog,"F3766","","Export");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objresultBean;
		}
	 
	 
	 @RequestMapping("/generateExcelReportuf")
		public @ResponseBody UnfinishedvoyageResultBean generateExcelReportuf(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
			try {
				Random r = new Random();
				String number = String.valueOf(r.nextInt()).substring(1, 3);
				//objRequestBean.setNumber(number);
				UnfinisedvoyageReportService.generateExcelReportuf(objRequestBean, ConfigurationProps.exportFilesPath, number); 
				objresultBean.setFileName("Unfinishedvoyage_Report" + number + ".xlsx");
				objresultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			}finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(beanLog,"F3772","","Export");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objresultBean;
		}
	
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody UnfinishedvoyageResultBean generateExcelReport(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			UnfinisedvoyageReportService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number); 
			objresultBean.setFileName("Unfinishedvoyage_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
	
	@RequestMapping("/generateExcelSummaryReport")
	public @ResponseBody UnfinishedvoyageResultBean generateExcelSummaryReport(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			UnfinisedvoyageReportService.generateExcelSummaryReport(objRequestBean, ConfigurationProps.exportFilesPath, number); 
			objresultBean.setFileName("Unfinishedvoyage_Summary_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
	
	@RequestMapping("/generateExcelrevenuesummary")
	public @ResponseBody UnfinishedvoyageResultBean generateExcelrevenuesummary(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			UnfinisedvoyageReportService.generateExcelrevenuesummary(objRequestBean, ConfigurationProps.exportFilesPath, number); 
			objresultBean.setFileName("ROB_Revenue_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","Summary/Export Excel Revenue");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
	
	@RequestMapping("/generateExcelcostsummary")
	public @ResponseBody UnfinishedvoyageResultBean generateExcelcostsummary(@RequestBody UnfinishedvoyageBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		UnfinishedvoyageResultBean objresultBean = new UnfinishedvoyageResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			UnfinisedvoyageReportService.generateExcelcostsummary(objRequestBean, ConfigurationProps.exportFilesPath, number); 
			objresultBean.setFileName("ROB_Cost_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3721","","Summary/Export Excel Cost");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
	
	@RequestMapping("/saverevenue")
	public @ResponseBody UnfinishedvoyageResultBean saverevenue(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			String name="Unfinishedvoyage_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getCloseDate(),bean.getCompany()));
			
			if(beand.getMessage().equalsIgnoreCase("")){
				beand.setSuccess(UnfinisedvoyageReportService.saverevenue(bean));
				}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	@RequestMapping("/saverevenuesum")
	public @ResponseBody UnfinishedvoyageResultBean saverevenuesum(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
		/*	Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			UnfinisedvoyageReportService.generateExcelrevenuesummary(bean1, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("ROB_Revenue_Report" + number + ".xlsx");*/
			String name="ROB_Revenue_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getCloseDate(),bean.getCompany()));
			if(beand.getMessage().equalsIgnoreCase("")){
			beand.setSuccess(UnfinisedvoyageReportService.saverevenuesum(bean));
			}
			


		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	@RequestMapping("/savecossum")
	public @ResponseBody UnfinishedvoyageResultBean savecossum(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
		/*	Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			UnfinisedvoyageReportService.generateExcelcostsummary(bean1, ConfigurationProps.exportFilesPath, number); 
			bean.setFileName("ROB_Cost_Report" + number + ".xlsx");*/
			String name="ROB_Cost_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getCloseDate(),bean.getCompany()));
			if(beand.getMessage().equalsIgnoreCase("")){
			beand.setSuccess(UnfinisedvoyageReportService.savecossum(bean));
			}


		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	
	
	@RequestMapping("/saveincome")
	public @ResponseBody UnfinishedvoyageResultBean saveincome(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			String name="Completedvoyage_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getTillDate(),bean.getCompany()));
			if(beand.getMessage().equalsIgnoreCase("")){
			beand.setSuccess(UnfinisedvoyageReportService.saveincome(bean));
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	@RequestMapping("/savecost")
	public @ResponseBody UnfinishedvoyageResultBean savecost(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			String name="Unfinishedvoyage_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getCloseDate(),bean.getCompany()));
			if(beand.getMessage().equalsIgnoreCase("")){
			beand.setSuccess(UnfinisedvoyageReportService.savecost(bean));
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	
	@RequestMapping("/saveexpense")
	public @ResponseBody UnfinishedvoyageResultBean saveexpense(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			String name="Completedvoyage_Report";
			beand.setMessage(UnfinisedvoyageReportService.checkflag(name,bean.getTillDate(),bean.getCompany()));
			if(beand.getMessage().equalsIgnoreCase("")){
			beand.setSuccess(UnfinisedvoyageReportService.saveexpense(bean));
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	
	
	@RequestMapping("/barValues")
	public @ResponseBody UnfinishedvoyageResultBean barValues(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			beand=UnfinisedvoyageReportService.barValues(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	

	@RequestMapping("/barValuescost")
	public @ResponseBody UnfinishedvoyageResultBean barValuescost(@RequestBody UnfinishedvoyageResultBean bean) {
		UnfinishedvoyageResultBean beand = new UnfinishedvoyageResultBean();
		System.out.println(new Date());
		try {
			beand=UnfinisedvoyageReportService.barValuescost(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}
	
	@RequestMapping(value = "/yearandmonth")
	public @ResponseBody UnfinishedvoyageResultBean yearandmonth(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.yearandmonth(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/flagcheck") 
	public @ResponseBody UnfinishedvoyageResultBean flagcheck(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.flagcheck(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTable1")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTable1(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTable1(dashBrdBean); 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping(value = "/showContainerTable2")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTable2(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTable2(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}


	@RequestMapping(value = "/showContainerTable3")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTable3(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTable3(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTable4")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTable4(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTable4(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	
	
	@RequestMapping(value = "/showContainerTablecost1")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost1(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost1(dashBrdBean); 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping(value = "/showContainerTablecost2")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost2(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost2(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}


	@RequestMapping(value = "/showContainerTablecost3")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost3(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost3(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTablecost4")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost4(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost4(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTablecost5")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost5(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost5(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTablecost6")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost6(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost6(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/showContainerTablecost7")
	public @ResponseBody UnfinishedvoyageResultBean showContainerTablecost7(@RequestBody UnfinishedvoyageResultBean dashBrdBean) throws CustomException {
		UnfinishedvoyageResultBean resultBean = new UnfinishedvoyageResultBean();
		try {
			resultBean=UnfinisedvoyageReportService.showContainerTablecost7(dashBrdBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	
	

}

