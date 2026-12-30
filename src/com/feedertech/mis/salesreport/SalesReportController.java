package com.feedertech.mis.salesreport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/salesreport")
public class SalesReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SalesReportController.class);

	@Autowired
	private SalesReportService objSalesReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getBocData")
	public @ResponseBody SalesReportResultBean getBocData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBocData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVesselData")
	public @ResponseBody SalesReportResultBean getVesselData(@RequestParam("formCode") String formCode) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getVesselData(formCode));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVoyageData")
	public @ResponseBody SalesReportResultBean getVoyageData(@RequestBody String vessel) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getVoyageData(vessel));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCustomerData")
	public @ResponseBody SalesReportResultBean getCustomerData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCustomerData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPortData")
	public @ResponseBody SalesReportResultBean getPortData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getPortData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getUserData")
	public @ResponseBody SalesReportResultBean getUserData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getUserData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCompanyData")
	public @ResponseBody SalesReportResultBean getCompanyData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCompanyData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getSectorData")
	public @ResponseBody SalesReportResultBean getSectorData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getSectorData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVendorData")
	public @ResponseBody SalesReportResultBean getVendorData() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getVendorData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getSectorVoyageData")
	public @ResponseBody SalesReportResultBean getSectorVoyageData(@RequestBody String sector) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getSectorVoyageData(sector));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVesselSectorData")
	public @ResponseBody SalesReportResultBean getVesselSectorData(@RequestBody String vessel) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getVesselSectorData(vessel));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getBocCountData")
	public @ResponseBody SalesReportResultBean getBocCountData(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBocCountData(bean.getBocData(), bean.getYear(), bean.getSector()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getActualProject")
	public @ResponseBody SalesReportResultBean getActualProject(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getActualProject(bean.getVessel(), bean.getYear(), bean.getSector()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0322","","TUES PERFORMANCE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getCostofvoyage")
	public @ResponseBody SalesReportResultBean getCostofvoyage(@RequestBody String voyage) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCostofvoyage(voyage));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0323","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getVesselPunctual")
	public @ResponseBody SalesReportResultBean getVesselPunctual(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getVesselPunctual(bean.getVessel(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0324",""," VSL SHOW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBunkerPunctual")
	public @ResponseBody SalesReportResultBean getBunkerPunctual(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBunkerPunctual(bean.getSupplier(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0324","","BNK SHOW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getChartHireCost")
	public @ResponseBody SalesReportResultBean getChartHireCost(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getChartHireCost(bean.getVessel(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0325","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBunkerCost")
	public @ResponseBody SalesReportResultBean getBunkerCost(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBunkerCost(bean.getMonth(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0325","","BUNKER");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getPortandAgentCost")
	public @ResponseBody SalesReportResultBean getPortandAgentCost(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getPortandAgentCost(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0325","","PORT & AGENCY");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getMiscellaneCost")
	public @ResponseBody SalesReportResultBean getMiscellaneCost(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getMiscellaneCost(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0325","","MISCELLANEOUS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBunkerCOnsumption")
	public @ResponseBody SalesReportResultBean getBunkerCOnsumption(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBunkerCOnsumption(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","SHOW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getPortStay")
	public @ResponseBody SalesReportResultBean getPortStay(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getPortStay(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","SHOW Port");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBerthStay")
	public @ResponseBody SalesReportResultBean getBerthStay(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBerthStay(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","SHOW BERTH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getRoundVoyage")
	public @ResponseBody SalesReportResultBean getRoundVoyage(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getRoundVoyage(bean.getMonth(), bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","ROUND VOYAGE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getNoOfMoves")
	public @ResponseBody SalesReportResultBean getNoOfMoves(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getNoOfMoves(bean.getVoyage(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","NO OF MOVES");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/geNoofMoveVoyage")
	public @ResponseBody SalesReportResultBean geNoofMoveVoyage() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.geNoofMoveVoyage());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getExpenseAccountCode")
	public @ResponseBody SalesReportResultBean getExpenseAccountCode() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getExpenseAccountCode());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getIncomeAccountCode")
	public @ResponseBody SalesReportResultBean getIncomeAccountCode() throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getIncomeAccountCode());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVesselSpeed")
	public @ResponseBody SalesReportResultBean getSpeed(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getSpeed(bean.getVessel(), bean.getSector(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","VSL SPEED");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBerthProd")
	public @ResponseBody SalesReportResultBean getBerthProd(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBerthProd(bean.getYear(), bean.getVessel()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","BERTH PRODU");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getCostPerTeu")
	public @ResponseBody SalesReportResultBean getCostPerTeu(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCostPerTeu(bean.getVoyage(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0326","","COST OF TUES");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getPortToPortStay")
	public @ResponseBody SalesReportResultBean getPortToPortStay(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getPortToPortStay(bean.getPol(), bean.getPod(), bean.getYear(), bean.getCustomer()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","PORT TO PORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getMloPortToPortStay")
	public @ResponseBody SalesReportResultBean getMloPortToPortStay(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getMloPortToPortStay(bean.getCustomer(), bean.getPol(), bean.getPod(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","MLO PORT TO PORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getRateandTeus")
	public @ResponseBody SalesReportResultBean getRateandTeus(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getRateandTeus(bean.getCustomer(), bean.getPol(), bean.getPod(), bean.getFromDate(),
					bean.getToDate()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","RATE VS TUES");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getTeusUtilization")
	public @ResponseBody SalesReportResultBean getTeusUtilization(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getTeusUtilization(bean.getVessel(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","TEUS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getEWUtilization")
	public @ResponseBody SalesReportResultBean getEWUtilization(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getEWUtilization(bean.getVessel(), bean.getYear(), bean.getDirection()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","TEUS EW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getCustomPerform")
	public @ResponseBody SalesReportResultBean getCustomPerform(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCustomPerform(bean.getCompany(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","CUST PERFORMANCE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getCustomSupport")
	public @ResponseBody SalesReportResultBean getCustomSupport(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCustomSupport(bean.getCompany(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0327","","CUSTOMER SUPPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getBillPerformance")
	public @ResponseBody SalesReportResultBean getBillPerformance(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getBillPerformance(bean.getUser(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","Billing");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getTdrPerformance")
	public @ResponseBody SalesReportResultBean getTdrPerformance(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getTdrPerformance(bean.getCompany(), bean.getVessel(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","TDR");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getflsPerformance")
	public @ResponseBody SalesReportResultBean getflsPerformance(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getflsPerformance(bean.getCompany(), bean.getVessel(), bean.getYear()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","FLS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getflsApprovalUnlock")
	public @ResponseBody SalesReportResultBean getflsApprovalUnlock(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getflsApprovalUnlock(bean.getYear(), bean.getMonth(), bean.getApproval(),
					bean.getUnlock()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","FLS APPROVAL AND UNLOCK");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getIncomeData")
	public @ResponseBody SalesReportResultBean getIncomeData(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getIncomeData(bean.getYear(), bean.getMonth(), bean.getAccount()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","INCOME SUMMARY");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getExPenseData")
	public @ResponseBody SalesReportResultBean getExPenseData(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getExPenseData(bean.getYear(), bean.getMonth(), bean.getAccount()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0328","","EXPENSE SUMMARY");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getScroing")
	public @ResponseBody SalesReportResultBean getScroing(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getScroing(bean.getYear(), bean.getMonth(), bean.getCustomer()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getTopTeus")
	public @ResponseBody SalesReportResultBean getTopTeus(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getTopTeus(bean.getYear(), bean.getMonth()));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0329","","SHOW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getFeetAvail")
	public @ResponseBody SalesReportResultBean getFeetAvail(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getFeetAvail(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0331","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/getCapacityAvail")
	public @ResponseBody SalesReportResultBean getCapacityAvail(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCapacityAvail(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getLadenAvail")
	public @ResponseBody SalesReportResultBean getLadenAvail(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getLadenAvail(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCostPerTeusMilaha")
	public @ResponseBody SalesReportResultBean getCostPerTeusMilaha(@RequestBody SalesReportBean bean) throws CustomException {
		SalesReportResultBean objBean = new SalesReportResultBean();
		try {
			objBean.setlSalesReportBean(objSalesReportService.getCostPerTeusMilaha(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
}
