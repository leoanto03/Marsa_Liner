package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/agencyTariffDetails")
public class AgencyTariffDetailController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AgencyTariffDetailController.class);

	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody AgencyTariffDetailResultBean getVessel() throws CustomException {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			bAgencyTariffDetailResultBean.setlAgencyTariffDetailBean(agencyTariffDetailsService.getVessel());
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bAgencyTariffDetailResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody AgencyTariffDetailResultBean getVoyage(@RequestBody String vessel) throws CustomException {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			bAgencyTariffDetailResultBean.setlAgencyTariffDetailBean(agencyTariffDetailsService.getVoyage(vessel));
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bAgencyTariffDetailResultBean;
	}

	@RequestMapping("/port")
	public @ResponseBody AgencyTariffDetailResultBean getPort(@RequestBody String voyage) throws CustomException {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			bAgencyTariffDetailResultBean.setlAgencyTariffDetailBean(agencyTariffDetailsService.getPort(voyage));
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bAgencyTariffDetailResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody AgencyTariffDetailResultBean getAgencyTariffDetail(@RequestBody AgencyTariffDetailBean agencyTariffDetailBean) {
		AgencyTariffDetailResultBean agencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		agencyTariffDetailResultBean.setlAgencyTariffDetailBean(agencyTariffDetailsService.getAgencyTariffDetail(agencyTariffDetailBean));
		agencyTariffDetailResultBean.setSuccess(true);
		return agencyTariffDetailResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody AgencyTariffDetailResultBean getAgencyTariffDetailView(@RequestBody String agencyTariffCode) {
		AgencyTariffDetailResultBean agencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		agencyTariffDetailResultBean=agencyTariffDetailsService.getAgencyTariffDetailView(agencyTariffCode);
		agencyTariffDetailResultBean.setSuccess(true);
		return agencyTariffDetailResultBean;
	}
	
	@RequestMapping("/viewBreakUp")
	public @ResponseBody AgencyTariffDetailResultBean getAgencyTariffviewBreakUp(@RequestBody String agencyTariffCode) {
		AgencyTariffDetailResultBean agencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		agencyTariffDetailResultBean=agencyTariffDetailsService.getAgencyTariffviewBreakUp(agencyTariffCode);
		agencyTariffDetailResultBean.setSuccess(true);
		return agencyTariffDetailResultBean;
	}
	
	@RequestMapping("/saveEstimate")
	public @ResponseBody AgencyTariffDetailResultBean saveEstimate(@RequestBody AgencyTariffDetailBean agencyTariffDetailBean) throws CustomException {
		AgencyTariffDetailResultBean agencyTariffDetailsResultBean = new AgencyTariffDetailResultBean();
		try {
			agencyTariffDetailsResultBean=agencyTariffDetailsService.saveEstimate(agencyTariffDetailBean);
			 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return agencyTariffDetailsResultBean;
	}
	
	@RequestMapping("/refresh")
	public @ResponseBody AgencyTariffDetailResultBean refresh(@RequestParam("voyage") String voyage) throws  Exception {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			 agencyTariffDetailsService.refreshData(voyage);
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();

		}
		return bAgencyTariffDetailResultBean;
	}
	
	
	@RequestMapping("/refreshPort")
	public @ResponseBody AgencyTariffDetailResultBean refreshPort(@RequestParam("voyage") String voyage, @RequestParam("port") String port) throws  Exception {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			 agencyTariffDetailsService.refreshPortData(voyage, port);
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bAgencyTariffDetailResultBean;
	}
	
	 @RequestMapping(value = "/agencyTariffExcelExport")
	public @ResponseBody AgencyTariffDetailResultBean agencyTariffExcelExport(@RequestParam("voyage") String voyage, 
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		AgencyTariffDetailResultBean objAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			 agencyTariffDetailsService.refreshData(voyage);

			agencyTariffDetailsService.agencyTariffExcelExport(ConfigurationProps.exportFilesPath, voyage );

			objAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT AGENCY TARIFF");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objAgencyTariffDetailResultBean;
	} 
	 
	 
	 
	 @RequestMapping(value = "/checkShiftBooking")
		public @ResponseBody AgencyTariffDetailResultBean checkShiftBooking(@RequestBody AgencyTariffDetailBean agencyTariffDetailBean) throws CustomException {
			boolean isSuccess = false;
			AgencyTariffDetailResultBean estimatesResultBean = new AgencyTariffDetailResultBean();
			try {
				estimatesResultBean = agencyTariffDetailsService.checkShiftBooking(agencyTariffDetailBean,"");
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
