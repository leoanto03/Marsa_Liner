package com.feedertech.salesmktg.shiftBooking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transhipmentloading.AssignBeanForCordis;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingController;

@Controller
@RequestMapping(value = "booking/shiftBooking")
public class ShiftBookingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ShiftBookingController.class);

	@Autowired
	private ShiftBookingService shiftBookingService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody ShiftBookingResultBean getBookingRequestList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		ShiftBookingResultBean bookingRequestResultBean = new ShiftBookingResultBean();

		try {
			// bookingRequestResultBean.setlBookingRequest(shiftBookingService.getBookingRequestList(limit,
			// offset));
			bookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return bookingRequestResultBean;
	}

	@RequestMapping("/doShift")
	public @ResponseBody ShiftBookingResultBean doShift(@RequestBody ShiftBookingHeader shiftBookingObj) throws CustomException {
		ShiftBookingResultBean objsummarybean = new ShiftBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("Do shift booking method");
			System.out.println(shiftBookingObj.getShiftBookingDetails().size());
			System.out.println(shiftBookingObj.getVoyageIdTo());
			objsummarybean = shiftBookingService.doShift(shiftBookingObj, userId);
			
			final List<ShiftBookingDetail> send = shiftBookingObj.getShiftBookingDetails(); 
			
			if(objsummarybean.isSuccess() == true) {
			if(shiftBookingObj.getShiftBookingDetails().size() > 0) {
				
				new Thread(new Runnable() {
					@Override
					public void run() {
						
						try {
						Thread.sleep(2000);
					} catch (InterruptedException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				
				StringBuffer sb1 = new StringBuffer();
				String paramstr1 = "";
				for(ShiftBookingDetail obj : send) {
					 
					sb1.append("'"+obj.getBookingDetailId()+"',");
					paramstr1 = sb1.toString();
				}
				
				if (paramstr1.endsWith(",")) {
					paramstr1 = paramstr1.substring(0, paramstr1.length() - 1);
				}
				 
				try {
					
					System.out.println("Cordis data send process "+paramstr1);
					String query = "select distinct l.book_dtl_id,l.book_req_id,cpm.cord_port as pol,l.polseq,cpm1.cord_port as pod,l.podseq,ex_voyage,vslm.vessel_name vessel,bh.voyage_no  \r\n" + 
							"from booking_request_detail l     \r\n" + 
							"join booking_request_header bh using (book_req_id)  \r\n" + 
							"left join vessel_master vslm on vslm.vessel_code=bh.vessel_id    \r\n" + 
							"left join cordelia_port_mapping cpm on cpm.gfs_port=l.pol  \r\n" + 
							"left join cordelia_port_mapping cpm1 on cpm1.gfs_port=l.pod  \r\n" + 
							"where 1=1 and l.mlo ='C01556'   \r\n" + 
							"and l.flag in('2','3')   \r\n" + 
							"and l.book_dtl_id in ("+paramstr1+") ";
					 
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { });
						
					List<AssignBeanForCordis> list = new ArrayList<>();
					 
					for (Map drow : rows) {
						
						AssignBeanForCordis rbean = new AssignBeanForCordis();
						
						rbean.setBookingDtlId(String.valueOf(drow.get("book_dtl_id")));
						rbean.setBookingReqId(String.valueOf(drow.get("book_req_id")));
						rbean.setPol(String.valueOf(drow.get("pol")));
						rbean.setPolSeq(String.valueOf(drow.get("polseq"))); 
						rbean.setPod(String.valueOf(drow.get("pod"))); 
						rbean.setPodSeq(String.valueOf(drow.get("podseq")));
						rbean.setExVoy(String.valueOf(drow.get("ex_voyage"))); 
						rbean.setAssignVsl(String.valueOf(drow.get("vessel"))); 
						rbean.setAssignVoy(String.valueOf(drow.get("voyage_no"))); 
							
						list.add(rbean);
							 
						}
					
//					String url = "";
//					//String url = "http://localhost:8080/cordelia/app/dashboard/GetShiftBookingDetailsFromGFS";
//					
//					System.out.println("URL"+url);
// 					ObjectMapper mapper = new ObjectMapper();
//					
//					// convert user object to json string and return it 
//					String userJson = null;
//					userJson = mapper.writeValueAsString(list);
// 					TransLoadingController cont = new TransLoadingController();
// 
//					String dataHistory = cont.postRequest(url,userJson);
// 					System.out.println("Cordis data sent");
 					
				}catch (Exception e) {
					e.printStackTrace();
					
				}
 				}
				}).start();
				
			}
			}

		} catch (Exception e) {
			if (e.getMessage() != null) {
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}
	
	 

	@RequestMapping("/doShiftwoArrDpt")
	public @ResponseBody ShiftBookingResultBean doShiftwoArrDpt(@RequestBody ShiftBookingHeader shiftBookingObj) throws CustomException {
		ShiftBookingResultBean objsummarybean = new ShiftBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("Do shift booking method");
			System.out.println(shiftBookingObj.getShiftBookingDetails().size());
			System.out.println(shiftBookingObj.getVoyageIdTo());
			objsummarybean = shiftBookingService.doShiftwoArrDpt(shiftBookingObj, userId);
			
			
			final List<ShiftBookingDetail> send = shiftBookingObj.getShiftBookingDetails(); 
			
			if(objsummarybean.isSuccess() == true) {
			if(shiftBookingObj.getShiftBookingDetails().size() > 0) {
				
				new Thread(new Runnable() {
					@Override
					public void run() {
						
						try {
						Thread.sleep(2000);
					} catch (InterruptedException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				
				StringBuffer sb1 = new StringBuffer();
				String paramstr1 = "";
				for(ShiftBookingDetail obj : send) {
					 
					sb1.append("'"+obj.getBookingDetailId()+"',");
					paramstr1 = sb1.toString();
				}
				
				if (paramstr1.endsWith(",")) {
					paramstr1 = paramstr1.substring(0, paramstr1.length() - 1);
				}
				 
				try {
					
					System.out.println("Cordis data send process "+paramstr1);
					String query = "select distinct l.book_dtl_id,l.book_req_id,cpm.cord_port as pol,l.polseq,cpm1.cord_port as pod,l.podseq,ex_voyage,vslm.vessel_name vessel,bh.voyage_no  \r\n" + 
							"from booking_request_detail l     \r\n" + 
							"join booking_request_header bh using (book_req_id)  \r\n" + 
							"left join vessel_master vslm on vslm.vessel_code=bh.vessel_id    \r\n" + 
							"left join cordelia_port_mapping cpm on cpm.gfs_port=l.pol  \r\n" + 
							"left join cordelia_port_mapping cpm1 on cpm1.gfs_port=l.pod  \r\n" + 
							"where 1=1 and l.mlo ='C01556'   \r\n" + 
							"and l.flag in('2','3')   \r\n" + 
							"and l.book_dtl_id in ("+paramstr1+") ";
					 
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { });
						
					List<AssignBeanForCordis> list = new ArrayList<>();
					 
					for (Map drow : rows) {
						
						AssignBeanForCordis rbean = new AssignBeanForCordis();
						
						rbean.setBookingDtlId(String.valueOf(drow.get("book_dtl_id")));
						rbean.setBookingReqId(String.valueOf(drow.get("book_req_id")));
						rbean.setPol(String.valueOf(drow.get("pol")));
						rbean.setPolSeq(String.valueOf(drow.get("polseq"))); 
						rbean.setPod(String.valueOf(drow.get("pod"))); 
						rbean.setPodSeq(String.valueOf(drow.get("podseq")));
						rbean.setExVoy(String.valueOf(drow.get("ex_voyage"))); 
						rbean.setAssignVsl(String.valueOf(drow.get("vessel"))); 
						rbean.setAssignVoy(String.valueOf(drow.get("voyage_no"))); 
						list.add(rbean);
							 
						}
					
					String url = "";
					//String url = "http://localhost:8080/cordelia/app/dashboard/GetShiftBookingDetailsFromGFS";
					
					System.out.println("URL"+url);
 					ObjectMapper mapper = new ObjectMapper();
					
					// convert user object to json string and return it 
					String userJson = null;
					userJson = mapper.writeValueAsString(list);
 					TransLoadingController cont = new TransLoadingController();
 
					String dataHistory = cont.postRequest(url,userJson);
 					System.out.println("Cordis data sent");
 					
				}catch (Exception e) {
					e.printStackTrace();
					
				}
 				}
				}).start();
				
			}
			}
			
			

		} catch (Exception e) {
			if (e.getMessage() != null) {
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}
	
	@RequestMapping("/viewBookinglist")
	public @ResponseBody ShiftBookingResultBean getBookingRequestViewList(@RequestParam("voyage") String voyage, @RequestParam("pol") String pol,
			@RequestParam("pod") String pod, @RequestParam("fpod") String fpod, @RequestParam("exvoyage") String exvoyage) throws CustomException {
		ShiftBookingResultBean bookingRequestResultBean = new ShiftBookingResultBean();
		ShiftBooking obj = new ShiftBooking();
		try {
			obj.setPol(pol.trim());
			obj.setPod(pod.trim());
			obj.setFpod(fpod.trim());
			obj.setVoyage(voyage);
			obj.setExvoyage(exvoyage);

			bookingRequestResultBean.setlBookingRequest(shiftBookingService.getBookingRequestSearchList(obj));
			bookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0332", "", "ViewBooking");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bookingRequestResultBean;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody ShiftBookingResultBean addBookingReqInfo(@RequestBody ShiftBookingDTO bookingRequestData) throws Exception {
		// ShiftBookingDTO objShiftBookingDTO = new ShiftBookingDTO();
		ShiftBookingResultBean bookingRequestResultBean = new ShiftBookingResultBean();
		try {
			bookingRequestResultBean = shiftBookingService.addBookingRequest(bookingRequestData);

			return bookingRequestResultBean;

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/editbookingRequest")
	public @ResponseBody ShiftBookingResultBean editBookingReqInfo(@RequestParam("bookingRequestId") String bookingRequestId) throws Exception {
		// ShiftBookingDTO objShiftBookingDTO = new ShiftBookingDTO();
		ShiftBookingResultBean bookingRequestResultBean = new ShiftBookingResultBean();
		try {
			bookingRequestResultBean = shiftBookingService.editBookingRequest(bookingRequestId);
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/updatebookingRequest")
	public @ResponseBody boolean updatebookingRequest(@RequestBody ShiftBookingDTO bookingRequestData) throws Exception {
		boolean isUpdated = false;
		try {
			isUpdated = shiftBookingService.updateBookingRequest(bookingRequestData);
			return isUpdated;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	// delete
	@RequestMapping("/deleteBookingRequest")
	public @ResponseBody boolean deleteBookingRequest(@RequestBody String bookingDetailId) throws Exception {
		boolean isDeleted = false;
		isDeleted = shiftBookingService.deleteBookingRequest(bookingDetailId);
		return isDeleted;
	}

	@RequestMapping("/vessel")
	public @ResponseBody ShiftBookingResultBean getVessel() throws CustomException {
		ShiftBookingResultBean objsummarybean = null;

		try {
			objsummarybean = shiftBookingService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody ShiftBookingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		ShiftBookingResultBean objsummarybean = null;

		try {
			objsummarybean = shiftBookingService.getvoyage(vesselId);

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
			mloList = shiftBookingService.fetchpayerCode(mloshort);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/voyagedirect")
	public @ResponseBody ShiftBookingResultBean getVoyage() throws CustomException {
		ShiftBookingResultBean objsummarybean = null;

		try {
			objsummarybean = shiftBookingService.getVoyage();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/service")
	public @ResponseBody ShiftBookingResultBean getservice(@RequestBody String voyageId) throws CustomException {
		ShiftBookingResultBean objsummarybean = null;

		try {
			objsummarybean = shiftBookingService.getservice(voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/getMoves")
	public @ResponseBody ShiftBookingResultBean getMoves(@RequestBody ShiftBookingMovesBean movesObj) throws CustomException {
		ShiftBookingResultBean objsummarybean = null;
		try {

			objsummarybean = shiftBookingService.getMoves(movesObj);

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
			mloList = shiftBookingService.getmlo();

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
			stackList = shiftBookingService.getstack();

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
			slotList = shiftBookingService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return slotList;
	}

	@RequestMapping("/port")
	public @ResponseBody List getpol(@RequestBody String voyageNo) throws CustomException {
		List portList = new ArrayList();

		try {
			portList = shiftBookingService.getport(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/vesselcapacity")
	public @ResponseBody String getvesselcapacity(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector)
			throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = shiftBookingService.getvesselcapacity(vessel, sector);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	@RequestMapping("/getVesselVoyage")
	public @ResponseBody List getVesselVoyage(@RequestBody String vessel) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = shiftBookingService.getVesselVoyage(vessel);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/priorityloadingandallocation")
	public @ResponseBody ShiftBookingResultBean getPriorityLoadingAndSlot(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List priorityList = new ArrayList();
		List allocationList = new ArrayList();
		ShiftBookingResultBean objBean = new ShiftBookingResultBean();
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

			priorityList = shiftBookingService.getPriorityLoading(vesselId, sectorId, bookingDate);
			allocationList = shiftBookingService.getAllocationTeus(vesselId, sectorId, bookingDate);
			objBean.setAllocationList(allocationList);
			objBean.setListBookingRequestBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/fetchvesselcapacity", method = RequestMethod.POST)
	public @ResponseBody String fetchVesselCapacity(@RequestParam("pol") String pol, @RequestParam("pod") String pod,
			@RequestParam("voyageId") String voyageId) throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = shiftBookingService.fetchvesselcapacity(pol, pod, voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	// UPLOAD FILE
	@RequestMapping("/uploadfile")
	public @ResponseBody ShiftBookingResultBean uploadFile(MultipartFile file) throws CustomException {
		ShiftBookingResultBean bookingRequest = new ShiftBookingResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					shiftBookingService.uploadFile(file);
					bookingRequest.setSuccess(true);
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

	@RequestMapping(value = "/listPolPod")
	public @ResponseBody ShiftBookingResultBean getPolPodList(@RequestParam("voyageId") String voyageId) throws CustomException {

		ShiftBookingResultBean bookingRequest = new ShiftBookingResultBean();

		try {
			bookingRequest.setlInvoiceGenaratePol(shiftBookingService.getInvoicePolList(voyageId));
			bookingRequest.setlInvoiceGenaratePod(shiftBookingService.getInvoicePodList(voyageId));
			bookingRequest.setlInvoiceGenarateFPod(shiftBookingService.getInvoicefPodList(voyageId));
			bookingRequest.setlInvoiceGenarateSlot(shiftBookingService.getInvoiceSlotList(voyageId));
			bookingRequest.setlInvoiceGenarateCustomer(shiftBookingService.getInvoiceCustomerList(voyageId));
			// bookingRequest.setVoyagePortList(shiftBookingService.getVoyagePort(voyageId));
			bookingRequest.setSuccess(true);
		} catch (Exception e) {
			bookingRequest.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bookingRequest;
	}

	@RequestMapping(value = "/getToPol")
	public @ResponseBody ShiftBookingResultBean getToPol(@RequestBody ShiftBookingHeader shiftBooking) throws CustomException {
		System.out.println("to pol ");
		ShiftBookingResultBean bookingRequest = new ShiftBookingResultBean();

		try {
			System.out.println(shiftBooking.getVoyageId());
			System.out.println(shiftBooking.getVoyageIdTo());
			System.out.println(shiftBooking.getPol());
			System.out.println(shiftBooking.getPolTo());
			System.out.println(shiftBooking.getPod());
			System.out.println(shiftBooking.getPodTo());
			bookingRequest.setVoyagePortList(shiftBookingService.getVoyagePortPol(shiftBooking));
			bookingRequest.setSuccess(true);
		} catch (Exception e) {
			bookingRequest.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bookingRequest;
	}

	@RequestMapping(value = "/getToPod")
	public @ResponseBody ShiftBookingResultBean getToPod(@RequestBody ShiftBookingHeader shiftBooking) throws CustomException {
		System.out.println("to pol ");
		ShiftBookingResultBean bookingRequest = new ShiftBookingResultBean();

		try {
			System.out.println(shiftBooking.getVoyageId());
			System.out.println(shiftBooking.getVoyageIdTo());
			System.out.println(shiftBooking.getPol());
			System.out.println(shiftBooking.getPolTo());
			System.out.println(shiftBooking.getPod());
			System.out.println(shiftBooking.getPodTo());
			bookingRequest.setVoyagePortList(shiftBookingService.getVoyagePortPod(shiftBooking));
			bookingRequest.setSuccess(true);
		} catch (Exception e) {
			bookingRequest.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bookingRequest;
	}

	@RequestMapping("/checkArrDptExist")
	public @ResponseBody ShiftBookingResultBean checkArrDptExist(@RequestBody ShiftBookingHeader shiftBookingObj) throws CustomException {
		ShiftBookingResultBean objsummarybean = new ShiftBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("Check Arrival/Departure method");
			System.out.println(shiftBookingObj.getShiftBookingDetails().size());
			System.out.println(shiftBookingObj.getVoyageIdTo());
			objsummarybean = shiftBookingService.checkArrDptExist(shiftBookingObj, userId);

		} catch (Exception e) {
			if (e.getMessage() != null) {
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}

	@RequestMapping("/checkProformaExist")
	public @ResponseBody ShiftBookingResultBean checkProformaExist(@RequestBody ShiftBookingHeader shiftBookingObj) throws CustomException {
		ShiftBookingResultBean objsummarybean = new ShiftBookingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objsummarybean.setSuccess(true);
		try {
			System.out.println("Check Arrival/Departure method");
			System.out.println(shiftBookingObj.getShiftBookingDetails().size());
			System.out.println(shiftBookingObj.getVoyageIdTo());
			objsummarybean = shiftBookingService.checkProformaExist(shiftBookingObj, userId);

		} catch (Exception e) {
			if (e.getMessage() != null) {
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}
}
