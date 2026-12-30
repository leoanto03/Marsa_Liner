package com.feedertech.master.salescall;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;



@RestController
@RequestMapping(value = "/api/salescall")
public class SalesCallController {

	@Autowired
	private SalesCallService salesCallService;
	
	@Autowired
	CommonUtilityService commonUtilityService;

	//List
	@RequestMapping("/list")
	public @ResponseBody  List<SalesCallBean> getSalesCallList(@RequestBody SalesCallBean bean) {
		//System.out.println("Get all SalesCall...");

		List<SalesCallBean> salesList = new ArrayList<>();

		salesList=salesCallService.getSalesCallList(bean);

		return salesList;
	}
	@RequestMapping("/callnumber")
	public Integer getCallNumber() {
		//System.out.println("Get all SalesCall...");

		int salesList;

		salesList=salesCallService.getCallNumber();

		return salesList;
	}
	
	//Add
	@RequestMapping(value = "/add" ,method = RequestMethod.POST)
	public @ResponseBody SalesCallResultBean save(@RequestBody SalesCallResultBean sales) throws Exception {
		SalesCallResultBean Bean = new SalesCallResultBean();
		try {
			Bean = salesCallService.insert(sales);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return Bean;

	}

	//Edit
	@RequestMapping(value="/edit") 
	public SalesCallBean getSalesEdit(@RequestParam("salescallAutoId") String salescallAutoId) {

		SalesCallBean salesBean = new SalesCallBean();

		salesBean=salesCallService.getSalesCallEdit(salescallAutoId);

		return salesBean;
	}

	//Update
	@RequestMapping(value = "/update" ,method = RequestMethod.POST)
	public @ResponseBody SalesCallResultBean Update(@RequestBody SalesCallResultBean sales) {
		SalesCallResultBean objbranchResultBean = new SalesCallResultBean();
		try {
			objbranchResultBean = salesCallService.update(sales);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}

	//Delete
	@RequestMapping(value="/delete") 
	public SalesCallBean deleteCustomer(@RequestParam("salescallAutoId") String salescallAutoId)
	{
		SalesCallBean salesBean = new SalesCallBean();
		salesBean = salesCallService.delete(salescallAutoId);
		return salesBean;

	}
	
	//Drop Down
	@RequestMapping("/dropDownList")
	public @ResponseBody SalesCallResultBean getDropdown() throws CustomException {
		List executive = new ArrayList();
		List pol = new ArrayList();
		List pod = new ArrayList();
		List container = new ArrayList();
		List commodity = new ArrayList();
		List customer = new ArrayList();
		List salesPlanEntryCustomer = new ArrayList();
		
		SalesCallResultBean dropdownbean = new SalesCallResultBean();
		try {
			executive = salesCallService.getexecutive();
			pol = commonUtilityService.getPortByEmpAgn();
			pod = commonUtilityService.getPortByEmpAgn();
			commodity=commonUtilityService.getcommodity();
			container = salesCallService.getcontainer();
			customer = salesCallService.getcustomer();
			salesPlanEntryCustomer = salesCallService.getsalesPlanEntryCustomer();
			
			dropdownbean.setListExecutive(executive);
			dropdownbean.setListPol(pol);
			dropdownbean.setListPod(pod);
			dropdownbean.setListContainer(container);
			dropdownbean.setListCommodity(commodity);
			dropdownbean.setCustomerList(customer);
			
			dropdownbean.setSalesPlanEntryCustomer(salesPlanEntryCustomer);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return dropdownbean;
	}
	
	@RequestMapping(value = "/SendMail")
	public  @ResponseBody SalesCallResultBean saveTrainingScheduleList(@RequestBody SalesCallBean bean) {
		SalesCallResultBean ResultBean = new SalesCallResultBean();
		try {
			ResultBean=salesCallService.SendMail(bean);
		}	
		 catch (Exception e) {
			e.printStackTrace();
		}
		return ResultBean;
	}

	@RequestMapping(value="/exportExcel")
	public @ResponseBody SalesCallResultBean exportExcel(SalesCallBean bean){
		SalesCallResultBean objSalesCallResultBean= new SalesCallResultBean();
		boolean isSuccess = false;
		try{
			List<SalesCallBean> salesList = new ArrayList<>();

			salesList=salesCallService.getSalesCallList(bean);

			isSuccess = salesCallService.exportExcel(ConfigurationProps.exportFilesPath,salesList);
			
		}catch(Exception e){

			e.printStackTrace();
			
		}
		return objSalesCallResultBean;
	}
	
	
	
	@RequestMapping("/getAssignToList")
	public @ResponseBody List getAssignToList(@RequestParam ("Location") String Location) throws CustomException {
		List customerList = new ArrayList();

		try {
			customerList = salesCallService.getAssignToList(Location);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return customerList;
	}
	
	//List
		@RequestMapping("/listMob")
		public @ResponseBody  List<SalesCallBean> getSalesCallListMob(@RequestBody SalesCallBean bean) {
			//System.out.println("Get all SalesCall...");

			List<SalesCallBean> salesList = new ArrayList<>();

			salesList=salesCallService.getSalesCallListMob(bean);

			return salesList;
		}
	
}
