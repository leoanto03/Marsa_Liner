package com.feedertech.salesmktg.bkgreport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/bookingReport")
public class BookingReportController {

	@Autowired
	private BookingReportService objBookingReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(BookingReportController.class);

	@RequestMapping("/reportMap")
	public @ResponseBody BookingReportResultBean getBookingReport(@RequestParam("voyage")String voyage,@RequestParam("fIndex") int fIndex,@RequestParam("typeid") int typeid) throws CustomException {
		BookingReportResultBean objReportResultBean=new BookingReportResultBean();
		try {
			objReportResultBean=objBookingReportService.getBookingReportService(voyage,fIndex,typeid);
		}catch (Exception e) {
			//LOGGER.error("Error", e);

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3489", "", "Report");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objReportResultBean;
	}
	
}
