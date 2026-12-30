package com.feedertech.master.salesUpdateEntry;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;





@Controller
@RequestMapping(value = "app/salesSupport")
public class SalesUpdateEntryController {

	private final static Logger LOGGER = LoggerFactory.getLogger(SalesUpdateEntryController.class);

	@Autowired
	SalesUpdateEntryService salesUpdateEntryService;
	
	
	@RequestMapping(value = "/getCapcode", method = RequestMethod.POST)
 	public @ResponseBody SalesUpdateEntryBean getTerrcode(@RequestParam("custCode") String custCode) {

		SalesUpdateEntryBean bean1 = new SalesUpdateEntryBean();
		try {
			bean1 = salesUpdateEntryService.getTerrcode(custCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean1;
	}
	
	
	@RequestMapping(value = "/save")
	public @ResponseBody SalesUpdateEntryResultBean save(@RequestBody SalesUpdateEntryBean bean) {
		SalesUpdateEntryResultBean resultBean = new SalesUpdateEntryResultBean();
		try {
			resultBean = salesUpdateEntryService.insertSalesSupport(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultBean;

	}
	
	@RequestMapping(value = "/edit")
	public @ResponseBody SalesUpdateEntryResultBean edit( @RequestParam ("salesSupportId") Integer salesSupportId) {
		SalesUpdateEntryResultBean rsltBean = new SalesUpdateEntryResultBean();
		try {
			rsltBean = salesUpdateEntryService.edit(salesSupportId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsltBean;
	}
	
	
	
			@RequestMapping(value = "/update" ,method = RequestMethod.POST)
			public @ResponseBody SalesUpdateEntryBean update(@RequestBody SalesUpdateEntryBean bean) {
				SalesUpdateEntryBean bean1 = new SalesUpdateEntryBean();
				try {
					bean1 = salesUpdateEntryService.update(bean);
					
				} catch (Exception e) {
					e.printStackTrace();
				} 
				return bean1;
			}
			
			
			@RequestMapping(value="/view") 
			public @ResponseBody  SalesUpdateEntryBean getView(@RequestParam("salesSupportId") Integer salesSupportId) {
			
				SalesUpdateEntryBean bean = new SalesUpdateEntryBean();
				try {
					bean = salesUpdateEntryService.view(salesSupportId);
				}catch(Exception e) {
					e.printStackTrace();
				}

				return bean;
			}
	
			
			

      @RequestMapping("/list")
      public @ResponseBody List<SalesUpdateEntryBean> saleslist(@RequestBody SalesUpdateEntryBean bean) throws Exception {
	            //System.out.println(" LIST...");
    	  List<SalesUpdateEntryBean> list = new ArrayList<>();
    	  
    		try {
 	         
 	      	
 	          list=salesUpdateEntryService.saleslist(bean);

    		} catch (Exception e) {
    			e.printStackTrace();
    		
    		}


	            return list;
         }
      
      
  	@RequestMapping(value = "/deleteSales")
	public @ResponseBody SalesUpdateEntryBean deleteSales(@RequestParam("salesSupportId") Integer salesSupportId) throws CustomException {
		boolean isDeleted = false;
		
		SalesUpdateEntryBean objAgentMaster = new SalesUpdateEntryBean();
			objAgentMaster = salesUpdateEntryService.deleteSales(salesSupportId);
			return objAgentMaster;
	
	}
  	
  	
  	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
  	public @ResponseBody boolean excelExport(@RequestBody SalesUpdateEntryBean bean, HttpServletRequest request,
  			HttpServletResponse response) {

  		boolean isSuccess = false;
  		try {
  			isSuccess = salesUpdateEntryService.excelExport(ConfigurationProps.exportFilesPath, bean);

  		} catch (Exception e) {
  			e.printStackTrace();
  		}
  		return isSuccess;
  	}
  	
  	
  	
  	
  	@RequestMapping("/getcustomerSales")
	public @ResponseBody SalesUpdateEntryResultBean getCustomerSales() throws CustomException {
  		SalesUpdateEntryResultBean resultbean = new SalesUpdateEntryResultBean();
		try {
			resultbean.setCustomerList(salesUpdateEntryService.getCustomerSales());
			resultbean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultbean;
	}
  	
  	
  	
  	@RequestMapping("/employeeDropDown")
	public @ResponseBody List<SelectivityBean> getEmployeeDropDown() throws CustomException {
  		List<SelectivityBean> result = new ArrayList<>();
		try {
			result = salesUpdateEntryService.getEmployeeDropDown();
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return result;
	}
  	
  	
  	
  	
  	
  	
  	
  	
  	
        }
