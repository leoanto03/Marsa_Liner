package com.feedertech.salesmktg.transquot;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/TransQuot")
public class TransQuotController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransQuotController.class);

	@Autowired
	TransQuotService transQuotService;

	@RequestMapping("/list")
	public @ResponseBody TransQuotResultBean getCodeStandardList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();
		System.out.println(new Date());
		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.gettransQuotList(limit, offset, "gettransQuotList"));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return transQuotResultBean;
	}

	@RequestMapping("/getQuotation")
	public @ResponseBody List getQuotation() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getQuotation();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List getVessel() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getVessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody TransQuotResultBean getDropDownValue() throws CustomException {
		TransQuotResultBean bTransQuotResultBean = new TransQuotResultBean();
		try {
			bTransQuotResultBean.setLdata(transQuotService.getDropDownValue());
			bTransQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bTransQuotResultBean;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List getVoyage() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getVoyage();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getPotPort")
	public @ResponseBody List getPotPort() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getPotPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getMloMaster")
	public @ResponseBody List getMloMaster() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = transQuotService.getMloMaster();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List getPort() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	
	@RequestMapping("/getPod")
	public @ResponseBody List getPod() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getPod();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getPortISO")
	public @ResponseBody List getPortISO() throws CustomException {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			lPortList = transQuotService.getPortISoCodeList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getServicePort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getVesselVoyage")
	public @ResponseBody List getVesselVoyage(@RequestBody String vessel) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = transQuotService.getVesselVoyage(vessel);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getSurcharge")
	public @ResponseBody List getSurcharge() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurcharge();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getColumnType")
	public @ResponseBody List getColumnType() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getColumnType();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getContainer")
	public @ResponseBody List getContainer() throws CustomException {
		List scontainer = new ArrayList();

		try {
			scontainer = transQuotService.getContainer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return scontainer;
	}

	@RequestMapping(value = "/searchTransQuot", method = RequestMethod.POST)
	public @ResponseBody TransQuotResultBean searchTransQuot(@RequestBody TransQuotBean transQuotBean) throws CustomException {
		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.searchTransQuot(transQuotBean));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}

	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody TransQuotResultBean saveQuotation(@RequestBody TransQuotBean transQuotBean) throws CustomException {
		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();
		try {

			transQuotResultBean.setlTransQuotBean(transQuotService.saveQuotationHeader(transQuotBean));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transQuotResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody TransQuotResultBean updateQuotation(@RequestBody TransQuotBean transQuotBean) throws CustomException {
		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();
		try {

			transQuotResultBean.setlTransQuotBean(transQuotService.updateQuotationHeader(transQuotBean));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transQuotResultBean;
	}

	@RequestMapping("/getQuotationDetails")
	public @ResponseBody TransQuotResultBean getQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.getQuotationSummary(quotationNo));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody TransQuotResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		TransQuotResultBean transQuotResultBean = new TransQuotResultBean();

		try {
			transQuotResultBean.setlTransQuotBean(transQuotService.editQuotationSummary(quotationNo));
			transQuotResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transQuotResultBean;

	}

	@RequestMapping("/getSurchargeDefault")
	public @ResponseBody List getSurchargeDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurchargeDefault();
			System.out.println(lSurcharge.toString());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getSurchargeNOTDefault")
	public @ResponseBody List getSurchargeNOTDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = transQuotService.getSurchargeNOTDefault();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestParam String quotationNo,@RequestParam String qppid) throws CustomException {
		boolean delete = false;
		try {
			transQuotService.deleteQuotation(quotationNo,qppid);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	
	@RequestMapping("/popupcontrolctrl")
	public @ResponseBody TransQuotResultBean popupcontrolctrl(@RequestBody TransQuotBean quotationBean) throws CustomException {
		TransQuotResultBean dfquotationResultBean = new TransQuotResultBean();		
		try {
			dfquotationResultBean =transQuotService.popupcontrolctrl(quotationBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return dfquotationResultBean;
	}
}
