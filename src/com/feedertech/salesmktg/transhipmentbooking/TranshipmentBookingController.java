package com.feedertech.salesmktg.transhipmentbooking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingRequestService;

@Controller
@RequestMapping(value = "transbooking/request")
public class TranshipmentBookingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TranshipmentBookingController.class);

	@Autowired
	private TranshipmentBookingService transbookingRequestService;

	@Autowired
	private BookingRequestService bookingRequestService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	ServletContext context;

	@RequestMapping("/list")
	public @ResponseBody TranshipmentBookingResultBean getTranshipmentBookingRequestList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException {
		TranshipmentBookingResultBean transbookingRequestResultBean = new TranshipmentBookingResultBean();

		try {
			transbookingRequestResultBean.setlTranshipmentBooking(transbookingRequestService.getTranshipmentBookingList(limit, offset));
			transbookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0168", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transbookingRequestResultBean;
	}

	@RequestMapping("/allvoyage")
	public @ResponseBody TranshipmentBookingResultBean getallvoyage() throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getallvoyage();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody TranshipmentBookingDTO addBookingReqInfo(@RequestBody TranshipmentBookingDTO bookingRequestData) throws Exception {
		TranshipmentBookingDTO objTranshipmentBookingRequestDTO = new TranshipmentBookingDTO();
		try {
			objTranshipmentBookingRequestDTO = transbookingRequestService.addTranshipmentBooking(bookingRequestData);
			return objTranshipmentBookingRequestDTO;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/updatetransbooking")
	public @ResponseBody TranshipmentBookingResultBean updatetransbookingRequest(@RequestBody TranshipmentBookingDTO transbookingRequestData)
			throws Exception {
		TranshipmentBookingResultBean result = new TranshipmentBookingResultBean();
		try {
			result = transbookingRequestService.updateTranshipmentBooking(transbookingRequestData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			result.setSuccess(false);
			e.printStackTrace();
			throw new CustomException();
		}
		return result;

	}

	@RequestMapping(value = "/inserttransbooking")
	public @ResponseBody TranshipmentBookingResultBean inserttransbooking(@RequestBody TranshipmentBookingDTO transbookingRequestData)
			throws Exception {
		TranshipmentBookingResultBean result = new TranshipmentBookingResultBean();
		try {
			result = transbookingRequestService.insertTranshipmentBooking(transbookingRequestData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			result.setSuccess(false);
			e.printStackTrace();
			throw new CustomException();
		}
		return result;

	}

	@RequestMapping(value = "/edittransbooking")
	public @ResponseBody TranshipmentBookingDTO editBookingReqInfo(@RequestParam("bookingRequestId") String bookingRequestId) throws Exception {
		TranshipmentBookingDTO objTranshipmentBookingRequestDTO = new TranshipmentBookingDTO();
		try {
			objTranshipmentBookingRequestDTO = transbookingRequestService.editTranshipmentBooking(bookingRequestId);
			return objTranshipmentBookingRequestDTO;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	// delete
	@RequestMapping("/deleteTranshipmentBooking")
	public @ResponseBody TranshipmentBookingResultBean deleteTranshipmentBookingRequest(@RequestBody String bookingDetailId) throws Exception {
		TranshipmentBookingResultBean bean = new TranshipmentBookingResultBean();
		try {

			bean.setMessage(transbookingRequestService.deleteTranshipmentBooking(bookingDetailId));
			bean.setSuccess(true);
		} catch (Exception e) {
			bean.setSuccess(false);
		}

		return bean;
	}

	@RequestMapping("/slot")
	public @ResponseBody TranshipmentBookingResultBean getslot() throws Exception {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody TranshipmentBookingResultBean getVessel() throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody TranshipmentBookingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/port")
	public @ResponseBody TranshipmentBookingResultBean getpol(@RequestBody String voyageNo) throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getport(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/fpod")
	public @ResponseBody TranshipmentBookingResultBean getfpod() throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			if(!userDetails.getCompanyCode().equals("C0001")){
				objBean = bookingRequestService.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()); 
			}else{
				objBean = transbookingRequestService.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());	
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping("/forcastfpod")
	public @ResponseBody TranshipmentBookingResultBean forcastfpod() throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
				objBean = transbookingRequestService.forcastfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());	
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	

	@RequestMapping("/getdirectport")
	public @ResponseBody TranshipmentBookingResultBean getpol() throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getdirectport();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/search")
	public @ResponseBody TranshipmentBookingResultBean searchList(@RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage)
			throws CustomException {
		TranshipmentBookingResultBean transbookingRequestResultBean = new TranshipmentBookingResultBean();

		try {
			transbookingRequestResultBean.setlTranshipmentBooking(transbookingRequestService.searchList(vessel, voyage));
			transbookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transbookingRequestResultBean;
	}

	@RequestMapping("/heading")
	public @ResponseBody TranshipmentBookingResultBean getBookingSummaryReport() throws CustomException {
		TranshipmentBookingResultBean transbookingRequestResultBean = new TranshipmentBookingResultBean();

		try {
			transbookingRequestResultBean.setBookingSummaryHeaderList(XmlDomParser.getReportHeader(context, "TransBooksummary.xml"));

			transbookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transbookingRequestResultBean;
	}

	@RequestMapping("/assignbookingdetails")
	public @ResponseBody TranshipmentBookingResultBean getBookingSummaryReport(@RequestParam("vessel") String vessel,
			@RequestParam("voyage") String voyage) throws CustomException {
		TranshipmentBookingResultBean transbookingRequestResultBean = new TranshipmentBookingResultBean();

		try {
			transbookingRequestResultBean.setBookingSummaryHeaderList(XmlDomParser.getReportHeader(context, "TransBooksummary.xml"));
			transbookingRequestResultBean.setlBookingSummary(transbookingRequestService.getBookingSummaryReport(vessel, voyage));
			transbookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transbookingRequestResultBean;
	}

	@RequestMapping("/service")
	public @ResponseBody TranshipmentBookingResultBean getservice(@RequestBody String voyageNo) throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			objBean = transbookingRequestService.getservice(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/mlo")
	public @ResponseBody List getmlo() throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = transbookingRequestService.getmlo();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/vesselcapacity")
	public @ResponseBody String getvesselcapacity(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector)
			throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = transbookingRequestService.getvesselcapacity(vessel, sector);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	@RequestMapping("/allocationteus")
	public @ResponseBody TranshipmentBookingResultBean getAllocationTeus(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		String slotId = "", bookingDate = "";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "slot") {
					slotId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				}

			}
			objBean = transbookingRequestService.getAllocationTeus(slotId, bookingDate);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/priorityloading")
	public @ResponseBody TranshipmentBookingResultBean getPriorityLoading(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List priorityList = new ArrayList();
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();
		String vesselId = "", bookingDate = "", sectorId = "";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}

			}

			priorityList = transbookingRequestService.getPriorityLoading(vesselId, sectorId, bookingDate);
			objBean.setListTranshipmentBookingBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/addedittranshipment")
	public @ResponseBody TranshipmentBookingResultBean editTranshipmentBookingvessel(@RequestBody String voyageId) throws CustomException {
		List<TranshipmentBooking> priorityList = new ArrayList<TranshipmentBooking>();
		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();

		try {
			priorityList = transbookingRequestService.editTranshipmentBookingvessel(voyageId);
			objBean.setListTranshipmentBookingBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

}
