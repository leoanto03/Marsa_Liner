package com.feedertech.operations.transhipment.tariffs;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/tariffs")
public class TariffsController {
	
	@Autowired
	TariffsService tariffsService;
	
	// Getting List
	@RequestMapping(value = "/list" , method = RequestMethod.POST)
	public @ResponseBody TariffsBean getlist(@RequestParam("limit") int limit,@RequestParam("offset") int offset) throws Exception {
		TariffsBean objtariffsBean = new TariffsBean();

			try {
				objtariffsBean.setlTariffsBean(tariffsService.getlist(limit, offset));
				objtariffsBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}

		return objtariffsBean;
	}
	
	@RequestMapping(value = "/add")
	public @ResponseBody TariffsResultBean create(@RequestBody TariffsBean tariffData)  throws Exception {
		TariffsResultBean Bean = new TariffsResultBean();
		try {
			Bean = tariffsService.add(tariffData);
			Bean.setSuccess(true);

		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return Bean;
	}
	
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody TariffsBean Update(@RequestBody TariffsBean tariffData) throws Exception {
		TariffsBean objTariffsBean = new TariffsBean();
		try {
			objTariffsBean = tariffsService.update(tariffData);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objTariffsBean;
	}
	
	
	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody TariffsBean getEdit(@RequestBody String tariffData) {
		TariffsBean bean = new TariffsBean();		
		bean = tariffsService.getEdit(tariffData);		
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteline(@RequestBody String tariffData) throws Exception {
		boolean isDeleted = false;
     try {
			
    	 isDeleted = tariffsService.delete(tariffData);
		}
		catch( Exception e) {
			e.printStackTrace();
		}
		
		return isDeleted;
		
	}
	
	@RequestMapping("/getPort")
	public @ResponseBody TariffsBean getSlot() throws CustomException {
		List lgetPortList = new ArrayList();
		TariffsBean obj = new TariffsBean();
		try {

			lgetPortList = tariffsService.getPort();
			obj.setlTariffsBean(lgetPortList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}
	
	
	/*//   Email Bank   //
	
	//List
	@RequestMapping("/emailbanklist")
	public @ResponseBody TariffsResultBean getList(@RequestParam("limit")  int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		TariffsResultBean objTariffsResultBean = new TariffsResultBean();

		if (offset < 5000) {
			try {
				objTariffsResultBean.setlRateControlBean(tariffsService.getList(limit, offset));
				objTariffsResultBean.setObjEmailBankExcel(tariffsService.getEmailBankMasterListExcel());
				objTariffsResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objTariffsResultBean;
	}
	//save
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody  boolean saveControl(@RequestBody TariffsBean objTariffsBean) throws CustomException {
			boolean isSuccess = false;
			TariffsResultBean objTariffsResultBean = new TariffsResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objTariffsBean.setUserId(userId);
				isSuccess = tariffsService.saveControl(objTariffsBean);
				System.out.println("Result" + isSuccess);
				objTariffsResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
	
	//update
	   @RequestMapping(value = "/update1", method = RequestMethod.POST)
		public @ResponseBody boolean updateControl(@RequestBody TariffsBean objTariffsBean) throws CustomException {
			boolean isSuccess = false;
			TariffsResultBean objTariffsResultBean = new TariffsResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objTariffsBean.setUserId(userId);
				isSuccess = tariffsService.updateControl(objTariffsBean);
				System.out.println("Result" + isSuccess);
				objTariffsResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
		//Edit
	   @RequestMapping("/edit")
		public @ResponseBody TariffsBean getValues(@RequestBody String objallocId) throws Exception {
		   TariffsBean objServiceallocationRowBean = new TariffsBean();
			objServiceallocationRowBean = tariffsService.getValues(objallocId);
			

			return objServiceallocationRowBean;
		}
		//Delete
	   
	   @RequestMapping("/delete1")
		public @ResponseBody boolean deleteServiceAllocation(@RequestParam("allocId") String allocId) throws Exception {
			boolean isDeleted = false;
			isDeleted = tariffsService.deleteServiceAllocation(allocId);
			return isDeleted;
		}
	   
	   @RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody TariffsResultBean exportExcel( HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
		   TariffsResultBean reportBuilderResultBean = new TariffsResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
				String userId = userDetails.getUserId();
				tariffsService.excellexport(ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}
	   
	   
	   @RequestMapping(value = "/generateExcelEmailBank", method = RequestMethod.POST)
		public @ResponseBody TariffsResultBean exportExcelEmailBank(@RequestBody TariffsResultBean objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
		   TariffsResultBean reportBuilderResultBean = new TariffsResultBean();
			try {
				tariffsService.exportExcelEmailBank(objWholeData, ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}*/
	 	
	
}