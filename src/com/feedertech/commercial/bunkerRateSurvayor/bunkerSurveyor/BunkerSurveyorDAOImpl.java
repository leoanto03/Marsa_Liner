package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAOImpl;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;
@Repository
public class BunkerSurveyorDAOImpl implements BunkerSurveyorDAO{
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	PurchaseInvoiceDAOImpl purchaseInvoiceDAOImpl;

	@Autowired
	CommonUtilityDAO commonUtilityDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<BunkerSurveyorBean> getTenderList() {
		List<BunkerSurveyorBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(BunkerSurveyorQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			if (tenderCalendarList.size() > 0) {
				for (BunkerSurveyorBean row : tenderCalendarList) {
					row.setFiles(fetchFileName(row.getBunkerCode().toString()));
				}
			}
		} catch ( Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3612","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return tenderCalendarList;
	}

	@Override
	public List<BunkerSurveyorBean> getlistfromBunkerRate() {
		List<BunkerSurveyorBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(BunkerSurveyorQueryUtil.GET_LIST_FROM_BUNKER_RATE, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			if (tenderCalendarList.size() > 0) {
				for (BunkerSurveyorBean row : tenderCalendarList) {
					row.setFiles(fetchFileName(row.getBunkerCode().toString()));
				}
			}
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return tenderCalendarList;
	}
	
	
	@Override
	public List<BunkerSurveyorBean> getTenderList1(BunkerSurveyorBean BunkerSurveyorBean) {
		List<BunkerSurveyorBean> tenderCalendarList = new ArrayList<>();
		String whereCond = "";
		try {

			if (BunkerSurveyorBean.getSurveyor() != null && !BunkerSurveyorBean.getSurveyor().isEmpty()) {
				whereCond = whereCond + " and po.supplier_id='" + BunkerSurveyorBean.getSurveyor() + "'";
			}
			if (BunkerSurveyorBean.getVessel() != null && !BunkerSurveyorBean.getVessel().isEmpty()) {
				whereCond = whereCond + " and vessel_id='" + BunkerSurveyorBean.getVessel() + "'";
			}

			if (BunkerSurveyorBean.getVoyage() != null && !BunkerSurveyorBean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and voyage_id='" + BunkerSurveyorBean.getVoyage() + "'";
			}
			if (BunkerSurveyorBean.getPort() != null && !BunkerSurveyorBean.getPort().isEmpty()) {
				whereCond = whereCond + " and supplied_port='" + BunkerSurveyorBean.getPort() + "'";
			}
			tenderCalendarList = jdbcTemplate.query(BunkerSurveyorQueryUtil.GET_SURVEY_LIST + whereCond + " order by  bun.bun_ref_no asc", new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));

			

		} catch (DataAccessException e) {
			////LOGGER.error("Error in addCodeStandard", e);
		//	throw new CustomException(BunkerSurveyorQueryUtil.GET_LIST);
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3609","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return tenderCalendarList;
	}
	@Override
	public boolean saveremarks(BunkerSurveyorResultBean bean,HttpServletRequest request,HttpServletResponse response)
	{
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean  result = false;
	//	String payerCd = bean.getPayerCode();
        //String payercode = "";
try
{  	
//	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	
						int i = jdbcTemplate.update(BunkerSurveyorQueryUtil.INSERT, new Object[]{bean.getBunkerconfNumber(),bean.getRemarks()});
						if(i>0)
						{
							result = true;

						}
		
}
		catch(Exception e)
		{
			e.printStackTrace();
		}
			return result;
	}

	@Override
	@Transactional
	public BunkerSurveyorBean addTender(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException {
		boolean isAdded = false;
		String bunkerConfNo = "";
		String combineNo = "";
		//BunkerSurveyorBean bean = new BunkerSurveyorBean();
//		int row1 = 1;
		
	//	String tenderContract = BunkerSurveyorBean.getTenderContract();
		String port = BunkerSurveyorBean.getPort();
		String type = BunkerSurveyorBean.getType();
		String inv = BunkerSurveyorBean.getInv();

		String BCNumber = BunkerSurveyorBean.getBunkerconfNumber();
		String vessel = BunkerSurveyorBean.getVessel();
		String voyage = BunkerSurveyorBean.getVoyage();
		
		String surveyor = BunkerSurveyorBean.getSurveyor();
		Double surveyorFee = Double.valueOf(BunkerSurveyorBean.getSurveyFee());
		
		String surveyorDate = BunkerSurveyorBean.getSurveyorDate();
		String remarks = BunkerSurveyorBean.getRemarks();
		Double quantity=BunkerSurveyorBean.getQuantity();
		BunkerSurveyorBean bean = new BunkerSurveyorBean();	
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		try {
			Integer currencyCheck = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCurrency,new Object [] { surveyor },Integer.class);
			if(currencyCheck > 0) {
			String Bunkercode="";
			int count = 0;
			if (type.equalsIgnoreCase("Bunker Quantity Survey")) {
				count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExist,new Object [] { inv, surveyorDate, port, BCNumber } ,Integer.class);
			} else {
				count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExist1,new Object [] { inv, surveyorDate, port } ,Integer.class);
			}
			if (count == 0) {
			Bunkercode = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GENERATE_CODE,
					String.class);
			
			Object[] params = new Object[] {inv,Bunkercode,port,type, BCNumber, vessel, voyage, surveyor,surveyorFee,surveyorDate,remarks,quantity,BunkerSurveyorBean.getFoquantity(),BunkerSurveyorBean.getGoquantity() ,userId};
			int row = jdbcTemplate.update(BunkerSurveyorQueryUtil.ADD, params);

			isAdded = true;
			//Generate PO
			if(isAdded = true){
				
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				
				if(!BunkerSurveyorBean.getBunkerconfNumber().isEmpty()){
				String voyageFlag="";
				String RequestNo="";
				RequestNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GetRequestNo, String.class,
						  BunkerSurveyorBean.getBunkerconfNumber());
				  voyageFlag = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getVoyageFlag, String.class,
						  RequestNo);
				
				
				if ("T".equalsIgnoreCase(voyageFlag)) {
					bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.SURVEY_GENERATIONT_SEQ, String.class);
				}else{
					bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.gen_Survey_ConfirmationNo, String.class);
				}
				}else{
					bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.gen_Survey_ConfirmationNo, String.class);
	
				}
				
				
				
				String purchaseOrderNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.generatePurchaseOrderId, String.class);
				combineNo = purchaseOrderNo + "/" + bunkerConfNo + "/" + vessel;
				BunkerSurveyorBean.setCombineNo(combineNo);

				

				purchaseOrder = insertPOBunkerSuppliedHeaderForApproval(BunkerSurveyorBean, bunkerConfNo, purchaseOrderNo, userDetails.getUserId());

				int row1 = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_Code,bunkerConfNo, Bunkercode);
				
		
				

				bean.setBunkerCode(Bunkercode);
			}
		
			bean.setSuccess(true);
			} else {
				bean.setSuccess(false);		
				bean.setMessage("Data Already exist for this Date of Survey, Port & Invoice No!");
			}
			}else {
				bean.setSuccess(false);		
				bean.setMessage("Currency Differs in Vendor Master and Surveyor Tariff!");
			}
		} catch (DataAccessException e) {
		
			e.printStackTrace();
			
		}

		return bean;

	}
	private List<PurchaseOrderBean> getPurchaseOrderDetailListForApproval(BunkerSurveyorBean bunkerRateBean) {
		List<PurchaseOrderBean> dtlDataList = new ArrayList<>();
		PurchaseOrderBean purchaseOrder1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.getpurchaseDtl,
					new Object[] { bunkerRateBean.getBunkerconfNumber() });

			String bunkerTypeid = null;
			double setFOquanty = 0, setGOquanty = 0, qty = 0, price = 0, total = 0, supplyQty = 0;

			for (Map row3 : rows) {
				purchaseOrder1 = new PurchaseOrderBean();
				bunkerTypeid = (String) row3.get("BUNKER_TYPE_ID");
				purchaseOrder1.setBunkerId(bunkerTypeid);
				purchaseOrder1.setTypeOfFuel((String) row3.get("grade_req"));
				purchaseOrder1.setGrade((String) row3.get("Grade_req"));

			/*	if ("L".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setGrade("LUMSUM");
				} else if ("P".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setGrade("PMT");
				} else {
					purchaseOrder1.setGrade(purchaseOrder1.getGrade());
				}
				purchaseOrder1.setGradeType(purchaseOrder1.getGrade());*/

				qty = Double.parseDouble(checkNullBoolean(String.valueOf(row3.get("quantity"))));
				price = Double.parseDouble(checkNullBoolean(String.valueOf(row3.get("qty_at_req"))));
				total = qty * price;

				if ("BT001".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setFOquanty = qty;
				} else if ("BT002".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setGOquanty = qty;
				} else if ("BT004".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setGOquanty = qty;
				} else if ("BT005".equals(bunkerTypeid) && "PMT".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(setFOquanty);
					purchaseOrder1.setPrice(price);
					total = setFOquanty * price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT006".equals(bunkerTypeid) && "PMT".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(setGOquanty);
					purchaseOrder1.setPrice(price);
					total = setGOquanty * price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT005".equals(bunkerTypeid) && "LUMSUM".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(0);
					purchaseOrder1.setPrice(price);
					total = price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT006".equals(bunkerTypeid) && "LUMSUM".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(0);
					purchaseOrder1.setPrice(price);
					total = price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					purchaseOrder1.setTotalBunkerValue(total);
				}

				purchaseOrder1.setSupplyQty(supplyQty + qty);
				dtlDataList.add(purchaseOrder1);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return dtlDataList;
	}
	
	public String checkNullBoolean(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") ||   value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	//PO GENERATION
	private PurchaseOrderBean insertPOBunkerSuppliedHeaderForApproval(BunkerSurveyorBean bunkerRateBean, String genBunkerConId, String genPurchaseOrderId,
			String userId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		String ledgerDate = month + "/" + day + "/" + year;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*purchaseOrder = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getBunkerReqDtl,
					new Object[] { bunkerRateBean.getBunkerconfNumber() },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			purchaseOrder.setBunkerConf(genBunkerConId);
			purchaseOrder.setRequestNo(bunkerRateBean.getBunkerconfNumber());

			purchaseOrder = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getBunkerReqDtl,
					new Object[] { bunkerRateBean.getBunkerconfNumber() },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			purchaseOrder.setBunkerConf(genBunkerConId);
			purchaseOrder.setRequestNo(bunkerRateBean.getBunkerconfNumber());*/

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.getSupplierDtl,
					new Object[] { bunkerRateBean.getSurveyor() });

			for (Map row1 : rows2) {
				purchaseOrder.setSupplierName((String) row1.get("VENDOR_NAME"));
				purchaseOrder.setSupplierCode((String) row1.get("VENDOR_CODE"));
				String address = (String) row1.get("VENDOR_ADDRESS");
				String address1 = (String) row1.get("VENDOR_ADDRESS1");

				if (address != null & address1 != null) {
					purchaseOrder.setAddress(address + " , " + address1);
				} else if (address != null) {
					purchaseOrder.setAddress(address);
				} else if (address1 != null) {
					purchaseOrder.setAddress(address1);
				} else {
					purchaseOrder.setAddress("-");
				}

				purchaseOrder.setCurrencyCode((String) row1.get("VENDOR_CURR_CODE"));
				//purchaseOrder.setExgRate(Double.parseDouble(row1.get("VENDOR_EXG_RATE").toString()));
				purchaseOrder.setTelephoneNo((String) row1.get("VENDOR_CONTACT_TEL_NUM"));
				purchaseOrder.setFaxNo((String) row1.get("VENDOR_CONTACT_FAX_NUM"));
				purchaseOrder.setContactPerson((String) row1.get("VENDOR_CONTACT_PERSON"));
			}

			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise 
	        LocalDate currentDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        String formattedDate = currentDate.format(formatter);
	        Double exchangeRate = commonUtilityDAO.getDatebasedExchangeRate(purchaseOrder.getCurrencyCode(), formattedDate);
	        purchaseOrder.setExgRate(exchangeRate);
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise

			int iPOHdr = jdbcTemplate.update(BunkerSurveyorQueryUtil.insertPOBunkerSupplied, genPurchaseOrderId, bunkerRateBean.getVoyage(),
					bunkerRateBean.getVessel().split("-")[0], bunkerRateBean.getPort(), purchaseOrder.getRequestNo(), userId, purchaseOrder.getSupplierCode(),
					bunkerRateBean.getSupplyDate(), bunkerRateBean.getSupplyToDate(), purchaseOrder.getExgRate(), 
					purchaseOrder.getContactPerson(),
					purchaseOrder.getTelephoneNo(), purchaseOrder.getFaxNo(), genBunkerConId, "C0001",
					bunkerRateBean.getSurveyorDate(),bunkerRateBean.getInv());
			//DRAFT PURCHASE ORDER

			String purchaseDraftNo = "";
			try {
				String location = purchaseInvoiceDAOImpl.getLocationForCompany("C0001");
				purchaseDraftNo = purchaseInvoiceDAOImpl.getDraftInvoiceNo(location);
			} catch (CustomException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String surveyoraccthead 	= jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_ACCT_HEAD,new Object [] {bunkerRateBean.getSurveyor()} ,String.class);
           
			Double bcamount=0.0,tcamount=0.0;
			if(!purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD") && (purchaseOrder.getExgRate() < 1 || purchaseOrder.getExgRate() > 1)) {
				bcamount = (bunkerRateBean.getSurveyFee() / purchaseOrder.getExgRate());
				tcamount = bunkerRateBean.getSurveyFee();
			} else if (purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD")) {
				bcamount = bunkerRateBean.getSurveyFee();
				tcamount = purchaseOrder.getExgRate() * bunkerRateBean.getSurveyFee();
			} else {
				bcamount = (bunkerRateBean.getSurveyFee() / purchaseOrder.getExgRate());
				tcamount = bunkerRateBean.getSurveyFee();
			}
			
			 /* Draft PIN insert logic removed based on Akhil and Binu advise - mail sub "System Created DPI"
			int ph = 	jdbcTemplate.update(BunkerSurveyorQueryUtil.insertPurchaseInvoiceHdr_DRAFT_BUNKER,
					purchaseDraftNo, "D",genBunkerConId,surveyoraccthead,
					bunkerRateBean.getSurveyorDate(), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
					"Draft Purchase Invoice Generated For Surveyor Confirmation", bunkerRateBean.getRemarks(), 
					bunkerRateBean.getSurveyorDate(),
					//--bunkerRateBean.getSurveyFee()*purchaseOrder.getExgRate(),bunkerRateBean.getSurveyFee(),
					bcamount,tcamount,
					"C0001",
					userId, bunkerRateBean.getVessel().split("-")[0], bunkerRateBean.getVoyage(), null, purchaseDraftNo,"N"
				);
			
		int ph1=	jdbcTemplate.update(BunkerSurveyorQueryUtil.insertPurchaseInvoiceDTL_inTempINS,
				purchaseDraftNo,
					AccountsConstants.SURVEYOR_FEES, "Purchase Invoice Generated For Surveyor Confirmation",
					purchaseOrder.getCurrencyCode(),
					purchaseOrder.getExgRate(), 
					//--bunkerRateBean.getSurveyFee(),bunkerRateBean.getSurveyFee()*purchaseOrder.getExgRate(),
					tcamount,bcamount,
					bunkerRateBean.getVessel().split("-")[0],
					bunkerRateBean.getVoyage(), AccountsConstants.SURVEYOR_FEES_SG, surveyoraccthead,
					bunkerRateBean.getPort(), bunkerRateBean.getSurveyor(),"C0001",
					purchaseDraftNo,1);
		

			//slNo = slNo + 1;
		*/

			


/*
			if (iPOHdr > 0) {
				 String journalVoucherNo = generateJournalNumber("C0001");
				String refernceNo = getRefernceNo("C0001", journalVoucherNo);
				System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
				purchaseOrder.setJournalVoucherNo(journalVoucherNo);

				jdbcTemplate.update(BunkerSurveyorQueryUtil.insertJVHdr, purchaseOrder.getJournalVoucherNo(), "Purchase order generated for Surveyor Confirmation fee '-'" +genPurchaseOrderId,
						"C0001", userId, refernceNo);
			}*/

		} catch (DataAccessException e) {
			e.printStackTrace();
		} /*catch (CustomException e) {
			e.printStackTrace();
		}*/
		return purchaseOrder;
	}
	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public String generateJournalNumber(String sCompanyCode) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	//Purchase Order Detail
	private boolean insertPOBunkerSuppliedDetailForApproval(BunkerSurveyorBean bunkerRateBean, PurchaseOrderBean purchaseOrder, String genPurchaseOrderId,
			List<PurchaseOrderBean> purchaseDtlList, String vesselAcctCode, String acctHeadCode) {
		boolean isSuccess = false;
		double totalSupplyQtyAmt = 0;
		double setTotalDtl = 0.0;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			
			 DecimalFormat df = new DecimalFormat("#.00");
			Iterator ite = purchaseDtlList.iterator();
              int slno=0;
			while (ite.hasNext()== false || ite.hasNext()== true ) {
				
			
				String genPOSupplierCode = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.genPOSupplierId, String.class);
				

					jdbcTemplate.update(BunkerSurveyorQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(),
							AccountsConstants.SURVEYOR_FEES, purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(bunkerRateBean.getSurveyFee() * purchaseOrder.getExgRate())),
							0,"Purchase Order Generated for Surveyor Confirmation Fee '-'" +genPurchaseOrderId, "", bunkerRateBean.getVoyage(),
							bunkerRateBean.getVessel(), "", AccountsConstants.SURVEYOR_FEES_SG, acctHeadCode,
							Double.parseDouble(df.format(bunkerRateBean.getSurveyFee())), 0, ++slno, "C0001");
					
				
					totalSupplyQtyAmt = totalSupplyQtyAmt + bunkerRateBean.getSurveyFee();
					
					jdbcTemplate.update(BunkerSurveyorQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(),
							AccountsConstants.OTHER_SURVEY_FEE, purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
							Double.parseDouble(df.format(/*totalSupplyQtyAmt*/ bunkerRateBean.getSurveyFee() * purchaseOrder.getExgRate())), "Purchase Order Generated for Surveyor Confirmation Fee '-'" +genPurchaseOrderId, "", bunkerRateBean.getVoyage(),
							bunkerRateBean.getVessel(), "", AccountsConstants.OTHER_SURVEY_FEE_SG, 
							acctHeadCode, 0, Double.parseDouble(df.format(/*totalSupplyQtyAmt*/bunkerRateBean.getSurveyFee())), ++slno,
							"C0001");

					jdbcTemplate.update(BunkerSurveyorQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(),
							bunkerRateBean.getVoyage(),	bunkerRateBean.getVessel(), Double.parseDouble(df.format(bunkerRateBean.getSurveyFee() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(bunkerRateBean.getSurveyFee())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder.getQtyReq(), AccountsConstants.SURVEYOR_FEES_SG, AccountsConstants.SURVEYOR_FEES,
							1);

			}
			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public BunkerSurveyorResultBean getTenderCalendar(String tenderCalendarId) {
		Integer value = null;
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		try {
			BunkerSurveyorBean bean = new BunkerSurveyorBean();
			bean=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.EDIT, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			//String fileNames=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			BunkerSurveyorResultBean.setFiles(fetchFileName(tenderCalendarId));

			BunkerSurveyorResultBean.setBunkerSurveyorBean(bean);
		//	BunkerSurveyorResultBean.setVessel(bean);

			BunkerSurveyorResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return BunkerSurveyorResultBean;
	}

	@Override
	public BunkerSurveyorResultBean geteditRateReq(String tenderCalendarId) {
		Integer value = null;
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		try {
			BunkerSurveyorBean bean = new BunkerSurveyorBean();
			bean=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.EDIT_RATE_REQ, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			//String fileNames=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			BunkerSurveyorResultBean.setFiles(fetchFileName(tenderCalendarId));

			BunkerSurveyorResultBean.setBunkerSurveyorBean(bean);
		//	BunkerSurveyorResultBean.setVessel(bean);

			BunkerSurveyorResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return BunkerSurveyorResultBean;
	}
	
	@Override
	public BunkerSurveyorResultBean getTender(String tenderCalendarId) {
		Integer value = null;
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		try {
			BunkerSurveyorBean bean = new BunkerSurveyorBean();
			//bean=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.FETCH_DETAILS, new Object[] { tenderCalendarId }, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));

			bean=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.FETCH_DETAILS_NEW, new Object[] { tenderCalendarId, tenderCalendarId, tenderCalendarId },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			//String fileNames=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			
			BunkerSurveyorResultBean.setBunkerSurveyorBean(bean);
		//	BunkerSurveyorResultBean.setVessel(bean);

			BunkerSurveyorResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return BunkerSurveyorResultBean;
	}
	
	@Override
	public BunkerSurveyorResultBean getPODetails(String tenderCalendarId, String surveyCode) {
		Integer value = null;
		BunkerSurveyorResultBean BunkerSurveyorResultBean = new BunkerSurveyorResultBean();
		try {
			BunkerSurveyorBean bean = new BunkerSurveyorBean();

			bean=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.FETCH_PO_DETAILS, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));
			int checkPOCount = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofPOSurveyRateReq, Integer.class, surveyCode);
			if (checkPOCount > 0) {
				BunkerSurveyorResultBean.setPoExistCond(true);
			} else {
				BunkerSurveyorResultBean.setPoExistCond(false);
			}
			BunkerSurveyorResultBean.setBunkerSurveyorBean(bean);
			BunkerSurveyorResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return BunkerSurveyorResultBean;
	}

	@Override
	public BunkerSurveyorBean updateTenderCalendar(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException {
		
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String DbCode = BunkerSurveyorBean.getBunkerCode();
		String inv = BunkerSurveyorBean.getInv();

		String port = BunkerSurveyorBean.getPort();
		String type = BunkerSurveyorBean.getType();

		String BCNumber = BunkerSurveyorBean.getBunkerconfNumber();
		String vessel = BunkerSurveyorBean.getVessel();
		String voyage = BunkerSurveyorBean.getVoyage();
		
		String surveyor = BunkerSurveyorBean.getSurveyor();
		Double surveyorFee = BunkerSurveyorBean.getSurveyFee();
		
		String surveyorDate = BunkerSurveyorBean.getSurveyorDate();
		
		String remarks = BunkerSurveyorBean.getRemarks();
		String surveycode=BunkerSurveyorBean.getSurveyNo();
		Double quantity = BunkerSurveyorBean.getQuantity();
		BunkerSurveyorBean bean =new  BunkerSurveyorBean();
		try {
		//	tendercalendarid = BunkerSurveyorBean.getTenderCalendarId();
			//BunkerSurveyorResultBean tenderCalendarOld = getD(tendercalendarid);
			int count = 0;
			if (type.equalsIgnoreCase("Bunker Quantity Survey")) {
				count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExistUpdate,new Object [] { inv, surveyorDate, port, BCNumber, DbCode } ,Integer.class);
			} else {
				count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExistUpdate1,new Object [] { inv, surveyorDate, port, DbCode } ,Integer.class);
			}
			if (count == 0) {
				Object[] params = new Object[] {inv,DbCode,  port, type,surveyorDate, BCNumber, vessel, 
						voyage,surveyor,surveyorFee,remarks,quantity,BunkerSurveyorBean.getFoquantity(),BunkerSurveyorBean.getGoquantity() ,BunkerSurveyorBean.getVlsfoquantity(), 
						BunkerSurveyorBean.getLsmgoquantity(),userId,DbCode };
				int row = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_TENDER_CALENDAR, params);
				int row1 = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_PO, inv, surveyorDate,surveycode);
				
				//update in Purchase Invoice Draft
				// jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_POD_HDR, surveyorDate,remarks,surveyorDate,surveycode);
				 
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				bean.setBunkerCode(DbCode);
				bean.setSuccess(true);
			} else {
				bean.setSuccess(false);
				bean.setMessage("Data Already exist for this Date of Survey, Port & Invoice No!");
			}
			
			if(BunkerSurveyorBean.getFiles1().size() > 0) {
			for (BunkerSurveyorBean bunkerSurveyorBeanNew : BunkerSurveyorBean.getFiles1()) {
				 jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_FILES, DbCode,bunkerSurveyorBeanNew.getFilename()); 
				 try
			        { 
					 String filepath = ConfigurationProps.quotationFilesPath+"/"+DbCode+"/"+bunkerSurveyorBeanNew.getFilename();
			            Files.deleteIfExists(Paths.get(filepath)); 
			        } 
			        catch(NoSuchFileException e) 
			        { 
			            System.out.println("No such file/directory exists"); 
			        } 
			        catch(DirectoryNotEmptyException e) 
			        { 
			            System.out.println("Directory is not empty."); 
			        } 
			        catch(IOException e) 
			        { 
			            System.out.println("Invalid permissions."); 
			        } 
			          
			        System.out.println("Deletion successful."); 
			}
			}
			BunkerSurveyorBean newBean = new BunkerSurveyorBean();
			newBean.setFiles(jdbcTemplate.query(BunkerSurveyorQueryUtil.getFileListDraftPIN, new Object[] { surveycode }, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class)));

			if(newBean.getFiles() != null && !newBean.getFiles().isEmpty() && newBean.getFiles().size() > 0) {
			for (BunkerSurveyorBean newBeanSub : newBean.getFiles()) {
				 jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_DratPIN_FILES, newBeanSub.getPuchaseInvoiceNo(),newBeanSub.getFilename()); 
				 try
			        { 
					 String filepath = ConfigurationProps.quotationFilesPath+newBeanSub.getPuchaseInvoiceNo()+"/"+newBeanSub.getFilename();
			            Files.deleteIfExists(Paths.get(filepath)); 
			        } 
			        catch(NoSuchFileException e) 
			        { 
			            System.out.println("No such file/directory exists"); 
			        } 
			        catch(DirectoryNotEmptyException e) 
			        { 
			            System.out.println("Directory is not empty."); 
			        } 
			        catch(IOException e) 
			        { 
			            System.out.println("Invalid permissions."); 
			        } 
			          
			        System.out.println("Deletion successful."); 
			}
			}
		//UserLog userLog = userlogDao.userLogForUpdate(bean, BunkerSurveyorBean, DbCode, userDetails.getUserId());
	//	bean.setDbCode(DbCode);
		//	auditLogDao.auditLogForUpdate(tenderCalendarOld, BunkerSurveyorBean, userLog, null);*/

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}
	

	@Override
	public BunkerSurveyorBean updateFromRateReq(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException {
		
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String DbCode = BunkerSurveyorBean.getBunkerCode();
		String inv = BunkerSurveyorBean.getInv();

		String port = BunkerSurveyorBean.getPort();
		String type = BunkerSurveyorBean.getType();

		String BCNumber = BunkerSurveyorBean.getBunkerconfNumber();
		String vessel = BunkerSurveyorBean.getVessel();
		String voyage = BunkerSurveyorBean.getVoyage();
		
		String surveyor = BunkerSurveyorBean.getSurveyor();
		Double surveyorFee = BunkerSurveyorBean.getSurveyFee();
		
		String surveyorDate = BunkerSurveyorBean.getSurveyorDate();
		
		String remarks = BunkerSurveyorBean.getRemarks();
		String surveycode=BunkerSurveyorBean.getSurveyNo();
		Double quantity = BunkerSurveyorBean.getQuantity();
		BunkerSurveyorBean bean =new  BunkerSurveyorBean();
		String combineNo = "";
		try {

			Integer currencyCheck = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCurrency, new Object[] { surveyor }, Integer.class);
			if (currencyCheck > 0) {
				String Bunkercode = "";
				int count = 0;
				if (type.equalsIgnoreCase("Bunker Quantity Survey")) {
					count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExistUpdate, new Object[] { inv, surveyorDate, port, BCNumber, DbCode }, Integer.class);
				} else {
					count = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofExistUpdate1, new Object[] { inv, surveyorDate, port, DbCode }, Integer.class);
				}
				if (count == 0) {
					Object[] params = new Object[] { inv, DbCode, port, type, surveyorDate, BCNumber, vessel, voyage, surveyor, surveyorFee, remarks, quantity,
							BunkerSurveyorBean.getFoquantity(), BunkerSurveyorBean.getGoquantity(), BunkerSurveyorBean.getVlsfoquantity(), 
							BunkerSurveyorBean.getLsmgoquantity(), userId, DbCode };
					int row = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_TENDER_CALENDAR, params);
					int checkPOCount = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofPOSurveyRateReq, Integer.class, surveycode);
					
					// Generate PO
					if (checkPOCount == 0) {
						PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
						if (!BunkerSurveyorBean.getSurveyNo().isEmpty()) {
							String voyageFlag = "";
							String RequestNo = "";
							RequestNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GetRequestNo, String.class, BunkerSurveyorBean.getBunkerconfNumber());
							voyageFlag = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getVoyageFlag, String.class, RequestNo);
							String purchaseOrderNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.generatePurchaseOrderId, String.class);
							combineNo = purchaseOrderNo + "/" + BunkerSurveyorBean.getSurveyNo() + "/" + vessel;
							BunkerSurveyorBean.setCombineNo(combineNo);
							purchaseOrder = insertPOBunkerSuppliedHeaderForApproval(BunkerSurveyorBean, BunkerSurveyorBean.getSurveyNo(), purchaseOrderNo, userId);
						}
					} else {
						int row1 = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_PO_FROM_RATEREQ, surveyor, inv, surveyorDate,surveycode);
					}
					
					bean.setSuccess(true);
					bean.setBunkerCode(DbCode);
				} else {
					bean.setSuccess(false);
					bean.setMessage("Data Already exist for this Date of Survey, Port & Invoice No!");
				}
			} else {
				bean.setSuccess(false);
				bean.setMessage("Currency Differs in Vendor Master and Surveyor Tariff!");
			}

			if (BunkerSurveyorBean.getFiles1().size() > 0) {
				for (BunkerSurveyorBean bunkerSurveyorBeanNew : BunkerSurveyorBean.getFiles1()) {
					jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_FILES, DbCode, bunkerSurveyorBeanNew.getFilename());
					try {
						String filepath = ConfigurationProps.quotationFilesPath + "/" + DbCode + "/" + bunkerSurveyorBeanNew.getFilename();
						Files.deleteIfExists(Paths.get(filepath));
					} catch (NoSuchFileException e) {
						System.out.println("No such file/directory exists");
					} catch (DirectoryNotEmptyException e) {
						System.out.println("Directory is not empty.");
					} catch (IOException e) {
						System.out.println("Invalid permissions.");
					}

					System.out.println("Deletion successful.");
				}
			}
			BunkerSurveyorBean newBean = new BunkerSurveyorBean();
			newBean.setFiles(jdbcTemplate.query(BunkerSurveyorQueryUtil.getFileListDraftPIN, new Object[] { surveycode }, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class)));

			if (newBean.getFiles() != null && !newBean.getFiles().isEmpty() && newBean.getFiles().size() > 0) {
				for (BunkerSurveyorBean newBeanSub : newBean.getFiles()) {
					jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_DratPIN_FILES, newBeanSub.getPuchaseInvoiceNo(), newBeanSub.getFilename());
					try {
						String filepath = ConfigurationProps.quotationFilesPath + newBeanSub.getPuchaseInvoiceNo() + "/" + newBeanSub.getFilename();
						Files.deleteIfExists(Paths.get(filepath));
					} catch (NoSuchFileException e) {
						System.out.println("No such file/directory exists");
					} catch (DirectoryNotEmptyException e) {
						System.out.println("Directory is not empty.");
					} catch (IOException e) {
						System.out.println("Invalid permissions.");
					}

					System.out.println("Deletion successful.");
				}
			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public BunkerSurveyorBean deleteTenderCalendar(String tenderCalendarId) {
		BunkerSurveyorBean objBean = new BunkerSurveyorBean();
		String approveStatus = "";
		int approveCount = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String surveyCode = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.surveycode, String.class, tenderCalendarId);
			approveCount = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.ApproveCheckCount, new Object[] { surveyCode }, Integer.class);

			if (approveCount > 0) {
				//approveStatus = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.ApproveCheck, new Object[] { surveyCode }, String.class);
				//if (approveStatus.equals("Y")) {
					objBean.setMessage("Purchase Invoice Approved for this Surveyor Confirmation!");
					objBean.setSuccess(false);
				//}
			} else {
				String bunkerCode = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_BUNKER_CODE, String.class, surveyCode);

				BunkerSurveyorBean newBean1 = new BunkerSurveyorBean();
				newBean1.setFiles(jdbcTemplate.query(BunkerSurveyorQueryUtil.getFileList, new Object[] { bunkerCode }, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class)));

				if(newBean1.getFiles() != null && !newBean1.getFiles().isEmpty() && newBean1.getFiles().size() > 0) {
					for (BunkerSurveyorBean bunkerSurveyorBeanNew : newBean1.getFiles()) {
						 jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_FILES, bunkerSurveyorBeanNew.getPuchaseInvoiceNo(),bunkerSurveyorBeanNew.getFilename()); 
						 try
					        { 
							 String filepathSur = ConfigurationProps.quotationFilesPath+bunkerSurveyorBeanNew.getPuchaseInvoiceNo()+"/"+bunkerSurveyorBeanNew.getFilename();
					            Files.deleteIfExists(Paths.get(filepathSur)); 
					        } 
					        catch(NoSuchFileException e) 
					        { 
					            System.out.println("No such file/directory exists"); 
					        } 
					        catch(DirectoryNotEmptyException e) 
					        { 
					            System.out.println("Directory is not empty."); 
					        } 
					        catch(IOException e) 
					        { 
					            System.out.println("Invalid permissions."); 
					        } 
					          
					        System.out.println("Deletion successful."); 
					}
					}
					BunkerSurveyorBean newBean2 = new BunkerSurveyorBean();
					newBean2.setFiles(jdbcTemplate.query(BunkerSurveyorQueryUtil.getFileListDraftPIN, new Object[] { surveyCode }, new BeanPropertyRowMapper<>(BunkerSurveyorBean.class)));

					if(newBean2.getFiles() != null && !newBean2.getFiles().isEmpty() && newBean2.getFiles().size() > 0) {
					for (BunkerSurveyorBean newBeanSub : newBean2.getFiles()) {
						 jdbcTemplate.update(BunkerSurveyorQueryUtil.Delete_DratPIN_FILES, newBeanSub.getPuchaseInvoiceNo(),newBeanSub.getFilename()); 
						 try
					        { 
							 String filepathDraft = ConfigurationProps.quotationFilesPath+newBeanSub.getPuchaseInvoiceNo()+"/"+newBeanSub.getFilename();
					            Files.deleteIfExists(Paths.get(filepathDraft)); 
					        } 
					        catch(NoSuchFileException e) 
					        { 
					            System.out.println("No such file/directory exists"); 
					        } 
					        catch(DirectoryNotEmptyException e) 
					        { 
					            System.out.println("Directory is not empty."); 
					        } 
					        catch(IOException e) 
					        { 
					            System.out.println("Invalid permissions."); 
					        } 
					          
					        System.out.println("Deletion successful."); 
					}
					}
				//Update bunker quotation status 
				jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_BUNKER_QUOTE, tenderCalendarId);	

				// delete in Surveyor
				jdbcTemplate.update(BunkerSurveyorQueryUtil.delete, tenderCalendarId);

				// delete in Po Surveyor
				jdbcTemplate.update(BunkerSurveyorQueryUtil.deletepo, surveyCode);

				// delete in Purchase Order
				jdbcTemplate.update(BunkerSurveyorQueryUtil.deleteInPurchaseOrderDtl, surveyCode);
				jdbcTemplate.update(BunkerSurveyorQueryUtil.deleteInPurchaseOrderHdr, surveyCode);

				jdbcTemplate.update(BunkerSurveyorQueryUtil.deleteSurveyorFiles, surveyCode);
				jdbcTemplate.update(BunkerSurveyorQueryUtil.deleteDraftPINFiles, surveyCode);

				objBean.setSuccess(true);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return objBean;
	}


	@Override
	public BunkerSurveyorBean deleteRateReq(String tenderCalendarId) {
		BunkerSurveyorBean objBean = new BunkerSurveyorBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
			//Update bunker quotation status 
			jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_BUNKER_QUOTE, tenderCalendarId);	
			// delete in Surveyor
			jdbcTemplate.update(BunkerSurveyorQueryUtil.delete, tenderCalendarId);

			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@Override
	public List getSurveyor(String port) {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.GETSURVEYOR ,port);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	@Override
	public List getSurveyorFee(String surveyor , String type) {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.GET_SURVEYOR_FEE ,surveyor , type);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				bean.setCurrencyCode((String) row.get("currency"));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List getSurveyorList() {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.GETSURVEYORLIST);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	@Override
	public List getSector(String voyage) {
		List lCommonUtilityBean = new ArrayList();
		try {
			//List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.GETBCNO ,voyage);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.GETBCNONEW ,voyage, voyage, voyage);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	
	@Override	
	public void insertFiles(String surveyorNo, String filename, String path) {
		int countCheckSur = 0;
		String draftInvoiceNo = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
			jdbcTemplate.update(BunkerSurveyorQueryUtil.INSERT_FILES, new Object[] { surveyorNo, filename, path });
			countCheckSur = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.checkCountofDraftPurIn, new Object[]{ surveyorNo }, Integer.class);
			if (countCheckSur > 0) {
				try {
					draftInvoiceNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getPurDraftInvNo, String.class, surveyorNo);
					FileCopyThread(surveyorNo, draftInvoiceNo);			 		
				} catch (org.springframework.dao.EmptyResultDataAccessException e) {
					System.out.println("Draft Invoice not found for Surveyor No: " + surveyorNo);
				}
			}
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}
	
	private void FileCopyThread(String surveyorNo, String draftInvoiceNo) {
		System.out.println("Thread");

		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(BunkerSurveyorQueryUtil.getFileList, new Object[] { surveyorNo }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath  + surveyorNo;
				String DestinationPath = ConfigurationProps.quotationFilesPath  + draftInvoiceNo;
				
				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				int fileCheckDes = checkFileExists(DestinationPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1 && fileCheckDes==0) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
					// check if file exists.

					// copy file.
			        com.google.common.io.Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_FILES, new Object[] { draftInvoiceNo, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public int checkFileExists(String originalPath,String  argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File( originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();

			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}

			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	private List<BunkerSurveyorBean> fetchFileName(String surveyorCode) {

		List<BunkerSurveyorBean> bean = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+surveyorCode;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	BunkerSurveyorBean bean1=new BunkerSurveyorBean();
			        	bean1.setFilename(fileEntry.getName());
			        	bean1.setFilepath("/MARSALINER/"+filepath);
			        	bean1.setBunkerCode(surveyorCode);
						bean.add(bean1);
			           
			        }
			    }
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<CommonUtilityBean> getVoyageList(String vesselCode) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = BunkerSurveyorQueryUtil.sGetCargoArrivalVoyageList;	
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode, vesselCode });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				//objbean.setSectorName(String.valueOf(row.get("sectorName")));
				objbean.setSectorId(String.valueOf(row.get("sectorId")));
				objbean.setCvslOptr(String.valueOf(row.get("cvslOptr"))); 
				objbean.setVesselname(String.valueOf(row.get("vesselname"))); 
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}
	

	@Override
	public BunkerSurveyorResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception {
		BunkerSurveyorResultBean objResultBean = new BunkerSurveyorResultBean();
		Connection conn = null;
		BunkerSurveyorBean objBunkerRateBean = null;
		boolean isSuccess = false;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			conn = dataSource.getConnection();


			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			objBunkerRateBean = new BunkerSurveyorBean();
			objBunkerRateBean = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL, new Object[] { bunkerConfRefNo },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));

			Email email = new Email();
			String fromEmailId = "appsupport@marsaocean.com";
 			String toMailIds = CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorEmail());
			if (toMailIds.isEmpty()) {
				toMailIds = "appsupport@marsaocean.com";
			}
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String[] ccEmailAddress = getMailIdSeparate("appsupport@marsaocean.com");
			email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("Dear " + CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorContPerson()) + ",<br> Good day<br><br>");
			sb.append("We would like to appoint your good office as “"+ objBunkerRateBean.getType() +"” for the subject vessel.");
			sb.append("<div style=\"width:100%\"> " + "</b></div><br><br>");
			 			
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Quantity</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Port</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supply Date</th>"
					/*
					 * +
					 * "<th style=\"padding: 10px; background-color: #19a9d5;\">Bunker Supplier</th>"
					 */
					+ "</thead>");
			sb.append("<tbody style=\"background: #efeded;\">");
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\\\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getQty() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getPort() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getSupplyDate() + " - "+ objBunkerRateBean.getSupplyToDate() + "</td>";
			/*
			 * sTrHtml +=
			 * "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
			 * + objBunkerRateBean.getSupplierName() + "</td>";
			 */
			sTrHtml += "</tr> ";

			sb.append(sTrHtml);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");
			
			sb.append("Best Regards <br>");

			sb.append(CommonUtil.returnEmptyForNull("Shareen") + "<br><br>");

			email.setBodyHtml(sb.toString());
			email.setSubject(objBunkerRateBean.getVesselName() + " - Bunker Surveyor Appointment @ " + objBunkerRateBean.getPort());

			MailUtility.sendMail(email, "");

			isSuccess = true;
			objResultBean.setSuccess(isSuccess);

		} catch (DataAccessException e) {
			isSuccess = false;
			objResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error in Email Sent", e);
		}

		return objResultBean;
	}
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}
	
}
