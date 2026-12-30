package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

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

import com.feedertech.commercial.purchaseOrder.PurchaseOrderBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAOImpl;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class LabInvoiceConfDAOImpl implements LabInvoiceConfDAO{
	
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
	public List<LabInvoiceConfBean> getTenderList() {
		List<LabInvoiceConfBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(LabInvoiceConfQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(LabInvoiceConfBean.class));
			if (tenderCalendarList.size() > 0) {
				for (LabInvoiceConfBean row : tenderCalendarList) {
					row.setFiles(fetchFileName(row.getBunkerCode().toString()));
				}
			}
		} catch ( Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3703","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return tenderCalendarList;
	}

	private List<LabInvoiceConfBean> fetchFileName(String bunkerCode) {
		List<LabInvoiceConfBean> bean = new ArrayList<>();

		try {
			String filepath = ConfigurationProps.exportFilesPath+"/"+bunkerCode;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	LabInvoiceConfBean bean1=new LabInvoiceConfBean();
			        	bean1.setFilename(fileEntry.getName());
			        	bean1.setFilepath("/MARSALINER/"+filepath);
			        	bean1.setBunkerCode(bunkerCode);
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
	public boolean saveremarks(LabInvoiceConfResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		
		boolean result = false;
		try {
			int i = jdbcTemplate.update(LabInvoiceConfQueryUtil.INSERT, new Object[] { objSOACustomerBean.getBunkerconfNumber(), objSOACustomerBean.getRemarks() });
			if (i > 0) {
				result = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	

	@Override
	public List<LabInvoiceConfBean> getTenderList1(LabInvoiceConfBean LabInvoiceConfBean) {
		List<LabInvoiceConfBean> tenderCalendarList = new ArrayList<>();
		String whereCond = "";
		try {

			if (LabInvoiceConfBean.getVendor() != null && !LabInvoiceConfBean.getVendor().isEmpty()) {
				whereCond = whereCond + " and po.supplier_id='" + LabInvoiceConfBean.getVendor() + "'";
			}
			if (LabInvoiceConfBean.getVessel() != null && !LabInvoiceConfBean.getVessel().isEmpty()) {
				whereCond = whereCond + " and vessel_id='" + LabInvoiceConfBean.getVessel() + "'";
			}

			if (LabInvoiceConfBean.getVoyage() != null && !LabInvoiceConfBean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and voyage_id='" + LabInvoiceConfBean.getVoyage() + "'";
			}
			if (LabInvoiceConfBean.getPort() != null && !LabInvoiceConfBean.getPort().isEmpty()) {
				whereCond = whereCond + " and supplied_port='" + LabInvoiceConfBean.getPort() + "'";
			}
			tenderCalendarList = jdbcTemplate.query(LabInvoiceConfQueryUtil.GET_SURVEY_LIST + whereCond + " order by  bun.bun_ref_no asc", new BeanPropertyRowMapper<>(LabInvoiceConfBean.class));

			

		} catch (DataAccessException e) {
			
             e.printStackTrace();
		}
		return tenderCalendarList;
	}

	@Override
	@Transactional
	public LabInvoiceConfBean addTender(LabInvoiceConfBean LabInvoiceConfBean, String userId) throws CustomException {
		boolean isAdded = false;
		String bunkerConfNo = "";
		String combineNo = "";
		//LabInvoiceConfBean bean = new LabInvoiceConfBean();
//		int row1 = 1;
		
	//	String tenderContract = LabInvoiceConfBean.getTenderContract();
		String port = LabInvoiceConfBean.getPort();
		String type = LabInvoiceConfBean.getType();
		String inv = LabInvoiceConfBean.getInv();

		String BCNumber = LabInvoiceConfBean.getBunkerconfNumber();
		String vessel = LabInvoiceConfBean.getVessel();
		String voyage = LabInvoiceConfBean.getVoyage();
		
		String vendor = LabInvoiceConfBean.getVendor();
		Double vendorFee = Double.valueOf(LabInvoiceConfBean.getVendorFee());
		
		String vendorDate = LabInvoiceConfBean.getVendorDate();
		String remarks = LabInvoiceConfBean.getRemarks();
		Double quantity=LabInvoiceConfBean.getQuantity();
		LabInvoiceConfBean bean = new LabInvoiceConfBean();	
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		try {
			Integer currencyCheck = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCurrencyLab,new Object [] { vendor },Integer.class);
			if(currencyCheck > 0) {
				
			String Bunkercode="";
			int count = 0;
			if (type.equalsIgnoreCase("Bunker Quantity Survey")) {
				count = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCountofExist,new Object [] { inv, vendorDate, port, BCNumber } ,Integer.class);
			} else {
				count = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCountofExist1,new Object [] { inv, vendorDate, port } ,Integer.class);
			}
			if (count == 0) {
			Bunkercode = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.GENERATE_CODE,
					String.class);
			
			Object[] params = new Object[] {inv,Bunkercode,port,type, BCNumber, vessel, voyage, vendor,vendorFee,vendorDate,remarks,quantity,LabInvoiceConfBean.getFoquantity(),LabInvoiceConfBean.getGoquantity() ,userId};
			int row = jdbcTemplate.update(LabInvoiceConfQueryUtil.ADD, params);

			isAdded = true;
			//Generate PO
			if(isAdded = true){
				
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				
				if(!LabInvoiceConfBean.getBunkerconfNumber().isEmpty()){
				String voyageFlag="";
				String RequestNo="";
				RequestNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.GetRequestNo, String.class,
						LabInvoiceConfBean.getBunkerconfNumber());
				  voyageFlag = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.getVoyageFlag, String.class,
						  RequestNo);
				
				
				if ("T".equalsIgnoreCase(voyageFlag)) {
					bunkerConfNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.POGENERATIONTSEQUENCE, String.class);
				}else{
					bunkerConfNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.genBunkerConfirmationNo, String.class);
				}
				}else{
					bunkerConfNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.genBunkerConfirmationNo, String.class);
	
				}
				
				
				
				String purchaseOrderNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.generatePurchaseOrderId, String.class);
				combineNo = purchaseOrderNo + "/" + bunkerConfNo + "/" + vessel;
				LabInvoiceConfBean.setCombineNo(combineNo);

				

				purchaseOrder = insertPOBunkerSuppliedHeaderForApproval(LabInvoiceConfBean, bunkerConfNo, purchaseOrderNo, userDetails.getUserId());

				int row1 = jdbcTemplate.update(LabInvoiceConfQueryUtil.UPDATE_Code,bunkerConfNo, Bunkercode);
				
		
				

				bean.setBunkerCode(Bunkercode);
				bean.setSuccess(true);
			}
		
			
			} else {
				bean.setSuccess(false);		
				bean.setMessage("Data Already exist for this Date of Survey, Port & Invoice No!");
			}
			}else {
				bean.setSuccess(false);		
				bean.setMessage("Currency Differs in Vendor Master and Vendor Tariff!");
			}
		} catch (DataAccessException e) {
		
			e.printStackTrace();
			
		}

		return bean;
	}
	
	private List<PurchaseOrderBean> getPurchaseOrderDetailListForApproval(LabInvoiceConfBean LabInvoiceConfBean) {
		List<PurchaseOrderBean> dtlDataList = new ArrayList<>();
		PurchaseOrderBean purchaseOrder1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.getpurchaseDtl,
					new Object[] { LabInvoiceConfBean.getBunkerconfNumber() });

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

	private PurchaseOrderBean insertPOBunkerSuppliedHeaderForApproval(LabInvoiceConfBean LabInvoiceConfBean, String genBunkerConId, String genPurchaseOrderId, String userId) {
		
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		String ledgerDate = month + "/" + day + "/" + year;
		try {		

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.getSupplierDtl,
					new Object[] { LabInvoiceConfBean.getVendor() });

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

			//Inlcuded logic to pick Exchange rate based on the (current) date - Akhil advise 
	        LocalDate currentDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        String formattedDate = currentDate.format(formatter);
	        Double exchangeRate = commonUtilityDAO.getDatebasedExchangeRate(purchaseOrder.getCurrencyCode(), formattedDate);
	        purchaseOrder.setExgRate(exchangeRate);
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise

			int iPOHdr = jdbcTemplate.update(LabInvoiceConfQueryUtil.insertPOBunkerSupplied, genPurchaseOrderId, LabInvoiceConfBean.getVoyage(),
					LabInvoiceConfBean.getVessel().split("-")[0], LabInvoiceConfBean.getPort(), purchaseOrder.getRequestNo(), userId, purchaseOrder.getSupplierCode(),
					LabInvoiceConfBean.getSupplyDate(), LabInvoiceConfBean.getSupplyToDate(), purchaseOrder.getExgRate(), 
					purchaseOrder.getContactPerson(),
					purchaseOrder.getTelephoneNo(), purchaseOrder.getFaxNo(), genBunkerConId, "C0001",
					LabInvoiceConfBean.getVendorDate(),LabInvoiceConfBean.getInv());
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
			
			String surveyoraccthead 	= jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.GET_ACCT_HEAD,new Object [] {LabInvoiceConfBean.getVendor()} ,String.class);
           
			Double bcamount=0.0,tcamount=0.0;
			if(!purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD") && (purchaseOrder.getExgRate() < 1 || purchaseOrder.getExgRate() > 1)) {
				bcamount = (LabInvoiceConfBean.getVendorFee() / purchaseOrder.getExgRate());
				tcamount = LabInvoiceConfBean.getVendorFee();
			} else if (purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD")) {
				bcamount = LabInvoiceConfBean.getVendorFee();
				tcamount = purchaseOrder.getExgRate() * LabInvoiceConfBean.getVendorFee();
			} else {
				bcamount = (LabInvoiceConfBean.getVendorFee() / purchaseOrder.getExgRate());
				tcamount = LabInvoiceConfBean.getVendorFee();
			}
			int ph = 	jdbcTemplate.update(LabInvoiceConfQueryUtil.insertPurchaseInvoiceHdr_DRAFT_BUNKER,
					purchaseDraftNo, "D",genBunkerConId,surveyoraccthead,
					LabInvoiceConfBean.getVendorDate(), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
					"Draft Purchase Invoice Generated For Bunker Lab Invoice Confirmation "+genBunkerConId, LabInvoiceConfBean.getRemarks(), 
					LabInvoiceConfBean.getVendorDate(),
					//--bunkerRateBean.getSurveyFee()*purchaseOrder.getExgRate(),bunkerRateBean.getSurveyFee(),
					bcamount,tcamount,
					"C0001",
					userId, LabInvoiceConfBean.getVessel().split("-")[0], LabInvoiceConfBean.getVoyage(), null, purchaseDraftNo,"N"
				);
			
		int ph1=	jdbcTemplate.update(LabInvoiceConfQueryUtil.insertPurchaseInvoiceDTL_inTempINS,
				purchaseDraftNo,
				    AccountsConstants.LAB_INVOICE_FEES, "Purchase Invoice Generated For Bunker Lab Invoice Confirmation "+genBunkerConId,
					purchaseOrder.getCurrencyCode(),
					purchaseOrder.getExgRate(), 
					//--bunkerRateBean.getSurveyFee(),bunkerRateBean.getSurveyFee()*purchaseOrder.getExgRate(),
					tcamount,bcamount,
					LabInvoiceConfBean.getVessel().split("-")[0],
					LabInvoiceConfBean.getVoyage(), AccountsConstants.SURVEYOR_FEES_SG, LabInvoiceConfBean.getVendor(),
					LabInvoiceConfBean.getPort(), LabInvoiceConfBean.getVendor(),"C0001",
					purchaseDraftNo,1);
		


		} catch (DataAccessException e) {
			e.printStackTrace();
		} 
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
	/*private boolean insertPOBunkerSuppliedDetailForApproval(LabInvoiceConfBean LabInvoiceConfBean, PurchaseOrderBean purchaseOrder, String genPurchaseOrderId,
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
							Double.parseDouble(df.format(LabInvoiceConfBean.getVendorFee() * purchaseOrder.getExgRate())),
							0,"Purchase Order Generated for vendor Confirmation Fee '-'" +genPurchaseOrderId, "", LabInvoiceConfBean.getVoyage(),
							LabInvoiceConfBean.getVessel(), "", AccountsConstants.SURVEYOR_FEES_SG, acctHeadCode,
							Double.parseDouble(df.format(LabInvoiceConfBean.getVendorFee())), 0, ++slno, "C0001");
					
				
					totalSupplyQtyAmt = totalSupplyQtyAmt + LabInvoiceConfBean.getVendorFee();
					
					jdbcTemplate.update(BunkerSurveyorQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(),
							AccountsConstants.OTHER_SURVEY_FEE, purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
							Double.parseDouble(df.format(totalSupplyQtyAmt LabInvoiceConfBean.getVendorFee() * purchaseOrder.getExgRate())), "Purchase Order Generated for Vendor Confirmation Fee '-'" +genPurchaseOrderId, "", LabInvoiceConfBean.getVoyage(),
							LabInvoiceConfBean.getVessel(), "", AccountsConstants.OTHER_SURVEY_FEE_SG, 
							acctHeadCode, 0, Double.parseDouble(df.format(totalSupplyQtyAmtLabInvoiceConfBean.getVendorFee())), ++slno,
							"C0001");

					jdbcTemplate.update(BunkerSurveyorQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(),
							LabInvoiceConfBean.getVoyage(),	LabInvoiceConfBean.getVessel(), Double.parseDouble(df.format(LabInvoiceConfBean.getVendorFee() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(LabInvoiceConfBean.getVendorFee())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder.getQtyReq(), AccountsConstants.SURVEYOR_FEES_SG, AccountsConstants.SURVEYOR_FEES,
							1);

			}
			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return isSuccess;
	}*/

	@Override
	public LabInvoiceConfResultBean getTenderCalendar(String bunkerCode) {
		
		LabInvoiceConfResultBean LabInvoiceConfResultBean = new LabInvoiceConfResultBean();
		try {
			LabInvoiceConfBean bean = new LabInvoiceConfBean();
			bean=jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.EDIT, new Object[] { bunkerCode },
					new BeanPropertyRowMapper<>(LabInvoiceConfBean.class));
			//String fileNames=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			LabInvoiceConfResultBean.setFiles(fetchFileName(bunkerCode));

			LabInvoiceConfResultBean.setLabInvoiceConfBean(bean);
		//	BunkerSurveyorResultBean.setVessel(bean);

			LabInvoiceConfResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return LabInvoiceConfResultBean;
	}

	@Override
	public LabInvoiceConfResultBean getTender(String tenderCalendarId) {
		
		Integer value = null;
		LabInvoiceConfResultBean LabInvoiceConfResultBean = new LabInvoiceConfResultBean();
		try {
			LabInvoiceConfBean bean = new LabInvoiceConfBean();
			bean=jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.FETCH_DETAILS, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(LabInvoiceConfBean.class));
			//String fileNames=jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			
			LabInvoiceConfResultBean.setLabInvoiceConfBean(bean);
		//	BunkerSurveyorResultBean.setVessel(bean);

			LabInvoiceConfResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return LabInvoiceConfResultBean;
	}

	@Override
	public LabInvoiceConfBean updateTenderCalendar(LabInvoiceConfBean LabInvoiceConfBean, String userId) throws CustomException {
		boolean isAdded = false;
		

		String DbCode = LabInvoiceConfBean.getBunkerCode();
		String inv = LabInvoiceConfBean.getInv();

		String port = LabInvoiceConfBean.getPort();
		String type = LabInvoiceConfBean.getType();

		String BCNumber = LabInvoiceConfBean.getBunkerconfNumber();
		String vessel = LabInvoiceConfBean.getVessel();
		String voyage = LabInvoiceConfBean.getVoyage();
		
		String vendor = LabInvoiceConfBean.getVendor();
		Double vendorFee = LabInvoiceConfBean.getVendorFee();
		
		String vendorDate = LabInvoiceConfBean.getVendorDate();
		
		String remarks = LabInvoiceConfBean.getRemarks();
		//String vendorcode=LabInvoiceConfBean.getVendorNo();
		String vendorcode = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.vendorcode, String.class, DbCode);
		Double quantity = LabInvoiceConfBean.getQuantity();
		LabInvoiceConfBean bean =new  LabInvoiceConfBean();
		try {
			
			int count = 0;
			if (type.equalsIgnoreCase("Bunker Quantity Survey")) {
				count = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCountofExistUpdate,new Object [] { inv, vendorDate, port, BCNumber, DbCode } ,Integer.class);
			} else {
				count = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCountofExistUpdate1,new Object [] { inv, vendorDate, port, DbCode } ,Integer.class);
			}
			if (count == 0) {
				Object[] params = new Object[] {inv,DbCode,  port, type,vendorDate, BCNumber, vessel, 
						voyage,vendor,vendorFee,remarks,quantity,LabInvoiceConfBean.getFoquantity(),LabInvoiceConfBean.getGoquantity() ,userId,DbCode };
				int row = jdbcTemplate.update(LabInvoiceConfQueryUtil.UPDATE_TENDER_CALENDAR, params);
				int row1 = jdbcTemplate.update(LabInvoiceConfQueryUtil.UPDATE_PO, vendorDate,vendorcode);
				
				//update in Purchase Invoice Draft
				 jdbcTemplate.update(LabInvoiceConfQueryUtil.UPDATE_POD_HDR, vendorDate,remarks,vendorDate,vendorcode);
							
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				bean.setBunkerCode(DbCode);
				bean.setSuccess(true);
			} else {
				bean.setSuccess(false);
				bean.setMessage("Data Already exist for this Date of Survey, Port & Invoice No!");
			}
			
			if(LabInvoiceConfBean.getFiles1().size() > 0) {
			for (LabInvoiceConfBean labInvoiceConfBeanNew : LabInvoiceConfBean.getFiles1()) {
				 jdbcTemplate.update(LabInvoiceConfQueryUtil.Delete_FILES, DbCode,labInvoiceConfBeanNew.getFilename()); 
				 try
			        { 
					 String filepath = ConfigurationProps.quotationFilesPath+"/"+DbCode+"/"+labInvoiceConfBeanNew.getFilename();//+"LabInvoiceCon"+"/"
					 //filepath = "E:/NewFolder" +"/"+DbCode+"/"+labInvoiceConfBeanNew.getFilename();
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
			LabInvoiceConfBean newBean = new LabInvoiceConfBean();
			newBean.setFiles(jdbcTemplate.query(LabInvoiceConfQueryUtil.getFileListDraftPIN, new Object[] { vendorcode }, new BeanPropertyRowMapper<>(LabInvoiceConfBean.class)));

			if(newBean.getFiles() != null && !newBean.getFiles().isEmpty() && newBean.getFiles().size() > 0) {
			for (LabInvoiceConfBean newBeanSub : newBean.getFiles()) {
				 jdbcTemplate.update(LabInvoiceConfQueryUtil.Delete_DratPIN_FILES, newBeanSub.getPuchaseInvoiceNo(),newBeanSub.getFilename()); 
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

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			e.printStackTrace();
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public LabInvoiceConfBean deleteTenderCalendar(String tenderCalendarId) {

		int value = 0;
		String approveStatus = "";
		LabInvoiceConfBean bean = new LabInvoiceConfBean();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String vendorCode = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.vendorcode, String.class, tenderCalendarId);

			String bunkerCode = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.GET_BUNKER_CODE, String.class, vendorCode);

			approveStatus = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.ApproveCheck, new Object[] { vendorCode }, String.class);

			if (approveStatus.equals("Y")) {
				bean.setMessage("Purchase Invoice Approved for this Lab Invoice Confirmation!");
				bean.setSuccess(false);
			} else {
				LabInvoiceConfBean newBean1 = new LabInvoiceConfBean();
				newBean1.setFiles(jdbcTemplate.query(LabInvoiceConfQueryUtil.getFileList, new Object[] { bunkerCode }, new BeanPropertyRowMapper<>(LabInvoiceConfBean.class)));

				if (newBean1.getFiles() != null && !newBean1.getFiles().isEmpty() && newBean1.getFiles().size() > 0) {
					for (LabInvoiceConfBean bunkerSurveyorBeanNew : newBean1.getFiles()) {
						jdbcTemplate.update(LabInvoiceConfQueryUtil.Delete_FILES, bunkerSurveyorBeanNew.getPuchaseInvoiceNo(), bunkerSurveyorBeanNew.getFilename());
						try {
							String filepathSur = ConfigurationProps.quotationFilesPath + bunkerSurveyorBeanNew.getPuchaseInvoiceNo() + "/" + bunkerSurveyorBeanNew.getFilename();
							Files.deleteIfExists(Paths.get(filepathSur));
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
				LabInvoiceConfBean newBean2 = new LabInvoiceConfBean();
				newBean2.setFiles(
						jdbcTemplate.query(LabInvoiceConfQueryUtil.getFileListDraftPIN, new Object[] { vendorCode }, new BeanPropertyRowMapper<>(LabInvoiceConfBean.class)));

				if (newBean2.getFiles() != null && !newBean2.getFiles().isEmpty() && newBean2.getFiles().size() > 0) {
					for (LabInvoiceConfBean newBeanSub : newBean2.getFiles()) {
						jdbcTemplate.update(LabInvoiceConfQueryUtil.Delete_DratPIN_FILES, newBeanSub.getPuchaseInvoiceNo(), newBeanSub.getFilename());
						try {
							String filepathDraft = ConfigurationProps.quotationFilesPath + newBeanSub.getPuchaseInvoiceNo() + "/" + newBeanSub.getFilename();
							Files.deleteIfExists(Paths.get(filepathDraft));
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

				jdbcTemplate.update(LabInvoiceConfQueryUtil.delete, tenderCalendarId);
				jdbcTemplate.update(LabInvoiceConfQueryUtil.deletepo, vendorCode);

				// delete in Purchase Order
				jdbcTemplate.update(LabInvoiceConfQueryUtil.deleteInPurchaseOrderDtl, vendorCode);
				jdbcTemplate.update(LabInvoiceConfQueryUtil.deleteInPurchaseOrderHdr, vendorCode);

				jdbcTemplate.update(LabInvoiceConfQueryUtil.deleteSurveyorFiles, vendorCode);
				jdbcTemplate.update(LabInvoiceConfQueryUtil.deleteDraftPINFiles, vendorCode);
				
				bean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return bean;
	}

	@Override
	public List<CommonUtilityBean> getSurveyor(String port) {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.GETSURVEYOR ,port);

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
	public List<CommonUtilityBean> getVendorFee(String vendor, String type) {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.GET_VENDOR_FEE ,vendor , type);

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
	public List<CommonUtilityBean> getSector(String vessel) {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.GETBCNO ,vessel);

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
	public void insertFiles(String vendorNo, String filename, String path) {
		int countCheckSur = 0;
		String draftInvoiceNo = null;
		try {
			 	jdbcTemplate.update(LabInvoiceConfQueryUtil.INSERT_FILES, new Object[] { vendorNo, filename,path });
			 	countCheckSur = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.checkCountofDraftPurIn,new Object [] { vendorNo } ,Integer.class);
			 	draftInvoiceNo = jdbcTemplate.queryForObject(LabInvoiceConfQueryUtil.getPurDraftInvNo, String.class, vendorNo);
			 	if (countCheckSur > 0) {
					FileCopyThread(vendorNo, draftInvoiceNo);			 		
			 	}
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	private void FileCopyThread(String vendorNo, String draftInvoiceNo) {
		System.out.println("Thread");

		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(LabInvoiceConfQueryUtil.getFileList, new Object[] { vendorNo }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath  +"/"+ vendorNo;
				String DestinationPath = ConfigurationProps.quotationFilesPath +"/"+ draftInvoiceNo;
				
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

	@Override
	public LabInvoiceConfResultBean getSupplierList() throws CustomException {
		LabInvoiceConfResultBean supplierList = new LabInvoiceConfResultBean();
		List<SelectivityBean> labList = new ArrayList<>();
		try {
			labList = jdbcTemplate.query(LabInvoiceConfQueryUtil.sGetSupplierList,new BeanPropertyRowMapper<>(SelectivityBean.class));
			supplierList.setLabList(labList);
			
		} catch (DataAccessException e) {
			throw new CustomException("Error in Get Supplie List");
		}
		return supplierList;
	}

/*Override
	public String excellexport(LabInvoiceConfBean objWholeData, String filepath) throws IOException {
		String fileName = "";
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			XSSFSheet excelsheet = workbook.createSheet("LabInvoiceConf-List");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			
			writeExcel(workbook, filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath) {
		String l_str_file_out = filePath  +File.separator + "/Lab Invoice Confirmation"  + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, LabInvoiceConfBean objWholeData, XSSFCellStyle subHeaderStyle) {

		List<Map<String, Object>> bean = jdbcTemplate.queryForList(LabInvoiceConfQueryUtil.GET_LIST, new Object[] {});
		try {
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			int rCount = 4;

			for (Map<String, Object> values : bean) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("porefNo").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("inv").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("vessel").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("voyage").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("port").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("vendorDate").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("vendor").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("type").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("vendorFee").toString());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.get("bunkerConfNumber").toString());

				rCount = rCount + 1;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 3);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Survey Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Lab Analysis Type");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor Fee");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Bunker Confirmation Date");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Lab Invoice Confirmation");
	}*/
	

	
	
	
}
