package com.feedertech.master.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.Schedulers.ProformaInvoiceProvAmount;
import com.feedertech.common.util.CustomException;

@Component("job")
@RestController
@RequestMapping(value = "app/scheduler")
public class SchedulerController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SchedulerController.class);

	@Autowired
	private SchedulerService SchedulerService;
	
	@Autowired
	private ProformaInvoiceProvAmount proformaInvoiceProvAmount;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public  SchedulerResultBean getschedulerList() throws CustomException {
		SchedulerResultBean objschedulerResultBean = new SchedulerResultBean();
//		if (offset < 5000) {
			try {
				objschedulerResultBean.setlschedulerBean(SchedulerService.getschedulerList());
				objschedulerResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
//		}
		return objschedulerResultBean;
	}
	
	@RequestMapping("/execute")
	public @ResponseBody SchedulerResultBean execute(@RequestBody SchedulerBean obj) throws CustomException {
		SchedulerResultBean objschedulerResultBean = new SchedulerResultBean();
			try {
				Boolean response=SchedulerService.execute(obj);
				objschedulerResultBean.setSuccess(response);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		return objschedulerResultBean;
	}

//	@RequestMapping("/bookingWithoutPurchaseQuoteCron")
//	public @ResponseBody SchedulerResultBean bookingWithoutPurchaseQuoteCron() throws CustomException {
//		SchedulerResultBean objschedulerResultBean = new SchedulerResultBean();
//			try {
//				SchedulerService.bookingWithoutPurchaseQuoteCron();
//				objschedulerResultBean.setSuccess(true);
//			} catch (Exception e) {
//				//LOGGER.error("Error", e);
//				throw new CustomException();
//			}
//		return objschedulerResultBean;
//	}
	
	// -- Added
	@RequestMapping(value = "/getSchd", method = RequestMethod.GET)
	public @ResponseBody SchedulerBean getScheduler(@RequestParam("schedulerId") String schedulerId) throws CustomException {
		SchedulerBean schedulerBean = new SchedulerBean();
		try {
			schedulerBean = SchedulerService.getSchedulerBeanById(schedulerId);
		} catch(Exception e) {
			throw new CustomException();
		}
		
		return schedulerBean;
	}
	
	@RequestMapping(value = "/updateScheduler", method = RequestMethod.POST)
	public @ResponseBody boolean getScheduler(@RequestBody SchedulerBean schedulerBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = SchedulerService.updateScheduler(schedulerBean);
		} catch(Exception e) {
			throw new CustomException();
		}
		
		return isSuccess;
	}
	
	@RequestMapping("/proformaInvoiceProvAmount")
	public @ResponseBody void triggerPendingSchedule() throws CustomException {
		try {
			proformaInvoiceProvAmount.runScheduleJob();
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}
	
}
