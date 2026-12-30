package com.feedertech.salesmktg.bkgrequest;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import javax.sql.DataSource;


import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.joda.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceBean;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDAO;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryService;
import com.feedertech.salesmktg.provBkgRequest.ProvBookingRequestDAO;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingDAO;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingHeader;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingResultBean;

@SuppressWarnings("rawtypes")
@Service
public class BookingRequestServiceImpl implements BookingRequestService {

	@Autowired
	BookingRequestDAO bookingRequestDAO;

	@Autowired
	ProvBookingRequestDAO provBookingRequestDAO;
	
	@Autowired
	TranshipmentBookingDAO transhipmentDAO;

	@Autowired
	private LoadingSummaryDAO objLoadingSummaryDAO;
	
	@Autowired
	private CommonUtilityDAO commonDAO;

	@Autowired
	private ProformaInvoiceService proformainvoiceservice;
	
	@Autowired
	private ProformaBookingSummaryService proformabookingSummaryService;
	

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Override
	public List<BookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingRequestDAO.getBookingRequestList(limit, offset, formCode, userId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
	}

	@Transactional
	@Override
	public BookingRequestResultBean addBookingRequest(BookingRequestDTO bookingRequestData) throws Exception {
		BookingRequestResultBean objRequestResultBean = new BookingRequestResultBean();
		BookingRequestResultBean rsBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean errorFlag = false;
		Boolean tpPqCheck = false;
		List<String> errorListCreditCustomer = new ArrayList<>();
		try {
			// Row Wise Iteration
//			System.out.println("service call update start"+LocalDateTime.now());
			String bookReqNo = bookingRequestDAO.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(), bookingRequestData.getBookingRequestHeader().getVoyageNo());
//			System.out.println("Before edit inside update "+LocalDateTime.now());
			List<BookingRequest> availablebookingRequest = bookingRequestDAO.editBookingRequest(bookReqNo, false, null,0).getBookingRequest();
//			System.out.println("after edit inside update "+LocalDateTime.now());
			objRequestResultBean = getValidationRules(bookingRequestData,availablebookingRequest);
			
			if (!objRequestResultBean.isSuccess()) {
		        return objRequestResultBean; // RETURN HERE. No IDs generated, no DB inserts.
		    }
			
			errorListCreditCustomer = objRequestResultBean.getErrorListCreditCustomer();
//			System.out.println("after validation inside update "+LocalDateTime.now());
			Set<String> error=purchaseQuoteConfirmationMail1(bookingRequestData,1);
			if(error!=null && !error.isEmpty()){
				tpPqCheck = (bookingRequestDAO.getVoyageType(bookingRequestData.getBookingRequestHeader().getVoyageNo())).equals("T") ? true : false;
			}
			errorFlag = objRequestResultBean.isSuccess();
			if (errorFlag && !tpPqCheck) {
				String bookingRequestNo = bookingRequestDAO.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(),
						bookingRequestData.getBookingRequestHeader().getVoyageNo());

				if (StringUtils.isEmpty(bookingRequestNo)) {
					objRequestResultBean = bookingRequestDAO.addBookingRequest(bookingRequestData, userDetails.isAgent(),
							userDetails.getUserPortStr());
					objRequestResultBean.setSuccess(true);
				} else {
					bookingRequestData.getBookingRequestHeader().setBookingRequestNo(bookingRequestNo);
					rsBean = bookingRequestDAO.updateBookingRequest(bookingRequestData,availablebookingRequest);
					if (rsBean.isSuccess()) {
						objRequestResultBean = bookingRequestDAO.editBookingRequest(bookingRequestData.getBookingRequestHeader()
								.getBookingRequestNo(), userDetails.isAgent(), userDetails.getUserPortStr(),1);
						// objRequestResultBean.setPortsSplitList(bookingRequestDAO.getSplitPortDetails(bookingRequestData));
						objRequestResultBean.setSuccess(true);
						objRequestResultBean.setDetailIdList(rsBean.getDetailIdList()); // Proforma Invoice Insertion 
						List<String> list = new ArrayList<>();
						if(rsBean.getMessage()!=null && !rsBean.getMessage().isEmpty()){
							list.add(rsBean.getMessage());							
						}
						if(objRequestResultBean.getErrorList()!=null){
							list.addAll(objRequestResultBean.getErrorList());
						}
						objRequestResultBean.setErrorList(list);
					}
				}
				objRequestResultBean.setAgent(userDetails.isAgent());
			}
			if(error.size()>0){
				List<String> list = new ArrayList<>(error);
				if(objRequestResultBean.getErrorList()!=null){
					list.addAll(objRequestResultBean.getErrorList());
				}
				objRequestResultBean.setErrorList(list);
//				objRequestResultBean.setSuccess(false);
			}
			
			if(errorListCreditCustomer!=null && errorListCreditCustomer.size()>0){
				objRequestResultBean.setErrorListCreditCustomer(errorListCreditCustomer);
			}
//			System.out.println("service call update end"+LocalDateTime.now());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objRequestResultBean;
	}
	
	private Set<String> purchaseQuoteConfirmationMail1( BookingRequestDTO objLoadingSummaryDTOBean,int id){
//		List<LoadingSummaryBean> filteredVoyage=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary());
//		List<LoadingSummaryBean> filteredVoyage=new ArrayList<LoadingSummaryBean>();
		String error="";
		Set<String> voyageset=new HashSet<>();
		Set<String> errorSet=new HashSet<>();
		
//		String[] splitPol = PolwithSeq.split("-");
//		pol = splitPol[1];
//		BigDecimal polSeq = new BigDecimal(splitPol[0]);

		
		
//		BigDecimal podSeq = new BigDecimal(splitPod[0]);
		
		String voyageNo = objLoadingSummaryDTOBean.getBookingRequestHeader().getVoyageNo();
		
		
		
		
		for( BookingRequest pickVoyage :objLoadingSummaryDTOBean.getBookingRequest()){
			String PolwithSeq = pickVoyage.getPol();
			String PodwithSeq = pickVoyage.getPod();
			if(id==0){
				PolwithSeq = pickVoyage.getPolSequence() + "-" + (pickVoyage.getPol());
				PodwithSeq = pickVoyage.getPodSequence() + "-" + (pickVoyage.getPod());
			}
			String mlo = pickVoyage.getMlo();
			String[] splitPod = PodwithSeq.split("-");
//			String pod = splitPod[1];
			if(splitPod.length>1){
				voyageset.add(voyageNo+"~"+PolwithSeq+"~"+splitPod[1]+"~"+mlo);
			}
			
//			voyageset.add(objLoadingSummaryDTOBean.getBookingRequestHeader().getVoyageNo()+"~"+pickVoyage.getPol()+"~"+((id == 0) ? pickVoyage.getPodSequence()+"-"+pickVoyage.getPod() : pickVoyage.getPod()));
		}
		if (voyageset.size() > 0 ) {
			errorSet=bookingRequestDAO.purchaseQuoteCheck(voyageset);
//			for (String voyagePortDtls : voyageset) {
//				String splitVoyagePortDtls[] = voyagePortDtls.split("~");
//				boolean isVoyage = objLoadingSummaryDAO.purcahseQuoteConfirmation(splitVoyagePortDtls[0]);
//				if (isVoyage) {
//					boolean isPQavailble = bookingRequestDAO.checkPurchaseQuotaionExistOrNot(splitVoyagePortDtls[0], splitVoyagePortDtls[1], splitVoyagePortDtls[2]);
//					if (!isPQavailble) {
//						errorSet.add("Purchase Quote is not available for POL : " + splitVoyagePortDtls[1].substring(splitVoyagePortDtls[1].indexOf("-") + 1)
//								+ " , POD :" + splitVoyagePortDtls[2].substring(splitVoyagePortDtls[2].indexOf("-") + 1) + "<br>");
//					}
//				}
//			}
		}
//		for(String s : errorSet){
//			error +=s;	
//		}
	return errorSet;
	}
	
	@Override
	public BookingRequestResultBean addBookingRequestDraft(BookingRequestDTO bookingRequestData) {
		BookingRequestResultBean objRequestResultBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// Row Wise Iteration
			objRequestResultBean = getValidationRulesForDraft(bookingRequestData);
//			Set<String> error=purchaseQuoteConfirmationMail1(bookingRequestData,1);
			if (objRequestResultBean.isSuccess()) {
				String bookingRequestNo = provBookingRequestDAO.getDraftBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(),
						bookingRequestData.getBookingRequestHeader().getVoyageNo());
					objRequestResultBean = bookingRequestDAO.addBookingRequestDraftProv(bookingRequestData, userDetails.isAgent(),
							userDetails.getUserPortStr(),bookingRequestNo);
					if (objRequestResultBean.getBookingRequest().size() == 0) {
						objRequestResultBean.setSuccess(false);
						List<String> errorArry=new ArrayList<>();
						errorArry.add("No Draft Records to Save");
						objRequestResultBean.setErrorList(errorArry);
					} else {
						objRequestResultBean.setSuccess(true);
					}
				objRequestResultBean.setAgent(userDetails.isAgent());
			}
//			if(error.size()>0){
//				List<String> list = new ArrayList<String>(error);
//				if(objRequestResultBean.getErrorList()!=null){
//					list.addAll(objRequestResultBean.getErrorList());
//				}
//				objRequestResultBean.setErrorList(list);
//				objRequestResultBean.setSuccess(false);
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objRequestResultBean; 
	}
	@SuppressWarnings({ "unchecked", "unused" })
	private BookingRequestResultBean getValidationRulesForDraft(BookingRequestDTO bookingRequestData) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		BookingRequestResultBean objRequestResultBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<String> errorList = new ArrayList<>();
		List<String> errorListCreditCustomer = new ArrayList<>();
		List<BookingRequest> mloList = bookingRequestDAO.getmlo();
		List<BookingRequest> polList = bookingRequestDAO.getpol(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr(),userDetails.getCompanyCode());
		List<BookingRequest> podList = bookingRequestDAO.getpod(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr(),userDetails.getCompanyCode());

		resultBean = transhipmentDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
		List<TranshipmentBookingHeader> fpodList = resultBean.getFpodList();
		List<BookingRequest> slotList = bookingRequestDAO.getslot();
		List<BookingRequest> subSlotList = bookingRequestDAO.getSubSlotList();
		List<BookingRequest> stackLsit = bookingRequestDAO.getstackAll();
		String error = "";
		String errorCreditCustomer = "";
		boolean errorFlag = false;
		try {
			String activityTypeCount = bookingRequestDAO.getVoyageActivityOwn(bookingRequestData.getBookingRequestHeader().getVoyageNo());
			// Row Wise Iteration
			for (int index = 0; index < bookingRequestData.getBookingRequest().size(); index++) {
				if((CommonExcelUtils.checkEmptyString(bookingRequestData.getBookingRequest().get(index).getDraftVal()).equals("") ||
						bookingRequestData.getBookingRequest().get(index).getDraftVal().equals("DRAFT")) && bookingRequestData.getBookingRequest().get(index).getMlo() != null && bookingRequestData.getBookingRequest().get(index).getMlo() != ""){
				int i = index + 1;
				error = "";
				boolean isAvailable = false, isSlot = false, isSubSlot = false, isStackLsit = false, isPol = false, ispod = false, isfpod = false;

				// Mlo
				BookingRequest objBookingRequest = bookingRequestData.getBookingRequest().get(index);
				if (!StringUtils.isEmpty(objBookingRequest.getMlo())) {

					for (int mloid = 0; mloid < mloList.size(); mloid++) {
						if (objBookingRequest.getMlo().equalsIgnoreCase(String.valueOf(mloList.get(mloid)))) {
							isAvailable = true;
						}
					}
					if (!isAvailable)
						error += "Row :" + i + " Customer doesn't match <br>";

					
					// Slot and Sub SLot
					String subSlotShortName = objBookingRequest.getSubslotShortName() != null ? objBookingRequest.getSubslotShortName()
							: objBookingRequest.getSlotShortName();
					objBookingRequest.setSubslotShortName(subSlotShortName);
					for (int slotid = 0; slotid < slotList.size(); slotid++) {
						if (objBookingRequest.getSlotShortName().equalsIgnoreCase(slotList.get(slotid).getSlotShortName())) {
							isSlot = true;
						}
					}
					for (int subSlotid = 0; subSlotid < subSlotList.size(); subSlotid++) {
						if (objBookingRequest.getSubslotShortName().equalsIgnoreCase(subSlotList.get(subSlotid).getSlotShortName())) {
							isSubSlot = true;
						}
					}
					if (!isSlot)
						error += "Row :" + i + " Slot doesn't match <br>";

					if (!isSubSlot)
						error += "Row :" + i + " SubSlot doesn't match <br>";

					if (activityTypeCount.matches("A0001")  && (!objBookingRequest.getSlotShortName().equalsIgnoreCase("MARSALINER"))) {
						error += "Row :" + i + " " +objBookingRequest.getSlotShortName()+" - Slot is not allowed for this voyage activity type OWN OPERATING SHIPS <br>";					
					}
					if (activityTypeCount.matches("A0003")  && (!objBookingRequest.getSlotShortName().equalsIgnoreCase("MARSALINER"))) {
						error += "Row :" + i + " " +objBookingRequest.getSlotShortName()+" - Slot is not allowed for this voyage activity type SLOT PURCHASE OPERATIONS <br>";					
					}
					// Stack List
					// if data contra

					String stackCode = objBookingRequest.getStackCode() != null ? objBookingRequest.getStackCode().trim() : objBookingRequest
							.getStackCode();
					if (!StringUtils.isEmpty(stackCode)) {
						String[] availStack = objBookingRequest.getStackCode().split(",");
						for (String stack : availStack) {
							for (int stackid = 0; stackid < stackLsit.size(); stackid++) {
								if (stack.toUpperCase().equalsIgnoreCase(stackLsit.get(stackid).getStackCode())) {
									isStackLsit = true;
									break;
								} else {
									isStackLsit = false;
								}
							}
							if (!isStackLsit) {
								break;
							}
						}

					} else {
						String slot = objBookingRequest.getSlot() != null ? objBookingRequest.getSlot().trim() : objBookingRequest.getSlotShortName();
						String polsplit[] = objBookingRequest.getPol().split("-");
						String podsplit[] = objBookingRequest.getPod().split("-");
						String fpodsplit[] = objBookingRequest.getFpod().split("-");
						if (((polsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000"))) 
								||  ((!podsplit[1].toString().equalsIgnoreCase(fpodsplit[0].toString())) && (podsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000")))) {
							isStackLsit = true;
							error += "Row :" + i + " Stack is mandatory for MARSALINER slot <br>";
						} else {
							isStackLsit = true;
						}
						/*if ((polsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000"))) {
							isStackLsit = true;
							error += "Row :" + i + " Stack Should be manadatory <br>";
						} else {
							isStackLsit = true;
						}*/
					}

					if (!isStackLsit)
						error += "Row :" + i + " Stack doesn't match <br>";

					// Pol List
					for (int polid = 0; polid < polList.size(); polid++) {
						if (objBookingRequest.getPol().equalsIgnoreCase(polList.get(polid).getPortCode())) {
							isPol = true;
						}
					}
					if (!isPol)
						error += "Row :" + i + " Pol doesn't match <br>";

					// Pod List
					for (int podid = 0; podid < podList.size(); podid++) {
						if (objBookingRequest.getPod().equalsIgnoreCase(podList.get(podid).getPortCode())) {
							ispod = true;
						}
					}
					if (!ispod)
						error += "Row :" + i + " Pod doesn't match <br>";

					// fPod List
					String fPod = objBookingRequest.getFpod() != null ? objBookingRequest.getFpod() : objBookingRequest.getPod();
					objBookingRequest.setFpod(fPod);
					for (int fpodid = 0; fpodid < fpodList.size(); fpodid++) {

						if (checkNullValue(objBookingRequest.getFpod()).equalsIgnoreCase(checkNullValue(fpodList.get(fpodid).getId()))) {
							isfpod = true;
						}
					}
					if (!isfpod)
						error += "Row :" + i + " Fpod doesn't match <br>";

					if (!error.equalsIgnoreCase("")) {
						errorList.add(error);
					}

					if (!errorCreditCustomer.equalsIgnoreCase("")) {
						errorListCreditCustomer.add(errorCreditCustomer);
					}
				}

				if (!StringUtils.isEmpty(objBookingRequest.getShipment())) {
					if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
							BookingConstants.Shipment.getEnumByString(objBookingRequest.getShipment()))) {
						error += "Row :" + i + " Shipment doesn't match <br>";
					}
				}

				if (!StringUtils.isEmpty(objBookingRequest.getSpecial())) {
					if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
							BookingConstants.Special.getEnumByString(objBookingRequest.getSpecial()))) {
						error += "Row :" + i + " Special doesn't match <br>";
					}
				}
				if (!StringUtils.isEmpty(objBookingRequest.getBillingTerms())) {
					if (!EnumUtils.isValidEnum(BookingConstants.BillingTerms.class,
							BookingConstants.BillingTerms.getEnumByString(objBookingRequest.getBillingTerms()))) {
						error += "Row :" + i + " Billing Terms doesn't match <br>";
					}
				}

			}
			if (errorList.size() > 0) {
				errorFlag = false;
				objRequestResultBean.setSuccess(false);
				objRequestResultBean.setErrorList(errorList);
			} else {
				errorFlag = true;
				objRequestResultBean.setSuccess(true);
				objRequestResultBean.setErrorListCreditCustomer(errorListCreditCustomer);
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objRequestResultBean;
	
	}

	@Override
	public BookingRequestResultBean updateBookingRequest(BookingRequestDTO bookingRequestData) throws Exception {
		BookingRequestResultBean objRequestResultBean = new BookingRequestResultBean();
		BookingRequestResultBean rsBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		bookingRequestData.getBookingRequestHeader().setAgent(userDetails.isAgent());
		bookingRequestData.getBookingRequestHeader().setUserPortStr(userDetails.getUserPortStr());
		boolean errorFlag = false;
		try {
			String bookReqNo = bookingRequestDAO.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(), bookingRequestData.getBookingRequestHeader().getVoyageNo());
			List<BookingRequest> availablebookingRequest = bookingRequestDAO.editBookingRequest(bookReqNo, false, null,0).getBookingRequest();
			objRequestResultBean = getValidationRules(bookingRequestData,availablebookingRequest);
//			Set<String> error=purchaseQuoteConfirmationMail1(bookingRequestData,1);
			errorFlag = objRequestResultBean.isSuccess();
			if (errorFlag ) {
				if (!StringUtils.isEmpty(bookingRequestData.getBookingRequestHeader().getBookingRequestNo())) {
					rsBean = bookingRequestDAO.updateBookingRequest(bookingRequestData,availablebookingRequest);
					objRequestResultBean.setSuccess(rsBean.isSuccess());
					List<String> list = new ArrayList<>();
					if(rsBean.getMessage()!=null && !rsBean.getMessage().isEmpty()){
						list.add(rsBean.getMessage());							
					}
					if(objRequestResultBean.getErrorList()!=null){
						list.addAll(objRequestResultBean.getErrorList());
					}
					objRequestResultBean.setErrorList(list);
				} else {
					String bookingRequestNo = bookingRequestDAO.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(),
							bookingRequestData.getBookingRequestHeader().getVoyageNo());
					if (StringUtils.isEmpty(bookingRequestNo)) {
						BookingRequestResultBean bookingRequestResultBean = bookingRequestDAO.addBookingRequest(bookingRequestData,
								userDetails.isAgent(), userDetails.getUserPortStr());
						objRequestResultBean.setSuccess(bookingRequestResultBean.isSuccess());
						objRequestResultBean.setBookingRequestHeader(bookingRequestResultBean.getBookingRequestHeader());
						objRequestResultBean.setDetailIdList(bookingRequestResultBean.getDetailIdList());
					} else {
						bookingRequestData.getBookingRequestHeader().setBookingRequestNo(bookingRequestNo);
						rsBean = bookingRequestDAO.updateBookingRequest(bookingRequestData,availablebookingRequest);
						if (rsBean.isSuccess()) {
							objRequestResultBean = bookingRequestDAO.editBookingRequest(bookingRequestData.getBookingRequestHeader()
									.getBookingRequestNo(), userDetails.isAgent(), userDetails.getUserPortStr(),1);
							// objRequestResultBean.setPortsSplitList(bookingRequestDAO.getSplitPortDetails(bookingRequestData));
							objRequestResultBean.setSuccess(true);
							List<String> list = new ArrayList<>();
							if(rsBean.getMessage()!=null && !rsBean.getMessage().isEmpty()){
								list.add(rsBean.getMessage());							
							}
							if(objRequestResultBean.getErrorList()!=null){
								list.addAll(objRequestResultBean.getErrorList());
							}
							objRequestResultBean.setErrorList(list);
						}
					}
				}
			}
//			if(error.size()>0){
//				List<String> list = new ArrayList<String>(error);
//				if(objRequestResultBean.getErrorList()!=null){
//					list.addAll(objRequestResultBean.getErrorList());
////				}
//				objRequestResultBean.setErrorList(list);
//				objRequestResultBean.setSuccess(false);
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objRequestResultBean;
	}

	@Override
	public BookingRequestResultBean editBookingRequest(String bookingRequestId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestResultBean bookingRequestResultBean = bookingRequestDAO.editBookingRequest(bookingRequestId, userDetails.isAgent(),
				userDetails.getUserPortStr(),0);
		bookingRequestResultBean.setAgent(userDetails.isAgent());
		return bookingRequestResultBean;
	}

	@Override
	public BookingRequestResultBean editBookingRequestPol(String bookingRequestId, List<String> polList,List<String> podList,String slot) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String pol = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(polList));
		String pod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(podList));
		
		if (!pol.equals("")) {
			String[] pollist = pol.split(",");
			pol="";
			for (int i = 0; i < pollist.length; i++) {
				pol += "'" + pollist[i] + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
		}
		
		if (!pod.equals("")) {
			String[] podlist = pod.split(",");
			pod="";
			for (int i = 0; i < podlist.length; i++) {
				pod += "'" + podlist[i] + "',";
			}
			StringBuilder str = new StringBuilder(pod);
			pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
		}
		
		if (!slot.equals("")) {

		}
		
		BookingRequestResultBean bookingRequestResultBean = bookingRequestDAO.editBookingRequestPol(bookingRequestId, userDetails.isAgent(), pol,pod,slot);
		bookingRequestResultBean.setAgent(userDetails.isAgent());
		return bookingRequestResultBean;
	}

	@Override
	@Transactional
	public boolean deleteBookingRequest(String bookingDetailId, String bookingRequestId) throws Exception {
		return bookingRequestDAO.deleteBookingRequest(bookingDetailId, bookingRequestId);
	}

	@Override
	public BookingRequestResultBean getvessel(String formCode) {
		BookingRequestResultBean objBookingRequestResultBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		objBookingRequestResultBean = bookingRequestDAO.getvessel(formCode, userDetails.getUserId());
		objBookingRequestResultBean.setAgent(userDetails.isAgent());
		return objBookingRequestResultBean;
	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getvesselcapacity(vessel, sector);
	}
	

	@Override
	public BookingRequestResultBean checkAvailVoyage(String vesselId, String voyageNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return bookingRequestDAO.checkAvailVoyage(vesselId, voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());
	}

	@Override
	public List getslot() {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getslot();
	}

	@Override
	public List<BookingRequest> getSubSlotList() {
		return bookingRequestDAO.getSubSlotList();
	}

	@Override
	public BookingRequestResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getvoyage(vesselId);
	}

	@Override
	public List getpol(String voyageNo, boolean isAgent, String portList,String userCompany) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getpol(voyageNo, isAgent, portList,userCompany);
	}
	
	@Override
	public List getportiso(String voyageNo, boolean isAgent, String portList,String userCompany) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getportiso(voyageNo, isAgent, portList,userCompany);
	}

	@Override
	public List getPortIsoMaster() {
		return bookingRequestDAO.getPortIsoMaster();
	}

	
	@Override
	public List getIsoMaster(String vesselId) {
		return bookingRequestDAO.getIsoMaster(vesselId);
	}
	@Override
	public List getPortIsoMap() {
		return bookingRequestDAO.getPortIsoMap();
	}

	@Override
	public BookingRequestResultBean getservice(String voyageNo) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getservice(voyageNo);
	}

	@Override
	public List getmlo() {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getmlo();
	}

	@Override
	public List<BookingRequestHeader> getVesselVoyage(String vessel) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getVesselVoyage(vessel);
	}

	@Override
	public BookingRequestResultBean getVoyage(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return bookingRequestDAO.getVoyage(formCode, userDetails.getUserId());
	}
	
	@Override
	public BookingRequestResultBean getPayerDetails(String payerCode) {
		
		return bookingRequestDAO.getPayerDetails(payerCode);
	}

	@Override
	public List getPriorityLoading(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception {
		return bookingRequestDAO.getPriorityLoading(vesselId,voyageId, sectorId, bookingDate,tableName);
	}

	@Override
	public List getAllocationTeus(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception {
		return bookingRequestDAO.getAllocationTeus(vesselId,voyageId, sectorId, bookingDate,tableName);
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception {
		return bookingRequestDAO.fetchvesselcapacity(pol, pod, voyageId);
	}

	@Override
	public List getstack() {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getstack();
	}

	@Override
	public List fetchpayerCode(String mloShortName) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.fetchpayerCode(mloShortName);
	}

	@Override
	public BookingRequestResultBean getMoves(MovesBean movesObj) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getMoves(movesObj);

	}

	@Transactional
	@Override
	public String uploadFile(MultipartFile file, String actionFlag) {

		String alertMsg = "";
		String alertMsgCreditCustomer = "";
		boolean isOverWriteable = false;
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			BookingRequestHeader objBookingRequestHeader = new BookingRequestHeader();
			String veselCode = "";
			String voyageCode = "";
			String sectorCode = "";
			HSSFRow vesselcode = (HSSFRow) sheet.getRow(0);
			Cell vesselcodecel = vesselcode.getCell(2);
			if (vesselcodecel == null) {
				alertMsg = "Vessel is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (vesselcodecel.getCellType() == 1) {
				veselCode = checkNullValue(vesselcodecel.getStringCellValue()).trim();
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg = "Vessel Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Vessel  Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}
			HSSFRow voyagecode = (HSSFRow) sheet.getRow(1);
			Cell voyagecodecel = voyagecode.getCell(2);
			if (voyagecodecel == null) {
				alertMsg = "Voyage is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (voyagecodecel.getCellType() == 1) {
				voyageCode = checkNullValue(voyagecodecel.getStringCellValue()).trim();
			} else if (voyagecodecel.getCellType() == 0) {
				alertMsg = "Voyage Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Voyage  Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}
			String activityTypeCount = bookingRequestDAO.getVoyageActivityOwn(voyageCode);

			HSSFRow sectorcode = (HSSFRow) sheet.getRow(2);
			Cell sectorcodecel = sectorcode.getCell(2);
			if (sectorcodecel == null) {
				alertMsg = "Sector is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (sectorcodecel.getCellType() == 1) {
				sectorCode = checkNullValue(sectorcodecel.getStringCellValue()).trim();
				
				if (userDetails.getUserId().equalsIgnoreCase("E888")) {
					if (!sectorCode.equalsIgnoreCase("UAE COASTAL")) {
						alertMsg = sectorCode + " - Service access is not available for your Login!";
						return alertMsg;
					}
				}
			} else if (sectorcodecel.getCellType() == 0) {
				alertMsg = "Sector Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Sector  Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}

			if (!bookingRequestDAO.checkVslVoySer(veselCode, voyageCode, sectorCode)) {
				alertMsg = "Please check Vessel, Voyage and Service for validity and combination";
				return alertMsg;
			}

			objBookingRequestHeader.setVesselId(veselCode);
			objBookingRequestHeader.setVoyageNo(voyageCode);
			objBookingRequestHeader.setSectorId(sectorCode);
			String bookReqNo = bookingRequestDAO.getBookingId(veselCode,voyageCode);
			List<BookingRequest> availablebookingRequest = bookingRequestDAO.editBookingRequest(bookReqNo, false, null,0).getBookingRequest();
			String service=bookingRequestDAO.getserviceBasedLocation(voyageCode);
			HashMap<String, String> mloMap = new HashMap<>();
			HashMap<String, String> stackmap = new HashMap<>();
			HashMap<String, String> portmap = new HashMap<>();
			HashMap<String, String> seqmap = new HashMap<>();
			HashMap<String, String> portseqmap = new HashMap<>();
			HashMap<String, String> podPortmap = new HashMap<>();
			HashMap<String, String> podSeqmap = new HashMap<>();
			HashMap<String, String> podPortseqmap = new HashMap<>();
			HashMap<String, String> slot = new HashMap<>();
			HashMap<String, String> subSlot = new HashMap<>();
			List<HashMap<String, String>> polList = new ArrayList<>();
			List<HashMap<String, String>> podList = new ArrayList<>();
			TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
			if(!userDetails.getCompanyCode().equals("C0001")){
				resultBean = bookingRequestDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
			}else{
				resultBean = transhipmentDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
			}
			List<TranshipmentBookingHeader> fpodList = resultBean.getFpodList();
			mloMap = bookingRequestDAO.getCustomer();
			stackmap = bookingRequestDAO.getStackAll();
			polList = bookingRequestDAO.getPort(veselCode, voyageCode);
			podList = bookingRequestDAO.getPodPort(veselCode, voyageCode);
			if (polList.size() > 0) {
				portmap = polList.get(0);
				seqmap = polList.get(1);
				portseqmap = polList.get(2);
			}
			if (podList.size() > 0) {
				podPortmap = podList.get(0);
				podSeqmap = podList.get(1);
				podPortseqmap = podList.get(2);
			}
			slot = bookingRequestDAO.getSlot();
			subSlot = bookingRequestDAO.getsubSlot();

			List<BookingRequest> detailList = new ArrayList<>();
			for (int rowCount = 5 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				BookingRequest bean = new BookingRequest();
				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				int rownnum = rowCount + 1;
				System.out.println("row+++++++++++++++++++++++=" + row);
				if (row != null && row.getCell(0)!=null  && row.getCell(2)!=null) {

					/* Mlo validation check starts and set value */

					Cell mlocell = row.getCell(0);
					if (mlocell == null) {
						alertMsg = "MLO is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (mlocell.getCellType() == 1) {
						String mlo = checkNullValue(mlocell.getStringCellValue()).trim();
						System.out.println("mlo+++++++++++++++"+mlo);
						if (checkNullValue(mloMap.get(mlo)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + mlo + " MLO not in system");
							sb.append("<br>");
						} else {
							bean.setMlo(mlo);
						}
					} else if (mlocell.getCellType() == 0) {
						alertMsg = "MLO Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "MLO  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					/* Mlo validation check ends */

					/* Pol validation check starts and set value */
					String polseq = "";
					String pol = "";
					Cell polcell = row.getCell(2);

					if (polcell == null) {
						alertMsg = "POL is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polcell.getCellType() == 1) {
						pol = checkNullValue(polcell.getStringCellValue()).trim();
						if (checkNullValue(portmap.get(pol)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + pol + " POL not in system");
							sb.append("<br>");
						} else {
							if (userDetails.isAgent()) {
								if (userDetails.getUserPortStr().contains(pol)) {
									bean.setPol(pol);
								} else {
									sb.append("Row " + rownnum + "-" + pol + " POL port access not available! Excel file cannot be uploaded.");
									sb.append("<br>");									
								}
							} else {
								bean.setPol(pol);
							}
						}
					} else if (polcell.getCellType() == 0) {
						alertMsg = "POL Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "POL  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell polseqcell = row.getCell(3);
					if (polseqcell == null) {
						alertMsg = "POL SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polseqcell.getCellType() == 1) {
						polseq = checkNullValue(polseqcell.getStringCellValue()).trim();
						if (checkNullValue(seqmap.get(polseq)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}
						bean.setPolSequence(Integer.parseInt(polseq));
					} else if (polseqcell.getCellType() == 0) {
						polseq = getDoubleValue(String.valueOf(polseqcell.getNumericCellValue()));
						if (checkNullValue(seqmap.get(polseq)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}
						bean.setPolSequence(Integer.parseInt(polseq));
					} else {
						alertMsg = "POL SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if (!pol.isEmpty() && !polseq.isEmpty()) {
						if (!checkNullValue(portseqmap.get(polseq)).trim().equalsIgnoreCase(pol.trim())) {
							sb.append("Row " + rownnum + "-" + pol + " Port Seq " + polseq + " is Wrong");
							sb.append("<br>");
						}

					}
					/* Pol validation check ends */

					/* Pod validation check starts and set value */
					String podseq = "";
					String pod = "";
					Cell podcell = row.getCell(4);
					if (podcell == null) {
						alertMsg = "POD is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podcell.getCellType() == 1) {
						pod = checkNullValue(podcell.getStringCellValue()).trim();
						if (checkNullValue(podPortmap.get(pod)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + pod + " POD not in system");
							sb.append("<br>");
						} else {
							bean.setPod(pod);
						}
					} else if (podcell.getCellType() == 0) {
						alertMsg = "POD Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "POD  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell podseqcell = row.getCell(5);
					if (podseqcell == null) {
						alertMsg = "POD SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podseqcell.getCellType() == 1) {
						podseq = getDoubleValue(checkNullValue(podseqcell.getStringCellValue()).trim());
						if (checkNullValue(podSeqmap.get(podseq.trim())).isEmpty()) {
							sb.append("Row " + rownnum + "-" + podseq + " POD SEQ not in system");
							sb.append("<br>");
						} else {
							bean.setPodSequence(Integer.parseInt(podseq));
						}
					} else if (podseqcell.getCellType() == 0) {
						podseq = getDoubleValue(String.valueOf(podseqcell.getNumericCellValue()));
						if (checkNullValue(podSeqmap.get(podseq.trim())).isEmpty()) {
							sb.append("Row " + rownnum + "-" + podseq + " POD SEQ not in system");
							sb.append("<br>");
						} else {
							bean.setPodSequence(Integer.parseInt(podseq));
						}
					} else {
						alertMsg = "POD SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					/*
					 * if (!pod.isEmpty() && !podseq.isEmpty()) {
					 * 
					 * if (checkNullValue(portseqmap.get(podseq)) != pod) {
					 * sb.append("Row " + rownnum + "-" + pod + " Port POD Seq "
					 * + podseq + " is Wrong"); sb.append("<br>"); }
					 * 
					 * }
					 */

					if (!pod.isEmpty() && !podseq.isEmpty()) {
						if (!checkNullValue(podPortseqmap.get(podseq)).trim().equalsIgnoreCase(pod.trim())) {
							sb.append("Row " + rownnum + "-" + pod + " Port Seq " + podseq + " is Wrong");
							sb.append("<br>");
						}
					}
					/* Pod validation check ends */

					// POL SEQUENCE GREATER THAN POD VALIDATION
					if (!polseq.isEmpty() && !podseq.isEmpty()) {
						if (Integer.parseInt(polseq) > Integer.parseInt(podseq)) {
							sb.append("Row " + rownnum + "-" + pol + " Seq Shouldn't Greater than " + pod + " Seq");
							sb.append("<br>");
						}
					}

					/* FPod validation check starts and set value */
					boolean isFpod = false;
					String fpod = "";
					Cell fpodcell = row.getCell(6);
					if (fpodcell == null) {
					} else if (fpodcell.getCellType() == 1) {
						fpod = checkNullValue(fpodcell.getStringCellValue()).trim();
						for (TranshipmentBookingHeader header : fpodList) {
							if(checkNullValue(fpod).equalsIgnoreCase(header.getId())){
								isFpod = true;
							}
						}
						if (!isFpod) {
							sb.append("Row " + rownnum + "-" + fpod + " FPOD not in system");
							sb.append("<br>");
						} else {
							bean.setFpod(fpod);
						}

					} else if (fpodcell.getCellType() == 0) {
						alertMsg = "FPOD Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} /*
					 * else { alertMsg =
					 * "FPOD  Format is Wrong. Excel file cannot be uploaded.";
					 * return alertMsg; }
					 */
					if (checkNullValue(bean.getFpod()).isEmpty()) {
						bean.setFpod(bean.getPod());
					}
					/* FPod validation check ends */

					/* Slot validation check starts and set value */
					Cell slotcell = row.getCell(7);
					if (slotcell == null) {
						alertMsg = "SLOT is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (slotcell.getCellType() == 1) {
						String slotname = checkNullValue(slotcell.getStringCellValue()).trim();

						if (checkNullValue(slot.get(slotname)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + slotname + " Slot not in system");
							sb.append("<br>");
						} else {
							if (activityTypeCount.matches("A0001")  && (!slotname.equalsIgnoreCase("MARSALINER"))) {
								sb.append("Row :" + rownnum + " " +slotname+" - Slot is not allowed for this voyage activity type OWN OPERATING SHIPS");	
								sb.append("<br>");				
							}else if (activityTypeCount.matches("A0003")  && (!slotname.equalsIgnoreCase("MARSALINER"))) {
								sb.append("Row :" + rownnum + " " +slotname+" - Slot is not allowed for this voyage activity type SLOT PURCHASE OPERATIONS");	
								sb.append("<br>");	
							} else {
								bean.setSlot(slotname);
								bean.setSlotShortName(slotname);
							}
						}
					} else if (slotcell.getCellType() == 0) {
						alertMsg = "SLOT Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "SLOT  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					/*
					 * if (checkNullValue(bean.getSlot()).equals("SSF") ||
					 * checkNullValue(bean.getSlot()).equalsIgnoreCase("SSF")) {
					 * sb.append("Row " + rownnum + "-" +
					 * "SSF Booking not allow to uplaod"); sb.append("<br>"); }
					 */

					Cell stackcell = row.getCell(1);
					if (stackcell == null && (((checkNullValue(pol).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) || ((!bean.getPod().equalsIgnoreCase(bean.getFpod())) && (checkNullValue(pod).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) )) {
						alertMsg = "STACK should not empty for MARSALINER slot. Excel file cannot be uploaded.";
						return alertMsg;
					}
					/*if (stackcell == null && ((checkNullValue(pol).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) ) {
						alertMsg = "STACK is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}*/ else if (stackcell != null && stackcell.getCellType() == 1) {
						String stack = checkNullValue(stackcell.getStringCellValue()).trim();

						if ( stack.isEmpty() && (((checkNullValue(pol).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) || ((!bean.getPod().equalsIgnoreCase(bean.getFpod())) && (checkNullValue(pod).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) )) {
							alertMsg = "STACK should not empty for MARSALINER slot. Excel file cannot be uploaded.";
							return alertMsg;
						} 
						
						if(!stack.isEmpty()){
							if (stack.indexOf(",") != -1) {
								String[] stackarr = stack.split(",");
								for (int i = 0; i < stackarr.length; i++) {
									if (checkNullValue(stackmap.get(stackarr[i].trim())).isEmpty()) {
										sb.append("Row " + rownnum + "-" + stackarr[i] + " STACK not in system");
									}
								}

							} else {
								if (checkNullValue(stackmap.get(stack.trim())).isEmpty()) {
									sb.append("Row " + rownnum + "-" + stack + " STACK not in system");
								}
							}
						}

						bean.setStack(stack);
						bean.setStackCode(stack);

					} else if (stackcell != null && stackcell.getCellType() == 0) {
						alertMsg = "STACK Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						if (((checkNullValue(pol).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000") )) || ((!bean.getPod().equalsIgnoreCase(bean.getFpod())) && (checkNullValue(pod).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000"))) ) {
							alertMsg = "STACK should not empty for MARSALINER slot. Excel file cannot be uploaded.";
							return alertMsg;
						}
						/*if ((checkNullValue(pol).trim().contains("JEA")) && (checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER") || checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("BA1000") )) {
							alertMsg = "STACK is empty. Excel file cannot be uploaded.";
							return alertMsg;
						}*/
					} /*
					 * else { alertMsg =
					 * "STACK  Format is Wrong. Excel file cannot be uploaded.";
					 * return alertMsg; }
					 */
					Cell subslotcell = row.getCell(8);
					if (subslotcell == null) {
					alertMsg = "SUB SLOT is empty. Excel file cannot be uploaded.";
						 return alertMsg;
					} else if (subslotcell.getCellType() == 1) {
						String subslotname = checkNullValue(subslotcell.getStringCellValue()).trim();

						if (checkNullValue(subSlot.get(subslotname)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + subslotname + " Sub Slot not in system");
							sb.append("<br>");
						}
						bean.setSubslotShortCode(subslotname);
						bean.setSubslotShortName(subslotname);
					} else if (subslotcell.getCellType() == 0) {
						alertMsg = "SUB SLOT Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}/*
					 * else { alertMsg =
					 * "SUB SLOT  Format is Wrong. Excel file cannot be uploaded."
					 * ; return alertMsg; }
					 */
					if (checkNullValue(bean.getSubslotShortCode()).isEmpty()) {
						bean.setSubslotShortCode(bean.getSlot());
						bean.setSubslotShortName(bean.getSlot());
					}

					Cell m20cell = row.getCell(9);

					if (m20cell == null) {
						bean.setM20(0);
					} else if (m20cell.getCellType() == 1) {
						bean.setM20(checkNullInteger(m20cell.getStringCellValue()));
					} else if (m20cell.getCellType() == 0) {
						bean.setM20((int) m20cell.getNumericCellValue());
					} else if (m20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM20(0);
					} else {
						alertMsg = "M20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m40cell = row.getCell(10);

					if (m40cell == null) {
						bean.setM40(0);
					} else if (m40cell.getCellType() == 1) {
						bean.setM40(checkNullInteger(m40cell.getStringCellValue()));
					} else if (m40cell.getCellType() == 0) {
						bean.setM40((int) m40cell.getNumericCellValue());
					} else if (m40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM40(0);
					} else {
						alertMsg = "M40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m45cell = row.getCell(11);

					if (m45cell == null) {
						bean.setM45(0);
					} else if (m45cell.getCellType() == 1) {
						bean.setM45(checkNullInteger(m45cell.getStringCellValue()));
					} else if (m45cell.getCellType() == 0) {
						bean.setM45((int) m45cell.getNumericCellValue());
					} else if (m45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM45(0);
					} else {
						alertMsg = "M45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d20cell = row.getCell(12);

					if (d20cell == null) {
						bean.setD20(0);
					} else if (d20cell.getCellType() == 1) {
						bean.setD20(checkNullInteger(d20cell.getStringCellValue()));
					} else if (d20cell.getCellType() == 0) {
						bean.setD20((int) d20cell.getNumericCellValue());
					} else if (d20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD20(0);
					} else {
						alertMsg = "D20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d40cell = row.getCell(13);

					if (d40cell == null) {
						bean.setD40(0);
					} else if (d40cell.getCellType() == 1) {
						bean.setD40(checkNullInteger(d40cell.getStringCellValue()));
					} else if (d40cell.getCellType() == 0) {
						bean.setD40((int) d40cell.getNumericCellValue());
					} else if (d40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD40(0);
					} else {
						alertMsg = "D40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d45cell = row.getCell(14);

					if (d45cell == null) {
						bean.setD45(0);
					} else if (d45cell.getCellType() == 1) {
						bean.setD45(checkNullInteger(d45cell.getStringCellValue()));
					} else if (d45cell.getCellType() == 0) {
						bean.setD45((int) d45cell.getNumericCellValue());
					} else if (d45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD45(0);
					} else {
						alertMsg = "D45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r20cell = row.getCell(15);

					if (r20cell == null) {
						bean.setR20(0);
					} else if (r20cell.getCellType() == 1) {
						bean.setR20(checkNullInteger(r20cell.getStringCellValue()));
					} else if (r20cell.getCellType() == 0) {
						bean.setR20((int) r20cell.getNumericCellValue());
					} else if (r20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setR20(0);
					} else {
						alertMsg = "R20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r40cell = row.getCell(16);

					if (r40cell == null) {
						bean.setR40(0);
					} else if (r40cell.getCellType() == 1) {
						bean.setR40(checkNullInteger(r40cell.getStringCellValue()));
					} else if (r40cell.getCellType() == 0) {
						bean.setR40((int) r40cell.getNumericCellValue());
					} else if (r40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setR40(0);
					} else {
						alertMsg = "R40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog20cell = row.getCell(17);

					if (oog20cell == null) {
						bean.setOog20(0);
					} else if (oog20cell.getCellType() == 1) {
						bean.setOog20(checkNullInteger(oog20cell.getStringCellValue()));
					} else if (oog20cell.getCellType() == 0) {
						bean.setOog20((int) oog20cell.getNumericCellValue());
					} else if (oog20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOog20(0);
					} else {
						alertMsg = "OOG20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog40cell = row.getCell(18);

					if (oog40cell == null) {
						bean.setOog40(0);
					} else if (oog40cell.getCellType() == 1) {
						bean.setOog40(checkNullInteger(oog40cell.getStringCellValue()));
					} else if (oog40cell.getCellType() == 0) {
						bean.setOog40((int) oog40cell.getNumericCellValue());
					} else if (oog40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOog40(0);
					} else {
						alertMsg = "OOG40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri20cell = row.getCell(19);

					if (ri20cell == null) {
						bean.setRi20(0);
					} else if (ri20cell.getCellType() == 1) {
						bean.setRi20(checkNullInteger(ri20cell.getStringCellValue()));
					} else if (ri20cell.getCellType() == 0) {
						bean.setRi20((int) ri20cell.getNumericCellValue());
					} else if (ri20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setRi20(0);
					} else {
						alertMsg = "RI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri40cell = row.getCell(20);

					if (ri40cell == null) {
						bean.setRi40(0);
					} else if (ri40cell.getCellType() == 1) {
						bean.setRi40(checkNullInteger(ri40cell.getStringCellValue()));
					} else if (ri40cell.getCellType() == 0) {
						bean.setRi40((int) ri40cell.getNumericCellValue());
					} else if (ri40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setRi40(0);
					} else {
						alertMsg = "RI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mh40cell = row.getCell(21);

					if (mh40cell == null) {
						bean.setMh40(0);
					} else if (mh40cell.getCellType() == 1) {
						bean.setMh40(checkNullInteger(mh40cell.getStringCellValue()));
					} else if (mh40cell.getCellType() == 0) {
						bean.setMh40((int) mh40cell.getNumericCellValue());
					} else if (mh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setMh40(0);
					} else {
						alertMsg = "MH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell dh40cell = row.getCell(22);

					if (dh40cell == null) {
						bean.setDh40(0);
					} else if (dh40cell.getCellType() == 1) {
						bean.setDh40(checkNullInteger(dh40cell.getStringCellValue()));
					} else if (dh40cell.getCellType() == 0) {
						bean.setDh40((int) dh40cell.getNumericCellValue());
					} else if (dh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setDh40(0);
					} else {
						alertMsg = "DH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rh40cell = row.getCell(23);

					if (rh40cell == null) {
						bean.setRh40(0);
					} else if (rh40cell.getCellType() == 1) {
						bean.setRh40(checkNullInteger(rh40cell.getStringCellValue()));
					} else if (rh40cell.getCellType() == 0) {
						bean.setRh40((int) rh40cell.getNumericCellValue());
					} else if (rh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setRh40(0);
					} else {
						alertMsg = "RH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell di20cell = row.getCell(24);
					if (di20cell == null) {
						bean.setDi20(0);
					} else if (di20cell.getCellType() == 1) {
						bean.setDi20(checkNullInteger(di20cell.getStringCellValue()));
					} else if (di20cell.getCellType() == 0) {
						bean.setDi20((int) di20cell.getNumericCellValue());
					} else if (di20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setDi20(0);
					} else {
						alertMsg = "DI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell di40cell = row.getCell(25);

					if (di40cell == null) {
						bean.setDi40(0);
					} else if (di40cell.getCellType() == 1) {
						bean.setDi40(checkNullInteger(di40cell.getStringCellValue()));
					} else if (di40cell.getCellType() == 0) {
						bean.setDi40((int) di40cell.getNumericCellValue());
					} else if (di40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setDi40(0);
					} else {
						alertMsg = "DI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
			

					Cell mi20cell = row.getCell(26);

					if (mi20cell == null) {
						bean.setMi20(0);
					} else if (mi20cell.getCellType() == 1) {
						bean.setMi20(checkNullInteger(mi20cell.getStringCellValue()));
					} else if (mi20cell.getCellType() == 0) {
						bean.setMi20((int) mi20cell.getNumericCellValue());
					} else if (mi20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setMi20(0);
					} else {
						alertMsg = "MI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mi40cell = row.getCell(27);

					if (mi40cell == null) {
						bean.setMi40(0);
					} else if (mi40cell.getCellType() == 1) {
						bean.setMi40(checkNullInteger(mi40cell.getStringCellValue()));
					} else if (mi40cell.getCellType() == 0) {
						bean.setMi40((int) mi40cell.getNumericCellValue());
					} else if (mi40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setMi40(0);
					} else {
						alertMsg = "MI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell flexi20 = row.getCell(28);

					if (flexi20 == null) {
						bean.setFlexi20(0);
					} else if (flexi20.getCellType() == 1) {
						bean.setFlexi20(checkNullInteger(flexi20.getStringCellValue()));
					} else if (flexi20.getCellType() == 0) {
						bean.setFlexi20((int) flexi20.getNumericCellValue());
					} else if (flexi20.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setFlexi20(0);
					} else {
						alertMsg = "FLEXI_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell flexi40 = row.getCell(29);

					if (flexi40 == null) {
						bean.setFlexi40(0);
					} else if (flexi40.getCellType() == 1) {
						bean.setFlexi40(checkNullInteger(flexi40.getStringCellValue()));
					} else if (flexi40.getCellType() == 0) {
						bean.setFlexi40((int) flexi40.getNumericCellValue());
					} else if (flexi40.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setFlexi40(0);
					} else {
						alertMsg = "FLEXI_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_20cell = row.getCell(30);
					// bean.setIm51(0);
					if (im51_20cell == null) {
						bean.setIm51_20(0);
					} else if (im51_20cell.getCellType() == 1) {
						bean.setIm51_20(checkNullInteger(im51_20cell.getStringCellValue()));
					} else if (im51_20cell.getCellType() == 0) {
						bean.setIm51_20((int) im51_20cell.getNumericCellValue());
					} else if (im51_20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setIm51_20(0);
					} else {
						alertMsg = "IM51_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_40cell = row.getCell(31);
					// bean.setIm51(0);
					if (im51_40cell == null) {
						bean.setIm51_40(0);
					} else if (im51_40cell.getCellType() == 1) {
						bean.setIm51_40(checkNullInteger(im51_40cell.getStringCellValue()));
					} else if (im51_40cell.getCellType() == 0) {
						bean.setIm51_40((int) im51_40cell.getNumericCellValue());
					} else if (im51_40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setIm51_40(0);
					} else {
						alertMsg = "IM51_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell weightcell = row.getCell(33);
					if (weightcell == null) {
						alertMsg = "Enter Weight value. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (weightcell.getCellType() == 1) {
						bean.setWeight(checkNullDouble(weightcell.getStringCellValue()));
						if(bean.getWeight() == 0){
							alertMsg = "Weight value Should be greater than 0. Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else if (weightcell.getCellType() == 0) {
						if(weightcell.getNumericCellValue() > 0){
							bean.setWeight(weightcell.getNumericCellValue());	
						}else{
							alertMsg = "Weight value Should be greater than 0. Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else if (weightcell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setWeight(0);
					} else {
						alertMsg = "Weight  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					

					Cell slotlosscell = row.getCell(34);
					if (slotlosscell == null) {
						bean.setOogsl(0);
					} else if (slotlosscell.getCellType() == 1) {
						bean.setOogsl(checkNullInteger(slotlosscell.getStringCellValue()));
					} else if (slotlosscell.getCellType() == 0) {
						bean.setOogsl((int) slotlosscell.getNumericCellValue());
					} else if (slotlosscell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogsl(0);
					}  else {
						alertMsg = "SLOT LOSS  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell remarkscell = row.getCell(35);
					if (remarkscell == null) {
					} else if (remarkscell.getCellType() == 1) {
						bean.setRemarks(checkNullValue(remarkscell.getStringCellValue()));
					} else if (remarkscell.getCellType() == 0) {
						bean.setRemarks(checkNullValue(String.valueOf(remarkscell.getNumericCellValue())));

					} else if (remarkscell.getCellType() == 3) {

					} else {
						alertMsg = "Remarks  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell wocell = row.getCell(36);
					if (wocell == null) {
					} else if (wocell.getCellType() == 1) {
						bean.setWo(checkNullValue(checkNullValue(wocell.getStringCellValue())));
					} else if (wocell.getCellType() == 0) {
						alertMsg = "Wo  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					//	bean.setWo((String.valueOf((wocell.getNumericCellValue()))));
					} else if (wocell.getCellType() == 3) {

					} else {
						alertMsg = "Wo  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					if (("HAP".equalsIgnoreCase(bean.getMlo()) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equalsIgnoreCase(bean.getMlo())  || ("HMM".equals(bean.getMlo()))) && (bean.getWo() == null || bean.getWo().isEmpty())
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(bean.getSlotShortName()))
						 && BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(bean.getSubslotShortName()))
							) {
						alertMsg = "Row :" + rownnum+ " Please enter  WO value for " + bean.getMlo() +" , If not yet announced, enter TBA. <br>";
						return alertMsg;
					}
					
					if( (bean.getWo() == null || bean.getWo().isEmpty()) && service.equals("C0003") &&
							(bean.getMlo().equalsIgnoreCase("NYK") || bean.getMlo().equalsIgnoreCase("OOCL") || bean.getMlo().equalsIgnoreCase("MSK") || bean.getMlo().equalsIgnoreCase("STOLT") ) ){   //  || bean.getMlo().equalsIgnoreCase("ONE")
						alertMsg = "Row :" + rownnum +" -Please enter  WO value for " + bean.getMlo() +" , If not yet announced, enter TBA.<br>";
						return alertMsg;
					}
					
//					if("HMM".equalsIgnoreCase(bean.getMlo()) && bean.getWo() != null && !bean.getWo().isEmpty() && bean.getWo().length()>21 ){
//						alertMsg += "Row :" + rownnum +" -WO should not exceed 21 chars <br>";
//					}
					
					Cell invoiceTocell = row.getCell(37);
					if (invoiceTocell == null) {
					} else if (invoiceTocell.getCellType() == 1) {
						String upInvoiceTo = checkNullValue(invoiceTocell.getStringCellValue());
						String invoiceTo = bookingRequestDAO.getpayerToCodeMLODtl(bean.getMlo(), upInvoiceTo);
						if(invoiceTo != null && !invoiceTo.isEmpty() && upInvoiceTo!=null && !upInvoiceTo.isEmpty() ){
							bean.setInvoiceTo(invoiceTo);
						}else {
							alertMsg = "Row " + rownnum + "-"+"INVOICE TO  PAYER NOT AVAILABLE";
							return alertMsg;
						}
						
						
					} else if (invoiceTocell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					} else if (invoiceTocell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"INVOICE TO  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"INVOICE TO   Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell imchargeCell = row.getCell(38);
					if (imchargeCell == null) {
					} else if (imchargeCell.getCellType() == 1) {
						bean.setImCharge(checkNullValue(imchargeCell.getStringCellValue()));
					} else if (imchargeCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					}else if (imchargeCell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"IM CHARGE Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"IM CHARGE  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell shipmentCell = row.getCell(39);
					if (shipmentCell == null) {
						if(service.equals("C0003") && bean.getSlotShortName().equals("MARSALINER")){
							alertMsg = "Row " + rownnum + "-"+"SHIPMENT is Mandatory. Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else if (shipmentCell.getCellType() == 1) {
						bean.setShipment(CommonExcelUtils.checkEmptyString(shipmentCell.getStringCellValue().trim()));
						if(StringUtils.isEmpty(bean.getShipment()) || CommonExcelUtils.checkEmptyString(shipmentCell.getStringCellValue().trim()).matches("FIFO|FICY|FI/CY|FITK|FI/TK|FI/HK|HK/FO|HK/CY|CY/HK|TK/FO|TK/CY")){
							if (!StringUtils.isEmpty(bean.getShipment())) {
								if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
									BookingConstants.Shipment.getEnumByString(bean.getShipment()))) {
									alertMsg =  "Row " + rownnum + "-"+"Entered SHIPMENT is Wrong. Excel file cannot be uploaded. - "+bean.getShipment();
									return alertMsg;
								}
							}else if((bean.getShipment() == null || bean.getShipment().equals("") ) && service.equals("C0003") && bean.getSlotShortName().equals("MARSALINER")){
								alertMsg = "Row " + rownnum + "-"+"SHIPMENT is Mandatory. Excel file cannot be uploaded.";
								return alertMsg;
							}
						} else{
							alertMsg = "Row " + rownnum + "-"+"SHIPMENT is not allowed for upload!";
							return alertMsg;							
						}
					} else if (shipmentCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						if(service.equals("C0003") && bean.getSlotShortName().equals("MARSALINER")){
							alertMsg = "Row " + rownnum + "-"+"SHIPMENT is Mandatory. Excel file cannot be uploaded.";
							return alertMsg;
						}
					}else if (shipmentCell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"SHIPMENT Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"SHIPMENT Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell specialCell = row.getCell(40);
					if (specialCell == null) {
					} else if (specialCell.getCellType() == 1) {
						bean.setSpecial(CommonExcelUtils.checkEmptyString(specialCell.getStringCellValue()).trim());
						if (bean.getSpecial() != null && !bean.getSpecial().equals("")){
							if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
								BookingConstants.Special.getEnumByString(bean.getSpecial()))) {
							alertMsg =  "Row " + rownnum + "-"+"Entered SPECIAL is Wrong. Excel file cannot be uploaded. - "+bean.getSpecial();
							return alertMsg;
							}
						}
					}else if (specialCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					} else if (specialCell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"SPECIAL Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"SPECIAL Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					/*New Containers added*/
					
					
					Cell di45cell = row.getCell(41);

					if (di45cell == null) {
						bean.setDi45(0);
					} else if (di45cell.getCellType() == 1) {
						bean.setDi45(checkNullInteger(di45cell.getStringCellValue()));
					} else if (di45cell.getCellType() == 0) {
						bean.setDi45((int) di45cell.getNumericCellValue());
					} else if (di45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setDi45(0);
					} else {
						alertMsg = "di45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					
					Cell odo20cell = row.getCell(42);

					if (odo20cell == null) {
						bean.setOdo20(0);
					} else if (odo20cell.getCellType() == 1) {
						bean.setOdo20(checkNullInteger(odo20cell.getStringCellValue()));
					} else if (odo20cell.getCellType() == 0) {
						bean.setOdo20((int) odo20cell.getNumericCellValue());
					} else if (odo20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOdo20(0);
					} else {
						alertMsg = "odo20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell odo40cell = row.getCell(43);

					if (odo40cell == null) {
						bean.setOdo40(0);
					} else if (odo40cell.getCellType() == 1) {
						bean.setOdo40(checkNullInteger(odo40cell.getStringCellValue()));
					} else if (odo40cell.getCellType() == 0) {
						bean.setOdo40((int) odo40cell.getNumericCellValue());
					} else if (odo40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOdo40(0);
					} else {
						alertMsg = "odo40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell oogi20cell = row.getCell(44);

					if (oogi20cell == null) {
						bean.setOogi20(0);
					} else if (oogi20cell.getCellType() == 1) {
						bean.setOogi20(checkNullInteger(oogi20cell.getStringCellValue()));
					} else if (oogi20cell.getCellType() == 0) {
						bean.setOogi20((int) oogi20cell.getNumericCellValue());
					} else if (oogi20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogi20(0);
					} else {
						alertMsg = "oogi20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oogi40cell = row.getCell(45);

					if (oogi40cell == null) {
						bean.setOogi40(0);
					} else if (oogi40cell.getCellType() == 1) {
						bean.setOogi40(checkNullInteger(oogi40cell.getStringCellValue()));
					} else if (oogi40cell.getCellType() == 0) {
						bean.setOogi40((int) oogi40cell.getNumericCellValue());
					} else if (oogi40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogi40(0);
					} else {
						alertMsg = "oogi40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					/*
					 * new column billing terms
					 */
					Cell billingTermsCell = row.getCell(46);
					if (billingTermsCell == null) {
						bean.setBillingTerms("");
					} else if (billingTermsCell.getCellType() == 1) {
						bean.setBillingTerms(CommonExcelUtils.checkEmptyString(billingTermsCell.getStringCellValue()).trim());
						if (bean.getBillingTerms() != null && !bean.getBillingTerms().equals("")){
							if (!EnumUtils.isValidEnum(BookingConstants.BillingTerms.class,
								BookingConstants.BillingTerms.getEnumByString(bean.getBillingTerms()))) {
							alertMsg =  "Row " + rownnum + "-"+"Entered Billing Terms is Wrong. Excel file cannot be uploaded. - "+bean.getBillingTerms();
							return alertMsg;
							}
						}
					}else if (billingTermsCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setBillingTerms("");						
					} else if (billingTermsCell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"Billing Terms Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"Billing Terms is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					/*Validation added for new containers 23.6.16*/
					
					if ( bean.getDi45() > bean.getD45()) {
						alertMsg = "Row :" +rownnum + " DI45 value should be less than or equal to D45. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if ( bean.getOdo20() > bean.getD20()) {
							alertMsg = "Row :" +rownnum + "  ODO20 value should be less than or equal to D20. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if ( bean.getOdo40() > bean.getD40()) {
						alertMsg = "Row :" +rownnum + "  ODO40 value should be less than or equal to D40. Excel file cannot be uploaded.";
					return alertMsg;
				    }
					
					if ( bean.getOogi20() > bean.getOog20()) {
						alertMsg = "Row :" +rownnum + "  OOGI20 value should be less than or equal to OOG20. Excel file cannot be uploaded.";
					return alertMsg;
				    }
					
					if ( bean.getOogi40() > bean.getOog40()) {
						alertMsg = "Row :" +rownnum + "  OOGI40 value should be less than or equal to OOG40. Excel file cannot be uploaded.";
					return alertMsg;
				    }

					
					/*End*/
					
					
						
					if ((bean.getOog20() > 0 || bean.getOog40() > 0) && CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogsl())) == 0) {
						if(!CommonExcelUtils.checkEmptyString(bean.getSpecial()).equals("Nil Slot Loss")){
						alertMsg = "Enter Slot Loss value. Excel file cannot be uploaded.";
						return alertMsg;
						}
					}
					if (CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogsl())) > 0 && (bean.getOog20() == 0 && bean.getOog40() == 0 )) {
						if (!CommonExcelUtils.checkEmptyString(bean.getSpecial()).equals("Nil Slot Loss")) {
							alertMsg += "Row :" + rownnum + " Enter value in OOG20/OOG40 for Slot Loss. Excel file cannot be uploaded.";
							return alertMsg;
						}
					}
					
					if ( CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogsl())) > 0) {
						if (CommonExcelUtils.checkEmptyString(bean.getSpecial()).equals("Nil Slot Loss")) {
							alertMsg = "Row :" +rownnum + " Slotloss Should be empty for 'NIL SLOT LOSS' for" + bean.getMlo() + "<br>";
							return alertMsg;
						}
					}
					// Calculate Total Tues

					int totTues = (bean.getM40() + bean.getM45() + bean.getD40() + bean.getD45() + bean.getR40() + bean.getOog40() + bean.getRi40()
							+ bean.getFlexi40() + bean.getIm51_40())
							* 2
							+ (bean.getM20() + bean.getD20() + bean.getR20() + bean.getOog20() + bean.getOogsl() + bean.getRi20() + bean.getFlexi20() + bean
									.getIm51_20());

					if (totTues != 0) {
						bean.setTotTues(totTues);
						if(service.equalsIgnoreCase("C0003") && bean.getWeight()>0 && bean.getTotTues()>0 && bean.getWeight()/bean.getTotTues() > 40 ){
							alertMsg += "Row :" + rownnum + " Please enter  Weight in Metric Tons <br>";
						}
					} else {
						alertMsg = "Row " + rownnum + "-"+"Please Fill Container Values. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if(!service.equals("C0003")){
						if(CommonExcelUtils.checkEmptyString(bean.getPod()).equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getFpod()))){
							if(CommonExcelUtils.checkEmptyString(bean.getStackCode()).equalsIgnoreCase("VERESK")  && CommonExcelUtils.checkEmptyString(bean.getShipment()).equalsIgnoreCase("FIFO")){
								alertMsg = "Direct Booking is Not allowed ";
								return alertMsg;
							}
						}
					}
					
					 if (bean.getPol() != "" && bean.getPod() != "") { 
			               String polCode = bean.getPol();
			               String polSeq = Integer.toString(bean.getPolSequence());
			               String podCode = bean.getPod();
			               String fpodCode = bean.getFpod() != null ? bean.getFpod() : podCode;
			    
			               String mloCode = bean.getMlo();
			               String special = bean.getSpecial();
			               
			               String shipment = CommonExcelUtils.checkEmptyString(bean.getShipment()).toUpperCase();
			               
			               boolean isTranshipment = !podCode.equalsIgnoreCase(fpodCode) || shipment.contains("CY");
			               String billingTerms = CommonExcelUtils.checkEmptyString(bean.getBillingTerms()).toUpperCase();
					        boolean isSwap = "SWAP".equalsIgnoreCase(billingTerms);

					        boolean hasQuote = false;

					        if (isSwap) {
					            hasQuote = true; 
					        } else {
					                hasQuote = checkQuotationForValidation(mloCode, polCode, podCode, fpodCode, voyageCode, polSeq, sectorCode,bean.getTotTues(),shipment, isTranshipment, special, billingTerms);
					        }



			    if (!hasQuote) {
			     sb.append("Row :" + rownnum + " - No Active Quotation available for Customer: " + bean.getMlo() + " (Voyage: " + voyageCode + ", POL: " + bean.getPol() + ", FPOD: " + bean.getFpod() + ")");
			     sb.append("<br>");
			    }
			           }
					
					

					detailList.add(bean);
				}
				else
				{
					
				}

				objBookingRequestHeader.setDetailData(detailList);
			}
			BookingRequestDTO requestDTO = new BookingRequestDTO();
			requestDTO.setBookingRequestHeader(objBookingRequestHeader);
			requestDTO.setBookingRequest(detailList);
			
			String polKey = "";
			String duplicateError = "";
			for(int i = 0; i < detailList.size(); i++){
				BookingRequest req = detailList.get(i);
				polKey = polKey.isEmpty() ? req.getPol()+"-"+req.getPolSequence() : polKey+"~"+req.getPol()+"-"+req.getPolSequence();
			}
			if (actionFlag.equalsIgnoreCase("O")) {
				isOverWriteable = bookingRequestDAO.isOverwriteable(objBookingRequestHeader, polKey);
				duplicateError = checkBookingExistforOverWrite(requestDTO, true);
			}else{
				duplicateError = checkBookingExist(requestDTO,availablebookingRequest, true);
			}
//			duplicateError = checkBookingExist(requestDTO, true);
			
			String customerError = checkDuplicateBooking(requestDTO, true);
			Set<String> pqError = null; 
			if(sb!=null && sb.length()==0){
				pqError = purchaseQuoteConfirmationMail1(requestDTO, 0); 
			}
			if (!StringUtils.isEmpty(duplicateError)) {
				sb.append(duplicateError);
			}
			if (!StringUtils.isEmpty(customerError)) {
				sb.append(customerError);
			}
			if (pqError!=null && !pqError.isEmpty() ) {
				sb.append(pqError);
			}
			
			if (sb.toString().isEmpty()) {

				for (int i = 0; i < detailList.size(); i++) {
					BookingRequest req = detailList.get(i);
					if (checkNullValue(req.getSlot()).trim().equalsIgnoreCase("MARSALINER")
							&& (checkNullValue(req.getPol()).trim().toUpperCase().contains("JEA")) && !checkNullValue(req.getPod()).trim().equalsIgnoreCase("DOH")
							&& !checkNullValue(req.getPod()).trim().equalsIgnoreCase("MGQ")
							&& !checkNullValue(req.getPod()).trim().equalsIgnoreCase("BBO")
							&& !checkNullValue(req.getStack()).trim().equalsIgnoreCase("VERESK")
							&& !(checkNullValue(req.getRemarks()).toUpperCase().contains("SPECIAL RATE"))
							&& !(checkNullValue(req.getSpecial()).toUpperCase().equalsIgnoreCase("Diff Ex.Vsls"))) {
						for (int j = 0; j < detailList.size(); j++) {

							BookingRequest req1 = detailList.get(j);

							if (i != j) {

								if (checkNullValue(req.getMlo()).trim().equals(checkNullValue(req1.getMlo()).trim())
										&& checkNullValue(req.getSlot()).trim().equals(checkNullValue(req1.getSlot()).trim())
										&& checkNullValue(req.getSubslotShortCode()).trim().equals(checkNullValue(req1.getSubslotShortCode()).trim())
										&& checkNullValue(req.getPol()).trim().equals(checkNullValue(req1.getPol()).trim())
										&& checkNullValue(req.getPod()).trim().equals(checkNullValue(req1.getPod()).trim())
										&& checkNullValue(req.getStack()).trim().equals(checkNullValue(req1.getStack()).trim())
										&& checkNullValue(req.getFpod()).trim().equals(checkNullValue(req1.getFpod()).trim())
										&& checkNullValue(req.getSpecial()).trim().equals(checkNullValue(req1.getSpecial()).trim())
										&& checkNullValue(req.getShipment()).trim().equals(checkNullValue(req1.getShipment()).trim())
										&& /*
											 * req.getIm51() != req1.getIm51()
											 * &&
											 */!(checkNullValue(req.getRemarks()).toUpperCase().contains("SPECIAL RATE") || checkNullValue(
												req1.getRemarks()).toUpperCase().contains("SPECIAL RATE"))) {

									alertMsg = "For same POL,POD,Slot,Sub Slot,Stack and Customer. Please enter only one row";
								
									return alertMsg;
									
								}
							}
						}
					}
				}

				if (actionFlag.equalsIgnoreCase("U") || (actionFlag.equalsIgnoreCase("O") && isOverWriteable)) {

					alertMsg = bookingRequestDAO.InsertUploadData(objBookingRequestHeader, isOverWriteable,polKey);
					// alertMsg = "Data uploaded successfully";
					DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

					String filepath = ConfigurationProps.slotMessageFilesPath+ "/BookingUpload";
					String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date())+"_"+userDetails.getUserId()+ "_" + file.getOriginalFilename();

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);
					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
				} else {
					alertMsg = "Some bookings are already loaded for this voyage,so,shouldn't overwrite !.";
				}
			} else {
				alertMsg = sb.toString();
			}
			if (alertMsgCreditCustomer != null && alertMsgCreditCustomer != "" && !alertMsgCreditCustomer.isEmpty()) {
				alertMsg += alertMsgCreditCustomer;
			}
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg =error[0] + "-" + error[1];
		}
		return alertMsg;

	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	private double checkNullDouble(String value) {

		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@SuppressWarnings("unused")
	private int getLength(String text) {
		int decimalPlaces = 0;
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces).length();
			} else {
				decimalPlaces = text.length();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	public static boolean isNumeric(String str) {
		try {
			@SuppressWarnings("unused")
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	@Override
	public List getpod(String voyageNo, boolean isAgent, String portList,String userCompany) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getpod(voyageNo, isAgent, portList,userCompany);
	}

	@Override
	public String getweight(String vessel, String sector) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getweight(vessel, sector);
	}

	@Override
	public BookingRequestResultBean getRobList(BookingRequestHeader bookingRequestHeader) throws Exception {
		return bookingRequestDAO.getRobList(bookingRequestHeader);
	}

	@Override
	public boolean checkTranshipmentBookingExsists(String bookingReqDtlId) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.checkTranshipmentBookingExsists(bookingReqDtlId);
	}

	@Override
	public BookingRequestResultBean deleteAllBookingRequest(BookingRequestResultBean bookingRequestResultBean) {
		BookingRequestResultBean bookResultBean = new BookingRequestResultBean();
		List<BookingRequest> bookingReqList = bookingRequestResultBean.getBookingRequest();
		String bookReqNo = bookingRequestResultBean.getBookingRequestHeader().getBookingRequestNo();
		for (BookingRequest bookingRequest : bookingReqList) {
			try {
				if (!bookingRequestDAO.deleteBookingRequest(bookingRequest.getBookingDetailId(), bookReqNo)) {
					StringBuffer bookingDeleteDesc = new StringBuffer();
					bookingDeleteDesc.append(bookingRequest.getMlo());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getPol());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getPod());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getFpod());
					bookResultBean.addTransMlo(bookingDeleteDesc.toString());
				} else {
					bookResultBean.addBookingRequest(bookingRequest);
				}
				bookResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
				bookResultBean.setSuccess(false);
			}
		}

		return bookResultBean;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	public BookingRequestResultBean getValidationRules(BookingRequestDTO bookingRequestData,List<BookingRequest> availablebookingRequest) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		BookingRequestResultBean objRequestResultBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<String> errorList = new ArrayList<>();
		List<String> errorListCreditCustomer = new ArrayList<>();
		List<BookingRequest> mloList = bookingRequestDAO.getmlo();
		List<BookingRequest> polList = bookingRequestDAO.getpol(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr(),userDetails.getCompanyCode());
		List<BookingRequest> podList = bookingRequestDAO.getpod(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr(),userDetails.getCompanyCode());
		List indianport=bookingRequestDAO.getIndianPort();
		
		if(!userDetails.getCompanyCode().equals("C0001")){
			resultBean = bookingRequestDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
		}else{
			resultBean = transhipmentDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
		}
		List<TranshipmentBookingHeader> fpodList = resultBean.getFpodList();
		List<BookingRequest> slotList = bookingRequestDAO.getslot();
		List<BookingRequest> subSlotList = bookingRequestDAO.getSubSlotList();
		List<BookingRequest> stackLsit = bookingRequestDAO.getstackAll();
		String chqDpstMloList = bookingRequestDAO.getChkDpsitMlo();
		String service=bookingRequestDAO.getserviceBasedLocation(bookingRequestData.getBookingRequestHeader().getVoyageNo());
		String error = "";
		String errorCreditCustomer = "";
		boolean errorFlag = false;
		try {
			String activityTypeCount = bookingRequestDAO.getVoyageActivityOwn(bookingRequestData.getBookingRequestHeader().getVoyageNo());
			// Row Wise Iteration
			for (int index = 0; index < bookingRequestData.getBookingRequest().size(); index++) {
				int i = index + 1;
				error = "";
				boolean isAvailable = false, isSlot = false, isSubSlot = false, isStackLsit = false, isPol = false, ispod = false, isfpod = false;

				// Mlo
				BookingRequest objBookingRequest = bookingRequestData.getBookingRequest().get(index);
				if (!StringUtils.isEmpty(objBookingRequest.getMlo())) {

					for (int mloid = 0; mloid < mloList.size(); mloid++) {
						if (objBookingRequest.getMlo().equalsIgnoreCase(String.valueOf(mloList.get(mloid)))) {
							isAvailable = true;
						}
					}
					if (!isAvailable)
						error += "Row :" + i + " Customer doesn't match <br>";

					
					// Slot and Sub SLot
					String subSlotShortName = objBookingRequest.getSubslotShortName() != null ? objBookingRequest.getSubslotShortName()
							: objBookingRequest.getSlotShortName();
					objBookingRequest.setSubslotShortName(subSlotShortName);
					for (int slotid = 0; slotid < slotList.size(); slotid++) {
						if (objBookingRequest.getSlotShortName().equalsIgnoreCase(slotList.get(slotid).getSlotShortName())) {
							isSlot = true;
						}
					}
					for (int subSlotid = 0; subSlotid < subSlotList.size(); subSlotid++) {
						if (objBookingRequest.getSubslotShortName().equalsIgnoreCase(subSlotList.get(subSlotid).getSlotShortName())) {
							isSubSlot = true;
						}
					}
					if (!isSlot)
						error += "Row :" + i + " Slot doesn't match <br>";

					if (!isSubSlot)
						error += "Row :" + i + " SubSlot doesn't match <br>";

					if (activityTypeCount.matches("A0001") && (!objBookingRequest.getSlotShortName().equalsIgnoreCase("MARSALINER"))) {
						error += "Row :" + i + " " +objBookingRequest.getSlotShortName()+" - Slot is not allowed for this voyage activity type OWN OPERATING SHIPS <br>";					
					}
					if (activityTypeCount.matches("A0003")  && (!objBookingRequest.getSlotShortName().equalsIgnoreCase("MARSALINER"))) {
							error += "Row :" + i + " " +objBookingRequest.getSlotShortName()+" - Slot is not allowed for this voyage activity type SLOT PURCHASE OPERATIONS <br>";
					} 
					// Stack List
					// if data contra

					String stackCode = objBookingRequest.getStackCode() != null ? objBookingRequest.getStackCode().trim() : objBookingRequest
							.getStackCode();
					if (!StringUtils.isEmpty(stackCode)) {
						String[] availStack = objBookingRequest.getStackCode().split(",");
						for (String stack : availStack) {
							for (int stackid = 0; stackid < stackLsit.size(); stackid++) {
								if (stack.trim().toUpperCase().equalsIgnoreCase(stackLsit.get(stackid).getStackCode())) {
									isStackLsit = true;
									break;
								} else {
									isStackLsit = false;
								}
							}
							if (!isStackLsit) {
								// Included for checking whether the stack is present in the booking, Since it has been deactivated in the system after the booking was created.
								
								boolean checkStack = bookingRequestDAO.getstack_count(stack,objBookingRequest.getBookingDetailId());
								
								if(checkStack) {
									isStackLsit = true;
								}
								
								break;
							}
						}

					} else {
						String slot = objBookingRequest.getSlot() != null ? objBookingRequest.getSlot().trim() : objBookingRequest.getSlotShortName();
						String polsplit[] = objBookingRequest.getPol().split("-");
						String podsplit[] = objBookingRequest.getPod().split("-");
						String fpodsplit[] = objBookingRequest.getFpod().split("-");
						if (((polsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000"))) 
								|| ((!podsplit[1].toUpperCase().equalsIgnoreCase(fpodsplit[0].toUpperCase())) && (podsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000"))) ) {
							isStackLsit = true;
							error += "Row :" + i + " Stack is mandatory for MARSALINER slot <br>";
						} else {
							isStackLsit = true;
						}
						/*if ((polsplit[1].toUpperCase().contains("JEA")) && (slot.equals("MARSALINER") || slot.equals("BA1000"))) {
							isStackLsit = true;
							error += "Row :" + i + " Stack Should be mandatory <br>";
						} else {
							isStackLsit = true;
						}*/
					}

					if (!isStackLsit)
						error += "Row :" + i + " Stack doesn't match <br>";

					// Pol List
					for (int polid = 0; polid < polList.size(); polid++) {
						if (objBookingRequest.getPol().equalsIgnoreCase(polList.get(polid).getPortCode())) {
							isPol = true;
						}
					}
					if (!isPol)
						error += "Row :" + i + " Pol doesn't match <br>";

					// Pod List
					for (int podid = 0; podid < podList.size(); podid++) {
						if (objBookingRequest.getPod().equalsIgnoreCase(podList.get(podid).getPortCode())) {
							ispod = true;
						}
					}
					if (!ispod)
						error += "Row :" + i + " Pod doesn't match <br>";

					// fPod List
					String fPod = objBookingRequest.getFpod() != null ? objBookingRequest.getFpod() : objBookingRequest.getPod();
					objBookingRequest.setFpod(fPod);
					for (int fpodid = 0; fpodid < fpodList.size(); fpodid++) {

						if (checkNullValue(objBookingRequest.getFpod()).equalsIgnoreCase(checkNullValue(fpodList.get(fpodid).getId()))) {
							isfpod = true;
						}
					}
					if (!isfpod)
						error += "Row :" + i + " Fpod doesn't match <br>";

					String mlo = objBookingRequest.getMlo();
					if ((objBookingRequest.getWo() == null || objBookingRequest.getWo().isEmpty())
							&& (BookingConstants.Duplicatevalidation.HAP.displayName().equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equals(mlo) || ("HMM".equals(mlo)))
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(objBookingRequest.getSlotShortName()))
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(objBookingRequest.getSubslotShortName()))) {
						error += "Row :" + i + " Please enter  WO value for " + mlo +" , If not yet announced, enter TBA. <br>";
					}
					
					if( (objBookingRequest.getWo() == null || objBookingRequest.getWo().isEmpty()) && service.equals("C0003") &&
							(mlo.equalsIgnoreCase("NYK") || mlo.equalsIgnoreCase("OOCL") || mlo.equalsIgnoreCase("MSK") || mlo.equalsIgnoreCase("STOLT")) ){ // || mlo.equalsIgnoreCase("ONE") 
						error += "Row :" + i +" -Please enter  WO value for " + mlo +" , If not yet announced, enter TBA.<br>";
					}
					
//					if(mlo.equalsIgnoreCase("HMM") && objBookingRequest.getWo() != null && !objBookingRequest.getWo().isEmpty() && objBookingRequest.getWo().length()>21 ){
//						error += "Row :" + i +" -WO should not exceed 21 chars <br>";
//					}
					
					if (objBookingRequest.getWeight() == 0.0 && !(CommonExcelUtils.checkEmptyString(objBookingRequest.getModeOfBooking()).equalsIgnoreCase("CA")) && !mlo.equalsIgnoreCase("NLC")) {
						error += "Row :" + i + " Please enter  Weight value for " + mlo + "<br>";
					}
					if(service.equalsIgnoreCase("C0003") && objBookingRequest.getWeight()>0 && objBookingRequest.getTotTues()>0 && objBookingRequest.getWeight()/objBookingRequest.getTotTues() > 40 ){
						error += "Row :" + i + " Please enter  Weight in Metric Tons <br>";
					}
					
					if(error.equals("")){
						if(!service.equals("C0003")){
							String podsplit[] = objBookingRequest.getPod().split("-");
							int flag=CommonExcelUtils.convertStringToInt(objBookingRequest.getFlag());
							if(podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objBookingRequest.getFpod())) && flag == 0){
								if(CommonExcelUtils.checkEmptyString(objBookingRequest.getStackCode()).equalsIgnoreCase("VERESK") && CommonExcelUtils.checkEmptyString(objBookingRequest.getShipment()).equalsIgnoreCase("FIFO")){
									error += "Row :" + i + " Direct Booking is Not allowed for " + mlo + "<br>";
								}
							}
						}
					}

					if (!StringUtils.isEmpty(objBookingRequest.getShipment())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
									BookingConstants.Shipment.getEnumByString(objBookingRequest.getShipment()))) {
								error += "Row :" + i + " Shipment doesn't match for " + mlo + "<br>";
							}
					}else{
							if(service.equals("C0003") && objBookingRequest.getSlotShortName().equals("MARSALINER")){
								if(!objBookingRequest.getBillingTerms().equalsIgnoreCase("SWAP")){
								error += "Row :" + i + " Shipment is Mandatory for Cust.: " + mlo + " and Slot: MARSALINER <br>";	
								}
							}
					}

					if (!StringUtils.isEmpty(objBookingRequest.getSpecial())) {
						if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
								BookingConstants.Special.getEnumByString(objBookingRequest.getSpecial()))) {
							error += "Row :" + i + " Special-"+objBookingRequest.getSpecial()+"- doesn't match  for " + mlo + "<br>";
						}
						if(objBookingRequest.getSpecial().equalsIgnoreCase("JV TBL") && 
								( (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSubslotShortName()).trim().toUpperCase().matches("TWF|XPF|UFZ") && !CommonExcelUtils.checkEmptyString(objBookingRequest.getSubSlot()).trim().toUpperCase().matches("C01224|C01225|C02182")) 
										&& (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSlotShortName()).trim().toUpperCase().matches("TWF|XPF|UFZ") &&  !CommonExcelUtils.checkEmptyString(objBookingRequest.getSlot()).trim().toUpperCase().matches("C01224|C01225|C02182")) ) ){
							error += "Row :" + i + " JV TBL Special not applicable  for this! <br>";
						}
						if(objBookingRequest.getSpecial().equalsIgnoreCase("ROB") && (chqDpstMloList==null || chqDpstMloList.contains(objBookingRequest.getMlo()) ) ){
//							Boolean invoiced = checkForROBInvoice(objBookingRequest,bookingRequestData.getBookingRequestHeader().getVoyageNo());
//							if(!invoiced){
//								error += "Row :" + i + " ROB Special not applicable for without invoice! <br>";
//							}
						}
					}
					
					if(!StringUtils.isEmpty(objBookingRequest.getBillingTerms()) && objBookingRequest.getBillingTerms().equalsIgnoreCase("JV TBL") && 
							( (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSubslotShortName()).trim().toUpperCase().matches("TWF|XPF|UFZ") && !CommonExcelUtils.checkEmptyString(objBookingRequest.getSubSlot()).trim().toUpperCase().matches("C01224|C01225|C02182")) 
									&& (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSlotShortName()).trim().toUpperCase().matches("TWF|XPF|UFZ") &&  !CommonExcelUtils.checkEmptyString(objBookingRequest.getSlot()).trim().toUpperCase().matches("C01224|C01225|C02182")) ) ){
						error += "Row :" + i + " JV TBL Special not applicable  for this! <br>";
					}
					
					if ((objBookingRequest.getOog20() > 0 || objBookingRequest.getOog40() > 0) && objBookingRequest.getOogsl() == 0) {
						if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).equals("Nil Slot Loss") && !CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).equals("DAMAGED UNIT")) {
							error += "Row :" + i + " Please enter  Slotloss value for " + mlo + "<br>";
						}
					}
					if (CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getOogsl())) > 0 && (objBookingRequest.getOog20() == 0 && objBookingRequest.getOog40() == 0 )) {
						if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).equals("Nil Slot Loss") && !CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).equals("DAMAGED UNIT")) {
							error += "Row :" + i + " Please enter value in OOG20/OOG40 for " + mlo + "<br>";
						}
					}
					if ( CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getOogsl())) > 0) {
						if (CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).equals("Nil Slot Loss")) {
							error += "Row :" + i + " Slotloss Should be empty for 'NIL SLOT LOSS' for " + mlo + "<br>";
						}
					}
					if ( "MARSALINER".equals(objBookingRequest.getSlotShortName()) && (CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getFlexi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getFlexi40())) > 0) ) {
						if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("FLEXI GENERAL|FLEXI BASE OIL|FLEXI FURNACE OIL|FLEXI AROMATIC WHITE SPIRIT|FLEXI LINEAR ALKYL BENZENE|FLEXI BITUMEN|MESSAID CARGO")) {
							error += "Row :" + i + " Special should be Flexi Type for Flexi container booking for " + mlo + "<br>";
						}
					}
					
					if(CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("T/S ON CUSTOMER ACCOUNT") ){
						if("VAS".equalsIgnoreCase(mlo) && objBookingRequest.getPol().matches("ADANI|IMICT") && objBookingRequest.getPod().matches("JEA") && objBookingRequest.getFpod().matches("SASCT|NCT|SARGT|SAJED") ){
						} else if("PERMA".equalsIgnoreCase(mlo) ){
						}else{
							error += "Row :" + i + " Special not allowed for this booking!<br>";
						}
					}
					
					if (!StringUtils.isEmpty(objBookingRequest.getBillingTerms())) {
						if (!EnumUtils.isValidEnum(BookingConstants.BillingTerms.class,
								BookingConstants.BillingTerms.getEnumByString(objBookingRequest.getBillingTerms()))) {
							error += "Row :" + i + " Billing Terms doesn't match <br>";
						}
					}

					String podsplit[] = objBookingRequest.getPod().split("-");
					if(!podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objBookingRequest.getFpod())) && (objBookingRequest.getR20() > 0 || objBookingRequest.getR40() > 0)){
						if (CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getMi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getMi40())) > 0
								|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi40())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi45())) > 0
								|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getRi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getRi40())) > 0
								|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getIm51_20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getIm51_40())) > 0) {
							if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("T/S REEFER AND IMCO")) {
								error += "Row :" + i + " Special should be 'T/S REEFER AND IMCO' for REEFER + IMCO container T/S booking for " + mlo + "<br>";
							}
						} else {
							if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("T/S REEFER")) {
								error += "Row :" + i + " Special should be 'T/S REEFER' for reefer container T/S booking for " + mlo + "<br>";
							}	
						}
					}
					
					if (CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("BUNDLE")) {
						int ladenCount = objBookingRequest.getD20() + (objBookingRequest.getD40() * 2)
								+ (objBookingRequest.getD45() * 2);
						if (ladenCount == 0) {
							error += "Row :" + i + " For Special Bundle laden container should be entered. <br>";
						} else if (ladenCount != objBookingRequest.getTotTues()) {
							error += "Row :" + i + " For Special Bundle only laden container should be entered. <br>";
						}
					}

					if(!podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objBookingRequest.getFpod())) && (CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getMi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getMi40())) > 0
							|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi40())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getDi45())) > 0
							|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getRi20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getRi40())) > 0
							|| CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getIm51_20())) > 0 || CommonExcelUtils.convertStringToInt(String.valueOf(objBookingRequest.getIm51_40())) > 0)){
						if (objBookingRequest.getR20() > 0 || objBookingRequest.getR40() > 0) {
							if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("T/S REEFER AND IMCO")) {
								error += "Row :" + i + " Special should be 'T/S REEFER AND IMCO' for REEFER + IMCO container T/S booking for " + mlo + "<br>";
							}
						} else {
							if (!CommonExcelUtils.checkEmptyString(objBookingRequest.getSpecial()).matches("T/S HAZ")) {
								error += "Row :" + i + " Special should be 'T/S HAZ' for IMCO container T/S booking for " + mlo + "<br>";
							}
						}
					}
					
					boolean inpolb=false,inpodb=false,infpolb=false;
					for (int inpol = 0; inpol < indianport.size(); inpol++) {
						String[] splitPol = objBookingRequest.getPol().split("-");
						String[] splitPod = objBookingRequest.getPod().split("-");
						String pod =objBookingRequest.getPod();
						String pol =objBookingRequest. getPol();
						if(splitPol.length>1){
							pol = splitPol[1];
						}
						if(splitPod.length>1){
							pod = splitPod[1];
						}
			
				
				if (pol.equalsIgnoreCase((String)indianport.get(inpol))) {
					inpolb = true;
				}
				
				if (pod.equalsIgnoreCase((String)indianport.get(inpol))) {
					inpodb = true;
				}
				
				if (objBookingRequest.getFpod().equalsIgnoreCase((String)indianport.get(inpol))) {
					infpolb = true;
				}
			}
					
					if((objBookingRequest.getApprovedBy()==null || objBookingRequest.getApprovedBy().isEmpty()) ){
						if(bookingRequestData.getBookingRequestHeader().getVoyageNo().contains("PMBA")||bookingRequestData.getBookingRequestHeader().getVoyageNo().contains("SRYU")||bookingRequestData.getBookingRequestHeader().getVoyageNo().contains("PBRA")){
							if(inpolb && inpodb && infpolb){
								error += "Row :" + i + " contains POL, POD, FPOD as Indian ports <br>";
							}
						}
					}
					if((objBookingRequest.getApprovedBy()==null || objBookingRequest.getApprovedBy().isEmpty()) && !(bookingRequestData.getBookingRequestHeader().getSectorId().equalsIgnoreCase("IWCS"))){
						
					/*if(inpolb && inpodb && infpolb && !objBookingRequest.getSlotShortName().equalsIgnoreCase("SSF")){
						error += "Row :" + i + " SLOT should be SSF when POL, POD, FPOD are Indian ports <br>";
					}
					if(inpolb && inpodb && infpolb && !objBookingRequest.getSubslotShortName().equalsIgnoreCase("SSFIND")){ //IWCS
						error += "Row :" + i + " SUB SLOT should be SSFIND when POL, POD, FPOD are Indian ports <br>";
					}*/
					
//					if(objBookingRequest.getSlotShortName().equalsIgnoreCase("MARSALINER") || objBookingRequest.getSlotShortName().equalsIgnoreCase("IWS")){
//						/*if(inpolb && inpodb && infpolb && !(objBookingRequest.getSlotShortName().equalsIgnoreCase("SSF") || objBookingRequest.getSlotShortName().equalsIgnoreCase("IWS"))){
//							error += "Row :" + i + " SLOT should be SSF when POL, POD, FPOD are Indian ports <br>";
//						}*/
//						if(inpolb && inpodb && infpolb && !objBookingRequest.getSubslotShortName().equalsIgnoreCase("SSFIND")){ //IWCS
//							error += "Row :" + i + " SUB SLOT should be SSFIND when POL, POD, FPOD are Indian ports <br>";
//						}
//					}
					
					
//					if(inpolb && inpodb && infpolb && (CommonExcelUtils.checkEmptyString(objBookingRequest.getInvoiceToShort()).isEmpty()
//							|| !objBookingRequest.getInvoiceToShort().equalsIgnoreCase("SSFIND"))){
//						error += "Row :" + i + " INVOICE TO should be SSFIND when POL, POD, FPOD are Indian ports <br>";
//					}
				}
					/*if (CommonExcelUtils.checkEmptyString(objBookingRequest.getWo()).equals("")
							&& ("HMM".equals(mlo))
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(objBookingRequest.getSlotShortName()))
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(trimStringToLowercase(objBookingRequest.getSubslotShortName()))) {
						error += "Row :" + i + "Please enter  WO value for" + mlo + "<br>";
					}*/
					
					
					if (isPol && ispod && isAvailable) { // Only check if basic port/mlo data is valid
				        String polCode = objBookingRequest.getPol().split("-")[1];
				        String polSeq = objBookingRequest.getPol().split("-")[0];
				        String podCode = objBookingRequest.getPod().split("-")[1];
				        String fpodCode = objBookingRequest.getFpod() != null ? objBookingRequest.getFpod() : podCode;
				        String voyageNo = bookingRequestData.getBookingRequestHeader().getVoyageNo();
				        String sectorId = bookingRequestData.getBookingRequestHeader().getSectorId();
				        String mloCode = objBookingRequest.getMlo();
				        int teus = objBookingRequest.getTotTues();
				        String shipment = CommonExcelUtils.checkEmptyString(objBookingRequest.getShipment()).toUpperCase();
				        String special = objBookingRequest.getSpecial();
				        
				        boolean isTranshipment = !podCode.equalsIgnoreCase(fpodCode) || shipment.contains("CY");
				        String billingTerms = CommonExcelUtils.checkEmptyString(objBookingRequest.getBillingTerms()).toUpperCase();
				        boolean isSwap = "SWAP".equalsIgnoreCase(billingTerms);

				        boolean hasQuote = false;
				        boolean hasTransloadingBooking = false;
				        
				        String flag = objBookingRequest.getFlag();

				        if (flag != null && !flag.trim().isEmpty() && Integer.parseInt(flag) >= 2) {
				            hasTransloadingBooking = true;
				        }

				        if (isSwap || hasTransloadingBooking ) {
				            hasQuote = true; 
				        } else {
				         hasQuote = checkQuotationForValidation(mloCode, polCode, podCode, fpodCode, voyageNo, polSeq, sectorId,teus,shipment, isTranshipment, special, billingTerms);
				        }
				        
				        if (!hasQuote) {
				            error += "Row :" + i + " No Active Quotation available for Customer: " + mloCode + " (Voyage: " + voyageNo + ", POL: " + polCode + ") <br>";
				        }
				    }
					
					if (!error.equalsIgnoreCase("")) {
						errorList.add(error);
					}
					if (!errorCreditCustomer.equalsIgnoreCase("")) {
						errorListCreditCustomer.add(errorCreditCustomer);
					}
				}
				
			}
			String duplicateError = checkBookingExist(bookingRequestData,availablebookingRequest, false);
			if (!StringUtils.isEmpty(duplicateError)) {
				errorList.add(duplicateError);
			}
			String customerError = checkDuplicateBooking(bookingRequestData, false);

			if (!StringUtils.isEmpty(customerError)) {
				errorList.add(customerError);
			}
			if (errorList.size() > 0) {
				errorFlag = false;
				objRequestResultBean.setSuccess(false);
				objRequestResultBean.setErrorList(errorList);
			} else {
				errorFlag = true;
				objRequestResultBean.setErrorList(new ArrayList<String>());
				objRequestResultBean.setSuccess(true);
				if (errorListCreditCustomer.size() > 0) {
					objRequestResultBean.setErrorListCreditCustomer(errorListCreditCustomer);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objRequestResultBean;
	}
	
	
	private boolean checkQuotationForValidation(String mloName, String pol, String pod, String fpod, String voyage, String polSeq, String sectorId, int teus, String shipment, boolean isTranshipment, String special, String billingTerms) {
		try {
	        String dateSql = "SELECT get_sailing_date(?, ?, ?)";
	        Timestamp sailingTimestamp = jdbcTemplate.queryForObject(dateSql, new Object[] { voyage, pol, polSeq }, Timestamp.class);
	        boolean isOneOffBooking = "One-Off Rate".equalsIgnoreCase(special == null ? "" : special) || "One-Off Rate".equalsIgnoreCase(billingTerms == null ? "" : billingTerms);
	        
	        // If no schedule date is found, block the save to prevent booking against non-existent schedules
	        if (sailingTimestamp == null) {
	            return false;
	        }

//	        String sql = "SELECT COUNT(1) FROM QUOTATION q " +
//	                "JOIN QUOTATION_PORT_PAIR qp ON q.QUOTATION_NO = qp.QUOTATION_NO " +
//	                "JOIN MLO_MASTER m ON q.MLO_ID = m.mlo_code " + 
//	                "WHERE m.MLO_SHORT_NAME = ? " +
//	                
//	                "AND qp.POL IN (SELECT pm2.port_code FROM port_master pm1 JOIN port_master pm2 ON pm1.port_iso_code = pm2.port_iso_code WHERE pm1.port_code = ?) " +
//	                "AND qp.POD IN (SELECT pm2.port_code FROM port_master pm1 JOIN port_master pm2 ON pm1.port_iso_code = pm2.port_iso_code WHERE pm1.port_code = ?) " + 
//	                "AND q.ACTIVE = 'Y' AND qp.ACTIVE = 'Y' " +
//	                "AND qp.terms_of_shipment = ? " +
//	                "AND (qp.sector = ? OR qp.sector IS NULL OR qp.sector = '') " +
//	                "AND (?::date BETWEEN qp.VALID_FROM::date AND COALESCE(qp.VALID_TILL, '2099-12-31'::date)) " +
//	                "AND ( " +
//	                "  CASE " +
//	                "    WHEN q.quotation_type IN ('ONGOING', 'CONTRACT') THEN true " +
//	                "    WHEN q.quotation_type = 'ONEOFF' THEN (q.voyage = ? ) " + 
//	                "    ELSE false " +
//	                "  END " +
//	                ")";
	        
	        String sql = "SELECT COUNT(1) FROM QUOTATION q " +
	                "JOIN QUOTATION_PORT_PAIR qp ON q.QUOTATION_NO = qp.QUOTATION_NO " +
	                "JOIN MLO_MASTER m ON q.MLO_ID = m.mlo_code " + 
	                "JOIN quotationmlo_qpp_tues_fl qf ON qf.quotation_no = q.quotation_no " +
	                
	                "WHERE m.MLO_SHORT_NAME = ? " +
	                
	                "AND qp.POL IN (SELECT pm2.port_code FROM port_master pm1 JOIN port_master pm2 ON pm1.port_iso_code = pm2.port_iso_code WHERE pm1.port_code = ?) " +
	                "AND qp.POD IN (SELECT pm2.port_code FROM port_master pm1 JOIN port_master pm2 ON pm1.port_iso_code = pm2.port_iso_code WHERE pm1.port_code = ?) " + 
	                "AND q.ACTIVE = 'Y' AND qp.ACTIVE = 'Y' " +
	                "AND qp.terms_of_shipment = ? " +
	                "AND (qp.sector = ? OR qp.sector IS NULL OR qp.sector = '') " +
	                "AND (?::date BETWEEN qp.VALID_FROM::date AND qp.VALID_TILL::date ) " ;
	        
	        if (isOneOffBooking) {
	            sql += " AND q.quotation_type = 'ONEOFF' ";
	        } else {
	            sql += " AND q.quotation_type <> 'ONEOFF' ";
	        }
	        
	         sql +=  "AND ( " +
	                "  CASE " +
	                "    WHEN q.quotation_type IN ('ONGOING', 'CONTRACT') THEN true " +
	                "    WHEN q.quotation_type = 'ONEOFF' THEN (q.voyage = ? ) " + 
	                "    ELSE false " +
	                "  END " +
	                ") "  + 
	                "AND fn_quote_special_match(?, qf.container_type)";
	         if (isTranshipment) {
	        	    sql += " AND q.quotation_no LIKE 'MQT%' ";
	        	} else {
	        	    sql += " AND q.quotation_no NOT LIKE 'MQT%' ";
	        	}
	        
	        
	               
	        

	        Object[] params = new Object[] { 
	            mloName,      
	            pol, 
	            fpod,  
	            shipment,
	            sectorId, 
	            sailingTimestamp, 
	            voyage,         
	         //   teus ,
	            special      
	        };

	        int count = jdbcTemplate.queryForObject(sql, params, Integer.class);
	        return count > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public static String trimStringToLowercase(String s1) {
		if ((s1 == null || "".equals(s1) || "null".equals(s1))) {
			return "";
		} else {
			return s1.trim().toLowerCase();
		}
	}

	@Override
	public BookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestResultBean bean = new BookingRequestResultBean();
		bean = bookingRequestDAO.getBookingBasedPol(bookingFilter);
		bean.setAgent(userDetail.isAgent());
		return bean;
	}
	
	@Override
	public BookingRequestResultBean getBookingDraftBasedPol(BookingFilterBean bookingFilter) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestResultBean bean = new BookingRequestResultBean();
		bean = bookingRequestDAO.getBookingDraftBasedPol(bookingFilter,userDetail.getUserId());
		bean.setAgent(userDetail.isAgent());
		return bean;
	}

	@Override
	public List<BookingFilterBean> fetchMlopayerCode() {
		return bookingRequestDAO.fetchMlopayerCode();
	}

	@Override
	public BookingRequestResultBean getVslVoy(String bookReqId) {
		// TODO Auto-generated method stub
		BookingRequestResultBean bean = bookingRequestDAO.getVslVoy(bookReqId);
		String tableName="BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL";
		try {
			List priorityList = bookingRequestDAO.getPriorityLoading(bean.getBookingRequestHeader().getVesselId(),bean.getBookingRequestHeader().getVoyageNo(), bean.getBookingRequestHeader().getSectorId(), bean.getBookingRequestHeader().getBookReqDt(),tableName);
			List allocationList = bookingRequestDAO.getAllocationTeus(bean.getBookingRequestHeader().getVesselId(),bean.getBookingRequestHeader().getVoyageNo(), bean.getBookingRequestHeader().getSectorId(), bean.getBookingRequestHeader().getBookReqDt(),tableName);
			bean.setListBookingRequestBean(priorityList);
			bean.setAllocationList(allocationList);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public BookingRequestResultBean deleteAllBooking(BookingRequestResultBean bookingRequestResultBean) {
		BookingRequestResultBean bookResultBean = new BookingRequestResultBean();
		List<BookingRequest> bookingReqList = bookingRequestResultBean.getBookingRequest();
		String bookingRequestNo = bookingRequestDAO.getBookingId(bookingRequestResultBean.getBookingRequestHeader().getVesselId(),
				bookingRequestResultBean.getBookingRequestHeader().getVoyageNo());
		for (BookingRequest bookingRequest : bookingReqList) {
			if (bookingRequest.isDelete()) {
				try {
					if (!bookingRequestDAO.deleteBookingRequest(bookingRequest.getBookingDetailId(), bookingRequestNo)) {
						StringBuffer bookingDeleteDesc = new StringBuffer();
						bookingDeleteDesc.append(bookingRequest.getMlo());
						bookingDeleteDesc.append(" - ");
						bookingDeleteDesc.append(bookingRequest.getPol());
						bookingDeleteDesc.append(" - ");
						bookingDeleteDesc.append(bookingRequest.getPod());
						bookingDeleteDesc.append(" - ");
						bookingDeleteDesc.append(bookingRequest.getFpod());
						bookResultBean.addTransMlo(bookingDeleteDesc.toString());
					}
					bookResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					bookResultBean.setSuccess(false);
				}
			}
		}
		return bookResultBean;
	}

	public String checkBookingExist(BookingRequestDTO bookingRequestDTO,List<BookingRequest> availablebookingRequest, boolean isUpload) throws CustomException {
		String customerError = "";
		BookingRequestHeader bookingRequestHeader = bookingRequestDTO.getBookingRequestHeader();
		List<Integer> flag = new ArrayList<>();
		flag.add(0);
		flag.add(1);
		List<BookingRequest> newbookingRequest = bookingRequestDTO.getBookingRequest();
		List<String> errorCode = new ArrayList<>();
		List<String> specialList = new ArrayList<>();
		specialList.add(trimStringToLowercase(BookingConstants.Special.Special_rate.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Multi_Agent.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Correction_Adv.displayName()));
		for (int i = 0; i < newbookingRequest.size(); i++) {
			BookingRequest bookingRequest = newbookingRequest.get(i);
			String newremarks = trimStringToLowercase(bookingRequest.getRemarks());
			if(!newremarks.contains("bundle")){
			if (!StringUtils.isEmpty(bookingRequest.getMlo()) && StringUtils.isEmpty(bookingRequest.getBookingDetailId())) {
				String pol = trimStringToLowercase(bookingRequest.getPol());
				String pod = trimStringToLowercase(bookingRequest.getPod());
				if (isUpload) {
					pol = bookingRequest.getPolSequence() + "-" + trimStringToLowercase(bookingRequest.getPol());
					pod = bookingRequest.getPodSequence() + "-" + trimStringToLowercase(bookingRequest.getPod());
				}
				String newkey = trimStringToLowercase(bookingRequest.getMlo()) + "~" + pol + "~" + pod + "~"
						+ trimStringToLowercase(bookingRequest.getFpod()) + "~" + trimStringToLowercase(bookingRequest.getStackCode()) + "~"
						+ trimStringToLowercase(bookingRequest.getSlotShortName()) + "~"
						+ trimStringToLowercase(bookingRequest.getSubslotShortName()) + "~" + trimStringToLowercase(bookingRequest.getShipment())
						+ "~" + trimStringToLowercase(bookingRequest.getSpecial()) + "~"+trimStringToLowercase(bookingRequest.getBillingTerms())+"~" + trimStringToLowercase(bookingRequest.getInvoiceToShort())+"~"+trimStringToLowercase(bookingRequest.getWo() );
				

				for (int j = 0; j < availablebookingRequest.size(); j++) {
					BookingRequest availBookingRequest = availablebookingRequest.get(j);
					int transhipmentFlag = availBookingRequest.getTranshipmentFlag();
					String remarks = trimStringToLowercase(availBookingRequest.getRemarks());
					if (!remarks.contains("bundle")) {
						String availkey = trimStringToLowercase(availBookingRequest.getMlo()) + "~" + trimStringToLowercase(availBookingRequest.getPol()) + "~"
								+ trimStringToLowercase(availBookingRequest.getPod()) + "~" + trimStringToLowercase(availBookingRequest.getFpod()) + "~"
								+ trimStringToLowercase(availBookingRequest.getStackCode()) + "~" + trimStringToLowercase(availBookingRequest.getSlotShortName()) + "~"
								+ trimStringToLowercase(availBookingRequest.getSubslotShortName()) + "~" + trimStringToLowercase(availBookingRequest.getShipment()) + "~"
								+ trimStringToLowercase(availBookingRequest.getSpecial()) + "~" + trimStringToLowercase(availBookingRequest.getBillingTerms()) + "~"
								+ trimStringToLowercase(availBookingRequest.getInvoiceToShort())+"~"+trimStringToLowercase(availBookingRequest.getWo());
						if (newkey.equals(availkey) 
								&& !trimStringToLowercase(bookingRequest.getStackCode()).equals(BookingConstants.Duplicatevalidation.VERESK_STACK.displayName())
								&& !trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("Diff Ex.Vsls"))
								&& !trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("OOG"))
								&& !trimStringToLowercase(bookingRequest.getShipment()).contains("CY")
								&& (specialList.indexOf(trimStringToLowercase(bookingRequest.getSpecial())) == -1) && flag.indexOf(transhipmentFlag) != -1) {
							errorCode.add(" Row #" + (1 + (i) + " " + availBookingRequest.getMlo()));
							break;
						}

					}
				}

			}
		}
		}
		if (errorCode.size() > 0) {
			customerError = org.springframework.util.StringUtils.collectionToCommaDelimitedString(errorCode);
			customerError = customerError.concat("<br/>");
			customerError = customerError.concat(BookingConstants.Duplicatevalidation.DUPLICATE_MESSAGE.displayName());
		}
		return customerError;
	}

	public String checkBookingExistforOverWrite(BookingRequestDTO bookingRequestDTO, boolean isUpload) throws CustomException {
		String customerError = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = bookingRequestDTO.getBookingRequestHeader();
		String bookReqNo = bookingRequestDAO.getBookingId(bookingRequestHeader.getVesselId(), bookingRequestHeader.getVoyageNo());
		List<Integer> flag = new ArrayList<>();
		flag.add(0);
		flag.add(1);
		List<BookingRequest> availablebookingRequest = bookingRequestDAO.editBookingRequestforOverwrite(bookReqNo, false, null,userDetails).getBookingRequest();
		List<BookingRequest> newbookingRequest = bookingRequestDTO.getBookingRequest();
		List<String> errorCode = new ArrayList<>();
		List<String> specialList = new ArrayList<>();
		specialList.add(trimStringToLowercase(BookingConstants.Special.Special_rate.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Multi_Agent.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Correction_Adv.displayName()));
		for (int i = 0; i < newbookingRequest.size(); i++) {
			int k = 5 + i;
			BookingRequest bookingRequest = newbookingRequest.get(i);
			String newremarks = trimStringToLowercase(bookingRequest.getRemarks());
			if(!newremarks.contains("bundle")){
			if (!StringUtils.isEmpty(bookingRequest.getMlo()) && StringUtils.isEmpty(bookingRequest.getBookingDetailId())) {
				String pol = trimStringToLowercase(bookingRequest.getPol());
				String pod = trimStringToLowercase(bookingRequest.getPod());
				if (isUpload) {
					pol = bookingRequest.getPolSequence() + "-" + trimStringToLowercase(bookingRequest.getPol());
					pod = bookingRequest.getPodSequence() + "-" + trimStringToLowercase(bookingRequest.getPod());
				}
				String newkey = trimStringToLowercase(bookingRequest.getMlo()) + "~" + pol + "~" + pod + "~"
						+ trimStringToLowercase(bookingRequest.getFpod()) + "~" + trimStringToLowercase(bookingRequest.getStackCode()) + "~"
						+ trimStringToLowercase(bookingRequest.getSlotShortName()) + "~"
						+ trimStringToLowercase(bookingRequest.getSubslotShortName()) + "~" + trimStringToLowercase(bookingRequest.getShipment())
						+ "~" + trimStringToLowercase(bookingRequest.getSpecial()) + "~"+trimStringToLowercase(bookingRequest.getBillingTerms())+"~" + trimStringToLowercase(bookingRequest.getInvoiceToShort())+"~"+trimStringToLowercase(bookingRequest.getWo() );
				

				for (int j = 0; j < availablebookingRequest.size(); j++) {
					BookingRequest availBookingRequest = availablebookingRequest.get(j);
					int transhipmentFlag = availBookingRequest.getTranshipmentFlag();
					String remarks = trimStringToLowercase(availBookingRequest.getRemarks());
					if (!remarks.contains("bundle")) {
						String availkey = trimStringToLowercase(availBookingRequest.getMlo()) + "~" + trimStringToLowercase(availBookingRequest.getPol()) + "~"
								+ trimStringToLowercase(availBookingRequest.getPod()) + "~" + trimStringToLowercase(availBookingRequest.getFpod()) + "~"
								+ trimStringToLowercase(availBookingRequest.getStackCode()) + "~" + trimStringToLowercase(availBookingRequest.getSlotShortName()) + "~"
								+ trimStringToLowercase(availBookingRequest.getSubslotShortName()) + "~" + trimStringToLowercase(availBookingRequest.getShipment()) + "~"
								+ trimStringToLowercase(availBookingRequest.getSpecial()) + "~" + trimStringToLowercase(availBookingRequest.getBillingTerms()) + "~"
								+ trimStringToLowercase(availBookingRequest.getInvoiceToShort())+"~"+trimStringToLowercase(availBookingRequest.getWo());
						if (newkey.equals(availkey) 
								&& !trimStringToLowercase(bookingRequest.getStackCode()).equals(BookingConstants.Duplicatevalidation.VERESK_STACK.displayName())
								&& !trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("Diff Ex.Vsls"))
								&& !trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("OOG"))
								&& !trimStringToLowercase(bookingRequest.getShipment()).contains("CY")
								&& (specialList.indexOf(trimStringToLowercase(bookingRequest.getSpecial())) == -1) && flag.indexOf(transhipmentFlag) != -1) {
							errorCode.add(" Row #" + (1 + (k) + " " + availBookingRequest.getMlo()));
							break;
						}

					}
				}

			}
		}
		}
		if (errorCode.size() > 0) {
			customerError = org.springframework.util.StringUtils.collectionToCommaDelimitedString(errorCode);
			customerError = customerError.concat("<br/>");
			customerError = customerError.concat(BookingConstants.Duplicatevalidation.DUPLICATE_MESSAGE.displayName());
		}
		return customerError;
	}
	
	public String checkDuplicateBooking(BookingRequestDTO bookingRequestData, boolean isUpload) {
		String customerError = "";
		List<String> specialList = new ArrayList<>();
		specialList.add(trimStringToLowercase(BookingConstants.Special.Special_rate.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Multi_Agent.displayName()));
		specialList.add(trimStringToLowercase(BookingConstants.Special.Correction_Adv.displayName()));
		List<BookingRequest> bookingRequests = bookingRequestData.getBookingRequest();
		HashMap<String, String> errorString = new HashMap<>();
		List<String> errors = new ArrayList<>();
		List<Integer> flag = new ArrayList<>();
		List<String> CAnullifiedBookings = new ArrayList<>();
		flag.add(0);
		flag.add(1);
		try{
			CAnullifiedBookings = bookingRequestDAO.getCAnullifiedBookings(bookingRequestData);
		}catch(Exception e){
			e.printStackTrace();
		}
		for (int mnCtr = 0; mnCtr < bookingRequestData.getBookingRequest().size(); mnCtr++) {
			BookingRequest bookingRequest = bookingRequests.get(mnCtr);
			String pol = trimStringToLowercase(bookingRequest.getPol());
			String pod = trimStringToLowercase(bookingRequest.getPod());
			int transhipmentFlag = bookingRequest.getTranshipmentFlag();
			String remarks =trimStringToLowercase(bookingRequest.getRemarks());
			if(!remarks.contains("bundle")){
				if(!CAnullifiedBookings.contains(bookingRequest.getBookingDetailId()) ){
					/////// invoiced bookings which does not have CA approved is allowed as bookings are not nullified after ca approval of loadings 
				if(bookingRequest.getTotTues()!=0){
				if (isUpload) {
					pol = bookingRequest.getPolSequence() + "-" + trimStringToLowercase(bookingRequest.getPol());
					pod = bookingRequest.getPodSequence() + "-" + trimStringToLowercase(bookingRequest.getPod());
				}
				String key = trimStringToLowercase(bookingRequest.getMlo()) + "~" + pol + "~" + pod + "~"
						+ trimStringToLowercase(bookingRequest.getFpod()) + "~" + trimStringToLowercase(bookingRequest.getStackCode()) + "~"
						+ trimStringToLowercase(bookingRequest.getSlotShortName()) + "~" + trimStringToLowercase(bookingRequest.getSubslotShortName())
						+ "~" + trimStringToLowercase(bookingRequest.getShipment()) + "~" + trimStringToLowercase(bookingRequest.getSpecial()) + "~"+trimStringToLowercase(bookingRequest.getBillingTerms())+"~"
						+ trimStringToLowercase(bookingRequest.getInvoiceToShort() +"~"+bookingRequest.getTranshipmentFlag()+"~"+trimStringToLowercase(bookingRequest.getWo()) );

				if ((!errors.contains(key)
//						|| !trimStringToLowercase(bookingRequest.getSlotShortName()).equals(BookingConstants.Duplicatevalidation.SSF_SLOT.displayName())
						|| trimStringToLowercase(bookingRequest.getStackCode()).equals(BookingConstants.Duplicatevalidation.VERESK_STACK.displayName())
						|| trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("Diff Ex.Vsls"))
						|| trimStringToLowercase(bookingRequest.getSpecial()).equals(trimStringToLowercase("OOG"))
						|| trimStringToLowercase(bookingRequest.getShipment()).contains("cy") || 
						(specialList.indexOf(trimStringToLowercase(bookingRequest.getSpecial())) > -1)) 
						&& key.split("~").length > 0
						|| flag.indexOf(transhipmentFlag) == -1 ) {
					errors.add(key);

				} else if (key.split("~").length > 0 && flag.indexOf(transhipmentFlag) > -1) {
					if (!errorString.containsKey(key)) {
						int rowIndex = errors.indexOf(key);
						String errorRows = "Row #" + String.valueOf(rowIndex + 1) + ", Row #" + String.valueOf(((mnCtr) + 1));
						errorString.put(key, errorRows);
					} else {
						String value = errorString.get(key);
						value = value.concat(", Row #" + String.valueOf(((mnCtr) + 1)));
						errorString.put(key, value);
					}
					errors.add(key);
				}
			}
			}
			}
		}
		if (!errorString.isEmpty()) {
			List<String> uniqueBlogs = new ArrayList<>(errorString.values());
			customerError = org.springframework.util.StringUtils.collectionToCommaDelimitedString(uniqueBlogs);
			customerError = customerError.concat(BookingConstants.Duplicatevalidation.ERROR_MESSAGE.displayName());

		}
		return customerError;
	}

	@Override
	public List<String> fetchpayer(String mloShortName) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.fetchpayer(mloShortName);
	}
	
	
	@Override
	public List<String> getPayer() {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getPayer();
	}

	@Override
	public List<String> fetchpayerCodePOD(String pol, String pod, String mloShortName, String bookDtlID) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.fetchpayerCodePOD(pol, pod, mloShortName, bookDtlID);
	}

	@Override
	public BookingRequestResultBean editBookingReqDraftPol(String bookingRequestId, List<String> polList) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String polcommaValues = StringUtils.collectionToCommaDelimitedString(polList);
		String pol = "";
		String[] polseqComma = polcommaValues.split(",");
		for (int i = 0; i < polseqComma.length; i++) {
			pol += "'" + polseqComma[i] + "',";
		}
		pol = new StringBuilder(pol).replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
		BookingRequestResultBean bookingRequestResultBean = bookingRequestDAO.editBookingRequestDraftPol(bookingRequestId, userDetails.isAgent(), pol);
		bookingRequestResultBean.setAgent(userDetails.isAgent());
		return bookingRequestResultBean;
	}

	@Override
	public BookingRequestResultBean email(BookingRequestResultBean objBooking) throws Exception {
		// TODO Auto-generated method stub
		return bookingRequestDAO.email(objBooking);
	}

	@Override
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company) {
		// TODO Auto-generated method stub
		return bookingRequestDAO.getfpod(isAgent, portList,company);
	}

	@Override
	public void saveBookingRequestHeader(PlanVoyageResultBean planVoyageHeader){
		bookingRequestDAO.saveBookingRequestHeader(planVoyageHeader);
	}
	
 	@Override
 	public String getRegenProformaInvoice(String bookingDtlId) {
 	// TODO Auto-generated method stub
 		return bookingRequestDAO.getRegenProformaInvoice(bookingDtlId);
 	}
 	
 	
 	@Override
 	public boolean updateProformaMailSentStatus(String invoice) throws Exception {
 		return bookingRequestDAO.updateProformaMailSentStatus(invoice);
 	}
	
 	Boolean checkForROBInvoice(BookingRequest bean,String voyage){
 		Boolean isInvoiced = false;
 		try{
 			isInvoiced = bookingRequestDAO.checkForROBInvoice(bean, voyage);
 		}catch(Exception e){
 			e.printStackTrace();
 		}
 		return isInvoiced;
 	}

	@Override
	public void insert_Proforma_Amount(BookingRequestResultBean bookingRequestResultBean, String method) {
		// TODO Auto-generated method stub
		bookingRequestDAO.insert_Proforma_Amount(bookingRequestResultBean,method);
	}

	@Override
	public void call_proformaInvoice_delete(ProformaInvoiceBean proformaBean) {
		// TODO Auto-generated method stub
		try {
			proformainvoiceservice.delete(proformaBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void call_proformarequest_cancel(String bookDtlId) {
		// TODO Auto-generated method stub
		try {
			proformabookingSummaryService.cancelProformaInvoiceRequest(bookDtlId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
    public BookingRequestResultBean getQuotationList(String pol, String vessel, String voyage) {
        return bookingRequestDAO.getQuotationList(pol, vessel, voyage);
    }
	
	@Override
    public BookingRequestResultBean getQuotationDetails(String quotationNo, String voyageNo) {
        return bookingRequestDAO.getQuotationDetails(quotationNo,voyageNo);
    }

	@Override
	public List getpolbasedISO(String voyageNo, boolean isAgent, String portList, String userCompany, String portiso) {
		return bookingRequestDAO.getpolbasedISO(voyageNo, isAgent, portList,userCompany,portiso);
	}
	
	// Overloaded entry point supporting customer filters
		@Override
		public BookingRequestResultBean getCustomerSpecificBooking(String bookingRequestId, String mloCode) throws Exception {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			BookingRequestResultBean bookingRequestResultBean = bookingRequestDAO.getCustomerSpecificBooking(
					bookingRequestId, 
					userDetails.isAgent(),
					userDetails.getUserPortStr(), 
					0, 
					mloCode);
					
			bookingRequestResultBean.setAgent(userDetails.isAgent());
			return bookingRequestResultBean;
		}
}
