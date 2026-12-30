package com.feedertech.operations.vesselreport.tdrMlo;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/tdrmlo")
public class TdrMlosCtrl {
	
	@Autowired
	TdrMlosService tdrmloser;
	
	@RequestMapping("/viewArrivalNotice")
	public @ResponseBody TdrMlosResultBean viewArrivalNotice(@RequestBody TdrMlosBean Bean) throws CustomException {
		TdrMlosResultBean rBean = null;
		int loading_booking_Check=0;
		try {
			rBean = tdrmloser.viewArrivalNotice(Bean);

			loading_booking_Check =tdrmloser.getCount(Bean);
			if(loading_booking_Check >=1 ){
				rBean.setLtdrmloReportBeanDtl(tdrmloser.getviewDetLoading(Bean));
			}else{
				rBean.setLtdrmloReportBeanDtl(tdrmloser.getview(Bean));
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return rBean;
	}

	@RequestMapping("/mail")
	public @ResponseBody TdrMlosResultBean bulkMail(@RequestBody TdrMlosBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TdrMlosResultBean rBean = new TdrMlosResultBean();
		boolean error = false;
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			error = tdrmloser.bulkMail(bean, imgPath, ConfigurationProps.exportFilesPath);
			rBean.setCheck(error);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();

		}
		return rBean;
	}
	
	@RequestMapping("/sendMailJea")
	public @ResponseBody TdrMlosResultBean sendMailJea(@RequestBody TdrMlosBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TdrMlosResultBean rBean = new TdrMlosResultBean();
		boolean error = false;
		try {
			 error = tdrmloser.sendMailJea(bean,  ConfigurationProps.exportFilesPath);
			 rBean.setCheck(error);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return rBean;
	}
}
