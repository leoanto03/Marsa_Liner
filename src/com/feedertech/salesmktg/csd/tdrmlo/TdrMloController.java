package com.feedertech.salesmktg.csd.tdrmlo;

import java.util.ArrayList;
import java.util.List;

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
@RequestMapping(value = "app/csd/tdrmlo")
public class TdrMloController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdrMloController.class);

	@Autowired
	TdrMloService tdrMloService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/vesselList")
	public @ResponseBody TdrMloResultBean getVesselList(@RequestBody String formCode) throws CustomException {
		TdrMloResultBean csdResultBean = null;
		try {
			csdResultBean = tdrMloService.getVesselList(formCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return csdResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody TdrMloResultBean getVoyageList(@RequestBody TdrMloBean tdrMlo) throws CustomException {
		TdrMloResultBean csdResultBean = null;
		try {
			csdResultBean = tdrMloService.getVoyageList(tdrMlo.getVesselCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return csdResultBean;
	}

	@RequestMapping("/mloList")
	public @ResponseBody TdrMloResultBean getMloList(@RequestBody TdrMloBean tdrMlo) throws CustomException {
		TdrMloResultBean csdResultBean = null;
		try {
			csdResultBean = tdrMloService.getMloList(tdrMlo.getVoyageId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return csdResultBean;
	}

	@RequestMapping("/polList")
	public @ResponseBody TdrMloResultBean getPolList(@RequestBody TdrMloBean tdrMlo) throws CustomException {
		TdrMloResultBean csdResultBean = null;
		try {
			csdResultBean = tdrMloService.getPolList(tdrMlo.getVoyageId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return csdResultBean;
	}

	@RequestMapping("/podList")
	public @ResponseBody TdrMloResultBean getPodList(@RequestBody TdrMloBean tdrMlo) throws CustomException {
		TdrMloResultBean csdResultBean = null;
		try {
			csdResultBean = tdrMloService.getPodList(tdrMlo.getVoyageId(), tdrMlo.getPol());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return csdResultBean;
	}

	@RequestMapping("/viewArrivalNotice")
	public @ResponseBody TdrMloResultBean viewArrivalNotice(@RequestBody TdrMloBean tdrmlobean) throws CustomException {
		TdrMloResultBean tdrmloresultbean = new TdrMloResultBean();
		int loading_booking_Check = 0;

		try {
			tdrmloresultbean = tdrMloService.viewArrivalNotice(tdrmlobean);

			loading_booking_Check = tdrMloService.getCount(tdrmlobean);
			if (loading_booking_Check >= 1) {
				tdrmloresultbean = tdrMloService.getviewtdr(tdrmlobean);

			} else {
				tdrmloresultbean = tdrMloService.getviewcargoArrival(tdrmlobean);

			}
		} catch (Exception e) {

			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0143", "", "View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdrmloresultbean;
	}
	
	@RequestMapping("/sendMailJea")
	public @ResponseBody TdrMloResultBean sendMailJea(@RequestBody TdrMloBean tdrmlobean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TdrMloResultBean tdrmloresultbean = new TdrMloResultBean();
		boolean error = false;
		try {
			 error = tdrMloService.sendMailJea(tdrmlobean,  ConfigurationProps.exportFilesPath);
			 tdrmloresultbean.setCheck(error);
		} catch (Exception e) {
			e.printStackTrace();

		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0143", "", "Send E-Mail to DXB T/S Desk");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdrmloresultbean;
	}

	@RequestMapping("/mail")
	public @ResponseBody TdrMloResultBean bulkMail(@RequestBody TdrMloBean tdrmlobean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TdrMloResultBean cargoArrivalResultBean = new TdrMloResultBean();
		boolean error = false;
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			error = tdrMloService.bulkMail(tdrmlobean, imgPath, ConfigurationProps.exportFilesPath);
			cargoArrivalResultBean.setCheck(error);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();

		}
		return cargoArrivalResultBean;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public boolean save(@RequestBody TdrMloBean bean) {
		boolean result = false;
		try {
			if (bean.getFlag().equals("S")) {
				result = tdrMloService.save(bean);
			} else {
				result = tdrMloService.update(bean);
			}
		} catch (Exception e) {

		}
		return result;
	}
	
	@RequestMapping(value = "/getEmailBankServiceList", method = RequestMethod.POST)
	public TdrMloResultBean getEmailBankServiceList(@RequestBody TdrMloBean emailBankServiceBean) {
		List<TdrMloBean> tdremailBankServiceList = new ArrayList<>();
		List<TdrMloBean> tdremailBankServiceData = new ArrayList<>();
		TdrMloResultBean tdrmloresultBean = new TdrMloResultBean();
		try {
			tdremailBankServiceList = tdrMloService.getEmailBankServiceList();
			tdremailBankServiceData = tdrMloService.getEmailBankServiceData(emailBankServiceBean);
			tdrmloresultBean.setTdremailBankServiceList(tdremailBankServiceList);
			tdrmloresultBean.setTdremailBankServiceData(tdremailBankServiceData);
		} catch (Exception e) {
               e.printStackTrace();
		}
		return tdrmloresultBean;

	}
	@RequestMapping(value = "/checkduplication", method = RequestMethod.POST)
	public boolean checkduplication(@RequestBody TdrMloBean tdrmlobean) {
		boolean result = false;
		try {
		 
				result = tdrMloService.checkduplication(tdrmlobean);
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/getServiceList", method = RequestMethod.POST)
	public TdrMloResultBean getServiceList() {
		List<TdrMloBean> serviceList = new ArrayList<>();
		TdrMloResultBean tdrbean = new TdrMloResultBean();
		try {
			serviceList = tdrMloService.getServiceList();
			tdrbean.setTdrserviceList(serviceList);
		} catch (Exception e) {

		}
		return tdrbean;

	}
}
