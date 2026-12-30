package com.feedertech.salesmktg.provBkgRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingFilterBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDTO;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestService;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingService;

@Controller
@RequestMapping(value = "prov/booking/request")
public class ProvBookingRequestController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProvBookingRequestController.class);

	@Autowired
	private ProvBookingRequestService provBookingRequestService;

	@Autowired
	private BookingRequestService bookingRequestService;

	@Autowired
	private TranshipmentBookingService transBookingService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody ProvBookingRequestResultBean getBookingRequestList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		ProvBookingRequestResultBean bookingRequestResultBean = new ProvBookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			bookingRequestResultBean.setlBookingRequest(provBookingRequestService.getBookingRequestList(limit, offset, formCode, userId));
			bookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0367", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bookingRequestResultBean;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody ProvBookingRequestResultBean addBookingReqInfo(@RequestBody ProvBookingRequestDTO bookingRequestData) {
		ProvBookingRequestResultBean bookingRequestResultBean = new ProvBookingRequestResultBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestData.setUserId(userDetail.getUserId());
			bookingRequestResultBean = provBookingRequestService.addBookingRequest(bookingRequestData);

			if (bookingRequestResultBean.isSuccess()) {
				String vesselId = bookingRequestData.getBookingRequestHeader().getVesselId();
				String sectorId = bookingRequestData.getBookingRequestHeader().getSectorId();
				bookingRequestResultBean.setWeight(provBookingRequestService.getweight(vesselId, sectorId));
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return bookingRequestResultBean;
	}

	// delete
	@RequestMapping("/deleteBookingRequest")
	public @ResponseBody boolean deleteBookingRequest(@RequestBody ProvBookingRequestResultBean bookingRequestResultBean) throws Exception {
		boolean isDeleted = false;
		isDeleted = provBookingRequestService.deleteBookingRequest(bookingRequestResultBean.getBookingDetailId(),
				bookingRequestResultBean.getBookingReqId());
		return isDeleted;
	}

	@RequestMapping("/vessel")
	public @ResponseBody ProvBookingRequestResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		ProvBookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = provBookingRequestService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody ProvBookingRequestResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		ProvBookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = provBookingRequestService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/fetchpayerCode")
	public @ResponseBody List fetchpayerCode(@RequestParam("ml") String mloshort) throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = provBookingRequestService.fetchpayerCode(mloshort);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/getMoves")
	public @ResponseBody ProvBookingRequestResultBean getMoves(@RequestBody ProvMovesBean movesObj) throws CustomException {
		ProvBookingRequestResultBean objsummarybean = null;
		try {

			objsummarybean = provBookingRequestService.getMoves(movesObj);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/mlo")
	public @ResponseBody List getmlo() throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = provBookingRequestService.getmlo();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/stack")
	public @ResponseBody List getstack() throws CustomException {
		List stackList = new ArrayList();

		try {
			stackList = provBookingRequestService.getstack();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return stackList;
	}

	@RequestMapping("/slot")
	public @ResponseBody List getslot() throws CustomException {
		List slotList = new ArrayList();

		try {
			slotList = provBookingRequestService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return slotList;
	}

	@RequestMapping("/port")
	public @ResponseBody List getpol(@RequestBody String voyageNo) throws CustomException {
		List portList = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			portList = provBookingRequestService.getpol(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/pod")
	public @ResponseBody List getpod(@RequestBody String voyageNo) throws CustomException {
		List podlist = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			podlist = provBookingRequestService.getpod(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return podlist;
	}

	
	@RequestMapping("/weight")
	public @ResponseBody String getweight(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector) throws CustomException {
		String weight;

		try {
			weight = provBookingRequestService.getweight(vessel, sector);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return weight;
	}

	
	@RequestMapping(value = "/fetchvesselcapacity", method = RequestMethod.POST)
	public @ResponseBody String fetchVesselCapacity(@RequestParam("pol") String pol, @RequestParam("pod") String pod,
			@RequestParam("voyageId") String voyageId) throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = provBookingRequestService.fetchvesselcapacity(pol, pod, voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	// UPLOAD FILE
	@RequestMapping("/uploadfile")
	public @ResponseBody ProvBookingRequestResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag)
			throws CustomException {
		ProvBookingRequestResultBean bookingRequest = new ProvBookingRequestResultBean();
		String errorMessage = "";
		System.out.println(actionFlag);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					errorMessage = provBookingRequestService.uploadFile(file, actionFlag);
					if (errorMessage.isEmpty()) {
						bookingRequest.setSuccess(true);
					} else {
						bookingRequest.setMessage(errorMessage);
						bookingRequest.setSuccess(false);
					}
				} else {
					bookingRequest.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				bookingRequest.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequest;
	}

	@RequestMapping("/deleteAllBookingRequest")
	public @ResponseBody ProvBookingRequestResultBean deleteAllBookingRequest(@RequestBody ProvBookingRequestResultBean beRequestResultBean) {
		return provBookingRequestService.deleteAllBookingRequest(beRequestResultBean);
	}

	@RequestMapping(value = "/conformBooking")
	public @ResponseBody BookingRequestResultBean conformBooking(@RequestBody BookingRequestDTO bookingRequestData) {
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestData.setUserId(userDetail.getUserId());
			String provBookingReqId = provBookingRequestService.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(),
					bookingRequestData.getBookingRequestHeader().getVoyageNo());
			bookingRequestResultBean = bookingRequestService.addBookingRequest(provBookingRequestService.getBookingForConform(bookingRequestData));
			if(bookingRequestResultBean.isSuccess()){
				bookingRequestResultBean.getBookingRequestHeader().setProvBookingReqId(provBookingReqId);
				provBookingRequestService.updateBookingReqId(bookingRequestResultBean);	
			}
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			// throw new CustomException();
		}
		return bookingRequestResultBean;
	}

	@RequestMapping("/dropdownLists")
	public @ResponseBody ProvBookingRequestResultBean getDropDownLists(@RequestParam("formCode") String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ProvBookingRequestResultBean bookingRequestResultBean = new ProvBookingRequestResultBean();
		bookingRequestResultBean.setSlotList(provBookingRequestService.getslot());
		bookingRequestResultBean.setSubSlotList(bookingRequestService.getSubSlotList());
		bookingRequestResultBean.setMloList(provBookingRequestService.getmlo());
		bookingRequestResultBean.setFpod(transBookingService.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()).getFpodList());
		bookingRequestResultBean.setStackList(provBookingRequestService.getstack());
		bookingRequestResultBean.setVesselList(provBookingRequestService.getvessel(formCode).getVesselList());
		return bookingRequestResultBean;

	}

	@RequestMapping("/voyageBasedList")
	public @ResponseBody ProvBookingRequestResultBean getvoyageBasedList(@RequestParam String vesselId, @RequestParam String voyageId)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		bookingRequestHeader.setVoyageNo(voyageId);
		ProvBookingRequestResultBean bookingRequestResultBean = new ProvBookingRequestResultBean();
		bookingRequestResultBean.setRobListView(bookingRequestService.getRobList(bookingRequestHeader));
		bookingRequestResultBean.setPortList(provBookingRequestService.getpol(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		bookingRequestResultBean.setPodList(provBookingRequestService.getpod(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		return bookingRequestResultBean;

	}

	@SuppressWarnings("rawtypes")
	@RequestMapping("/sectorBasedList")
	public @ResponseBody ProvBookingRequestResultBean getsectorBasedList(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List priorityList = new ArrayList();
		List allocationList = new ArrayList();
		ProvBookingRequestResultBean objBean = new ProvBookingRequestResultBean();
		String vesselId = "", bookingDate = "", sectorId = "",voyageId="";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}else if(rows.getKey() == "voyage"){
					voyageId=rows.getValue().toString();
				}

			}
			String tableName="PROV_BOOKING_REQUEST_HEADER,PROV_BOOKING_REQUEST_DETAIL";
			objBean.setVesselCapacity(bookingRequestService.getvesselcapacity(vesselId, sectorId));
			objBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			priorityList = bookingRequestService.getPriorityLoading(vesselId,voyageId, sectorId, bookingDate,tableName);
			allocationList = bookingRequestService.getAllocationTeus(vesselId,voyageId, sectorId, bookingDate,tableName);
			objBean.setAllocationList(allocationList);
			objBean.setListBookingRequestBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping(value = "/polBasedVoyage", method = RequestMethod.POST)
	public @ResponseBody ProvBookingRequestResultBean getBookingBasedPol(@RequestBody BookingFilterBean bookingFilter){
		return provBookingRequestService.getBookingBasedPol(bookingFilter);
	}
	
	@RequestMapping(value = "/editbookingRequestPol")
	public @ResponseBody ProvBookingRequestResultBean editBookingReqPol(@RequestParam("bookingRequestId") String bookingRequestId) throws Exception {
	ProvBookingRequestResultBean bookingRequestResultBean = new ProvBookingRequestResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestResultBean = provBookingRequestService.editBookingRequestPol(bookingRequestId, userDetails.isAgent());
			String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
			String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
			bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

}