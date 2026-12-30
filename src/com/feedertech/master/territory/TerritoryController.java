package com.feedertech.master.territory;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.prePlanCalen.PrePlanService;

//import com.swifly.common.util.ConfigurationProps;
//import com.swifly.common.util.CustomException;
//import com.swifly.master.currencymaster.SelectivityBean;
//import com.swifly.master.prePlanCalen.PrePlanService;
//import com.swifly.report.rrrVsBooking.RrrVsBookingBean;
//import com.swifly.report.rrrVsBooking.RrrVsBoookingResultBean;
//import com.swifly.tenant.vesselsailing.VesselSailingBean;
//import com.swifly.tenant.vesselsailing.VesselSailingResultBean;

@RestController
@RequestMapping(value = "app/territory")
public class TerritoryController {
	private final static Logger LOGGER = LoggerFactory.getLogger(TerritoryController.class);

	@Autowired
	TerritoryService territoyService;
	
	
	@Autowired
	PrePlanService prePlanService;

	@RequestMapping(value = "/save")
	public TerritoryResultBean save(@RequestBody TerritoryBean bean) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.insertTerritory(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultBean;

	}

	@RequestMapping("/list")
	public @ResponseBody TerritoryResultBean getList(@RequestBody TerritoryBean bean) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.getList(bean);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	// Advance manifest 
	@RequestMapping(value = "/territoryExcel")
	public TerritoryResultBean getExportExcel(@RequestBody TerritoryBean bean) {
      TerritoryResultBean rb = new TerritoryResultBean();
      TerritoryBean rbean = new TerritoryBean();
				
     try {
			String filename = territoyService.getExportExcel(bean,ConfigurationProps.exportFilesPath);
            if (!filename.trim().equalsIgnoreCase("")) {
				  rb.setFilePath(filename);
				  rb.setSuccess(true);
			} else {
				  rb.setSuccess(false);

			}

				} catch (Exception e) {
					e.printStackTrace();
				}
				return rb;
			}
			
	//portList
	
	@RequestMapping("/portListRegBased")
	public @ResponseBody TerritoryResultBean getportList(@RequestParam String region, @RequestParam String country) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.getportList(region, country);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	@RequestMapping("/portListRegNew")
	public @ResponseBody TerritoryResultBean getportListNew(@RequestParam String region, @RequestParam String country) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.getportListNew(region, country);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/portListRegBasedRRR")
	public @ResponseBody TerritoryResultBean getportListRRR(@RequestParam String region) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.getportListRRR(region);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value = "/edit")
	public TerritoryResultBean edit(@RequestParam("territoryCode") String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.edit(territoryCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;

	}

	@RequestMapping(value = "/delete")
	public TerritoryResultBean delete(@RequestParam("territoryCode") String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.delete(territoryCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;

	}

	
	@RequestMapping(value = "/delete1")
	public TerritoryResultBean delete1(@RequestParam("territoryPerson") String territoryPerson, @RequestParam("territoryCode") String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.delete1(territoryPerson,territoryCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;

	}

	@RequestMapping(value = "/update")
	public TerritoryResultBean update(@RequestBody TerritoryBean bean) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.update(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultBean;

	}

	@RequestMapping(value = "/changesalesperson")
	public TerritoryResultBean changesalesperson(@RequestBody TerritoryBean bean) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.changesalesperson(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultBean;

	}

	@RequestMapping("/getTerritoryHead")
	public @ResponseBody TerritoryResultBean getTerritoryHead(@RequestParam("region") String region)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritoryHead(region));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	
	
	@RequestMapping("/getTerritoryHeadCoun")
	public @ResponseBody TerritoryResultBean getTerritoryHeadCoun(@RequestParam("country") String country,@RequestParam("region") String region)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritoryHeadCoun(country,region));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	
	@RequestMapping("/getTerritoryHeadCode")
	public @ResponseBody TerritoryResultBean getTerritoryCodeHead(@RequestParam("terriCode") String terriCode)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritoryCodeHead(terriCode));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	


	@RequestMapping("/getTerritory")
	public @ResponseBody TerritoryResultBean getregion(@RequestParam("territoryHead") String territoryHead)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritoryList(territoryHead));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/getTerritorySales")
	public @ResponseBody TerritoryResultBean getTerritorySales(@RequestParam("territoryCode") String territoryCode)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritorySales(territoryCode));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/getTerritoryCodeBaseLoc")
	public @ResponseBody TerritoryResultBean getTerritoryCodeBaseLoc(@RequestParam("locationcode") String locationcode, @RequestParam("propCode") String propCode)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getTerritoryCodeBaseLoc(locationcode,propCode));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	//getlocationTerrHead
	@RequestMapping("/getlocationTerrHead")
	public @ResponseBody TerritoryResultBean getlocationTerrHead(@RequestParam("territoryHead") String territoryHead, @RequestParam("propCode") String propCode)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getlocationTerrHead(territoryHead,propCode));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	
	@RequestMapping("/getSalesPerson")
	public @ResponseBody TerritoryResultBean getSalesPerson(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month, @RequestParam("territoryCode") String territoryCode,@RequestParam("type") String type,@RequestParam("location") String location)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPerson(salesPerson,year,month,territoryCode,type,location));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getSalesPersonInactiveCust")
	public @ResponseBody TerritoryResultBean getSalesPersonInactiveCust(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month, @RequestParam("territoryCode") String territoryCode,@RequestParam("type") String type)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonInactiveCust(salesPerson,year,month,territoryCode,type));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getSalesPersonACTcus")
	public @ResponseBody TerritoryResultBean getSalesPersonACTcus(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month, @RequestParam("territoryCode") String territoryCode,@RequestParam("type") String type)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonACTcus(salesPerson,year,month,territoryCode,type));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getSalesPersonOutlook")
	public @ResponseBody TerritoryResultBean getSalesPerson(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonOutlook(salesPerson,year,month));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	
	@RequestMapping("/getSalesPersonCoun")
	public @ResponseBody TerritoryResultBean getSalesPersonCoun(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month,@RequestParam("type") String type , @RequestParam("country") String country )
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonCoun(salesPerson,year,month , type,country));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/getSalesPersonReg")
	public @ResponseBody TerritoryResultBean getSalesPersonReg(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month,@RequestParam("type") String type , @RequestParam("region") String region )
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonReg(salesPerson,year,month , type,region));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/getSalesPersonCounInactiveCust")
	public @ResponseBody TerritoryResultBean getSalesPersonCounInactiveCust(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month,@RequestParam("type") String type , @RequestParam("country") String country )
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonCounInactiveCust(salesPerson,year,month , type,country));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/getSalesPersonRegInactiveCust")
	public @ResponseBody TerritoryResultBean getSalesPersonRegInactiveCust(@RequestParam("salesPerson") String salesPerson,@RequestParam("year") String year,@RequestParam("month") String month,@RequestParam("type") String type , @RequestParam("region") String region )
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean.setChartList(territoyService.getSalesPersonRegInactiveCust(salesPerson,year,month , type,region));
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	// Get Country based on Region
	@RequestMapping(value = "/countryList")
	public List<SelectivityBean> countryList(@RequestParam("region") String region) {
		List<SelectivityBean> countryList = new ArrayList<SelectivityBean>();
		try {
			countryList = territoyService.countryList(region);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return countryList;

	}

	// Territory List Based on Country

	@RequestMapping(value = "/territoryList")
	public List<SelectivityBean> territoryList(@RequestParam("country") String country) {
		List<SelectivityBean> territoryList = new ArrayList<SelectivityBean>();
		try {
			territoryList = territoyService.territoryList(country);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return territoryList;

	}

	// Customer Metting Details

	@RequestMapping(value = "/meetingdetails")
	public TerritoryResultBean meetingdetails(@RequestParam("customerCode") String customerCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			resultBean = territoyService.meetingDetails(customerCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;

	}
	
	
	@RequestMapping("/getTerritoryCode")
	public @ResponseBody TerritoryResultBean getTerritoryCode(@RequestParam("location") String location)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean = territoyService.getTerritoryCode(location);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	

	@RequestMapping("/getLocationCategory")
	public @ResponseBody TerritoryResultBean getLocationCategory(@RequestParam("location") String location)
			throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {

			resultBean = territoyService.getLocationCategory(location);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	// Sales Person

	@RequestMapping("/salesPersonlist")
	public @ResponseBody TerritoryResultBean salesPersonlist() throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.salesPersonlist();

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/salesPersonTerritorylist")
	public @ResponseBody TerritoryResultBean salesPersonTerritorylist(@RequestParam("country") String country) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.salesPersonTerritorylist(country);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/salesPersonHeadTerritorylist")
	public @ResponseBody TerritoryResultBean salesPersonHeadTerritorylist(@RequestParam("country") String country) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.salesPersonHeadTerritorylist(country);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	
	@RequestMapping("/salesPersonLocationlist")
	public @ResponseBody TerritoryResultBean salesPersonLocationlist(@RequestParam("location") String location,@RequestParam("country") String country) throws CustomException {
		TerritoryResultBean resultBean = new TerritoryResultBean();

		try {
			resultBean = territoyService.salesPersonLocationlist(location,country);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping(value = "/portList")
	public List<SelectivityBean> portList(@RequestParam("country") String country) {
		List<SelectivityBean> portList = new ArrayList<SelectivityBean>();
		try {
			portList = territoyService.portList(country);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return portList;

	}

	// for Container Activity
	@RequestMapping(value = "/containercountryList")
	public List<SelectivityBean> containercountryList(@RequestParam("region") String region) {
		List<SelectivityBean> countryList = new ArrayList<SelectivityBean>();
		try {
			countryList = territoyService.containercountryList(region);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return countryList;

	}
	@RequestMapping(value = "/budgetComparisonCountry")
	public List<SelectivityBean> budgetComparisonCountry(@RequestParam("region") String region) {
		List<SelectivityBean> countryList = new ArrayList<SelectivityBean>();
		try {
			countryList = territoyService.budgetComparisonCountry(region);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return countryList;

	}

	
	@RequestMapping(value = "/custList")
	public List<TerritoryBean> custListSalesPers(@RequestParam("salesPerson") String salesPerson) {
		List<TerritoryBean> countryList = new ArrayList<TerritoryBean>();
		try {
			countryList = territoyService.custListSalesPers(salesPerson);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return countryList;

	}
	
	
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody TerritoryBean getExcelReportExportList(@RequestBody TerritoryBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {
		TerritoryBean rsbean = new TerritoryBean();
 		try {
			  territoyService.ExportExcel( bean,ConfigurationProps.exportFilesPath);

 		} catch (Exception e) {
			//System.out.println(e);

		}
		return rsbean;
	}
	
	// Territory List Based on Location

		@RequestMapping(value = "/territoryLocation")
		public List<SelectivityBean> territoryLocation(@RequestParam("location") String location) {
			List<SelectivityBean> territoryLocation = new ArrayList<SelectivityBean>();
			try {
				territoryLocation = territoyService.territoryLocation(location);

			} catch (Exception e) {
				e.printStackTrace();
			}

			return territoryLocation;

		}
		
		// Customer List Based on Territory Code

				@RequestMapping(value = "/customerBasedOnTerri")
				public List<SelectivityBean> customerBasedOnTerri(@RequestParam("territoryCode") String territoryCode) {
					List<SelectivityBean> customerBasedOnTerri = new ArrayList<SelectivityBean>();
					try {
						customerBasedOnTerri = territoyService.customerBasedOnTerri(territoryCode);

					} catch (Exception e) {
						e.printStackTrace();
					}

					return customerBasedOnTerri;

				}
				
				// Customer Name Based on cust code

				@RequestMapping(value = "/customer")
				public List<SelectivityBean> customer(@RequestParam("customerName") String customerName) {
					List<SelectivityBean> customer = new ArrayList<SelectivityBean>();
					try {
						customer = territoyService.customer(customerName);

					} catch (Exception e) {
						e.printStackTrace();
					}

					return customer;

				}
				
				
				
				@RequestMapping("/getCustomerTerr")
				public @ResponseBody List getCustomerTerr(@RequestParam ("terrCode") String terrCode) throws CustomException {
					List customerList = new ArrayList();

					try {
						customerList = prePlanService.getCustomerTerr(terrCode);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return customerList;
				}
				
				
				// Territory List Based on Pol

				@RequestMapping(value = "/territoryListNew")
				public List<SelectivityBean> territoryListNew(@RequestParam("polregion") String polregion) {
					List<SelectivityBean> territoryList = new ArrayList<SelectivityBean>();
					try {
						territoryList = territoyService.territoryListNew(polregion);

					} catch (Exception e) {
						e.printStackTrace();
					}

					return territoryList;

				}
				
				
				
				@RequestMapping("/listTerritoryUsers")
				public @ResponseBody TerritoryResultBean getListTerritoryUsers(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.getListTerritoryUsers(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				@RequestMapping("/countryListProperty")
				public @ResponseBody TerritoryResultBean countryListProperty(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.countryListProperty(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				@RequestMapping("/agentLocList")
				public @ResponseBody TerritoryResultBean getAgentLocList(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.getAgentLocList(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				
				
				@RequestMapping("/getTerritoryHeadCounProperty")
				public @ResponseBody TerritoryResultBean getTerritoryHeadCounProperty(@RequestParam("country") String country,@RequestParam("region") String region, @RequestParam("userId") String userId)
						throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();
					try {

						resultBean.setChartList(territoyService.getTerritoryHeadCounProperty(country,region,userId));
						resultBean.setSuccess(true);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}
					return resultBean;
				}
				
				
				@RequestMapping("/regList")
				public @ResponseBody TerritoryResultBean regList(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.regList(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				

				
				@RequestMapping("/getTerritoryHeadCounNew")
				public @ResponseBody TerritoryResultBean getTerritoryHeadCounNew(@RequestParam("country") String country,@RequestParam("region") String region)
						throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();
					try {

						resultBean.setChartList(territoyService.getTerritoryHeadCounNew(country,region));
						resultBean.setSuccess(true);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}
					return resultBean;
				}
				
				@RequestMapping("/listTerritoryUsersMob")
				public @ResponseBody TerritoryResultBean getListTerritoryUsersMob(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.getListTerritoryUsersMob(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				@RequestMapping("/regListMob")
				public @ResponseBody TerritoryResultBean regListMob(@RequestBody TerritoryBean bean) throws CustomException {
					TerritoryResultBean resultBean = new TerritoryResultBean();

					try {
						resultBean = territoyService.regListMob(bean);

					} catch (Exception e) {
						LOGGER.error("Error", e);
						throw new CustomException();
					}

					return resultBean;
				}
				
				
				@RequestMapping(value = "/allCountryList")
				public List<SelectivityBean> allCountryList(@RequestParam("region") String region) {
					List<SelectivityBean> countryList = new ArrayList<SelectivityBean>();
					try {
						countryList = territoyService.allCountryList(region);

					} catch (Exception e) {
						e.printStackTrace();
					}

					return countryList;

				}
				
}
