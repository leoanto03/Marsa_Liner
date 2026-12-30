package com.feedertech.operations.vesselreport.cargoArrival;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/cargoArrival")
public class CargoArrivalController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CargoArrivalController.class);

	@Autowired
	CargoArrivalService cargoArrivalService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/vessel")
	public @ResponseBody CargoArrivalResultBean getVesselList() throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = null;
		try {
			cargoArrivalResultBean = cargoArrivalService.getVesselList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return cargoArrivalResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody CargoArrivalResultBean getVoyageList(@RequestBody String vesselId) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = null;
		try {
			cargoArrivalResultBean = cargoArrivalService.getVoyageList(vesselId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return cargoArrivalResultBean;
	}

	@RequestMapping("/port")
	public @ResponseBody CargoArrivalResultBean getPortList(@RequestBody String voyageCodes) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = null;
		try {
			cargoArrivalResultBean = cargoArrivalService.getPortList(voyageCodes);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return cargoArrivalResultBean;
	}
	
	@RequestMapping("/viewArrivalNotice")
	public @ResponseBody CargoArrivalResultBean viewArrivalNotice(@RequestBody CargoArrivalReportBean cargoArrivalReportBean) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = null;
		int loading_booking_Check=0;
		try {
			cargoArrivalResultBean = cargoArrivalService.viewArrivalNotice(cargoArrivalReportBean);

			loading_booking_Check =cargoArrivalService.getCount(cargoArrivalReportBean);
			if(loading_booking_Check >=1 ){
			cargoArrivalResultBean.setlCargoAriivalReportBeanDtl(cargoArrivalService.getviewcargoArrivalDetLoading(cargoArrivalReportBean));
			}else{
			cargoArrivalResultBean.setlCargoAriivalReportBeanDtl(cargoArrivalService.getviewcargoArrival(cargoArrivalReportBean));
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0118", "", "View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return cargoArrivalResultBean;
	}

	@RequestMapping("/mail")
	public @ResponseBody CargoArrivalResultBean bulkMail(@RequestBody CargoArrivalReportBean cargoArrivalReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = new CargoArrivalResultBean();
		boolean error = false;
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			error = cargoArrivalService.bulkMail(cargoArrivalReportBean, imgPath, ConfigurationProps.exportFilesPath);
			cargoArrivalResultBean.setCheck(error);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return cargoArrivalResultBean;
	}
	
	@RequestMapping("/Unsubscribemail")
	public @ResponseBody CargoArrivalResultBean UnsubscribebulkMail(@RequestBody CargoArrivalReportBean cargoArrivalReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = new CargoArrivalResultBean();
		boolean error = false;
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			error = cargoArrivalService.UnsubscribebulkMail(cargoArrivalReportBean, imgPath, ConfigurationProps.exportFilesPath);
			cargoArrivalResultBean.setCheck(error);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return cargoArrivalResultBean;
	}
	
	
	@RequestMapping("/sendMailJea")
	public @ResponseBody CargoArrivalResultBean sendMailJea(@RequestBody CargoArrivalReportBean cargoArrivalReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CargoArrivalResultBean cargoArrivalResultBean = new CargoArrivalResultBean();
		boolean error = false;
		try {
			 error = cargoArrivalService.sendMailJea(cargoArrivalReportBean,  ConfigurationProps.exportFilesPath);
			cargoArrivalResultBean.setCheck(error);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0118", "", "Send Mail");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return cargoArrivalResultBean;
	}
}
