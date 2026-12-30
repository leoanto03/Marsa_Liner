package com.feedertech.salesmktg.bkgrequest;

import java.math.BigDecimal;
import java.math.MathContext;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.BeanCompareUtility;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceBean;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceController;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceDAOImpl;
import com.feedertech.finance.invoice.proformaInvoiceAmount.ProformaInvoiceAmountQueryUtil;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateDAOImpl;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateResultBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateService;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationList;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationValue;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;
import com.feedertech.salesmktg.bksummary.BookingSummaryDto;
import com.feedertech.salesmktg.bksummary.BookingSummaryService;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryResultBean;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryService;
import com.feedertech.salesmktg.provBkgRequest.ProvBookingRequestQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingHeader;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingResultBean;

@Repository
public class BookingRequestDAOImpl implements BookingRequestDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BookingRequestController.class);

//	private static final MailUtility MailUtility = null;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	ProformaInvoiceDAOImpl proformaInvoiceDAOImpl;
	
	@Autowired
	ProformaInvoiceGenerateDAOImpl proformaInvoiceGenerateDAOImpl;
	
	@Autowired
	private BookingSummaryService bookingSummaryService; 
	
	@Autowired
	private ProformaInvoiceController proformaInvoiceController;

	// Inject the service used in generateInvoice
	@Autowired
	private InvoiceGenerateService invoiceGenerateService;

	@Autowired
	private BookingRequestService bookingRequestService;
	
	@Autowired
	private ProformaBookingSummaryService proformaBookingSummaryService;


	// Inject the PROFORMA version of the invoice generate service
	@Autowired
	private ProformaInvoiceGenerateService proformaInvoiceGenerateService;
	

	@Override
	public List<BookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode) {
		List<BookingRequestHeader> lBookingRequest = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (userId.equalsIgnoreCase("E888")) {
			lBookingRequest = jdbcTemplate.query(BookingRequestQueryUtil.GET_booking_list_supreetha,
					new BeanPropertyRowMapper<>(BookingRequestHeader.class), formCode, userId);			
		} else {
		if (!isAgent) {
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0028") || userDetail.getCompanyCode().equalsIgnoreCase("C0029")){
				
				lBookingRequest = jdbcTemplate.query(BookingRequestQueryUtil.GETBOOKINGREQUESTLIST_SIN_USER(null,companyCode),
						new BeanPropertyRowMapper<>(BookingRequestHeader.class), formCode, userId);
				
			}else if(userDetail.getCompanyCode().equalsIgnoreCase("C0001")){
			
				lBookingRequest = jdbcTemplate.query(BookingRequestQueryUtil.GETBOOKINGREQUESTLIST(null,companyCode),
						new BeanPropertyRowMapper<>(BookingRequestHeader.class), formCode, userId);
				
			}

				
		} else if (!portList.equalsIgnoreCase(null)) {
			lBookingRequest = jdbcTemplate.query(BookingRequestQueryUtil.GETBOOKINGREQUESTLIST(portList,""),
					new BeanPropertyRowMapper<>(BookingRequestHeader.class), formCode, userId);
		}
		}
		/*
		 * lBookingRequest =
		 * jdbcTemplate.query(BookingRequestQueryUtil.GETBOOKINGREQUESTLIST, new
		 * BeanPropertyRowMapper<BookingRequestHeader>(
		 * BookingRequestHeader.class));
		 */

		return lBookingRequest;
	}

	@Override
	public List<BookingRequestHeader> getVesselVoyage(String vessel) {
		List<BookingRequestHeader> objBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_VOYAGE_jj, new Object[] { vessel });

			for (Map row : rows) {
				BookingRequestHeader bean = new BookingRequestHeader();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVesselId(vessel);
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}

	@Override
	public BookingRequestResultBean email(BookingRequestResultBean objBooking)  throws Exception{
		boolean isSuccess = false;
		BookingRequestResultBean obj  = new BookingRequestResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int iCount = 1;
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			 

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			System.out.println("from mail" + fromEmailId);
 			 String toMailIds = "documentation@paragondynamics.in";
			 
		    String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress); 
			StringBuffer sb = new StringBuffer();
			String path = "";
			sb.append("<html><body>");
			sb.append("<div>Dear " + "Transhipment Team" + ",</div>Good day<br><br>");
			sb.append(" Please delete the following containers  from Booking Request Screen <br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">S/NO</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">VESSEL NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">VOYAGE NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">EX VOYAGE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">POL</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">POD</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">TOTAL TEUS</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">WEIGHT</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">STACK</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">CUSTOMER</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (BookingRequestHeader objBean : objBooking.getDeleteList()) {

				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + iCount + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBean.getVesselId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objBean.getVoyageNo()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objBean.getExvoyage()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(objBean.getPol()) 
						+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"+ CommonUtil.returnEmptyForNull(objBean.getPod()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBean.getTotTeus() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBean.getWeight() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBean.getStackCode()+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objBean.getMloname() )+ "</td>";

				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;
				iCount++;
			}
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br><br>");
			sb.append("Regards,<br><br>");
			sb.append("Team-Marsa");


			email.setBodyHtml(sb.toString());
			email.setSubject("DELETE VERESK ENTRIES");
	

			MailUtility.sendMail(email, path);
			 isSuccess = true;
			obj.setSuccess(true);
			
		} catch (IllegalArgumentException e) {
			//LOGGER.error("Error in Email Sent", e);
		}
		return obj;
	}
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}
	@Override
	public BookingRequestResultBean getVoyage(String formCode, String userId) {
		BookingRequestResultBean objBookingSummaries = new BookingRequestResultBean();
		List voyageDirectList = new ArrayList();
		try {
			voyageDirectList = jdbcTemplate.query(BookingRequestQueryUtil.VOYAGEDIRECT, new BeanPropertyRowMapper<>(
					BookingRequestHeader.class), formCode, userId);
			objBookingSummaries.setVoyageDirectList(voyageDirectList);
			objBookingSummaries.setMessage("success");

		} catch (EmptyResultDataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBookingSummaries;
	}
	
	
	@Override
	public BookingRequestResultBean getPayerDetails(String payerCode) {

		BookingRequestResultBean objBookingSummaries = null;

		try {

			objBookingSummaries = jdbcTemplate.queryForObject(BookingRequestQueryUtil.Payerdetails,
					new BeanPropertyRowMapper<>(BookingRequestResultBean.class), payerCode);

		} catch (Exception e) {
			
			e.printStackTrace();

			return null;
		}

		return objBookingSummaries;
	}

	@Override
	public List getslot() {
		List lBookingRequest = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SLOT);

			for (Map row : rows) {
				BookingRequest bean = new BookingRequest();
				bean.setSlot((String) row.get("mlo_CODE"));
				bean.setSlotName((String) row.get("mlo_NAME"));
				bean.setSlotShortName((String) row.get("MLO_SHORT_NAME"));

				lBookingRequest.add(bean);

			}
		} catch (EmptyResultDataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return lBookingRequest;
	}

	@Override
	public List<BookingRequest> getSubSlotList() {
		List<BookingRequest> subSlotList = new ArrayList<>();
		try {
			subSlotList = jdbcTemplate.query(BookingRequestQueryUtil.GET_SUB_SLOT, new BeanPropertyRowMapper<>(BookingRequest.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subSlotList;
	}

	@Override
	public BookingRequestResultBean getvessel(String formCode, String userId) {
		BookingRequestResultBean objBookingSummaries = new BookingRequestResultBean();
		List vesselList = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (userId.equalsIgnoreCase("E888")) {
				  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL_SUPREETHA, new BeanPropertyRowMapper<>(
							BookingRequestHeader.class), formCode, userId);
					objBookingSummaries.setVesselList(vesselList);
					objBookingSummaries.setMessage("success");				
			} else {
  if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
	  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
				BookingRequestHeader.class), formCode, userId);
		objBookingSummaries.setVesselList(vesselList);
		objBookingSummaries.setMessage("success");
   }
  else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
//	  Other than Dubai
	  if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E751") || userId.equalsIgnoreCase("E1349") || userId.equalsIgnoreCase("E1348") || userId.equalsIgnoreCase("E1347") || userId.matches("E829") || userId.matches("E830") || userId.matches("E1416") || userId.matches("E980") || userId.matches("E1141") || userId.equalsIgnoreCase("E1151") || userId.equalsIgnoreCase("E1229") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1245") || userId.equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
		  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL_SIN_JEASON, new BeanPropertyRowMapper<>(
				BookingRequestHeader.class), formCode, userId);
	  } else {
		  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL_SIN, new BeanPropertyRowMapper<>(
					BookingRequestHeader.class), formCode, userId);
	  }
		objBookingSummaries.setVesselList(vesselList);
		objBookingSummaries.setMessage("success");
  }
  else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//	  Other than Dubai
	  
	  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL_MY, new BeanPropertyRowMapper<>(
				BookingRequestHeader.class), formCode, userId);
		objBookingSummaries.setVesselList(vesselList);
		objBookingSummaries.setMessage("success");
  }
		}	
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public BookingRequestResultBean getvoyage(String vesselId) {
		BookingRequestResultBean objBookingSummaries = new BookingRequestResultBean();
		List voyageList = new ArrayList();
		try {

			voyageList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VOYAGE_SERVICE, new BeanPropertyRowMapper<>(
					BookingRequestHeader.class), new Object[] { vesselId });
			objBookingSummaries.setVoyageList(voyageList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public BookingRequestResultBean getservice(String voyageNo) {
		BookingRequestResultBean objBookingSummaries = new BookingRequestResultBean();
		List serviceList = new ArrayList();
		try {

			serviceList = jdbcTemplate.query(BookingRequestQueryUtil.GET_SERVICE, new BeanPropertyRowMapper<>(
					BookingRequestHeader.class), new Object[] { voyageNo });
			objBookingSummaries.setServiceList(serviceList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		String vesselCapacity = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.VESSELCAPACITY, new Object[] { vessel, sector });
			for (Map row : rows) {
				vesselCapacity = String.valueOf(row.get("TOTAL_CAPACITY"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}

		return vesselCapacity;

	}

	@Override
	public String getweight(String vessel, String sector) {
		String weight = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.WEIGHT, new Object[] { vessel, sector });
			for (Map row : rows) {
				weight = String.valueOf(row.get("TOTAL_WEIGHT"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}

		return weight;

	}

	@Override
	public String getVoyageType(String voyage) {
		String voyageType = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_VOYAGE_TYPE, new Object[] { voyage });
			for (Map row : rows) {
				voyageType = String.valueOf(row.get("third_party"));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get voyage type", e);
		}

		return voyageType;

	}
	
	@Override
	public List getmlo() {
		List lBookingRequest = new ArrayList();

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_MLO);

		for (Map row : rows) {
			BookingRequest bean = new BookingRequest();
			bean.setMlo((String) row.get("MLO_CODE"));
			bean.setMloshort((String) row.get("MLO_SHORT_NAME"));
			lBookingRequest.add(row.get("MLO_SHORT_NAME"));

		}
		return lBookingRequest;
	}

	/*
	 * select distinct port_code,port_sequence from voyage_port,port_master
	 * where from_port_id = port_code
	 */
//	@Override
//	public List getpol(String voyageNo, boolean isAgent, String portLists,String userCompany) {
//		List lBookingRequest = new ArrayList();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//		List<Map<String, Object>> rows = null;
//
//		if (!isAgent) {
//			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(null,userCompany), new Object[] { voyageNo });
//		} else if (!portLists.equalsIgnoreCase(null)) {
//			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(portLists,""), new Object[] { voyageNo });
//		}
//
//
//		for (Map row : rows) {
//			BookingRequest bean = new BookingRequest();
//			BigDecimal seq = BigDecimal.valueOf ((Long)  row.get("port_sequence"));
//			String port = (String) row.get("from_port_id");
//			String portList = seq + "-" + port;
//			bean.setPortCode(portList);
//			lBookingRequest.add(bean);
//		}
//		return lBookingRequest;
//	}
	
	@Override
	public List getpol(String voyageNo, boolean isAgent, String portLists,String userCompany) {
		List lBookingRequest = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = null;

		if (!isAgent) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(null,userCompany), new Object[] { voyageNo });
		} else if (!portLists.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(portLists,""), new Object[] { voyageNo });
		}


		for (Map row : rows) {
			BookingRequest bean = new BookingRequest();
			BigDecimal seq = BigDecimal.valueOf ((Long)  row.get("port_sequence"));
			String port = (String) row.get("from_port_id");
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			lBookingRequest.add(bean);
		}
		return lBookingRequest;
	}
	
	@Override
	public List getpolbasedISO(String voyageNo, boolean isAgent, String portLists,String userCompany,String portiso) {
		List lBookingRequest = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = null;

		if (!isAgent) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL_based_ISO(null,userCompany,portiso), new Object[] { voyageNo ,portiso});
		} else if (!portLists.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL_based_ISO(portLists,"",portiso), new Object[] { voyageNo,portiso });
		}


		for (Map row : rows) {
			BookingRequest bean = new BookingRequest();
			BigDecimal seq = BigDecimal.valueOf ((Long)  row.get("port_sequence"));
			String port = (String) row.get("from_port_id");
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			lBookingRequest.add(bean);
		}
		return lBookingRequest;
	}
	
	
	@Override
	public List getportiso(String voyageNo, boolean isAgent, String portLists, String userCompany) {

	    JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	    BookingRequestResultBean objBean = new BookingRequestResultBean();

	    List<Map<String, Object>> portisoList = jdbcTemplate.queryForList( BookingRequestQueryUtil.getportiso,new Object[] { voyageNo } );

	    objBean.setPortisoList(portisoList);

	    return portisoList;
	}

	@Override
	public List getPortIsoMaster() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		return jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_PORT_ISO_MASTER);
	}
	
	@Override
	public List getIsoMaster(String vesselId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		return jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_PORT_ISO_VOYAGEBASE, new Object[] { vesselId });
	}

	@Override
	public List getPortIsoMap() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		return jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_PORT_ISO_MAP);
	}

	@Override
	public List getpod(String voyageNo, boolean isAgent, String portLists,String userCompany) {
		List lBookingRequest = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = null;

		if (!isAgent) {
			if(!CommonExcelUtils.checkEmptyString(userCompany).equals("C0001")){
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD_COMPANY, new Object[] { voyageNo });	
			}else{
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD, new Object[] { voyageNo });
			}
			
			
		} else if (!portLists.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD_COMPANY, new Object[] { voyageNo });
		}

		/*
		 * List<Map<String, Object>> rows =
		 * jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD, new
		 * Object[] { voyageNo });
		 */

		for (Map row : rows) {
			BookingRequest bean = new BookingRequest();
		//	BigDecimal seq = (BigDecimal) row.get("port_sequence");
			BigDecimal seq = BigDecimal.valueOf ((Long)  row.get("port_sequence"));
			String port = (String) row.get("from_port_id");
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			lBookingRequest.add(bean);
		}

		return lBookingRequest;
	}
	
	@Override
	public List getIndianPort() {
		List lBookingRequest = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = null;
		String INDIAN_PORT="select Port_code    from PORT_MASTER where COUNTRY_ID in ('C0017')   ";
		rows = jdbcTemplate.queryForList(INDIAN_PORT, new Object[] {});	

	 
		for (Map row : rows) {		  
			lBookingRequest.add(row.get("Port_code"));
		}

		return lBookingRequest;
	}

	String bookingRequestNo;

	private String billing_terms;

	/*
	 * Im51 1 represents loadlist true Im51 0 or null represents false
	 */
	@Override
	public BookingRequestResultBean addBookingRequest(BookingRequestDTO bookingRequestData, boolean isAgent, String portList) throws CustomException {
		boolean isAdded = false;
		String createdBy = bookingRequestData.getUserId();
		BookingRequestHeader bookingRequestHeader = bookingRequestData.getBookingRequestHeader();
		List<BookingRequest> bookingRequest = bookingRequestData.getBookingRequest();
		List<String> quotMail =new ArrayList<>();
		List<String> quotMissngSurchrgMail =new ArrayList<>();
		List<String> payerMissingMail =new ArrayList<>();
		List<String> ntTobInvoiced =new ArrayList<>();
		final List<String> creditCustomer =new ArrayList<>();
		final List<String> creditCustomerWOPayer =new ArrayList<>();
		BookingRequestResultBean objbookingRequestEdit = new BookingRequestResultBean();
		Set<String> purchaseQuoteset=new HashSet<>();
		String error = null;
		String bookingDate;
		java.sql.Timestamp timeStampDate;
		List<String> errorList = new ArrayList<>();
		List<String> bookDtlList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String type = bookingRequestHeader.getTranshipmentType();
			String mode = bookingRequestHeader.getMode();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			final String voyageNoNew = bookingRequestHeader.getVoyageNo();
			bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			timeStampDate = new Timestamp(date.getTime());
			int totalMoves = bookingRequestHeader.getMoves();
			String serviceId = bookingRequestHeader.getSectorId();
			String shipmenthdr = "";
			String slotShortName, mloName, mlo = null, slot = null, pol = null, pod = null, stack = null, fpod = null, transhipmentRequestNo = null;
			int IM51 = 0;
			for (int i = 0; i < bookingRequest.size(); i++) {
				slotShortName = (bookingRequest.get(i)).getSlotShortName();
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);

					stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest
							.get(i).getStackCode();
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String PodwithSeq = (bookingRequest.get(i)).getPod();

					// IM51 = (bookingRequest.get(i)).get
					String[] splitPol = PolwithSeq.split("-");
					String[] splitPod = PodwithSeq.split("-");
					pol = splitPol[1];
					pod = splitPod[1];
					fpod = (bookingRequest.get(i)).getFpod();
					shipmenthdr = (bookingRequest.get(i)).getShipment();
					if (!fpod.equals(pod) || checkNullValue(shipmenthdr).trim().contains("CY")
							) {
						break;
					}
				}

			}

			bookingRequestNo = generateBookingRequestNo();
			boolean isPurchaeVoyage = purcahseQuoteConfirmation(voyageNo);
/*			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };*/
			Object[] params = new Object[] { bookingRequestNo, vesselId, voyageNo, serviceId, type, mode, createdBy, totalMoves };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params);
			new BookingLog().logBookingHeader(params, row, userlogDao, auditLogDao);
			/* check for entry in transhipemnt */
			if (!fpod.equals(pod) || checkNullValue(shipmenthdr).trim().contains("CY")
					|| checkNullValue(shipmenthdr).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
				transhipmentRequestNo = getTransReqIdorInsert(bookingRequestHeader, bookingRequest, createdBy);
				// if (fpod != null && !fpod.isEmpty()) {
				/*
				 * transhipmentRequestNo = generateTranshipmentBookingNo();
				 * int[] types1 = new int[] { Types.VARCHAR, Types.DATE,
				 * Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
				 * Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				 * Object[] params1 = new Object[] { transhipmentRequestNo,
				 * timeStampDate, vesselId, voyageNo, serviceId, slot,
				 * "BOOKING", "1", "A", createdBy }; row =
				 * jdbcTemplate.update(TranshipmentBookingQueryUtil
				 * .INSERT_TRANSHIPMENT_BOOKING_HDR, params1, types1);
				 */

			}

			for (int i = 0; i < bookingRequest.size(); i++) {
				if( (bookingRequest.get(i).getBillingTerms()!=null && !bookingRequest.get(i).getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) || (userDetails.getUserId().matches("E046|E367|M001") && bookingRequest.get(i).getBillingTerms()!=null && bookingRequest.get(i).getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) ){

					mloName = (bookingRequest.get(i)).getMlo();
					if (mloName != null && mloName != "") {
						int creditCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_LIMIT_OF_MLO_POLPOD,new Object[]{getMloId(mloName),bookingRequest.get(i).getPol().split("-")[1],bookingRequest.get(i).getPod().split("-")[1]}, Integer.class);
//						creditCount = (creditCount!=0) ? jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_LIMIT_OF_MLO_POL ,new Object[]{getMloId(mloName),bookingRequest.get(i).getPol().split("-")[1]}, Integer.class) : 0 ;
						if(creditCount>0){
							errorList.add("Payer credit limit exceeded for the mlo -"+mloName);
						}
						
						
						slotShortName = (bookingRequest.get(i)).getSlotShortName();
						String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
						mlo = getMloId(mloName);
						slot = getslotId(slotShortName);
					
						String subSlot = getsubSlotId(sublotShortName);
				
						String PolwithSeq = (bookingRequest.get(i)).getPol();
						String[] splitPol = PolwithSeq.split("-");
						pol = splitPol[1];
						BigDecimal polSeq = new BigDecimal(splitPol[0]);
						
						String polSequence = polSeq.toString();

						String PodwithSeq = (bookingRequest.get(i)).getPod();
						String[] splitPod = PodwithSeq.split("-");
						pod = splitPod[1];
						
						String bookingDetailId = generateBookingDetailNo(pol,pod);

						
						BigDecimal podSeq = new BigDecimal(splitPod[0]);
						fpod = (bookingRequest.get(i)).getFpod();
						int m20 = (bookingRequest.get(i)).getM20();
						int m40 = (bookingRequest.get(i)).getM40();
						int m45 = (bookingRequest.get(i)).getM45();
						int d20 = (bookingRequest.get(i)).getD20();
						int d40 = (bookingRequest.get(i)).getD40();
						int d45 = (bookingRequest.get(i)).getD45();
						int r20 = (bookingRequest.get(i)).getR20();
						int r40 = (bookingRequest.get(i)).getR40();
						int oog20 = (bookingRequest.get(i)).getOog20();
						int oog40 = (bookingRequest.get(i)).getOog40();
						int ri20 = (bookingRequest.get(i)).getRi20();
						int ri40 = (bookingRequest.get(i)).getRi40();
						int mh40 = (bookingRequest.get(i)).getMh40();
						int dh40 = (bookingRequest.get(i)).getDh40();
						int rh40 = (bookingRequest.get(i)).getRh40();
						int di20 = (bookingRequest.get(i)).getDi20();
						int di40 = (bookingRequest.get(i)).getDi40();
						
						int di45 = (bookingRequest.get(i)).getDi45();
						
						int mi20 = (bookingRequest.get(i)).getMi20();
						int mi40 = (bookingRequest.get(i)).getMi40();
						
						int odo20 = (bookingRequest.get(i)).getOdo20();
						int odo40 = (bookingRequest.get(i)).getOdo40();
						int oogi20 = (bookingRequest.get(i)).getOogi20();
						int oogi40 = (bookingRequest.get(i)).getOogi40();
						
						// int flexi = (bookingRequest.get(i)).getFlexi();
						int flexi20 = (bookingRequest.get(i)).getFlexi20();
						int flexi40 = (bookingRequest.get(i)).getFlexi40();
						int totTues = (bookingRequest.get(i)).getTotTues();

						double weight = Math.round ((bookingRequest.get(i)).getWeight() * 1000.0) / 1000.0;
						int oogsl = (bookingRequest.get(i)).getOogsl() != null ? (bookingRequest.get(i)).getOogsl() : 0;
						int IM51_20 = (bookingRequest.get(i)).getIm51_20();
						int IM51_40 = (bookingRequest.get(i)).getIm51_40();
						int calTotTeus = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40
								+ flexi40 + IM51_40) * 2));
						if (totTues != calTotTeus) {
							totTues = calTotTeus;
						}
						String remarks = (bookingRequest.get(i)).getRemarks();
						String wo = CommonExcelUtils.returnEmptyNull((bookingRequest.get(i)).getWo());
				
						stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest
								.get(i).getStackCode();
						String inCharge = (bookingRequest.get(i).getImCharge());
						String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
						String invoiceTo = getpayerToCode(invoiceToShort);
						String shipment = (bookingRequest.get(i).getShipment());
		
						if(slot.equals("BA1000") && subSlot.equals("C00982")){
							String indianport="select count(*) count  from PORT_MASTER where COUNTRY_ID in ('C0017') and Port_code=? ";
							int polin = jdbcTemplate.queryForObject(indianport,new Object[]{pol}, Integer.class);
							int podin = jdbcTemplate.queryForObject(indianport,new Object[]{pod}, Integer.class);
							int fpodin = jdbcTemplate.queryForObject(indianport,new Object[]{fpod}, Integer.class);
							
							if(polin>0 && podin>0 && fpodin>0){
							//	invoiceTo="P00026";
							}
							  
						}
						
						
						
						String shipper;
						int im51 = (bookingRequest.get(i)).isDefaultcheckBoxId() ? 1 : 0;
						String flag = "0";
						if (!fpod.equals(pod) || checkNullValue(shipment).trim().contains("CY")
								|| checkNullValue(shipment).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
							flag = "1";
						}
						String special = bookingRequest.get(i).getSpecial();
						String billingTerms = bookingRequest.get(i).getBillingTerms();
						String quotNo = bookingRequest.get(i).getQuotationNo();
						if ("BA1000".equalsIgnoreCase(slot.trim())){
							shipper = mlo;
						}else{
							shipper = slot;
						}
						
						Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45, d20,
								d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues,
								weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", flag, shipper, createdBy,
								polSeq, podSeq, timeStampDate, special, im51,billingTerms, quotNo };
						int rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl);
						jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_MODE_BOOKING_REQUEST_DETAIL, new Object[] {"I",bookingDetailId});
						
						if(rowDtl > 0) {
							bookDtlList.add(bookingDetailId);
						}
						
//						try {
//							// 1. Check if payer has finance email and is type 'P'
//							String payerCheckQuery = "SELECT count(*) FROM payer_master WHERE payer_short_name = ? " +
//													 "AND payer_finance_email IS NOT NULL AND payer_finance_email != '' " +
//													 "AND type_of_cust = 'P'";
//							
//							int validPayerCount = jdbcTemplate.queryForObject(payerCheckQuery, new Object[]{ invoiceToShort }, Integer.class);
//							
//							if (validPayerCount > 0) {
//								// 2. Trigger Proforma Request
//								ProformaBookingSummaryResultBean proformaResult = proformaBookingSummaryService.updateProformaInvoiceRequest(bookingDetailId);
//								
//								if(proformaResult.isSuccess()) {
//									
//									// 3. Get the generated invoice list
//									ProformaInvoiceGenerationValue viewlist = new ProformaInvoiceGenerationValue();
//									viewlist.setVesselCode(vesselId);
//									viewlist.setVoyageId(voyageNo);
//									viewlist.setPol(pol);
//									viewlist.setPod(pod);
//									viewlist.setSlot(slot);
//									viewlist.setCompany_code(userDetails.getCompanyCode()); 
//									
//									ArrayList invoiceListRaw = proformaBookingSummaryService.showInvoiceList(viewlist, "M");
//									
//									if (invoiceListRaw != null && !invoiceListRaw.isEmpty()) {
//										
//										// FIX: Cast to ProformaInvoiceGenerateResultBean, because that is what the list actually contains!
//										List<ProformaInvoiceGenerateResultBean> actualInvoiceList = (List<ProformaInvoiceGenerateResultBean>) invoiceListRaw.get(0);
//										
//										ProformaInvoiceGenerateResultBean matchedInvoiceData = null;
//										
//										// 4. Find the matching invoice
//										for (ProformaInvoiceGenerateResultBean invData : actualInvoiceList) {
//											// Use the exact getter from your bean
//											if (bookingDetailId.equals(invData.getSubmitHidBlno())) {
//												matchedInvoiceData = invData;
//												break;
//											}
//										}
//										
//										// 5. Map fields to ProformaInvoiceGenerationList (Just like Angular does!)
//										if (matchedInvoiceData != null) {
//											
//											ProformaInvoiceGenerationList invToGenerate = new ProformaInvoiceGenerationList();
//											
//											invToGenerate.setSubmitVesselName(vesselId);
//											invToGenerate.setSubmitVoyageId(voyageNo);
//											invToGenerate.setCompanyCode(matchedInvoiceData.getCompanyCode());
//											invToGenerate.setTaxStatus(matchedInvoiceData.getTaxStatus());
//											invToGenerate.setSubmitShortMlo(matchedInvoiceData.getSubmitShortMlo());
//											invToGenerate.setSubmitMlo(matchedInvoiceData.getSubmitMlo());
//											invToGenerate.setSubmitPayer(matchedInvoiceData.getSubmitPayer());
//											invToGenerate.setsubmitShortPayer(matchedInvoiceData.getSubmitShortPayer());
//											invToGenerate.setSubmitPol(matchedInvoiceData.getSubmitPol());
//											invToGenerate.setSubmitPod(matchedInvoiceData.getSubmitPod());
//											invToGenerate.setSubmitSlot(matchedInvoiceData.getSubmitSlot());
//											invToGenerate.setSubmitShortSlot(matchedInvoiceData.getSubmitShortSlot());
//											invToGenerate.setSubmitBlno(matchedInvoiceData.getSubmitBlno());
//											invToGenerate.setSubmithidBlno(matchedInvoiceData.getSubmitHidBlno()); 
//											
//											// IMPORTANT: Check that these getters match your ProformaInvoiceGenerateResultBean class
//											invToGenerate.setQuotationNo(matchedInvoiceData.getSubmitQuotationNo());
//											invToGenerate.setSailingDate(matchedInvoiceData.getSubmitSailingDate());
//											invToGenerate.setCurrency(matchedInvoiceData.getSubmitCurrency());
//											invToGenerate.setExRate(matchedInvoiceData.getSubmitex_rate()); 
//											invToGenerate.setQuoteCurrency(matchedInvoiceData.getQuoteCurrency());
//											invToGenerate.setQuoteCurrencyExRate(matchedInvoiceData.getQuoteCurrencyExRate());
//											invToGenerate.setSubmitTranshipment(matchedInvoiceData.getSubmitTranshipment());
//											invToGenerate.setQutoRemarks(matchedInvoiceData.getSubmitQuotRemarks());
//											invToGenerate.setFlsRemarks(matchedInvoiceData.getSubmitFLSRemarks());
//											invToGenerate.setsubmitDisableMode(matchedInvoiceData.getSubmitDisableMode());
//											invToGenerate.setSubmitSubSlot(matchedInvoiceData.getSubmitSubSlot());
//											invToGenerate.setSubmitLpo("");
//											
//											String companyCode = proformaInvoiceGenerateService.getcompcodebyVoyage(invToGenerate.getSubmitVoyageId());
//											
//											// Call the service to generate the invoice
//											ArrayList generatedInvoices = proformaInvoiceGenerateService.showListOfInvoices(
//													invToGenerate, 
//													userDetails.getUserId(), 
//													invToGenerate.getSubmitVoyageId(),
//													invToGenerate.getSubmitVesselName(), 
//													companyCode,
//													new ArrayList(), 
//													"M"
//											);
//										
//											// 6. Send the Email
//											if(generatedInvoices != null && !generatedInvoices.isEmpty()) {
//												for (Object obj : generatedInvoices) {
//													ProformaInvoiceGenerationList objPerform = (ProformaInvoiceGenerationList) obj;
//													
//													// Call the existing method directly!
//													// Pass 'null' for request and response
//													proformaInvoiceController.sendMail(objPerform.getInvoiceNumber(), "both", null, null);
//												}
//											}
//										
//										}
//									}
//								} else {
//									errorList.add("Failed to generate Proforma Request for Booking Dtl ID: " + bookingDetailId);
//								}
//							}
//						} catch (Exception e) {
//							e.printStackTrace(); 
//							errorList.add("Error in automated invoice flow for Booking Dtl ID: " + bookingDetailId + " - " + e.getMessage());
//						}

						String bookingRefDetailId = bookingDetailId;
						new BookingLog().logBookingDetail(paramsDtl, rowDtl, userlogDao, auditLogDao);
						// for extra entry in transhipment
						if (!fpod.equals(pod) && !StringUtils.isEmpty(StringUtils.trimWhitespace(pod))
								&& !StringUtils.isEmpty(StringUtils.trimWhitespace(fpod)) || checkNullValue(shipment).trim().contains("CY")
								|| checkNullValue(shipment).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
							// if (fpod != null && !fpod.isEmpty()) {
							String transhipmentDetailId = generateTranshipmentDetailId();
							String transbsbookingDetailId = generateTransBookingDetailNo();
							String pot1 = splitPod[1];
							BigDecimal pot1Seq = new BigDecimal(splitPod[0]);

							Object[] paramsDtl1 = new Object[] { transbsbookingDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSeq,
									pot1, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
									di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge,
									invoiceTo, shipment, "P", shipper, "1", "1", "I", pot1Seq, "nosplit", createdBy, 1, 0, 6, 6, 6, slot,
									bookingRefDetailId, special,billingTerms, 1, null, subSlot, quotNo};
							rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl1);

							sendMail(vesselId, voyageNo, pol, pot1, fpod);

						}
						
						billingTerms=CommonExcelUtils.checkEmptyString(billingTerms);
						BookingRequestResultBean quotationCheckBean = checkifQuotationExists(mlo, pol, pod,fpod,voyageNo,polSequence,serviceId,bookingDetailId);
						boolean quotation = quotationCheckBean.isQuotationStatus();
						String quotationNo = quotationCheckBean.getQuotationNo() != null ? quotationCheckBean.getQuotationNo() : " ";
						if(!quotation && slotShortName.equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced") ){
							String sailDate = "";
							String containerSpecialCond = " ";
							try{
								sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));
								BookingRequestResultBean beanNew = new BookingRequestResultBean();
								beanNew = checkSpecialContainer(bookingDetailId);
								if (beanNew.isBookingContainerSpecialCondition()) {
									containerSpecialCond = beanNew.getBookingContainerSpecial();
								}
							}catch(Exception e){
								e.printStackTrace();
							}
							quotMail = checkOneOffSpecialDoubleBookings(quotMail, pol, pod, fpod, serviceId, mloName, slotShortName, sublotShortName, sailDate, containerSpecialCond, special, billingTerms, "1", "", totTues, quotationNo);
							//String noQuotDtls=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond;
							//quotMail.add(noQuotDtls);
						}
						if (quotation && slotShortName.equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced")) {
							BookingRequestResultBean bean = new BookingRequestResultBean();
							bean = checkifQuotationSurchargeMissing(bookingDetailId);
							if (bean.isSuccess()) {
								String sailDate = "";
								String containerSpecialCond = " ";
								try{
									sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));
									BookingRequestResultBean beanNew = new BookingRequestResultBean();
									beanNew = checkSpecialContainer(bookingDetailId);
									if (beanNew.isBookingContainerSpecialCondition()) {
										containerSpecialCond = beanNew.getBookingContainerSpecial();
									}
								}catch(Exception e){
									e.printStackTrace();
								}
								quotMissngSurchrgMail = checkOneOffSpecialDoubleBookings(quotMissngSurchrgMail, pol, pod, fpod, serviceId, mloName, slotShortName, sublotShortName, sailDate, containerSpecialCond, special, billingTerms, "2", bean.getRemarks(), totTues, quotationNo);
								//String quotWithMissingSurchrgDtls = serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+bean.getRemarks()+"~"+containerSpecialCond;
								//quotMissngSurchrgMail.add(quotWithMissingSurchrgDtls);
							}
						}
						if (isPurchaeVoyage) {
								purchaseQuoteset.add(voyageNo+"~"+PolwithSeq+"~"+pod+"~"+mlo);
						}
						
						if(billingTerms.equalsIgnoreCase("Not to be Invoiced") ){
							String inv=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES") ;
							ntTobInvoiced.add(inv);
						}
						
						if(getmloType(mloName) > 0){
							if (invoiceTo != null && !invoiceTo.isEmpty()) {
								String crdCus=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ polSeq +"~"+ podSeq +"~"+ totTues +"~"+ invoiceTo +"~" +createdBy +"~"+ bookingDate;
								creditCustomer.add(crdCus);
							} else {
								String crdCuswoPayer=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ polSeq +"~"+ podSeq +"~"+ totTues +"~" +createdBy +"~"+ bookingDate;
								creditCustomerWOPayer.add(crdCuswoPayer);								
							}
						}
						
						if( slotShortName.equalsIgnoreCase("MARSALINER") && sublotShortName.equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced") 
								&& (invoiceTo==null || invoiceTo.isEmpty() ||invoiceTo.equalsIgnoreCase("")) ){
							//String mlocode=jdbcTemplate.queryForObject(TranshipmentBookingQueryUtil.GET_MLO_CODE,new Object[]{pol,fpod,mlo},String.class);
							String sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));
							int payercheck=jdbcTemplate.queryForObject(BookingRequestQueryUtil.PAYER_CHECK,new Object[]{pol,fpod,mlo},Integer.class);
							if(payercheck>1){
								String payerMissingMailDtls = serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotShortName+"~"+sublotShortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~" ;
								payerMissingMail.add(payerMissingMailDtls);
								errorList.add("Multiple Payer available for MLO,POL,FPOD"+mloName+"~"+pol+"~"+fpod+". Please select invoice To!");
							}

						}
					} else {

					}
					if(CommonExcelUtils.checkEmptyString(bookingRequest.get(i).getBookingDetailId()).startsWith("D")){
						jdbcTemplate.update(ProvBookingRequestQueryUtil.SUPDATE_DRAFT_BOOK_REQUEST,bookingRequest.get(i).getBookingDetailId());	
					}
				
				
				}else{
					error=error+"Not To Be Invoice Record not saved!. Please Contact PIC."+(bookingRequest.get(i)).getMlo();
				}
			}
			isAdded = true;

			if (isAdded) {
				objbookingRequestEdit = editBookingRequest(bookingRequestNo, isAgent, portList,1);
				objbookingRequestEdit.setPortsSplitList(getSplitPortDetails(bookingRequestData));
				objbookingRequestEdit.setDetailIdList(bookDtlList);
				
			}
			
			
			objbookingRequestEdit.setSuccess(true);
			objbookingRequestEdit.setErrorList(errorList);
		
			if(quotMail.size() > 0 || quotMissngSurchrgMail.size() > 0){
				sendQuotationMailNtExist(quotMail,quotMissngSurchrgMail,createdBy,voyageNo);
			}
			if(payerMissingMail.size()>0) {
				sendwithoutpayermail(payerMissingMail,createdBy,voyageNo);
			}
			if(purchaseQuoteset.size() > 0){
				sendPurchaseQuoteMail(purchaseQuoteset);
			}
			
			if(ntTobInvoiced.size() > 0){
				sendNotToBeInvoice(ntTobInvoiced,createdBy,voyageNo);
			}
			
			if(errorList.contains("Payer credit limit exceeded for the mlo")){
				CreditControlMailAlert(voyageNo, pol,errorList );
			}
			 
			if(error!=null ){
				errorList.add(error);
			}
			if(creditCustomer.size() > 0){
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							//sendCreditCustomerLimit(creditCustomer,createdByNew,voyageNoNew);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
			}

			if(creditCustomerWOPayer.size() > 0){
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							//sendCreditCustomerWOPayer(creditCustomerWOPayer,createdByNew,voyageNoNew);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
			}
		} catch (Exception e) {
			e.printStackTrace();
			errorList.add("Unable to save data. Please contact Support team!");
			if (e.getMessage().contains("BookingRequestDAOImpl.checkifQuotationExists") || e.getMessage().contains("BookingRequestDAOImpl.checkifQuotationSurchargeMissing")) {
				errorList.add("Error in checking quotation for bookings.");
			}
			objbookingRequestEdit.setErrorList(errorList);
		}
		return objbookingRequestEdit;
	}
	
	public String[] getStringSplit(String text) {
		String[] str = text.split(",");
		return str;
	}
	
	private String generateTranshipmentDetailId() {
		String transhipmentDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID);

			transhipmentDetailNoValue = (String) bookingReq.get("transhipmentDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentDetailId", sqle);
		}

		return transhipmentDetailNoValue;
	}

	public String generateTranshipmentBookingNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
			bookingRequestNoValue = (String) bookingReq.get("transhipmentHeaderId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentHeaderId", sqle);
		}
		return bookingRequestNoValue;
	}

	private boolean checkifBookingAvail(String mlo, String pol, String pod, String slot, String stack, String voyageNo, int IM51) {
		boolean bookingAvail = false;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Integer isAvail = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CheeckIfBookingAvail, new Object[] { mlo, pol, pod, slot, stack,
				voyageNo }, Integer.class);

		if (isAvail >= 1) {
			Integer imcoValue = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getImco, new Object[] { mlo, pol, pod, slot, stack, voyageNo },
					Integer.class);
			if (imcoValue == 0) {
				bookingAvail = true;
			} else if (imcoValue == 1) {
				Integer im = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getIm, new Object[] { mlo, pol, pod, slot, stack, voyageNo },
						Integer.class);
				if (im == 0) {
					if (IM51 == 0 && im == 0) {
						bookingAvail = false;
					} else if (IM51 > 0 && im == 0) {
						bookingAvail = true;
					}
				}

			} else {
				bookingAvail = false;
			}
		} else {
			bookingAvail = true;
		}
		return bookingAvail;
	}

	private BookingRequestResultBean checkifQuotationExists(String mlo, String pol, String pod,String fpod,String voyageNo,String polSequence,String sectorId,String bookDtlId) throws CustomException {
		BookingRequestResultBean innerBean = new BookingRequestResultBean();
		boolean checkquotation = true;
		innerBean.setQuotationStatus(checkquotation);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> quotation_no =  jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_QUOTATION_NEW, 	new Object[] {bookDtlId});
//		String query=BookingRequestQueryUtil.GET_QUOTATION;
		
//		if(!pod.equals(fpod)){
//			query=query+ " AND Q1.POT= '"+pod+"'";
//		}
//		query=query+ " ) or (CASE WHEN get_port_iso(coalesce(replace('"+fpod+"','-',null), '"+pod+"')::text)::text = 'AEJEA'::text THEN Q1.pol::text ='"+pol+"'::text "
//				+ "ELSE get_port_iso(Q1.pol::text)::text = get_port_iso('"+pol+"'::text)::text END AND "
//				+ "CASE WHEN get_port_iso('"+pol+"'::text)::text = 'AEJEA'::text THEN Q1.pod::text = coalesce(replace('"+fpod+"','-',null), '"+pod+"')::text "
//				+ "ELSE get_port_iso(Q1.pod::text)::text = get_port_iso(coalesce(replace('"+fpod+"','-',null), '"+pod+"')::text)::text END "
//				+ "AND null_or_empty((select sector_id from voyage   where voyage_id  ='"+voyageNo+"')::text::character varying) = false AND ((select sector_id from voyage   where voyage_id  ='"+voyageNo+"')::text = ANY (ARRAY['UAE-UMQ'::character varying::text])))) ";
		
//		List<Map<String, Object>> quotation_no = jdbcTemplate.queryForList(query, 
//				new Object[] { voyageNo, pol, polSequence, mlo, pol, fpod });
//		boolean isIsoBased = jdbcTemplate.queryForObject(BookingRequestQueryUtil.check_ISO_BASED_INV,new Object[]{sectorId,pol,fpod},Boolean.class);
//		if(sectorId.matches("BMS|JJS|UAE-UMQ") && (pol.contains("JEA") || fpod.contains("JEA") ) ){
//			isIsoBased = true;
//		}
//		if(sectorId.matches("CSC|CCG SERVICE|TCT|IWCS") && (pol.matches("JCT|CICT|SAGT") || fpod.matches("JCT|CICT|SAGT") ) ){
//			isIsoBased = true;
//		}
//		if( (quotation_no==null || quotation_no.size()==0) && isIsoBased){
//			quotation_no = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_QUOTATION_ISO, new Object[] { voyageNo, pol, polSequence, mlo, pol, fpod });
//		}
		if (quotation_no.size() == 0) {
			checkquotation = false;
			jdbcTemplate.update(BookingRequestQueryUtil.booking_without_quotation_temp,new Object[] { pol, pod, polSequence, fpod, voyageNo, mlo, bookDtlId });
			List<Map<String, Object>> crr_no =  jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_CRR_BOOKING, 	new Object[] {bookDtlId});
			if (crr_no.size() == 0) {
			} else {
				innerBean.setQuotationNo(crr_no.get(0).get("get_crr_by_booking").toString());
			}
		} else {
			innerBean.setQuotationNo(quotation_no.get(0).get("get_quote_by_booking").toString());
		}
		innerBean.setQuotationStatus(checkquotation);
		return innerBean;

	}

	public String getpayerToCode(String invoiceToShort) {

		try {
			if(!CommonExcelUtils.isEmpty(invoiceToShort)){
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceCode, new Object[] { invoiceToShort });
				invoiceToShort = (String) bookingReq.get("invoiceTo");
			}
		} catch (EmptyResultDataAccessException sqle) {

		}

		return invoiceToShort;

	}

	public String getShort(String invoiceToCode) {
		String shortName = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map<String, Object> bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceShort, new Object[] { invoiceToCode });
			// System.out.println("the value of get Short ");
			// System.out.println(bookingReq);
			shortName = (String) bookingReq.get("invoiceToShort");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in invoiceToShort", sqle);

		}

		return shortName;

	}

	public String getslotId(String slotShortName) {

		String slotId = "";
		
		try {
			
/*			 slotShortName = "SSF";*/
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SlOT_CODE, new Object[] { slotShortName });
		//	Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SlOT_CODE, new Object[] { slotShortName });
			for (Map row : rows) {

				 slotId = (String) row.get("mlo_CODE");
				
			}


		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in slotId", sqle);

		}
		return slotId;

	}

	public String getsubSlotId(String slotShortName) {

		String slotId = "";
	

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SUB_SlOT_CODE, new Object[] { slotShortName });
		//	Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SlOT_CODE, new Object[] { slotShortName });
			for (Map row : rows) {

				 slotId = (String) row.get("mlo_CODE");
				
			}


		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in slotId", sqle);

		}

		return slotId;

	}

	public String getslotShort(String slotCode) {

		String slotShort = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return slotShort;

	}

	public String getSubslotShort(String slotCode) {

		String slotShort = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return slotShort;

	}

	public String generateBookingRequestNo() {

		String bookingRequestNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return bookingRequestNoValue;
	}

//	public String generateBookingDetailNo(String countrypol) {
//
//		String bookingDetailNoValue = "";
//		
//		String country = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_Country, new Object[]{countrypol},String.class);
//		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_DETAIL_ROWID);
//
//			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");
//
//		} catch (EmptyResultDataAccessException sqle) {
//
//		} catch (Exception sqle) {
//			//LOGGER.error("Error in bookingDetailId", sqle);
//		}
//		return bookingDetailNoValue;
//	}
	
	public String generateBookingDetailNo(String countrypol,String pod) {

	    String bookingDetailNoValue = "";

	    try {
	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	        Map<String, Object> bookingReq = jdbcTemplate.queryForMap( BookingRequestQueryUtil.GET_BOOKING_DETAIL_ROWID,countrypol, pod);

	        bookingDetailNoValue = (String) bookingReq.get("bookingdetailid");

	    } catch (EmptyResultDataAccessException e) {
	        // handle no data
	    } catch (Exception e) {
	        e.printStackTrace(); // don't silently ignore
	    }

	    return bookingDetailNoValue;
	}

	public String generateTransBookingDetailNo() {

		String TransbookingDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_DTL_ID);

			TransbookingDetailNoValue = (String) bookingReq.get("transhipmentDtlId");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}
		return TransbookingDetailNoValue;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_mloid + "'" + mloName + "'");
			mloId = (String) bookingReq.get("mlo_code");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}

		return mloId;

	}

	@Override
	@Transactional
	public boolean deleteBookingRequest(String bookingDetailId, String bookingRequestId) throws Exception {
		boolean isDeleted = false;
		UserLog userLog = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			if(bookingDetailId.startsWith("B") || bookingDetailId.startsWith("MOB")){
				BookingRequestResultBean bkgReqRsltBean = editBookingRequest(bookingRequestId, userDetails.isAgent(), null,0);
				BookingRequest bookingRequest = new BookingRequest();
				bookingRequest.setBookingDetailId(bookingDetailId);
				
				if (!checkProformaInvoiceExsists(bookingDetailId)) {
				
				if (!checkTranshipmentBookingExsists(bookingDetailId)) {
					int value = 0;
					bookingRequestId = getBookingHdrId(bookingDetailId);
					String transhipmentHeaderId = null;
					if (checkTranshipmentDtlExsistsOld(bookingDetailId)) {
						transhipmentHeaderId = getTranshipmentRequestId(bookingDetailId);
					}
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					value = jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_DETAIL, new Object[] { bookingDetailId });
					
					// To remove from Provision amount insert table //
					jdbcTemplate.update(BookingRequestQueryUtil.delete_prov_book_amt,bookingDetailId);
					// To remove from Provision amount insert table //
					
					value = jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_DETAIL_INFO, bookingDetailId);
					jdbcTemplate.update(BookingRequestQueryUtil.RE_UPDATE_DATA, new Object[] { bookingDetailId });

					if (value != 0) {
						isDeleted = true;
						if (bookingRequestId != null) {
							if (!checkTranshipmentDtlBookingExsists(transhipmentHeaderId) && transhipmentHeaderId != null) {
								value = jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_HEADER_BY_ID, transhipmentHeaderId);
								isDeleted = value != 0 ? true : false;
							}
							if (!checkBookingDtlExsists(bookingRequestId)) {
								value = jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_HEADER_INFO, bookingRequestId);
								isDeleted = value != 0 ? true : false;
								userLog = userlogDao
										.userLogForDelete(bkgReqRsltBean.getBookingRequestHeader(), bookingRequestId, userDetails.getUserId());
								auditLogDao.auditLogForDelete(bkgReqRsltBean.getBookingRequestHeader(), userLog, null);
							}

						}
					}
				}
				
				}

				int index = bkgReqRsltBean.getBookingRequest().indexOf(bookingRequest);
				if (index > -1) {
					bookingRequest = bkgReqRsltBean.getBookingRequest().get(index);
				}
				userLog = userlogDao.userLogForDelete(bookingRequest, bookingRequestId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(bookingRequest, userLog, null);	
			}else if(bookingDetailId.startsWith("D")){

				BookingRequestResultBean bkgReqRsltBean = editBookingRequestDraftPol(bookingDetailId, userDetails.isAgent(), null);
				BookingRequest bookingRequest = new BookingRequest();
				bookingRequest.setBookingDetailId(bookingDetailId);
					int value = 0;
					bookingRequestId = bkgReqRsltBean.getBookingRequest().get(0).getBookingDetailId();
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					value = jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_DETAIL_INFO, bookingDetailId);
					
					if (value != 0) {
						isDeleted = true;
						if (bookingRequestId != null) {
							int total = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_BOOKING_COUNT, new Object[] { bookingRequestId }, Integer.class);
							if (total == 0) {
								value = jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_HEADER_INFO, bookingRequestId);
								isDeleted =  true ;
								userLog = userlogDao
										.userLogForDelete(bkgReqRsltBean.getBookingRequestHeader(), bookingRequestId, userDetails.getUserId());
								auditLogDao.auditLogForDelete(bkgReqRsltBean.getBookingRequestHeader(), userLog, null);
							}

						}
					}

				int index = bkgReqRsltBean.getBookingRequest().indexOf(bookingRequest);
				if (index > -1) {
					bookingRequest = bkgReqRsltBean.getBookingRequest().get(index);
				}
				userLog = userlogDao.userLogForDelete(bookingRequest, bookingRequestId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(bookingRequest, userLog, null);	
			
			}
			

		} catch (Exception e) {
			isDeleted = false;
			e.printStackTrace();
			//LOGGER.error("Error in Delete Booking", e);
			// throw new CustomException(BookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return isDeleted;
	}

	@Override
	public void deleteBookingForVoyage(String voyageNo) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_DETAIL_FOR_VOYAGE, new Object[] { voyageNo });
			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_DETAIL_FOR_VOYAGE, new Object[] { voyageNo });
			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_HEADER_FOR_VOYAGE, new Object[] { voyageNo });
			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_HEADER_FOR_VOYAGE, new Object[] { voyageNo });

		} catch (Exception e) {
			//LOGGER.error("Error in Delete Port", e);
			e.printStackTrace();

		}
	}

	public String checkProformaExist(String voyageNo,String polKey,UserDetail userDetails ) {
		String errorMsg = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String[] pol = polKey.split("~");
			StringBuilder builder = new StringBuilder();
			for(int i=0;i<pol.length;i++){
				String[] prt = pol[i].split("-");
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.PROFORMA_BOOKING_BY_VOYAGE,
						new Object[] {  prt[0],Integer.parseInt(prt[1]), voyageNo, userDetails.getUserId() });
				for (Map row : rows) {
				    String bookingdtlNo = checkNullValue(String.valueOf(row.get("bl_no")));
				    String mlo = checkNullValue(String.valueOf(row.get("mlo_short_name")));
				    String polSeq = checkNullValue(String.valueOf(row.get("pol")));
				    String podSeq = checkNullValue(String.valueOf(row.get("pod")));

				    String entry = bookingdtlNo + "-" + mlo + "-" + polSeq + "-" + podSeq;

				    if (builder.length() > 0) {
				    	builder.append(", ");
				    }
				    builder.append(entry);
				}
			}
			String bookingdtlNoStr = builder.toString();
			if (bookingdtlNoStr !=null && !bookingdtlNoStr.isEmpty()) {
				errorMsg = bookingdtlNoStr + " This bookings contain proforma invoice and receipt so delete and overwrite is stopped!";
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			e.printStackTrace();
		}
		return errorMsg;
	}

	public void deleteBookingForVoyagePol(String voyageNo,String polKey,UserDetail userDetails ) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			String bookingdtlNo = "";
			
			String[] pol = polKey.split("~");
			for(int i=0;i<pol.length;i++){
				String[] prt = pol[i].split("-");
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.BOOKING_DELETE_BY_VOYAGE,
						new Object[] {  prt[0],Integer.parseInt(prt[1]), voyageNo, userDetails.getUserId() });
				for (Map row : rows) {
					bookingdtlNo = bookingdtlNo.isEmpty()? checkNullValue(String.valueOf(row.get("book_dtl_id"))) : bookingdtlNo+","+checkNullValue(String.valueOf(row.get("book_dtl_id")));
				}
		/*		List<Map<String, Object>> rowsProfor = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_BOOKING_PROFORMA_DETAILS,bookingdtlNo);
				for (Map rowp : rowsProfor) {
					ProformaInvoiceBean innerproformaBean = new ProformaInvoiceBean();
					innerproformaBean.setInvoiceNo(checkNullValue(String.valueOf(rowp.get("invoice_no"))));
					innerproformaBean.setBlno(checkNullValue(String.valueOf(rowp.get("bl_no"))));
					innerproformaBean.setVoyageCode(checkNullValue(String.valueOf(rowp.get("voyage_no"))));
					innerproformaBean.setRemarks("");
					innerproformaBean.setReason("Booking has been deleted and overwritted");
					innerproformaBean.setDeleteMode("DA");
					try {
						bookingRequestService.call_proformaInvoice_delete(innerproformaBean);
						bookingRequestService.call_proformarequest_cancel(checkNullValue(String.valueOf(rowp.get("bl_no"))));
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}   */
				
				jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_DETAIL_FOR_VOYAGE_polwise, new Object[] {prt[0],Integer.parseInt(prt[1]), voyageNo, userDetails.getUserId() });
				jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_DETAIL_FOR_VOYAGE_polwise, new Object[] { prt[0],Integer.parseInt(prt[1]),voyageNo, userDetails.getUserId() });
			}
			
//			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_HEADER_FOR_VOYAGE, new Object[] { voyageNo });
//			jdbcTemplate.update(BookingRequestQueryUtil.DELETE_BOOKING_REQUEST_HEADER_FOR_VOYAGE, new Object[] { voyageNo });
			BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
			bookingRequestHeader.setVoyageNo(voyageNo);
			userlogDao.userLogForDelete(bookingRequestHeader, bookingdtlNo, userDetails.getUserId());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			e.printStackTrace();

		}
	}
	@Override
	public BookingRequestResultBean editBookingRequest(String bookingRequestId, boolean isAgent, String portList,int quoteCheck) throws CustomException {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		Set<String> purchaseQuoteset=new HashSet<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			if (!isAgent) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(null) + "'"
						+ bookingRequestId + "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");

				for (Map<String, Object> row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookingRequestId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));

					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubSlot((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
					
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setQuotationNo((String) row.get("quotation_no"));
					bookingRequestBean.setStackCode((String) row.get("STACK"));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort(CommonExcelUtils.checkEmptyString((String) row.get("invoiceToShort")));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
					bookingRequestBean.setDraftVal("NON DRAFT");
					bookingRequestBean.setModeOfBooking((String) row.get("mode_of_booking"));
					bookingRequestHeader.setisEdit(true);

					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
					if(quoteCheck>0 &&  ((Integer) row.get("quoteCheck"))>0 ){
						BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId() ); 
						boolean quotation = quotationCheckBean.isQuotationStatus();
						bookingRequestBean.setQuotation(quotation);						
						purchaseQuoteset.add(bookingRequestHeader.getVoyageNo()+"~"+bookingRequestBean.getPol()+"~"+podname+"~"+((String) row.get("MLO")));
					}else{
						bookingRequestBean.setQuotation(true);
					}
					bookingRequest.add(bookingRequestBean);
				}
			} else if (!checkNullValue(portList).isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(portList) + "'"
						+ bookingRequestId+ "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
				for (Map<String, Object> row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookingRequestId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
					
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setSubSlot((String) row.get("SUBSLOT"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
					
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setQuotationNo((String) row.get("quotation_no"));
					bookingRequestBean.setStackCode(((String) row.get("STACK")));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
					bookingRequestBean.setDraftVal("NON DRAFT");
					bookingRequestBean.setModeOfBooking((String) row.get("mode_of_booking"));
					bookingRequestHeader.setisEdit(true);
			
					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
					if(quoteCheck>0 && ((Integer) row.get("quoteCheck"))>0 ){
						BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId()); 
						boolean quotation = quotationCheckBean.isQuotationStatus();
						bookingRequestBean.setQuotation(quotation);						
						purchaseQuoteset.add(bookingRequestHeader.getVoyageNo()+"~"+bookingRequestBean.getPol()+"~"+podname+"~"+((String) row.get("MLO")));
					}else{
						bookingRequestBean.setQuotation(true);
					}
					bookingRequest.add(bookingRequestBean);
				}
			}
			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));
			boolean isPurchaeVoyage = purcahseQuoteConfirmation(bookingRequestHeader.getVoyageNo());
			if(isPurchaeVoyage){
				if(purchaseQuoteset.size() > 0){
				try{
					objResultbean.setPurchaseQuoteExist(sendPurchaseQuoteMail(purchaseQuoteset));
				}catch(Exception e){
					e.printStackTrace();
				}
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbean;
	}
	

	@Override
	public BookingRequestResultBean editBookingRequestforOverwrite(String bookingRequestId, boolean isAgent, String portList, UserDetail userDetail) throws CustomException {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		Set<String> purchaseQuoteset=new HashSet<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			if (!isAgent) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(null) + "'"
						+ bookingRequestId + "' and bd.created_by!='"+userDetail.getUserId()+"' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
				for (Map<String, Object> row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookingRequestId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));

					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setStackCode((String) row.get("STACK"));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort(CommonExcelUtils.checkEmptyString((String) row.get("invoiceToShort")));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
					bookingRequestHeader.setisEdit(true);

					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
//					boolean quotation = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId());
//					bookingRequestBean.setQuotation(quotation);
					bookingRequest.add(bookingRequestBean);
//					purchaseQuoteset.add(bookingRequestHeader.getVoyageNo()+"~"+bookingRequestBean.getPol()+"~"+podname+"~"+((String) row.get("MLO")));
				}
			} else if (!checkNullValue(portList).isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(portList) + "'"
						+ bookingRequestId+ "' and bd.created_by!='"+userDetail.getUserId()+"' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
				for (Map<String, Object> row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookingRequestId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
					
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setStackCode(((String) row.get("STACK")));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
					bookingRequestHeader.setisEdit(true);
			
					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
//					boolean quotation = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId());
//					bookingRequestBean.setQuotation(quotation);
					bookingRequest.add(bookingRequestBean);
//					purchaseQuoteset.add(bookingRequestHeader.getVoyageNo()+"~"+bookingRequestBean.getPol()+"~"+podname+"~"+((String) row.get("MLO")));
				}
			}
			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));
//			boolean isPurchaeVoyage = purcahseQuoteConfirmation(bookingRequestHeader.getVoyageNo());
//			if(isPurchaeVoyage){
//				if(purchaseQuoteset.size() > 0){
//				try{
//					objResultbean.setPurchaseQuoteExist(sendPurchaseQuoteMail(purchaseQuoteset));
//				}catch(Exception e){
//					e.printStackTrace();
//				}
//				}
//			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbean;
	}

	private BookingRequestResultBean getSplitPortDetails(String bookingRequestId) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
		BookingSummaryDto bkSummary;

		whereCond = "D.book_req_id ='" + bookingRequestId + "'";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20 ((BigDecimal.valueOf ((Long)row.get("T20"))));
			bkSummary.setSum40 ((BigDecimal.valueOf ((Long)row.get("T40"))));
			bkSummary.setTotaltues ((BigDecimal.valueOf ((Long)row.get("TOTAL_TUES"))));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
		/*	bkSummary.setSum40((BigDecimal) row.get("T40"));
			bkSummary.setTotaltues((BigDecimal) row.get("TOTAL_TUES"));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));*/
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		BookingRequestResultBean bkrs = new BookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}

	/*
	 * Im51 1 represents loadlist true Im51 0 or null represents false
	 */
	@Override
	public BookingRequestResultBean updateBookingRequest(BookingRequestDTO bookingRequestData,List<BookingRequest> availablebookingRequest) {
//		boolean isUpdated = false;
		BookingRequestResultBean rsBean = new BookingRequestResultBean();
		String createdBy = bookingRequestData.getUserId();
		final String createdByNew = bookingRequestData.getUserId();
		BookingRequestHeader bookingRequestHeader = bookingRequestData.getBookingRequestHeader();
		List<BookingRequest> bookingRequest = bookingRequestData.getBookingRequest();
		java.sql.Timestamp timeStampDate;
		List<String> quotMail =new ArrayList<>();
		List<String> quotMissngSurchrgMail =new ArrayList<>();
		List<String> payerMissingMail =new ArrayList<>();
		Set<String> purchaseQuoteset=new HashSet<>();
		List<String> ntTobInvoiced =new ArrayList<>();
		final List<String> creditCustomer =new ArrayList<>();
		final List<String> creditCustomerWOPayer =new ArrayList<>();
		List<String> bookDtlList = new ArrayList<>();
		String error = "";
		try {
//			System.out.println("booking update start "+LocalDateTime.now());
//			BookingRequestResultBean bookingRequestResult = editBooktringRequest(bookingRequestHeader.getBookingRequestNo(),
//					bookingRequestHeader.isAgent(), bookingRequestHeader.getUserPortStr());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");

			Date date = formatter.parse(bookingDate);
			timeStampDate = new Timestamp(date.getTime());

			String bookingRequestNo = bookingRequestHeader.getBookingRequestNo();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			final String voyageNoNew = bookingRequestHeader.getVoyageNo();
			String serviceId = bookingRequestHeader.getSectorId();
			String gettransBookingId = null;
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, };
			Object[] params = new Object[] { vesselId, voyageNo, serviceId, bookingRequestNo };
			String transhipmentRequestNo = bookingRequestNo;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(BookingRequestQueryUtil.UPADTE_BOOKING_REQUEST_HEADER, params, types);
			gettransBookingId = getTransReqIdorInsert(bookingRequestHeader, bookingRequest, createdBy);
			boolean isPurchaeVoyage = purcahseQuoteConfirmation(voyageNo);
			
			for (int i = 0; i < bookingRequest.size(); i++) {
				 
				if( (bookingRequest.get(i).getBillingTerms()!=null && !bookingRequest.get(i).getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) || (userDetails.getUserId().matches("E046|E367|M001") && bookingRequest.get(i).getBillingTerms()!=null && bookingRequest.get(i).getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) ){

					
//					boolean isAvailableDetail = isEditBookingRequestDetailExist(bookingRequestNo);
					String bookingDetailId = (bookingRequest.get(i)).getBookingDetailId();
					String mloName = (bookingRequest.get(i)).getMlo();
					
					if (bookingDetailId != null && !bookingDetailId.equalsIgnoreCase("") && !bookingDetailId.startsWith("D")) {
						BookingRequest oldobject = null;
						bookDtlList.add(bookingDetailId);
						for(BookingRequest ob : availablebookingRequest){
							if( bookingRequest.get(i).getBookingDetailId().equals(ob.getBookingDetailId())) {
								oldobject = ob;
								break;
							}
						}
						oldobject.setQuotation(false);
						boolean compare = BeanCompareUtility.isChanged(oldobject, bookingRequest.get(i));
						if(compare){
							if (mloName != null && mloName != "") {

								String mlo = getMloId(mloName);
								String approvedBy = bookingRequest.get(i).getApprovedBy();
								String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
								String slotShortName = (bookingRequest.get(i)).getSlotShortName();
								String slot = getslotId(slotShortName);
					
								String subSlot = getsubSlotId(sublotShortName);
					
								String PolwithSeq = (bookingRequest.get(i)).getPol();
								String[] splitPol = PolwithSeq.split("-");
								String pol = splitPol[1];
								BigDecimal polSeq = new BigDecimal(splitPol[0]);
								String PodwithSeq = (bookingRequest.get(i)).getPod();
								String[] splitPod = PodwithSeq.split("-");
								String pod = splitPod[1];
								String fpod = (bookingRequest.get(i)).getFpod();
								BigDecimal podSeq = new BigDecimal(splitPod[0]);
								int m20 = (bookingRequest.get(i)).getM20();
								int m40 = (bookingRequest.get(i)).getM40();
								int m45 = (bookingRequest.get(i)).getM45();
								int d20 = (bookingRequest.get(i)).getD20();
								int d40 = (bookingRequest.get(i)).getD40();
								int d45 = (bookingRequest.get(i)).getD45();
								int r20 = (bookingRequest.get(i)).getR20();
								int r40 = (bookingRequest.get(i)).getR40();
								int oog20 = (bookingRequest.get(i)).getOog20();
								int oog40 = (bookingRequest.get(i)).getOog40();
								int ri20 = (bookingRequest.get(i)).getRi20();
								int ri40 = (bookingRequest.get(i)).getRi40();
								int mh40 = (bookingRequest.get(i)).getMh40();
								int dh40 = (bookingRequest.get(i)).getDh40();
								int rh40 = (bookingRequest.get(i)).getRh40();
								int di20 = (bookingRequest.get(i)).getDi20();
								int di40 = (bookingRequest.get(i)).getDi40();
								
								int di45 = (bookingRequest.get(i)).getDi45();
								
								int mi20 = (bookingRequest.get(i)).getMi20();
								int mi40 = (bookingRequest.get(i)).getMi40();
								
								int odo20 = (bookingRequest.get(i)).getOdo20();
								int odo40 = (bookingRequest.get(i)).getOdo40();
								int oogi20 = (bookingRequest.get(i)).getOogi20();
								int oogi40 = (bookingRequest.get(i)).getOogi40();
								
								int lim5120 = 0, lim5140 = 0 ,lflexi20 = 0 , lflexi40 = 0, lri20 = 0, lri40 = 0, ld20 = 0, ld40 = 0, ldi20 = 0, ldi40 = 0, lmi20 = 0, lmi40 = 0, lr20 = 0, lr40 = 0, lo20 = 0, lo40 = 0, lm20 = 0, lm40 = 0, lt20 = 0, lt40 = 0, ltotal = 0;
								int vim5120 = 0, vim5140 = 0 ,vflexi20 = 0 , vflexi40 = 0, vri20 = 0, vri40 = 0, vd20 = 0, vd40 = 0, vdi20 = 0, vdi40 = 0, vmi20 = 0, vmi40 = 0, vr20 = 0, vr40 = 0, vo20 = 0, vo40 = 0, vm20 = 0, vm40 = 0, vt20 = 0, vt40 = 0, vtotal = 0;

								
								int totTues = (bookingRequest.get(i)).getTotTues();
								double weight = Math.round ((bookingRequest.get(i)).getWeight() * 1000.0) / 1000.0;
								int oogsl = 0;
								if (bookingRequest.get(i).getOogsl() != null) {

									oogsl = (bookingRequest.get(i)).getOogsl();
								} else {
									oogsl = 0;
								}
								String fullyLoaded = null;
								if (bookingRequest.get(i).isDefaultcheckBoxId()) {
									fullyLoaded = "Fully Loaded";
								}
								String remarks = (bookingRequest.get(i)).getRemarks();
								String wo = (bookingRequest.get(i)).getWo();
								int flexi20 = (bookingRequest.get(i)).getFlexi20();
								int flexi40 = (bookingRequest.get(i)).getFlexi40();
								int IM51_20 = (bookingRequest.get(i)).getIm51_20();
								int IM51_40 = (bookingRequest.get(i)).getIm51_40();
								int im51 = (bookingRequest.get(i)).isDefaultcheckBoxId() ? 1 : 0;
								String special = bookingRequest.get(i).getSpecial();
								String billingTerms = bookingRequest.get(i).getBillingTerms();
								String quotNo = bookingRequest.get(i).getQuotationNo();
								String stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase()
										: bookingRequest.get(i).getStackCode();
								String inCharge = (bookingRequest.get(i).getImCharge());
								String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
								String quotationNo = (bookingRequest.get(i).getQuotationNo());
								String invoiceTo = getpayerToCode(invoiceToShort);
								String shipment = (bookingRequest.get(i).getShipment());
								String shipper;
								int calTotTeus = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40
										+ flexi40 + IM51_40) * 2));
								/*
								 * if (totTues != calTotTeus) { totTues = calTotTeus; }
								 */

								if(slot.equals("BA1000") && subSlot.equals("C00982")){
									String indianport="select count(*) count  from PORT_MASTER where COUNTRY_ID in ('C0017') and Port_code=? ";
									int polin = jdbcTemplate.queryForObject(indianport,new Object[]{pol}, Integer.class);
									int podin = jdbcTemplate.queryForObject(indianport,new Object[]{pod}, Integer.class);
									int fpodin = jdbcTemplate.queryForObject(indianport,new Object[]{fpod}, Integer.class);
									
									if(polin>0 && podin>0 && fpodin>0){
									//	invoiceTo="P00026";
									}
									  
								}
								
								String bookingflag = bookingRequest.get(i).getFlag();
								String flag = bookingRequest.get(i).getFlag();
								if ((!pod.equals(fpod) || checkNullValue(shipment).trim().contains("CY") || checkNullValue(shipment).trim().equals(
										BookingConstants.Shipment.FI_CY.displayName()))
										&& "0".equals(bookingflag)) {
									flag = "1";
								}else if("1".equals(bookingflag) && pod.equals(fpod)){
									if(!checkNullValue(shipment).trim().contains("CY") && !checkNullValue(shipment).trim().equals(BookingConstants.Shipment.FI_CY.displayName()))
									flag = "0";
								}
								if ("BA1000".equalsIgnoreCase(slot.trim())){
									shipper = mlo;
								}else{
									shipper = slot;
								}
								if ((StringUtils.isEmpty(approvedBy) || !"Y".equals(approvedBy)) && checkTranshipmentLoading(bookingDetailId)) {
									if (totTues != calTotTeus) {
										totTues = calTotTeus;
									}
									if (!checkTranshipmentDtlExsists(bookingDetailId) && pod.equalsIgnoreCase(fpod)) {
										int value = jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_DETAIL,
												new Object[] { bookingDetailId });
										//LOGGER.info("" + value);
									}
									
									
									String proformaInvoiceNo = "";
									String proformaInvoiceQuote = "";
									String quotPayer = "";
									String vesselName = "";
									
									String query = BookingRequestQueryUtil.GET_PROFORMA_INVOICE;
									
									List<Map<String, Object>> invoice = jdbcTemplate.queryForList(query, 
											new Object[] { bookingDetailId });

									for (Map<String, Object> row1 : invoice) {
										proformaInvoiceNo = row1.get("invoice_no").toString();	
										proformaInvoiceQuote = row1.get("quotationno").toString();	
										quotPayer =  row1.get("shipper_id").toString();	
										vesselName = row1.get("vessel_name").toString();	
									}
									
									
									boolean proformaRegen = false;
									boolean proformaQuoteChange = false;
									
									BookingRequest prevBean = new BookingRequest();
									
									if(!proformaInvoiceNo.equals("")){
										
										prevBean = 	getBookingDetails(bookingDetailId);
										
										String prevMlo = "",prevPol = "",prevPod = "",prevFpod = "";
										
										if(prevBean.getMlo() !=null)
										prevMlo = prevBean.getMlo();
										
										if(prevBean.getPol() !=null)
										prevPol = prevBean.getPol();
										
										
										if(prevBean.getPod() !=null)
										prevPod = prevBean.getPod();
										
										
										if(prevBean.getFpod() !=null)
										prevFpod = prevBean.getFpod();
										
										lm20 = prevBean.getM20();
										lm40 = prevBean.getM40();

										lr20 = prevBean.getR20();
										lr40 = prevBean.getR40();

										lo20 = prevBean.getOog20();
										lo40 = prevBean.getOog40();
										
										ld20 = prevBean.getD20();
										ld40 = prevBean.getD40();
										
										lri20 = prevBean.getRi20();
										lri40 = prevBean.getRi40();

										ldi20 = prevBean.getDi20();
										ldi40 = prevBean.getDi40();
										
										lmi20 = prevBean.getMi20();
										lmi40 = prevBean.getMi40();
										
										lim5120 = prevBean.getIm51_20();
										lim5140 = prevBean.getIm51_40();
										
										lflexi20 = prevBean.getFlexi20();
										lflexi40 = prevBean.getFlexi40();
										
										
										vd20 = ld20 - d20;
										vd40 = ld40 - d40;
										
										vdi20 = ldi20 - di20;
										vdi40 = ldi40 - di40;
										
										vmi20 = lmi20 - mi20;
										vmi40 = lmi40 - mi40;
										
										vr20 = lr20 - r20;
										vr40 = lr40 - r40;
										
										vo20 = lo20 - oog20;
										vo40 = lo40 - oog40;
										
										vm20 = lm20 - m20;
										vm40 = lm40 - m40;
										
										vri20 = lri20 - ri20;
										vri40 = lri40 - ri40;
										
										vim5120 = lim5120 - IM51_20;
										vim5140 = lim5140 - IM51_40;
										
										vflexi20 = lflexi20 - flexi20;
										vflexi40 = lflexi40 - flexi40;
									
										if(mlo.equals(prevMlo) && pol.equals(prevPol) 
												&& pod.equals(prevPod) && fpod.equals(prevFpod) ){
										
										if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || vo20 != 0 || vo40 != 0 || vm20 != 0
												|| vm40 != 0 || vri20 != 0 || vri40 != 0
												|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || vt20 != 0 || vt40 != 0 ) {
											
											 proformaRegen = true;
										
										}
										
										}else{
											
											 proformaRegen = true;
											 proformaQuoteChange = true;
											
										}
										
									}
									
									

									Object[] paramsDtl = new Object[] { mlo, pol, pod, slot, subSlot, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
											oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks,
											wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, shipper, polSeq, podSeq, special, createdBy, flag,
											im51,billingTerms, quotNo, bookingDetailId };
									int rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_BOOKING_REQUEST_DETAIL, paramsDtl);
									new BookingLog().bookingRequestResultUpdate(availablebookingRequest, paramsDtl, rowDtl, userlogDao,
											auditLogDao);
									
									
									
									try{
									
									if(proformaRegen){
										
										ProformaInvoiceBean objBean = new ProformaInvoiceBean();
										objBean.setInvoiceNo(proformaInvoiceNo);
										objBean.setBlno(bookingDetailId);
										objBean.setRemarks("Auto re-generated by system");
										objBean.setReason("Auto re-generated by system");
										
										// read before the delete: the re-generated invoice keeps its original creator, not the user editing the booking
										List<String> oldCreatedBy = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_PROFORMA_INVOICE_CREATED_BY,
												new Object[] { proformaInvoiceNo }, String.class);
										
										proformaInvoiceDAOImpl.delete(objBean);
										ProformaInvoiceGenerationValue invoiceGenerateVal = new ProformaInvoiceGenerationValue();
										invoiceGenerateVal.setVoyageId(voyageNo);
										invoiceGenerateVal.setVesselCode(vesselId);
										
										ProformaInvoiceGenerateResultBean invoiceGenVal = proformaInvoiceGenerateDAOImpl.getShowList(invoiceGenerateVal, proformaInvoiceQuote,bookingDetailId,quotPayer);
										invoiceGenVal.setCompanyCode("C0001");
										
										ProformaInvoiceGenerationList generateList = new ProformaInvoiceGenerationList();

										generateList.setSubmitVesselName(vesselId);
										generateList.setSubmitVoyageId(voyageNo);
										
										generateList.setCompanyCode(invoiceGenVal.getCompanyCode());
										generateList.setTaxStatus(invoiceGenVal.getTaxStatus());
										
										generateList.setSubmitShortMlo(invoiceGenVal.getSubmitShortMlo());
										generateList.setSubmitMlo(invoiceGenVal.getSubmitMlo());
										generateList.setSubmitPayer(invoiceGenVal.getSubmitPayer());
										
										generateList.setsubmitShortPayer(invoiceGenVal.getSubmitShortPayer());
										generateList.setSubmitPol(invoiceGenVal.getSubmitPol());
										generateList.setSubmitPod(invoiceGenVal.getSubmitPod());
										
										generateList.setSubmitSlot(invoiceGenVal.getSubmitSlot());
										generateList.setSubmitShortSlot(invoiceGenVal.getSubmitShortSlot());
										generateList.setSubmitBlno(invoiceGenVal.getSubmitBlno());
										
										generateList.setSubmithidBlno(invoiceGenVal.getSubmitHidBlno());
										generateList.setQuotationNo(invoiceGenVal.getSubmitQuotationNo());
										generateList.setSailingDate(invoiceGenVal.getSubmitSailingDate());
										
										generateList.setCurrency(invoiceGenVal.getSubmitCurrency());
										generateList.setExRate(invoiceGenVal.getSubmitex_rate());
										generateList.setSubmitTranshipment(invoiceGenVal.getSubmitTranshipment());
										
										generateList.setQutoRemarks(invoiceGenVal.getSubmitQuotRemarks());
										generateList.setFlsRemarks(invoiceGenVal.getSubmitFLSRemarks());
										generateList.setsubmitDisableMode(invoiceGenVal.getSubmitDisableMode());
										
										generateList.setSubmitSubSlot(invoiceGenVal.getSubmitSubSlot());
										generateList.setSubmitLpo("");
										generateList.setQuoteCurrency(invoiceGenVal.getQuoteCurrency());
										generateList.setQuoteCurrencyExRate(invoiceGenVal.getQuoteCurrencyExRate());
										
										generateList.setRegenInvoiceNo(proformaInvoiceNo);


										ArrayList invoiceList = new ArrayList();
										List list1 = new ArrayList<>();
										
										invoiceList = proformaInvoiceGenerateDAOImpl.showListOfInvoices(generateList, createdBy, voyageNo,
												vesselName, invoiceGenVal.getCompanyCode(),
										list1,"M");
										
										if (!oldCreatedBy.isEmpty() && oldCreatedBy.get(0) != null) {
											jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_PROFORMA_INVOICE_CREATED_BY,
													new Object[] { oldCreatedBy.get(0), proformaInvoiceNo });
										}
										
										if(invoiceList.size() >0){
											
											int value = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_REGENERATED_PROFORMA_DTL,
													new Object[] {proformaInvoiceNo ,bookingDetailId });
											
										}
										
									}
									
									}catch (Exception e) {
		                             System.out.println("Invoice Error");
									}
									
									

									if (rowDtl != 0
											&& (!fpod.equals(pod) || (checkNullValue(shipment).trim().contains("CY") || checkNullValue(shipment).trim()
													.equals(BookingConstants.Shipment.FI_CY.displayName())))) {
										if (!checkTranshipmentDtlExsists(bookingDetailId)) {
											int tsCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TS_COUNT,new Object[]{bookingDetailId}, Integer.class);
											if(tsCount>0){
												/////If ts detail available already, updation is made
												Object[] paramsRequestDtl = new Object[] { mlo, pol, polSeq, podSeq, pod, slot, fpod, m20, m40, m45, d20, d40,
														d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40, odo20, odo40, oogi20, oogi40, flexi20, flexi40,
														totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, shipper,
														special,billingTerms, 1,subSlot,quotNo, bookingDetailId };
												rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_TRANSHIPMENT_REQUEST_DTL, paramsRequestDtl);	
											}else{
												String transhipmentDetailId = generateTranshipmentDetailId();
												String bookingRefDetailId = bookingDetailId;
												String transhipmentRequestDtlId = generateTransBookingDetailNo();
												BigDecimal pot1Seq = new BigDecimal(splitPod[0]);
												String pot1 = splitPod[1];
												Object[] transhipmentRequestPArams = new Object[] { transhipmentRequestDtlId, transhipmentDetailId,
														gettransBookingId, mlo, pol, polSeq, pot1, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40,
														oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40, odo20, odo40, oogi20, oogi40, flexi20, flexi40, totTues, weight,
														oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", shipper, "1", "1",
														"I", pot1Seq, "nosplit", createdBy, 1, 0, 6, 6, 6, slot, bookingRefDetailId, special,billingTerms, 1, null, subSlot ,quotNo };
												insertTranshipmentDtl(transhipmentRequestPArams);	
											}
										} else {
											String transhipmentDetailId = generateTranshipmentDetailId();
											String bookingRefDetailId = bookingDetailId;
											String transhipmentRequestDtlId = generateTransBookingDetailNo();
											BigDecimal pot1Seq = new BigDecimal(splitPod[0]);
											String pot1 = splitPod[1];
											Object[] transhipmentRequestPArams = new Object[] { transhipmentRequestDtlId, transhipmentDetailId,
													gettransBookingId, mlo, pol, polSeq, pot1, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40,
													oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40, odo20, odo40, oogi20, oogi40, flexi20, flexi40, totTues, weight,
													oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", shipper, "1", "1",
													"I", pot1Seq, "nosplit", createdBy, 1, 0, 6, 6, 6, slot, bookingRefDetailId, special,billingTerms, 1, null, subSlot, quotNo };
											insertTranshipmentDtl(transhipmentRequestPArams);
										}

									}
								} else if (totTues != calTotTeus) {
									jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_BOOKING_REQUEST_DETAIL_TOTAL_TEUS, new Object[] { im51, calTotTeus,
											createdBy, bookingDetailId });
								} else if ("Y".equals(approvedBy)) {
									jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_BOOKING_REQUEST_DETAIL_LOAD_LIST, new Object[] { im51, createdBy,
											bookingDetailId });
								}
								rsBean.setSuccess(true);

							}
						}
					} else {
						if (mloName != null && mloName != "") {

							
							mloName = (bookingRequest.get(i)).getMlo();
							String mlo = getMloId(mloName);
							String slotName = (bookingRequest.get(i)).getSlotShortName();
							String fpod = (bookingRequest.get(i)).getFpod();
							String slotshortName = (bookingRequest.get(i)).getSubslotShortName();
							String slot = getslotId(slotName);
					
							String subSlot = getsubSlotId(slotshortName);
			
							// pol
							String PolwithSeq = (bookingRequest.get(i)).getPol();
							String[] splitPol = PolwithSeq.split("-");
							String pol = splitPol[1];
							BigDecimal polSeq = new BigDecimal(splitPol[0]);
							String polSequence = polSeq.toString();
							// pod
							String PodwithSeq = (bookingRequest.get(i)).getPod();
							String[] splitPod = PodwithSeq.split("-");
							String pod = splitPod[1];
							
							bookingDetailId = generateBookingDetailNo(pol,pod);

							
							BigDecimal podSeq = new BigDecimal(splitPod[0]);
							int m20 = (bookingRequest.get(i)).getM20();
							int m40 = (bookingRequest.get(i)).getM40();
							int m45 = (bookingRequest.get(i)).getM45();
							int d20 = (bookingRequest.get(i)).getD20();
							int d40 = (bookingRequest.get(i)).getD40();
							int d45 = (bookingRequest.get(i)).getD45();
							int r20 = (bookingRequest.get(i)).getR20();
							int r40 = (bookingRequest.get(i)).getR40();
							int oog20 = (bookingRequest.get(i)).getOog20();
							int oog40 = (bookingRequest.get(i)).getOog40();
							int ri20 = (bookingRequest.get(i)).getRi20();
							int ri40 = (bookingRequest.get(i)).getRi40();
							int mh40 = (bookingRequest.get(i)).getMh40();
							int dh40 = (bookingRequest.get(i)).getDh40();
							int rh40 = (bookingRequest.get(i)).getRh40();
							int di20 = (bookingRequest.get(i)).getDi20();
							int di40 = (bookingRequest.get(i)).getDi40();
							int di45 = (bookingRequest.get(i)).getDi45();
							
							int mi20 = (bookingRequest.get(i)).getMi20();
							int mi40 = (bookingRequest.get(i)).getMi40();
							
							int odo20 = (bookingRequest.get(i)).getOdo20();
							int odo40 = (bookingRequest.get(i)).getOdo40();
							int oogi20 = (bookingRequest.get(i)).getOogi20();
							int oogi40 = (bookingRequest.get(i)).getOogi40();
							
							int totTues = (bookingRequest.get(i)).getTotTues();
							double weight = Math.round ((bookingRequest.get(i)).getWeight() * 1000.0) / 1000.0;
							
							int oogsl = 0;
							if (bookingRequest.get(i).getOogsl() != null) {

								oogsl = (bookingRequest.get(i)).getOogsl();
							} else {
								oogsl = 0;
							}

							String remarks = (bookingRequest.get(i)).getRemarks();
							String wo = (bookingRequest.get(i)).getWo();
							int flexi20 = (bookingRequest.get(i)).getFlexi20();
							int flexi40 = (bookingRequest.get(i)).getFlexi40();
							int IM51_20 = (bookingRequest.get(i)).getIm51_20();
							int IM51_40 = (bookingRequest.get(i)).getIm51_40();
							int im51 = (bookingRequest.get(i)).isDefaultcheckBoxId() ? 1 : 0;
							String special = bookingRequest.get(i).getSpecial();
							String stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase()
									: bookingRequest.get(i).getStackCode();
							String inCharge = (bookingRequest.get(i).getImCharge());
							String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
							String invoiceTo = getpayerToCode(invoiceToShort);
							String shipment = (bookingRequest.get(i).getShipment());
							String billingTerms = (bookingRequest.get(i).getBillingTerms());
							String quotNo = (bookingRequest.get(i).getQuotationNo());
							String shipper;
							int calTotTeus = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40
									+ flexi40 + IM51_40) * 2));
							if (totTues != calTotTeus) {
								totTues = calTotTeus;
							}
							String flag = "0";
							if (!fpod.equals(pod) || checkNullValue(shipment).trim().contains("CY")
									|| checkNullValue(shipment).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
								flag = "1";
							}
							
							if ("BA1000".equalsIgnoreCase(slot.trim())){
								shipper = mlo;
							}else{
								shipper = slot;
							}
								
							if(slot.equals("BA1000") && subSlot.equals("C00982")){
								String indianport="select count(*) count  from PORT_MASTER where COUNTRY_ID in ('C0017') and Port_code=? ";
								int polin = jdbcTemplate.queryForObject(indianport,new Object[]{pol}, Integer.class);
								int podin = jdbcTemplate.queryForObject(indianport,new Object[]{pod}, Integer.class);
								int fpodin = jdbcTemplate.queryForObject(indianport,new Object[]{fpod}, Integer.class);
								
								if(polin>0 && podin>0 && fpodin>0){
									//invoiceTo="P00026";
								}
								  
							}
							Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45,
									d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40,  flexi20, flexi40,
									totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", flag, shipper,
									createdBy, polSeq, podSeq, timeStampDate, special, im51,billingTerms, quotNo };
							int rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl);
							new BookingLog().logBookingDetail(paramsDtl, rowDtl, userlogDao, auditLogDao);
							String flBookDtlId = bookingDetailId;
							if (rowDtl > 0) {
								System.out.println(bookingDetailId);
								bookDtlList.add(bookingDetailId);
								String bookingRefDetailId = bookingDetailId;
								if (!fpod.equals(pod) || checkNullValue(shipment).trim().contains("CY")
										|| checkNullValue(shipment).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
									String transhipmentDetailId = generateTranshipmentDetailId();
									bookingDetailId = generateTransBookingDetailNo();
					
									String pot1 = splitPod[1];
									BigDecimal pot1Seq = new BigDecimal(splitPod[0]);

									Object[] paramsDtl1 = new Object[] { bookingDetailId, transhipmentDetailId, gettransBookingId, mlo, pol, polSeq,
											pot1, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
											di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack,
											inCharge, invoiceTo, shipment, "P", shipper, "1", "1", "I", pot1Seq, "nosplit", createdBy, 1, 0, 6, 6, 6,
											slot, bookingRefDetailId, special,billingTerms, 1, null, subSlot,quotNo };
									rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl1);

									sendMail(vesselId, voyageNo, pol, pot1, fpod);

								}
							}
							if(CommonExcelUtils.checkEmptyString(bookingRequest.get(i).getBookingDetailId()).startsWith("D")){
								jdbcTemplate.update(ProvBookingRequestQueryUtil.SUPDATE_DRAFT_BOOK_REQUEST,bookingRequest.get(i).getBookingDetailId());	
							}
							
							billingTerms=CommonExcelUtils.checkEmptyString(billingTerms);
							BookingRequestResultBean quotationCheckBean = checkifQuotationExists(mlo, pol,pod, fpod,voyageNo,polSequence,serviceId,flBookDtlId); 
							boolean quotation = quotationCheckBean.isQuotationStatus();
							String quotationNo = quotationCheckBean.getQuotationNo() != null ? quotationCheckBean.getQuotationNo() : "-";
							if(!quotation && slotName.equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced") ){
								String sailDate = "";
								String containerSpecialCond = " ";
								try{
									sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));BookingRequestResultBean beanContainer = new BookingRequestResultBean();
									beanContainer = checkSpecialContainer(bookingDetailId);
									if (beanContainer.isBookingContainerSpecialCondition()) {
										containerSpecialCond = beanContainer.getBookingContainerSpecial();
									}
									quotMail = checkOneOffSpecialDoubleBookings(quotMail, pol, pod, fpod, serviceId, mloName, slotName, slotshortName, sailDate, containerSpecialCond, special, billingTerms, "1", "", totTues, quotationNo);
									//String noQuotDtls=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond;
									//quotMail.add(noQuotDtls);
								}catch(Exception e){
									e.printStackTrace();
								}
							}
							if (quotation && slotName.equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced")) {
								BookingRequestResultBean bean = new BookingRequestResultBean();
								bean = checkifQuotationSurchargeMissing(bookingDetailId);
								if (bean.isSuccess()) {
									String sailDate = "";
									String containerSpecialCond = " ";
									try{
										sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));BookingRequestResultBean beanContainer = new BookingRequestResultBean();
										beanContainer = checkSpecialContainer(bookingDetailId);
										if (beanContainer.isBookingContainerSpecialCondition()) {
											containerSpecialCond = beanContainer.getBookingContainerSpecial();
										}
									}catch(Exception e){
										e.printStackTrace();
									}
									quotMissngSurchrgMail = checkOneOffSpecialDoubleBookings(quotMissngSurchrgMail, pol, pod, fpod, serviceId, mloName, slotName, slotshortName, sailDate, containerSpecialCond, special, billingTerms, "2", bean.getRemarks(), totTues, quotationNo);
									//String quotWithMissingSurchrgDtls = serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+bean.getRemarks()+"~"+containerSpecialCond;
									//quotMissngSurchrgMail.add(quotWithMissingSurchrgDtls);

								}
							}
							
							if( (invoiceTo==null || invoiceTo.isEmpty() ||invoiceTo.equalsIgnoreCase("")) && slotName.equalsIgnoreCase("MARSALINER") && slotshortName.equalsIgnoreCase("MARSALINER")
									&& !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP") && !billingTerms.equalsIgnoreCase("Not to be Invoiced") ){
								String sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,pol,polSequence }, String.class));
								int payercheck=jdbcTemplate.queryForObject(BookingRequestQueryUtil.PAYER_CHECK,new Object[]{pol,fpod,mlo},Integer.class);
								if(payercheck>1){
									String payerMissingMailDtls = serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~" ;
									payerMissingMail.add(payerMissingMailDtls);
									error=error+"Multiple Payer available for MLO,POL,FPOD"+mloName+"~"+pol+"~"+fpod+". Please select invoice To!";
								}

							}
							
							if (isPurchaeVoyage) {
								purchaseQuoteset.add(voyageNo+"~"+PolwithSeq+"~"+pod+"~"+mlo);
							}
							
							if(billingTerms.equalsIgnoreCase("Not to be Invoiced") ){
								//String inv=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotshortName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+voyageNo;
								String inv=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotshortName+"~"+slotshortName+"~"+"~"+createdBy+"~"+bookingDate+"~" +(pod.equals(fpod) ? "NO" : "YES")+"~"+voyageNo;
								System.out.println(inv);
								ntTobInvoiced.add(inv);
							}

							if(getmloType(mloName) > 0){
								if (invoiceTo != null && !invoiceTo.isEmpty()) {
									String crdCus=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotshortName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ polSeq +"~"+ podSeq +"~"+ totTues +"~"+ invoiceTo +"~" +createdBy +"~"+ bookingDate;
									creditCustomer.add(crdCus);
								} else {
									String crdCuswoPayer=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotshortName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ polSeq +"~"+ podSeq +"~"+ totTues +"~" +createdBy +"~"+ bookingDate;
									creditCustomerWOPayer.add(crdCuswoPayer);								
								}
							}
						}
						

					}
					// }
				
				}else{
					error=error+"Not To Be Invoice Record not saved!. Please Contact PIC."+(bookingRequest.get(i)).getMlo();
				}
			}
			rsBean.setSuccess(true);
			rsBean.setMessage(error);
			System.out.println("LIST-----"+bookDtlList+"---------");
			rsBean.setDetailIdList(bookDtlList);
			if(quotMail.size() > 0 || quotMissngSurchrgMail.size() > 0){
				sendQuotationMailNtExist(quotMail,quotMissngSurchrgMail,createdBy,voyageNo);
			}
			if(purchaseQuoteset.size() > 0){
				sendPurchaseQuoteMail(purchaseQuoteset);
			}
			if(ntTobInvoiced.size()>0){
				sendNotToBeInvoice(ntTobInvoiced,createdBy,voyageNo);
			}
			if(payerMissingMail.size()>0){
				sendwithoutpayermail(payerMissingMail,createdBy,voyageNo);
			}
			
			if(creditCustomer.size() > 0){
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							//sendCreditCustomerLimit(creditCustomer,createdByNew,voyageNoNew);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
			}

			if(creditCustomerWOPayer.size() > 0){
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							//sendCreditCustomerWOPayer(creditCustomerWOPayer,createdByNew,voyageNoNew);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
			}
//			System.out.println("booking update end "+LocalDateTime.now());
		} catch (Exception e) {
			rsBean.setSuccess(false);
			//LOGGER.error("Error in Update Booking Request", e);
			e.printStackTrace();
		}
		return rsBean;
	}

	public boolean isEditBookingRequestDetailExist(String bookingRequestNo) {
		boolean isAvailable = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String upperbookingRequest = bookingRequestNo.toUpperCase();
		try {
			int rows = jdbcTemplate.queryForInt(BookingRequestQueryUtil.IS_AVILABLE_BOOKING_DETAIL + "'" + upperbookingRequest + "'");

			if (rows >= 1)
				isAvailable = true;
			else
				isAvailable = false;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return isAvailable;

	}

	@Override
	public List getPriorityLoading(String vesselId, String voyageId, String sectorId, String bookingReqDt,String tablName) throws Exception {

		//String serviceId = "";
		long serviceId = 0;
		BigDecimal totalCapacity;
		BigDecimal totalWeight ;
		List<BookingRequestHeader> priorityList = null;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				//serviceId = String.valueOf(row.get("SERVICE_ID"));
				serviceId = (Long) row.get("SERVICE_ID");
				totalCapacity = new BigDecimal(String.valueOf(row.get("TOTAL_CAPACITY")));
				totalWeight = new BigDecimal(String.valueOf(row.get("TOTAL_WEIGHT")));
				
			//	 totalCapacity =Integer.parseInt(String.valueOf(row.get("TOTAL_CAPACITY")));
				// totalWeight =Integer.parseInt(String.valueOf(row.get("TOTAL_WEIGHT")));
				 //   totalWeight = BigDecimal.valueOf((Integer) row.get("TOTAL_WEIGHT"));
			}

		//	if (serviceId != "") {
				
				priorityList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VOYAGE_PRIORITYLOADING, new BeanPropertyRowMapper<>(
						BookingRequestHeader.class), new Object[] { voyageId, bookingReqDt, bookingReqDt });
				if(priorityList.size() == 0){
					priorityList = jdbcTemplate.query(BookingRequestQueryUtil.GETPRIORITYLOADING, new BeanPropertyRowMapper<>(
							BookingRequestHeader.class), new Object[] {serviceId , bookingReqDt, bookingReqDt });	
			//	}
			}

			getPriorityAllocationList(priorityList, vesselId, voyageId,tablName);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return priorityList;

	}

	@Override
	public List getAllocationTeus(String vesselId, String voyage, String sectorId, String bookingReqDt,String tablName) throws Exception {

		Integer serviceId = 0;
		BigDecimal totalCapacity = null, totalWeight = null;
		List<BookingRequestHeader> allocationList = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = Integer.valueOf(String.valueOf(row.get("SERVICE_ID")));
				
				totalCapacity = new BigDecimal(String.valueOf(row.get("TOTAL_CAPACITY")));
				totalWeight = new BigDecimal(String.valueOf(row.get("TOTAL_WEIGHT")));
			}

		//	if (serviceId != "") {
				/*allocationList = jdbcTemplate.query(BookingRequestQueryUtil.GETALLOCATIONTEUS, new BeanPropertyRowMapper<BookingRequestHeader>(
						BookingRequestHeader.class), new Object[] { bookingReqDt, vesselId, voyage, bookingReqDt, voyage, bookingReqDt });*/
				allocationList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VOYAGE_ALLOCATION_LOADING, new BeanPropertyRowMapper<>(
						BookingRequestHeader.class), new Object[] { voyage, bookingReqDt });
				if(allocationList.size() == 0){
					allocationList = jdbcTemplate.query(BookingRequestQueryUtil.GET_SERVICE_ALLOCATION_LOADING, new BeanPropertyRowMapper<>(
							BookingRequestHeader.class), new Object[] { bookingReqDt ,serviceId });	
				//}
			}
			allocationList = checkVesselAllocationList(allocationList, totalCapacity, totalWeight, vesselId, voyage,tablName);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return allocationList;
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String VoyageId) {
		String vesselCapacity = "", portSequence = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(BookingRequestQueryUtil.GETVESSELCAPACITY,
					new Object[] { VoyageId, pol, pod });
			for (Map row : rows1) {
				vesselCapacity = String.valueOf(row.get("avaialable"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}
		return vesselCapacity;

	}

	@Override
	public List getstack() {
		List stackList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(!userDetails.isAgent()){
				////not agent
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			}else{
				////for agents
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
				//rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK_AGENT+" order by code asc");
			}
			for (Map row : rows) {
				BookingRequest bean = new BookingRequest();
				bean.setStackCode((String) row.get("code"));
				bean.setStackDescription((String) row.get("description"));
				stackList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}

	@Override
	public List getstackAll() {
		List stackList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			for (Map row : rows) {
				BookingRequest bean = new BookingRequest();
				bean.setStackCode((String) row.get("code"));
				bean.setStackDescription((String) row.get("description"));
				stackList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}
	
	@Override
	public List fetchpayerCode(String mloShortName) {
		List payerList = new ArrayList();
		String invoiceshort = null;
		String mloCode = getMloId(mloShortName);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.PAYER_CODE, new Object[] { mloCode });

			for (Map row : rows) {
				BookingRequest bean = new BookingRequest();
				bean.setInvoiceTo((String) row.get("payer_id"));
				String invoiceToCode = (String) row.get("payer_id");
				if (invoiceToCode != null || invoiceToCode != "") {
					invoiceshort = getShort(invoiceToCode);
				}
				bean.setInvoiceToShort(invoiceshort);
				bean.setMlo((String) row.get("MLO_CODE"));
				bean.setMloshort((String) row.get("MLO_SHORT_NAME"));

				payerList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return payerList;

	}

	@Override
	public List<String> fetchpayer(String mloShortName) {
		List<String> payerList = new ArrayList<>();
		// String mloCode = getMloId(mloShortName);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.SELECT_PAYER_CODE, new Object[] { mloShortName });

			for (Map<String, Object> row : rows) {
				if (row.get("payerid") != null) {
					String payer = (String) row.get("payerid");
					payerList = Arrays.asList(StringUtils.commaDelimitedListToStringArray(payer));
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return payerList;
	}
	
	@Override
	public List<String> getPayer() {
	    List<String> payerList = new ArrayList<>();
	    try {
	        payerList = jdbcTemplate.queryForList(BookingRequestQueryUtil.PAYER_List, String.class);
	    } catch (DataAccessException e) {
	        // LOGGER.error("Error in fetching global payerList", e);
	    }
	    return payerList;
	}

	@Override
	public List<String> fetchpayerCodePOD(String pol, String pod, String mloShortName, String bookDtlID) {
		List<String> payerList = new ArrayList<>();
		// String mloCode = getMloId(mloShortName);
		try {
			String polOnly = null, podOnly = null;
			String[] splitPol;
			String[] splitPod;
			if (pol.contains("-")){
				splitPol = pol.split("-");
				polOnly = splitPol[1];
			} else {
				polOnly = pol;
			}
			if (pod.contains("-")){
				splitPod = pod.split("-");
				podOnly = splitPod[1];
			} else {
				podOnly = pod;
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.SELECT_PAYER_CODE_POD, new Object[] { polOnly, podOnly , mloShortName, bookDtlID });

			for (Map<String, Object> row : rows) {
				if (row.get("payerid") != null) {
					String payer = (String) row.get("payerid");
					payerList = Arrays.asList(StringUtils.commaDelimitedListToStringArray(payer));
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return payerList;
	}

	@Override
	public void uploadFile(MultipartFile file) {
		ArrayList<BookingRequest> lbookingRequest = new ArrayList<>();
		BookingRequestHeader objheader = new BookingRequestHeader();
		BookingRequest objbooking;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		Sheet sheet = null;
		Row row;
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				sheet = workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				sheet = workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else {
				System.out.println("Not a valid file format");
			}

			int rowCnt = 0;
			/*
			 * row = sheet.getRow(0); Cell bookingDate = row.getCell((short) 1);
			 * bookingDate.getStringCellValue();
			 * objheader.setBookReqDt(bookingDate.getStringCellValue());
			 */
			row = sheet.getRow(0);
			Cell vesselName = row.getCell((short) 1);
			vesselName.getStringCellValue();
			objheader.setVesselName(vesselName.getStringCellValue());
			row = sheet.getRow(1);
			Cell voyageName = row.getCell((short) 1);
			voyageName.getStringCellValue();
			objheader.setVoyageNo(voyageName.getStringCellValue());
			row = sheet.getRow(2);
			Cell sector = row.getCell((short) 1);
			sector.getStringCellValue();
			objheader.setSectorName(sector.getStringCellValue());
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				rowCnt += 1;
				if (rowCnt > 4) {
					Iterator<Cell> cellIterator = row.cellIterator();
					objbooking = new BookingRequest();
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						switch (cell.getCellType()) {
						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								objbooking.setMlo(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 1) {
								objbooking.setPol(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 2) {
								objbooking.setPod(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 3) {
								objbooking.setSlot(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 28) {
								objbooking.setRemarks(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 30) {
								objbooking.setStackCode(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 31) {
								objbooking.setImCharge(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 32) {
								objbooking.setInvoiceTo(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 33) {
								objbooking.setShipment(cell.getStringCellValue().trim());
							}
							else if (cell.getColumnIndex() == 29) {
								objbooking.setWo(cell.getStringCellValue());
							}
							break;
						case Cell.CELL_TYPE_NUMERIC:
							if (cell.getColumnIndex() == 4) {
								objbooking.setM20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 5) {
								objbooking.setM40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 6) {
								objbooking.setM45((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 7) {
								objbooking.setD20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 8) {
								objbooking.setD40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 9) {
								objbooking.setD45((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 10) {
								objbooking.setR20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 11) {
								objbooking.setR40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 12) {
								objbooking.setOog20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 13) {
								objbooking.setOog40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 14) {
								objbooking.setRi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 15) {
								objbooking.setRi40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 16) {
								objbooking.setMh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 17) {
								objbooking.setDh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 18) {
								objbooking.setRh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 19) {
								objbooking.setDi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 20) {
								objbooking.setDi40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 21) {
								objbooking.setMi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 22) {
								objbooking.setMi40((int) cell.getNumericCellValue());
							} /*
							 * else if (cell.getColumnIndex() == 23) {
							 * objbooking.setFlexi((int)
							 * cell.getNumericCellValue()); } else if
							 * (cell.getColumnIndex() == 24) {
							 * objbooking.setIm51((int)
							 * cell.getNumericCellValue()); }
							 */else if (cell.getColumnIndex() == 25) {
								objbooking.setTotTues((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 26) {
								objbooking.setWeight((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 27) {
								objbooking.setOogsl((int) cell.getNumericCellValue());
							} 

							break;
						}
					}

					lbookingRequest.add(objbooking);

				}
				objheader.setBookingExcel(lbookingRequest);
			}
			exportDataToDB(objheader);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void exportDataToDB(BookingRequestHeader objheader) {

		List<BookingRequest> bookingRequest = objheader.getBookingExcel();
		try {
			String bookingDate = "25/08/2015";
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
			String bookingRequestNo = generateBookingRequestNo();
			String type = "BOOKING";
			String mode = "A";
			/* String bookingDate = "2015-08-25 00:00:00.0"; */
			String vesselName = objheader.getVesselName();
			String voyageNo = objheader.getVoyageNo();
			String vesselCode = getvesselCode(vesselName);
			String serviceId = objheader.getSectorName();
			// String sectorCode = getservicecode(serviceName);
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };
			Object[] params = new Object[] { bookingRequestNo, timeStampDate, vesselCode, voyageNo, serviceId, type, mode, "e004" };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params, types);
			for (int i = 0; i < objheader.getBookingExcel().size(); i++) {
				String mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					String mlo = getMloId(mloName);
					String slotCode = (bookingRequest.get(i)).getSlot();
					String slot = getslotId(slotCode);
		
					// pol
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String[] splitPol = PolwithSeq.split("-");
					String pol = splitPol[1];
					
					BigDecimal polSeq = new BigDecimal(splitPol[0]);
					// pod
					String PodwithSeq = (bookingRequest.get(i)).getPod();
					String[] splitPod = PodwithSeq.split("-");
					String pod = splitPod[1];
					
					String bookingDetailId = generateBookingDetailNo(pol,pod);
					
					BigDecimal podSeq = new BigDecimal(splitPod[0]);
					int m20 = (bookingRequest.get(i)).getM20();
					int m40 = (bookingRequest.get(i)).getM40();
					int m45 = (bookingRequest.get(i)).getM45();
					int d20 = (bookingRequest.get(i)).getD20();
					int d40 = (bookingRequest.get(i)).getD40();
					int d45 = (bookingRequest.get(i)).getD45();
					int r20 = (bookingRequest.get(i)).getR20();
					int r40 = (bookingRequest.get(i)).getR40();
					int oog20 = (bookingRequest.get(i)).getOog20();
					int oog40 = (bookingRequest.get(i)).getOog40();
					int ri20 = (bookingRequest.get(i)).getRi20();
					int ri40 = (bookingRequest.get(i)).getRi40();
					int mh40 = (bookingRequest.get(i)).getMh40();
					int dh40 = (bookingRequest.get(i)).getDh40();
					int rh40 = (bookingRequest.get(i)).getRh40();
					int di20 = (bookingRequest.get(i)).getDi20();
					int di40 = (bookingRequest.get(i)).getDi40();
					
					int di45 = (bookingRequest.get(i)).getDi45();
					
					int mi20 = (bookingRequest.get(i)).getMi20();
					int mi40 = (bookingRequest.get(i)).getMi40();
					
					int odo20 = (bookingRequest.get(i)).getOdo20();
					int odo40 = (bookingRequest.get(i)).getOdo40();
					int oogi20 = (bookingRequest.get(i)).getOogi20();
					int oogi40 = (bookingRequest.get(i)).getOogi40();
					
					/* nt flexi = (bookingRequest.get(i)).getFlexi(); */
					int flexi20 = (bookingRequest.get(i)).getFlexi20();
					int flexi40 = (bookingRequest.get(i)).getFlexi40();
					int IM51_20 = (bookingRequest.get(i)).getIm51_20();
					int IM51_40 = (bookingRequest.get(i)).getIm51_40();
					String special = bookingRequest.get(i).getSpecial();
					int totTues = (bookingRequest.get(i)).getTotTues();
					double weight = Math.round ((bookingRequest.get(i)).getWeight() * 1000.0) / 1000.0;
					int oogsl = (bookingRequest.get(i)).getOogsl() != null ? (bookingRequest.get(i)).getOogsl() : 0;
					String remarks = (bookingRequest.get(i)).getRemarks();
					String wo = (bookingRequest.get(i)).getWo();
					String woNum = String.valueOf(wo);
					/* int IM51 = (bookingRequest.get(i)).getIm51(); */
					String stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase()
							: bookingRequest.get(i).getStackCode();
					String inCharge = (bookingRequest.get(i).getImCharge());
					String invoiceTo = (bookingRequest.get(i).getInvoiceTo());
					String shipment = (bookingRequest.get(i).getShipment());
					String shipper;
					if ("BA1000".equals(slotCode))
						shipper = mlo;
					else
						shipper = slotCode;
					/*
					 * int[] typesDtl = new int[] { Types.VARCHAR,
					 * Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					 * Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.INTEGER, Types.INTEGER,
					 * Types.INTEGER, Types.VARCHAR, Types.VARCHAR,
					 * Types.INTEGER, Types.VARCHAR, Types.VARCHAR,
					 * Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					 * Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
					 * Types.INTEGER };
					 */
					Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, slotCode, m20, m40, m45, d20, d40, d45,
							r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40, odo20, odo40,oogi20, oogi40,  flexi20, flexi40, totTues, weight, oogsl,
							remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", shipper, "e016", polSeq, podSeq, special,null,null };
					int rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl);
				} else {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getvesselCode(String vesselName) {

		String vesselId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_VESSEL_CODE, new Object[] { vesselName });
			vesselId = (String) bookingReq.get("VESSEL_CODE");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}

		return vesselId;

	}

	@Override
	public BookingRequestResultBean getMoves(MovesBean movesObj) {
		BookingRequestResultBean obj = new BookingRequestResultBean();
		List<String> portsList = movesObj.getPolListhands();
		String voyageNo = movesObj.getVoyageNo();
		Map movesMap = new HashMap<String, List<Integer>>();
		movesMap.put("portIds", portsList);
		movesMap.put("voyageNo", voyageNo);
		List<Map<String, Object>> deptIdRows = namedParameterJdbcTemplate.queryForList(BookingRequestQueryUtil.GET_TOTAL_MOVES, movesMap);
		obj.setMovescal(deptIdRows);

		return obj;
	}

	// get port split utilized tables
	String whereCond;

	private Object rows;

	@Override
	public BookingRequestResultBean getSplitPortDetails(BookingRequestDTO objWholeData) {

		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
		BookingSummaryDto bkSummary;
		whereCond = searchForReport(objWholeData);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME , D.book_req_id  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}
			
			bkSummary.setSum20 (BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40 (BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues (BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
/*			bkSummary.setSum40((BigDecimal) row.get("T40"));
			bkSummary.setTotaltues((BigDecimal) row.get("TOTAL_TUES"));*/
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		BookingRequestResultBean bkrs = new BookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}

	private String searchForReport(BookingRequestDTO bookingRequest) {
		String whereCond = "voyage_no='" + bookingRequest.getBookingRequestHeader().getVoyageNo() + "'";
		whereCond = whereCond + "and D.book_req_id  = '" + bookingRequestNo + "'";

		return whereCond;
	}

	public String getmloName(String slotCode) {

		String slotShort = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotShort;

	}

	@Override
	public BookingRequestResultBean checkAvailVoyage(String vesselId, String voyageNo, boolean isAgent, String portList) {
		BookingRequestResultBean objBooking = new BookingRequestResultBean();
		String bookingRequestId;
		int rowCount = jdbcTemplate.queryForInt(BookingRequestQueryUtil.checkAvailVoyage, vesselId, voyageNo);

		if (rowCount > 0) {
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.getReqId, new Object[] { vesselId, voyageNo });
				bookingRequestId = (String) bookingReq.get("BOOK_REQ_ID");
				try {

					objBooking = editBookingRequest(bookingRequestId, isAgent, portList,0);
					objBooking.setPortsSplitInitialList(getSplitPortDetails(bookingRequestId));
				} catch (CustomException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} catch (EmptyResultDataAccessException e) {

			}

		}

		return objBooking;
	}

	@Override
	public HashMap<String, String> getCustomer() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_MLO);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_CODE")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public List<HashMap<String, String>> getPort(String vessel, String voyage) {
		List<HashMap<String, String>> list = new ArrayList<>();
		HashMap<String, String> map = new HashMap<>();
		HashMap<String, String> portseq = new HashMap<>();
		HashMap<String, String> portmaseq = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL, new Object[] { voyage });

			for (Map row : rows) {

				map.put(String.valueOf(row.get("from_port_id")).trim(), String.valueOf(row.get("from_port_id")).trim());
				portseq.put(String.valueOf(row.get("Port_sequence")).trim(), String.valueOf(row.get("Port_sequence")).trim());
				portmaseq.put(String.valueOf(row.get("Port_sequence")).trim(), String.valueOf(row.get("from_port_id")).trim());

			}

			list.add(map);
			list.add(portseq);
			list.add(portmaseq);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return list;
	}

	@Override
	public List<HashMap<String, String>> getPodPort(String vessel, String voyage) {
		List<HashMap<String, String>> list = new ArrayList<>();
		HashMap<String, String> map = new HashMap<>();
		HashMap<String, String> portseq = new HashMap<>();
		HashMap<String, String> portmaseq = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD, new Object[] { voyage });

			for (Map row : rows) {

				map.put(String.valueOf(row.get("from_port_id")), String.valueOf(row.get("from_port_id")));
				portseq.put(String.valueOf(row.get("Port_sequence")), String.valueOf(row.get("Port_sequence")));
				portmaseq.put(String.valueOf(row.get("Port_sequence")), String.valueOf(row.get("from_port_id")));

			}

			list.add(map);
			list.add(portseq);
			list.add(portmaseq);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return list;
	}

	@Override
	public HashMap<String, String> getStack() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(!userDetails.isAgent()){
				////not agent
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			}else{
				////for agents
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK_AGENT+" order by code asc");
			}
			
			for (Map row : rows) {

				map.put(String.valueOf(row.get("code")), String.valueOf(row.get("code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getStackAll() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			
			for (Map row : rows) {

				map.put(String.valueOf(row.get("code")), String.valueOf(row.get("code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getSlot() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SLOT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_CODE")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getsubSlot() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SUB_SLOT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("slotShortName")), String.valueOf(row.get("slot")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public boolean isOverwriteable(BookingRequestHeader bean,String polKey) {
		boolean isOverWriteable = true;
		int loadingCount = 0;
		int subLegCount = 0;
		try {
			String[] pol = polKey.split("~");
			for(int i=0;i<pol.length;i++){
				String[] prt = pol[i].split("-");
				loadingCount = jdbcTemplate.queryForInt(BookingRequestQueryUtil.LOADING_COUNT,prt[0],Integer.parseInt(prt[1]), bean.getVoyageNo());
				if (loadingCount == 0) {
					subLegCount = jdbcTemplate.queryForInt(BookingRequestQueryUtil.SUB_LEG_COUNT,prt[0],Integer.parseInt(prt[1]), bean.getVoyageNo());
					if (subLegCount > 0){
						isOverWriteable = false;
						break;
					}
				} else {
					isOverWriteable = false;
					break;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isOverWriteable;
	}

	@Override
	public String InsertUploadData(BookingRequestHeader bean, boolean isOverWriteable, String polKey) {
		String alertmsg = "";
		String flag = "0";
		String fpod = "";
		String pod = "";
		String slot = "";
		String error = "";
		List<String> quotMail = new ArrayList<>();
		List<String> quotMissngSurchrgMail =new ArrayList<>();
		List<String> payerMissingMail =new ArrayList<>();
		Timestamp timeStampDate = new Timestamp(new Date().getTime());
		String trashipmentrequentno = "";
		Set<String> purchaseQuoteset = new HashSet<>();
		Set<String> errospq = new HashSet<>();
		Boolean tpPqCheck = false;
		final List<String> creditCustomer =new ArrayList<>();
		final List<String> creditCustomerWOPayer =new ArrayList<>();
		final String voyageNo = bean.getVoyageNo();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String bookingRequestNo = "";
			String shipmenthdr = "";

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { bean.getVesselId(), bean.getVoyageNo() });
			boolean isPurchaeVoyage = purcahseQuoteConfirmation(bean.getVoyageNo());

			for (Map row : rows) {
				bookingRequestNo = checkNullValue(String.valueOf(row.get("BOOK_REQ_ID")));
			}
			
			for (BookingRequest list : bean.getDetailData()) {
				String mloScode = "";
				if (isPurchaeVoyage) {
					if (list.getMlo() != null && !list.getMlo().isEmpty()) {
						mloScode = getMloId(list.getMlo());
					}
					purchaseQuoteset.add(bean.getVoyageNo() + "~" + list.getPolSequence() + "-" + list.getPol() + "~" + list.getPod() + "~" + mloScode);
				}
			}

			if (purchaseQuoteset.size() > 0) {
				errospq = sendPurchaseQuoteMail(purchaseQuoteset);
			}
			if (errospq != null && !errospq.isEmpty()) {
				tpPqCheck = (getVoyageType(bean.getVoyageNo())).equals("T") ? true : false;
			}
			if (!tpPqCheck) {
				if (isOverWriteable) {
					System.out.println("Booking - overwrite delete" + bean.getVoyageNo() + "-" + polKey + userId);
					// deleteBookingForVoyage(bean.getVoyageNo());
					/* String proformaInvoiceBookdtlID = checkProformaExist(bean.getVoyageNo(), polKey, userDetails);
					if (proformaInvoiceBookdtlID != null && !proformaInvoiceBookdtlID.isEmpty()) {
						error=error+" "+proformaInvoiceBookdtlID;
					    // Abort further processing since proforma exists
						return error;
					} else { */
						deleteBookingForVoyagePol(bean.getVoyageNo(), polKey, userDetails);
					/* } */
				}
				if (bookingRequestNo.isEmpty()) {
					bookingRequestNo = generateBookingRequestNo();

					jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER,
							new Object[] { bookingRequestNo, bean.getVesselId(), bean.getVoyageNo(), bean.getSectorId(), "BOOKING", "A", userId, null });
				}

				for (BookingRequest list : bean.getDetailData()) {
					shipmenthdr = list.getShipment();
					if (!checkNullValue(list.getFpod()).equalsIgnoreCase(checkNullValue(list.getPod())) || checkNullValue(shipmenthdr).trim().contains("CY")
							|| checkNullValue(shipmenthdr).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
						fpod = list.getFpod();
						pod = list.getPod();
						slot = list.getSlot();
						break;
					}

				}
				int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforT, new Object[] { bean.getVesselId(), bean.getVoyageNo() }, Integer.class);

				if (rowCount > 0) {

					trashipmentrequentno = jdbcTemplate
							.queryForObject(BookingRequestQueryUtil.getTRansReqId, new Object[] { bean.getVesselId(), bean.getVoyageNo() }, String.class);
				}

				else if ((!fpod.isEmpty() && !pod.isEmpty() && !fpod.equalsIgnoreCase(pod)) || checkNullValue(shipmenthdr).trim().contains("CY")
						|| checkNullValue(shipmenthdr).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
					flag = "1";
					trashipmentrequentno = generateTranshipmentBookingNo();

					jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR,
							new Object[] { trashipmentrequentno, timeStampDate, bean.getVesselId(), bean.getVoyageNo(), bean.getSectorId(), "BA1000", "TRANSBOOKING", 1, "A",
									userId });

				}

				for (BookingRequest list : bean.getDetailData()) {
					 if (list.getBillingTerms()==null) {
						 list.setBillingTerms("");
						} 
					if( (list.getBillingTerms()!=null && !list.getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) || (userDetails.getUserId().matches("E046|E367|M001") && list.getBillingTerms()!=null && list.getBillingTerms().equalsIgnoreCase("Not to be Invoiced"))){


						int creditCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_LIMIT_OF_MLO_POLPOD,
								new Object[] { getMloId(list.getMlo()), list.getPol(), list.getPod() }, Integer.class);
						// creditCount = creditCount!=0 ?
						// jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_LIMIT_OF_MLO_POL
						// ,new Object[]{getMloId(list.getMlo()),list.getPol()},
						// Integer.class) : 0 ;
						if (creditCount> 0) {
							alertmsg = alertmsg.isEmpty() ? alertmsg : alertmsg + ",Payer limit exceeded for MLO-" + list.getMlo();
						}
							String mloCode = "";
							String countrypol =list.getPol();

							String bookingDetailId = generateBookingDetailNo(countrypol,list.getPod());
							String shipper = "";
							String slotCode = "";
							String subSlot = "";
							pod = list.getPod();
							fpod = list.getFpod();
							int polseq = list.getPolSequence();
							String polSequence = String.valueOf(polseq);
							flag = "0";
							if ((!checkNullValue(fpod).isEmpty() && !checkNullValue(pod).isEmpty() && !checkNullValue(fpod).equalsIgnoreCase(pod))
									|| checkNullValue(list.getShipment()).trim().contains("CY")
									|| checkNullValue(list.getShipment()).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
								flag = "1";
							}
							String pot1 = list.getPod();

							if (list.getMlo() != null && !list.getMlo().isEmpty()) {
								mloCode = getMloId(list.getMlo());
							}
							slotCode = getslotId(list.getSlot());
							subSlot = getsubSlotId(list.getSubslotShortCode());
							if ("BA1000".equals(slotCode)) {
								shipper = mloCode;
							} else {
								shipper = slotCode;
							}

							int total_tues = (list.getM40() + list.getM45() + list.getD40() + list.getD45() + list.getR40() + list.getOog40() + list.getRi40() + list.getFlexi40() + list
									.getIm51_40())
									* 2
									+ (list.getM20() + list.getD20() + list.getR20() + list.getOog20() + list.getOogsl() + list.getRi20() + list.getFlexi20() + list.getIm51_20());

							Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, mloCode, list.getPol(), list.getPod(), list.getFpod(), slotCode, subSlot,
									list.getM20(), list.getM40(), list.getM45(), list.getD20(), list.getD40(), list.getD45(), list.getR20(), list.getR40(), list.getOog20(),
									list.getOog40(), list.getRi20(), list.getRi40(), list.getMh40(), list.getDh40(), list.getRh40(), list.getDi20(), list.getDi40(), list.getDi45(),
									list.getMi20(), list.getMi40(), list.getOdo20(), list.getOdo40(), list.getOogi20(), list.getOogi40(), list.getFlexi20(), list.getFlexi40(),
									total_tues, list.getWeight(), list.getOogsl(), list.getRemarks(), list.getWo(), list.getIm51_20(), list.getIm51_40(), list.getStack(),
									list.getImCharge(), list.getInvoiceTo(), list.getShipment(), "P", flag, shipper, userId, list.getPolSequence(), list.getPodSequence(),
									timeStampDate, list.getSpecial(), null, list.getBillingTerms() };
							jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramDtl);
							jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_MODE_BOOKING_REQUEST_DETAIL, new Object[] {"U",bookingDetailId});
							if ((!checkNullValue(fpod).isEmpty() && !checkNullValue(pod).isEmpty() && !checkNullValue(fpod).equalsIgnoreCase(pod))
									|| checkNullValue(list.getShipment()).trim().contains("CY")
									|| checkNullValue(list.getShipment()).trim().equals(BookingConstants.Shipment.FI_CY.displayName())) {
								String transhipmentDetailId = generateTranshipmentDetailId();
								String transDetailId = generateTransBookingDetailNo();

								jdbcTemplate.update(
										TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL,
										new Object[] { transDetailId, transhipmentDetailId, trashipmentrequentno, mloCode, list.getPol(), list.getPolSequence(), pot1, null, null,
												null, list.getFpod(), list.getM20(), list.getM40(), list.getM45(), list.getD20(), list.getD40(), list.getD45(), list.getR20(),
												list.getR40(), list.getOog20(), list.getOog40(), list.getRi20(), list.getRi40(), list.getMh40(), list.getDh40(), list.getRh40(),
												list.getDi20(), list.getDi40(), list.getDi45(), list.getMi20(), list.getMi40(), list.getOdo20(), list.getOdo40(), list.getOogi20(),
												list.getOogi40(), list.getFlexi20(), list.getFlexi40(), total_tues, list.getWeight(), list.getOogsl(), list.getRemarks(), list.getWo(),
												list.getIm51_20(), list.getIm51_40(), list.getStack(), list.getImCharge(), list.getInvoiceTo(), list.getShipment(), "P", shipper, "1",
												"1", "I", list.getPodSequence(), "nosplit", userId, 1, 0, 6, 6, 6, slotCode, bookingDetailId, list.getSpecial(),
												list.getBillingTerms(), 1, null, subSlot, null });
							}
							BookingRequestResultBean quotationCheckBean = checkifQuotationExists(mloCode, list.getPol(), pod, fpod, bean.getVoyageNo(), polSequence,bean.getSectorId(),bookingDetailId); 
							boolean quotation = quotationCheckBean.isQuotationStatus();
							String quotationNo = quotationCheckBean.getQuotationNo() != null ? quotationCheckBean.getQuotationNo() : " ";
							String billingTerms = CommonExcelUtils.checkEmptyString(list.getBillingTerms());
							if (!quotation && list.getSlot().equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP")
									&& !billingTerms.equalsIgnoreCase("Not to be Invoiced")) {
								String sailDate = "";
								String containerSpecialCond = " ";
								try{
									sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { bean.getVoyageNo(),list.getPol(),list.getPolSequence() }, String.class));
									BookingRequestResultBean beanNew = new BookingRequestResultBean();
									beanNew = checkSpecialContainer(bookingDetailId);
									if (beanNew.isBookingContainerSpecialCondition()) {
										containerSpecialCond = beanNew.getBookingContainerSpecial();
									}
								}catch(Exception e){
									e.printStackTrace();
								}
								quotMail = checkOneOffSpecialDoubleBookings(quotMail, list.getPol(), pod, fpod, bean.getSectorId(), list.getMlo(), list.getSlot(), list.getSubslotShortCode(), sailDate, containerSpecialCond, list.getSpecial(), billingTerms, "1", "", total_tues, quotationNo);
								//String noQuotDtls = bean.getSectorId() + "~" + list.getPol() + "~" + pod + "~" + fpod + "~" + list.getMlo() + "~" + list.getSlot() + "~" + list.getSubslotShortCode() + "~" + (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond;
								//quotMail.add(noQuotDtls);
							}
							if (quotation && list.getSlot().equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP")
									&& !billingTerms.equalsIgnoreCase("Not to be Invoiced")) {
								BookingRequestResultBean beanNew = new BookingRequestResultBean();
								beanNew = checkifQuotationSurchargeMissing(bookingDetailId);
								if (beanNew.isSuccess()) {
									String sailDate = "";
									String containerSpecialCond = " ";
									try{
										sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { bean.getVoyageNo(),list.getPol(),list.getPolSequence() }, String.class));
										BookingRequestResultBean beanContainer = new BookingRequestResultBean();
										beanContainer = checkSpecialContainer(bookingDetailId);
										if (beanContainer.isBookingContainerSpecialCondition()) {
											containerSpecialCond = beanContainer.getBookingContainerSpecial();
										}
									}catch(Exception e){
										e.printStackTrace();
									}
									quotMissngSurchrgMail = checkOneOffSpecialDoubleBookings(quotMissngSurchrgMail, list.getPol(), pod, fpod, bean.getSectorId(), list.getMlo(), list.getSlot(), list.getSubslotShortCode(), sailDate, containerSpecialCond, list.getSpecial(), billingTerms, "2", beanNew.getRemarks(), total_tues, quotationNo);
									//String quotWithMissingSurchrgDtls = bean.getSectorId() + "~" + list.getPol() + "~" + pod + "~" + fpod + "~" + list.getMlo() + "~" + list.getSlot() + "~" + list.getSubslotShortCode() + "~" + (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+beanNew.getRemarks()+"~"+containerSpecialCond;
									//quotMissngSurchrgMail.add(quotWithMissingSurchrgDtls);
								}
							}
							if( list.getSlot().equalsIgnoreCase("MARSALINER") && list.getSubslotShortCode().equalsIgnoreCase("MARSALINER") && !billingTerms.equalsIgnoreCase("DF") && !billingTerms.equalsIgnoreCase("SWAP")
									&& !billingTerms.equalsIgnoreCase("Not to be Invoiced") && (list.getInvoiceTo()==null || list.getInvoiceTo().isEmpty() ||list.getInvoiceTo().equalsIgnoreCase("")) ){
								String sailDate = (jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_sailing_date, new Object[] { voyageNo,list.getPol(),polSequence }, String.class));
								int payercheck=jdbcTemplate.queryForObject(BookingRequestQueryUtil.PAYER_CHECK,new Object[]{list.getPol(),fpod,mloCode},Integer.class);
								if(payercheck>1){
									String payerMissingMailDtls = bean.getSectorId()+"~"+list.getPol() +"~"+pod+"~"+fpod+"~"+list.getMlo()+"~"+list.getSlot()+"~"+list.getSubslotShortCode()+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~" ;
									payerMissingMail.add(payerMissingMailDtls);
									error=error+"Multiple Payer available for MLO,POL,FPOD"+list.getMlo()+"~"+list.getPol()+"~"+fpod+". Please select invoice To!";
								}

							}
							if (isPurchaeVoyage) {
								purchaseQuoteset.add(bean.getVoyageNo() + "~" + list.getPolSequence() + "-" + list.getPol() + "~" + list.getPod() + "~" + mloCode);
							}
							UserLog userLogs = userlogDao.userLogForInsert(list, bean.getVoyageNo() + (isOverWriteable ? "overwrite" : "Update"), userId);
						

							if(getmloType(list.getMlo()) > 0){
								if (list.getInvoiceTo() != null && !list.getInvoiceTo().isEmpty()) {
									String crdCus=bean.getSectorId()+"~"+list.getPol()+"~"+pod+"~"+fpod+"~"+list.getMlo()+"~"+list.getSlot()+"~"+list.getSubslotShortCode()+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ list.getPolSequence() +"~"+ list.getPodSequence() +"~"+ total_tues +"~"+ list.getInvoiceTo() +"~" +userId +"~"+ userId;
									creditCustomer.add(crdCus);
								} else {
									String crdCusPayer=bean.getSectorId()+"~"+list.getPol()+"~"+pod+"~"+fpod+"~"+list.getMlo()+"~"+list.getSlot()+"~"+list.getSubslotShortCode()+"~"+ (pod.equals(fpod) ? "NO" : "YES") +"~"+ list.getPolSequence() +"~"+ list.getPodSequence() +"~"+ total_tues +"~" +userId +"~"+ userId;
									creditCustomerWOPayer.add(crdCusPayer);
								}
							}
					
					}else{
						error=error+"Not To Be Invoice Record not saved!. Please Contact PIC."+list.getMlo();
					}
				}

//				alertmsg = "";
				if(quotMail.size() > 0 || quotMissngSurchrgMail.size() > 0){
					sendQuotationMailNtExist(quotMail, quotMissngSurchrgMail, userId, bean.getVoyageNo());
				}
				if(alertmsg.contains("Payer limit exceeded for MLO")){
			        List<String> stringList = new ArrayList(Arrays.asList(alertmsg.split(",")));
					CreditControlMailAlert(bean.getVoyageNo(), "",stringList );
				}
				if(payerMissingMail.size() > 0 || payerMissingMail.size() > 0){
					sendwithoutpayermail(payerMissingMail, userId, bean.getVoyageNo());
				}
				
				if(creditCustomer.size() > 0){
					new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								//sendCreditCustomerLimit(creditCustomer,"",voyageNo);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}).start();
				}

				if(creditCustomerWOPayer.size() > 0){
					new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								//sendCreditCustomerWOPayer(creditCustomerWOPayer,"",voyageNo);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}).start();
				}
			} else {
				alertmsg = "Purchase Quote not available for this voyage!";
			}
			if (purchaseQuoteset.size() > 0) {
				sendPurchaseQuoteMail(purchaseQuoteset);
			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = "Unable to save data. Please contact Support team!";
			if (e.getMessage().contains("BookingRequestDAOImpl.checkifQuotationExists") || e.getMessage().contains("BookingRequestDAOImpl.checkifQuotationSurchargeMissing")) {
				alertmsg += "Error in checking quotation for bookings.";
			}
		}
		alertmsg=alertmsg+error;
		return alertmsg;
	}

	@Override
	public boolean checkVslVoySer(String vessel, String voyage, String service) {
		boolean isValid = false;
		try {
			int count = jdbcTemplate.queryForInt(BookingRequestQueryUtil.CHK_VSL_VOY_SER, new Object[] { voyage, vessel, service });
			if (count > 0)
				isValid = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValid;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public String getBookingId(String vesselId, String voyageNo) {
		String bookingRequestId = null;
		int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyage, new Object[] { vesselId, voyageNo }, Integer.class);

		if (rowCount > 0) {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bookingRequestId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getReqId, new Object[] { vesselId, voyageNo }, String.class);
		}
		return bookingRequestId;
	}

	public String getTransReqIdorInsert(BookingRequestHeader bookingRequestHeader, List<BookingRequest> bookingRequest, String createdBy) {
		String transRequestId = null;
		String slotShortName = "MARSALINER";
		String vesselId = bookingRequestHeader.getVesselId();
		String voyageNo = bookingRequestHeader.getVoyageNo();
		String bookingDate = bookingRequestHeader.getBookReqDt();
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = null;
		try {
			date = formatter.parse(bookingDate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Timestamp timeStampDate = new Timestamp(date.getTime());
		String serviceId = bookingRequestHeader.getSectorId();

		int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforT, new Object[] { vesselId, voyageNo }, Integer.class);

		if (rowCount > 0) {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			transRequestId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getTRansReqId, new Object[] { vesselId, voyageNo }, String.class);
		}

		else {
System.out.println("first entey in transhipmen");
			transRequestId = generateTranshipmentBookingNo();
			int[] types1 = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params1 = new Object[] { transRequestId, timeStampDate, vesselId, voyageNo, serviceId, "BA1000", "BOOKING", "1", "A", createdBy };
			int row = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, params1, types1);

		}
		return transRequestId;
	}

	@Override
	public BookingRequestResultBean getRobList(BookingRequestHeader bookingRequestHeader) throws Exception {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sql = "";
			String andString = " and ";
			String whereString = "";
			String[] splitPol = new String[] {};
			String[] splitPod = new String[] {};
			sql += BookingRequestQueryUtil.SELECT_PREV_VOYAGE_BOOKING_DTL;
			if (bookingRequestHeader.getPol() != null && bookingRequestHeader.getPol().indexOf("-") != -1)
				splitPol = bookingRequestHeader.getPol().split("-");
			if (bookingRequestHeader.getPod() != null && bookingRequestHeader.getPod().indexOf("-") != -1)
				splitPod = bookingRequestHeader.getPod().split("-");

			if (bookingRequestHeader.getPol() != null && !bookingRequestHeader.getPol().isEmpty()) {
				whereString = " where ";
				sql += whereString + " pol='" + splitPol[1] + "'";
			}
			if (bookingRequestHeader.getPod() != null && !bookingRequestHeader.getPod().isEmpty()) {
				if (whereString.isEmpty()) {
					sql += " where ";
				} else {
					sql += andString;
				}
				sql += "  pod='" + splitPod[1] + "'";
			}
//			if (bookingRequestHeader.getSubslot() != null && !bookingRequestHeader.getSubslot().isEmpty()) {
//				if (whereString.isEmpty()) {
//					sql += " where ";
//				} else {
//					sql += andString;
//				}
//				sql += "  subslot='" + bookingRequestHeader.getSubslot() + "'";
//			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, bookingRequestHeader.getVoyageNo());
			for (Map row : rows) {
				BookingRequest bookingRequestBean = new BookingRequest();
				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = CommonExcelUtils.convertStringToInt(String.valueOf(row.get("POLSEQ")));
				String polSequence = String.valueOf(polwithSeq);
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				podwithSeq = CommonExcelUtils.convertStringToInt(String.valueOf(row.get("PODSEQ")));
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				bookingRequestBean.setSlotShortName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slotName"))));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("subslotName"))));
				bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
				bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
				bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
				bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
				bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
				bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
				bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
				bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
				bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
				bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
				bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
				bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
				bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
				bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
				bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
				bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
				bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
				
				bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
				
				bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
				bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				
				bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
				bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
				bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
				bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
				
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
				bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
				bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
				bookingRequestBean.setRemarks(((String)row.get("remarks")));
				bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
				bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
				bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				String invoiceToCode = (String) row.get("INVOICE_TO");
				String invoiceToShort = getShort(invoiceToCode);
				bookingRequestBean.setInvoiceToShort(invoiceToShort);
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
//				boolean quotation = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence);
//				bookingRequestBean.setQuotation(quotation);
				bookingRequest.add(bookingRequestBean);
			}

			objResultbean.setBookingRequest(bookingRequest);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			throw new CustomException(BookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return objResultbean;

	}

	public boolean checkBookingDtlExsists(String bookingReqId) {
		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_BOOKING_COUNT, new Object[] { bookingReqId }, Integer.class);
		return total > 0 ? true : false;
	}

	public boolean checkTranshipmentDtlExsistsOld(String bookingReqDtlId) {
		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_COUNT_old, new Object[] { bookingReqDtlId }, Integer.class);
		return total > 0 ? true : false;
	}
	
	public boolean checkTranshipmentDtlExsists(String bookingReqDtlId) {
		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_COUNT, new Object[] { bookingReqDtlId }, Integer.class);
		return total > 0 ? true : false;
	}

	public int updateTranshipmentDtl(Object[] params) {
		int value = jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_TRANSHIPMENT_REQUEST_DTL, params);
		return value;
	}

	public int insertTranshipmentDtl(Object[] params) {
		int value = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, params);
		return value;
	}

	@Override
	public boolean checkTranshipmentBookingExsists(String bookingReqDtlId) {
		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_BOOKING_COUNT, new Object[] { bookingReqDtlId },
				Integer.class);
		if(total == 0 ){
			total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_LOADING_BOOKING_COUNT, new Object[] { bookingReqDtlId },
					Integer.class);
		}
		return total > 0 ? true : false;

	}
	
	private boolean checkProformaInvoiceExsists(String bookingDetailId) {
		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_PROFORMA_INVOICE_COUNT, new Object[] { bookingDetailId },
				Integer.class);
		
		return total > 0 ? true : false;

	}

	public String getBookingHdrId(String bookingReqId) {
		String bookingId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_BOOKING_HDR_ID, new Object[] { bookingReqId }, String.class);
		return bookingId;
	}

	public String getTranshipmentRequestId(String bookingreqId) {
		String transhipmentId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.SELECT_TRANSHIPMENT_ID, new Object[] { bookingreqId },
				String.class);
		return transhipmentId;
	}

	public boolean checkTranshipmentDtlBookingExsists(String transhipmentHeaderId) {

		int total = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_HEADER_COUNT, new Object[] { transhipmentHeaderId },
				Integer.class);
		return total > 0 ? true : false;

	}

	public boolean sendMail(String vessel, String voyage, String pol, String pod, String fpod) {

		boolean result = false;
		try {
			Email email = new Email();
			String toAdd = "support@paragondynamics.in";

			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			StringBuffer sb = new StringBuffer();

			sb.append("VESSEL :" + vessel);
			sb.append("\n");
			sb.append("VOYAGE :" + voyage);
			sb.append("\n");
			sb.append("POL :" + pol);
			sb.append("\n");
			sb.append("POD :" + pod);
			sb.append("\n");

			sb.append("FPOD :" + fpod);
			sb.append("\n");

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			sb.append("CREATED BY :" + userId);
			sb.append("\n");

			email.setSubject("T/S BOOKING :" + voyage);
			email.setBodyText(sb.toString());

			if (!"".equals(from) && !"".equals(toAdd)) {
				// MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;

	}

	@Override
	public BookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter) {
		BookingRequestResultBean bookingRequestResult = new BookingRequestResultBean();
		try {
			List<Map<String, Object>> albookResult = jdbcTemplate.queryForList(BookingRequestQueryUtil.CHECK_BOOK_REQ_EXSISTS,
					new Object[] { bookingFilter.getVesselId(), bookingFilter.getVoyageId() });
		
			for(Map<String, Object> bookResult  : albookResult){
			/*Map<String, Object> bookResult = jdbcTemplate.queryForMap(BookingRequestQueryUtil.CHECK_BOOK_REQ_EXSISTS,
					new Object[] { bookingFilter.getVesselId(), bookingFilter.getVoyageId() });*/
			BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
			
		
			if (((Long) bookResult.get("count")).intValue() > 0) {
				 // BigDecimal.valueOf ((Long)bookResult.get("count"));
				String bookReqId = (String) bookResult.get("BOOK_REQ_ID");
				List<BookingRequest> bookingRequest = new ArrayList<>();
				int polwithSeq = 0;
				int podwithSeq = 0;
				String slot = "";
				String subSlot = "";
				String mlo = "";

				String subslotShort = null;
				
				String pol = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getPol()));
				String pod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getPod()));
				String fpod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getFpod()));
				String mloShtName = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getMloShtName()));
				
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
				
				if (!fpod.equals("")) {
					String[] fpodlist = fpod.split(",");
					fpod="";
					for (int i = 0; i < fpodlist.length; i++) {
						fpod += "'" + fpodlist[i] + "',";
					}
					StringBuilder str = new StringBuilder(fpod);
					fpod = str.replace(fpod.lastIndexOf(","), fpod.lastIndexOf(",") + 1, "").toString();
				}
				
				if (!mloShtName.equals("")) {
					String[] mloShtNameList = mloShtName.split(",");
					mloShtName="";
					for (int i = 0; i < mloShtNameList.length; i++) {
						mloShtName += "'" + mloShtNameList[i] + "',";
					}
					StringBuilder str = new StringBuilder(mloShtName);
					mloShtName = str.replace(mloShtName.lastIndexOf(","), mloShtName.lastIndexOf(",") + 1, "").toString();
				}
				
				if (bookingFilter.getSlot()!=null && !bookingFilter.getSlot().equals("")) {
					slot =  getslotId(bookingFilter.getSlot());
				}
				
				if (bookingFilter.getSubSlot()!=null && !bookingFilter.getSubSlot().equals("")) {
					subSlot =  getsubSlotId(bookingFilter.getSubSlot());
				}
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST_POL(pol,pod, fpod, bookReqId,slot,subSlot, mloShtName));
				for (Map row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookReqId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(((Integer) row.get("totalMoves")).intValue());
					
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = ((Integer) row.get("POLSEQ")).intValue();

					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");

					podwithSeq = ((Integer) row.get("PODSEQ")).intValue();
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSubSlot((String) row.get("subSlot"));

					// String slot = (String) row.get("slot");
					// String slotShort = getslotShort(slot);
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					// String subslotCode = (String) row.get("SUBSLOT");

					// if (subslotCode != null || subslotCode != "") {
					// subslotShort = getSubslotShort(subslotCode);
					// }
					bookingRequestBean.setQuotationNo((String) row.get("quotation_no"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					bookingRequestBean.setM20(((Integer) row.get("m20")).intValue());
					bookingRequestBean.setM40(((Integer) row.get("m40")).intValue());
					bookingRequestBean.setM45(((Integer) row.get("m45")).intValue());
					bookingRequestBean.setD20(((Integer) row.get("d20")).intValue());
					bookingRequestBean.setD40(((Integer) row.get("d40")).intValue());
					bookingRequestBean.setD45(((Integer) row.get("d45")).intValue());
					bookingRequestBean.setR20(((Integer) row.get("r20")).intValue());
					bookingRequestBean.setR40(((Integer) row.get("r40")).intValue());
					bookingRequestBean.setOog20(((Integer) row.get("oog20")).intValue());
					bookingRequestBean.setOog40(((Integer) row.get("oog40")).intValue());
					bookingRequestBean.setRi20(((Integer) row.get("ri20")).intValue());
					bookingRequestBean.setRi40(((Integer) row.get("ri40")).intValue());
					bookingRequestBean.setMh40(((Integer) row.get("mh40")).intValue());
					bookingRequestBean.setDh40(((Integer) row.get("dh40")).intValue());
					bookingRequestBean.setRh40(((Integer) row.get("rh40")).intValue());
					bookingRequestBean.setDi20(((Integer) row.get("di20")).intValue());
					bookingRequestBean.setDi40(((Integer) row.get("di40")).intValue());
					
					bookingRequestBean.setDi45(((Integer) row.get("di45")).intValue());
					
					bookingRequestBean.setMi20(((Integer) row.get("mi20")).intValue());
					bookingRequestBean.setMi40(((Integer) row.get("mi40")).intValue());
					
					bookingRequestBean.setOdo20(((Integer) row.get("odo20")).intValue());
					bookingRequestBean.setOdo40(((Integer) row.get("odo40")).intValue());
					bookingRequestBean.setOogi20(((Integer) row.get("oogi20")).intValue());
					bookingRequestBean.setOogi40(((Integer) row.get("oogi40")).intValue());
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					if (row.get("flexi_20") != null) {
						bookingRequestBean.setFlexi20(((Integer) row.get("flexi_20")).intValue());
					} else {
						bookingRequestBean.setFlexi20(0);
					}
					if (row.get("flexi_40") != null) {
						bookingRequestBean.setFlexi40(((Integer) row.get("flexi_40")).intValue());
					} else {
						bookingRequestBean.setFlexi40(0);
					}
				/*	if (row.get("wo_no") != null) {
						bookingRequestBean.setWo(((String) row.get("wo_no")).intValue());
					} else {
						bookingRequestBean.setWo(0);
					}*/
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(((Integer) row.get("total_tues")).intValue());
					bookingRequestBean.setWeight(((BigDecimal) row.get("weight")).doubleValue());
					bookingRequestBean.setOogsl(((Long) row.get("oog_slot_loss")).intValue());
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setProformaReciptNo((String) row.get("receipt_voucher_no"));

					bookingRequestBean.setSpecial((String) row.get("special"));
					// String im51Val = (String) row.get("IM51");
					if (row.get("IM51_20") != null) {
						bookingRequestBean.setIm51_20(((Integer) row.get("IM51_20")).intValue());
					} else {
						bookingRequestBean.setIm51_20(0);
					}
					if (row.get("IM51_40") != null) {
						bookingRequestBean.setIm51_40(((Integer) row.get("IM51_40")).intValue());
					} else {
						bookingRequestBean.setIm51_40(0);
					}
					bookingRequestBean.setStackCode(((String) row.get("STACK")));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));

					// String invoiceToCode = (String) row.get("INVOICE_TO");
					// String invoiceToShort = getShort(invoiceToCode);
					bookingRequestBean.setInvoiceToShort((String) row.get("invoicetoName"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					if (!StringUtils.isEmpty(row.get("EX_VOYAGE"))) {
						bookingRequestBean.setExVoyage((String) row.get("EX_VOYAGE"));
					}
					bookingRequestHeader.setisEdit(true);
					bookingRequestBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("billing_terms"))));
					
					// String mlo = (String) row.get("MLO_SHORT_NAME");
					// String mloCode = getMloId(mlo);
					// boolean quotation = checkifQuotationExists(mloCode,
					// polname, podname);quotation
					bookingRequestBean.setQuotation(Boolean.parseBoolean((String) row.get("quotation")));
					bookingRequestBean.setDefaultcheckBoxId(((Integer) row.get("IM51")).intValue() == 1 ? true : false);
					bookingRequestBean.setDraftVal("NON DRAFT");
					bookingRequestBean.setModeOfBooking((String) row.get("mode_of_booking"));
					bookingRequest.add(bookingRequestBean);

				}
				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);

				bookingRequestResult.setBookingRequestHeader(bookingRequestHeader);
				bookingRequestResult.setBookingRequest(bookingRequest);
				bookingRequestResult.setPortsSplitList(getSplitPortDetails(bookReqId));
				bookingRequestResult.setSuccess(true);
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequestResult;
	}

	@Override
	public List<BookingFilterBean> fetchMlopayerCode() {
		List<BookingFilterBean> lMloRequest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_MLO);
			for (Map row : rows) {
				BookingFilterBean bean = new BookingFilterBean();
				bean.setMlo((String) row.get("MLO_CODE"));
				bean.setMloshort((String) row.get("MLO_SHORT_NAME"));

				// List<BookingRequest> payerList =
				// jdbcTemplate.query(BookingRequestQueryUtil.FETCH_PAYER_CODE,
				// new Object[] { bean.getMloshort() },
				// new
				// BeanPropertyRowMapper<BookingRequest>(BookingRequest.class));
				// bean.setPayerList(payerList);
				lMloRequest.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return lMloRequest;

	}

	@Override
	public BookingRequestResultBean getVslVoy(String bookReqId) {
		Map<String, Object> rows =null;
		if(bookReqId.startsWith("D")){
			 rows = jdbcTemplate.queryForMap(ProvBookingRequestQueryUtil.GET_VEESEL_VOYAGE_DRAFT, new Object[] { bookReqId });	
		}else{
			rows = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_VEESEL_VOYAGE, new Object[] { bookReqId });
		}
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequest = new BookingRequestHeader();
		
		bookingRequest.setVesselName((String) rows.get("vessel"));
		bookingRequest.setVoyageNo((String) rows.get("voyage"));
		bookingRequest.setVesselId((String) rows.get("VESSEL_ID"));
		bookingRequest.setSectorId((String) rows.get("SECTOR_ID"));
		bookingRequest.setBookReqDt((String) rows.get("reqDt"));
		objBean.setBookingRequestHeader(bookingRequest);
		objBean.setSuccess(true);
		return objBean;
	}

	@Override
	public BookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent, String portList,String podList,String slot) throws CustomException {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String subslotShort = null;
			if (slot!=null && !slot.equals("")) {
				slot =  getslotId(slot);
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.EDIT_BOOKING_REQUEST_POL_BOOK(portList,podList,
					bookingRequestId,slot));
			for (Map row : rows) {
				BookingRequest bookingRequestBean = new BookingRequest();
				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));

				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
				String polSequence = String.valueOf(polwithSeq);
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				bookingRequestBean.setSlotShortName((String) row.get("slotName"));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
				bookingRequestBean.setQuotationNo((String) row.get("quotation_no"));
				
				bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
				bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
				bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
				bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
				bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
				bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
				bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
				bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
				bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
				bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
				bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
				bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
				bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
				bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
				bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
				bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
				bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
				
				bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
				
				bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
				bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				
				bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
				bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
				bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
				bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
				
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
				bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
				bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
				bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
				bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
				bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
				bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
				
				bookingRequestBean.setDefaultcheckBoxId(((Integer) row.get("IM51")).intValue() == 1 ? true : false);
				
				bookingRequestBean.setFlag(((String) row.get("flag")));
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
				bookingRequestBean.setSpecial((String) row.get("special"));
				bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));			
				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
				bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
				bookingRequestHeader.setisEdit(true);
				BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId() ); 
				boolean quotation = quotationCheckBean.isQuotationStatus();
				bookingRequestBean.setQuotation(quotation);
				bookingRequest.add(bookingRequestBean);
			}
			String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
			bookingRequestHeader.setVesselCapacity(vesselcapacity);
			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbean;
	}

	public boolean checkTranshipmentLoading(String bookDetailNo) {
		boolean isTranshipment = false;
		int count = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_TRANSHIPMENT_LOADING, new Object[] { bookDetailNo }, Integer.class);
		isTranshipment = count > 0 ? true : false;
		return isTranshipment;
	}

	/**
	 * @param allocationList
	 * @param totalCapacity
	 * @param weight
	 * @param vesselId
	 * @param voyageId
	 * @return allocationList with slotWiseTotal
	 */
	public List<BookingRequestHeader> checkVesselAllocationList(List<BookingRequestHeader> allocationList, BigDecimal totalCapacity,
			BigDecimal weight, String vesselId, String voyageId,String tableName) {
		List<BookingRequestHeader> bookingBasedVessel = new ArrayList<>();
		if (allocationList != null && allocationList.size() == 0) {
			BookingRequestHeader requestHeader = new BookingRequestHeader();
			requestHeader.setSlotallocpercentage(BigDecimal.valueOf(100.0));
			requestHeader.setSlotName("MARSALINER");
			requestHeader.setSlotallocteus(totalCapacity);
			requestHeader.setSlotallocweight(weight);
			requestHeader = getBookingSlotAllocation(requestHeader, vesselId, voyageId, "BA1000",tableName);
			bookingBasedVessel.add(requestHeader);
		} else if (allocationList != null && allocationList.size() > 0) {
			boolean isSlotSSf = false;
			BigDecimal slotPerCentage = new BigDecimal(0), capacity = new BigDecimal(0), totalWeight = new BigDecimal(0);
			for (BookingRequestHeader header : allocationList) {
				header = getBookingSlotAllocation(header, vesselId, voyageId, header.getSlotCode(),tableName);
				String slotName=jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_SLOT_NAME,  new Object[] { header.getSlotCode()},String.class);
				header.setSlotName(slotName);
				if(header.getSlotallocpercentage()!=null){
					slotPerCentage = slotPerCentage.add(header.getSlotallocpercentage(), MathContext.DECIMAL32);
				}
				if(header.getSlotallocteus()!=null){
					capacity = capacity.add(header.getSlotallocteus(), MathContext.DECIMAL32);
				}
				if(header.getSlotallocweight()!=null){
					totalWeight = totalWeight.add(header.getSlotallocweight(), MathContext.DECIMAL32);
				}
				 
				bookingBasedVessel.add(header);
				if ("BA1000".equalsIgnoreCase(header.getSlotCode())) {
					isSlotSSf = true;
				}
			}
			if (!isSlotSSf) {
				BookingRequestHeader requestHeader = new BookingRequestHeader();
				if (new BigDecimal(100.0).compareTo(slotPerCentage) > 0) {
					requestHeader.setSlotallocpercentage(BigDecimal.valueOf(100.0).subtract(slotPerCentage));
				}
				requestHeader.setSlotName("MARSALINER");
				if (totalCapacity != null && totalCapacity.compareTo(capacity) > 0) {
					requestHeader.setSlotallocteus(totalCapacity.subtract(capacity));
				} else {
					requestHeader.setSlotallocteus(new BigDecimal(0));
				}
				if (weight != null && weight.compareTo(totalWeight) > 0) {
					requestHeader.setSlotallocweight(new BigDecimal(0));
				} else {
					requestHeader.setSlotallocweight(new BigDecimal(0));
				}
				requestHeader = getBookingSlotAllocation(requestHeader, vesselId, voyageId, "BA1000",tableName);
				bookingBasedVessel.add(requestHeader);
			}
		}

		return bookingBasedVessel;
	}

	/**
	 * @param requestHeader
	 * @param vesselId
	 * @param voyageId
	 * @param slot
	 * @return booking Total Teus and Weight
	 */
	public BookingRequestHeader getBookingSlotAllocation(BookingRequestHeader requestHeader, String vesselId, String voyageId, String slot,String tableName) {
		String hdrName=tableName.startsWith("B") ? "BOOK_REQ_ID" : "PROV_BOOK_REQ_ID";
		String tableNamArray[]=tableName.split(",");
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_ALLOCATION_BASED_SLOT(tableNamArray[1],tableNamArray[0],vesselId,
				voyageId, slot,hdrName ));
		for (Map<String, Object> row : rows) {																																																																																																																																																																																																																																																									
			requestHeader.setSlotutilteus(BigDecimal.valueOf((Long) row.get("TOTAL_TUES")));
			requestHeader.setSlotutilweight(new BigDecimal(String.valueOf(row.get("weight"))));
		}
		BigDecimal tuesPercentage = new BigDecimal(0);
		if (requestHeader.getSlotutilteus() != null && requestHeader.getSlotallocteus() != null
				&& requestHeader.getSlotutilteus().compareTo(BigDecimal.ZERO) > 0 && requestHeader.getSlotallocteus().compareTo(BigDecimal.ZERO) > 0) {
			tuesPercentage = (requestHeader.getSlotutilteus().divide(requestHeader.getSlotallocteus(), MathContext.DECIMAL32))
					.multiply(new BigDecimal(100));
		}
		BigDecimal weightPercentage = new BigDecimal(0);
		if (requestHeader.getSlotutilweight() != null && requestHeader.getSlotallocweight() != null
				&& requestHeader.getSlotutilweight().compareTo(BigDecimal.ZERO) > 0
				&& requestHeader.getSlotallocweight().compareTo(BigDecimal.ZERO) > 0) {
			weightPercentage = (requestHeader.getSlotutilweight().divide(requestHeader.getSlotallocweight(), MathContext.DECIMAL32))
					.multiply(new BigDecimal(100));
		}
		requestHeader.setSlotutilpercentage(tuesPercentage);
		requestHeader.setSlotweightpercentage(weightPercentage);
		return requestHeader;
	}

	/**
	 * @param priorityAllocationList
	 * @param totalCapacity
	 * @param weight
	 * @param vesselId
	 * @param voyageId
	 * @return allocationList with slotWiseTotal
	 */
	public List<BookingRequestHeader> getPriorityAllocationList(List<BookingRequestHeader> priorityAllocationList, String vesselId, String voyageId,String tableName) {
		List<BookingRequestHeader> priorityAllocationbookingBased = new ArrayList<>();
		if (priorityAllocationList != null && priorityAllocationList.size() > 0) {
			boolean isSlotSSf = false;
			for (BookingRequestHeader header : priorityAllocationList) {
				header = getBookingPriorityAllocation(header, vesselId, voyageId,tableName);
				priorityAllocationbookingBased.add(header);
			}

		}

		return priorityAllocationbookingBased;
	}

	/**
	 * @param requestHeader
	 * @param vesselId
	 * @param voyageId
	 * @param pol
	 * @return booking Total Teus and Weight
	 */
	public BookingRequestHeader getBookingPriorityAllocation(BookingRequestHeader requestHeader, String vesselId, String voyageId,String tablName) {
		String hdrName=tablName.startsWith("B") ? "BOOK_REQ_ID" : "PROV_BOOK_REQ_ID";
		String tablNameArray[]=tablName.split(",");
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_PRIORITY_ALLOCATION_BASED_POL(
				tablNameArray[1],tablNameArray[0],vesselId, voyageId, requestHeader.getPol(), requestHeader.getCustomer(),hdrName));
		for (Map<String, Object> row : rows) {
			requestHeader.setPriorityutilteus(new BigDecimal(String.valueOf(row.get("TOTAL_TUES"))));
			requestHeader.setPriorityutilweight(new BigDecimal(String.valueOf(row.get("weight"))));
		}
		BigDecimal tuesPercentage = new BigDecimal(0);
		if (requestHeader.getPriorityutilteus() != null && requestHeader.getPriorityallocteus() != null
				&& requestHeader.getPriorityutilteus().compareTo(BigDecimal.ZERO) > 0
				&& requestHeader.getPriorityallocteus().compareTo(BigDecimal.ZERO) > 0) {
			tuesPercentage = (requestHeader.getPriorityutilteus().divide(requestHeader.getPriorityallocteus(), MathContext.DECIMAL32))
					.multiply(new BigDecimal(100));
		}
		BigDecimal weightPercentage = new BigDecimal(0);
		if (requestHeader.getPriorityutilweight() != null && requestHeader.getPriorityallocweight() != null
				&& requestHeader.getPriorityutilweight().compareTo(BigDecimal.ZERO) > 0
				&& requestHeader.getPriorityallocweight().compareTo(BigDecimal.ZERO) > 0) {
			weightPercentage = (requestHeader.getPriorityutilweight().divide(requestHeader.getPriorityallocweight(), MathContext.DECIMAL32))
					.multiply(new BigDecimal(100));
		}
		 requestHeader.setPriorityutilpercentage(tuesPercentage);
		 requestHeader.setPriorityutilweightpercentage(weightPercentage);
		return requestHeader;
	}

	private List<BookingRequest> whenFilteringBookingReqList(List<BookingRequest>  listfullyBookingDetails){
		List<BookingRequest> alResult=new ArrayList<>();
		for(BookingRequest objBookingRequest :listfullyBookingDetails){
			if((CommonExcelUtils.checkEmptyString(objBookingRequest.getDraftVal()).equals("") ||
					objBookingRequest.getDraftVal().equals("DRAFT")) && objBookingRequest.getMlo() != null && objBookingRequest.getMlo() != ""){
				objBookingRequest.setDraftVal("DRAFT");
				alResult.add(objBookingRequest);	
			}
		}
		return alResult;
	}
	@Override
	public BookingRequestResultBean addBookingRequestDraftProv(BookingRequestDTO bookingRequestData, boolean agent, String userPortStr,String  bookingRequestNo) {

		boolean isAdded = false;
		boolean quotation = false;
		boolean bookingAvail = false;
		String createdBy = bookingRequestData.getUserId();
		List<BookingRequest> bookingRequest = whenFilteringBookingReqList(bookingRequestData.getBookingRequest());
		BookingRequestHeader bookingRequestHeader = bookingRequestData.getBookingRequestHeader();
		BookingRequestResultBean objbookingRequestEdit = new BookingRequestResultBean();
		String getId;
		String polEdit ="";
		String bookingDate;
		java.sql.Timestamp timeStampDate;
		try {
			String type = bookingRequestHeader.getTranshipmentType();
			String mode = bookingRequestHeader.getMode();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			timeStampDate = new Timestamp(date.getTime());
			int totalMoves = bookingRequestHeader.getMoves();
			String serviceId = bookingRequestHeader.getSectorId();
			String slotShortName, mloName, mlo = null, slot = null, pol = null, pod = null, stack = null, fpod = null, transhipmentRequestNo = null;
			int IM51 = 0;
			for (int i = 0; i < bookingRequest.size(); i++) {
				slotShortName = (bookingRequest.get(i)).getSlotShortName();
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "" && bookingRequest.get(i).getDraftVal().equals("DRAFT")) {
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);

					stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest
							.get(i).getStackCode();
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String PodwithSeq = (bookingRequest.get(i)).getPod();
					String[] splitPol = PolwithSeq.split("-");
					String[] splitPod = PodwithSeq.split("-");
					pol = splitPol[1];
					pod = splitPod[1];
					String del_exist_records="DELETE from PROV_BOOKING_REQUEST_DETAIL where draft_status ='DRAFT' AND CREATED_BY = '"+createdBy+"' AND POLSEQ='"+splitPol[0]+"' and POL ='"+pol+"'  AND PROV_BOOK_REQ_ID IN (SELECT PROV_BOOK_REQ_ID FROM PROV_BOOKING_REQUEST_HEADER where draft_status ='DRAFT' AND VOYAGE_NO = '"+voyageNo+"' )"; 
					jdbcTemplate.update(del_exist_records);
					polEdit +=polEdit.equals("") ?  ("'"+(bookingRequest.get(i)).getPol()+"'")  : (",'"+(bookingRequest.get(i)).getPol()+"'" );
					fpod = (bookingRequest.get(i)).getFpod();
					if (!fpod.equals(pod)) {
						break;
					}
				}

			}

			if(CommonExcelUtils.checkEmptyString(bookingRequestNo).equals("")){
				bookingRequestNo = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_BOOKING_REQUEST_ROWID_DRAFT,String.class);
				String draftStatus="DRAFT";
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.INTEGER,Types.VARCHAR };
				Object[] params = new Object[] { bookingRequestNo, vesselId, voyageNo, serviceId, type, mode, createdBy, totalMoves,draftStatus };
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int row = jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER_DRAFT, params, types);	
			}
			

			for (int i = 0; i < bookingRequest.size(); i++) {
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "" && bookingRequest.get(i).getDraftVal().equals("DRAFT")) {
					String bookingDetailId = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_BOOKING_DETAIL_ROWID_DRAFT,String.class);
					slotShortName = (bookingRequest.get(i)).getSlotShortName();
					String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);
					String subSlot = getsubSlotId(sublotShortName);
					String[] splitPol = bookingRequest.get(i).getPol().split("-");
					pol = splitPol[1];
					int polSeq = Integer.valueOf(splitPol[0]);
					String polSequence = String.valueOf(polSeq);
					String[] splitPod = bookingRequest.get(i).getPod().split("-");
					pod = splitPod[1];
					int podSeq = Integer.valueOf(splitPod[0]);
					fpod = (bookingRequest.get(i)).getFpod();
					int m20 = (bookingRequest.get(i)).getM20();
					int m40 = (bookingRequest.get(i)).getM40();
					int m45 = (bookingRequest.get(i)).getM45();
					int d20 = (bookingRequest.get(i)).getD20();
					int d40 = (bookingRequest.get(i)).getD40();
					int d45 = (bookingRequest.get(i)).getD45();
					int r20 = (bookingRequest.get(i)).getR20();
					int r40 = (bookingRequest.get(i)).getR40();
					int oog20 = (bookingRequest.get(i)).getOog20();
					int oog40 = (bookingRequest.get(i)).getOog40();
					int ri20 = (bookingRequest.get(i)).getRi20();
					int ri40 = (bookingRequest.get(i)).getRi40();
					int mh40 = (bookingRequest.get(i)).getMh40();
					int dh40 = (bookingRequest.get(i)).getDh40();
					int rh40 = (bookingRequest.get(i)).getRh40();
					int di20 = (bookingRequest.get(i)).getDi20();
					int di40 = (bookingRequest.get(i)).getDi40();
					int di45 = (bookingRequest.get(i)).getDi45();
					
					int mi20 = (bookingRequest.get(i)).getMi20();
					int mi40 = (bookingRequest.get(i)).getMi40();
					
					int odo20 = (bookingRequest.get(i)).getOdo20();
					int odo40 = (bookingRequest.get(i)).getOdo40();
					int oogi20 = (bookingRequest.get(i)).getOogi20();
					int oogi40 = (bookingRequest.get(i)).getOogi40();
					
					int flexi20 = (bookingRequest.get(i)).getFlexi20();
					int flexi40 = (bookingRequest.get(i)).getFlexi40();
					double weight = Math.round ((bookingRequest.get(i)).getWeight() * 1000.0) / 1000.0;
					int oogsl = CommonExcelUtils.convertStringToInt(String.valueOf((bookingRequest.get(i)).getOogsl()));
					String remarks = (bookingRequest.get(i)).getRemarks();
					String wo = (bookingRequest.get(i)).getWo();
							int IM51_20 = (bookingRequest.get(i)).getIm51_20();
					int IM51_40 = (bookingRequest.get(i)).getIm51_40();
					stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest
							.get(i).getStackCode();
					String inCharge = (bookingRequest.get(i).getImCharge());
					String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
					String invoiceTo = getpayerToCode(invoiceToShort);
					String shipment = (bookingRequest.get(i).getShipment());
					String shipper;
					String flag = "0";
					if (!fpod.equals(pod)) {
						flag = "1";
					}
					String special = bookingRequest.get(i).getSpecial();
					String billingTerms = bookingRequest.get(i).getBillingTerms();
					if ("BA1000".equals(slot))
						shipper = mlo;
					else
						shipper = slot;

					int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40
							+ flexi40 + IM51_40) * 2));
					
					Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45, d20,
							d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues,
							weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, "P", flag, shipper, createdBy,
							polSeq, podSeq, timeStampDate, special,billingTerms,bookingRequest.get(i).getDraftVal() };
					int rowDtl = jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL_DRAFT, paramsDtl);
					BookingRequestResultBean quotationCheckBean = checkifQuotationExists(mlo, pol, pod,fpod,voyageNo,polSequence,serviceId,bookingDetailId); 
					quotation = quotationCheckBean.isQuotationStatus();

				} else {

				}
			}
			isAdded = true;

			if (isAdded) {
				if(!polEdit.equals("")){
					objbookingRequestEdit = editBookingRequestDraft(bookingRequestNo,polEdit);
					objbookingRequestEdit.setSuccess(true);
				}else{
					objbookingRequestEdit.setSuccess(false);
				}
				
			}
			

		} catch (Exception e) {
			e.printStackTrace();

		}
		return objbookingRequestEdit;
	
	}
	
	public BookingRequestResultBean editBookingRequestDraft(String bookingRequestId, String portList) throws CustomException {
System.out.println("insert edit format");
		BookingRequestResultBean objResultbeanDraft = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String subslotShort = null;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				
				Object[] params = new Object[] { bookingRequestId };
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.EDIT_BOOKING_REQUEST_POL_SEQ(portList), params);
				for (Map row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo(bookingRequestId);
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq = Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setStackCode(((String) row.get("STACK")));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setBookingDetailId((String) row.get("provBookingDetailId"));
					bookingRequestHeader.setisEdit(true);
					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
					BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId()); 
					boolean quotation = quotationCheckBean.isQuotationStatus();
					bookingRequestBean.setQuotation(quotation);
					bookingRequest.add(bookingRequestBean);
				}

				objResultbeanDraft.setBookingRequestHeader(bookingRequestHeader);
				objResultbeanDraft.setBookingRequest(bookingRequest);
				objResultbeanDraft.setPortsSplitList(getSplitPortDetails(bookingRequestId));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbeanDraft;
	}

	@Override
	public BookingRequestResultBean getBookingDraftBasedPol(BookingFilterBean bookingFilter,String userid) {
		BookingRequestResultBean bookingRequestResult = new BookingRequestResultBean();
		try {
			String polcommaValues = StringUtils.collectionToCommaDelimitedString(bookingFilter.getPol());
			String pol = "";
			String subSlot = "";

			String[] polseqComma = polcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pol += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
			String CHECK_DRAFT_RECORDS_AVAILABLE="select count(*) from PROV_BOOKING_REQUEST_DETAIL where draft_status ='DRAFT' AND POLSEQ ||'-'||POL IN ( "+pol+" ) AND PROV_BOOK_REQ_ID IN (SELECT PROV_BOOK_REQ_ID FROM PROV_BOOKING_REQUEST_HEADER where draft_status ='DRAFT' AND VOYAGE_NO = '"+bookingFilter.getVoyageId()+"' )";
			int count=jdbcTemplate.queryForInt(CHECK_DRAFT_RECORDS_AVAILABLE);
			if(count > 0){
			
			List<Map<String, Object>> albookResult = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.CHECK_BOOK_REQ_EXSISTS_DRAFT,
					new Object[] { bookingFilter.getVesselId(), bookingFilter.getVoyageId() });
			
			for(Map<String, Object> bookResult : albookResult){
			BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
			if (Integer.valueOf(String.valueOf(bookResult.get("count"))) > 0) {
				String bookReqId = (String) bookResult.get("PROV_BOOK_REQ_ID");
				List<BookingRequest> bookingRequest = new ArrayList<>();
				int polwithSeq = 0;
				int podwithSeq = 0;
				String subslotShort = null;
				
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.EDIT_BOOKING_REQUEST_POL_DRAFT(pol, bookReqId,bookingFilter.getVoyageId(),userid));
				for (Map row : rows) {
					BookingRequest bookingRequestBean = new BookingRequest();
					bookingRequestHeader.setBookingRequestNo((String) row.get("book_req_id"));
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq = Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSubSlot((String) row.get("subSlot"));

					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setStackCode(((String) row.get("STACK")));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					if(bookingRequestBean.getBookingDetailId().startsWith("D")){
						bookingRequestBean.setDraftVal("DRAFT");
					}else if(bookingRequestBean.getBookingDetailId().startsWith("B")){
						bookingRequestBean.setDraftVal("NON DRAFT");
					}
					bookingRequestHeader.setisEdit(true);
					bookingRequestHeader.setVesselCapacity(getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId()));
					BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("mlo"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId() ); 
					boolean quotation = quotationCheckBean.isQuotationStatus();
					bookingRequestBean.setQuotation(quotation);
					bookingRequest.add(bookingRequestBean);
				}
				bookingRequestResult.setBookingRequestHeader(bookingRequestHeader);
				bookingRequestResult.setBookingRequest(bookingRequest);
				bookingRequestResult.setPortsSplitList(getSplitPortDetails(bookReqId));
				bookingRequestResult.setSuccess(true);
			}
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequestResult;
	}

	@Override
	public BookingRequestResultBean editBookingRequestDraftPol(String provBookdtlId, boolean agent, String portList) throws Exception {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String subslotShort = null;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.EDI_PROV_BOOKING_REQUEST_POL_BOOK(provBookdtlId));
			for (Map row : rows) {
				BookingRequest bookingRequestBean = new BookingRequest();
				bookingRequestHeader.setBookingRequestNo((String) row.get("book_req_id"));
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
				String polSequence = String.valueOf(polwithSeq);
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				podwithSeq = Integer.valueOf(String.valueOf(row.get("PODSEQ")));
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				bookingRequestBean.setSlotShortName((String) row.get("slotName"));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
				
				bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
				bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
				bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
				bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
				bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
				bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
				bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
				bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
				bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
				bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
				bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
				bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
				bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
				bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
				bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
				bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
				bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
				
				bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
				
				bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
				bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				
				bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
				bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
				bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
				bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
				
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
				bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
				bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
				bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
				bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
				bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
				bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
				bookingRequestBean.setSpecial((String) row.get("special"));
				bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
				
				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				bookingRequestHeader.setisEdit(true);

				
				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);
				BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("mlo"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId() ); 
				boolean quotation = quotationCheckBean.isQuotationStatus();
				bookingRequestBean.setQuotation(quotation);
				bookingRequest.add(bookingRequestBean);
			
			}
			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbean;
	}

	@Override
	public String getserviceBasedLocation(String sectorId) {
		String serviceLocation="";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SERVICE_LOCATION_NAME, new Object[] { sectorId });
		for (Map row : rows) {
			serviceLocation = String.valueOf(row.get("company"));
		}
		return serviceLocation; 
	}
	
	private void sendwithoutpayermail(List<String> quotMail, String createdBy,String voyage) {
		String voyageCompanyCode="",vesselName="";
		try{
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getVoyaageCompanyCode, new Object[] { voyage });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					vesselName= CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name")));;
					voyageCompanyCode = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("company_wise")));
				}
			}
			
			String from = userDetail.getEmail();
			if (from == null || "".equals(from)) {
				from = "appsupport@marsaocean.com";
			}
			if (!from.toLowerCase().contains("@paragondynamics.in")) {
				from = "support@paragondynamics.in";				
			}
			
			final Email email = new Email();
			
			String emailids1 =CommonExcelUtils.checkEmptyString(userDetail.getEmail());
			 if("C0001".equalsIgnoreCase(voyageCompanyCode)){
				emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
			}
			if (!emailids1.equals("")) {
				//emailids1 +=","+userDetail.getEmail();
				String[] to = getStringSplit(emailids1);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				String bcc[]=getStringSplit("marsafeeders@gmail.com");
				email.setBccEmailAddress(bcc);
				StringBuffer sbq = new StringBuffer();
//				StringBuffer sb = new StringBuffer();
				StringBuffer sbMissSurcharge = new StringBuffer();
				sbq.append("<html><body >");
				sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following Bookings are Created but without the payer selection</b></FONT></td></tr></TABLE><br> ");

				sbq.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: #79afe5;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE_HUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>T/S</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>Sailing Date</b></font></TD>"
								+ "</TR>");
				
				
				
				List<String> quotMailSing = new ArrayList<>();
				boolean qflag = false;
				boolean qflagSin = false;
				boolean qMissingSurchrflag = false;
				boolean qMissingSurchrflagSin = false;
				for(String result:quotMail){
					
					String arraySl[]=result.split("~");
					 
					if(!"PSA".equalsIgnoreCase(arraySl[1])){
						qflag =true;
						sbq.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+vesselName
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ voyage
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[0]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[1]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[3]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[4]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[5]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[6]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ (voyageCompanyCode.equals("C0001") ? "Dubai" :"Singapore")
								+ "</font></TD> "
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[7]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[8]
								+ "</font></TD></TR>");
						
//						if(arraySl[1].matches("ADANI|IJNPT|INCCU|INPAVS|INPAV|IMICT|INHZA")){
//							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
//							String[] cc = getStringSplit("appsupport@marsaocean.com,appsupport@marsaocean.com");
//							email.setCcEmailAddress(cc);
//						}
//						if(arraySl[1].matches("INMAA")){
//							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
//							String[] cc = getStringSplit("appsupport@marsaocean.com,appsupport@marsaocean.com");
//							email.setCcEmailAddress(cc);
//						}
//						if(arraySl[1].matches("OMSOH|OMSLL")){
//							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
//							String[] cc = getStringSplit("appsupport@marsaocean.com,appsupport@marsaocean.com");
//							email.setCcEmailAddress(cc);
//						}
					}
					
					}

				
				try {
					if (qflag) {
						sbq.append("</TABLE> <br><br> ");
					}
					if (qflag || qMissingSurchrflag) {
						if (!qflag) {
							sbq.delete(0, sbq.length());
						}
						if (qMissingSurchrflag) {
							sbMissSurcharge.append("</TABLE> <br><br> ");
							sbq.append(sbMissSurcharge);
						}
						sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
								+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
						sbq.append("</body></html>");
						email.setBodyHtml(sbq.toString());
						email.setSubject("Payer (Invoice To) not updated for the Bookings Created (MARSALINER) for - " +voyage);
					  
						  to= new String[0];
								emailids1 +=emailids1.equals("")? "marsafeeders@gmail.com" : ",marsafeeders@gmail.com";
								to = getStringSplit(emailids1);
								email.setToEmailAddress(to);
							 
						new Thread(new Runnable() {
							@Override
							public void run() {
								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
				} catch (Exception e) {
				}
				

			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void sendQuotationMailNtExist(List<String> quotMail,List<String> quotMissngSurchrgMail, String createdBy,String voyage) {
		String voyageCompanyCode="",vesselName="";
		try{
			
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getVoyaageCompanyCode, new Object[] { voyage });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					vesselName= CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name")));;
					voyageCompanyCode = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("company_wise")));
				}
			}
			
			String from = userDetail.getEmail();
			if (from == null || "".equals(from)) {
				from = "appsupport@marsaocean.com";
			}
			 
			
			final Email email = new Email();
			email.setBookingrequest(true);
			String[] cc = {"Makhdoom@marsaocean.com"};
			email.setCcEmailAddress(cc);
			String emailids1 =CommonExcelUtils.checkEmptyString(userDetail.getEmail());
			 if("C0001".equalsIgnoreCase(voyageCompanyCode)){
				emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
			}
			if (!emailids1.equals("")) {
				//emailids1 +=","+userDetail.getEmail();
				String[] to = getStringSplit(emailids1);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				String bcc[]=getStringSplit("marsafeeders@gmail.com");
				email.setBccEmailAddress(bcc);
				StringBuffer sbq = new StringBuffer();
				StringBuffer sb = new StringBuffer();
				StringBuffer sbMissSurcharge = new StringBuffer();
				sbq.append("<html><body >");
				sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following Bookings are Created but quotation not yet created in the system</b></FONT></td></tr></TABLE><br> ");

				sbq.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: Green;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>TEUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE_HUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>T/S</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SAILING DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SPECIAL CONTAINER AVAILABLE REMARKS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>ONE OFF STATUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CRR NO</b></font></TD>"
								+ "</TR>");
				
				
				sb.append("<html><body >");
				sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following Bookings are Created but quotation not yet created in the system</b></FONT></td></tr></TABLE><br> ");

				sb.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: Green;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>TEUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE_HUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>T/S</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SAILING DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SPECIAL CONTAINER AVAILABLE REMARKS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>ONE OFF STATUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CRR NO</b></font></TD>"
								+ "</TR>");
				if (quotMissngSurchrgMail != null && quotMissngSurchrgMail.size() != 0) {
					sbMissSurcharge.append("<html><body >");
					sbMissSurcharge.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='ORANGE'><b>"
							+ "The following Bookings are Created with quotation in the system with Missing Surcharge Details</b></FONT></td></tr></TABLE><br> ");

					sbMissSurcharge.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: Green;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>TEUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>VOYAGE_HUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>T/S</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SAILING DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>MISSING SURCHARGE DETAIL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>SPECIAL CONTAINER AVAILABLE REMARKS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>ONE OFF STATUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 color='WHITE'><b>QUOTATION NO</b></font></TD>"
								+ "</TR>");
				}
				List<String> quotMailSing = new ArrayList<>();
				boolean qflag = false;
				boolean qflagSin = false;
				boolean qMissingSurchrflag = false;
				boolean qMissingSurchrflagSin = false;
				for(String result:quotMail){
					
					String arraySl[]=result.split("~");
					 
					if(!"PSA".equalsIgnoreCase(arraySl[1])){
						qflag =true;
						sbq.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+vesselName
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ voyage
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[0]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[1]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[3]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[4]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[5]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[6]
								+ "</font></TD>"
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[10]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ (voyageCompanyCode.equals("C0001") ? "Dubai" :"Singapore")
								+ "</font></TD> "
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[7]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[8]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[9]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[11]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[12]
								+ "</font></TD></TR>");
						
						if(arraySl[1].matches("ADANI|IJNPT|INCCU|INPAVS|INPAV|IMICT|INHZA")){
							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
							 cc = getStringSplit("appsupport@marsaocean.com");
							email.setCcEmailAddress(cc);
						}
						if(arraySl[1].matches("INMAA")){
							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
							 cc = getStringSplit("appsupport@marsaocean.com");
							email.setCcEmailAddress(cc);
						}
						if(arraySl[1].matches("OMSOH|OMSLL")){
							 //String[] cc = getStringSplit("shailaja@simamarine.in,shilpa@paragondynamics.in");
							cc = getStringSplit("appsupport@marsaocean.com");
							email.setCcEmailAddress(cc);
						}
					}
					
						
						
						
						
						if("PSA".equalsIgnoreCase(arraySl[1])){
							sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+vesselName
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ voyage
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[0]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[1]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[2]
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[3]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[4]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[5]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[6]
									+ "</font></TD>"
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[10]
									+ "</font></TD>"
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ (voyageCompanyCode.equals("C0001") ? "Dubai" :"Singapore")
									+ "</font></TD> "
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[7]
									+ "</font></TD>"
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[8]
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[9]
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[11]
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[12]
									+ "</font></TD></TR>");
							
							qflagSin = true;
						//	String noQuotDtls=vesselName+"~"+voyage+"~"+arraySl[0]+"~"+arraySl[1]+"~"+arraySl[2]+"~"+arraySl[3]+"~"+arraySl[4]+"~"+ arraySl[5]+"~"+"C0003"+"~"+arraySl[7] ;
						//	quotMailSing.add(noQuotDtls);
						}
						
					}

				for(String resultSurchargeMissing:quotMissngSurchrgMail){					
					String arrayMissSurcharge[]=resultSurchargeMissing.split("~");
					if(!"PSA".equalsIgnoreCase(arrayMissSurcharge[1])){
						qMissingSurchrflag = true;
						sbMissSurcharge.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+vesselName
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ voyage
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[0]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[1]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[3]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[4]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[5]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[6]
								+ "</font></TD>"
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[11]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ (voyageCompanyCode.equals("C0001") ? "Dubai" :"Singapore")
								+ "</font></TD> "
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[7]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[8]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[9]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[10]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[12]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[13]
								+ "</font></TD></TR>");
					} else if ("PSA".equalsIgnoreCase(arrayMissSurcharge[1])) {
						qMissingSurchrflagSin = true;
						sbMissSurcharge.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+vesselName
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ voyage
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[0]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[1]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[3]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[4]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[5]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[6]
								+ "</font></TD>"
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[11]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ (voyageCompanyCode.equals("C0001") ? "Dubai" :"Singapore")
								+ "</font></TD> "
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[7]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[8]
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[9]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[10]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[12]
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arrayMissSurcharge[13]
								+ "</font></TD></TR>");
					}
						
					}
				
				try {
					if (qflag) {
						sbq.append("</TABLE> <br><br> ");
					}
					if (qflag || qMissingSurchrflag) {
						if (!qflag) {
							sbq.delete(0, sbq.length());
						}
						if (qMissingSurchrflag) {
							sbMissSurcharge.append("</TABLE> <br><br> ");
							sbq.append(sbMissSurcharge);
						}
						sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
								+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
						sbq.append("</body></html>");
						email.setBodyHtml(sbq.toString());
						email.setSubject("Booking Created Without Valid Quotation (MARSALINER) for - " +voyage);
					  
						  to= new String[0];
								emailids1 +=emailids1.equals("")? "marsafeeders@gmail.com" : ",marsafeeders@gmail.com";
								to = getStringSplit(emailids1);
								email.setToEmailAddress(to);
								
							 
						new Thread(new Runnable() {
							@Override
							public void run() {
								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
				} catch (Exception e) {
				}
				
				try {
					if (qflagSin) {
						sb.append("</TABLE> <br><br> ");
					}
					if (qflagSin || qMissingSurchrflagSin) {
						if("C0003".equalsIgnoreCase(voyageCompanyCode)){
							if (!qflagSin) {
								sb.delete(0, sb.length());
							}
							if (qMissingSurchrflagSin) {
								sbMissSurcharge.append("</TABLE> <br><br> ");
								sb.append(sbMissSurcharge);
							}
							sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
									+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
							sb.append("</body></html>");
							sb.append(sbMissSurcharge);
							email.setBodyHtml(sb.toString());
							email.setSubject("Booking Created Without Valid Quotation (MARSALINER) for - " +voyage);
							 to= new String[0];
							emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
							// emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
							to = getStringSplit(emailids1);
							email.setToEmailAddress(to);
						}
						new Thread(new Runnable() {
							@Override
							public void run() {
								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
				} catch (Exception e) {
				}

			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Not to be invoiced
	
	private void sendNotToBeInvoice(List<String> ntTobInvoiced, String createdBy,String voyage) {
		String voyageCompanyCode="",vesselName="";
		try{
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getNotToBeInvoiceList, new Object[] { voyage });
//			if (rows.size() != 0) {
//				for (Map<String, Object> row : rows) {
//					vesselName= CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name")));;
//					voyageCompanyCode = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("company_wise")));
//				}
//			}
			
			String from = userDetail.getEmail();
			if (from == null || "".equals(from)) {
				from = "appsupport@marsaocean.com";
			}
			
			final Email email = new Email();
			
			String emailids1 =CommonExcelUtils.checkEmptyString(userDetail.getEmail());
			 if("C0001".equalsIgnoreCase(voyageCompanyCode)){
				emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
			}
			if (!emailids1.equals("")) {
				//emailids1 +=","+userDetail.getEmail();
				String[] to = getStringSplit(emailids1);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				String bcc[]=getStringSplit("marsafeeders@gmail.com");
				email.setBccEmailAddress(bcc);
				StringBuffer sbq = new StringBuffer();
				StringBuffer sb = new StringBuffer();
				sbq.append("<html><body >");
				sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following bookings created with terms 'Not To Be Invoiced' in the system</b></FONT></td></tr></TABLE><br> ");

				sbq.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: Green;'>"
								//+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
								
								//+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BILLING TERMS</b></font></TD>"
								+ "</TR>");
				
				
				sb.append("<html><body >");
				sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following bookings created with terms 'Not To Be Invoiced' in the system</b></FONT></td></tr></TABLE><br> ");

				sb.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: Green;'>"
								//+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
								
								//+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BILLING TERMS</b></font></TD>"
								+ "</TR>");
				
				List<String> quotMailSing = new ArrayList<>();
				boolean qflag = false;
				boolean qflagSin = false;
				for(String result:ntTobInvoiced){
					
					String arraySl[]=result.split("~");
					 
					if(!"PSA".equalsIgnoreCase(arraySl[1])){
						qflag =true;
						sbq.append("<TR>"
								/*+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+vesselName
								+ "</font></TD>"*/
								+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ voyage
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[0]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[1]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[2]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[3]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[4]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[5]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[6]
								+ "</font></TD></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[7]
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ arraySl[8]
								+ "</font></TD>"
								+ "</TR>");
						
				}
					
						
						
						
						
//						if("PSA".equalsIgnoreCase(arraySl[1])){
//							sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+vesselName
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ voyage
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[0]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[1]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[2]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[3]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[4]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[5]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[6]
//								+ "</font></TD></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[7]
//								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
//								+ arraySl[8]
//								+ "</font></TD>"
//								+ "</TR>");
//							
//							qflagSin = true;
//						//	String noQuotDtls=vesselName+"~"+voyage+"~"+arraySl[0]+"~"+arraySl[1]+"~"+arraySl[2]+"~"+arraySl[3]+"~"+arraySl[4]+"~"+ arraySl[5]+"~"+"C0003"+"~"+arraySl[7] ;
//						//	quotMailSing.add(noQuotDtls);
//						}
						
					}
				
				
				try {
					if (qflag) {
						
						sbq.append("</TABLE> <br><br> "
								+"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
								+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
						sbq.append("</body></html>");
						email.setBodyHtml(sbq.toString());
						email.setSubject("Bookings created with terms 'Not To Be Invoiced' - (MARSALINER) for - " +voyage);
					  
						  to= new String[0];
								emailids1 +=emailids1.equals("")? "marsafeeders@gmail.com" : ",marsafeeders@gmail.com";
								to = getStringSplit(emailids1);
								email.setToEmailAddress(to);
							 
						new Thread(new Runnable() {
							@Override
							public void run() {
								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
				} catch (Exception e) {
				}
				
				try {
//					if (qflagSin) {
//						if("C0003".equalsIgnoreCase(voyageCompanyCode)){
//							sb.append("</TABLE> <br><br> "
//									+"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
//									+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
//									+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
//							sb.append("</body></html>");
//							email.setBodyHtml(sb.toString());
//							email.setSubject("Bookings created with terms 'Not To Be Invoiced' - (MARSALINER) for - " +voyage);
//							 to= new String[0];
//							emailids1 +=emailids1.equals("")? "sales@paragondynamics.in,csr@paragondynamics.in,arockiaraj@paragondynamics.in" : ",sales@paragondynamics.in,csr@paragondynamics.in,arockiaraj@paragondynamics.in";
//							// emailids1 +=emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
//							to = getStringSplit(emailids1);
//							email.setToEmailAddress(to);
//						}
//						new Thread(new Runnable() {
//							@Override
//							public void run() {
//								try {
//									MailUtility.sendMail(email, "");
//								} catch (Exception e) {
//
//									e.printStackTrace();
//								}
//
//							}
//						}).start();
//
//					}
				} catch (Exception e) {
				}

			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	//////////////////////////////////
	
	
	

	@Override
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portLists,String company) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> portList = new ArrayList<>();
		ArrayList fpodList = new ArrayList();
		List<Map<String, Object>> rows = null;
		try {

			if (!isAgent) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(null,company));
			} else if (!portLists.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(portLists,company));
			}

			for (Map row : rows) {
				TranshipmentBookingHeader bean = new TranshipmentBookingHeader();
				String portCode = (String) row.get("port_code");
				String portName = (String) row.get("port_name");
				bean.setText(portName);
				bean.setId(portCode);
				fpodList.add(bean);
			}

			resultBean.setFpodList(fpodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	public boolean purcahseQuoteConfirmation(String voyage) {
		int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_CONFIRMATION,new Object[]{voyage});
		return count > 0 ? true : false;
	}
	
	@Override
	public Set<String> purchaseQuoteCheck(Set<String> voyageDetails) {
		Set<String> error = null;
		Set<String> strings = new HashSet<>();
		try {
			for (String voyagePortDtls : voyageDetails) {
				String splitVoyagePortDtls[] = voyagePortDtls.split("~");
				String mlo = getMloId(splitVoyagePortDtls[3]);
				splitVoyagePortDtls[3]=mlo;
				voyagePortDtls=splitVoyagePortDtls[0]+"~"+splitVoyagePortDtls[1]+"~"+splitVoyagePortDtls[2]+"~"+splitVoyagePortDtls[3];
				strings.add(voyagePortDtls);
				
			}
			error = sendPurchaseQuoteMail(strings);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			error.add("Error!");
		}
		return error;
	}
	
	
	private Set<String> sendPurchaseQuoteMail(Set<String> purchaseQuoteset) throws ParseException {
		String errorMsg="",etdDate="";
		Set<String> errorLs=new HashSet<>();
		for (String voyagePortDtls : purchaseQuoteset) {
				String splitVoyagePortDtls[] = voyagePortDtls.split("~");
				String[] splitPol = splitVoyagePortDtls[1].split("-");
				int polSequence =CommonExcelUtils.convertStringToInt(splitPol[0]);
//				String mlo = getMloId(splitVoyagePortDtls[3]);
				String pol = splitPol[1];
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkETD1, new Object[] { splitVoyagePortDtls[0], pol, polSequence });
					for (Map<String, Object> rowValues : rows) {
						String eta = String.valueOf(rowValues.get("eta"));
						int stayHrs = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayhrs")));
						int stayMin = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayMin")));
						int stayHrsCon = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("STAY_HRS_CON")));
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:MM");
						Date date = dateFormat.parse(eta);
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(date);
						calendar.add(Calendar.HOUR, stayHrs);
						calendar.add(Calendar.MINUTE, stayMin);
						calendar.add(Calendar.HOUR, stayHrsCon);
						SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
						etdDate = dateFormat1.format(calendar.getTime());
					}
					int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_CONFIRMATION,new Object[]{splitVoyagePortDtls[0]});
					if(count>0){
						boolean isPQavailble = checkPurchaseQuotaionExistOrNot(splitVoyagePortDtls[0], pol, splitVoyagePortDtls[2],splitVoyagePortDtls[3],etdDate);
						if (!isPQavailble) {
							errorLs.add("Purchase Quote is not available for POL : " + splitVoyagePortDtls[1].substring(splitVoyagePortDtls[1].indexOf("-") + 1)
									+ " , POD :" + splitVoyagePortDtls[2].substring(splitVoyagePortDtls[2].indexOf("-") + 1)+" and ETD Date :-"+etdDate);
						}
					}
					
		}
		return errorLs;
	}
	public boolean checkPurchaseQuotaionExistOrNot(String voyage, String pol, String pod,String mlo,String etd) {
		
		String query ="with t as ( "
			+"	select distinct  vendor_code,'"+pol+"'  as pol,'"+pod+"'  as pod,'"+mlo+"' as mlo,voyage_id,to_date('"+etd+"','dd/MM/yyyy') as etd,voy.sector_id sector_id "
			+"	 from voyage voy INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name "
			+"	 where voy.voyage_id= '"+voyage+"'  "
			+" 	) "
			+" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO " 
			+" inner join t on t.vendor_code=vendor_id and get_port_iso(t.pol)=get_port_iso(pqd.pol) and get_port_iso(t.pod) = get_port_iso(pqd.pod)   "
			+" where case when t.sector_id='COASTAL' then  (  pqd.customer_id = t.mlo) else true end and   (t.etd::date)>=valid_from::date and case when valid_till is null then true else (t.etd::date)<= valid_till::date end ";
			 
//				+ "where  case when t.sector_id='COASTAL' then  (  pqd.customer_id = t.mlo) else true end and  SAILING_DT::date between valid_from::date and valid_till::date
				
		int count=jdbcTemplate.queryForInt(query);
		return count > 0 ? true : false;
	}
	
	@Override
	public void saveBookingRequestHeader(PlanVoyageResultBean resultBean){
		VoyageBean planVoyageHeader = resultBean.getPlanVoyageHeader();
		try{
			String bookingRequestNo = resultBean.getBookingReqId();
			String vesselId = planVoyageHeader.getVesselCode();
			String voyageNo = planVoyageHeader.getVoyageId();
			String serviceId = planVoyageHeader.getSectorId();
			int count = jdbcTemplate.queryForInt(BookingRequestQueryUtil.CHECK_BOOKING_REQUEST_HEADER, voyageNo, serviceId);
			if(count == 0){
				Object[] params = new Object[] { bookingRequestNo, vesselId, voyageNo, serviceId, "BOOKING", "A", resultBean.getCostalUserId(), 0 };
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int row = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params);
				new BookingLog().logBookingHeader(params, row, userlogDao, auditLogDao);
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}
	}
	
	@Override
	public List<String> getCAnullifiedBookings(BookingRequestDTO bookingObject){
		List<String> CAnullifiedBookings = new ArrayList<>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_CA_NULLIFIED_BOOKING, new Object[] { bookingObject.getBookingRequestHeader().getVoyageNo() });

			for (Map<String, Object> row : rows) {
				if (row.get("book_dtl_id") != null) {
					String bkdtlId = (String) row.get("book_dtl_id");
					CAnullifiedBookings.add(bkdtlId);
				}
			}			
		}catch(Exception e){
			e.printStackTrace();
		}
		return CAnullifiedBookings;
	}
	
	
//	@Override
//	public boolean checkPurchaseQuotaionExistOrNot(String voyage, String pol, String pod) {
//		String query ="with t as (  select distinct  brh.sector_id sector, vendor_code,mlo,pol,pod,brh.VOYAGE_no,"
//				+ "(vp.eta + interval '1h' * stay_hrs +interval '1h'  *stay_hrs_con+interval '1 minute' * stay_min) SAILING_DT from booking_request_detail lo "
//				+ "inner join booking_request_header brh on brh.book_req_id=lo.book_req_id INNER JOIN voyage voy on brh.voyage_no=voy.voyage_id "
//				+ "INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name inner join voyage_port vp on vp.port_sequence=lo.polseq "
//				+ "and vp.from_port_id=lo.pol and vp.voyage_id=brh.voyage_no where brh.VOYAGE_no ='"+voyage+"' AND trim(lo.polseq::text) ||'-'||lo.pol IN ('"+pol+"') AND  trim(lo.PODSEQ::text) ||'-'||lo.POD IN ('"+pod+"') " 
//			+" 	) "
//			+"select distinct count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO  "
//			+ "inner join t on t.vendor_code=vendor_id and get_port_iso(t.pol)=get_port_iso(pqd.pol) and get_port_iso(t.pod) = get_port_iso(pqd.pod) "
//			+ "where  case when t.sector='COASTAL' then  (  pqd.customer_id = t.mlo) else true end and  SAILING_DT::date between valid_from::date and valid_till::date";
//			
////			+" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO " 
////			+" where (vendor_id,get_port_iso(pol),get_port_iso(pod) ) in (select vendor_code,get_port_iso(pol),get_port_iso(pod) from t) "
////			+" and  (select SAILING_DT::date from t) between valid_from::date and valid_till::date ";
//		int count=jdbcTemplate.queryForInt(query);
//		return count > 0 ? true : false;
//	}
	

	public BookingRequest getBookingDetails(String bookingDtlId) throws CustomException {

		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		BookingRequest bookingRequestBean = new BookingRequest();
		
		List<BookingRequest> bookingRequest = new ArrayList<>();
		Set<String> purchaseQuoteset=new HashSet<>();
		try {
		
			int polwithSeq = 0;
			int podwithSeq = 0;
			
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_BOOKING_DTL + "'"
						+ bookingDtlId + "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
				for (Map<String, Object> row : rows) {
					
					
					bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
					bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
					bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestHeader.setSectorId((String) row.get("sector_id"));
					bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));

					bookingRequestBean.setMlo((String) row.get("MLO"));
					String polname = (String) row.get("POL");
					
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					
					bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
					bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
					bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
					bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
					bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
					bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
					bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
					bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
					bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
					bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
					bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
					bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
					bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
					bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
					bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
					bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
					bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
					
					bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
					
					bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
					bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
					
					bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
					bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
					bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
					bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
					
					bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
					bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
					bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
					bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
					bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
					bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
					
					bookingRequestBean.setFlag(((String) row.get("flag")));
					bookingRequestBean.setRemarks(((String) row.get("remarks")));
					bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
					bookingRequestBean.setSpecial((String) row.get("special"));
					bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
					bookingRequestBean.setStackCode((String) row.get("STACK"));
					bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
					bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
					bookingRequestBean.setInvoiceToShort(CommonExcelUtils.checkEmptyString((String) row.get("invoiceToShort")));
					bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
					bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
					bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
					bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
					bookingRequestHeader.setisEdit(true);

					String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
					bookingRequestHeader.setVesselCapacity(vesselcapacity);
					BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname,bookingRequestBean.getFpod(),bookingRequestHeader.getVoyageNo(),polSequence,bookingRequestHeader.getSectorId(),bookingRequestBean.getBookingDetailId() ); 
					boolean quotation = quotationCheckBean.isQuotationStatus();
					bookingRequestBean.setQuotation(quotation);
					
					
				}
			
			boolean isPurchaeVoyage = purcahseQuoteConfirmation(bookingRequestHeader.getVoyageNo());
			if(isPurchaeVoyage){
				if(purchaseQuoteset.size() > 0){
				try{
					
				}catch(Exception e){
					e.printStackTrace();
				}
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return bookingRequestBean;
	}	
	
	
	@Override
	public String getRegenProformaInvoice(String bookingDtlId) {
		String invoice = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_REGENERATED_PROFORMA, new Object[] { bookingDtlId });
			for (Map row : rows) {
				invoice = String.valueOf(row.get("invoice_no"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return invoice;

	}
	
	
	
	@Override
	@Transactional
	public boolean updateProformaMailSentStatus(String invoice) throws Exception {
		boolean updated = false;
		try {
					jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_REGENERATED_PROFORMA_MAIL_STATUS, invoice);
					updated = true;

		}catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return updated;
	}
	
	public boolean CreditControlMailAlert( String voyage, String pol ,List<String> alertMessage) {

		boolean result = false;
		try {
			final Email email = new Email();
			String toAdd = "support@paragondynamics.in";

			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			StringBuffer sb = new StringBuffer();

			sb.append("\n");
			sb.append("VOYAGE :" + voyage);
			sb.append("\n");
			sb.append("POL :" + pol);
			sb.append("\n");
			for(String a : alertMessage){
				sb.append(a);
				sb.append("\n");
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			sb.append("CREATED BY :" + userId);
			sb.append("\n");

			email.setSubject("Credit Limit Exceeded For Bookings :" + voyage);
			email.setBodyText(sb.toString());

			if (!"".equals(from) && !"".equals(toAdd)) {
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {
							e.printStackTrace();
						}

					}
				}).start();
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;

	}
	
	
	@Override
	public Boolean checkForROBInvoice(BookingRequest bean ,String voyage){
		Boolean isInvoiced = false;
		try{
			String  pol = bean.getPol().split("-").length>1 ?  bean.getPol().split("-")[1] :bean.getPol().split("-")[0];
			String  pod = bean.getPod().split("-").length>1 ?  bean.getPod().split("-")[1] :bean.getPod().split("-")[0];
			isInvoiced = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_ROBCOD_INVOICE_CHECK, new Object[] { bean.getMlo(),bean.getPol(),bean.getPod(),voyage }, Boolean.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return isInvoiced;
	}
	
	@Override
	public String getChkDpsitMlo(){
		String getChkDpsitMlo ="";
		try{
			getChkDpsitMlo = jdbcTemplate .queryForObject(BookingRequestQueryUtil.GET_CHK_DPST_MLO, new Object[] {   }, String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return getChkDpsitMlo;
	}
	

	@Override
	public Integer getCorrectionApprvStatus(String correctionID) {
		Integer count = 0;
		try{
			count = jdbcTemplate .queryForObject(BookingRequestQueryUtil.CHK_CRR_STATUS, new Object[] { correctionID  }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public String getVoyageActivityOwn(String voyageID) {
		String activity="";
		try{
			if (voyageID != null && !voyageID.isEmpty()) {
				activity = jdbcTemplate .queryForObject(BookingRequestQueryUtil.CHK_OWN_ACTIVITY_VOYAGE, new Object[] { voyageID  }, String.class);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return activity;
	}

	@Override
	public Integer getmloType(String mlo) {
		Integer getMloTypeofCustCount = 0;
		try{
			getMloTypeofCustCount = jdbcTemplate .queryForObject(BookingRequestQueryUtil.CHK_MLO, new Object[] { mlo  }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return getMloTypeofCustCount;
	}

	//Credit Customer Limit
	private void sendCreditCustomerLimit(List<String> creditCustomerList, String createdBy,String voyage) {
			String voyageCompanyCode="",vesselName="";
			try{				
				String from = "appsupport@marsaocean.com";
				
				final Email email = new Email();
				
				String emailids1 = "";
						emailids1 += emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
				if (!emailids1.equals("")) {
					//emailids1 +=","+userDetail.getEmail();
					String[] to = getStringSplit(emailids1);
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					String bcc[]=getStringSplit("kishore@paragondynamics.in, marsafeeders@gmail.com");
					email.setBccEmailAddress(bcc);
					StringBuffer sbq = new StringBuffer();
					StringBuffer sb = new StringBuffer();
					sbq.append("<html><body >");
					sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#FFB433'><b>"
							+ "The following bookings created and Limit exceed for Deposit Cheque customers </b></FONT></td></tr></TABLE><br> ");

					sbq.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: #C70039;'>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POL</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POL SEQ</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POD</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POD SEQ</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>FPOD</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SUB</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>INVOICE TO PAYER</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>TOTAL TUES</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
									+ "</TR>");
					
					List<String> quotMailSing = new ArrayList<>();
					boolean flag = false;
					for(String result:creditCustomerList){
						
						String arraySl[]=result.split("~");
						int creditCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CHECK_PAYER_CREDIT_LIMIT_COUNT,new Object[]{arraySl[11].toString()}, Integer.class);
						String payerShrtName = jdbcTemplate.queryForObject(BookingRequestQueryUtil.payer_shrt_name,new Object[]{arraySl[11].toString()}, String.class);

						if(creditCount > 0){
							flag =true;
							sbq.append("<TR>"
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ voyage
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[0]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[1]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[8]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[9]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[3]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[4]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[5]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[6]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ payerShrtName
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[10]
									+ "</font></TD></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[12]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[13]
									+ "</font></TD>"
									+ "</TR>");
							
					}
						}
					
					try {
						if (flag) {
							
							sbq.append("</TABLE> <br><br> "
									+"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
									+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
							sbq.append("</body></html>");
							email.setBodyHtml(sbq.toString());
							email.setSubject("Bookings created and Limit exceed for the Deposit Cheque customers - (MARSALINER) for - " +voyage);
						  
							  to= new String[0];
									emailids1 +=emailids1.equals("")? "marsafeeders@gmail.com" : ",marsafeeders@gmail.com";
									to = getStringSplit(emailids1);
									email.setToEmailAddress(to);
								 
							new Thread(new Runnable() {
								@Override
								public void run() {
									try {
										MailUtility.sendMail(email, "");
									} catch (Exception e) {

										e.printStackTrace();
									}

								}
							}).start();

						}
					} catch (Exception e) {
					}
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
		

	//Credit Customer Created without Payer
	private void sendCreditCustomerWOPayer(List<String> creditCustomerWOPayer, String createdBy,String voyage) {
			String voyageCompanyCode="",vesselName="";
			try{				
				String from = "appsupport@marsaocean.com";
				
				final Email email = new Email();
				
				String emailids1 = "";
						emailids1 += emailids1.equals("")? "appsupport@marsaocean.com" : ",appsupport@marsaocean.com";
				if (!emailids1.equals("")) {
					//emailids1 +=","+userDetail.getEmail();
					String[] to = getStringSplit(emailids1);
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					String bcc[]=getStringSplit("kishore@paragondynamics.in, marsafeeders@gmail.com");
					email.setBccEmailAddress(bcc);
					StringBuffer sbq = new StringBuffer();
					StringBuffer sb = new StringBuffer();
					sbq.append("<html><body >");
					sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#FFB433'><b>"
							+ "The following bookings are created for Deposit Cheque customer without the Payer</b></FONT></td></tr></TABLE><br> ");

					sbq.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: #C70039;'>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POL</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POL SEQ</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POD</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>POD SEQ</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>FPOD</font></td>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SUB</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>TOTAL TUES</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' style='color: white;' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
									+ "</TR>");
					
					List<String> quotMailSing = new ArrayList<>();
					boolean flag = false;
					for(String result:creditCustomerWOPayer){
						
						String arraySl[]=result.split("~");
							flag =true;
							sbq.append("<TR>"
									+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ voyage
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[0]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[1]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[8]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[2]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[9]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[3]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[4]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[5]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[6]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[10]
									+ "</font></TD></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[11]
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ arraySl[12]
									+ "</font></TD>"
									+ "</TR>");
						}
					
					try {
						if (flag) {
							
							sbq.append("</TABLE> <br><br> "
									+"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
									+ "<tr><td align='left'><FONT face=Verdana size=2>Team ~ MARSALINER Feeder</font> </td></tr></TABLE><br> ");
							sbq.append("</body></html>");
							email.setBodyHtml(sbq.toString());
							email.setSubject("Bookings created for the Deposit Cheque customers without Invoice To Payer - (MARSALINER) for - " +voyage);
						  
							  to= new String[0];
									emailids1 +=emailids1.equals("")? "marsafeeders@gmail.com" : ",marsafeeders@gmail.com";
									to = getStringSplit(emailids1);
									email.setToEmailAddress(to);
								 
							new Thread(new Runnable() {
								@Override
								public void run() {
									try {
										MailUtility.sendMail(email, "");
									} catch (Exception e) {

										e.printStackTrace();
									}

								}
							}).start();

						}
					} catch (Exception e) {
					}
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}

	private BookingRequestResultBean checkifCRRSurchargeMissing(String bookDtlId) throws CustomException {
		BookingRequestResultBean bean = new BookingRequestResultBean();
		boolean checkquotationRemarks = false;
		String quotation_num = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> quotation_remarks =  jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_CRR_REMARKS,new Object[] { bookDtlId, bookDtlId });
		if (quotation_remarks.size() > 0) {
			for (Map row : quotation_remarks) {
				if (row.get("remarks").toString() != null && !row.get("remarks").toString().isEmpty()) {
					bean.setRemarks(String.valueOf(row.get("remarks")));
					checkquotationRemarks = true;
				}
			}
		}
		bean.setSuccess(checkquotationRemarks);
		return bean;

	}

	private BookingRequestResultBean checkifQuotationSurchargeMissing(String bookDtlId) throws CustomException {
		BookingRequestResultBean bean = new BookingRequestResultBean();
		boolean checkquotationRemarks = false;
		String quotation_num = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> quotation_remarks =  jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_QUOTATION_REMARKS,new Object[] { bookDtlId, bookDtlId });
		if (quotation_remarks.size() > 0) {
			for (Map row : quotation_remarks) {
				if (row.get("remarks").toString() != null && !row.get("remarks").toString().isEmpty()) {
					bean.setRemarks(String.valueOf(row.get("remarks")));
					checkquotationRemarks = true;
				}
			}
		}
		bean.setSuccess(checkquotationRemarks);
		return bean;

	}

	private BookingRequestResultBean checkSpecialContainer(String bookDtlId) throws CustomException {
		BookingRequestResultBean bean = new BookingRequestResultBean();
		boolean checkRemarks = false;
		String quotation_num = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> remarks =  jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SPECIAL_CONTAINER,new Object[] { bookDtlId });
		if (remarks.size() > 0) {
			for (Map row : remarks) {
				if (row.get("bookingContainerSpecial").toString() != null && !row.get("bookingContainerSpecial").toString().isEmpty()) {
					bean.setBookingContainerSpecial((String.valueOf(row.get("bookingContainerSpecial"))));
					checkRemarks = true;
				}
			}
		}
		bean.setBookingContainerSpecialCondition(checkRemarks);
		return bean;

	}

	private List<String> checkOneOffSpecialDoubleBookings(List<String> quotMail, String pol, String pod, String fpod, String serviceId, String mloName, String slotName, String slotshortName, String sailDate, String containerSpecialCond, String special, String billingTerms, String quotatiomAvailableMethod, String remarks, int total_tues, String quotationNo) throws CustomException {

		String polISO = "";
		String podISO = "";
		String fpodISO = "";

		polISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { pol }, String.class);
		podISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { pod }, String.class);
		fpodISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { fpod }, String.class);
		String oneOffStatusspecialORbillingterm = " ";
		if (special != null && !special.isEmpty() && special.trim().equalsIgnoreCase("One-Off Rate")) {
			oneOffStatusspecialORbillingterm = "Special updated as ONE-OFF RATE <br> ";
		} 
		if (billingTerms != null && !billingTerms.isEmpty() && billingTerms.trim().equalsIgnoreCase("One-Off Rate")) {
			oneOffStatusspecialORbillingterm += " Billing Term updated as ONE-OFF RATE <br>";
		}
		if (quotatiomAvailableMethod.equalsIgnoreCase("1")) {			
			if (((polISO != null && !polISO.isEmpty() && polISO.matches("AEJEA|INNSA|INMUN|SAJED")) )
					&& ((special != null && !special.isEmpty() && special.trim().equalsIgnoreCase("One-Off Rate")) 
							|| (billingTerms != null && !billingTerms.isEmpty() && billingTerms.trim().equalsIgnoreCase("One-Off Rate")))){
				if (quotMail.size() > 0) {
					boolean valueTrue = false;
					for (String result : quotMail) {
						String arraySl[] = result.split("~");
						String prevPolISO = "";
						String prevPodISO = "";
						String prevFpodISO = "";
						prevPolISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[1] }, String.class);
						prevPodISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[2] }, String.class);
						prevFpodISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[3] }, String.class);
						if (prevPolISO.equalsIgnoreCase(polISO) && prevPodISO.equalsIgnoreCase(podISO) && prevFpodISO.equalsIgnoreCase(fpodISO) && mloName.equalsIgnoreCase(arraySl[4])) {
							//not allowing duplicate bookings in alert with same PolISO, PodISo, FpodISO, Voyage, MLO & special or billing term "One-Off Rate"
							valueTrue = true;
						}
					}
					if (!valueTrue) {
						String noQuotDtls=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
						quotMail.add(noQuotDtls);
					}
				} else {
					String noQuotDtls=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
					quotMail.add(noQuotDtls);
				}
			} else {
				String noQuotDtls=serviceId+"~"+pol+"~"+pod+"~"+fpod+"~"+mloName+"~"+slotName+"~"+slotshortName+"~"+ (pod.equals(fpod) ? "NO" : "YES")+"~"+sailDate+"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
				quotMail.add(noQuotDtls);
			}					
		} else if (quotatiomAvailableMethod.equalsIgnoreCase("2")) {			
			if (((polISO != null && !polISO.isEmpty() && polISO.matches("AEJEA|INNSA|INMUN|SAJED")) )
					&& ((special != null && !special.isEmpty() && special.trim().equalsIgnoreCase("One-Off Rate")) 
							|| (billingTerms != null && !billingTerms.isEmpty() && billingTerms.trim().equalsIgnoreCase("One-Off Rate")))){
				if (quotMail.size() > 0) {
					boolean valueTrue = false;
					for (String result : quotMail) {
						String arraySl[] = result.split("~");
						String prevPolISO = "";
						String prevPodISO = "";
						String prevFpodISO = "";
						prevPolISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[1] }, String.class);
						prevPodISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[2] }, String.class);
						prevFpodISO = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_port_iso, new Object[] { arraySl[3] }, String.class);
						if (prevPolISO.equalsIgnoreCase(polISO) && prevPodISO.equalsIgnoreCase(podISO) && prevFpodISO.equalsIgnoreCase(fpodISO) && mloName.equalsIgnoreCase(arraySl[4])) {
							//not allowing duplicate bookings in alert with same PolISO, PodISo, FpodISO, Voyage, MLO & special or billing term "One-Off Rate"
							valueTrue = true;
						}
					}
					if (!valueTrue) {
						String quotWithMissingSurchrgDtls = serviceId + "~" + pol + "~" + pod + "~" + fpod + "~" + mloName + "~" + slotName + "~" + slotshortName + "~" + (pod.equals(fpod) ? "NO" : "YES") +"~"+sailDate+"~"+ remarks +"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
						quotMail.add(quotWithMissingSurchrgDtls);
					}
				} else {
					String quotWithMissingSurchrgDtls = serviceId + "~" + pol + "~" + pod + "~" + fpod + "~" + mloName + "~" + slotName + "~" + slotshortName + "~" + (pod.equals(fpod) ? "NO" : "YES") +"~"+sailDate+"~"+ remarks +"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
					quotMail.add(quotWithMissingSurchrgDtls);
				}
			} else {
				String quotWithMissingSurchrgDtls = serviceId + "~" + pol + "~" + pod + "~" + fpod + "~" + mloName + "~" + slotName + "~" + slotshortName + "~" + (pod.equals(fpod) ? "NO" : "YES") +"~"+sailDate+"~"+ remarks +"~"+containerSpecialCond+"~"+total_tues+"~"+oneOffStatusspecialORbillingterm+"~"+quotationNo;
				quotMail.add(quotWithMissingSurchrgDtls);
			}
		}
		
		return quotMail;

	}
	
	@Override
	public String getpayerToCodeMLODtl(String mlo, String invoiceToShort) {

		try {
			if(invoiceToShort!=null && !CommonExcelUtils.isEmpty(invoiceToShort)){
				int i =0;
				i = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_invoiceCodeCount, new Object[] { invoiceToShort },Integer.class);
				
				if(i > 0){
					int j = 0;
					j = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_COUNT_invoiceToPayerCode_Upload, new Object[] { mlo, invoiceToShort },Integer.class);
					if (j > 0) {
						Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceToPayerCode_Upload, new Object[] { mlo, invoiceToShort });
						invoiceToShort = (String) bookingReq.get("invoiceTo");
					} else {
						invoiceToShort = "";
					}
				}else{
					invoiceToShort = "";
				}
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceToShort;

	}

	@Override
	public boolean getstack_count(String stack, String bookingDetailId) {
		// TODO Auto-generated method stub
		boolean countcheck = false;
		int count = 0;
		try {
			count = jdbcTemplate.queryForInt(BookingRequestQueryUtil.get_stack_Book_count,new Object[] {bookingDetailId,stack});
			
			if(count > 0) {
				countcheck = true;
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return countcheck;
	}

	@Override
	public void insert_Proforma_Amount(BookingRequestResultBean bookingRequestResultBean, String method) {
		// TODO Auto-generated method stub
		List<String> bookDtlList = bookingRequestResultBean.getDetailIdList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// Proforma Amount Insertion Start
			if(method.equalsIgnoreCase("add")) {
			new Thread(new Runnable() {
				@Override
				public void run() {
					Double amount = 0.0;
					System.out.println("It Runs.......!!!!");
					try {
						for (int i = 0; i < bookDtlList.size(); i++) {

							int count = jdbcTemplate.queryForObject(BookingRequestQueryUtil.get_count_proforma,
									new Object[] { bookDtlList.get(i) }, Integer.class);

							if (count == 0) {

								List<Map<String, Object>> rowobj = jdbcTemplate
										.queryForList(BookingRequestQueryUtil.get_proforma_amount, bookDtlList.get(i));

								for (Map row : rowobj) {
									System.out.println(row.get("amt").toString());
									if (Double.parseDouble(row.get("amt").toString()) > 0) {
										int rows = jdbcTemplate.update(
												ProformaInvoiceAmountQueryUtil.ADD_PROFORMA_PRO_AMOUNT,
												row.get("bookdtlid").toString(), row.get("vessel").toString(),
												row.get("voyage").toString(),
												Double.parseDouble(row.get("amt").toString()),
												row.get("description").toString(), row.get("quotation").toString(),
												userDetails.getUserId());
										System.out.println("rows-" + rows);
									}
								}
							} else {
								
								jdbcTemplate.update(BookingRequestQueryUtil.delete_prov_book_amt,bookDtlList.get(i));

								List<Map<String, Object>> rowobj = jdbcTemplate
										.queryForList(BookingRequestQueryUtil.get_proforma_amount, bookDtlList.get(i));

								for (Map row : rowobj) {
									System.out.println(row.get("amt").toString());
									if (Double.parseDouble(row.get("amt").toString()) > 0) {
										int rows = jdbcTemplate.update(
												ProformaInvoiceAmountQueryUtil.ADD_PROFORMA_PRO_AMOUNT,
												row.get("bookdtlid").toString(), row.get("vessel").toString(),
												row.get("voyage").toString(),
												Double.parseDouble(row.get("amt").toString()),
												row.get("description").toString(), row.get("quotation").toString(),
												userDetails.getUserId());
										System.out.println("rows-" + rows);
									}
								}

							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}).start();
			
			}else{
			
				List<String> bookDtlList1 = jdbcTemplate.queryForList(BookingRequestQueryUtil.get_Booking_Ids,String.class);
				
				new Thread(new Runnable() {
					@Override
					public void run() {
						Double amount = 0.0;
						System.out.println("It Runs.......!!!!");
						try {
							for (int i = 0; i < bookDtlList1.size(); i++) {
								List<Map<String, Object>> rowobj = jdbcTemplate.queryForList(BookingRequestQueryUtil.get_proforma_amount, bookDtlList1.get(i));

								for (Map row : rowobj) {
									System.out.println(row.get("amt").toString());
									if (Double.parseDouble(row.get("amt").toString()) > 0) {
										int rows = jdbcTemplate.update(ProformaInvoiceAmountQueryUtil.ADD_PROFORMA_PRO_AMOUNT, row.get("bookdtlid").toString(),row.get("vessel").toString(),
												row.get("voyage").toString(),Double.parseDouble(row.get("amt").toString()), row.get("description").toString(),row.get("quotation").toString(), userDetails.getUserId());
										System.out.println("rows-" + rows);
									}
								}
							}
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
				
			}
			// Proforma Amount Insertion END
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	@Override
    public BookingRequestResultBean getQuotationList(String pol, String vessel, String voyage) {
        BookingRequestResultBean resultBean = new BookingRequestResultBean();
        List<String> quotationList = new ArrayList<>();

        try {
           String portCode = pol;
            if (pol != null && pol.contains("-")) {
                String[] parts = pol.split("-");
                portCode = parts.length > 1 ? parts[1] : parts[0];
            }

            String query =
            	    "SELECT DISTINCT a.quotation_no " +
            	    "FROM quotation a " +
            	    "INNER JOIN QUOTATION_PORT_PAIR QPP ON a.quotation_no = QPP.quotation_no " +
            	    "WHERE QPP.active = 'Y' " +
//            	    "AND QPP.pol = ? " +
					"AND QPP.pol   IN (SELECT pm2.port_code FROM port_master pm1 JOIN port_master pm2 ON pm1.port_iso_code = pm2.port_iso_code WHERE pm1.port_code = ?) " +
            	    "AND ( " +
            	    "       a.quotation_type <> 'ONEOFF' " +
            	    "       OR (a.quotation_type = 'ONEOFF' " +
            	    "           AND a.vessel = ? " +
            	    "           AND a.voyage = ?) " +
            	    "    ) " +
            	    "ORDER BY a.quotation_no";

            // 2. Execute Query
            Object[] params = new Object[] { portCode,vessel, voyage  };
            quotationList = jdbcTemplate.queryForList(query.toString(), params, String.class);

            // 3. Set Result
            resultBean.setQuotationList(quotationList);
            resultBean.setSuccess(true);

        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error fetching quotations: " + e.getMessage());
            resultBean.setQuotationList(new ArrayList<String>());
        }

        return resultBean;
    }
	
	@Override
    public BookingRequestResultBean getQuotationDetails(String quotationNo,String voyageNo) {
        BookingRequestResultBean resultBean = new BookingRequestResultBean();
        List<QuotationBean> lQuotationBean = new ArrayList<QuotationBean>();
        
        try {

            String query = "   SELECT q.quotation_no as quotationNo, \r\n" + 
            		"                mm.mlo_short_name as mlo, \r\n" + 
            		"                qpp.pol as pol, \r\n" + 
            		"                (vp.port_sequence || '-' || qpp.pod) as pod,  \r\n" + 
            		"                q.quotation_type as quotationType, \r\n" + 
            		"                qpp.shipper_id as payerCode \r\n" + 
            		"                FROM quotation_port_pair qpp \r\n" + 
            		"                LEFT JOIN quotation q ON qpp.quotation_no = q.quotation_no \r\n" + 
            		"                LEFT JOIN mlo_master mm ON mm.mlo_code = q.mlo_id \r\n" + 
            		"                LEFT JOIN voyage_port vp ON vp.from_port_id = qpp.pod AND vp.voyage_id = ? \r\n" + 
            		"                 WHERE q.quotation_no = ? ";

            lQuotationBean = jdbcTemplate.query(query, 
                                                new Object[]{voyageNo,quotationNo}, 
                                                new BeanPropertyRowMapper<QuotationBean>(QuotationBean.class));

            resultBean.setlQuotationBean(lQuotationBean);
            resultBean.setSuccess(true);

        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setlQuotationBean(new ArrayList<QuotationBean>());
        }
        
        return resultBean;
    }
	
	public BookingRequestResultBean getCustomerSpecificBooking(String bookingRequestId, boolean isAgent, String portList, int quoteCheck, String mloCode) throws CustomException {
		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		Set<String> purchaseQuoteset = new HashSet<>();
		
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String rawQuery = "";
			
			// Build the correct base query string depending on Agent permissions
			if (!isAgent) {
				rawQuery = BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(null) + "'" + bookingRequestId + "'";
			} else if (!checkNullValue(portList).isEmpty()) {
				rawQuery = BookingRequestQueryUtil.EDIT_BOOKING_REQUEST(portList) + "'" + bookingRequestId + "'";
			}
			
			// APPEND THE CUSTOMER FILTER IF SPECIFIED
			if (mloCode != null && !mloCode.trim().isEmpty()) {
				rawQuery += " AND bd.mlo = '" + mloCode.trim() + "' ";
			}
			
			// Enforce explicit sorting patterns matching your first tab view criteria
			rawQuery += " order by bd.polseq, bd.podseq, MM.MLO_SHORT_NAME ";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(rawQuery);

			for (Map<String, Object> row : rows) {
				BookingRequest bookingRequestBean = new BookingRequest();
				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));

				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				
				polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				podwithSeq = Integer.valueOf(String.valueOf(row.get("PODSEQ")));
				String polSequence = String.valueOf(polwithSeq);
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				bookingRequestBean.setSlotShortName((String) row.get("slotName"));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubSlot((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
				bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
				
				bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
				bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
				bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
				bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
				bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
				bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
				bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
				bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
				bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
				bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
				bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
				bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
				bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
				bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
				bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
				bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
				bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
				bookingRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
				bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
				bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				bookingRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
				bookingRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
				bookingRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
				bookingRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
				
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
				bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
				bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
				bookingRequestBean.setWo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("wo_no"))));
				bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
				bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
				bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
				
				bookingRequestBean.setFlag(((String) row.get("flag")));
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
				bookingRequestBean.setSpecial((String) row.get("special"));
				bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
				bookingRequestBean.setQuotationNo((String) row.get("quotation_no"));
				bookingRequestBean.setStackCode((String) row.get("STACK"));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				bookingRequestBean.setInvoiceToShort(CommonExcelUtils.checkEmptyString((String) row.get("invoiceToShort")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setTranshipmentFlag(Integer.valueOf((String) row.get("transhipmentFlag")));
				bookingRequestBean.setExVoyage(CommonExcelUtils.checkEmptyString((String) row.get("EX_VOYAGE")));
				bookingRequestBean.setDraftVal("NON DRAFT");
				bookingRequestBean.setModeOfBooking((String) row.get("mode_of_booking"));
				bookingRequestHeader.setisEdit(true);

				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);
				
				if(quoteCheck > 0 && ((Integer) row.get("quoteCheck")) > 0 ){
					BookingRequestResultBean quotationCheckBean = checkifQuotationExists((String) row.get("MLO"), polname, podname, bookingRequestBean.getFpod(), bookingRequestHeader.getVoyageNo(), polSequence, bookingRequestHeader.getSectorId(), bookingRequestBean.getBookingDetailId()); 
					boolean quotation = quotationCheckBean.isQuotationStatus();
					bookingRequestBean.setQuotation(quotation);						
					purchaseQuoteset.add(bookingRequestHeader.getVoyageNo() + "~" + bookingRequestBean.getPol() + "~" + podname + "~" + ((String) row.get("MLO")));
				} else {
					bookingRequestBean.setQuotation(true);
				}
				bookingRequest.add(bookingRequestBean);
			}

			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));
			
			boolean isPurchaseVoyage = purcahseQuoteConfirmation(bookingRequestHeader.getVoyageNo());
			if(isPurchaseVoyage && purchaseQuoteset.size() > 0){
				try {
					objResultbean.setPurchaseQuoteExist(sendPurchaseQuoteMail(purchaseQuoteset));
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objResultbean;
	}
	
}
