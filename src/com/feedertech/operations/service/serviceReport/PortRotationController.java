package com.feedertech.operations.service.serviceReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/portrotation")
public class PortRotationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

	@Autowired
	private PortRotationService portRotationService;

	// Save 
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody PortRotationResultBean addDistance(@RequestBody PortRotationBean objDistanceBean) throws CustomException {
		boolean isSuccess = false;
		PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();
		try {

			objDistanceResultBean = portRotationService.addDistance(objDistanceBean);
			if (objDistanceResultBean.getServiceNo() > 0)
			{
				isSuccess =true;
			System.out.println("Result" + isSuccess);
			objDistanceResultBean.setSuccess(isSuccess);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objDistanceResultBean;
	}

	//edit
	@RequestMapping("/edit")
	public @ResponseBody PortRotationBean editServiceValues(@RequestBody String sNo) throws CustomException {
		PortRotationBean servicebean= new PortRotationBean();
		try {
			servicebean = portRotationService.getserviceValues(sNo);
			servicebean.setEdit(true);
		} catch (Exception e) {
			e.printStackTrace();
			servicebean.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return servicebean;
	}
	
	//edit
		@RequestMapping("/editView")
		public @ResponseBody PortRotationResultBean editView(@RequestBody String sNo) throws CustomException {
			PortRotationResultBean ResultBean= new PortRotationResultBean();
			try {
				ResultBean = portRotationService.editView(sNo);
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return ResultBean;
		}

	//update
	@RequestMapping(value = "/update")
	public @ResponseBody PortRotationResultBean updateService(@RequestBody PortRotationBean updateRowData) throws CustomException {
		boolean isSuccess = false;
		PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();
		try {

			objDistanceResultBean = portRotationService.updateService(updateRowData);


		}
		catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objDistanceResultBean;
	}

	
	// Getting List 
	@RequestMapping("/list")
	public @ResponseBody PortRotationResultBean getServiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();

		if (offset < 5000) {
			try {
				objDistanceResultBean.setlServiceBean(portRotationService.getServiceList(limit, offset));
				objDistanceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDistanceResultBean;
	}

	
	//delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteRob(@RequestBody String dNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = portRotationService.deleteRob(dNo);
		return isDeleted;
	}
	
	
	//get vessel details
	@RequestMapping("/getvesseldetails")
	public @ResponseBody PortRotationBean getvesseldetails(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		PortRotationBean rotationbean = new PortRotationBean();
		try {
			rotationbean = portRotationService.getvesseldetails(vesselCode);
			rotationbean.setEdit(true);
		} catch (Exception e) {
			rotationbean.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return rotationbean;
	}
	
	//getport details
		@RequestMapping("/getport")
		public @ResponseBody PortRotationResultBean getportdetails() throws CustomException {
			PortRotationResultBean resultBean = new PortRotationResultBean();
			try {
				resultBean = portRotationService.getport();
				
			} catch (Exception e) {
				
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
			return resultBean;
		}
		
		//getsector details
				@RequestMapping("/getsector")
				public @ResponseBody PortRotationResultBean getsectordetails() throws CustomException {
					PortRotationResultBean resultBean = new PortRotationResultBean();
					try {
						resultBean = portRotationService.getsector();
						
					} catch (Exception e) {
						
						//LOGGER.error("Error", e);
						throw new CustomException();
					}
					return resultBean;
				}
				
		//getvessel details
				@RequestMapping("/getvessel")
				public @ResponseBody PortRotationResultBean getgetvesseldetails() throws CustomException {
					PortRotationResultBean resultBean = new PortRotationResultBean();
					try {
						resultBean = portRotationService.getgetvesseldetails();
						
					} catch (Exception e) {
						
						//LOGGER.error("Error", e);
						throw new CustomException();
					}
					return resultBean;
				}
	
				
				//edit
				@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
				public @ResponseBody PortRotationResultBean exportExcel(@RequestParam  int sNo, String port, HttpServletRequest request,HttpServletResponse response) throws CustomException {
					PortRotationResultBean ResultBean= new PortRotationResultBean();
					try {
						ResultBean = portRotationService.excelExport(ConfigurationProps.exportFilesPath,sNo,port);
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					return ResultBean;
				}
				
				@RequestMapping("/getPortCostDetails")
				public @ResponseBody PortRotationResultBean getPortCostDetails(@RequestParam("portCodes") String portCodes) throws CustomException {
					PortRotationResultBean rotationbean = new PortRotationResultBean();
					try {
						rotationbean = portRotationService.getPortCostDetails(portCodes);
					} catch (Exception e) {
						throw new CustomException();
					}
					return rotationbean;
				}
				
				@RequestMapping("/getproformadetails")
				public @ResponseBody PortRotationResultBean getproformadetails(@RequestBody PortRotationBean proformadetails) throws CustomException {
					PortRotationResultBean rotationbean = new PortRotationResultBean();
					try {
						rotationbean = portRotationService.getproformadetails(proformadetails);
					} catch (Exception e) {
						e.printStackTrace();
					}
					return rotationbean;
				}
				
				// Save 
				@RequestMapping(value = "/saveportdetails", method = RequestMethod.POST)
				public @ResponseBody PortRotationResultBean getportdetails(@RequestBody PortRotationBean objDistanceBean) throws CustomException {
					boolean isSuccess = false;
					PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();
					try {

						objDistanceResultBean = portRotationService.getportdetails(objDistanceBean);
						
						isSuccess =true;
						System.out.println("Result" + isSuccess);
						objDistanceResultBean.setSuccess(isSuccess);
						
					} catch (Exception e) {
						e.printStackTrace();
					}

					return objDistanceResultBean;
				}
				
				@RequestMapping(value = "/saveprofodetails", method = RequestMethod.POST)
				public @ResponseBody PortRotationResultBean saveprofodetails(@RequestBody PortRotationBean objDistanceBean) throws CustomException {
					boolean isSuccess = false;
					PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();
					try {

						objDistanceResultBean = portRotationService.saveprofodetails(objDistanceBean);
						
						isSuccess =true;
						System.out.println("Result" + isSuccess);
						objDistanceResultBean.setSuccess(isSuccess);
						
					} catch (Exception e) {
						e.printStackTrace();
					}

					return objDistanceResultBean;
				}
				
				@RequestMapping(value = "/saveportcostlist", method = RequestMethod.POST)
				public @ResponseBody PortRotationResultBean saveportcostlist(@RequestBody PortRotationBean objDistanceBean) throws CustomException {
					boolean isSuccess = false;
					PortRotationResultBean objDistanceResultBean = new PortRotationResultBean();
					try {

						objDistanceResultBean = portRotationService.saveportcostlist(objDistanceBean);
						
						isSuccess =true;
						System.out.println("Result" + isSuccess);
						objDistanceResultBean.setSuccess(isSuccess);
						
					} catch (Exception e) {
						e.printStackTrace();
					}

					return objDistanceResultBean;
				}
	
	
	


}
