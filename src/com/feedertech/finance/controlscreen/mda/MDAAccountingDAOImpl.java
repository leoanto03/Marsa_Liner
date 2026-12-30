package com.feedertech.finance.controlscreen.mda;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteDAO;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;

@Repository
public class MDAAccountingDAOImpl implements MDAAccountingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MDAAccountingDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	CommonUtilityDAO objCommonUtilityDAO;
	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;
	@Autowired
	PurchaseCreditNoteDAO objPurchaseCreditNoteDAO;
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.otherserverPath}")
	private String otherCreditsServerPath;
	
	@Value("${file.upload.otherabsolutePath}")
	private String otherCreditsLocalPath;
	
	@Value("${file.upload.otherserverDebitPath}")
	private String otherDebitsServerPath;
	
	@Value("${file.upload.otherabsoluteDebitPath}")
	private String otherDebitsLocalPath;

	// get list
	@Override
	public List<MDAAccountingBean> getMDAList(MDAAccountingBean objMDAAccountingBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<MDAAccountingBean> companyList = new ArrayList<>();

		List<MDAAccountingBean> lMdaList = new ArrayList<>();
		try {

			String sDynamicQuery = "";

			// if(!userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			// sDynamicQuery=MDAAccountingUtil.GET_MDA_LIST;
			//
			// }
			// else{

			sDynamicQuery = MDAAccountingUtil.GET_MDA_LIST1;

			// }
			companyList = jdbcTemplate.query(MDAAccountingUtil.getCompanys, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
					MDAAccountingBean.class));

			String companyCode = userDetails.getCompanyCode();

			String companyCodes = null;

			for (MDAAccountingBean bean : companyList) {

				if (companyCodes == null) {

					companyCodes = "'" + bean.getCompanyCode() + "'";
				} else {

					companyCodes = companyCodes + "," + "'" + bean.getCompanyCode() + "'";
				}
			}

			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				sDynamicQuery += " and supplierCode in ( select acct_head_code from vendor_agent_mapping WHERE  " + " EMP_ID='" + userDetails.getUserId() + "') order by year,month";
			}

			if (objMDAAccountingBean.getYear() == 0 && objMDAAccountingBean.getMonth() == 0) {

				if (userDetails.getUserId().equalsIgnoreCase("M001")) {

					lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

				} else {

					lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")  order by suppliername,year,month",
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));

				}
			} else {

				if (objMDAAccountingBean.getYear() != 0) {

					sDynamicQuery = sDynamicQuery + " and year = " + objMDAAccountingBean.getYear();

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ") order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (objMDAAccountingBean.getMonth() != 0) {

					sDynamicQuery = sDynamicQuery + " and month = " + objMDAAccountingBean.getMonth();

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")   order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") && !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null)
						&& objMDAAccountingBean.getSupplierCode() != null && objMDAAccountingBean.getSupplierCode() != "" && !objMDAAccountingBean.getSupplierCode().isEmpty()) {
					sDynamicQuery = sDynamicQuery + " and supplierCode = " + "'" + objMDAAccountingBean.getSupplierCode() + "'";

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + "   order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")   order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (objMDAAccountingBean.getMonth() != 0 && objMDAAccountingBean.getYear() != 0) {

					sDynamicQuery = sDynamicQuery + " and month = " + objMDAAccountingBean.getMonth() + " and year = " + objMDAAccountingBean.getYear();
					;

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")  order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (objMDAAccountingBean.getMonth() != 0
						&& (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") && !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) && objMDAAccountingBean
								.getSupplierCode() != null)) {

					sDynamicQuery = sDynamicQuery + " and month = " + objMDAAccountingBean.getMonth() + " and supplierCode = " + "'" + objMDAAccountingBean.getSupplierCode() + "'";
					;

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ") order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (objMDAAccountingBean.getYear() != 0
						&& (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") && !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) && objMDAAccountingBean
								.getSupplierCode() != null)) {

					sDynamicQuery = sDynamicQuery + " and year = " + objMDAAccountingBean.getYear() + " and supplierCode = " + "'" + objMDAAccountingBean.getSupplierCode() + "'";
					;

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + "order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")  order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

				if (objMDAAccountingBean.getYear() != 0
						&& objMDAAccountingBean.getMonth() != 0
						&& (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") && !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) && objMDAAccountingBean
								.getSupplierCode() != null)) {

					sDynamicQuery = sDynamicQuery + " and year = " + objMDAAccountingBean.getYear() + " and month = " + objMDAAccountingBean.getMonth() + " and supplierCode = "
							+ "'" + objMDAAccountingBean.getSupplierCode() + "'";
					;

					if (userDetails.getUserId().equalsIgnoreCase("M001")) {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " order by suppliername,year,month", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					} else {

						lMdaList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")  order by suppliername,year,month",
								new BeanPropertyRowMapper<>(MDAAccountingBean.class));

					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaList;
	}

	@Override
	public List<MDAAccountingBean> getMdaAgentList() {
		List<MDAAccountingBean> lMdaList = new ArrayList<>();
		try {
			// System.out.println(MDAAccountingUtil.GET_MDA_AGENT_LIST_UNI);
			// String
			// sDynamicQuery=MDAAccountingUtil.GET_MDA_AGENT_LIST;GET_MDA_AGENT_LIST_UNI
			String sDynamicQuery = MDAAccountingUtil.GET_MDA_AGENT_LIST_UNI;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (userDetails.isAgent()) {
				sDynamicQuery += " and supplierCode in ( select acct_head_code from vendor_agent_mapping WHERE  " + " EMP_ID='" + userDetails.getUserId() + "')";
			}
			lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername,year,month ", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaList;
	}

	@Override
	
	public List<MDAAccountingBean> getMDAMonthlyList(String agentCode, int month, int year, String companyCode) {
		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
		List<MDAAccountingBean> lMdaMonthlyList1 = new ArrayList<>();
		List<MDAAccountingBean> allPendingList = new ArrayList<>();
		List<MDAAccountingBean> allMBKPendingList = new ArrayList<>();
		List<MDAAccountingBean> list = new ArrayList<>();
		HashSet<MDAAccountingBean> lookup = new HashSet<>();

		try {
			double balRP = 0;
			double balRR = 0;
			double newBal = 0;
			double openingBalance = 0;
			double openingBalancebc = 0;
			double balRPbc = 0;
			double balRRbc = 0;
			double newBalbc = 0;
			int realmonth = month;
			int realyear = year;
			String realmonthyear = "";
			
			if(String.valueOf(month).length()>1){
				realmonthyear = (String.valueOf(year)+"-"+String.valueOf(month)).trim();
			} else{
				realmonthyear = (String.valueOf(year)+"-"+"0"+String.valueOf(month)).trim();
			}
			
			String mdastatus = "";
			
			Integer count = jdbcTemplate.queryForObject(
					"select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
							month, year , agentCode, companyCode }, Integer.class);
			if(count>0){
			mdastatus = jdbcTemplate.queryForObject(
						"select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
								month, year , agentCode, companyCode }, String.class);
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (companyCode.equals("C0017"))
				lMdaMonthlyList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST, new Object[] { agentCode, month, year, companyCode, agentCode, month, year,
						companyCode, userDetails.getUserId() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			// if(companyCode.equals("C0001")){

			lMdaMonthlyList1 = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST1,
					new Object[] { agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			
			// ADDED BY SUGAND	
			
			String monthyear ="";
			if(String.valueOf(month).length()>1){
				monthyear = (String.valueOf(year)+"-"+String.valueOf(month)).trim()+"%";
			} else{
				monthyear = (String.valueOf(year)+"-"+"0"+String.valueOf(month)).trim()+"%";
			}
			
			
			
			
//			allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA,
//					new Object[] { month, year, monthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode, realmonthyear },
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			
			if(month>5 && year<=2022 && !mdastatus.equalsIgnoreCase("Submitted")){
				
				
				if(agentCode.equalsIgnoreCase("VSIM0006")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_MBK_PENDING_DA_CHANGES,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode  },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
//					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_MBK_PENDING_DA_CHANGES_NEW,
//							new Object[] { month, year, realmonthyear , companyCode, agentCode,month, year, realmonthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode,month, year, monthyear , companyCode, agentCode, realmonthyear,month, year, monthyear , companyCode, agentCode, realmonthyear, month, year, monthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode },
//							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
				}else if(agentCode.equalsIgnoreCase("VMBK0004")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_MUMBAI,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode, monthyear },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}else if(agentCode.equalsIgnoreCase("VMBK0001")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_MBK_MUN,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}else{
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_CHANGES,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode, monthyear },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}
				
					
				

				
				
			
			
			
			lMdaMonthlyList1.addAll(allPendingList);
			
			
			

			
			}else if((year == 2023 || year == 2024 || year == 2025) && !mdastatus.equalsIgnoreCase("Submitted")){
				
				
				if(agentCode.equalsIgnoreCase("VSIM0006")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_MBK_PENDING_DA_CHANGES,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode  },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
//					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_MBK_PENDING_DA_CHANGES_NEW,
//							new Object[] { month, year, realmonthyear , companyCode, agentCode,month, year, realmonthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode,month, year, monthyear , companyCode, agentCode, realmonthyear,month, year, monthyear , companyCode, agentCode, realmonthyear, month, year, monthyear , companyCode, agentCode, month, year, monthyear , companyCode, agentCode },
//							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
				}else if(agentCode.equalsIgnoreCase("VMBK0004")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_MUMBAI,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode, monthyear },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}else if(agentCode.equalsIgnoreCase("VMBK0001")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_MBK_MUN,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}else if(agentCode.equalsIgnoreCase("VGLO0004") || agentCode.equalsIgnoreCase("VPTM0001")){
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_INDONESIA_PTE,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode, monthyear },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}else{
					allPendingList = jdbcTemplate.query(MDAAccountingUtil.GET_FULL_PENDING_DA_CHANGES,
							new Object[] {  month, year, realmonthyear , companyCode, agentCode, monthyear },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				}
				
					
				

				
				
			
			
			
			lMdaMonthlyList1.addAll(allPendingList);
			
			
			

			
			}
			
			
			// END
			// }
			// else{
			//
			// lMdaMonthlyList =
			// jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST_COM,new
			// Object[]{agentCode,month,year,companyCode},
			// new
			// BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));
			// }
			
		

			for (MDAAccountingBean disObj : lMdaMonthlyList1) {
				int invoiceCount =0;
				String query ="", query1 = " and hdr.description like '%"+disObj.getMonthOfYear()+"%'  order by hdr.invoice_no";
				
				int draftcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT, new Object[] { disObj.getSupplierCode(),
						disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
				
				int rejectcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_REJECT, new Object[] { disObj.getSupplierCode(),
						disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
				
				if (rejectcount > 0) {
					
					disObj.setStatus("Rejected");
					
				} else if (draftcount > 0) {
					
					query = DisbursementInvoiceQueryUtil.GET_PDA_NO +""+query1;

					// CODE ADDED ON 24 OCT 2016
					List<SelectivityBean> invoicedftList = jdbcTemplate.query(
							query,
							new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
									disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
					disObj.setInvoicedftList(invoicedftList);
					disObj.setStatus("Draft");

				} else {

					query = DisbursementInvoiceQueryUtil.GET_PIA_NO +""+query1;
					
					List<SelectivityBean> invoiceList = jdbcTemplate.query(query, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(),
							disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(
							SelectivityBean.class));
					disObj.setInvoiceList(invoiceList);
					invoiceCount = invoiceList.size();
					if (invoiceList.size() >= 1) {
						for (SelectivityBean selectivityBean : invoiceList) {
							if (selectivityBean.getId() != null) {
								disObj.setStatus("Approved");
							} else {
								if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
									disObj.setStatus(disObj.getStatus());
								}else{
									disObj.setStatus("Pending");
								}

							}
						}
					} else {
						if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
							disObj.setStatus(disObj.getStatus());
						}else{
							disObj.setStatus("Pending");
						}
						

					}
				}
				if(draftcount == 0 && invoiceCount ==0 && rejectcount ==0 ) {
					System.out.println("Voyage ::::::  "+disObj.getVoyageNo());
					query = DisbursementInvoiceQueryUtil.GET_PDA_NO_APPR +""+query1;
					
					List<SelectivityBean> invoicedftList = jdbcTemplate.query(query,
							new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
									disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
					disObj.setInvoicedftList(invoicedftList);
					if(invoicedftList.size() > 0)
						disObj.setStatus("Draft");
					else
						if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
							disObj.setStatus(disObj.getStatus());
						}else{
							disObj.setStatus("Pending");
						}
					
				}
				
				try {
					String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode1, String.class, disObj.getSupplierCode(),
							disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear(), disObj.getCompanyCode());
				} catch (EmptyResultDataAccessException e) {
				}
				// disObj.setFiles(DisbursementAccountingDAOImpl.fetchFileName(disbursementCode));
				lMdaMonthlyList.add(disObj);
			}

			// balRR =
			// jdbcTemplate.queryForObject("select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and ((month::int<? and year::int=?)  or  (year::int<=?)) and type = 'RR'",
			// new Object[] { agentCode,month,year,(year-1) },Double.class);
			// balRP =
			// jdbcTemplate.queryForObject("select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and ((month::int<? and year::int=?)  or  (year::int<=?)) and type = 'RP'",
			// new Object[] { agentCode,month,year,(year-1) },Double.class);
			
			int monthNew =month;
			if (year == 2018 && month == 10 && agentCode.equalsIgnoreCase("VCEL0001")) {
				month = month;
				monthNew =month-1;
			} else if (year == 2018 && month == 6 && agentCode.equalsIgnoreCase("VMBK0002")) {
				month = month;
				monthNew =month-1;
			} else if (year == 2018 && month == 6 && agentCode.equalsIgnoreCase("VSIM0001")) {
				month = month;
				monthNew =month-1;
			}  else if (year == 2018 &&  month - 5 == 0) {
				month = month;
				monthNew =month;
				year = year;
			}  else if (month - 1 == 0) {
				month = 12;
				monthNew =month;
				year = year - 1;
			} else {
				
				month = month - 1;
				monthNew =month;
				year = year;
			} 
			
			
			
			if(year == 2018 && realmonth - 5 == 0) {
			
				
				try {
					
					int openingBalanceCntMay = jdbcTemplate.queryForObject(
							"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code=?",new Object[] { agentCode,
									month, year, companyCode  }, Integer.class);
					
					if(openingBalanceCntMay > 0){
						openingBalance = jdbcTemplate.queryForObject(
								"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? and company_code=?", new Object[] { agentCode,
										month, year, companyCode  }, Double.class);
						
						openingBalancebc = jdbcTemplate.queryForObject(
								"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? and company_code=?", new Object[] { agentCode,
										month, year, companyCode  }, Double.class);
					}
					
					
					objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
					objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
					
				} catch (EmptyResultDataAccessException e) {
				}
				
			}else{
			
				
				int openingBalanceCnt = jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code=?",new Object[] { agentCode,
								monthNew, year, companyCode }, Integer.class);
				
				if(openingBalanceCnt > 0){
					openingBalance= jdbcTemplate.queryForObject(
							"select distinct coalesce(closing_balance_tc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code=?",new Object[] { agentCode,
									monthNew, year, companyCode }, Double.class);
				}
				
				int openingBalancebcCnt= jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code=?",new Object[] { agentCode,
								monthNew, year, companyCode }, Integer.class);
				
				if(openingBalancebcCnt > 0){
					openingBalancebc= jdbcTemplate.queryForObject(
							"select distinct coalesce(closing_balance_bc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code=?",new Object[] { agentCode,
									monthNew, year, companyCode  }, Double.class);
				}
				
			objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
			objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			
			/*if(openingBalance ==0 || openingBalancebc ==0 )
			{
				try {
					openingBalance = jdbcTemplate.queryForObject(
							"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? ", new Object[] { agentCode,
									month, year }, Double.class);
				} catch (EmptyResultDataAccessException e) {
				}
				try {
					balRR = jdbcTemplate
							.queryForObject(
									"select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('DA','OC','RP')",
									new Object[] { agentCode, month, year }, Double.class);
					newBal = openingBalance + balRR;
					balRP = jdbcTemplate
	
							.queryForObject(
									"select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no  and supplier_code like ? and month::int = ? and year::int= ? and type IN  ('AC','RR','OCR')",
									new Object[] { agentCode, month, year }, Double.class);
				} catch (EmptyResultDataAccessException e) {
				}
				System.out.println((newBal - balRP));
	
				try {
					openingBalancebc = jdbcTemplate.queryForObject(
							"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? ", new Object[] { agentCode,
									month, year }, Double.class);
				} catch (EmptyResultDataAccessException e) {
				}
				try {
					balRRbc = jdbcTemplate
							.queryForObject(
									"select coalesce(sum(bc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('DA','OC','RP')",
									new Object[] { agentCode, month, year }, Double.class);
					newBalbc = openingBalancebc + balRRbc;
					balRPbc = jdbcTemplate
	
							.queryForObject(
									"select coalesce(sum(bc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no  and supplier_code like ? and month::int = ? and year::int= ? and type IN  ('AC','RR','OCR')",
									new Object[] { agentCode, month, year }, Double.class);
				} catch (EmptyResultDataAccessException e) {
				}
				System.out.println((newBalbc - balRPbc));
				objMDAAccountingBean.setRemittancesOpenBalbc((newBalbc - balRPbc));
				objMDAAccountingBean.setRemittancesOpenBal((newBal - balRP));
			}*/
			
			}
			if (year == 2018 && realmonth == 10 && agentCode.equalsIgnoreCase("VCEL0001")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
				objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			}else if (year == 2018 && realmonth == 6 && agentCode.equalsIgnoreCase("VMBK0002")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(8900);
				objMDAAccountingBean.setRemittancesOpenBal(600800);
			}else if (year == 2018 && realmonth == 6 && agentCode.equalsIgnoreCase("VSIM0001")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
				objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			}
			else if (realmonth == 11 && year ==2018 && agentCode.equalsIgnoreCase("VALM0002")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(92502.95);
				objMDAAccountingBean.setRemittancesOpenBal(339485.99);
				
			}else if (realmonth == 7 && year ==2018 && agentCode.equalsIgnoreCase("VEAS0002")) {
				
				objMDAAccountingBean.setRemittancesOpenBalbc(-52018.68);
				objMDAAccountingBean.setRemittancesOpenBal(-6341076.70);
			}
			else if (realmonth == 6 && year ==2021 && agentCode.equalsIgnoreCase("VSIM0005")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(-771373.345);
				objMDAAccountingBean.setRemittancesOpenBal(-771373.345);
			}
			else if (realmonth == 12 && year ==2019 && agentCode.equalsIgnoreCase("VSIM0006")) {
				objMDAAccountingBean.setRemittancesOpenBal(-1181524823.51);
				
			}else if (realmonth == 12 && year ==2019 && agentCode.equalsIgnoreCase("VGLO0006")) {
				objMDAAccountingBean.setRemittancesOpenBal(-1597776.27);
			}
			// objMDAAccountingBean.setExchangeRate((newBal - balRP)/(newBalbc -
			// balRPbc));

			
			//select sum(loss_gain) from msa_exg_gain_loss where mon= ? and yr = ? and supplier = ?
			
			String subStatus = "Pending";
			
			int subCnt = jdbcTemplate.queryForObject(
					"select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
							realmonth, realyear , agentCode, companyCode }, Integer.class);
			if(subCnt > 0) {
				subStatus = jdbcTemplate.queryForObject(
						"select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
								realmonth, realyear , agentCode, companyCode }, String.class);
			}
			
			if(!"Submitted".equalsIgnoreCase(subStatus)) {
				Double exgAmount =  0.0;
				Double exgAmountTC =  0.0;
				String jvNo = "";
				int exgCount = jdbcTemplate.queryForObject(
						"select count(*) from msa_exg_gain_loss where supplier = ? and company = ? and mon = ? and yr = ?",new Object[] { 
								  agentCode, companyCode,realmonth, realyear }, Integer.class);
				
				if(exgCount > 0) {
					exgAmount = jdbcTemplate.queryForObject(
							"select sum(loss_gain) from msa_exg_gain_loss where supplier = ? and company = ? and mon = ? and yr = ?",new Object[] { 
									agentCode, companyCode,realmonth, realyear }, Double.class);
					
					exgAmountTC = jdbcTemplate.queryForObject(
							"select sum(loss_gain_tc) from msa_exg_gain_loss where supplier = ? and company = ? and mon = ? and yr = ?",new Object[] { 
									agentCode, companyCode,realmonth, realyear }, Double.class);
					
					
					jvNo = jdbcTemplate.queryForObject(
							"select journal_no from msa_exg_gain_loss where supplier = ? and company = ? and mon = ? and yr = ? limit 1" ,new Object[] { 
									agentCode, companyCode,realmonth, realyear }, String.class);
					
				}
				
				objMDAAccountingBean.setExgAmount(exgAmount);
				objMDAAccountingBean.setExgAmountTC(exgAmountTC);
				objMDAAccountingBean.setJvNo(jvNo);
			}
			
			lMdaMonthlyList.add(objMDAAccountingBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaMonthlyList;
	}
	
	/*public List<MDAAccountingBean> getMDAMonthlyList(String agentCode, int month, int year, String companyCode) {
		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		List<MDAAccountingBean> lMdaMonthlyList =
		 new ArrayList<MDAAccountingBean>();
		List<MDAAccountingBean> lMdaMonthlyList1 = new ArrayList<MDAAccountingBean>();

		try {
			double balRP = 0;
			double balRR = 0;
			double newBal = 0;
			double openingBalance = 0;
			
			double openingBalancebc = 0;
			double balRPbc = 0;
			double balRRbc = 0;
			double newBalbc = 0;
			double balOCandRP=0;
			double balRRbcOCandRP=0;
			double balDA=0;
			double balDAbc=0;
			int realmonth = month;
			int realyear = year;

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (companyCode.equals("C0017"))
				lMdaMonthlyList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST, new Object[] { agentCode, month, year, companyCode, agentCode, month, year,
						companyCode, userDetails.getUserId() }, new BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));

			// if(companyCode.equals("C0001")){

			lMdaMonthlyList1 = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST1,
					new Object[] { agentCode, month, year, companyCode, agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));
			// }
			// else{
			//
			// lMdaMonthlyList =
			// jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST_COM,new
			// Object[]{agentCode,month,year,companyCode},
			// new
			// BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));
			// }

			for (MDAAccountingBean disObj : lMdaMonthlyList1) {
				int draftcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT, new Object[] { disObj.getSupplierCode(),
						disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
				if (draftcount > 0) {

					// CODE ADDED ON 24 OCT 2016
					List<SelectivityBean> invoicedftList = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_PDA_NO,
							new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
									disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
					disObj.setInvoicedftList(invoicedftList);
					disObj.setStatus("Draft");

				} else {

					List<SelectivityBean> invoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_PIA_NO, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(),
							disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(
							SelectivityBean.class));
					disObj.setInvoiceList(invoiceList);
					if (invoiceList.size() >= 1) {
						for (SelectivityBean selectivityBean : invoiceList) {
							if (selectivityBean.getId() != null) {
								disObj.setStatus("Approved");
							} else {
								disObj.setStatus("Pending");

							}
						}
					} else {
						disObj.setStatus("Pending");

					}
				}
				try {
					String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode1, String.class, disObj.getSupplierCode(),
							disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear(), disObj.getCompanyCode());
				} catch (EmptyResultDataAccessException e) {
				}
				// disObj.setFiles(DisbursementAccountingDAOImpl.fetchFileName(disbursementCode));
				lMdaMonthlyList.add(disObj);
			}

			// balRR =
			// jdbcTemplate.queryForObject("select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and ((month::int<? and year::int=?)  or  (year::int<=?)) and type = 'RR'",
			// new Object[] { agentCode,month,year,(year-1) },Double.class);
			// balRP =
			// jdbcTemplate.queryForObject("select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and ((month::int<? and year::int=?)  or  (year::int<=?)) and type = 'RP'",
			// new Object[] { agentCode,month,year,(year-1) },Double.class);
			
			if (month == 10 && agentCode.equalsIgnoreCase("VCEL0001")) {
				month = month;
			} else if (month == 6 && agentCode.equalsIgnoreCase("VMBK0002")) {
				month = month;
			} else if (month == 6 && agentCode.equalsIgnoreCase("VSIM0001")) {
				month = month;
			}  else if (month - 5 == 0 || month - 1 == 0) {
				month = 12;
				year = year - 1;
			}  else {
				
				month = month - 1;
				year = year;
			} 
			
			try{
				int openingBalanceCnt = jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=?",new Object[] { agentCode,
								month, year }, Integer.class);
				
				if(openingBalanceCnt > 0){
					openingBalance= jdbcTemplate.queryForObject(
							"select distinct coalesce(closing_balance_tc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=?",new Object[] { agentCode,
									month, year }, Double.class);
				}
				
			}catch (EmptyResultDataAccessException e) {
				e.printStackTrace();
			}
			
			try{
				int openingBalancebcCnt= jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=?",new Object[] { agentCode,
								month, year }, Integer.class);
				
				if(openingBalancebcCnt > 0){
				openingBalancebc= jdbcTemplate.queryForObject(
						"select distinct coalesce(closing_balance_bc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=?",new Object[] { agentCode,
								month, year }, Double.class);
				}
				
			}catch (EmptyResultDataAccessException e) {
				e.printStackTrace();
			}
			if(openingBalance ==0 || openingBalancebc ==0 )
			{
			try {
				openingBalance = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? ", new Object[] { agentCode,
								month, year }, Double.class);
			} catch (EmptyResultDataAccessException e) {
			}
			try {
				balRR = jdbcTemplate
						.queryForObject(
								"select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('DA','OC','RP')",
								new Object[] { agentCode, month, year }, Double.class);
				
				balDA = jdbcTemplate
						.queryForObject(MDAAccountingUtil.GET_DA_SUM_TC,
								new Object[] { agentCode, month, year,companyCode,agentCode, month, year,companyCode }, Double.class);
				
				balOCandRP = jdbcTemplate
						.queryForObject(
								"select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('OC','RP')",
								new Object[] { agentCode, month, year }, Double.class);
				balRR =  balDA + balOCandRP;
				newBal = openingBalance + balRR;
				balRP = jdbcTemplate

						.queryForObject(
								"select coalesce(sum(tc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no  and supplier_code like ? and month::int = ? and year::int= ? and type IN  ('AC','RR','OCR')",
								new Object[] { agentCode, month, year }, Double.class);
			} catch (EmptyResultDataAccessException e) {
			}
			System.out.println((newBal - balRP));

			try {
				openingBalancebc = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? ", new Object[] { agentCode,
								month, year }, Double.class);
			} catch (EmptyResultDataAccessException e) {
			}
			try {
				balRRbc = jdbcTemplate
						.queryForObject(
								"select coalesce(sum(bc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('DA','OC','RP')",
								new Object[] { agentCode, month, year }, Double.class);
				balRRbcOCandRP = jdbcTemplate
						.queryForObject(
								"select coalesce(sum(bc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no and supplier_code like ? and month::int = ? and year::int=? and type IN  ('OC','RP')",
								new Object[] { agentCode, month, year }, Double.class);
				balDAbc = jdbcTemplate
						.queryForObject(MDAAccountingUtil.GET_DA_SUM_BC,
								new Object[] { agentCode, month, year,companyCode,agentCode, month, year,companyCode }, Double.class);
				balRRbc = balRRbcOCandRP + balDAbc;
				newBalbc = openingBalancebc + balRRbc;
				balRPbc = jdbcTemplate

						.queryForObject(
								"select coalesce(sum(bc_amount),0) from mda_hdr mh,mda_dtl md where mh.mda_no = md.mda_no  and supplier_code like ? and month::int = ? and year::int= ? and type IN  ('AC','RR','OCR')",
								new Object[] { agentCode, month, year }, Double.class);
			} catch (EmptyResultDataAccessException e) {
			}
			System.out.println((newBalbc - balRPbc));
			objMDAAccountingBean.setRemittancesOpenBalbc((newBalbc - balRPbc));
			objMDAAccountingBean.setRemittancesOpenBal((newBal - balRP));
			}
			objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
			objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			
			if (realmonth == 10 && agentCode.equalsIgnoreCase("VCEL0001")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
				objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			}else if (realmonth == 6 && agentCode.equalsIgnoreCase("VMBK0002")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
				objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			}else if (realmonth == 6 && agentCode.equalsIgnoreCase("VSIM0001")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
				objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			}
			// objMDAAccountingBean.setExchangeRate((newBal - balRP)/(newBalbc -
			// balRPbc));

			lMdaMonthlyList.add(objMDAAccountingBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaMonthlyList;
	}*/

	@Override
	public List<MDAAccountingDtlBean> getUnbudgetCostForAgent(String agentCode, int month, int year,String companyCode) {

		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();

		List<MDAAccountingDtlBean> unBudgetedCost = new ArrayList<>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			/*if(companyCode.equalsIgnoreCase("C0028")){
				
			}else{*/
				
				int count = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_CLAIM_COUNT, new Object[] { agentCode, month, year, companyCode }, Integer.class);
				if (count == 0) {
					unBudgetedCost = jdbcTemplate.query(MDAAccountingUtil.GET_UNBUDGETED_COST, new Object[] { agentCode, agentCode, agentCode, companyCode },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//, year
				}
	//		}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return unBudgetedCost;
	}
	
	public String getDraftInvoiceNo(String Location) throws CustomException, ParseException {
		String invoiceNo = "";
		String sLocnName = Location.substring(0, 2);
		String  sPINLocnLike = "",sPINLocn="",sPINstartingNo="";
		try {
		if (!sLocnName.equalsIgnoreCase("DU")) {
				sPINstartingNo = sLocnName+"DPI00001";
				sPINLocn = sLocnName+"DPI";
				sPINLocnLike = sLocnName+"DPI%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_OTHERS,	new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike }, String.class);
		} else {
			sPINstartingNo = "DPI00001";
			sPINLocn = "DPI";
			sPINLocnLike = "DPI%";
			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_new, new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike },
					String.class);
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invoiceNo;
	}

	@SuppressWarnings("deprecation")
	@Override
	public MDAAccountingResultBean approveClaim(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		int countCheck = 0;
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			List<MDAAccountingBean> vesselVoy = new ArrayList<>();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
					objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		//	String strDate = sm.format(new Date());
			
			//changing seq logic to take approved date i/o current year
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });
			int i = 1;
			String purchaseDraftNoForQuoationInsert = "";
			int documentCount = 0;
			for (Map row : rows) {
			//	String sInvoice = objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
				//String purchaseDraftNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER, String.class);
				String purchaseDraftNo = getDraftInvoiceNo(location);
				purchaseDraftNoForQuoationInsert = purchaseDraftNo;
				if (invoiceNos != "") {
					invoiceNos = invoiceNos + ',' + purchaseDraftNo;
				} else {
					invoiceNos = purchaseDraftNo;
				}
				String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(objMDAAccountingBean.getCompanyCode(), purchaseDraftNo);
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(MDAAccountingUtil.GET_Vessel_Voyage, new Object[] { objMDAAccountingBean.getApproveClaimId() });
				for (Map row1 : rows1) {
					objMDAAccountingBean.setVesselCode(String.valueOf(row1.get("vessel"))); 
					objMDAAccountingBean.setVoyage(String.valueOf(row1.get("voyage")));
				}

				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCostList()) {
					
					String secoundLevelRm="";
					
					if(bean.getAgentNewId().equalsIgnoreCase(objMDAAccountingBean.getApproveClaimId())){
						
                        // ADDED BY SUNDAR FOR DUPLICATE COUNT FOR PIN
						
						String description = objMDAAccountingBean.getApproveClaimId().trim() + "%";

						countCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.pinCountDuplicateCheck, new Object[] { objMDAAccountingBean.getSupplierCode().trim(),
								objMDAAccountingBean.getApproveClaimId().trim(), objMDAAccountingBean.getCompanyCode().trim(), description.trim() }, Integer.class);

						if (countCheck > 0) {

							objMDAAccountingResultBean.setMessage("Already Approved!!");
							objMDAAccountingResultBean.setSuccess(false);

							return objMDAAccountingResultBean;

						} else {
							
							if (i == 1) {
								int creditPeriod = 0;
									creditPeriod = jdbcTemplate.queryForInt(MDAAccountingUtil.getCreditTerms,  objMDAAccountingBean.getSupplierCode());
									String query = "select to_char(to_date('" + objMDAAccountingBean.getApproveDate() + "'," + "'dd/mm/yyyy')+" + creditPeriod + ",'dd/mm/yyyy') as dates ";
									String DueDate = jdbcTemplate.queryForObject(query, String.class);
									
									String query1 = "select apprej_level2_remarks  from agent_correction where agent_claim_id=? ";
									 secoundLevelRm = jdbcTemplate.queryForObject(query1,new Object[] { objMDAAccountingBean.getApproveClaimId() }, String.class);
									
									 String claimquery  = "select agent_correction_id  from agent_correction where agent_claim_id=? ";
									 Integer claimId = jdbcTemplate.queryForObject(claimquery,new Object[] { objMDAAccountingBean.getApproveClaimId() }, Integer.class);
									
									
									 int iTemp = jdbcTemplate.update(
												MDAAccountingUtil.INSERT_PURCHASE_INVOICE_HDR_TEMP_MSA,
												new Object[] { purchaseDraftNo, objMDAAccountingBean.getApproveDate(), DueDate,objMDAAccountingBean.getSupplierCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
														checkDoubleData(row.get("currency_default")), secoundLevelRm+" - "+ objMDAAccountingBean.getApproveClaimId()+" - "+ objMDAAccountingBean.getNarrat(),
														checkDoubleData(bean.getOtherTCAmount()), checkDoubleData(bean.getOtherBCAmount()),
														objMDAAccountingBean.getCompanyCode(),objMDAAccountingBean.getSubaccountHeadCode(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo
														, userId,objMDAAccountingBean.getApproveClaimId(),objMDAAccountingBean.getApproveDate(),String.valueOf(claimId), (objMDAAccountingBean.getCompanyCode().trim().equalsIgnoreCase("C0028")) ? true : false });
								
							}
							
							double exgRate = bean.getExchangeRate();
							if(Math.abs(bean.getOtherBCAmount()) > 0){
								exgRate = bean.getOtherTCAmount() / bean.getOtherBCAmount();
							}
							
							bean.setVendorCurrencyCode(checkNullData(row.get("VENDOR_CURR_CODE")));
							
							// ADDED BY SUGAND - SUB ACCOUNT BASED CURRENCY AND EXG RATE LOGIC
							if(objMDAAccountingBean.getSubaccountHeadCode()!=null && !objMDAAccountingBean.getSubaccountHeadCode().equalsIgnoreCase("")){
								
								CommonUtilityBean objBean = new CommonUtilityBean();
								CommonUtilityBean objBeanExgRate = new CommonUtilityBean();
								
								if(objMDAAccountingBean.getVendorCurrencyCode()!=null && !objMDAAccountingBean.getVendorCurrencyCode().equalsIgnoreCase("")){
									// IF FRONT END VALUES ARE CAPTURED
									bean.setVendorCurrencyCode(objMDAAccountingBean.getVendorCurrencyCode());								
								if(objMDAAccountingBean.getExgRate()>0){
									exgRate = objMDAAccountingBean.getExgRate();
								}else{
									objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objMDAAccountingBean.getVendorCurrencyCode());
									exgRate = objBeanExgRate.getExchangeRate();
								}
										
										
										
										
										if(Math.abs(bean.getOtherBCAmount()) > 0){
										bean.setOtherTCAmount(exgRate*bean.getOtherBCAmount());	;
										}
										
									
									
								}else{
									
									// IF FRONT END VALUES ARE NOT CAPTURED
									
									objBean = objCommonUtilityDAO.getSupplierCurrency(objMDAAccountingBean.getSubaccountHeadCode());
									if(objBean.getCurrencyCode()!=null && !objBean.getCurrencyCode().equalsIgnoreCase("")){
										bean.setVendorCurrencyCode(objBean.getCurrencyCode());
										objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objBean.getCurrencyCode());
										exgRate = objBeanExgRate.getExchangeRate();
										
										
										
										if(Math.abs(bean.getOtherBCAmount()) > 0){
										bean.setOtherTCAmount(exgRate*bean.getOtherBCAmount());	;
										}
										
									}
									
									
								}
								
								
								
								
								
							}
							
							// END
							
							
							int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_PURCHASE_INVOICE_DTL_TEMP, new Object[] { purchaseDraftNo, objMDAAccountingBean.getDescription(), secoundLevelRm+" - "+ objMDAAccountingBean.getApproveClaimId()+" - "+objMDAAccountingBean.getNarrat(),
									bean.getVendorCurrencyCode(), exgRate, bean.getOtherTCAmount(), bean.getOtherBCAmount(),objMDAAccountingBean.getVesselCode(),objMDAAccountingBean.getVoyage(),
									objMDAAccountingBean.getDescription().substring(0, 4), i,objMDAAccountingBean.getSubaccountHeadCode(), objMDAAccountingBean.getCompanyCode(), sRefNo });
		
							System.out.println("MSA PIN APPROVE +"+purchaseDraftNo);
							i++;
							
						}
						
					}
				}

			}
			
			
			documentCount = jdbcTemplate.queryForObject(MDAAccountingUtil.getDocumentCount,new Object[] { objMDAAccountingBean.getApproveClaimId() }, Integer.class);
			
			if(documentCount>0) {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(MDAAccountingUtil.GET_DOCUMENT_LIST, new Object[] { objMDAAccountingBean.getApproveClaimId() });
				
				for(Map docRow : row) {
//					String purchaseDraftNo = getDraftInvoiceNo(location);
//					if (invoiceNos != "") {
//						invoiceNos = invoiceNos + ',' + purchaseDraftNo;
//					} else {
//						invoiceNos = purchaseDraftNo;
//					}
//					String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(objMDAAccountingBean.getCompanyCode(), purchaseDraftNo);

					int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_QUOTATION_FILES, new Object[] {purchaseDraftNoForQuoationInsert,docRow.get("file_name"), docRow.get("file_path")});
				}

			}


			/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
			if (iTemp > 0)
				sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

//			isSuccess = true;
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingResultBean;
	}
	
	@Override
	public boolean approve(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			
			if(objMDAAccountingBean.getMonth() != 0 && objMDAAccountingBean.getYear() != 0){
				newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
						objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			}else if(!"".equalsIgnoreCase(objMDAAccountingBean.getMdaNo()) && objMDAAccountingBean.getMdaNo() != null){
				
				newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR_BY_NO, new Object[] { objMDAAccountingBean.getMdaNo() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			}
			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		//	String strDate = sm.format(new Date());
			
			//changing seq logic to take approved date i/o current year
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });
			int i = 1;
			/*for (Map row : rows) {  //Commented to changed the logic to approve linewise............
			//	String sInvoice = objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
				String purchaseDraftNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER, String.class);

				if (invoiceNos != "") {
					invoiceNos = invoiceNos + ',' + purchaseDraftNo;
				} else {
					invoiceNos = purchaseDraftNo;
				}
				String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(objMDAAccountingBean.getCompanyCode(), purchaseDraftNo);

				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCostList()) {

					if (i == 1) {
						int iTemp = jdbcTemplate.update(
								MDAAccountingUtil.INSERT_PURCHASE_INVOICE_HDR_TEMP,
								new Object[] { purchaseDraftNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
										checkDoubleData(row.get("currency_default")), objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")",
										checkDoubleData(row.get("tc_amount")), checkDoubleData(row.get("bc_amount")),
										objMDAAccountingBean.getCompanyCode(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo, userId });
						
						//PIN-MOVED to draft. So GL-HDr commented
//						jdbcTemplate.queryForList(
//								PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
//								new Object[] { AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, purchaseDraftNo, checkNullData(row.get("VENDOR_CURR_CODE")),
//										bean.getExchangeRate(), 0, checkDoubleData(row.get("tc_amount")), 0, checkDoubleData(row.get("tc_amount")) / bean.getExchangeRate(),
//										"INSERT", CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
//										objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
//										objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")", null,
//										CommonUtil.stringToSqlDate(null, CommonUtil.DISPLAY_DATE_FORMAT1), sRefNo });

					}
					
					double exgRate = bean.getExchangeRate();
					if(Math.abs(bean.getOtherBCAmount()) > 0){
						exgRate = bean.getOtherTCAmount() / bean.getOtherBCAmount();
					}
					int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_PURCHASE_INVOICE_DTL_TEMP, new Object[] { purchaseDraftNo, bean.getAccountHeadCode(), bean.getShtDetails(),
							checkNullData(row.get("VENDOR_CURR_CODE")), exgRate, bean.getOtherTCAmount(), bean.getOtherBCAmount(),
							bean.getAccountHeadCode().substring(0, 4), i, objMDAAccountingBean.getCompanyCode(), sRefNo });

					System.out.println("MSA PIN APPROVE +"+purchaseDraftNo);
					i++;
				}

			}*/

			/*rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_OCR, new Object[] { objMDAAccountingBean.getMdaNo() });
			i = 1;
			String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
			String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;

			for (Map row : rows) {

				String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCreditlist()) {

					if (i == 1) {

						int iCNHdr = jdbcTemplate.update(
								MDAAccountingUtil.saveCreditNoteData,
								new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
										checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(), null, checkNullData(row.get("mda_no")),
										checkNullData(row.get("company_code")), userId, "N", null, checkDoubleData(row.get("tc_amount")) / bean.getExchangeRate(),
										checkDoubleData(row.get("tc_amount")), mainAcctCode, mainSubGroupCode,
										objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")" });

						jdbcTemplate.queryForList(
								CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
								new Object[] { mainAcctCode, mainSubGroupCode, creditNoteNo, checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(),
										checkDoubleData(row.get("tc_amount")), 0, checkDoubleData(row.get("tc_amount")) / bean.getExchangeRate(), 0, "INSERT",
										CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
										objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
										objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });
					}

					int iCNHdr = jdbcTemplate.update(
							MDAAccountingUtil.saveCreditNoteDetailData,
							new Object[] { creditNoteNo, bean.getAccountHeadCode(), bean.getSubaccountHeadCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
									checkDoubleData(row.get("currency_default")), bean.getOtherCreditsTCAmount(), bean.getShtDetails(), bean.getOtherCreditsBCAmount(), i,
									bean.getAccountHeadCode().substring(0, 4), objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode() });

					i++;
					System.out.println(creditNoteNo);
				}
			}

			rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_AC, new Object[] { objMDAAccountingBean.getMdaNo() });
			i = 1;
			for (Map row : rows) {
				// System.out.println(row.get("tc_amount") + " "
				// +row.get("bc_amount"));
				String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
				Double tc = 0.0;
				Double bc = 0.0;
				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlAgentsCollectionMade()) {
					tc = tc + bean.getAgentTCCollectionAmount();
					bc = bc + bean.getAgentBCCollectionAmount();
					System.out.println(row.get("mda_no") + " " + bean.getType() + bean.getAgentCollectionDescrption() + " " + (Double) bean.getAgentBCCollectionAmount() + " "
							+ (Double) bean.getAgentTCCollectionAmount());
					if (bean.getAgentTCCollectionAmount() > 0.0) {
						if (i == 1) {

							int iCNHdr = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteData,
									new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
											checkNullData(row.get("VENDOR_CURR_CODE")),
											truncateDecimal((checkDoubleData(row.get("tc_amount")) / checkDoubleData(row.get("bc_amount"))), 3), null,
											checkNullData(row.get("mda_no")), checkNullData(row.get("company_code")), userId, "N", null, row.get("bc_amount"),
											checkDoubleData(row.get("tc_amount")), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,
											objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")" });

							jdbcTemplate.queryForList(
									CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
									new Object[] { AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, creditNoteNo,
											checkNullData(row.get("VENDOR_CURR_CODE")),
											truncateDecimal((checkDoubleData(row.get("tc_amount")) / checkDoubleData(row.get("bc_amount"))), 3),
											checkDoubleData(row.get("tc_amount")), 0,
											
											 * checkDoubleData(row.get("tc_amount"
											 * ))/ bean.getExchangeRate()
											 checkDoubleData(row.get("bc_amount")), 0, "INSERT",
											CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
											objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
											objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });
						}

						int iCNHdr = jdbcTemplate.update(
								MDAAccountingUtil.saveCreditNoteDetailData,
								new Object[] { creditNoteNo, "10090017", bean.getSubaccountHeadCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
										checkDoubleData(truncateDecimal((bean.getAgentTCCollectionAmount() / bean.getAgentBCCollectionAmount()), 3)),
										bean.getAgentTCCollectionAmount(), bean.getShtDetails(), bean.getAgentBCCollectionAmount(), i, "1009",
										objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode() });

						i++;
						System.out.println(creditNoteNo);
					}
				}
				// System.out.println(tc + " " +bc);
			}*/

			int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A",userId, objMDAAccountingBean.getMdaNo() });
			if (iTemp > 0)
				sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());

			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	@Override
	public boolean updateMda(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sMdaNo = objMDAAccountingBean.getMdaNo();
			if (sMdaNo != null && sMdaNo != "") {

				String isSubmit = "Pending";
				try
				{
				if (!objMDAAccountingBean.getSubmitstatus().equals("") && !objMDAAccountingBean.getSubmitstatus().equals("null"))
				{
					if(objMDAAccountingBean.getSubmitstatus().equals("Submitted"))
					{
						isSubmit="Submitted";
					}
				}
				} catch(NullPointerException e)
				{
				//	e.printStackTrace();
				}
				
				
				Double exgAmount =  0.0;
				Double exgAmountTC =  0.0;
				String jvNo = "";
				int exgCount = jdbcTemplate.queryForObject(
						"select count(*) from msa_exg_gain_loss where supplier = ?",new Object[] { 
								objMDAAccountingBean.getSupplierCode() }, Integer.class);
				
				int exgCountTC = jdbcTemplate.queryForObject(
						MDAAccountingUtil.exgTC,new Object[] { 
								sMdaNo,objMDAAccountingBean.getSupplierCode() }, Integer.class);
				
				if(exgCount > 0 || exgCountTC>0) {
			
					// COMMENTED BY SUGAND
//					jvNo = jdbcTemplate.queryForObject(
//							"select journal_no from msa_exg_gain_loss where supplier = ? limit 1" ,new Object[] { 
//									objMDAAccountingBean.getSupplierCode() }, String.class);
					
					
					// ADDED BY SUGAND
					if(exgCount>0 && exgCountTC>0){
						jvNo = jdbcTemplate.queryForObject(
								"select journal_no from msa_exg_gain_loss where supplier = ? limit 1" ,new Object[] { 
										objMDAAccountingBean.getSupplierCode() }, String.class);
					} else if(exgCountTC>0){
					 jvNo = jdbcTemplate.queryForObject(
								MDAAccountingUtil.exgJVTCNo,new Object[] { 
										sMdaNo,objMDAAccountingBean.getSupplierCode() }, String.class);
					}else{
						jvNo = jdbcTemplate.queryForObject(
								"select journal_no from msa_exg_gain_loss where supplier = ? limit 1" ,new Object[] { 
										objMDAAccountingBean.getSupplierCode() }, String.class);
					}
					
					// END
					
				}
				
				objMDAAccountingBean.setJvNo(jvNo);
				
				if(objMDAAccountingBean.getJvNo()!=null && !objMDAAccountingBean.getJvNo().equalsIgnoreCase("")){
					if(objMDAAccountingBean.getJvNo().contains(",")){
						objMDAAccountingBean.setJvNo(objMDAAccountingBean.getJvNo().split(",")[0]);
					}
				}

				jdbcTemplate.update(MDAAccountingUtil.UPDATE_MDA_HDR, new Object[] { objMDAAccountingBean.getExgAmount(),objMDAAccountingBean.getExgAmountTC(), null, objMDAAccountingBean.getExchangeRate(), objMDAAccountingBean.getTcAmountOpenBal(),
						objMDAAccountingBean.getBcAmountOpenBal(), objMDAAccountingBean.getClosingTcAmount(),objMDAAccountingBean.getClosingBcAmount(), isSubmit, userDetails.getUserId(), objMDAAccountingBean.getMdaNo() });

				int iTemp = jdbcTemplate.update(MDAAccountingUtil.DELETE_MDA_DETAIL, new Object[] { objMDAAccountingBean.getMdaNo() });
				
				//int iTemp1 = jdbcTemplate.update(MDAAccountingUtil.DELETE_MDA_DETAIL_SPLIT, new Object[] { objMDAAccountingBean.getMdaNo() });

				List<MDAAccountingBean> lMdaMonthlyList = objMDAAccountingBean.getlMdaMonthlyList();
				if (lMdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lMdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}

						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "DA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				List<MDAAccountingBean> lPPMonthlyList = objMDAAccountingBean.getPostPonedList();
				if (lPPMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lPPMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "PDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				// ADDED BY SUGAND - GFSTKT1611202253
				
				
				
				List<MDAAccountingBean> lRdaMonthlyList = objMDAAccountingBean.getRejectedDAList();
				if (lRdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lRdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}

						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "RDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				//END
				
				// ADDED BY SUGAND
				
				List<MDAAccountingDtlBean> lSetOffList = objMDAAccountingBean.getlSetOffList();
				if (lSetOffList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lSetOffList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "SO", objMDAAccountingDtlBean.getDescription(),
										objMDAAccountingDtlBean.getSetOffBCAmount(), objMDAAccountingDtlBean.getSetOffTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getVoucherNo(), "","" });
					}
				}
				
				// END
				
				// ADDED BY SUNDAR FOR AGENCY MONITORING FEE

				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList = objMDAAccountingBean.getlAgencyMonitoringFeeList();
				if (lAgencyMonitoringFeeList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL_AGENCY_MONITORING,
								new Object[] { sMdaNo, "AMF", sMdaNo + "-AGENCY MONITORING FEES", objMDAAccountingDtlBean.getTotalAmount(), objMDAAccountingDtlBean.getTotalAmount() });
					}
				}

				// END

				List<MDAAccountingDtlBean> lOtherCostList = objMDAAccountingBean.getlOtherCostList();
				if (lOtherCostList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCostList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL, new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(),
								objMDAAccountingDtlBean.getOtherdescription(), objMDAAccountingDtlBean.getOtherBCAmount(), objMDAAccountingDtlBean.getOtherTCAmount(),
								objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), objMDAAccountingDtlBean.getVoyage(),"" });
					}
				}
				
                   // vishnu changes
				
				List<MDAAccountingDtlBean> lRemittancePaidList = objMDAAccountingBean.getlRemittancePaidList();
				if (lRemittancePaidList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittancePaidList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitPaiddescription(),
										objMDAAccountingDtlBean.getRemitPaidBCAmount(), objMDAAccountingDtlBean.getRemitPaidTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
										objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}

				List<MDAAccountingDtlBean> lRemittanceReceivedList = objMDAAccountingBean.getlRemittanceReceivedList();
				if (lRemittanceReceivedList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittanceReceivedList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}
				
				// ADDED BY SUNDAR FOR OVERDUE FREIGHT UPDATE
				
				List<MDAAccountingDtlBean> lOverDueFreightList = objMDAAccountingBean.getlOverDueFreightList();
				if (lOverDueFreightList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOverDueFreightList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}

				List<MDAAccountingDtlBean> lOtherCreditList = objMDAAccountingBean.getlOtherCreditlist();
				if (lOtherCreditList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCreditList) {
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							if(objMDAAccountingDtlBean.getFile().contains("/")){
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
												objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), "", "", otherCreditsServerPath + "/" + objMDAAccountingDtlBean.getFile().substring(objMDAAccountingDtlBean.getFile().lastIndexOf('/') + 1) });
							}else{
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
												objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), "", "", otherCreditsServerPath + "/" + objMDAAccountingDtlBean.getFile() });
							}
							
						}else {
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
											objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), "", "", "" });
						}
						
					}
				}
				
				List<MDAAccountingDtlBean> lOtherdebitslist = objMDAAccountingBean.getlOtherdebitslist();
				if (lOtherdebitslist != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherdebitslist) {
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							if(objMDAAccountingDtlBean.getFile().contains("/")){
								jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
												objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", otherDebitsServerPath + "/" + objMDAAccountingDtlBean.getFile().substring(objMDAAccountingDtlBean.getFile().lastIndexOf('/') + 1) });
							}else {
								jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
												objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", otherDebitsServerPath + "/" + objMDAAccountingDtlBean.getFile() });
							}
						}else {
							jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
											objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
						}
						
					}
				}

				List<MDAAccountingDtlBean> lAgentsCollectionList = objMDAAccountingBean.getlAgentsCollectionMade();
				if (lAgentsCollectionList != null) {
					double totalamount = 0.0;

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgentsCollectionList) {
						if (objMDAAccountingDtlBean.getAgentBCCollectionAmount() > 0) {
							totalamount = objMDAAccountingDtlBean.getAgentTCCollectionAmount() / objMDAAccountingDtlBean.getAgentBCCollectionAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getAgentCollectionDescrption(),
										objMDAAccountingDtlBean.getAgentBCCollectionAmount(), objMDAAccountingDtlBean.getAgentTCCollectionAmount(),
										truncateDecimal((totalamount), 3), "", "", ""

								});
						
                      /* for (MDAAccountingDtlBean objSplit : objMDAAccountingDtlBean.getSplitup()) {
							
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL_SPLIT,
									new Object[] {sMdaNo,objMDAAccountingDtlBean.getAgentCollectionDescrption(),objSplit.getVoucherNo(),objSplit.getVoucherDate(),objSplit.getExRate(),objSplit.getBcAmount(),objSplit.getTcAmount()});
						}*/

					}
				}

				isSuccess = true;
			} else {
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean updateSubmitMda(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sMdaNo = objMDAAccountingBean.getMdaNo();
			int amfInvoiceCheckCount = 0;
			if (sMdaNo != null && sMdaNo != "") {

				String isSubmit = "Submitted";
				
				
					Double exgAmount =  0.0;
					Double exgAmountTC =  0.0;
					String jvNo = "";
					int exgCount = jdbcTemplate.queryForObject(
							"select count(*) from msa_exg_gain_loss where supplier = ?",new Object[] { 
									objMDAAccountingBean.getSupplierCode() }, Integer.class);
					
					int exgCountTC = jdbcTemplate.queryForObject(
							MDAAccountingUtil.exgTC,new Object[] { 
									sMdaNo,objMDAAccountingBean.getSupplierCode() }, Integer.class);
					
					if(exgCountTC>0){
						objMDAAccountingBean.setExgAmountTC(exgCountTC);
					}
					
					if(exgCount > 0 || exgCountTC>0) {
						
						if(exgCount>0 && exgCountTC>0){
							jvNo = jdbcTemplate.queryForObject(
									"select journal_no from msa_exg_gain_loss where supplier = ? limit 1" ,new Object[] { 
											objMDAAccountingBean.getSupplierCode() }, String.class);
						} else if(exgCountTC>0){
						 jvNo = jdbcTemplate.queryForObject(
									MDAAccountingUtil.exgJVTCNo,new Object[] { 
											sMdaNo,objMDAAccountingBean.getSupplierCode() }, String.class);
						}else{
							jvNo = jdbcTemplate.queryForObject(
									"select journal_no from msa_exg_gain_loss where supplier = ? limit 1" ,new Object[] { 
											objMDAAccountingBean.getSupplierCode() }, String.class);
						}
						
						
						
					}
					
					objMDAAccountingBean.setJvNo(jvNo);
					
					if(objMDAAccountingBean.getJvNo()!=null && !objMDAAccountingBean.getJvNo().equalsIgnoreCase("")){
						if(objMDAAccountingBean.getJvNo().contains(",")){
							objMDAAccountingBean.setJvNo(objMDAAccountingBean.getJvNo().split(",")[0]);
						}
					}
				

				jdbcTemplate.update(MDAAccountingUtil.UPDATE_MDA_HDR, new Object[] { objMDAAccountingBean.getExgAmount(),objMDAAccountingBean.getExgAmountTC(),objMDAAccountingBean.getJvNo(),objMDAAccountingBean.getExchangeRate(), objMDAAccountingBean.getTcAmountOpenBal(),
						objMDAAccountingBean.getBcAmountOpenBal(),objMDAAccountingBean.getClosingTcAmount(),objMDAAccountingBean.getClosingBcAmount(), isSubmit, userDetails.getUserId(),objMDAAccountingBean.getMdaNo() });
				
				jdbcTemplate.update(MDAAccountingUtil.SAVE_SUBMIT_DATE,new Object[] { userDetails.getUserId(), userDetails.getUserId(), objMDAAccountingBean.getMdaNo()});

				int iTemp = jdbcTemplate.update(MDAAccountingUtil.DELETE_MDA_DETAIL, new Object[] { objMDAAccountingBean.getMdaNo() });
				
				//int iTemp1 = jdbcTemplate.update(MDAAccountingUtil.DELETE_MDA_DETAIL_SPLIT, new Object[] { objMDAAccountingBean.getMdaNo() });

				List<MDAAccountingBean> lMdaMonthlyList = objMDAAccountingBean.getlMdaMonthlyList();
				if (lMdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lMdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "DA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "", ""

								});
					}
				}
				
				List<MDAAccountingBean> lPPMonthlyList = objMDAAccountingBean.getPostPonedList();
				if (lPPMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lPPMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "PDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				// ADDED BY SUGAND - GFSTKT1611202253
				
				
				List<MDAAccountingBean> lRdaMonthlyList = objMDAAccountingBean.getRejectedDAList();
				if (lRdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lRdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "RDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "", ""

								});
					}
				}
				
				// END
				
				// ADDED BY SUGAND
				
				List<MDAAccountingDtlBean> lSetOffList = objMDAAccountingBean.getlSetOffList();
				if (lSetOffList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lSetOffList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "SO", objMDAAccountingDtlBean.getDescription(),
										objMDAAccountingDtlBean.getSetOffBCAmount(), objMDAAccountingDtlBean.getSetOffTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getVoucherNo(), "","" });
					}
				}
				
				
				// END
				
				// ADDED BY SUNDAR FOR AGENCY MONITORING FEE
				//ADDED BY GOKUL FOR PIA GENERATE IN AGENCY MONITORING INCOME
				
				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList = objMDAAccountingBean.getlAgencyMonitoringFeeList();
				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList1 = new ArrayList<>();
				if (lAgencyMonitoringFeeList != null && !lAgencyMonitoringFeeList.isEmpty()) {
					
					int slNo=1;
					String sInvoice="";
					String query="";
					query = "select to_char(now(),'dd/mm/yyyy')";
					String invodate = objMDAAccountingBean.getAmfSubmitDate();
					 
					
					String location = getLocationForCompany(objMDAAccountingBean.getCompanyCode());
					
					sInvoice = getInvoiceNoEx(invodate.substring(6), location);
					
					amfInvoiceCheckCount = jdbcTemplate.queryForObject(MDAAccountingUtil.COUNT_CHECK_AMF_INVOICE,
							new Object[] { "VGLO0005", "C0028", sMdaNo + "-Submitted" + "-AGENCY MONITORING INCOME" },
							Integer.class);

					
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL_AGENCY_MONITORING,
								new Object[] { sMdaNo, "AMF", sMdaNo +"-Submitted" + "-AGENCY MONITORING FEES", objMDAAccountingDtlBean.getTotalAmount(), objMDAAccountingDtlBean.getTotalAmount() });
						lAgencyMonitoringFeeList1 = objMDAAccountingDtlBean.getSplitupNew();
						
						if (amfInvoiceCheckCount == 0) {

							jdbcTemplate.update(MDAAccountingUtil.ALLOCATE_INVOICE,
									new Object[] { sInvoice,invodate, null, "VGLO0005", null, "USD", userDetails.getUserId(), null, null, objMDAAccountingDtlBean.getTotalAmount(),
											objMDAAccountingDtlBean.getTotalAmount(), "C0028", sMdaNo + "-Submitted" + "-AGENCY MONITORING INCOME",
											AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, null, userDetails.getUserId() });

							savePurchaseInvoiceCreditHeaderProcedureCall(objMDAAccountingDtlBean, sInvoice, invodate, sMdaNo);

						}
					}
					if(lAgencyMonitoringFeeList1.size() > 0) {
						
						int iTemp1 = jdbcTemplate.update(MDAAccountingUtil.DELETE_AGENCY_MONITORING_BREAKUP, new Object[] { sMdaNo });
						for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList1) {
							jdbcTemplate.update(MDAAccountingUtil.SAVE_AGENCY_MONITORING_BREAKUP,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), objMDAAccountingDtlBean.getPortSeq(), objMDAAccountingDtlBean.getTotalTues() });
							
							if (amfInvoiceCheckCount == 0) {
								
								jdbcTemplate.update(MDAAccountingUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
										new Object[] {sInvoice,"10090030","USD",objMDAAccountingDtlBean.getTotalTues(),objMDAAccountingDtlBean.getTotalTues(),
												objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), Integer.parseInt(objMDAAccountingDtlBean.getPortSeq()),
												objMDAAccountingDtlBean.getTotalTues(),slNo,"C0028",
												"A","1009",sMdaNo +"-Submitted" + "-AGENCY MONITORING INCOME",null,null,objMDAAccountingDtlBean.getTotalTues()});
								
//								jdbcTemplate.update(MDAAccountingUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
//										new Object[] {sInvoice,"10090030","USD",objMDAAccountingDtlBean.getTotalTues(),objMDAAccountingDtlBean.getTotalTues(),
//												objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), Integer.parseInt(objMDAAccountingDtlBean.getPortSeq()),
//												objMDAAccountingDtlBean.getTotalTues(),1,objMDAAccountingBean.getCompanyCode(),
//												"A","1009",sMdaNo +"-Submitted" + "-AGENCY MONITORING INCOME",null,null,objMDAAccountingDtlBean.getTotalTues()});
								
								slNo++;
							}
							
						}
					}
					
					// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { sInvoice.trim() });
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { sInvoice.trim() });
					
					// END
					
				}

				// END

				List<MDAAccountingDtlBean> lOtherCostList = objMDAAccountingBean.getlOtherCostList();
				if (lOtherCostList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCostList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL, new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(),
								objMDAAccountingDtlBean.getOtherdescription(), objMDAAccountingDtlBean.getOtherBCAmount(), objMDAAccountingDtlBean.getOtherTCAmount(),
								objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), objMDAAccountingDtlBean.getVoyage(),"" });
					}
				}
				
				List<MDAAccountingDtlBean> lRemittancePaidList = objMDAAccountingBean.getlRemittancePaidList();
				if (lRemittancePaidList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittancePaidList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitPaiddescription(),
										objMDAAccountingDtlBean.getRemitPaidBCAmount(), objMDAAccountingDtlBean.getRemitPaidTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
										objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}
				

			
				
				
				
				

				List<MDAAccountingDtlBean> lRemittanceReceivedList = objMDAAccountingBean.getlRemittanceReceivedList();
				if (lRemittanceReceivedList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittanceReceivedList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}
				
				List<MDAAccountingDtlBean> lOverDueFreightList = objMDAAccountingBean.getlOverDueFreightList();
				if (lOverDueFreightList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOverDueFreightList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}
				
				

				List<MDAAccountingDtlBean> lOtherCreditList = objMDAAccountingBean.getlOtherCreditlist();
				if (lOtherCreditList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCreditList) {
						
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							if(objMDAAccountingDtlBean.getFile().contains("/")){
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
												objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), "", "", otherCreditsServerPath + "/" + objMDAAccountingDtlBean.getFile().substring(objMDAAccountingDtlBean.getFile().lastIndexOf('/') + 1) });
							}else {
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
												objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
												objMDAAccountingDtlBean.getExchangeRate(), "", "", otherCreditsServerPath + "/" + objMDAAccountingDtlBean.getFile() });
							}
						}else {
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
											objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), "", "", "" });
						}
						
						
					}
				}
				
				List<MDAAccountingDtlBean> lOtherdebitslist = objMDAAccountingBean.getlOtherdebitslist();
				if (lOtherdebitslist != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherdebitslist) {
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							if(objMDAAccountingDtlBean.getFile().contains("/")){
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
												objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
												objMDAAccountingDtlBean.getClaimNo(), "", otherDebitsServerPath + "/" + objMDAAccountingDtlBean.getFile().substring(objMDAAccountingDtlBean.getFile().lastIndexOf('/') + 1) });
							}else {
								jdbcTemplate.update(
										MDAAccountingUtil.SAVE_MDA_DTL,
										new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
												objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
												objMDAAccountingDtlBean.getClaimNo(), "", otherDebitsServerPath + "/" + objMDAAccountingDtlBean.getFile() });
							}
						}else {
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
											objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
											objMDAAccountingDtlBean.getClaimNo(), "", "" });
						}
					}
				}

				List<MDAAccountingDtlBean> lAgentsCollectionList = objMDAAccountingBean.getlAgentsCollectionMade();
				if (lAgentsCollectionList != null) {
					double totalamount = 0.0;

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgentsCollectionList) {
						if (objMDAAccountingDtlBean.getAgentBCCollectionAmount() > 0) {
							totalamount = objMDAAccountingDtlBean.getAgentTCCollectionAmount() / objMDAAccountingDtlBean.getAgentBCCollectionAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getAgentCollectionDescrption(),
										objMDAAccountingDtlBean.getAgentBCCollectionAmount(), objMDAAccountingDtlBean.getAgentTCCollectionAmount(),
										truncateDecimal((totalamount), 3), "", "", ""

								});
                      /* for (MDAAccountingDtlBean objSplit : objMDAAccountingDtlBean.getSplitup()) {
							
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL_SPLIT,
									new Object[] {sMdaNo,objMDAAccountingDtlBean.getAgentCollectionDescrption(),objSplit.getVoucherNo(),objSplit.getVoucherDate(),objSplit.getExRate(),objSplit.getBcAmount(),objSplit.getTcAmount()});
						}*/
					}
				}

				// ------- ADDED VALIDATION BY JAWAHIR TO PREVENT AMOUNT DIFFERENT --------------------------
				
				correctClosingAmount(sMdaNo);

				isSuccess = true;
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING MSA SUBMIT TIME

				String toMail = null;
				Email email = new Email();

				toMail = userDetails.getEmail();
				String sFromAddress = "support@paragondynamics.in";
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = { "appsupport@marsaocean.com","support@paragondynamics.in" };
				email.setToEmailAddress(toEmailIds);
				email.setSubject("Submitted MDA");
				StringBuffer sb1 = new StringBuffer();

				sb1.append("<html><body>");

				String agentName = objMDAAccountingBean.getSupplierName();
				String month = String.valueOf(objMDAAccountingBean.getMonth());
				String year = String.valueOf(objMDAAccountingBean.getYear());
				String companyCodes[] = objMDAAccountingBean.getCompanyCode().split(",");
				String compCode = "";
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				String submittedBy = userDetails.getUsername();

				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				Date date = new Date();

				sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "MSA Submitted Details</b></FONT></td></tr></TABLE><br> ");

				sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Agent Name</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + agentName + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Month</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + month + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Year</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + year + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Company Code</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + companyName + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted By</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + submittedBy + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted Date & Time</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");

				sb1.append("</table>");

				sb1.append("</body></html>");

				email.setBodyHtml(sb1.toString());

				try {

					MailUtility.sendMail(email, "");

				} catch (Exception e) {

					e.printStackTrace();

				}

				// END
				
			} else {
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean saveMda(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
        System.out.println("second save");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String sMdaNo = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GENERATE_MDA_NO);
			for (Map row : rows) {
				sMdaNo = (String) row.get("mda_no");
			}

			String isSubmit = "";

			// if(userDetails.getCompanyCode().equals("C0001")){

			isSubmit = "Pending";
			// }

			int iTemp = jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_HDR, new Object[] { sMdaNo, objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getSupplierCode(),
					objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonth(), objMDAAccountingBean.getYear(), "P", objMDAAccountingBean.getCompanyCode(),
					objMDAAccountingBean.getExchangeRate(), objMDAAccountingBean.getTcAmountOpenBal(), objMDAAccountingBean.getBcAmountOpenBal(),objMDAAccountingBean.getClosingTcAmount(),objMDAAccountingBean.getClosingBcAmount(), isSubmit, objMDAAccountingBean.getNilMsa(),objMDAAccountingBean.getExgAmount(),null,objMDAAccountingBean.getExgAmountTC(),userDetails.getUserId() });

			if (iTemp > 0) {
				List<MDAAccountingBean> lMdaMonthlyList = objMDAAccountingBean.getlMdaMonthlyList();
				if (lMdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lMdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "DA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				// ADDED BY SUGAND - 
				
				List<MDAAccountingBean> lRdaMonthlyList = objMDAAccountingBean.getRejectedDAList();
				if (lRdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lRdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "RDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				
				List<MDAAccountingDtlBean> lSetOffList = objMDAAccountingBean.getlSetOffList();
				if (lSetOffList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lSetOffList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "SO", objMDAAccountingDtlBean.getDescription(),
										objMDAAccountingDtlBean.getSetOffBCAmount(), objMDAAccountingDtlBean.getSetOffTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getVoucherNo(), "","" });
					}
				}
				
				List<MDAAccountingBean> lPPMonthlyList = objMDAAccountingBean.getPostPonedList();
				if (lPPMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lPPMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "PDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				
				// END 
				
				// ADDED BY SUNDAR FOR AGENCY MONITORING FEE

				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList = objMDAAccountingBean.getlAgencyMonitoringFeeList();
				if (lAgencyMonitoringFeeList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL_AGENCY_MONITORING,
								new Object[] { sMdaNo, "AMF", sMdaNo + "-AGENCY MONITORING FEES", objMDAAccountingDtlBean.getTotalAmount(), objMDAAccountingDtlBean.getTotalAmount() });
					}
				}

				// END

				List<MDAAccountingDtlBean> lOtherCostList = objMDAAccountingBean.getlOtherCostList();
				if (lOtherCostList != null) {

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCostList) {

						/*if (objMDAAccountingDtlBean.isSelect() == true) {*/

							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdescription(),
											objMDAAccountingDtlBean.getOtherBCAmount(), objMDAAccountingDtlBean.getOtherTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
											objMDAAccountingDtlBean.getClaimNo(), objMDAAccountingDtlBean.getVoyage(),"" });
						/*}*/

					}

				}
				
                        // vishnu changes
				
				List<MDAAccountingDtlBean> lRemittancePaidList = objMDAAccountingBean.getlRemittancePaidList();
				if (lRemittancePaidList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittancePaidList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] {sMdaNo,objMDAAccountingDtlBean.getType(),objMDAAccountingDtlBean.getRemitPaiddescription(),objMDAAccountingDtlBean.getRemitPaidBCAmount(),objMDAAccountingDtlBean.getRemitPaidTCAmount(),objMDAAccountingDtlBean.getExchangeRate(),objMDAAccountingDtlBean.getClaimNo(),"",""});
					}
				}
				
				


				List<MDAAccountingDtlBean> lRemittanceReceivedList = objMDAAccountingBean.getlRemittanceReceivedList();
				if (lRemittanceReceivedList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittanceReceivedList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "","" });
					}
				}
				
				
				List<MDAAccountingDtlBean> lOverDueFreightList = objMDAAccountingBean.getlOverDueFreightList();
				if (lOverDueFreightList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOverDueFreightList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "","" });
					}
				}
				
				

				List<MDAAccountingDtlBean> lOtherCreditList = objMDAAccountingBean.getlOtherCreditlist();
				if (lOtherCreditList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCreditList) {
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
											objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), "", "", otherCreditsServerPath + "/" + objMDAAccountingDtlBean.getFile()});
						}else {
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
											objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), "", "", ""});
						}
						
					}
				}
				
				List<MDAAccountingDtlBean> lOtherdebitslist = objMDAAccountingBean.getlOtherdebitslist();
				if (lOtherdebitslist != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherdebitslist) {
						if(objMDAAccountingDtlBean.getFile()!=null && !objMDAAccountingDtlBean.getFile().equalsIgnoreCase("")) {
							jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
											objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", otherDebitsServerPath + "/" + objMDAAccountingDtlBean.getFile() });
						}else {
							jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),
											objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(),
											objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
						}
						
					}
				}

				List<MDAAccountingDtlBean> lAgentsCollectionList = objMDAAccountingBean.getlAgentsCollectionMade();
				if (lAgentsCollectionList != null) {
					double totalamount = 0.0;

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgentsCollectionList) {
						if (objMDAAccountingDtlBean.getAgentBCCollectionAmount() > 0) {
							totalamount = objMDAAccountingDtlBean.getAgentTCCollectionAmount() / objMDAAccountingDtlBean.getAgentBCCollectionAmount();
						} else {
							totalamount = 0.0;
						}
						String voucherDateDesp = "";
						if((objMDAAccountingDtlBean.getWkStartVoucherDate() != null && objMDAAccountingDtlBean.getWkStartVoucherDate() != null) || (objMDAAccountingDtlBean.getWkStartVoucherDate().equalsIgnoreCase("") && objMDAAccountingDtlBean.getWkEndVoucherDate().equalsIgnoreCase(""))) {
							voucherDateDesp = " - ["+"Voucher Date From "+objMDAAccountingDtlBean.getWkStartVoucherDate()+" to "+objMDAAccountingDtlBean.getWkStartVoucherDate()+"]";
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getAgentCollectionDescrption()+voucherDateDesp,
										objMDAAccountingDtlBean.getAgentBCCollectionAmount(), objMDAAccountingDtlBean.getAgentTCCollectionAmount(),
										truncateDecimal((totalamount), 3), "", "", ""

								});
						
						/*for (MDAAccountingDtlBean objSplit : objMDAAccountingDtlBean.getSplitup()) {
							
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL_SPLIT,
									new Object[] {sMdaNo,objMDAAccountingDtlBean.getAgentCollectionDescrption(),objSplit.getVoucherNo(),objSplit.getVoucherDate(),objSplit.getExRate(),objSplit.getBcAmount(),objSplit.getTcAmount()});
						}*/
						
						
					}
				}
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean saveSubmitMda(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
  System.out.println("save test FREight------");
		try {
			String sMdaNo = "";
			int amfInvoiceCheckCount = 0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GENERATE_MDA_NO);
			for (Map row : rows) {
				sMdaNo = (String) row.get("mda_no");
			}

			String isSubmit = "Submitted";

			int iTemp = jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_HDR, new Object[] { sMdaNo, objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getSupplierCode(),
					objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonth(), objMDAAccountingBean.getYear(), "P", objMDAAccountingBean.getCompanyCode(),
					objMDAAccountingBean.getExchangeRate(), objMDAAccountingBean.getTcAmountOpenBal(), objMDAAccountingBean.getBcAmountOpenBal(), objMDAAccountingBean.getClosingTcAmount(),objMDAAccountingBean.getClosingBcAmount(),isSubmit,objMDAAccountingBean.getNilMsa(),objMDAAccountingBean.getExgAmount(),objMDAAccountingBean.getJvNo(),objMDAAccountingBean.getExgAmountTC(),userDetails.getUserId() });
			
			jdbcTemplate.update(MDAAccountingUtil.SAVE_SUBMIT_DATE,new Object[] { userDetails.getUserId(), userDetails.getUserId(), sMdaNo});

			if (iTemp > 0) {
				List<MDAAccountingBean> lMdaMonthlyList = objMDAAccountingBean.getlMdaMonthlyList();
				if (lMdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lMdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "DA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
// ADDED BY SUGAND - GFSTKT1611202253
				
				
				List<MDAAccountingBean> lRdaMonthlyList = objMDAAccountingBean.getRejectedDAList();
				if (lRdaMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lRdaMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "RDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "", ""

								});
					}
				}
				
				List<MDAAccountingBean> lPPMonthlyList = objMDAAccountingBean.getPostPonedList();
				if (lPPMonthlyList != null) {
					double totalamount = 0.0;
					for (MDAAccountingBean objMDAAccountingTempBean : lPPMonthlyList) {
						if (objMDAAccountingTempBean.getBcAmount() > 0) {
							totalamount = objMDAAccountingTempBean.getTcAmount() / objMDAAccountingTempBean.getBcAmount();
						} else {
							totalamount = 0.0;
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "PDA", objMDAAccountingTempBean.getVesselName() + "-" + objMDAAccountingTempBean.getVoyageNo() + " : " + objMDAAccountingTempBean.getPortCode(),
										objMDAAccountingTempBean.getBcAmount(), objMDAAccountingTempBean.getTcAmount(), truncateDecimal((totalamount), 3), "", "",""

								});
					}
				}
				
				// END
				
				// ADDED BY SUGAND
				
				List<MDAAccountingDtlBean> lSetOffList = objMDAAccountingBean.getlSetOffList();
				if (lSetOffList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lSetOffList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, "SO", objMDAAccountingDtlBean.getDescription(),
										objMDAAccountingDtlBean.getSetOffBCAmount(), objMDAAccountingDtlBean.getSetOffTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getVoucherNo(), "","" });
					}
				}
				
				
				// END

				List<MDAAccountingDtlBean> lOtherCostList = objMDAAccountingBean.getlOtherCostList();
				if (lOtherCostList != null) {

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCostList) {

					/*	if (objMDAAccountingDtlBean.isSelect() == true) {*/

							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL,
									new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdescription(),
											objMDAAccountingDtlBean.getOtherBCAmount(), objMDAAccountingDtlBean.getOtherTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
											objMDAAccountingDtlBean.getClaimNo(), objMDAAccountingDtlBean.getVoyage(),"" });
						/*}*/

					}

				}
				
				List<MDAAccountingDtlBean> lOtherdebitslist = objMDAAccountingBean.getlOtherdebitslist();
				if (lOtherdebitslist != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherdebitslist) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] {sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherdebitsDescrption(),objMDAAccountingDtlBean.getOtherdebitsBCAmount(), objMDAAccountingDtlBean.getOtherdebitsTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),objMDAAccountingDtlBean.getClaimNo(),"",""});
					}
				}
				
				
				List<MDAAccountingDtlBean> lOtherCreditList = objMDAAccountingBean.getlOtherCreditlist();
				if (lOtherCreditList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherCreditList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getOtherCreditsDescrption(),
										objMDAAccountingDtlBean.getOtherCreditsBCAmount(), objMDAAccountingDtlBean.getOtherCreditsTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), "", "", "" });
					}
				}

				List<MDAAccountingDtlBean> lRemittancePaidList = objMDAAccountingBean.getlRemittancePaidList();
				if (lRemittancePaidList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittancePaidList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitPaiddescription(),
										objMDAAccountingDtlBean.getRemitPaidBCAmount(), objMDAAccountingDtlBean.getRemitPaidTCAmount(), objMDAAccountingDtlBean.getExchangeRate(),
										objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}

				List<MDAAccountingDtlBean> lRemittanceReceivedList = objMDAAccountingBean.getlRemittanceReceivedList();
				if (lRemittanceReceivedList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lRemittanceReceivedList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "", "" });
					}
				}
				
				// ADDED BY SUNDAR FOR OVERDUE FREIGHT UPDATE

				List<MDAAccountingDtlBean> lOverDueFreightList = objMDAAccountingBean.getlOverDueFreightList();
				if (lOverDueFreightList != null) {
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOverDueFreightList) {
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getRemitReceiveddescription(),
										objMDAAccountingDtlBean.getRemitReceivedBCAmount(), objMDAAccountingDtlBean.getRemitReceivedTCAmount(),
										objMDAAccountingDtlBean.getExchangeRate(), objMDAAccountingDtlBean.getClaimNo(), "","" });
					}
				}

				List<MDAAccountingDtlBean> lAgentsCollectionList = objMDAAccountingBean.getlAgentsCollectionMade();
				if (lAgentsCollectionList != null) {
					double totalamount = 0.0;

					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgentsCollectionList) {
						if (objMDAAccountingDtlBean.getAgentBCCollectionAmount() > 0) {
							totalamount = objMDAAccountingDtlBean.getAgentTCCollectionAmount() / objMDAAccountingDtlBean.getAgentBCCollectionAmount();
						} else {
							totalamount = 0.0;
						}
						String voucherDateDesp = "";
						if((objMDAAccountingDtlBean.getWkStartVoucherDate() != null && objMDAAccountingDtlBean.getWkStartVoucherDate() != null) || (objMDAAccountingDtlBean.getWkStartVoucherDate().equalsIgnoreCase("") && objMDAAccountingDtlBean.getWkEndVoucherDate().equalsIgnoreCase(""))) {
							voucherDateDesp = " - ["+"Voucher Date From "+objMDAAccountingDtlBean.getWkStartVoucherDate()+" to "+objMDAAccountingDtlBean.getWkStartVoucherDate()+"]";
						}
						jdbcTemplate.update(
								MDAAccountingUtil.SAVE_MDA_DTL,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getType(), objMDAAccountingDtlBean.getAgentCollectionDescrption()+voucherDateDesp,
										objMDAAccountingDtlBean.getAgentBCCollectionAmount(), objMDAAccountingDtlBean.getAgentTCCollectionAmount(),
										truncateDecimal((totalamount), 3), "", "", ""

								});
						
						
                             /* for (MDAAccountingDtlBean objSplit : objMDAAccountingDtlBean.getSplitup()) {
							
							jdbcTemplate.update(
									MDAAccountingUtil.SAVE_MDA_DTL_SPLIT,
									new Object[] {sMdaNo,objMDAAccountingDtlBean.getAgentCollectionDescrption(),objSplit.getVoucherNo(),objSplit.getVoucherDate(),objSplit.getExRate(),objSplit.getBcAmount(),objSplit.getTcAmount()});
						}*/
					}
				}
				
				// ADDED BY SUNDAR FOR AGENCY MONITORING FEE
				//ADDED BY GOKUL FOR PIA GENERATE IN AGENCY MONITORING INCOME

				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList = objMDAAccountingBean.getlAgencyMonitoringFeeList();
				List<MDAAccountingDtlBean> lAgencyMonitoringFeeList1 = new ArrayList<>();
				if (lAgencyMonitoringFeeList != null && !lAgencyMonitoringFeeList.isEmpty()) {
					
					int slNo=1;
					String sInvoice="";
					String query="";
					query = "select to_char(now(),'dd/mm/yyyy')";
					String invodate = objMDAAccountingBean.getAmfSubmitDate();
					 
					
					String location = getLocationForCompany(objMDAAccountingBean.getCompanyCode());
					
					sInvoice = getInvoiceNoEx(invodate.substring(6), location);
					
					amfInvoiceCheckCount = jdbcTemplate.queryForObject(MDAAccountingUtil.COUNT_CHECK_AMF_INVOICE,
							new Object[] { "VGLO0005", objMDAAccountingBean.getCompanyCode(), sMdaNo + "-Submitted" + "-AGENCY MONITORING INCOME" },
							Integer.class);
					
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_MDA_DTL_AGENCY_MONITORING,
								new Object[] { sMdaNo, "AMF", sMdaNo +"-Submitted" + "-AGENCY MONITORING FEES", objMDAAccountingDtlBean.getTotalAmount(), objMDAAccountingDtlBean.getTotalAmount() });
						lAgencyMonitoringFeeList1 = objMDAAccountingDtlBean.getSplitupNew();
						
						if(amfInvoiceCheckCount == 0) {
							
							jdbcTemplate.update(MDAAccountingUtil.ALLOCATE_INVOICE,
									new Object[] { sInvoice,invodate, null,"VGLO0005", null, "USD",userDetails.getUserId(), null,null, objMDAAccountingDtlBean.getTotalAmount(),objMDAAccountingDtlBean.getTotalAmount(),
											"C0028", sMdaNo +"-Submitted" + "-AGENCY MONITORING INCOME", AccountsConstants.TRADE_CREDITORS_AH,
											AccountsConstants.TRADE_CREDITORS_SG, null, userDetails.getUserId() });
							
							savePurchaseInvoiceCreditHeaderProcedureCall(objMDAAccountingDtlBean,sInvoice,invodate,sMdaNo);
							
						}
						
					}
					for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList1) {
						jdbcTemplate.update(MDAAccountingUtil.SAVE_AGENCY_MONITORING_BREAKUP,
								new Object[] { sMdaNo, objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), objMDAAccountingDtlBean.getPortSeq(), objMDAAccountingDtlBean.getTotalTues() });
					
						if(amfInvoiceCheckCount == 0) {
							
							jdbcTemplate.update(MDAAccountingUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {sInvoice,"10090030","USD",objMDAAccountingDtlBean.getTotalTues(),objMDAAccountingDtlBean.getTotalTues(),
											objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), Integer.parseInt(objMDAAccountingDtlBean.getPortSeq()),
											objMDAAccountingDtlBean.getTotalTues(),slNo,"C0028",
											"A","1009",sMdaNo +"-Submitted" + "-AGENCY MONITORING INCOME",null,null,objMDAAccountingDtlBean.getTotalTues()});
							
//							jdbcTemplate.update(MDAAccountingUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
//									new Object[] {sInvoice,"10090030","USD",objMDAAccountingDtlBean.getTotalTues(),objMDAAccountingDtlBean.getTotalTues(),
//											objMDAAccountingDtlBean.getVoyage(), objMDAAccountingDtlBean.getPort(), Integer.parseInt(objMDAAccountingDtlBean.getPortSeq()),
//											objMDAAccountingDtlBean.getTotalTues(),1,objMDAAccountingBean.getCompanyCode(),
//											"A","1009",sMdaNo +"-Submitted" + "-AGENCY MONITORING INCOME",null,null,objMDAAccountingDtlBean.getTotalTues()});
							slNo++;
						}
						
					}
					
					// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { sInvoice.trim() });
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { sInvoice.trim() });
					
					// END
					
				}

				// END

				// ------- ADDED VALIDATION BY JAWAHIR TO PREVENT AMOUNT DIFFERENT --------------------------
				
				correctClosingAmount(sMdaNo);

				isSuccess = true;
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING MSA SUBMIT TIME

				String toMail = null;
				Email email = new Email();

				toMail = userDetails.getEmail();
				String sFromAddress = "support@paragondynamics.in";
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = { "appsupport@marsaocean.com","support@paragondynamics.in" };
				email.setToEmailAddress(toEmailIds);
				email.setSubject("Submitted MDA");
				StringBuffer sb1 = new StringBuffer();

				sb1.append("<html><body>");

				String agentName = objMDAAccountingBean.getSupplierName();
				String month = String.valueOf(objMDAAccountingBean.getMonth());
				String year = String.valueOf(objMDAAccountingBean.getYear());
				String companyCodes[] = objMDAAccountingBean.getCompanyCode().split(",");
				String compCode = "";
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				String submittedBy = userDetails.getUsername();

				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				Date date = new Date();

				sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "MSA Submitted Details</b></FONT></td></tr></TABLE><br> ");

				sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Agent Name</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + agentName + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Month</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + month + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Year</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + year + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Company Code</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + companyName + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted By</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + submittedBy + "</font></TD></TR>");

				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted Date & Time</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");

				sb1.append("</table>");

				sb1.append("</body></html>");

				email.setBodyHtml(sb1.toString());

				try {

					MailUtility.sendMail(email, "");

				} catch (Exception e) {

					e.printStackTrace();

				}

				// END
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	// EDIT
	@Override
	public List<MDAAccountingDtlBean> getAgentCollectionList(String agentCode, int month, int year, String companyCode) {
		List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();
		List<MDAAccountingDtlBean> splitupList = new ArrayList<>();
		List<MDAAccountingDtlBean> splitup1 = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(companyCode.equalsIgnoreCase("C0001")){
				
				lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_LIST_START_END_DT, new Object[] { month, year, agentCode, companyCode },
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
				
			}else if(companyCode.equalsIgnoreCase("C0028")){
				
				lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_LIST_START_END_DT_SIN, new Object[] { month, year, agentCode, companyCode },
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
			}
			
			
			
			for(MDAAccountingDtlBean obj:lAgentCollectionList) {
			
				if(companyCode.equalsIgnoreCase("C0001")){
					
					splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP, new Object[] { month, year, agentCode, companyCode,obj.getWeek() },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
				}else if(companyCode.equalsIgnoreCase("C0028")){
					
					splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP_SIN, new Object[] { month, year, agentCode, companyCode,obj.getWeek() },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
				}
			
			
			
			obj.setSplitup(splitupList);
			
			for(MDAAccountingDtlBean obj1:splitupList) {

				
				splitup1 = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP_InvoiceNo, new Object[] {obj1.getVoucherNo() },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
			
				obj1.setSplitup1(splitup1);
			
			

			}	
			

			}
			

		
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentCollectionList;
	}
	
	
	@Override
	public List<MDAAccountingDtlBean> getOtherCreditlist(String agentCode, int month, int year, String companyCode) {
		List<MDAAccountingDtlBean> lOtherCreditList = new ArrayList<>();
		List<MDAAccountingDtlBean> splitupList = new ArrayList<>();
		List<MDAAccountingDtlBean> splitup1 = new ArrayList<>();
		List<MDAAccountingDtlBean> ODList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			/*String query = "select expense_code, dl.description as otherCreditsDescrption, dl.exchange_rate, sum(actual_tc_amount) as otherCreditsTCAmount, sum(actual_bc_amount) as otherCreditsBCAmount from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh " + 
					" where dl.disbursement_code = dh.disbursement_code and " + 
					" expense_code in ('ED015','ED016','ED027','ED042','ED208','ED209','ED210','ED211','ED212')  " + 
					" and TO_CHAR(dh.disbursement_date,'MM')::int =? and TO_CHAR(dh.disbursement_date,'YYYY')::int =?  " + 
					" and dh.supplier_code =? and dh.company_code =? " + 
					" group by expense_code, dl.description, dl.exchange_rate " ;
			lOtherCreditList = jdbcTemplate.query(query, new Object[] { month, year, agentCode, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
*/			
			/*int count = 0;
			
			if(month==1){
				month = 12;
				year = year-1;
				
				count = jdbcTemplate.queryForObject(
						"select count(dl.status) from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh  where dl.disbursement_code = dh.disbursement_code and dl.status in ('R') and TO_CHAR(dh.disbursement_date,'MM')::int =? and TO_CHAR(dh.disbursement_date,'YYYY')::int =? "
						+ "and dh.supplier_code =? and dh.company_code =?",new Object[] { month, year, agentCode, companyCode }, Integer.class); 
			}else{
			
				count = jdbcTemplate.queryForObject(
						"select count(dl.status) from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh  where dl.disbursement_code = dh.disbursement_code and dl.status in ('R') and TO_CHAR(dh.disbursement_date,'MM')::int =? and TO_CHAR(dh.disbursement_date,'YYYY')::int =? "
						+ "and dh.supplier_code =? and dh.company_code =?",new Object[] { month-1, year, agentCode, companyCode }, Integer.class); 
			}
			
			 
			
			if(count>0){
				
				String daCode = jdbcTemplate.queryForObject(
						"select dl.disbursement_code from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh  where dl.disbursement_code = dh.disbursement_code and dl.status in ('R') and TO_CHAR(dh.disbursement_date,'MM')::int =? and TO_CHAR(dh.disbursement_date,'YYYY')::int =? "
						+ "and dh.supplier_code =? and dh.company_code =? limit 1",new Object[] { month-1, year, agentCode, companyCode }, String.class);
				
				String query1 = "select concat(dh.disbursement_code,' - DA for the Month : ',month,'-',year,' & Voyage : ',voyage_id,' , Port : ',dh.port_sequence,'-', port_id) as otherCreditsDescrption, dl.exchange_rate, sum(actual_tc_amount+tax_tc_amount) as otherCreditsTCAmount, sum(actual_bc_amount+tax_bc_amount) as otherCreditsBCAmount,'OCR' as type from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh where dl.disbursement_code = dh.disbursement_code and dl.disbursement_code = ? "
						+ "group by dl.exchange_rate,dh.disbursement_code";
				
				
				splitupList = jdbcTemplate.query(query1, new Object[] { daCode },
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
			}*/
			
			// COMMENTED BY SUGAND
//			String query1 = "with t1 as ( "
//					+ "select concat(dh.disbursement_code,' - DA for the Month : ',month,'-',year,' & Voyage : ',voyage_id,' , Port : ',dh.port_sequence,'-', port_id) as otherCreditsDescrption, dl.exchange_rate, sum(actual_tc_amount+tax_tc_amount)+dh.gst_actual as otherCreditsTCAmount, sum(actual_bc_amount+tax_bc_amount)+dh.gst_local_actual as otherCreditsBCAmount,'OCR' as type from disbursement_accounting_dtl dl, disbursement_accounting_hdr dh where dl.disbursement_code = dh.disbursement_code "
//					+ "and dl.status in ('R') and created_date::date >= '2020-01-01'::date and dh.company_code = ? and dh.supplier_code = ? group by dl.exchange_rate,dh.disbursement_code order by dh.disbursement_code "
//					+ ") "
//					+ ",t2 as ( "
//					+ "select * from mda_dtl where description in (select otherCreditsDescrption from t1) "
//					+ ") "
//					+ "select  otherCreditsDescrption, exchange_rate, otherCreditsTCAmount, otherCreditsBCAmount, type from t1 where otherCreditsDescrption not in (select description from t2)";
			
			// ADDED BY SUNDAR FOR PICKING REJECTED DA FOR NEXT MONTH
			
			String mdastatus = "", maxiSubmittedMonth = "";

			Integer count = jdbcTemplate.queryForObject("select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",
					new Object[] { month, year, agentCode, companyCode }, Integer.class);

			if (count > 0) {
				mdastatus = jdbcTemplate.queryForObject("select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",
						new Object[] { month, year, agentCode, companyCode }, String.class);
			}

			int rejectedMonth = 0, rejectedMonthDACount = 0;
			
			rejectedMonthDACount = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_REJECTED_DA_MONTH_COUNT, new Object[] { companyCode, agentCode }, Integer.class);
			
			if(rejectedMonthDACount > 0) {
				
				rejectedMonth = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_REJECTED_DA_MONTH, new Object[] { companyCode, agentCode, month }, Integer.class);

				maxiSubmittedMonth = jdbcTemplate.queryForObject("SELECT "
						+ "  CASE "
						+ "    WHEN COALESCE((SELECT MAX(month) FROM mda_hdr WHERE supplier_code = ?  AND company_code = ? AND year = ? AND is_submit = 'Submitted'), 0) = 0 "
						+ "    THEN  COALESCE((SELECT MAX(month) FROM mda_hdr WHERE supplier_code = ? AND company_code = ? AND year = ? AND is_submit = 'Submitted'), 0) "
						+ "    ELSE COALESCE((SELECT MAX(month) FROM mda_hdr WHERE supplier_code = ? AND company_code = ? AND year = ? AND is_submit = 'Submitted'), 0) "
						+ "  END AS month;",
						new Object[] { agentCode, companyCode, year,agentCode, companyCode, year-1,agentCode, companyCode, year }, String.class);

				if (String.valueOf(rejectedMonth).equalsIgnoreCase(String.valueOf(month - 1)) && !mdastatus.equalsIgnoreCase("Submitted")) {

					splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_OTHERCREDIT_FUNC, new Object[] { companyCode, agentCode,month },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));

				} else {
					if (Integer.parseInt(maxiSubmittedMonth) == 12) {
					    
						if (String.valueOf(1).equalsIgnoreCase(String.valueOf(month))) {

							splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_OTHERCREDIT_FUNC, new Object[] { companyCode, agentCode,month },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));

						}
					}
					

				}
				
			} else {
				
				splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_OTHERCREDIT_FUNC, new Object[] { companyCode, agentCode,month },
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
				
			}
			
			// END
			
			lOtherCreditList.addAll(splitupList);
			
			
			// ADDED BY SUGAND FOR PICKING REJECTED OTHER DEBITS TO OTHER CREDITS
			
			
			
			if(month == 1){
				int mon = 12;
				int lastyear = year - 1;
				ODList =	jdbcTemplate.query(MDAAccountingUtil.GET_REJECTED_OD, new Object[] { agentCode, mon, lastyear,  companyCode, 
						agentCode, month, year, companyCode}, 
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
			}else{
				ODList =	jdbcTemplate.query(MDAAccountingUtil.GET_REJECTED_OD, new Object[] { agentCode, month-1, year,  companyCode, 
						agentCode, month, year, companyCode}, 
						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
			}
			
			
			lOtherCreditList.addAll(ODList);
			
			
			// END ..
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lOtherCreditList;
	}

	// edit query
	@Override
	
	public MDAAccountingBean getMDADetails(String agentCode, int month, int year, String companyCode) {
		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		MDAAccountingDtlBean objMDAAccountingDtlBean;
		try {
			double balRP = 0;
			double balRR = 0;
			double newBal = 0;
			double openingBalance = 0;
			double openingBalancebc = 0;
			double balRPbc = 0;
			double balRRbc = 0;
			double newBalbc = 0;
			int realmonth = month;
			int realyear = year;
			double exgAmountTC =  0.0;
			String exgAmountTCjvNo = "";
			
			String mdaNoForAMF = "";
			
			objMDAAccountingBean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			List<MDAAccountingDtlBean> lMDADetailList = new ArrayList<>();
			List<MDAAccountingBean> postponedlist = new ArrayList<>();

			lMDADetailList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_DTL, new Object[] { objMDAAccountingBean.getMdaNo() }, new BeanPropertyRowMapper<>(
					MDAAccountingDtlBean.class));

			Double d =jdbcTemplate.queryForObject(MDAAccountingUtil.exg, new Object[] {  objMDAAccountingBean.getMdaNo() ,agentCode },
					Double.class);
			objMDAAccountingBean.setExgAmount(d);
			if(d<0){
				objMDAAccountingBean.setValue("Exchange Loss");
				
				exgAmountTCjvNo = jdbcTemplate.queryForObject(MDAAccountingUtil.exgTCJV, new Object[] {  objMDAAccountingBean.getMdaNo() ,agentCode }, String.class);
				exgAmountTC = jdbcTemplate.queryForObject(MDAAccountingUtil.exgTC, new Object[] {  objMDAAccountingBean.getMdaNo() ,agentCode }, Double.class);
				objMDAAccountingBean.setExgAmountTC(exgAmountTC);
				objMDAAccountingBean.setJvNo(exgAmountTCjvNo);
			}else {
				
				objMDAAccountingBean.setValue("Exchange Gain");
				exgAmountTCjvNo = jdbcTemplate.queryForObject(MDAAccountingUtil.exgTCJV, new Object[] {  objMDAAccountingBean.getMdaNo() ,agentCode }, String.class);
					exgAmountTC = jdbcTemplate.queryForObject(MDAAccountingUtil.exgTC, new Object[] {  objMDAAccountingBean.getMdaNo() ,agentCode }, Double.class);
					objMDAAccountingBean.setExgAmountTC(exgAmountTC);
					objMDAAccountingBean.setJvNo(exgAmountTCjvNo);
			}
			if(year == 2018){

				if (month - 5 == 0) {
					month = month;
					year = year;
				} else if( month - 1 == 0){
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
			
			}else{
				
				if( month - 1 == 0){
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
				
			}

			if(year == 2018 && month - 5 == 0) {
			
					int openingBalanceCntMay = jdbcTemplate.queryForObject(
							"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=?  and company_code =?",new Object[] { agentCode,
									month, year, companyCode }, Integer.class);
					
					if(openingBalanceCntMay > 0){
						openingBalance = jdbcTemplate.queryForObject(
								"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? and company_code =?", new Object[] { agentCode,
										month, year, companyCode }, Double.class);
						
						openingBalancebc = jdbcTemplate.queryForObject(
								"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month::int = ? and year::int=? and company_code =?", new Object[] { agentCode,
										month, year, companyCode }, Double.class);
					}
					
					
					objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
					objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
					
				
			}else{
				
				int openingBalanceCnt = jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=? and company_code =?",new Object[] { agentCode,
								month, year, companyCode }, Integer.class);
				
				if(openingBalanceCnt > 0){
					openingBalance= jdbcTemplate.queryForObject(
							"select distinct coalesce(closing_balance_tc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=?  and company_code =?",new Object[] { agentCode,
									month, year, companyCode }, Double.class);
				}
				
				int openingBalancebcCnt= jdbcTemplate.queryForObject(
						"select count(*) from mda_hdr where supplier_code =? and month::int = ? and year::int=?  and company_code =?",new Object[] { agentCode,
								month, year, companyCode }, Integer.class);
				
				if(openingBalancebcCnt > 0){
				openingBalancebc= jdbcTemplate.queryForObject(
						"select distinct coalesce(closing_balance_bc_amount,0) from mda_hdr where supplier_code =? and month::int = ? and year::int=?  and company_code =?",new Object[] { agentCode,
								month, year, companyCode }, Double.class);
				}
				
			
			objMDAAccountingBean.setRemittancesOpenBalbc(openingBalancebc);
			objMDAAccountingBean.setRemittancesOpenBal(openingBalance);
			
			

		}
			if (realmonth == 7 && year ==2018 && agentCode.equalsIgnoreCase("VEAS0002")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(-52018.68);
				objMDAAccountingBean.setRemittancesOpenBal(-6341076.70);
			}
			
			if (realmonth == 6 && year ==2021 && agentCode.equalsIgnoreCase("VSIM0005")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(-771373.345);
				objMDAAccountingBean.setRemittancesOpenBal(-771373.345);
			}
			
			
			if (realmonth == 12 && year ==2019 && agentCode.equalsIgnoreCase("VSIM0006")) {
				objMDAAccountingBean.setRemittancesOpenBal(-1181524823.51);
			}
			
			if (realmonth == 12 && year ==2019 && agentCode.equalsIgnoreCase("VGLO0006")) {
				objMDAAccountingBean.setRemittancesOpenBal(-1597776.27);
			}
		
			System.out.println(objMDAAccountingBean.getRemittancesOpenBal() + " " + objMDAAccountingBean.getExchangeRate());

			System.out.println("edit query 2" + MDAAccountingUtil.GET_MDA_DTL);
			List<MDAAccountingDtlBean> lDAList = new ArrayList<>();
			List<MDAAccountingDtlBean> lRDAList = new ArrayList<>();
			List<MDAAccountingDtlBean> lPDAList = new ArrayList<>();
			List<MDAAccountingDtlBean> lOtherCostList = new ArrayList<>();
			List<MDAAccountingDtlBean> lRemitPaidList = new ArrayList<>();
			List<MDAAccountingDtlBean> lRemitReceivedList = new ArrayList<>();
			List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();
			List<MDAAccountingDtlBean> lOtherCreditList = new ArrayList<>();
			List<MDAAccountingDtlBean> lOtherdebitslist =new ArrayList<>();
			List<MDAAccountingDtlBean> lOverDueList =new ArrayList<>();
			List<MDAAccountingDtlBean> lSetOffList =new ArrayList<>();
			List<MDAAccountingDtlBean> lAgencyMonitoringList =new ArrayList<>();

			for (MDAAccountingDtlBean objMDAAccountingDtlTempBean : lMDADetailList) {
				if ("DA".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					lDAList.add(objMDAAccountingDtlTempBean);

				} else if("RDA".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())){
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					lRDAList.add(objMDAAccountingDtlTempBean);
				}
				
				else if("PDA".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())){
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					lPDAList.add(objMDAAccountingDtlTempBean);
				}
				
				else if ("OC".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setOtherBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setOtherTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setOtherdescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setClaimNo(objMDAAccountingDtlTempBean.getClaimNo());
					objMDAAccountingDtlBean.setAgentId(objMDAAccountingDtlTempBean.getAgentId());
					objMDAAccountingDtlBean.setApproverTwo(objMDAAccountingDtlTempBean.getApproverTwo());
					objMDAAccountingDtlBean.setApproverOne(objMDAAccountingDtlTempBean.getApproverOne());
					objMDAAccountingDtlBean.setOneCmt(objMDAAccountingDtlTempBean.getOneCmt());
					objMDAAccountingDtlBean.setTwoCmt(objMDAAccountingDtlTempBean.getTwoCmt());
					objMDAAccountingDtlBean.setAgentNewId(objMDAAccountingDtlTempBean.getAgentNewId());
					objMDAAccountingDtlBean.setCostTo(objMDAAccountingDtlTempBean.getCostTo());
					objMDAAccountingDtlBean.setAccountHeadCode(objMDAAccountingDtlTempBean.getAccountHeadCode());
					objMDAAccountingDtlBean.setApproveDate(objMDAAccountingDtlTempBean.getApproveDate());
					objMDAAccountingDtlBean.setVoyage(objMDAAccountingDtlTempBean.getVoyage());
					objMDAAccountingDtlBean.setClaimStatus(objMDAAccountingDtlTempBean.getClaimStatus());
					objMDAAccountingDtlBean.setPino(objMDAAccountingDtlTempBean.getPino());
					lOtherCostList.add(objMDAAccountingDtlBean);

				} 
				
				else if ("OD".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setOtherdebitsBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setOtherdebitsTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setOtherdebitsDescrption(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setGeneralInvoiceNo(objMDAAccountingDtlTempBean.getDescription().split("-")[0].trim());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setOdStatus(objMDAAccountingDtlTempBean.getOdStatus());
					objMDAAccountingDtlBean.setFile(objMDAAccountingDtlTempBean.getFile());
					objMDAAccountingDtlBean.setPino(objMDAAccountingDtlTempBean.getPino());
					objMDAAccountingDtlBean.setDacode(objMDAAccountingDtlTempBean.getDacode());
					lOtherdebitslist.add(objMDAAccountingDtlBean);

				}
				else if ("RP".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setRemitPaidBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setRemitPaidTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setRemitPaiddescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setInvoiceno(objMDAAccountingDtlTempBean.getInvoiceno());
					
					if (objMDAAccountingDtlTempBean.getClaimNo() != null) {
					    objMDAAccountingDtlBean.setRpflag("Yes");
					} else {
					    objMDAAccountingDtlBean.setRpflag("No");
					}
					
					lRemitPaidList.add(objMDAAccountingDtlBean);

				} else if ("RR".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setRemitReceivedBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setRemitReceivedTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setRemitReceiveddescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setInvoiceno(objMDAAccountingDtlTempBean.getInvoiceno());
					if (objMDAAccountingDtlTempBean.getClaimNo() != null) {
					    objMDAAccountingDtlBean.setRrflag("Yes");
					} else {
					    objMDAAccountingDtlBean.setRrflag("No");
					}
					lRemitReceivedList.add(objMDAAccountingDtlBean);

				} else if ("AC".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					List<MDAAccountingDtlBean> splitupList = new ArrayList<>();
					List<MDAAccountingDtlBean> splitup1 = new ArrayList<>();
					
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setAgentBCCollectionAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setAgentTCCollectionAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setAgentCollectionDescrption(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setPcn(objMDAAccountingDtlTempBean.getPcn());
					objMDAAccountingDtlBean.setAcStatus(objMDAAccountingDtlTempBean.getAcStatus());
					
				// get breakup details
					int week=0;
					 
					if(objMDAAccountingDtlTempBean.getDescription()!=null && !objMDAAccountingDtlTempBean.getDescription().equalsIgnoreCase("")){
						String  week1 =objMDAAccountingDtlTempBean.getDescription().substring(5, 7);
						week=Integer.parseInt(week1);
					}
					
						if(companyCode.equalsIgnoreCase("C0001")){
							
							splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP, new Object[] { realmonth, realyear, agentCode, companyCode,week },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
						}else if(companyCode.equalsIgnoreCase("C0028")){
							
							splitupList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP_SIN, new Object[] { realmonth, realyear, agentCode, companyCode,week },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
						}
					
						objMDAAccountingDtlBean.setSplitup(splitupList);
					
					for(MDAAccountingDtlBean obj1:splitupList) {
						
						splitup1 = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_COLLECTION_SPLIT_UP_InvoiceNo, new Object[] {obj1.getVoucherNo() },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
					
						obj1.setSplitup1(splitup1);

					}	

			   // end get breakup details		
					
					
					lAgentCollectionList.add(objMDAAccountingDtlBean);

				} else if ("OCR".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setOtherCreditsBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setOtherCreditsTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setOtherCreditsDescrption(objMDAAccountingDtlTempBean.getDescription());
//					if(objMDAAccountingDtlTempBean.getDescription().contains("DC")) {
//						objMDAAccountingDtlBean.setOcr(true);
//					}else {
//						objMDAAccountingDtlBean.setOcr(false);
//					}
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setOcrPcn(objMDAAccountingDtlTempBean.getOcrPcn());
					objMDAAccountingDtlBean.setOcrStatus(objMDAAccountingDtlTempBean.getOcrStatus());
					objMDAAccountingDtlBean.setFile(objMDAAccountingDtlTempBean.getFile());
					lOtherCreditList.add(objMDAAccountingDtlBean);

				}else if ("FCM".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					if(!objMDAAccountingDtlTempBean.getDescription().equalsIgnoreCase("") && objMDAAccountingDtlTempBean.getDescription()!=null){
						objMDAAccountingDtlBean.setClaimNo(objMDAAccountingDtlTempBean.getDescription().split("-")[0].trim());
					}else{
						objMDAAccountingDtlBean.setClaimNo("");
					}
					
					objMDAAccountingDtlBean.setRemitReceivedBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setRemitReceivedTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setRemitReceiveddescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setInvoiceno(objMDAAccountingDtlTempBean.getInvoiceno());
					lOverDueList.add(objMDAAccountingDtlBean);

				} else if ("SO".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					
					// ADDED BY SUNDAR FOR PICK THE INVOICE NO & INVOICE DATE (Narration _ Set Off _ MSA)
					
					List<Map<String, Object>> rows12 = jdbcTemplate.queryForList(
							MDAAccountingUtil.GET_PIN_DETAILS_FOR_SETOFF,
							new Object[] { objMDAAccountingDtlTempBean.getClaimNo().trim() });

					for (Map row : rows12) {
						objMDAAccountingDtlBean.setVoucherNo(String.valueOf(row.get("voucherNo")));
						objMDAAccountingDtlBean.setVoucherDate(String.valueOf(row.get("voucherDate")));
					}
					
					// END
					
					/*if(!objMDAAccountingDtlTempBean.getDescription().equalsIgnoreCase("") && objMDAAccountingDtlTempBean.getDescription()!=null){
						objMDAAccountingDtlBean.setVoucherNo(objMDAAccountingDtlTempBean.getDescription().split("_")[0].trim());
						objMDAAccountingDtlBean.setVoucherDate(objMDAAccountingDtlTempBean.getDescription().split("_")[1].trim());
					}else{
						objMDAAccountingDtlBean.setVoucherNo("");
						objMDAAccountingDtlBean.setVoucherDate("");
					}*/
					
					objMDAAccountingDtlBean.setSetOffTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setSetOffBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setDescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setInvoiceno(objMDAAccountingDtlTempBean.getInvoiceno());
					lSetOffList.add(objMDAAccountingDtlBean);

				} 
				
				// ADDED BY SUNDAR FOR AGENCY MONITORING FEE

				else if ("AMF".equalsIgnoreCase(objMDAAccountingDtlTempBean.getType())) {
					List<MDAAccountingDtlBean> splitupListNew = new ArrayList<>();
					List<MDAAccountingDtlBean> splitupListNew1 = new ArrayList<>();

					objMDAAccountingDtlBean = new MDAAccountingDtlBean();
					objMDAAccountingDtlBean.setType(objMDAAccountingDtlTempBean.getType());
					objMDAAccountingDtlBean.setAgencyMonitoringBCAmount(objMDAAccountingDtlTempBean.getBcAmount());
					objMDAAccountingDtlBean.setAgencyMonitoringTCAmount(objMDAAccountingDtlTempBean.getTcAmount());
					objMDAAccountingDtlBean.setAgencyMonitoringDescription(objMDAAccountingDtlTempBean.getDescription());
					objMDAAccountingDtlBean.setExchangeRate(objMDAAccountingDtlTempBean.getExchangeRate());
					objMDAAccountingDtlBean.setInvoiceno(objMDAAccountingDtlTempBean.getInvoiceno());
					
					String mdastatus = "";

					Integer count = jdbcTemplate.queryForObject("select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",
							new Object[] { realmonth, realyear, agentCode, companyCode }, Integer.class);
					if (count > 0) {
						mdastatus = jdbcTemplate.queryForObject("select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",
								new Object[] { realmonth, realyear, agentCode, companyCode }, String.class);
					}

					if (mdastatus.equalsIgnoreCase("Submitted")) {

						String mdaNo = jdbcTemplate.queryForObject("select mda_no from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",
								new Object[] { realmonth, realyear, agentCode, companyCode }, String.class);
						
						mdaNoForAMF = mdaNo;

						splitupListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_STORED_AGENCY_MONITORING_LIST1, new Object[] { mdaNo.trim() },
								new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));

						for (MDAAccountingDtlBean obj : splitupListNew1) {
							splitupListNew = jdbcTemplate.query(MDAAccountingUtil.GET_STORED_AGENCY_MONITORING_LIST, new Object[] { mdaNo.trim() },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class)); // GET
							objMDAAccountingDtlBean.setSplitupNew(splitupListNew);
						}

					} else {

						String monthYear = "";
						if (String.valueOf(realmonth).length() > 1) {
							monthYear = (String.valueOf(realyear) + "-" + String.valueOf(realmonth)).trim() + "%";
						} else {
							monthYear = (String.valueOf(realyear) + "-" + "0" + String.valueOf(realmonth)).trim() + "%";
						}

						String realMonth = "";
						if (realmonth == 10 || realmonth == 11 || realmonth == 12) {
							realMonth = String.valueOf(realmonth);
						} else {
							realMonth = 0 + String.valueOf(realmonth);
						}

						if (realyear <= 2024 || (realmonth <= 5 && realyear <= 2025)) {
							splitupListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST1,
									new Object[] { realMonth, realyear, monthYear, agentCode },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
							for (MDAAccountingDtlBean obj : splitupListNew1) {
								splitupListNew = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST,
										new Object[] { realMonth, realyear, monthYear, agentCode },
										new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class)); // GET
								objMDAAccountingDtlBean.setSplitupNew(splitupListNew);
							}
						} else {
							// Step 1: Check if data exists
							int count1 = jdbcTemplate.queryForObject(MDAAccountingUtil.CHECK_EXISTING_AGENCY_MONITORING,
									new Object[] { realMonth, String.valueOf(realyear) }, Integer.class);

							// Step 2: Delete if exists
							if (count1 > 0) {
								jdbcTemplate.update(MDAAccountingUtil.DELETE_AGENCY_MONITORING, realMonth, String.valueOf(realyear));
							}

							// Step 3: Insert new data from function
							jdbcTemplate.update(MDAAccountingUtil.INSERT_AGENCY_MONITORING, realMonth, String.valueOf(realyear), agentCode, realMonth, realyear, monthYear, agentCode);
							
							splitupListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST3,
									new Object[] { realMonth, String.valueOf(realyear), agentCode },
									new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));// GET
							
							for (MDAAccountingDtlBean obj : splitupListNew1) {
								splitupListNew = jdbcTemplate.query(
										MDAAccountingUtil.GET_AGENCY_MONITORING_LIST2, new Object[] { realMonth, String.valueOf(realyear), agentCode },
										new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
								objMDAAccountingDtlBean.setSplitupNew(splitupListNew);
							}
							
						}

					}
					
					String descriptionSubmitted = mdaNoForAMF.trim() + "-Submitted-AGENCY MONITORING INCOME%";
					String descriptionApproved =  mdaNoForAMF.trim() + "-Approved-AGENCY MONITORING FEE%";
					
					
					List<MDAAccountingBean> invoiceList = jdbcTemplate.query(MDAAccountingUtil.GET_PIA_NO_AMF, new Object[] { "VGLO0005","C0028",descriptionSubmitted,agentCode,companyCode,descriptionApproved }, new BeanPropertyRowMapper<>(
							MDAAccountingBean.class));
					objMDAAccountingDtlBean.setInvoiceList(invoiceList);

					lAgencyMonitoringList.add(objMDAAccountingDtlBean);

				}

				// END
				
				

				/*
				 * select sum(tc_amount) from mda_hdr mh,mda_dtl md where
				 * mh.mda_no = md.mda_no and supplier_code like 'VALM0002' and
				 * ((month::int<10 and year::int=2016) or (year::int<=2015)) and
				 * type = 'RR'
				 */
				// objMDAAccountingBean =
				// jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR,
				// new Object[] { agentCode,month,year,companyCode }, new
				// BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));

				System.out.println("get list");
				objMDAAccountingBean.setlAgentsCollectionMade(lAgentCollectionList);
				objMDAAccountingBean.setlRemittanceReceivedList(lRemitReceivedList);
				objMDAAccountingBean.setlRemittancePaidList(lRemitPaidList);
				objMDAAccountingBean.setlOtherCostList(lOtherCostList);
				objMDAAccountingBean.setlDAAccountingList(lDAList);
				objMDAAccountingBean.setlOtherCreditlist(lOtherCreditList);
				objMDAAccountingBean.setlOtherdebitslist(lOtherdebitslist);
				objMDAAccountingBean.setlOverDueFreightList(lOverDueList);
				
				objMDAAccountingBean.setlPDAAccountingList(lPDAList);
				objMDAAccountingBean.setlRDAAccountingList(lRDAList);
				objMDAAccountingBean.setlSetOffList(lSetOffList);
				objMDAAccountingBean.setlAgencyMonitoringFeeList(lAgencyMonitoringList);

			}
			
			// ADDED BY SUGAND
			
			if(realmonth == 1){
				int mon = 12;
				int lastyear = realyear - 1;
				postponedlist =	getPostPonedList(agentCode,mon,lastyear,companyCode,realmonth,realyear);
			}else{
				postponedlist =	getPostPonedList(agentCode,realmonth-1,realyear,companyCode,realmonth,realyear);
			}
			
			objMDAAccountingBean.setPostPonedList(postponedlist);
			
			// END
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingBean;
	}
	
	
	public String checkNullData(Object Val) {
		String val = String.valueOf(Val);
		try {
			if (val == null || val == "" || val.equals("null")) {
				val = "";
			}

		} catch (Exception e) {
			val = "";
			e.printStackTrace();
		}
		return val;
	}

	public Double checkDoubleData(Object Val) {
		String val = String.valueOf(Val);
		Double v = 0.0;
		try {
			if (val == null || val == "" || val.equals("null")) {
				v = 0.0;
			} else {
				v = Double.parseDouble(val);
			}

		} catch (Exception e) {
			v = 0.0;
			e.printStackTrace();
		}
		return v;
	}

	private void sendMail(String invoiceNos, String agentName, String monthYear, String mdaNo) {
		String mailid = "";
		String ccid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String query = "";
			String date = "";
			String toEmpName = "";
			String emailId = "";
			String empName = "";

			mailid = "appsupport@marsaocean.com";

			emailId = "kishore@paragondynamics.in";
			
			if(agentName.equalsIgnoreCase("MARSALINER LANKA (PVT) LTD")){
			ccid="priyantha@gfslanka.com";
			}
			empName = "Kishore";

			String[] to = { emailId };
			String[] toCCMailIds = {ccid};
			String[] BCC = { "appsupport@marsaocean.com" };
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
			email.setBccEmailAddress(BCC);
			email.setSubject("MDA Approved - " + mdaNo);

			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<div>Dear " + empName + ",</div><br><br>");

			sb.append("<div style=\"width:100%\">MDA Approved" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Month-Year</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Invoice Nos</th>" + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + monthYear + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + invoiceNos + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
			MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public MDAAccountingResultBean getDropDown() {

		MDAAccountingResultBean resultBean = new MDAAccountingResultBean();
		List<SelectivityBean> monthList = new ArrayList<>();
		List<SelectivityBean> yearList = new ArrayList<>();

		try {
			monthList = jdbcTemplate.query(MDAAccountingUtil.MONTH_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setMonthList(monthList);

			yearList = jdbcTemplate.query(MDAAccountingUtil.YEAR_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setYearList(yearList);

			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
			e1.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public List<MDAAccountingBean> getMDAListAgent(MDAAccountingBean objMDAAccountingBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<MDAAccountingBean> companyList = new ArrayList<>();

		List<MDAAccountingBean> lMdaList = new ArrayList<>();
		try {

			String sDynamicQuery = "";

			// if(!userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			// sDynamicQuery=MDAAccountingUtil.GET_MDA_LIST;
			//
			// }
			// else{

			sDynamicQuery = MDAAccountingUtil.GET_MDA_LIST_AGENT;
			
			int count = jdbcTemplate.queryForObject("select count(*) from vendor_agent_mapping WHERE acct_head_code='VGLO0004' and EMP_ID= ?",new Object[] {userDetails.getUserId()}, Integer.class);		

			// }
			companyList = jdbcTemplate.query(MDAAccountingUtil.getCompanys, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
					MDAAccountingBean.class));

			String companyCode = userDetails.getCompanyCode();

			String companyCodes = null;

			for (MDAAccountingBean bean : companyList) {

				if (companyCodes == null) {

					companyCodes = "'" + bean.getCompanyCode() + "'";
				} else {

					companyCodes = companyCodes + "," + "'" + bean.getCompanyCode() + "'";
				}
			}

			if (userDetails.isAgent() || "C0028".equalsIgnoreCase(companyCode) || "C0029".equalsIgnoreCase(companyCode)) {
				sDynamicQuery += " and dah.SUPPLIER_CODE in ( select acct_head_code from vendor_agent_mapping WHERE  " + " EMP_ID='" + userDetails.getUserId() + "')";
			
			}
			
			if(count!=0){
				
				sDynamicQuery += " union "
						+ " "
						+ "select distinct v.vendor_name as supplierName,dah.SUPPLIER_CODE as supplierCode,dah.company_code as companyCode,cm.company_name as companyName, vpm.port as mapPortCode "
						+ "from DISBURSEMENT_ACCOUNTING_HDR dah "
						+ "inner join VENDOR_MASTER v on v.ACCT_HEAD_CODE = SUPPLIER_CODE "
						+ "inner join company_master cm on cm.company_code = dah.company_code "
						+ "inner join vendor_port_mapping vpm on vpm.acct_head_code = v.acct_head_code "
						+ "where  dah.is_submit ='Submitted' and dah.company_code = 'C0028'";
			
			}
			
			

			if (userDetails.getUserId().equalsIgnoreCase("M001")) {

				lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			}else if ("C0028".equalsIgnoreCase(companyCode)) {
				
				lMdaList = jdbcTemplate.query(sDynamicQuery + "  order by suppliername", new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				
			}else {

				lMdaList = jdbcTemplate.query(sDynamicQuery + " and dah.company_code in (" + companyCodes + ") order by suppliername ", new BeanPropertyRowMapper<>(
						MDAAccountingBean.class));

			}
			/*
			 * else {
			 * 
			 * if (objMDAAccountingBean.getYear() != 0) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and year = " +
			 * objMDAAccountingBean.getYear();
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * "  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ") order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (objMDAAccountingBean.getMonth() != 0) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and month = " +
			 * objMDAAccountingBean.getMonth();
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * "  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ")   order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("")
			 * && !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null)
			 * && objMDAAccountingBean.getSupplierCode() != null &&
			 * objMDAAccountingBean.getSupplierCode() != "" &&
			 * !objMDAAccountingBean.getSupplierCode().isEmpty()) {
			 * sDynamicQuery = sDynamicQuery + " and supplierCode = " + "'" +
			 * objMDAAccountingBean.getSupplierCode()+ "'";
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * "   order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ")   order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (objMDAAccountingBean.getMonth() != 0 &&
			 * objMDAAccountingBean.getYear() != 0) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and month = " +
			 * objMDAAccountingBean.getMonth() + " and year = " +
			 * objMDAAccountingBean.getYear(); ;
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * "  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ")  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (objMDAAccountingBean.getMonth() != 0 &&
			 * (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") &&
			 * !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) &&
			 * objMDAAccountingBean.getSupplierCode() != null)) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and month = " +
			 * objMDAAccountingBean.getMonth() + " and supplierCode = " + "'" +
			 * objMDAAccountingBean.getSupplierCode()+ "'"; ;
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ") order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (objMDAAccountingBean.getYear() != 0 &&
			 * (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") &&
			 * !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) &&
			 * objMDAAccountingBean.getSupplierCode() != null)) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and year = " +
			 * objMDAAccountingBean.getYear() + " and supplierCode = " + "'" +
			 * objMDAAccountingBean.getSupplierCode()+ "'"; ;
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * "order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ")  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * if (objMDAAccountingBean.getYear() != 0 &&
			 * objMDAAccountingBean.getMonth() != 0 &&
			 * (!objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("") &&
			 * !objMDAAccountingBean.getSupplierCode().equalsIgnoreCase(null) &&
			 * objMDAAccountingBean.getSupplierCode() != null)) {
			 * 
			 * sDynamicQuery = sDynamicQuery + " and year = " +
			 * objMDAAccountingBean.getYear() + " and month = " +
			 * objMDAAccountingBean.getMonth() + " and supplierCode = " + "'" +
			 * objMDAAccountingBean.getSupplierCode()+ "'"; ;
			 * 
			 * if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean
			 * >(MDAAccountingBean.class));
			 * 
			 * } else {
			 * 
			 * lMdaList = jdbcTemplate.query(sDynamicQuery +
			 * " and companycode in (" + companyCodes +
			 * ")  order by suppliername,year,month", new
			 * BeanPropertyRowMapper<MDAAccountingBean>(
			 * MDAAccountingBean.class));
			 * 
			 * }
			 * 
			 * }
			 * 
			 * }
			 */
			auditLogDao.auditLogForInsertList(new Object(), "F0413", "", "LIST");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaList;
	}

//	@Override
//	public List<MDAAccountingBean> getSupplierYear(String agentCode, String companycode) {
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		List<MDAAccountingBean> companyList = new ArrayList<>();
//
//		List<MDAAccountingBean> lSupplierYearList = new ArrayList<>();
//		try {
//
//			String sDynamicQuery = "";
//
//			// if(!userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
//			// sDynamicQuery=MDAAccountingUtil.GET_MDA_LIST;
//			//
//			// }
//			// else{
//			
//			String sDynamicQuery1 =
//					 "select distinct v.vendor_name as supplierName,rpd.sub_account_code as supplierCode,rph.company_code as companyCode,cm.company_name as companyName, "
//					+ "date_part('year', voucher_dt) as year,case when (select count(*) from month_wise_msa where supplierCode = ? and year =date_part('year', voucher_dt) and status <> 'A' and companycode=? )=0 then 'A' else 'P' end as status  from remittance_paid_hdr rph "
//					+ "left join remittance_paid_dtl rpd on rpd.voucher_no = rph.voucher_no "
//					+ "inner join VENDOR_MASTER v on v.ACCT_HEAD_CODE = rpd.sub_account_code "
//					+ "inner join company_master cm on cm.company_code = rph.company_code "
//					+ "left join mda_hdr mda on  month = mda.month and year = mda.year "
//					+ "and  mda.company_code=rph.company_code where rpd.sl_no = 1  ";
//					
//			String sDynamicQuery2 =	
//					"select distinct v.vendor_name as supplierName,rpd.sub_account_code as supplierCode,rph.company_code as companyCode,cm.company_name as companyName, "
//					+ "date_part('year', voucher_dt) as year,case when (select count(*) from month_wise_msa where supplierCode = ? and year =date_part('year', voucher_dt) and  status <> 'A' and companycode=? )=0 then 'A' else 'P' end as status "
//					+ "from remittance_rpt_hdr rph "
//					+ "left join remittance_rpt_dtl rpd on rpd.voucher_no = rph.voucher_no "
//					+ "inner join VENDOR_MASTER v on v.ACCT_HEAD_CODE = rpd.sub_account_code "
//					+ "inner join company_master cm on cm.company_code = rph.company_code "
//					+ "left join mda_hdr mda on  month = mda.month and year = mda.year "
//					+ "and  mda.company_code=rph.company_code where rpd.sl_no = 1 ";
//					
//
//			String sDynamicQuery3 = MDAAccountingUtil.GET_MDA_LIST_AGENT_YEAR;
//
//			// }
//			companyList = jdbcTemplate.query(MDAAccountingUtil.getCompanys, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
//					MDAAccountingBean.class));
//
//			String companyCode = userDetails.getCompanyCode();
//
//			String companyCodes = null;
//
//			for (MDAAccountingBean bean : companyList) {
//
//				if (companyCodes == null) {
//
//					companyCodes = "'" + companycode + "'";
//				} else {
//
//					companyCodes = companyCodes + "," + "'" + companycode + "'";
//				}
//			}
//
//			if (userDetails.isAgent()) {
//				sDynamicQuery += sDynamicQuery1 +  " and rpd.sub_account_code  ='" + agentCode + "' and  rph.company_code = '"+ companycode + "' UNION " + sDynamicQuery2 + " and rpd.sub_account_code  ='" + agentCode + "' and  rph.company_code = '"+ companycode + "' UNION " + sDynamicQuery3 + " and dah.SUPPLIER_CODE in ( select acct_head_code from vendor_agent_mapping WHERE  " + " acct_head_code='" + agentCode + "')";
//			} else {
//				sDynamicQuery += sDynamicQuery1 +  " and rpd.sub_account_code  ='" + agentCode + "' and  rph.company_code = '"+ companycode + "' UNION " + sDynamicQuery2 + " and rpd.sub_account_code  ='" + agentCode + "' and  rph.company_code = '"+ companycode + "' UNION " + sDynamicQuery3 + " and dah.SUPPLIER_CODE ='" + agentCode + "'";
//
//			}
//
//			if (userDetails.getUserId().equalsIgnoreCase("M001")) {
//
//				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and dah.company_code in ('" + companycode + "') order by year", new Object[]{agentCode,companycode,agentCode,companycode,agentCode,companycode}, new BeanPropertyRowMapper<>(MDAAccountingBean.class));
//
//			} else {
//
//				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and dah.company_code in ('" + companycode + "') order by year ", new Object[]{agentCode,companycode,agentCode,companycode,agentCode,companycode}, new BeanPropertyRowMapper<>(
//						MDAAccountingBean.class));
//
//			}
//			
//			System.out.println("MSA year test "+sDynamicQuery + " and dah.company_code in ('" + companycode + "') order by year");
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return lSupplierYearList;
//	}
	
	@Override
	public List<MDAAccountingBean> getSupplierYear(String agentCode, String companycode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<MDAAccountingBean> companyList = new ArrayList<>();

		List<MDAAccountingBean> lSupplierYearList = new ArrayList<>();
		try {

			String sDynamicQuery = "";
			
			String sDynamicQuery3 = "";
					
if(agentCode.equalsIgnoreCase("VMBK0004")){
	sDynamicQuery3 = MDAAccountingUtil.GET_MDA_LIST_AGENT_YEAR_MUMBAI;
}else{
	sDynamicQuery3 = MDAAccountingUtil.GET_MDA_LIST_AGENT_YEAR;
}
			

			// }
			companyList = jdbcTemplate.query(MDAAccountingUtil.getCompanys, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
					MDAAccountingBean.class));

			


			if (userDetails.isAgent()) {
				sDynamicQuery +=   sDynamicQuery3 + " and vms.acct_head_code in ( select acct_head_code from vendor_agent_mapping WHERE  " + " acct_head_code='" + agentCode + "')";
			} else {
				sDynamicQuery +=   sDynamicQuery3 + " and vms.acct_head_code ='" + agentCode + "'";

			}

			if (userDetails.getUserId().equalsIgnoreCase("M001")) {

				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and cm.company_code in ('" + companycode + "') order by year", new Object[]{companycode,agentCode,agentCode,companycode,agentCode,agentCode}, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			} else {

				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and cm.company_code in ('" + companycode + "') order by year ", new Object[]{companycode,agentCode,agentCode,companycode,agentCode,agentCode}, new BeanPropertyRowMapper<>(
						MDAAccountingBean.class));

			}
			
			System.out.println("MSA year test "+sDynamicQuery + " and cm.company_code in ('" + companycode + "') order by year");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSupplierYearList;
	}

	@Override
	public List<MDAAccountingBean> getSupplierMonth(String agentCode, String companycode, String year) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<MDAAccountingBean> companyList = new ArrayList<>();

		List<MDAAccountingBean> lSupplierYearList = new ArrayList<>();
		try {

			String sDynamicQuery = "";
			String sJoinDynamicQuery = "";

			// if(!userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			// sDynamicQuery=MDAAccountingUtil.GET_MDA_LIST;
			//
			// }
			// else{

			
			// COMMENTED BY SUGAND IF GET_MDA_LIST2 NOT WORKS THEN NEED TO RE OPEN THIS
			//sDynamicQuery = MDAAccountingUtil.GET_MDA_LIST1;
			
			

			// }
			companyList = jdbcTemplate.query(MDAAccountingUtil.getCompanys, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
					MDAAccountingBean.class));

			String companyCode = userDetails.getCompanyCode();

			String companyCodes = null;
			String companyCodesArr = null;

			for (MDAAccountingBean bean : companyList) {

				if (companyCodes == null) {

					companyCodes = "'" + companycode + "'";
					
					companyCodesArr = "'" + companycode + "'";
				} else {

					companyCodes = companyCodes + "," + "'" + companycode + "'";
					
					companyCodesArr = "'" + companyCodes + "," + companycode + "'";
				}
			}
			
			companyCodesArr = companyCodesArr.replace("'", "");
			
			companyCodesArr = "'"+companyCodesArr+"'";
			
			
			// QUERY AND LOGIC ADDED BY SUGAND TO COLLECT MONTH DYNAMICALLY BASED ON SAILING DATE
			if(agentCode.equalsIgnoreCase("VMBK0004")){
				sDynamicQuery = MDAAccountingUtil.GET_MDA_LIST_MUMBAI(agentCode,companyCodesArr,agentCode);
			}else{
				sDynamicQuery = MDAAccountingUtil.GET_MDA_LIST2(agentCode,companyCodesArr,agentCode);
			}
			
			
			
			System.out.println("Month wise query " + sDynamicQuery);
						
			// END			

			if (userDetails.isAgent()) {
				sDynamicQuery += " WHERE suppliercode IS NOT NULL and supplierCode in ( select acct_head_code from vendor_agent_mapping WHERE  " + " acct_head_code='" + agentCode + "' )  and year ='" + year +"'";
			} else {
				sDynamicQuery += " WHERE suppliercode IS NOT NULL and supplierCode ='" + agentCode + "' and year ='" + year + "'";

			}
			
			

			if (userDetails.getUserId().equalsIgnoreCase("M001")) {

				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ") order by year", new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			} else {

				lSupplierYearList = jdbcTemplate.query(sDynamicQuery + " and companycode in (" + companyCodes + ")  order by month desc",
						new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			}
			auditLogDao.auditLogForInsertList(new Object(), "F3737", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSupplierYearList;
	}

	public String generateCreditNoteNumberNew(String sLocnName, String recDate) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String sCurrentYear = receiptDateyear.substring(2);
			if (sLocnName.equalsIgnoreCase("SI")) {
				sCNYear = "SPCN" + sCurrentYear + "%";
				sCNLocn = "SPCN";
				sCNStartingNo = "SPCN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else if (sLocnName.equalsIgnoreCase("MA")) {
				sCNYear = "MPCN" + sCurrentYear + "%";
				sCNLocn = "MPCN";
				sCNStartingNo = "MPCN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else if (sLocnName.equalsIgnoreCase("CH")) {
				sCNYear = "CPCN" + sCurrentYear + "%";
				sCNLocn = "CPCN";
				sCNStartingNo = "CPCN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				sCNYear = "GPCN" + sCurrentYear + "%";
				sCNLocn = "GPCN";
				sCNStartingNo = "GPCN" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}
//			if (!sLocnName.equalsIgnoreCase("DU")) {
//				// sCurrentYear = sCurrentYear.substring(2);
//				// sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
//				// sCNLocn = "PCN" + sLocnName + sCurrentYear;
//
//				sCNYear = "GPCN" + sCurrentYear + "%";
//				sCNLocn = "GPCN";
//				sCNStartingNo = "GPCN" + sCurrentYear + "00001";
//
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO, new Object[] { sCNStartingNo, sCNLocn,
//						sCNYear });
//				for (Map row : rows) {
//					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
//				}
//			} else {
//				// sCurrentYear = sCurrentYear.substring(2);
//				sCNYear = "GPCN" + sCurrentYear + "%";
//				sCNLocn = "GPCN";
//				sCNStartingNo = "GPCN" + sCurrentYear + "00001";
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI, new Object[] { sCNStartingNo, sCNLocn,
//						sCNYear });
//				for (Map row : rows) {
//					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
//				}
//			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}
	
	
	
	@Override
	public boolean updateClosingBalance(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		try {
			String sMdaNo = objMDAAccountingBean.getMdaNo();
			if (sMdaNo != null && sMdaNo != "") {

				if(objMDAAccountingBean.getClosingTcAmount() != null && Math.abs(objMDAAccountingBean.getClosingTcAmount()) > 0  && 
						objMDAAccountingBean.getClosingBcAmount() != null &&  Math.abs(objMDAAccountingBean.getClosingBcAmount()) > 0){
					
					jdbcTemplate.update(MDAAccountingUtil.UPDATE_CLOSING_BALANCE, new Object[] { objMDAAccountingBean.getClosingTcAmount(),objMDAAccountingBean.getClosingBcAmount(), objMDAAccountingBean.getMdaNo() });
				}
				
				isSuccess = true;
			} else {
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	private void correctClosingAmount(String mdaNo) {
		
		try {
		
			boolean hasDifference = jdbcTemplate.queryForObject(MDAAccountingUtil.HAS_DIFFERENCE, new Object[] { mdaNo, mdaNo }, Boolean.class);
			
			if(hasDifference) {
				
				double correctBcAmount = jdbcTemplate.queryForObject(MDAAccountingUtil.CALCULATE_BC_AMOUNT, new Object[] { mdaNo }, Double.class);
				double correctTcAmount = jdbcTemplate.queryForObject(MDAAccountingUtil.CALCULATE_TC_AMOUNT, new Object[] { mdaNo }, Double.class);
				
				jdbcTemplate.update(MDAAccountingUtil.UPDATE_CLOSING_BALANCE_AFTER_SUBMIT, new Object[] { correctTcAmount, correctBcAmount, mdaNo });
			}
		
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

//New ExcelExport

	@Override
	public boolean exportExcelnew(String agentCode, int month, int year, String exportFilesPath, String companyCode) {

		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		objMDAAccountingBean = getMDADetails(agentCode, month, year, companyCode);

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER );
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.WHITE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_RIGHT);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style1.setWrapText(true);*/

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style16 = workbook.createCellStyle();
			my_style16.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style16.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style16.setAlignment(my_style.ALIGN_RIGHT);
			my_style16.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style16.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style16.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style16.setWrapText(true);*/

			Font font16 = workbook.createFont();
			font16.setFontHeight((short) 200);
			font16.setFontName("Arial");
			font16.setColor(HSSFColor.BLACK.index);
			font16.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font16.setFontHeightInPoints((short) 10);
			my_style16.setFont(font16);
			
			HSSFCellStyle my_style25 = workbook.createCellStyle();
			my_style25.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style25.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style25.setAlignment(my_style.ALIGN_LEFT);
			my_style25.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style25.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style25.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style25.setWrapText(true);*/

			Font font25 = workbook.createFont();
			font25.setFontHeight((short) 200);
			font25.setFontName("Arial");
			font25.setColor(HSSFColor.BLACK.index);
			font25.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font25.setFontHeightInPoints((short) 10);
			my_style25.setFont(font25);
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(my_style.ALIGN_LEFT);
			my_style4.setFillForegroundColor(HSSFColor.ROSE.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style4.setWrapText(true);*/
			
			
			
			Font font2 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style5.setAlignment(my_style.ALIGN_CENTER);
			my_style5.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style5.setWrapText(true);*/
			
			Font font3 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style5.setFont(font1);
			HSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style5.setWrapText(true);*/
			
			
			Font font4 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style6.setFont(font1);
			
			HSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style9.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			/*my_style9.setWrapText(true);*/
			
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font5 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style9.setFont(font1);

			HSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style13.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style13.setWrapText(true);*/
			
			Font font13 = workbook.createFont();
			font13.setFontHeight((short) 200);
			font13.setFontName("Arial");
			font13.setColor(HSSFColor.BLACK.index);
			font13.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font13.setFontHeightInPoints((short) 12);
		/*	my_style13.setFont(font13);*/
			
			
			HSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style10.setWrapText(true);*/
			
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 12);
			my_style10.setFont(font7);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			/*my_style2.setWrapText(true);*/

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style3.setWrapText(true);*/
			
			HSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style7.setFillForegroundColor(HSSFColor.AQUA.index);
			/*my_style7.setWrapText(true);*/

			my_style7.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 11);
			/*my_style7.setFont(font6);*/
			
			HSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style8.setWrapText(true);*/
			
			HSSFCellStyle my_style11 = workbook.createCellStyle();

			my_style11.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_LEFT);
			my_style11.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
			//my_style11.setColumnWidth(1000);
             Font font11 = workbook.createFont();
			font11.setFontHeight((short) 400);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 14);
			my_style11.setFont(font11);
			/*my_style11.setWrapText(true);*/
			
			
			HSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style12.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style12.setFillForegroundColor(HSSFColor.AQUA.index);
			my_style12.setWrapText(true);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font12 = workbook.createFont();
			font12.setFontHeight((short) 200);
			font12.setFontName("Arial");
			font12.setColor(HSSFColor.BLACK.index);
			font12.setBoldweight(Font.BOLDWEIGHT_BOLD);

			font12.setFontHeightInPoints((short) 12);
			my_style12.setFont(font12);
			/*my_style12.setWrapText(true);*/

			
			HSSFWorkbook workbook1 = new HSSFWorkbook();
			HSSFCellStyle my_style14 = workbook.createCellStyle();
			my_style14.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style14.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style14.setAlignment(my_style14.ALIGN_CENTER);
			my_style14.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
			
			Font font14 = workbook.createFont();
			font14.setFontHeight((short) 200);
			font14.setFontName("Arial");
			font14.setColor(HSSFColor.WHITE.index);
			font14.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font14.setFontHeightInPoints((short) 15);
			my_style14.setFont(font14);
			/*my_style14.setWrapText(true);*/

			HSSFCellStyle my_style15 = workbook.createCellStyle();
			/*HSSFColor grey = new HSSFColor(new java.awt.Color(220,220,220));*/
			
			my_style15.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style15.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style15.setAlignment(my_style.ALIGN_CENTER);
			my_style15.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style15.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font15 = workbook.createFont();
			font15.setFontHeight((short) 200);
			font15.setFontName("Arial");
			font15.setColor(HSSFColor.BLACK.index);
			font15.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font15.setFontHeightInPoints((short) 11);
			my_style15.setFont(font15);
			/*my_style15.setWrapText(true);*/

			DecimalFormat df = new DecimalFormat("#,###,##0.00");


			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("MDA");
			/*PrintSetup ps = excelSheet.getPrintSetup();
			ps.setLandscape(true);
			//ps.setPaperSize(HSSFPrintSetup.A5_PAPERSIZE);
			excelSheet.setFitToPage(true);
			excelSheet.setAutobreaks(false);
			ps.setFitWidth( (short) 1);
			ps.setFitHeight( (short) 0);*/
			
			excelSheet.setHorizontallyCenter(true);
			excelSheet.setAutobreaks(true);

	            HSSFPrintSetup printSetup = excelSheet.getPrintSetup();
	            printSetup.setFitWidth((short) 1);
	            printSetup.setFitHeight((short) 0);
	            printSetup.setLandscape(true);

			// set main header
			setExcelMainHeader(excelSheet, my_style14);

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objMDAAccountingBean, my_style1, my_style2, my_style3,my_style4,my_style5,
					my_style6,my_style7,my_style8,my_style9,my_style10, my_style11,my_style12,my_style13,my_style14,my_style15,my_style16,my_style25);

			for (int i = 0; i < 7; i++) {
				
				//excelSheet.setColumnWidth(i, 27 * 600);

				if(i==2){
					excelSheet.setColumnWidth(i, 27 * 800);
				}else{
				excelSheet.autoSizeColumn(i);
				
				}
			}

			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath,objMDAAccountingBean);

       for (int i = 0; i < 1000; i++) {
                    excelSheet.autoSizeColumn(i);
       }  
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 800);
		/*Row row1 = excelSheet.createRow((short) 1);*/
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 4));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("MDA");
		cell.setCellStyle(my_style);
		Cell cell1 = row.createCell((short) 1);
		cell1.setCellStyle(my_style);
		Cell cell2 = row.createCell((short) 2);
		cell2.setCellStyle(my_style);
		Cell cell3 = row.createCell((short) 3);
		cell3.setCellStyle(my_style);
		Cell cell4 = row.createCell((short) 4);
		cell4.setCellStyle(my_style);
		
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style5, int count) {
		try {

			/*Row row = excelSheet.createRow((short) count);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Description");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style5);
			cell2.setCellValue("TC Amount");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style5);
			cell3.setCellValue("BC Amount");*/

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, MDAAccountingBean objMDAAccountingBean,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4,
			HSSFCellStyle my_style5,HSSFCellStyle my_style6,HSSFCellStyle my_style7,HSSFCellStyle my_style8,
			HSSFCellStyle my_style9,HSSFCellStyle my_style10,HSSFCellStyle my_style11,HSSFCellStyle my_style12,HSSFCellStyle my_style13,HSSFCellStyle my_style14,HSSFCellStyle my_style15,HSSFCellStyle my_style16,HSSFCellStyle my_style25) {
		try {

			int count = 1;
		/*	Row row = excelSheet.createRow((short) count++);
			row.setHeight((short) 600);*/
			Row row1 = excelSheet.createRow((short) count++);

			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style11);
			

			Cell cell2 = row1.createCell(1);
			cell2.setCellStyle(my_style11);
			//cell2.setCellValue("Month :   " + objMDAAccountingBean.getMonthOfYear());
			
			Cell cell3 = row1.createCell(2);
			cell3.setCellStyle(my_style11);
			cell3.setCellValue("Agent Name :  " + objMDAAccountingBean.getSupplierName());
			
			Cell cell4 = row1.createCell(3);
			cell4.setCellStyle(my_style11);
			cell4.setCellValue("Month :   " + objMDAAccountingBean.getMonthOfYear());
			
			Cell cell5 = row1.createCell(4);
			cell5.setCellStyle(my_style11);
			
			String cmpy = "";
			if(objMDAAccountingBean.getCompanyCode().equalsIgnoreCase("C0001")){
				cmpy = "MARSALINER-FDR";
			}else if(objMDAAccountingBean.getCompanyCode().equalsIgnoreCase("C0028")){
				cmpy = "MARSALINER-SIN";
			}
			cell5.setCellValue("Company :   " + cmpy);
			
			
			
			Row row2 = excelSheet.createRow((short) count++);
			
			Cell cell11 = row2.createCell(0);
			cell11.setCellStyle(my_style15);
			cell11.setCellValue("Ref. No");

			Cell cell12 = row2.createCell(1);
			cell12.setCellStyle(my_style15);
			cell12.setCellValue("Transaction No");

			Cell cell13 = row2.createCell(2);
			cell13.setCellStyle(my_style15);
			cell13.setCellValue("Description");
			
			Cell cell14 = row2.createCell(3);
			cell14.setCellStyle(my_style15);
			cell14.setCellValue("TC Amount");
			
			Cell cell15 = row2.createCell(4);
			cell15.setCellStyle(my_style15);
			cell15.setCellValue("BC Amount");
			/*
			Row row3 = excelSheet.createRow((short) count++);
			

			Cell cell4 = row3.createCell(0);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");

			Cell cell5 = row3.createCell(1);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue("");

			Cell cell6 = row3.createCell(2);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue("");*/
			Row rowOB = excelSheet.createRow((short) count++);
			Cell cellOB1 = rowOB.createCell(0);
			cellOB1.setCellStyle(my_style12);
			cellOB1.setCellValue("");

			Cell cellOB2 = rowOB.createCell(1);
			cellOB2.setCellStyle(my_style7);
			cellOB2.setCellValue("");

			Cell cellOB3 = rowOB.createCell(2);
			cellOB3.setCellStyle(my_style7);
			cellOB3.setCellValue("Opening Balance");

			Cell cellOB4= rowOB.createCell(3);
			cellOB4.setCellStyle(my_style7);
			cellOB4.setCellValue("");

			Cell cellOB5 = rowOB.createCell(4);
			cellOB5.setCellStyle(my_style7);
			cellOB5.setCellValue("");
			
			//setExcelHeader(excelSheet, my_style5, count++);

			// set DA rows
			

			Row rowOPR = excelSheet.createRow((short) count++);
			
			Cell cellOPR1 = rowOPR.createCell(0);
			cellOPR1.setCellStyle(my_style10);
			cellOPR1.setCellValue("");
			
			Cell cellOPR2 = rowOPR.createCell(1);
			cellOPR2.setCellStyle(my_style10);
			cellOPR2.setCellValue("");

			Cell cellOPR3 = rowOPR.createCell(2);
			cellOPR3.setCellStyle(my_style13);
			cellOPR3.setCellValue(objMDAAccountingBean.getDescription());
			cellOPR3.setCellStyle(my_style13);
			if (objMDAAccountingBean.getMonth() == 5 && objMDAAccountingBean.getYear() == 2018) {
				cellOPR3.setCellStyle(my_style13);
				objMDAAccountingBean.setRemittancesOpenBal(objMDAAccountingBean.getTcAmountOpenBal());
				objMDAAccountingBean.setRemittancesOpenBalbc(objMDAAccountingBean.getBcAmountOpenBal());

			}else if (objMDAAccountingBean.getMonth() == 6 && objMDAAccountingBean.getYear() == 2018 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VMBK0002") ) {
				cellOPR3.setCellStyle(my_style13);
				
				objMDAAccountingBean.setRemittancesOpenBalbc(8900);
				objMDAAccountingBean.setRemittancesOpenBal(600800);

			}else if(objMDAAccountingBean.getMonth() == 6 && objMDAAccountingBean.getYear() == 2018 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VSIM0001")){
				cellOPR3.setCellStyle(my_style13);
				objMDAAccountingBean.setRemittancesOpenBal(objMDAAccountingBean.getTcAmountOpenBal());
				objMDAAccountingBean.setRemittancesOpenBalbc(objMDAAccountingBean.getBcAmountOpenBal());

			}
			else if(objMDAAccountingBean.getMonth() == 11 && objMDAAccountingBean.getYear() == 2018 &&objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VALM0002")){
				cellOPR3.setCellStyle(my_style13);
				objMDAAccountingBean.setRemittancesOpenBal(339485.99);
				objMDAAccountingBean.setRemittancesOpenBalbc(92502.95);

			}else if (objMDAAccountingBean.getMonth() == 12 && objMDAAccountingBean.getYear() ==2019 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VSIM0006")) {
				cellOPR3.setCellStyle(my_style13);
				objMDAAccountingBean.setRemittancesOpenBal(-1181524823.51);
				
			}else if (objMDAAccountingBean.getMonth() == 12 && objMDAAccountingBean.getYear() ==2019 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VGLO0006")) {
				cellOPR3.setCellStyle(my_style13);
				objMDAAccountingBean.setRemittancesOpenBal(-1597776.27);
			}
			
			Cell cellOPR32 = rowOPR.createCell(2);
			cellOPR32.setCellStyle(my_style13);
			if (objMDAAccountingBean.getRemittancesOpenBal() > 0 && objMDAAccountingBean.getRemittancesOpenBalbc() > 0)
			{
				cellOPR32.setCellValue("Due to Agent");

			}
			else if (objMDAAccountingBean.getRemittancesOpenBal() < 0 && objMDAAccountingBean.getRemittancesOpenBalbc() < 0)
			{
				cellOPR32.setCellValue("Due to Marsa Ocean");
			}
			else
			{
				cellOPR32.setCellValue(objMDAAccountingBean.getDescription());		
			}
			
			Cell cellOPR4 = rowOPR.createCell(3);
			cellOPR4.setCellStyle(my_style10);
			cellOPR4.setCellValue(objMDAAccountingBean.getRemittancesOpenBal());

			Cell cellOPR5 = rowOPR.createCell(4);
			cellOPR5.setCellStyle(my_style10);
			cellOPR5.setCellValue(objMDAAccountingBean.getRemittancesOpenBalbc());
			
			/*my_style10.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));*/

			Row rowDA = excelSheet.createRow((short) count++);
			Cell cellDA1 = rowDA.createCell(0);
			cellDA1.setCellStyle(my_style15);
			cellDA1.setCellValue("DA's");
			
			Cell cellDA2 = rowDA.createCell(1);
			cellDA2.setCellStyle(my_style7);
			cellDA2.setCellValue("");
			
			Cell cellDA3 = rowDA.createCell(2);
			cellDA3.setCellStyle(my_style7);
			cellDA3.setCellValue("DA Accounting");

			Cell cellDA4 = rowDA.createCell(3);
			cellDA4.setCellStyle(my_style7);
			cellDA4.setCellValue("");

			Cell cellDA5 = rowDA.createCell(4);
			cellDA5.setCellStyle(my_style7);
			cellDA5.setCellValue("");

			//setExcelHeader(excelSheet, my_style5, count++);

			// set DA rows
			double totalda = 0.0;
			double totaldabc = 0.0;

			List<MDAAccountingDtlBean> alDAAccountList = objMDAAccountingBean.getlDAAccountingList();
			if(alDAAccountList!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alDAAccountList) {
				
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				Row rowDAR = excelSheet.createRow((short) count++);
				
				Cell cellDAR1 = rowDAR.createCell(0);
				cellDAR1.setCellStyle(my_style2);
				cellDAR1.setCellValue(objMDAAccountingDtlBean.getDacode());
				
				Cell cellDAR2 = rowDAR.createCell(1);
				cellDAR2.setCellStyle(my_style2);
				cellDAR2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

				Cell cellDAR3 = rowDAR.createCell(2);
				cellDAR3.setCellStyle(my_style2);
				cellDAR3.setCellValue(objMDAAccountingDtlBean.getDescription());

				Cell cellDAR4 = rowDAR.createCell(3);
				cellDAR4.setCellStyle(my_style8);
				cellDAR4.setCellValue(objMDAAccountingDtlBean.getTcAmount());
				totalda = objMDAAccountingDtlBean.getTcAmount() + totalda;
				
				Cell cellDAR5 = rowDAR.createCell(4);
				cellDAR5.setCellStyle(my_style8);
				cellDAR5.setCellValue(objMDAAccountingDtlBean.getBcAmount());
				totaldabc = objMDAAccountingDtlBean.getBcAmount() + totaldabc;

			}
			
			}
			// Row added for Sub Total DA
			Row rowDAST = excelSheet.createRow((short) count++);
			Cell cellDAST1 = rowDAST.createCell(0);
			cellDAST1.setCellStyle(my_style16);
			cellDAST1.setCellValue("");
			
			Cell cellDAST2 = rowDAST.createCell(1);
			cellDAST2.setCellStyle(my_style16);
			cellDAST2.setCellValue("");
			
			Cell cellDAST3 = rowDAST.createCell(2);
			cellDAST3.setCellStyle(my_style16);
			cellDAST3.setCellValue("Sub Total");

			Cell cellDAST4 = rowDAST.createCell(3);
			cellDAST4.setCellStyle(my_style16);
			cellDAST4.setCellValue(totalda);

			Cell cellDAST5 = rowDAST.createCell(4);
			cellDAST5.setCellStyle(my_style16);
			cellDAST5.setCellValue(totaldabc);
			/*Row row4 = excelSheet.createRow((short) count++);
			Cell cellDUST1 = row4.createCell(0);
			cellDUST1.setCellStyle(my_style2);
			cellDUST1.setCellValue("");

			Cell cellDUST2 = row4.createCell(1);
			cellDUST2.setCellStyle(my_style2);
			cellDUST2.setCellValue("");

			Cell cellDUST3 = row4.createCell(2);
			cellDUST3.setCellStyle(my_style2);
			cellDUST3.setCellValue("");*/
			
			
			// ADDED BY SUGAND - PDA
			
			Row rowPDA = excelSheet.createRow((short) count++);
			
			Cell cellPDA1 = rowPDA.createCell(0);
			cellPDA1.setCellStyle(my_style15);
			cellPDA1.setCellValue("DA's");
			
			Cell cellPDA2 = rowPDA.createCell(1);
			cellPDA2.setCellStyle(my_style7);
			cellPDA2.setCellValue("");
			
			Cell cellPDA3 = rowPDA.createCell(2);
			cellPDA3.setCellStyle(my_style7);
			cellPDA3.setCellValue("Postponed DA");

			Cell cellPDA4 = rowPDA.createCell(3);
			cellPDA4.setCellStyle(my_style7);
			cellPDA4.setCellValue("");

			Cell cellPDA5 = rowPDA.createCell(4);
			cellPDA5.setCellStyle(my_style7);
			cellPDA5.setCellValue("");

			//setExcelHeader(excelSheet, my_style5, count++);

			// set DA rows
			double totalpda = 0.0;
			double totalpdabc = 0.0;

			List<MDAAccountingDtlBean> PostPonedList = objMDAAccountingBean.getlPDAAccountingList();
			if(PostPonedList!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : PostPonedList) {
				
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));



				
				Row rowPDAR = excelSheet.createRow((short) count++);

				Cell cellPDAR1 = rowPDAR.createCell(0);
				cellPDAR1.setCellStyle(my_style2);
				cellPDAR1.setCellValue(objMDAAccountingDtlBean.getDacode());
				
				Cell cellPDAR2 = rowPDAR.createCell(1);
				cellPDAR2.setCellStyle(my_style2);
				cellPDAR2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());
				
				Cell cellPDAR3 = rowPDAR.createCell(2);
				cellPDAR3.setCellStyle(my_style2);
				cellPDAR3.setCellValue(objMDAAccountingDtlBean.getDescription());

				Cell cellPDAR4 = rowPDAR.createCell(3);
				cellPDAR4.setCellStyle(my_style8);
				cellPDAR4.setCellValue(objMDAAccountingDtlBean.getTcAmount());
				totalpda = objMDAAccountingDtlBean.getTcAmount() + totalpda;
				
				Cell cellPDAR5 = rowPDAR.createCell(4);
				cellPDAR5.setCellStyle(my_style8);
				cellPDAR5.setCellValue(objMDAAccountingDtlBean.getBcAmount());
				totalpdabc = objMDAAccountingDtlBean.getBcAmount() + totalpdabc;

			}
			
			}
			// Row added for Sub Total DA
			Row rowPDAST = excelSheet.createRow((short) count++);
			
			Cell cellPDAST1 = rowPDAST.createCell(0);
			cellPDAST1.setCellStyle(my_style16);
			cellPDAST1.setCellValue("");
			
			Cell cellPDAST2 = rowPDAST.createCell(1);
			cellPDAST2.setCellStyle(my_style16);
			cellPDAST2.setCellValue("");
			
			Cell cellPDAST3 = rowPDAST.createCell(2);
			cellPDAST3.setCellStyle(my_style16);
			cellPDAST3.setCellValue("Sub Total");

			Cell cellPDAST4 = rowPDAST.createCell(3);
			cellPDAST4.setCellStyle(my_style16);
			cellPDAST4.setCellValue(totalpda);

			Cell cellPDAST5 = rowPDAST.createCell(4);
			cellPDAST5.setCellStyle(my_style16);
			cellPDAST5.setCellValue(totalpdabc);
			
			// END PDA
			
			
			// ADDED BY SUGAND - 
			
			Row rowRDA = excelSheet.createRow((short) count++);
			Cell cellRDA1 = rowRDA.createCell(0);
			cellRDA1.setCellStyle(my_style15);
			cellRDA1.setCellValue("DA's");
			
			Cell cellRDA2 = rowRDA.createCell(1);
			cellRDA2.setCellStyle(my_style7);
			cellRDA2.setCellValue("");
			
			Cell cellRDA3 = rowRDA.createCell(2);
			cellRDA3.setCellStyle(my_style7);
			cellRDA3.setCellValue("Rejected DA Accounting");

			Cell cellRDA4 = rowRDA.createCell(3);
			cellRDA4.setCellStyle(my_style7);
			cellRDA4.setCellValue("");

			Cell cellRDA5 = rowRDA.createCell(4);
			cellRDA5.setCellStyle(my_style7);
			cellRDA5.setCellValue("");


			// set RDA rows
			double totalrda = 0.0;
			double totalrdabc = 0.0;

			List<MDAAccountingDtlBean> alRDAAccountList = objMDAAccountingBean.getlRDAAccountingList();
			if(alRDAAccountList!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alRDAAccountList) {
				
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));



				
				Row rowDAR = excelSheet.createRow((short) count++);
				
				Cell cellDAR1 = rowDAR.createCell(0);
				cellDAR1.setCellStyle(my_style2);
				cellDAR1.setCellValue(objMDAAccountingDtlBean.getDacode());
				
				Cell cellDAR2 = rowDAR.createCell(1);
				cellDAR2.setCellStyle(my_style2);
				cellDAR2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

				Cell cellDAR3 = rowDAR.createCell(2);
				cellDAR3.setCellStyle(my_style2);
				cellDAR3.setCellValue(objMDAAccountingDtlBean.getDescription());

				Cell cellDAR4 = rowDAR.createCell(3);
				cellDAR4.setCellStyle(my_style8);
				cellDAR4.setCellValue(objMDAAccountingDtlBean.getTcAmount());
				totalrda = objMDAAccountingDtlBean.getTcAmount() + totalrda;
				
				Cell cellDAR5 = rowDAR.createCell(4);
				cellDAR5.setCellStyle(my_style8);
				cellDAR5.setCellValue(objMDAAccountingDtlBean.getBcAmount());
				totalrdabc = objMDAAccountingDtlBean.getBcAmount() + totalrdabc;

			}
			
			}
			// Row added for Sub Total RDA
			Row rowRDAST = excelSheet.createRow((short) count++);
			Cell cellRDAST1 = rowRDAST.createCell(0);
			cellRDAST1.setCellStyle(my_style16);
			cellRDAST1.setCellValue("");
			
			Cell cellRDAST2 = rowRDAST.createCell(1);
			cellRDAST2.setCellStyle(my_style16);
			cellRDAST2.setCellValue("");
			
			Cell cellRDAST3 = rowRDAST.createCell(2);
			cellRDAST3.setCellStyle(my_style16);
			cellRDAST3.setCellValue("Sub Total");

			Cell cellRDAST4 = rowRDAST.createCell(3);
			cellRDAST4.setCellStyle(my_style16);
			cellRDAST4.setCellValue(totalrda);

			Cell cellRDAST5 = rowRDAST.createCell(4);
			cellRDAST5.setCellStyle(my_style16);
			cellRDAST5.setCellValue(totalrdabc);
			
			// END
			
			
			Row rowOC = excelSheet.createRow((short) count++);
			Cell cellOC1 = rowOC.createCell(0);
			cellOC1.setCellStyle(my_style15);
			cellOC1.setCellValue("OC's - PIN");
			
			Cell cellOC2 = rowOC.createCell(1);
			cellOC2.setCellStyle(my_style7);
			cellOC2.setCellValue("");
			
			Cell cellOC3 = rowOC.createCell(2);
			cellOC3.setCellStyle(my_style7);
			cellOC3.setCellValue("Other Cost");

			Cell cellOC4 = rowOC.createCell(3);
			cellOC4.setCellStyle(my_style7);

			Cell cellOC5 = rowOC.createCell(4);
			cellOC5.setCellStyle(my_style7);

			//setExcelHeader(excelSheet, my_style5, count++);

			// set OC rows
			List<MDAAccountingDtlBean> alOtherCostList = objMDAAccountingBean.getlOtherCostList();
			double totalocr = 0.0;
			double totalocrbc = 0.0;
if(alOtherCostList!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alOtherCostList) {
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				Row rowOCR = excelSheet.createRow((short) count++);
				
				Cell cellOCR1 = rowOCR.createCell(0);
				cellOCR1.setCellStyle(my_style2);
				cellOCR1.setCellValue(objMDAAccountingDtlBean.getAgentNewId());
				
				Cell cellOCR2 = rowOCR.createCell(1);
				cellOCR2.setCellStyle(my_style2);
				cellOCR2.setCellValue(objMDAAccountingDtlBean.getPino());

				Cell cellOCR3 = rowOCR.createCell(2);
				cellOCR3.setCellStyle(my_style2);
				cellOCR3.setCellValue(objMDAAccountingDtlBean.getOtherdescription());

				Cell cellOCR4 = rowOCR.createCell(3);
				cellOCR4.setCellStyle(my_style8);
				cellOCR4.setCellValue(objMDAAccountingDtlBean.getOtherTCAmount());
				totalocr = objMDAAccountingDtlBean.getOtherTCAmount() + totalocr;

				Cell cellOCR5 = rowOCR.createCell(4);
				cellOCR5.setCellStyle(my_style8);
				cellOCR5.setCellValue(objMDAAccountingDtlBean.getOtherBCAmount());
				totalocrbc = objMDAAccountingDtlBean.getOtherBCAmount() + totalocrbc;

			}
}
			// Row added for Sub Total OC
			Row rowOCST = excelSheet.createRow((short) count++);
			
			Cell cellOCST1 = rowOCST.createCell(0);
			cellOCST1.setCellStyle(my_style16);
			cellOCST1.setCellValue("");
			
			Cell cellOCST2 = rowOCST.createCell(1);
			cellOCST2.setCellStyle(my_style16);
			cellOCST2.setCellValue("");
			
			Cell cellOCST3 = rowOCST.createCell(2);
			cellOCST3.setCellStyle(my_style16);
			cellOCST3.setCellValue("Sub Total");

			Cell cellOCST4 = rowOCST.createCell(3);
			cellOCST4.setCellStyle(my_style16);
			cellOCST4.setCellValue(totalocr);

			Cell cellOCST5 = rowOCST.createCell(4);
			cellOCST5.setCellStyle(my_style16);
			cellOCST5.setCellValue(totalocrbc);
			/*Row row5 = excelSheet.createRow((short) count++);
			Cell cellEMP1 = row5.createCell(0);
			cellEMP1.setCellStyle(my_style2);
			cellEMP1.setCellValue("");

			Cell cellEMP2 = row5.createCell(1);
			cellEMP2.setCellStyle(my_style2);
			cellEMP2.setCellValue("");

			Cell cellEMP3 = row5.createCell(2);
			cellEMP3.setCellStyle(my_style2);
			cellEMP3.setCellValue("");*/
			
			//Other Debits
			
			Row rowOD = excelSheet.createRow((short) count++);
			
			Cell cellod1 = rowOD.createCell(0);
			cellod1.setCellStyle(my_style15);
			cellod1.setCellValue("OD's - MAGI");
			
			Cell cellod2 = rowOD.createCell(1);
			cellod2.setCellStyle(my_style7);
			
			Cell cellod3 = rowOD.createCell(2);
			cellod3.setCellStyle(my_style7);
			cellod3.setCellValue("OTHER DEBITS");

			Cell cellod4 = rowOD.createCell(3);
			cellod4.setCellStyle(my_style7);

			Cell cellod5 = rowOD.createCell(4);
			cellod5.setCellStyle(my_style7);

			//setExcelHeader(excelSheet, my_style5, count++);

			// set OD rows
			List<MDAAccountingDtlBean> lOtherdebitlist = objMDAAccountingBean.getlOtherdebitslist();
			double totalodtc = 0.0;
			double totalodbc = 0.0;
if(lOtherdebitlist!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOtherdebitlist) {
				Row rowOd = excelSheet.createRow((short) count++);
				
				Cell cellOD1 = rowOd.createCell(0);
				cellOD1.setCellStyle(my_style2);
				cellOD1.setCellValue(objMDAAccountingDtlBean.getDacode());
				
				Cell cellOD2 = rowOd.createCell(1);
				cellOD2.setCellStyle(my_style2);
				cellOD2.setCellValue(objMDAAccountingDtlBean.getPino());
				
				Cell cellOD3 = rowOd.createCell(2);
				cellOD3.setCellStyle(my_style2);
				cellOD3.setCellValue(objMDAAccountingDtlBean.getOtherdebitsDescrption());

				Cell cellOD4 = rowOd.createCell(3);
				cellOD4.setCellStyle(my_style8);
				cellOD4.setCellValue(objMDAAccountingDtlBean.getOtherdebitsTCAmount());
				totalodtc = objMDAAccountingDtlBean.getOtherdebitsTCAmount() + totalodtc;

				Cell cellOD5 = rowOd.createCell(4);
				cellOD5.setCellStyle(my_style8);
				cellOD5.setCellValue(objMDAAccountingDtlBean.getOtherdebitsBCAmount());
				totalodbc = objMDAAccountingDtlBean.getOtherdebitsBCAmount() + totalodbc;

			}
}
			// Row added for Sub Total OD
			Row rowodst = excelSheet.createRow((short) count++);
			Cell cellodst1 = rowodst.createCell(0);
			cellodst1.setCellStyle(my_style16);
			
			Cell cellodst2 = rowodst.createCell(1);
			cellodst2.setCellStyle(my_style16);
			
			Cell cellodst3 = rowodst.createCell(2);
			cellodst3.setCellStyle(my_style16);
			cellodst3.setCellValue("Sub Total");

			Cell cellodst4 = rowodst.createCell(3);
			cellodst4.setCellStyle(my_style16);
			cellodst4.setCellValue(totalodtc);

			Cell cellodst5 = rowodst.createCell(4);
			cellodst5.setCellStyle(my_style16);
			cellodst5.setCellValue(totalodbc);
			
			// ADDED BY SUNDAR AGENCY MONITORING FEES

			Row rowAMF = excelSheet.createRow((short) count++);
			
			Cell cellAMF1 = rowAMF.createCell(0);
			cellAMF1.setCellStyle(my_style15);
			cellAMF1.setCellValue("AMF's");
			
			Cell cellAMF2 = rowAMF.createCell(1);
			cellAMF2.setCellStyle(my_style7);
			
			Cell cellAMF3 = rowAMF.createCell(2);
			cellAMF3.setCellStyle(my_style7);
			cellAMF3.setCellValue("Agency Monitoring Fees");

			Cell cellAMF4 = rowAMF.createCell(3);
			cellAMF4.setCellStyle(my_style7);
			cellAMF4.setCellValue("");

			Cell cellAMF5 = rowAMF.createCell(4);
			cellAMF5.setCellStyle(my_style7);
			cellAMF5.setCellValue("");

			double totalamf = 0.0;
			double totalamfbc = 0.0;

			List<MDAAccountingDtlBean> lAgencyMonitoringFeeList = objMDAAccountingBean.getlAgencyMonitoringFeeList();

			if (lAgencyMonitoringFeeList != null) {

				for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringFeeList) {

					DecimalFormat df = new DecimalFormat("#,##,##0.00");
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowAMFNew = excelSheet.createRow((short) count++);
					
					Cell cellAMFNew1 = rowAMFNew.createCell(0);
					cellAMFNew1.setCellStyle(my_style2);
					cellAMFNew1.setCellValue("");
					
					Cell cellAMFNew2 = rowAMFNew.createCell(1);
					cellAMFNew2.setCellStyle(my_style2);
					cellAMFNew2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

					Cell cellAMFNew3 = rowAMFNew.createCell(2);
					cellAMFNew3.setCellStyle(my_style2);
					cellAMFNew3.setCellValue(objMDAAccountingDtlBean.getAgencyMonitoringDescription());

					Cell cellAMFNew4 = rowAMFNew.createCell(3);
					cellAMFNew4.setCellStyle(my_style8);
					cellAMFNew4.setCellValue(objMDAAccountingDtlBean.getAgencyMonitoringTCAmount());
					totalamf = objMDAAccountingDtlBean.getAgencyMonitoringTCAmount() + totalamf;

					Cell cellAMFNew5 = rowAMFNew.createCell(4);
					cellAMFNew5.setCellStyle(my_style8);
					cellAMFNew5.setCellValue(objMDAAccountingDtlBean.getAgencyMonitoringBCAmount());
					totalamfbc = objMDAAccountingDtlBean.getAgencyMonitoringBCAmount() + totalamfbc;

				}

			}

			Row rowAMFST = excelSheet.createRow((short) count++);
			
			Cell cellAMFST1 = rowAMFST.createCell(0);
			cellAMFST1.setCellStyle(my_style16);
			
			Cell cellAMFST2 = rowAMFST.createCell(1);
			cellAMFST2.setCellStyle(my_style16);
			
			Cell cellAMFST3 = rowAMFST.createCell(2);
			cellAMFST3.setCellStyle(my_style16);
			cellAMFST3.setCellValue("Sub Total");

			Cell cellAMFST4 = rowAMFST.createCell(3);
			cellAMFST4.setCellStyle(my_style16);
			cellAMFST4.setCellValue(totalamf);

			Cell cellAMFST5 = rowAMFST.createCell(4);
			cellAMFST5.setCellStyle(my_style16);
			cellAMFST5.setCellValue(totalamfbc);

			// END
			
			//RP
			
			Row rowRP = excelSheet.createRow((short) count++);
			
			Cell cellRP1 = rowRP.createCell(0);
			cellRP1.setCellStyle(my_style15);
			cellRP1.setCellValue("RP's");
			
			Cell cellRP2 = rowRP.createCell(1);
			cellRP2.setCellStyle(my_style7);
			
			Cell cellRP3 = rowRP.createCell(2);
			cellRP3.setCellStyle(my_style7);
			cellRP3.setCellValue("Remittance Paid");

			Cell cellRP4 = rowRP.createCell(3);
			cellRP4.setCellStyle(my_style7);

			Cell cellRP5 = rowRP.createCell(4);
			cellRP5.setCellStyle(my_style7);

			//setExcelHeader(excelSheet, my_style5, count++);

			// set RP rows
			List<MDAAccountingDtlBean> alremittancePaid = objMDAAccountingBean.getlRemittancePaidList();
			double totalrp = 0.0;
			double totalrpbc = 0.0;
if(alremittancePaid!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alremittancePaid) {
				Row rowRPR = excelSheet.createRow((short) count++);
				
				Cell cellOCR1 = rowRPR.createCell(0);
				cellOCR1.setCellStyle(my_style2);
				
				Cell cellOCR2 = rowRPR.createCell(1);
				cellOCR2.setCellStyle(my_style2);
				cellOCR2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

				Cell cellOCR3 = rowRPR.createCell(2);
				cellOCR3.setCellStyle(my_style2);
				cellOCR3.setCellValue(objMDAAccountingDtlBean.getRemitPaiddescription());

				Cell cellOCR4 = rowRPR.createCell(3);
				cellOCR4.setCellStyle(my_style8);
				cellOCR4.setCellValue(objMDAAccountingDtlBean.getRemitPaidTCAmount());
				totalrp = objMDAAccountingDtlBean.getRemitPaidTCAmount() + totalrp;

				Cell cellOCR5 = rowRPR.createCell(4);
				cellOCR5.setCellStyle(my_style8);
				cellOCR5.setCellValue(objMDAAccountingDtlBean.getRemitPaidBCAmount());
				totalrpbc = objMDAAccountingDtlBean.getRemitPaidBCAmount() + totalrpbc;

			}
}
			// Row added for Sub Total RP
			Row rowRPST = excelSheet.createRow((short) count++);
			
			Cell cellRPST1 = rowRPST.createCell(0);
			cellRPST1.setCellStyle(my_style16);
			
			Cell cellRPST2 = rowRPST.createCell(1);
			cellRPST2.setCellStyle(my_style16);
			
			Cell cellRPST3 = rowRPST.createCell(2);
			cellRPST3.setCellStyle(my_style16);
			cellRPST3.setCellValue("Sub Total");

			Cell cellRPST4 = rowRPST.createCell(3);
			cellRPST4.setCellStyle(my_style16);
			cellRPST4.setCellValue(totalrp);

			Cell cellRPST5 = rowRPST.createCell(4);
			cellRPST5.setCellStyle(my_style16);
			cellRPST5.setCellValue(totalrpbc);
			/*Row row6 = excelSheet.createRow((short) count++);
			Cell cellEM1 = row6.createCell(0);
			cellEM1.setCellStyle(my_style2);
			cellEM1.setCellValue("");

			Cell cellEM2 = row6.createCell(1);
			cellEM2.setCellStyle(my_style2);
			cellEM2.setCellValue("");

			Cell cellEM3 = row6.createCell(2);
			cellEM3.setCellStyle(my_style2);
			cellEM3.setCellValue("");*/
			Row rowFC = excelSheet.createRow((short) count++);
			
			Cell cellFC1 = rowFC.createCell(0);
			cellFC1.setCellStyle(my_style15);
			cellFC1.setCellValue("FCM's");
			
			Cell cellFC2 = rowFC.createCell(1);
			cellFC2.setCellStyle(my_style7);
			
			Cell cellFC3 = rowFC.createCell(2);
			cellFC3.setCellStyle(my_style7);
			cellFC3.setCellValue("Freight Collection Made");

			Cell cellFC4 = rowFC.createCell(3);
			cellFC4.setCellStyle(my_style7);

			Cell cellFC5 = rowFC.createCell(4);
			cellFC5.setCellStyle(my_style7);

			//setExcelHeader(excelSheet, my_style5, count++);

			// set FC rows
			List<MDAAccountingDtlBean> alFreightCollection = objMDAAccountingBean.getlAgentsCollectionMade();
			double totalfcr = 0.0;
			double totalfcrbc = 0.0;
if(alFreightCollection!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alFreightCollection) {
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				Row rowFCR = excelSheet.createRow((short) count++);
				
				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				
				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getPcn());

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getAgentCollectionDescrption());

				Cell cellFCR4 = rowFCR.createCell(3);
				cellFCR4.setCellStyle(my_style8);
				cellFCR4.setCellValue(objMDAAccountingDtlBean.getAgentTCCollectionAmount());
				totalfcr = objMDAAccountingDtlBean.getAgentTCCollectionAmount() + totalfcr;

				Cell cellFCR5 = rowFCR.createCell(4);
				cellFCR5.setCellStyle(my_style8);
				cellFCR5.setCellValue(objMDAAccountingDtlBean.getAgentBCCollectionAmount());
				totalfcrbc = objMDAAccountingDtlBean.getAgentBCCollectionAmount() + totalfcrbc;

			}
}
			// Row added for Sub Total FCR
			Row rowFCRST = excelSheet.createRow((short) count++);
			
			Cell cellFCRST1 = rowFCRST.createCell(0);
			cellFCRST1.setCellStyle(my_style16);
			
			Cell cellFCRST2 = rowFCRST.createCell(1);
			cellFCRST2.setCellStyle(my_style16);
			
			Cell cellFCRST3 = rowFCRST.createCell(2);
			cellFCRST3.setCellStyle(my_style16);
			cellFCRST3.setCellValue("Sub Total");

			Cell cellFCRST4 = rowFCRST.createCell(3);
			cellFCRST4.setCellStyle(my_style16);
			cellFCRST4.setCellValue(totalfcr);

			Cell cellFCRST5 = rowFCRST.createCell(4);
			cellFCRST5.setCellStyle(my_style16);
			cellFCRST5.setCellValue(totalfcrbc);
			/*Row row7 = excelSheet.createRow((short) count++);
			Cell cellE1 = row7.createCell(0);
			cellE1.setCellStyle(my_style2);
			cellE1.setCellValue("");

			Cell cellE2 = row7.createCell(1);
			cellE2.setCellStyle(my_style2);
			cellE2.setCellValue("");

			Cell cellE3 = row7.createCell(2);
			cellE3.setCellStyle(my_style2);
			cellE3.setCellValue("");*/
			Row rowRR = excelSheet.createRow((short) count++);
			
			Cell cellRR1 = rowRR.createCell(0);
			cellRR1.setCellStyle(my_style15);
			cellRR1.setCellValue("RR's");
			
			Cell cellRR2 = rowRR.createCell(1);
			cellRR2.setCellStyle(my_style7);
			
			Cell cellRR3 = rowRR.createCell(2);
			cellRR3.setCellStyle(my_style7);
			cellRR3.setCellValue("Remittance Received");

			Cell cellRR4 = rowRR.createCell(3);
			cellRR4.setCellStyle(my_style7);

			Cell cellRR5 = rowRR.createCell(4);
			cellRR5.setCellStyle(my_style7);

			//setExcelHeader(excelSheet, my_style5, count++);

			// set RR rows
			List<MDAAccountingDtlBean> alRemittanceReceived = objMDAAccountingBean.getlRemittanceReceivedList();
			double totalrr = 0.0;
			double totalrrbc = 0.0;
if(alRemittanceReceived!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alRemittanceReceived) {
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				Row rowFCR = excelSheet.createRow((short) count++);
				
				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				
				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getRemitReceiveddescription());

				Cell cellFCR4 = rowFCR.createCell(3);
				cellFCR4.setCellStyle(my_style8);
				cellFCR4.setCellValue(objMDAAccountingDtlBean.getRemitReceivedTCAmount());
				totalrr = objMDAAccountingDtlBean.getRemitReceivedTCAmount() + totalrr;

				Cell cellFCR5 = rowFCR.createCell(4);
				cellFCR5.setCellStyle(my_style8);
				cellFCR5.setCellValue(objMDAAccountingDtlBean.getRemitReceivedBCAmount());
				totalrrbc = objMDAAccountingDtlBean.getRemitReceivedBCAmount() + totalrrbc;

			}
}
			// Row added for Sub Total RR
			Row rowRRST = excelSheet.createRow((short) count++);
			
			Cell cellRRST1 = rowRRST.createCell(0);
			cellRRST1.setCellStyle(my_style16);
			
			Cell cellRRST2 = rowRRST.createCell(1);
			cellRRST2.setCellStyle(my_style16);
			
			Cell cellRRST3 = rowRRST.createCell(2);
			cellRRST3.setCellStyle(my_style16);
			cellRRST3.setCellValue("Sub Total");

			Cell cellRRST4 = rowRRST.createCell(3);
			cellRRST4.setCellStyle(my_style16);
			cellRRST4.setCellValue(totalrr);

			Cell cellRRST5 = rowRRST.createCell(4);
			cellRRST5.setCellStyle(my_style16);
			cellRRST5.setCellValue(totalrrbc);
			/*Row row8 = excelSheet.createRow((short) count++);
			Cell cellED1 = row8.createCell(0);
			cellED1.setCellStyle(my_style2);
			cellED1.setCellValue("");

			Cell cellED2 = row8.createCell(1);
			cellED2.setCellStyle(my_style2);
			cellED2.setCellValue("");

			Cell cellED3 = row8.createCell(2);
			cellED3.setCellStyle(my_style2);
			cellED3.setCellValue("");*/
			Row rowOCredits = excelSheet.createRow((short) count++);
			
			Cell celloCredits1 = rowOCredits.createCell(0);
			celloCredits1.setCellStyle(my_style15);
			celloCredits1.setCellValue("OCR's");
			
			Cell celloCredits2 = rowOCredits.createCell(1);
			celloCredits2.setCellStyle(my_style7);
			
			Cell celloCredits3 = rowOCredits.createCell(2);
			celloCredits3.setCellStyle(my_style7);
			celloCredits3.setCellValue("Other Credits");
			
			Cell celloCredits4 = rowOCredits.createCell(3);
			celloCredits4.setCellStyle(my_style7);

			Cell celloCredits5 = rowOCredits.createCell(4);
			celloCredits5.setCellStyle(my_style7);
			
			
			//setExcelHeader(excelSheet, my_style5, count++);

			// set RR rows
			List<MDAAccountingDtlBean> alotherCredits = objMDAAccountingBean.getlOtherCreditlist();
			double totaloc = 0.0;
			double totalocbc = 0.0;
if(alotherCredits!=null){
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alotherCredits) {
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				Row rowFCR = excelSheet.createRow((short) count++);
				
				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				
				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getOcrPcn());

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getOtherCreditsDescrption());

				Cell cellFCR4 = rowFCR.createCell(3);
				cellFCR4.setCellStyle(my_style8);
				cellFCR4.setCellValue(objMDAAccountingDtlBean.getOtherCreditsTCAmount());
				totaloc = objMDAAccountingDtlBean.getOtherCreditsTCAmount() + totaloc;

				Cell cellFCR5 = rowFCR.createCell(4);
				cellFCR5.setCellStyle(my_style8);
				cellFCR5.setCellValue(objMDAAccountingDtlBean.getOtherCreditsBCAmount());
				totalocbc = objMDAAccountingDtlBean.getOtherCreditsBCAmount() + totalocbc;

			}
}
			// Row added for Sub Total OCS
			Row rowOCSST = excelSheet.createRow((short) count++);
			
			Cell cellOCSST1 = rowOCSST.createCell(0);
			cellOCSST1.setCellStyle(my_style16);
			
			Cell cellOCSST2 = rowOCSST.createCell(1);
			cellOCSST2.setCellStyle(my_style16);
			
			Cell cellOCSST3 = rowOCSST.createCell(2);
			cellOCSST3.setCellStyle(my_style16);
			cellOCSST3.setCellValue("Sub Total");

			Cell cellOCSST4 = rowOCSST.createCell(3);
			cellOCSST4.setCellStyle(my_style16);
			cellOCSST4.setCellValue(totaloc);

			Cell cellOCSST5 = rowOCSST.createCell(4);
			cellOCSST5.setCellStyle(my_style16);
			cellOCSST5.setCellValue(totalocbc);
			
			
			// ADDED BY SUGAND
			
						Row rowFCM = excelSheet.createRow((short) count++);
						
						Cell cellFCM1 = rowFCM.createCell(0);
						cellFCM1.setCellStyle(my_style15);
						cellFCM1.setCellValue("OFCM's");
						
						Cell cellFCM2 = rowFCM.createCell(1);
						cellFCM2.setCellStyle(my_style7);
						
						Cell cellFCM3 = rowFCM.createCell(2);
						cellFCM3.setCellStyle(my_style7);
						cellFCM3.setCellValue("OverDue Freight Collection Made");

						Cell cellFCM4 = rowFCM.createCell(3);
						cellFCM4.setCellStyle(my_style7);

						Cell cellFCM5 = rowFCM.createCell(4);
						cellFCM5.setCellStyle(my_style7);

						//setExcelHeader(excelSheet, my_style5, count++);

						// set RR rows
						List<MDAAccountingDtlBean> lOverDueFreightList = objMDAAccountingBean.getlOverDueFreightList();
						double totalfcm = 0.0;
						double totalfcmbc = 0.0;
			if(lOverDueFreightList!=null){
						for (MDAAccountingDtlBean objMDAAccountingDtlBean : lOverDueFreightList) {
							DecimalFormat df = new DecimalFormat("#,##,##0.00");
							my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

							Row rowFCMM = excelSheet.createRow((short) count++);
							
							Cell cellFCMM1 = rowFCMM.createCell(0);
							cellFCMM1.setCellStyle(my_style2);
							
							Cell cellFCMM2 = rowFCMM.createCell(1);
							cellFCMM2.setCellStyle(my_style2);
							cellFCMM2.setCellValue(objMDAAccountingDtlBean.getInvoiceno());

							Cell cellFCMM3 = rowFCMM.createCell(2);
							cellFCMM3.setCellStyle(my_style2);
							cellFCMM3.setCellValue(objMDAAccountingDtlBean.getRemitReceiveddescription());

							Cell cellFCMM4 = rowFCMM.createCell(3);
							cellFCMM4.setCellStyle(my_style8);
							cellFCMM4.setCellValue(objMDAAccountingDtlBean.getRemitReceivedTCAmount());
							totalfcm = objMDAAccountingDtlBean.getRemitReceivedTCAmount() + totalfcm;

							Cell cellFCMM5 = rowFCMM.createCell(4);
							cellFCMM5.setCellStyle(my_style8);
							cellFCMM5.setCellValue(objMDAAccountingDtlBean.getRemitReceivedBCAmount());
							totalfcmbc = objMDAAccountingDtlBean.getRemitReceivedBCAmount() + totalfcmbc;

						}
			}
						// Row added for Sub Total FCM
						Row rowRRSTFCM = excelSheet.createRow((short) count++);
						
						Cell cellRRST1FCM = rowRRSTFCM.createCell(0);
						cellRRST1FCM.setCellStyle(my_style16);
						
						Cell cellRRST2FCM = rowRRSTFCM.createCell(1);
						cellRRST2FCM.setCellStyle(my_style16);
						
						Cell cellRRST3FCM = rowRRSTFCM.createCell(2);
						cellRRST3FCM.setCellStyle(my_style16);
						cellRRST3FCM.setCellValue("Sub Total");

						Cell cellRRST4FCM = rowRRSTFCM.createCell(3);
						cellRRST4FCM.setCellStyle(my_style16);
						cellRRST4FCM.setCellValue(totalfcm);

						Cell cellRRST5FCM = rowRRSTFCM.createCell(4);
						cellRRST5FCM.setCellStyle(my_style16);
						cellRRST5FCM.setCellValue(totalfcmbc);
						
						
						
						
						
						
						// END
			
			
						// ADDED BY SUGAND FOR SET OFF
						
						Row rowSETOFF = excelSheet.createRow((short) count++);
						
						Cell cellSETOFF1 = rowSETOFF.createCell(0);
						cellSETOFF1.setCellStyle(my_style15);
						cellSETOFF1.setCellValue("SO's");
						
						Cell cellSETOFF2 = rowSETOFF.createCell(1);
						cellSETOFF2.setCellStyle(my_style7);
						
						Cell cellSETOFF3 = rowSETOFF.createCell(2);
						cellSETOFF3.setCellStyle(my_style7);
						cellSETOFF3.setCellValue("SET OFF");

						Cell cellSETOFF4 = rowSETOFF.createCell(3);
						cellSETOFF4.setCellStyle(my_style7);

						Cell cellSETOFF5 = rowSETOFF.createCell(4);
						cellSETOFF5.setCellStyle(my_style7);

						//setExcelHeader(excelSheet, my_style5, count++);

						// set RR rows
						List<MDAAccountingDtlBean> lSetOffList = objMDAAccountingBean.getlSetOffList();
						double totalSetOff = 0.0;
						double totalSetOffbc = 0.0;
			if(lSetOffList!=null){
						for (MDAAccountingDtlBean objMDAAccountingDtlBean : lSetOffList) {
							DecimalFormat df = new DecimalFormat("#,##,##0.00");
							my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

							Row rowSETOFF1 = excelSheet.createRow((short) count++);
							
							Cell cellSETOFF11 = rowSETOFF1.createCell(0);
							cellSETOFF11.setCellStyle(my_style2);

							Cell cellSETOFF22 = rowSETOFF1.createCell(1);
							cellSETOFF22.setCellStyle(my_style2);
							cellSETOFF22.setCellValue(objMDAAccountingDtlBean.getInvoiceno());
							
							Cell cellSETOFF33 = rowSETOFF1.createCell(2);
							cellSETOFF33.setCellStyle(my_style2);

							Cell cellSETOFF44 = rowSETOFF1.createCell(3);
							cellSETOFF44.setCellStyle(my_style8);
							cellSETOFF44.setCellValue(objMDAAccountingDtlBean.getSetOffTCAmount());
							totalSetOff = objMDAAccountingDtlBean.getSetOffTCAmount() + totalSetOff;

							Cell cellSETOFF55 = rowSETOFF1.createCell(4);
							cellSETOFF55.setCellStyle(my_style8);
							cellSETOFF55.setCellValue(objMDAAccountingDtlBean.getSetOffBCAmount());
							totalSetOffbc = objMDAAccountingDtlBean.getSetOffBCAmount() + totalSetOffbc;

						}
			}
						// Row added for Sub Total SET OFF
						Row rowSETOFF1122 = excelSheet.createRow((short) count++);
						
						Cell cellSET1OFF = rowSETOFF1122.createCell(0);
						cellSET1OFF.setCellStyle(my_style16);
						
						Cell cellSET2OFF = rowSETOFF1122.createCell(1);
						cellSET2OFF.setCellStyle(my_style16);
						
						Cell cellSET3OFF = rowSETOFF1122.createCell(2);
						cellSET3OFF.setCellStyle(my_style16);
						cellSET3OFF.setCellValue("Sub Total");

						Cell cellSET4OFF = rowSETOFF1122.createCell(3);
						cellSET4OFF.setCellStyle(my_style16);
						cellSET4OFF.setCellValue(totalSetOff);

						Cell cellSET5OFF = rowSETOFF1122.createCell(4);
						cellSET5OFF.setCellStyle(my_style16);
						cellSET5OFF.setCellValue(totalSetOffbc);
						
			Row rowOCredits1 = excelSheet.createRow((short) count++);
			
			Cell celloCredits20 = rowOCredits1.createCell(0);
			celloCredits20.setCellStyle(my_style15);
			celloCredits20.setCellValue("ERD");
			
			Cell celloCredits21 = rowOCredits1.createCell(1);
			celloCredits21.setCellStyle(my_style7);
			
			Cell celloCredits22 = rowOCredits1.createCell(2);
			celloCredits22.setCellStyle(my_style7);
			celloCredits22.setCellValue("Exchange Rate Difference");
			
			Cell celloCredits23 = rowOCredits1.createCell(3);
			celloCredits23.setCellStyle(my_style7);

			Cell celloCredits24 = rowOCredits1.createCell(4);
			celloCredits24.setCellStyle(my_style7);
			
			Row rowOCredits14 = excelSheet.createRow((short) count++);
			
			Cell celloCredits14 = rowOCredits14.createCell(0);
			celloCredits14.setCellStyle(my_style25);
			
			Cell celloCredits15 = rowOCredits14.createCell(1);
			celloCredits15.setCellStyle(my_style25);
			celloCredits15.setCellValue(objMDAAccountingBean.getJvNo());
			
			Cell celloCredits16 = rowOCredits14.createCell(2);
			celloCredits16.setCellStyle(my_style25);
			celloCredits16.setCellValue(objMDAAccountingBean.getValue());
			
			Cell celloCredits17 = rowOCredits14.createCell(3);
			celloCredits17.setCellStyle(my_style16);
			celloCredits17.setCellValue(objMDAAccountingBean.getExgAmountTC());


			Cell celloCredits18 = rowOCredits14.createCell(4);
			celloCredits18.setCellStyle(my_style16);
			celloCredits18.setCellValue(objMDAAccountingBean.getExgAmount());

			
			Row rowOCSST1 = excelSheet.createRow((short) count++);
			
			Cell cellOCSST12 = rowOCSST1.createCell(0);
			cellOCSST12.setCellStyle(my_style16);
			
			Cell cellOCSST13 = rowOCSST1.createCell(1);
			cellOCSST13.setCellStyle(my_style16);
			
			Cell cellOCSST14 = rowOCSST1.createCell(2);
			cellOCSST14.setCellStyle(my_style16);
			cellOCSST14.setCellValue("Sub Total");

			Cell cellOCSST21 = rowOCSST1.createCell(3);
			cellOCSST21.setCellStyle(my_style16);
			cellOCSST21.setCellValue(objMDAAccountingBean.getExgAmountTC());

			Cell cellOCSST31 = rowOCSST1.createCell(4);
			cellOCSST31.setCellStyle(my_style16);
			cellOCSST31.setCellValue(objMDAAccountingBean.getExgAmount());
			/*Row row9 = excelSheet.createRow((short) count++);
			Cell cellEDT1 = row9.createCell(0);
			cellEDT1.setCellStyle(my_style2);
			cellEDT1.setCellValue("");

			Cell cellEDT2 = row9.createCell(1);
			cellEDT2.setCellStyle(my_style2);
			cellEDT2.setCellValue("");

			Cell cellEDT3 = row9.createCell(2);
			cellEDT3.setCellStyle(my_style2);
			cellEDT3.setCellValue("");*/
			Row rowCB = excelSheet.createRow((short) count++);
			
			Cell cellCB1 = rowCB.createCell(0);
			cellCB1.setCellStyle(my_style12);
			
			Cell cellCB2 = rowCB.createCell(1);
			cellCB2.setCellStyle(my_style12);
			
			Cell cellCB3 = rowCB.createCell(2);
			cellCB3.setCellStyle(my_style12);
			cellCB3.setCellValue("Closing Balance");

			Cell cellCB4 = rowCB.createCell(3);
			cellCB4.setCellStyle(my_style7);
			cellCB4.setCellValue("");

			Cell cellCB5 = rowCB.createCell(4);
			cellCB5.setCellStyle(my_style7);
			cellCB5.setCellValue("");

			//setExcelHeader(excelSheet, my_style5, count++);

			// set DA rows

			Row rowCBR = excelSheet.createRow((short) count++);

			/*Cell cellCBR1 = rowCBR.createCell(0);
			cellCBR1.setCellStyle(my_style2);
			cellCBR1.setCellValue(objMDAAccountingBean.getDescription());
*/
			
			
			
			/*Row rowCBR = excelSheet.createRow((short) count++);
*/
			Cell cellCBR1 = rowCBR.createCell(0);
			cellCBR1.setCellStyle(my_style10);
			
			Cell cellCBR2 = rowCBR.createCell(1);
			cellCBR2.setCellStyle(my_style10);
			
			
			Cell cellCBR3 = rowCBR.createCell(2);
			cellCBR3.setCellStyle(my_style13);
			double tottcamount = totalda + totalrda + totalocr + totalrp + totalamf - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal();
			double totbcamount = totaldabc + totalrdabc + totalocrbc + totalrpbc + totalamfbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc();
			double totaltcamountabs = 0.0;
			double totalbcamountabs = 0.0;
			my_style13.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			if (tottcamount < 0 && totbcamount < 0)
			{
				cellCBR3.setCellValue("Due to Marsa Ocean");
			}
			else if(tottcamount > 0 && totbcamount > 0)
			{
				cellCBR3.setCellValue("Due to agent");
			}
			else
			{
				cellCBR3.setCellValue(objMDAAccountingBean.getDescription());
			}
			DecimalFormat df = new DecimalFormat("#,##,##0.00");
			my_style10.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			Cell cellCBR4 = rowCBR.createCell(3);
			cellCBR4.setCellStyle(my_style10);
			System.out.println(totalda + totalrda + totalocr + totalrp + totalamf - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal());
			System.out.println(totaldabc + totalrdabc + totalocrbc + totalrpbc + totalamfbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc());

			//cellCBR2.setCellValue(totalda + totalocr + totalrp - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal());
			cellCBR4.setCellValue(objMDAAccountingBean.getClosingTcAmount());
			
			double closingtcamount = totalda + totalrda + totalocr + totalrp + totalamf - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal();
			
			Cell cellCBR5 = rowCBR.createCell(4);
			cellCBR5.setCellStyle(my_style10);
			//cellCBR3.setCellValue(totaldabc + totalocrbc + totalrpbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc());
			cellCBR5.setCellValue(objMDAAccountingBean.getClosingBcAmount());
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path, MDAAccountingBean objMDAAccountingBean) {

		String SupplierName = "";
		String MonthOfYear = "";
		String CompanyCode = "";
		SupplierName = objMDAAccountingBean.getSupplierName().replace("/", "_");
		MonthOfYear = objMDAAccountingBean.getMonthOfYear();
		
		if(objMDAAccountingBean.getCompanyCode().equalsIgnoreCase("C0001")){
			CompanyCode = "MARSALINER-FDR";
		}else if(objMDAAccountingBean.getCompanyCode().equalsIgnoreCase("C0028")){
			CompanyCode = "MARSALINER-SIN";
		}
		
		String sOutFile = path + "/MDA_"+ SupplierName +"_"+MonthOfYear+"_"+CompanyCode+".xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/MDA_"+ SupplierName +"_"+MonthOfYear+"_"+CompanyCode+".xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
			return t;
		}

		return value;
	}
	
	@Override
	public List<MDAAccountingBean> getMatchTcBc(String agentCode, int month, int year,String companyCode) {

		List<MDAAccountingBean> objMDAAccountingBean = new ArrayList<>();

		try {
			
			int month1 = month-1;
			
			objMDAAccountingBean = jdbcTemplate.query(MDAAccountingUtil.GET_MATCH_TC_BC, new Object[] {agentCode,year,month1,companyCode }, new BeanPropertyRowMapper<>(
					MDAAccountingBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingBean;
	}
	
	
	
	@Override
	public boolean getApproveMda(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		try {
				int month = objMDAAccountingBean.getMonth();
				int year = objMDAAccountingBean.getYear();
				int count = 0;
				int count1 = 0;
				boolean first=false;
				
				count1 = jdbcTemplate.queryForObject("select count(*) from mda_hdr  where supplier_code=? and company_code=? ",new Object[] {objMDAAccountingBean.getSupplierCode(),objMDAAccountingBean.getCompanyCode()}, Integer.class); 
				
				if(count1>0){
					
					if(count1==1){
						
						count1 = jdbcTemplate.queryForObject("select count(*) from mda_hdr  where supplier_code=? and month =? and year=? and company_code=?",new Object[] {objMDAAccountingBean.getSupplierCode(),month, year,objMDAAccountingBean.getCompanyCode()}, Integer.class);
						if(count1==1){
							
							first=true;
							count=1;
						}
					}
					
					if(!first){
				if(month==1){
					month = 12;
					year = year-1;
					
				 count = jdbcTemplate.queryForObject(
						"select count(status) from mda_hdr where month =? and year=? and supplier_code =? and status='A' and company_code=?",new Object[] { month, year,objMDAAccountingBean.getSupplierCode(),objMDAAccountingBean.getCompanyCode()}, Integer.class); 
				
				}else{
					
					count = jdbcTemplate.queryForObject(
							"select count(status) from mda_hdr where month =? and year=? and supplier_code =? and status='A' and company_code=?",new Object[] { month-1, year,objMDAAccountingBean.getSupplierCode(),objMDAAccountingBean.getCompanyCode()}, Integer.class);
				
				}
					}
				
				
				
				}else{
					
					count=1;
				}
			

				if(count>0){
					isSuccess = true;
				}else{
					isSuccess = false;
				}
				
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<MDAAccountingDtlBean> getRemittancePaidList(String agentCode, int month, int year, String companyCode) {
		List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			/*lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RP_LIST, new Object[] { agentCode,month,year },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST*/
			
			// LOGIC ADDED BY SUGAND BASED ON KISHORE'S ADVISE
			
//			int count = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_AGENT_RR_COUNT,
//					new Object[] { agentCode,month,year,companyCode,companyCode },Integer.class);
//			
//			if(count>0){
//				// IF SAME COMPANY IN HEADER AND DETAILS THEN IT SHOULD CONSIDER HEADER COMPANY
//				lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_LIST, new Object[] { agentCode,month,year,companyCode,agentCode,month,year,companyCode },
//						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
//			}else{
//				// IF INTERCOMPANY THEN IT SHOULD PICK FROM DETAIL CONSIDERING DETAIL COMPANY
//				lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_LIST_DETAIL, new Object[] { agentCode,month,year,companyCode,agentCode,month,year,companyCode },
//						new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
//			}
			
			// END
			
//			lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_COMPANY_LIST, new Object[] { agentCode,month,year,companyCode,companyCode,agentCode,month,year,companyCode,agentCode,month,year,companyCode },
//					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
			
			lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_COMPANY_LIST, new Object[] { agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));// GET_AGENT_COLLECTION_LIST
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentCollectionList;
	}
	
	@Override
	public List<MDAAccountingDtlBean> getlOtherdebitslist(String agentCode, int month, int year, String companyCode) {
		List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String payerCode="";

		try {
			
			
			
			if(companyCode.equalsIgnoreCase("C0028")){
				
				payerCode="VGLO0004";
				
			}else if(companyCode.equalsIgnoreCase("C0001")){
				
				payerCode="VGLO0005";
				
			}
			
			lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_OD_LIST, new Object[] { payerCode,agentCode,month,year},
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
		
			// ADDED BY SUGAND FOR OTHER DEBIT GENERAL INVOICE VIEW
			for (int i = 0; i < lAgentCollectionList.size(); i++) {

				if (lAgentCollectionList.get(i).getOtherdebitsDescrption() != null && !lAgentCollectionList.get(i).getOtherdebitsDescrption().equalsIgnoreCase("")) {

					int fileCountCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_FILE_COUNT, new Object[] { lAgentCollectionList.get(i).getOtherdebitsDescrption() },
							Integer.class);

					if (fileCountCheck > 0) {

						String fileName = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_FILE_NAME, new Object[] { lAgentCollectionList.get(i).getOtherdebitsDescrption() },
								String.class);

						lAgentCollectionList.get(i).setFile(fileName);

					}

				}

				if (lAgentCollectionList.get(i).getOtherdebitsDescrption() != null && !lAgentCollectionList.get(i).getOtherdebitsDescrption().equalsIgnoreCase("")) {
					lAgentCollectionList.get(i).setGeneralInvoiceNo(lAgentCollectionList.get(i).getOtherdebitsDescrption().split("-")[0].trim());
				}
			}
			
		// END	
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentCollectionList;
	}

	@Override
	public List<MDAAccountingDtlBean> getRemittanceReceivedList(String agentCode, int month, int year, String companyCode) {
		List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			/*lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_LIST, new Object[] { agentCode,month,year },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST*/
			
//			lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RP_LIST, new Object[] { agentCode,month,year,companyCode,companyCode,agentCode,month,year,companyCode },
//					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
			
			lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RP_LIST, new Object[] { agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentCollectionList;
	}

	@Override
	public MDAAccountingResultBean approveAC(MDAAccountingBean objMDAAccountingBean) {

		boolean isSuccess = false;
		int countCheck = 0;
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
					objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });
			int i = 1;

			rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_AC, new Object[] { objMDAAccountingBean.getMdaNo() });
			i = 1;
			for (Map row : rows) {
				// System.out.println(row.get("tc_amount") + " "
				// +row.get("bc_amount"));
				String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
				Double tc = 0.0;
				Double bc = 0.0;
				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlAgentsCollectionMade()) {
					tc = tc + bean.getAgentTCCollectionAmount();
					bc = bc + bean.getAgentBCCollectionAmount();
					System.out.println(row.get("mda_no") + " " + bean.getType() + bean.getAgentCollectionDescrption() + " " + (Double) bean.getAgentBCCollectionAmount() + " "
							+ (Double) bean.getAgentTCCollectionAmount());
					//if (bean.getAgentTCCollectionAmount() > 0.0) {

						if(bean.getAgentCollectionDescrption().equalsIgnoreCase(objMDAAccountingBean.getWeekNo())) {
							
							// ADDED BY SUNDAR FOR DUPLICATE COUNT FOR PCN
							
							String description = "";
							
							if(bean.getAgentCollectionDescrption().contains("WEEK")) {
								
								description = "%" + checkNullData(row.get("mda_no"))+" / "+bean.getAgentCollectionDescrption().trim() + "%";
								
//								description = checkNullData(row.get("mda_no"))+" / "+bean.getAgentCollectionDescrption().trim();
								
							}else {
								
								description = "%" + bean.getAgentCollectionDescrption().trim() + "%";
								
//								description = bean.getAgentCollectionDescrption().trim();
								
							}

							countCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.pcnCountDuplicateCheckAc,
									new Object[] { objMDAAccountingBean.getSupplierCode().trim(), checkNullData(row.get("company_code")), description.trim() }, Integer.class);

							if (countCheck > 0) {

								objMDAAccountingResultBean.setMessage("Already Approved!!");
								objMDAAccountingResultBean.setSuccess(false);

								return objMDAAccountingResultBean;

							} else {
								
								int iCNHdr = jdbcTemplate.update(
										MDAAccountingUtil.saveCreditNoteData,
										new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
												checkNullData(row.get("VENDOR_CURR_CODE")),
												checkDoubleData(truncateDecimal((bean.getAgentTCCollectionAmount() / bean.getAgentBCCollectionAmount()), 3)), null,
												checkNullData(row.get("mda_no"))+" / "+bean.getAgentCollectionDescrption(), checkNullData(row.get("company_code")), userId, "N", null,bean.getAgentBCCollectionAmount(),
												bean.getAgentTCCollectionAmount(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,
												bean.getAgentCollectionDescrption() + " (" + checkNullData(row.get("mda_no")) + ")" });

								jdbcTemplate.queryForList(
										CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
										new Object[] { AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, creditNoteNo,
												checkNullData(row.get("VENDOR_CURR_CODE")),
												checkDoubleData(truncateDecimal((bean.getAgentTCCollectionAmount() / bean.getAgentBCCollectionAmount()), 3)),
												bean.getAgentTCCollectionAmount(), 0,
												/*
												 * checkDoubleData(row.get("tc_amount"
												 * ))/ bean.getExchangeRate()
												 */bean.getAgentBCCollectionAmount(), 0, "INSERT",
												CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
												objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
												bean.getAgentCollectionDescrption() + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });
								
								int iCNDtl = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteDetailData,
									new Object[] { creditNoteNo, "10090017", objMDAAccountingBean.getSupplierCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
											checkDoubleData(truncateDecimal((bean.getAgentTCCollectionAmount() / bean.getAgentBCCollectionAmount()), 3)),
											bean.getAgentTCCollectionAmount(), bean.getAgentCollectionDescrption(), bean.getAgentBCCollectionAmount(), i, "1009",
											objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode(),objMDAAccountingBean.getVoyageNo(), null, null });

							i++;
							System.out.println(creditNoteNo);
								
							}
						
						}
					//}
				}
				// System.out.println(tc + " " +bc);
			}

			/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
			if (iTemp > 0)
				sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

//			isSuccess = true;
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingResultBean;
	
	}

	@Override
	public MDAAccountingResultBean approveOCR(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		int countCheck = 0;
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			
			System.out.println(MDAAccountingUtil.GET_MDA_HDR);
			
			newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
					objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			
			
			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });

			rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_OCR, new Object[] { objMDAAccountingBean.getMdaNo() });
			String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
			String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;

			for (Map row : rows) {

				String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCreditlist()) {

					if(bean.getOtherCreditsDescrption().equalsIgnoreCase(objMDAAccountingBean.getWeekNo())) {
						
						// ADDED BY SUNDAR FOR DUPLICATE COUNT FOR PCN

						String description = "%" + bean.getOtherCreditsDescrption().trim() + "%";
						
//						String description = bean.getOtherCreditsDescrption().trim();

						countCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.pcnCountDuplicateCheck,
								new Object[] { objMDAAccountingBean.getSupplierCode().trim(), checkNullData(row.get("company_code")), description.trim() }, Integer.class);

						if (countCheck > 0) {

							objMDAAccountingResultBean.setMessage("Already Approved!!");
							objMDAAccountingResultBean.setSuccess(false);

							return objMDAAccountingResultBean;

						} else {
							
							int iCNHdr = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteData,
									new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
											checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(), null, checkNullData(row.get("mda_no"))+" / "+bean.getOtherCreditsDescrption()  ,
											checkNullData(row.get("company_code")), userId, "N", null,  bean.getOtherCreditsBCAmount(),
											bean.getOtherCreditsTCAmount(), mainAcctCode, mainSubGroupCode,
											objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")" });

							jdbcTemplate.queryForList(
									CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
									new Object[] { mainAcctCode, mainSubGroupCode, creditNoteNo, checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(),
											 bean.getOtherCreditsTCAmount(), 0,  bean.getOtherCreditsBCAmount(), 0, "INSERT",
											CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
											objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
											objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });
							
							
							// ADDED BY SUGAND - SUB ACCOUNT BASED CURRENCY AND EXG RATE LOGIC
							
							bean.setVendorCurrencyCode(checkNullData(row.get("VENDOR_CURR_CODE")));
							//double exgRate = checkDoubleData(row.get("currency_default"));
							double exgRate = bean.getExchangeRate();
							
							
							if(objMDAAccountingBean.getSubaccountHeadCode()!=null && !objMDAAccountingBean.getSubaccountHeadCode().equalsIgnoreCase("")){
								
								CommonUtilityBean objBean = new CommonUtilityBean();
								CommonUtilityBean objBeanExgRate = new CommonUtilityBean();
								
								if(objMDAAccountingBean.getVendorCurrencyCode()!=null && !objMDAAccountingBean.getVendorCurrencyCode().equalsIgnoreCase("")){
									// IF FRONT END VALUES ARE CAPTURED
									bean.setVendorCurrencyCode(objMDAAccountingBean.getVendorCurrencyCode());								
								if(objMDAAccountingBean.getExgRate()>0){
									exgRate = objMDAAccountingBean.getExgRate();
								}else{
									objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objMDAAccountingBean.getVendorCurrencyCode());
									exgRate = objBeanExgRate.getExchangeRate();
								}
										
										
										
										
										if(Math.abs(bean.getOtherCreditsBCAmount()) > 0){
										bean.setOtherCreditsTCAmount(exgRate*bean.getOtherCreditsBCAmount());	;
										}
										
									
									
								}else{
									
									// IF FRONT END VALUES ARE NOT CAPTURED
									
									objBean = objCommonUtilityDAO.getSupplierCurrency(objMDAAccountingBean.getSubaccountHeadCode());
									if(objBean.getCurrencyCode()!=null && !objBean.getCurrencyCode().equalsIgnoreCase("")){
										bean.setVendorCurrencyCode(objBean.getCurrencyCode());
										objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objBean.getCurrencyCode());
										exgRate = objBeanExgRate.getExchangeRate();
										
										
										
										if(Math.abs(bean.getOtherCreditsBCAmount()) > 0){
										bean.setOtherCreditsTCAmount(exgRate*bean.getOtherCreditsBCAmount());	;
										}
										
									}
									
									
								}
								
								
								
								
								
							}
							String  vessel = "";
							String  sector = "";
							
							 String voyagecode = objMDAAccountingBean.getVoyageNo();
							 
							 vessel = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_VESSEL, new Object[] { voyagecode }, String.class);
							 
							 sector = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_SECTOR, new Object[] { voyagecode }, String.class);

							int iCNdtl = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteDetailData,
									new Object[] { creditNoteNo, objMDAAccountingBean.getDescription(),objMDAAccountingBean.getSubaccountHeadCode(), bean.getVendorCurrencyCode(),
											exgRate, bean.getOtherCreditsTCAmount(),objMDAAccountingBean.getNarration()+" / "+ bean.getShtDetails(), bean.getOtherCreditsBCAmount(), 1,
											objMDAAccountingBean.getDescription().substring(0, 4), objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode(),objMDAAccountingBean.getVoyageNo(),vessel.trim(),sector.trim() });
		
							System.out.println(creditNoteNo);
							
						}
						
					}
				}
			}

			/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
			if (iTemp > 0)
				sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

//			isSuccess = true;
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingResultBean;
	}
	
	
	
	@Override
	public boolean voyageOPR(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			
			System.out.println(MDAAccountingUtil.GET_MDA_HDR);
			
			newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
					objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			
			
			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });

			rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_OCR, new Object[] { objMDAAccountingBean.getMdaNo() });
			String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
			String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
			
			int count = jdbcTemplate.queryForObject(MDAAccountingUtil.Voyage_OPR,
					new Object[] { objMDAAccountingBean.getDescription() },Integer.class);
			
			if(count>0){
				
				isSuccess = true;
			}

			

			/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
			if (iTemp > 0)
				sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	
@Override
	
	public List<MDAAccountingBean> getSubmitNilMsa(String agentCode, String companyCode) {
		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
		List<MDAAccountingBean> lMdaMonthlyList1 = new ArrayList<>();

		try {
			double balRP = 0;
			double balRR = 0;
			double newBal = 0;
			double openingBalance = 0;
			double openingBalancebc = 0;
			double balRPbc = 0;
			double balRRbc = 0;
			double newBalbc = 0;
			String monthYear="";
			

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			/*if (companyCode.equals("C0017"))
				lMdaMonthlyList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST, new Object[] { agentCode, month, year, companyCode, agentCode, month, year,
						companyCode, userDetails.getUserId() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			// if(companyCode.equals("C0001")){

			lMdaMonthlyList1 = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST1,
					new Object[] { agentCode, month, year, companyCode, agentCode, month, year, companyCode },
					new BeanPropertyRowMapper<>(MDAAccountingBean.class));*/
			// }
			// else{
			//
			// lMdaMonthlyList =
			// jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST_COM,new
			// Object[]{agentCode,month,year,companyCode},
			// new
			// BeanPropertyRowMapper<MDAAccountingBean>(MDAAccountingBean.class));
			// }
			
			
			Integer count = jdbcTemplate.queryForObject(MDAAccountingUtil.Submit_Nil_MSA_Count,new Object[] { agentCode }, Integer.class);
			
			if(count>0){
				
				lMdaMonthlyList1 = jdbcTemplate.query(MDAAccountingUtil.Submit_Nil_MSA,
						new Object[] { agentCode, companyCode },
						new BeanPropertyRowMapper<>(MDAAccountingBean.class));
				
				if(lMdaMonthlyList1.get(0).getMonth()==12){
					
					lMdaMonthlyList1.get(0).setMonth(1);
					lMdaMonthlyList1.get(0).setYear(lMdaMonthlyList1.get(0).getYear()+1);
					 monthYear = jdbcTemplate.queryForObject("select to_char(to_date(?::text,'mm'),'MON')||'-'|| ? as monthOfYear",new Object[] {lMdaMonthlyList1.get(0).getMonth(),lMdaMonthlyList1.get(0).getYear()}, String.class);
					
				}else{
					
					lMdaMonthlyList1.get(0).setMonth(lMdaMonthlyList1.get(0).getMonth()+1);
					 monthYear = jdbcTemplate.queryForObject("select to_char(to_date(?::text,'mm'),'MON')||'-'|| ? as monthOfYear",new Object[] {lMdaMonthlyList1.get(0).getMonth(),lMdaMonthlyList1.get(0).getYear()}, String.class);

				}
				
				lMdaMonthlyList1.get(0).setMonthOfYear(monthYear);
				
				int MsaCnt = jdbcTemplate.queryForObject(MDAAccountingUtil.Submit_Nil_MSA_CHK,
						new Object[] { agentCode, lMdaMonthlyList1.get(0).getMonth(),lMdaMonthlyList1.get(0).getYear() },Integer.class);

				for (MDAAccountingBean disObj : lMdaMonthlyList1) {
					
					disObj.setStatus("Pending");
					
					if(MsaCnt > 0)
						disObj.setDescription("Pending");
					
					lMdaMonthlyList.add(disObj);
				}
				
				
				
			}
			
		
			


			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lMdaMonthlyList;
	}

@Override
public boolean uploadOtherCreditsFiles(MultipartFile[] files) {
	// TODO Auto-generated method stub
	boolean result = false;
	String filePath = "";
	
	for(MultipartFile file : files) {
		if (file != null) {
			File dir = new File(otherCreditsLocalPath);
			if (!dir.exists())
				dir.mkdirs();
			try {
				byte[] bytes = file.getBytes();
				File serverFile = new File(dir.getAbsolutePath() + File.separator + file.getOriginalFilename());
				BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
				stream.write(bytes);
				stream.close();
				filePath = otherCreditsServerPath + "/" + file.getOriginalFilename();
				result = true;
			} catch (Exception e) {
				e.printStackTrace();
				result = false;
			}
		}
	}
	
		

	
	return result;
}

@Override
public boolean approveOD(MDAAccountingBean objMDAAccountingBean) {
	boolean isSuccess = false;
	try {
		String accounthead = objMDAAccountingBean.getAccountHeadCode();
		String shtdetails = objMDAAccountingBean.getShtDetails();
		List<MDAAccountingBean> vesselVoy = new ArrayList<>();
		String invoiceNos = "";
		MDAAccountingBean newbean = new MDAAccountingBean();
		newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
				objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

		objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
	//	String strDate = sm.format(new Date());
		
		//changing seq logic to take approved date i/o current year
		String strDate = objMDAAccountingBean.getApproveDate();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_OD_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });
		int i = 1;
		int documentCount = 0;
		for (Map row : rows) {
		//	String sInvoice = objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
			//String purchaseDraftNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER, String.class);
			String purchaseDraftNo = getDraftInvoiceNo(location);
			if (invoiceNos != "") {
				invoiceNos = invoiceNos + ',' + purchaseDraftNo;
			} else {
				invoiceNos = purchaseDraftNo;
			}
			String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(objMDAAccountingBean.getCompanyCode(), purchaseDraftNo);
			
//			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(MDAAccountingUtil.GET_Vessel_Voyage, new Object[] { objMDAAccountingBean.getApproveClaimId() });
//			for (Map row1 : rows1) {
//				objMDAAccountingBean.setVesselCode(String.valueOf(row1.get("vessel"))); 
//				objMDAAccountingBean.setVoyage(String.valueOf(row1.get("voyage")));
//			}

			for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherdebitslist()) {
				
				//String secoundLevelRm="";
				
				if(bean.getOtherdebitsDescrption().split("-")[0].trim().equalsIgnoreCase(objMDAAccountingBean.getGeneralInvoiceNo())){
					
					if (i == 1) {
						int creditPeriod = 0;
							creditPeriod = jdbcTemplate.queryForInt(MDAAccountingUtil.getCreditTerms,  objMDAAccountingBean.getSupplierCode());
							String query = "select to_char(to_date('" + objMDAAccountingBean.getApproveDate() + "'," + "'dd/mm/yyyy')+" + creditPeriod + ",'dd/mm/yyyy') as dates ";
							String DueDate = jdbcTemplate.queryForObject(query, String.class);
							
							//String query1 = "select apprej_level2_remarks  from agent_correction where agent_claim_id=? ";
							 ///secoundLevelRm = jdbcTemplate.queryForObject(query1,new Object[] { objMDAAccountingBean.getApproveClaimId() }, String.class);
							
							
							
							
						int iTemp = jdbcTemplate.update(
								MDAAccountingUtil.INSERT_PURCHASE_INVOICE_HDR_TEMP,
								new Object[] { purchaseDraftNo, objMDAAccountingBean.getApproveDate(), DueDate,objMDAAccountingBean.getSupplierCode(), checkNullData(row.get("VENDOR_CURR_CODE")),
										checkDoubleData(row.get("currency_default")), objMDAAccountingBean.getGeneralInvoiceNo() +" - "+objMDAAccountingBean.getNarrat() + " - " + objMDAAccountingBean.getMdaNo(),
										checkDoubleData(bean.getOtherdebitsTCAmount()), checkDoubleData(bean.getOtherdebitsBCAmount()),
										objMDAAccountingBean.getCompanyCode(),objMDAAccountingBean.getSubaccountHeadCode(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo
										, userId,objMDAAccountingBean.getGeneralInvoiceNo(),objMDAAccountingBean.getApproveDate(), (objMDAAccountingBean.getCompanyCode().trim().equalsIgnoreCase("C0028")) ? true : false });
						
						jdbcTemplate.update(
								MDAAccountingUtil.UPDATE_MDA_DTL_OD_STATUS,
								new Object[] { "Approved", bean.getOtherdebitsDescrption(),objMDAAccountingBean.getMdaNo() });
						
						jdbcTemplate.update(
								MDAAccountingUtil.UPDATE_GI_MSA_STATUS,
								new Object[] { "Approved", objMDAAccountingBean.getGeneralInvoiceNo().trim() });
						
					}
					
					double exgRate = bean.getExchangeRate();
					if(Math.abs(bean.getOtherdebitsBCAmount()) > 0){
						exgRate = bean.getOtherdebitsTCAmount() / bean.getOtherdebitsBCAmount();
					}
					
					bean.setVendorCurrencyCode(checkNullData(row.get("VENDOR_CURR_CODE")));
					
					// ADDED BY SUGAND - SUB ACCOUNT BASED CURRENCY AND EXG RATE LOGIC
					if(objMDAAccountingBean.getSubaccountHeadCode()!=null && !objMDAAccountingBean.getSubaccountHeadCode().equalsIgnoreCase("")){
						
						CommonUtilityBean objBean = new CommonUtilityBean();
						CommonUtilityBean objBeanExgRate = new CommonUtilityBean();
						
						if(objMDAAccountingBean.getVendorCurrencyCode()!=null && !objMDAAccountingBean.getVendorCurrencyCode().equalsIgnoreCase("")){
							// IF FRONT END VALUES ARE CAPTURED
							bean.setVendorCurrencyCode(objMDAAccountingBean.getVendorCurrencyCode());								
						if(objMDAAccountingBean.getExgRate()>0){
							exgRate = objMDAAccountingBean.getExgRate();
						}else{
							objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objMDAAccountingBean.getVendorCurrencyCode());
							exgRate = objBeanExgRate.getExchangeRate();
						}
								
								
								
								
								if(Math.abs(bean.getOtherdebitsBCAmount()) > 0){
								bean.setOtherdebitsTCAmount(exgRate*bean.getOtherdebitsBCAmount());	;
								}
								
							
							
						}else{
							
							// IF FRONT END VALUES ARE NOT CAPTURED
							
							objBean = objCommonUtilityDAO.getSupplierCurrency(objMDAAccountingBean.getSubaccountHeadCode());
							if(objBean.getCurrencyCode()!=null && !objBean.getCurrencyCode().equalsIgnoreCase("")){
								bean.setVendorCurrencyCode(objBean.getCurrencyCode());
								objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objBean.getCurrencyCode());
								exgRate = objBeanExgRate.getExchangeRate();
								
								
								
								if(Math.abs(bean.getOtherdebitsBCAmount()) > 0){
								bean.setOtherdebitsTCAmount(exgRate*bean.getOtherdebitsBCAmount());	;
								}
								
							}
							
							
						}
						
						
						
						
						
					}
					
					// END
					
					
					
					
					int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_PURCHASE_INVOICE_DTL_TEMP, new Object[] { purchaseDraftNo, objMDAAccountingBean.getDescription(), objMDAAccountingBean.getGeneralInvoiceNo()+" - "+objMDAAccountingBean.getNarrat()+" - "+objMDAAccountingBean.getMdaNo(),
							bean.getVendorCurrencyCode(), exgRate, bean.getOtherdebitsTCAmount(), bean.getOtherdebitsBCAmount(),"","",
							objMDAAccountingBean.getDescription().substring(0, 4), i,objMDAAccountingBean.getSubaccountHeadCode(), objMDAAccountingBean.getCompanyCode(), sRefNo });

					System.out.println("MSA PIN APPROVE +"+purchaseDraftNo);
					i++;
				}
			}

		}
		
		
//		documentCount = jdbcTemplate.queryForObject(MDAAccountingUtil.getDocumentCount,new Object[] { objMDAAccountingBean.getApproveClaimId() }, Integer.class);
//		
//		if(documentCount>0) {
//			List<Map<String, Object>> row = jdbcTemplate.queryForList(MDAAccountingUtil.GET_DOCUMENT_LIST, new Object[] { objMDAAccountingBean.getApproveClaimId() });
//			
//			for(Map docRow : row) {
//				String purchaseDraftNo = getDraftInvoiceNo(location);
//				if (invoiceNos != "") {
//					invoiceNos = invoiceNos + ',' + purchaseDraftNo;
//				} else {
//					invoiceNos = purchaseDraftNo;
//				}
//				String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(objMDAAccountingBean.getCompanyCode(), purchaseDraftNo);
//
//				int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_QUOTATION_FILES, new Object[] {sRefNo,docRow.get("file_name"), docRow.get("file_path")});
//			}
//
//		}


		/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
		if (iTemp > 0)
			sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

		isSuccess = true;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return isSuccess;
}

@Override
public boolean rejectOD(String agentCode, int month, int year, String companyCode, String invoiceNo) {
	// TODO Auto-generated method stub
	boolean isSuccess = false;
	try{
		
		jdbcTemplate.update(
				MDAAccountingUtil.UPDATE_GL_REJECT_STATUS,
				new Object[] { month,invoiceNo });
		
		String mdaNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getMDAno, String.class, agentCode, month, year, companyCode );
		
		String query = "update mda_dtl set is_rejected = true where type = 'OD' and mda_no = ? and description like "+ "'" + invoiceNo + "%'";
		
		jdbcTemplate.update(query,
				new Object[] { mdaNo });
		
		
		
		isSuccess = true;
	}catch(Exception e){
		e.getStackTrace();
		e.printStackTrace();
		isSuccess = false;
	}
	return isSuccess;
}

@Override
public MDAAccountingResultBean approveOCRNew(MDAAccountingBean objMDAAccountingBean) {
	boolean isSuccess = false;
	int countCheck = 0;
	MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
    try {
		String accounthead = objMDAAccountingBean.getAccountHeadCode();
		String shtdetails = objMDAAccountingBean.getShtDetails();
		String invoiceNos = "";
		MDAAccountingBean newbean = new MDAAccountingBean();
		
		System.out.println(MDAAccountingUtil.GET_MDA_HDR);
		
		newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
				objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

		
		
		objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = objMDAAccountingBean.getApproveDate();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });

		rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_OCR, new Object[] { objMDAAccountingBean.getMdaNo() });
		String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
		String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;

		for (Map row : rows) {

			String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
			for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCreditlist()) {

				if(bean.getOtherCreditsDescrption().equalsIgnoreCase(objMDAAccountingBean.getWeekNo())) {
					
					// ADDED BY SUNDAR FOR DUPLICATE COUNT FOR PCN

					String description = "%" + bean.getOtherCreditsDescrption().trim() + "%";
					
//					String description = bean.getOtherCreditsDescrption().trim();

					countCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.pcnCountDuplicateCheck,
							new Object[] { objMDAAccountingBean.getSupplierCode().trim(), checkNullData(row.get("company_code")), description.trim() }, Integer.class);

					if (countCheck > 0) {

						objMDAAccountingResultBean.setMessage("Already Approved!!");
						objMDAAccountingResultBean.setSuccess(false);

						return objMDAAccountingResultBean;

					} else {
						
						int iCNHdr = jdbcTemplate.update(
								MDAAccountingUtil.saveCreditNoteData,
								new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
										checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(), null, checkNullData(row.get("mda_no"))+" / "+bean.getOtherCreditsDescrption()  ,
										checkNullData(row.get("company_code")), userId, "N", null,  bean.getOtherCreditsBCAmount(),
										bean.getOtherCreditsTCAmount(), mainAcctCode, mainSubGroupCode,
										objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")" });

						jdbcTemplate.queryForList(
								CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
								new Object[] { mainAcctCode, mainSubGroupCode, creditNoteNo, checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(),
										 bean.getOtherCreditsTCAmount(), 0,  bean.getOtherCreditsBCAmount(), 0, "INSERT",
										CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
										objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
										objMDAAccountingBean.getDescription() + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });

						
						// LOGIC ADDED BY SUGAND FOR MULTI VOYAGE REQUESTED BY MATHEW
						int slno = 1;
						for(MDAAccountingDtlBean mdabean : objMDAAccountingBean.getOtherCreditVoyageList()){
							
							mdabean.setVendorCurrencyCode(checkNullData(row.get("VENDOR_CURR_CODE")));
							
							//double exgRate = checkDoubleData(row.get("currency_default"));
							
							double exgRate = bean.getExchangeRate();
							
							// ADDED BY SUGAND - SUB ACCOUNT BASED CURRENCY AND EXG RATE LOGIC
							if(objMDAAccountingBean.getSubaccountHeadCode()!=null && !objMDAAccountingBean.getSubaccountHeadCode().equalsIgnoreCase("")){
								
								CommonUtilityBean objBean = new CommonUtilityBean();
								CommonUtilityBean objBeanExgRate = new CommonUtilityBean();
								
								if(objMDAAccountingBean.getVendorCurrencyCode()!=null && !objMDAAccountingBean.getVendorCurrencyCode().equalsIgnoreCase("")){
									// IF FRONT END VALUES ARE CAPTURED
									mdabean.setVendorCurrencyCode(objMDAAccountingBean.getVendorCurrencyCode());								
								if(objMDAAccountingBean.getExgRate()>0){
									exgRate = objMDAAccountingBean.getExgRate();
								}else{
									objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objMDAAccountingBean.getVendorCurrencyCode());
									exgRate = objBeanExgRate.getExchangeRate();
								}
										
										
										
										
										if(Math.abs(mdabean.getOtherCreditsBCAmount()) > 0){
											mdabean.setOtherCreditsTCAmount(exgRate*mdabean.getOtherCreditsBCAmount());	;
										}
										
									
									
								}else{
									
									// IF FRONT END VALUES ARE NOT CAPTURED
									
									objBean = objCommonUtilityDAO.getSupplierCurrency(objMDAAccountingBean.getSubaccountHeadCode());
									if(objBean.getCurrencyCode()!=null && !objBean.getCurrencyCode().equalsIgnoreCase("")){
										bean.setVendorCurrencyCode(objBean.getCurrencyCode());
										objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objBean.getCurrencyCode());
										exgRate = objBeanExgRate.getExchangeRate();
										
										
										
										if(Math.abs(mdabean.getOtherCreditsBCAmount()) > 0){
											mdabean.setOtherCreditsTCAmount(exgRate*mdabean.getOtherCreditsBCAmount());	;
										}
										
									}
									
									
								}
								
								
								
								
								
							}
							
							// END
							
							String  vessel = "";
							String  sector = "";
							
							 String voyagecode = objMDAAccountingBean.getVoyageNo();
							 
							 vessel = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_VESSEL, new Object[] { voyagecode }, String.class);
							 
							 sector = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_SECTOR, new Object[] { voyagecode }, String.class);
							
							int iCNdtl = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteDetailData,
									new Object[] { creditNoteNo, objMDAAccountingBean.getDescription(),objMDAAccountingBean.getSubaccountHeadCode(), mdabean.getVendorCurrencyCode(),
											exgRate, mdabean.getOtherCreditsTCAmount(),objMDAAccountingBean.getNarration()+" / "+ bean.getShtDetails(), mdabean.getOtherCreditsBCAmount(), slno,
											objMDAAccountingBean.getDescription().substring(0, 4), objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode(),mdabean.getVoyageNo(),vessel.trim(), sector.trim()});
							slno++;
						}
						
						
							
						
						
						
						
						

						System.out.println(creditNoteNo);
						
					}
					
				}
			}
		}

		/*int iTemp = jdbcTemplate.update(MDAAccountingUtil.APPROVE_MDA, new Object[] { "A", objMDAAccountingBean.getMdaNo() });
		if (iTemp > 0)
			sendMail(invoiceNos, objMDAAccountingBean.getSupplierName(), objMDAAccountingBean.getMonthOfYear(), objMDAAccountingBean.getMdaNo());*/

//		isSuccess = true;
		objMDAAccountingResultBean.setSuccess(true);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return objMDAAccountingResultBean;
}


@Override
public List<MDAAccountingBean> getPostPonedList(String agentCode, int mon, int lastyear, String companyCode, int originalmonth, int originalyear) {
	// TODO Auto-generated method stub
	List<MDAAccountingBean> submittedList = new ArrayList<>();
	List<MDAAccountingBean> postponedList = new ArrayList<>();
	List<MDAAccountingBean> entirepostponedList = new ArrayList<>();
	List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
	try{
		
		String mdastatus = "";
		
		Integer count = jdbcTemplate.queryForObject(
				"select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
						originalmonth, originalyear , agentCode, companyCode }, Integer.class);
		if(count>0){
		mdastatus = jdbcTemplate.queryForObject(
					"select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
							originalmonth, originalyear , agentCode, companyCode }, String.class);
		}
		
		// ADDED BY SUGAND	
		
					String monthyear ="";
					if(String.valueOf(mon).length()>1){
						monthyear = (String.valueOf(lastyear)+"-"+String.valueOf(mon)).trim()+"%";
					} else{
						monthyear = (String.valueOf(lastyear)+"-"+"0"+String.valueOf(mon)).trim()+"%";
					}
					
					
					submittedList = jdbcTemplate.query(MDAAccountingUtil.GET_POSTPONED_MONTHLY_LIST1,
							new Object[] { agentCode, originalmonth, originalyear, companyCode },
							new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
					
		
		postponedList = jdbcTemplate.query(MDAAccountingUtil.GET_POSTPONED_LIST,
				new Object[] { mon, lastyear, monthyear , companyCode, agentCode },
				new BeanPropertyRowMapper<>(MDAAccountingBean.class));
		
		submittedList.addAll(postponedList);
		
		if(agentCode.equalsIgnoreCase("VGLO0004") || agentCode.equalsIgnoreCase("VPTM0001")){
			
			entirepostponedList = jdbcTemplate.query(MDAAccountingUtil.GET_ENTIRE_POSTPONED_INDONESIA_LIST,
					new Object[] { originalmonth, originalyear, monthyear , companyCode, agentCode },
					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			
		} else {
			
			entirepostponedList = jdbcTemplate.query(MDAAccountingUtil.GET_ENTIRE_POSTPONED_LIST,
					new Object[] { originalmonth, originalyear, monthyear , companyCode, agentCode },
					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			
		}
		
		submittedList.addAll(entirepostponedList);
		
		for (MDAAccountingBean disObj : submittedList) {
			int invoiceCount =0;
			String query ="", query1 = " and hdr.description like '%"+disObj.getMonthOfYear()+"%'  order by hdr.invoice_no";
			
			int draftcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT, new Object[] { disObj.getSupplierCode(),
					disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
			
			int rejectcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_REJECT, new Object[] { disObj.getSupplierCode(),
					disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
			
			if (rejectcount > 0) {
				
				disObj.setStatus("Rejected");
				
			} else if (draftcount > 0) {
				
				query = DisbursementInvoiceQueryUtil.GET_PDA_NO +""+query1;

				// CODE ADDED ON 24 OCT 2016
				List<SelectivityBean> invoicedftList = jdbcTemplate.query(
						query,
						new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
								disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
				disObj.setInvoicedftList(invoicedftList);
				disObj.setStatus("Draft");

			} else {

				query = DisbursementInvoiceQueryUtil.GET_PIA_NO +""+query1;
				
				List<SelectivityBean> invoiceList = jdbcTemplate.query(query, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(),
						disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(
						SelectivityBean.class));
				disObj.setInvoiceList(invoiceList);
				invoiceCount = invoiceList.size();
				if (invoiceList.size() >= 1) {
					for (SelectivityBean selectivityBean : invoiceList) {
						if (selectivityBean.getId() != null) {
							disObj.setStatus("Approved");
						} else {
							if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
								disObj.setStatus(disObj.getStatus());
							}else{
								disObj.setStatus("Pending");
							}

						}
					}
				} else {
					if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
						disObj.setStatus(disObj.getStatus());
					}else{
						disObj.setStatus("Pending");
					}
					

				}
			}
			if(draftcount == 0 && invoiceCount ==0 && rejectcount ==0 ) {
				System.out.println("Voyage ::::::  "+disObj.getVoyageNo());
				query = DisbursementInvoiceQueryUtil.GET_PDA_NO_APPR +""+query1;
				
				List<SelectivityBean> invoicedftList = jdbcTemplate.query(query,
						new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
								disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
				disObj.setInvoicedftList(invoicedftList);
				if(invoicedftList.size() > 0)
					disObj.setStatus("Draft");
				else
					if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
						disObj.setStatus(disObj.getStatus());
					}else{
						disObj.setStatus("Pending");
					}
				
			}
			
			try {
				String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode1, String.class, disObj.getSupplierCode(),
						disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear(), disObj.getCompanyCode());
			} catch (EmptyResultDataAccessException e) {
			}
			// disObj.setFiles(DisbursementAccountingDAOImpl.fetchFileName(disbursementCode));
			lMdaMonthlyList.add(disObj);
		}
		
		
		
	}catch(Exception e){
		e.getStackTrace();
	}
	return lMdaMonthlyList;
}

@Override
public List<MDAAccountingDtlBean> getOverDueFreightCollectionList(String agentCode, int month, int year, String companyCode) {
	List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		/*lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENT_RR_LIST, new Object[] { agentCode,month,year },
				new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST*/
		
		lAgentCollectionList = jdbcTemplate.query(MDAAccountingUtil.GET_FREIGHT_COLLECTION_LIST, new Object[] { agentCode,month,year,companyCode,companyCode,agentCode,month,year,companyCode },
				new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));//GET_AGENT_COLLECTION_LIST
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return lAgentCollectionList;
}

//@Override
//public MDAAccountingBean getvoyageUnallocatedList1(MDAAccountingBean invoiceBean) {
//	List<MDAAccountingBean> lMDAAccountingBeanList = new ArrayList<>();
//	List<MDAAccountingBean> lMDAAccountingBeanList1 = new ArrayList<>();
//	 
//	List<MDAAccountingBean> list = new ArrayList<>();
//	MDAAccountingBean lMDAAccountingBean = new MDAAccountingBean();
//	List<String> voyageList = new ArrayList<>();
//	List<String> portList = new ArrayList<>();
//	List<MDAAccountingBean> lMDAAccountingBeanListNew = new ArrayList<>();
//	List<MDAAccountingBean> lMDAAccountingBeanListNew1 = new ArrayList<>();
//
//	MDAAccountingBean MDAAccountingBean = new MDAAccountingBean();
//	String whereCond = "";
//	String whereCond1 = "";
//	try {
////		List<MDAAccountingBean> alDetailList = invoiceBean.getlMdaMonthlyList();
////		List<MDAAccountingBean> alDetailPostponedList = invoiceBean.getPostPonedList();
//		
//		List<MDAAccountingBean> alDetailList = new ArrayList<>();
//		List<MDAAccountingBean> alDetailPostponedList = new ArrayList<>();
//
//			alDetailList = jdbcTemplate.query(
//					MDAAccountingUtil.GET_UNALLOCATED_DETAILS, new Object[] { invoiceBean.getSupplierCode(),
//							invoiceBean.getMonth(), invoiceBean.getYear(), invoiceBean.getCompanyCode(), "DA" },
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
//
//			alDetailPostponedList = jdbcTemplate.query(MDAAccountingUtil.GET_UNALLOCATED_DETAILS,
//					new Object[] { invoiceBean.getSupplierCode(), invoiceBean.getMonth(), invoiceBean.getYear(),
//							invoiceBean.getCompanyCode(), "PDA" },
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class));
//		
////		for(MDAAccountingBean getVoyageAndPort : alDetailList) {
////			
////			MDAAccountingBean.setVoyageNo(getVoyageAndPort.getVoyageNo());
////			MDAAccountingBean.setPortCode(getVoyageAndPort.getPortCode());
////			voyageList.add(getVoyageAndPort.getVoyageNo());
////			portList.add(getVoyageAndPort.getPortCode());
////			
////		}
//		
//		for (MDAAccountingBean getVoyageAndPort : alDetailList) {
//			
//			String bk = getVoyageAndPort.getPortCode();
//			String temp[] = bk.split("-");
//			getVoyageAndPort.setPortSequence(temp[0]);
//			getVoyageAndPort.setPortCode(temp[1]);
//			
////			lMDAAccountingBeanListNew = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH + " order by vessel_code,voyage_code,account_head,4 " ,
////						new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode());
//			
//			lMDAAccountingBeanListNew = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_FUNC,
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode(),getVoyageAndPort.getPortSequence());
//			
//			
//			
//			for(int i=0; i < lMDAAccountingBeanList.size() ; i++){
//				for(int j=0 ; j < lMDAAccountingBeanListNew.size() ; j++){
//					if(lMDAAccountingBeanList.size()!=i){
//					if(lMDAAccountingBeanList.get(i).getAccountHeadCode().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getAccountHeadCode()) && lMDAAccountingBeanList.get(i).getPortSequence().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getPortSequence()) && lMDAAccountingBeanList.get(i).getJournalVoyage().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getJournalVoyage())){
//						lMDAAccountingBeanList.remove(i);
//					}
//					}
//				}
//			}
//			
//			lMDAAccountingBeanList.addAll(lMDAAccountingBeanListNew);
//			
//			
//			
////			lMDAAccountingBeanListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH + " order by vessel_code,voyage_code,account_head,4 ",
////						new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode());
//			
//			lMDAAccountingBeanListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH_FUNC,
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode(),getVoyageAndPort.getPortSequence());
//			
//			for(int i=0; i < lMDAAccountingBeanList1.size() ; i++){
//				for(int j=0 ; j < lMDAAccountingBeanListNew1.size() ; j++){
//					if(lMDAAccountingBeanList1.get(i).getAccountHeadCode().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getAccountHeadCode()) && lMDAAccountingBeanList1.get(i).getPortSequence().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getPortSequence()) && lMDAAccountingBeanList1.get(i).getJournalVoyage().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getJournalVoyage()) && lMDAAccountingBeanList1.get(i).getChargeType().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getChargeType())){
//						lMDAAccountingBeanList1.remove(i);
//					}
//				}
//			}
//			
//			lMDAAccountingBeanList1.addAll(lMDAAccountingBeanListNew1);
//			
//
//		}
//		
//		// ADDED BY SUNDAR (Accruals Balance _ Unallocated Entries)
//		
//		for (MDAAccountingBean getVoyageAndPort : alDetailPostponedList) {
//			
//			String bk = getVoyageAndPort.getPortCode();
//			String temp[] = bk.split("-");
//			getVoyageAndPort.setPortSequence(temp[0]);
//			getVoyageAndPort.setPortCode(temp[1]);
//			
//			lMDAAccountingBeanListNew = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_FUNC,
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode(),getVoyageAndPort.getPortSequence());
//			
//			
//			
//			for(int i=0; i < lMDAAccountingBeanList.size() ; i++){
//				for(int j=0 ; j < lMDAAccountingBeanListNew.size() ; j++){
//					if(lMDAAccountingBeanList.size()!=i){
//					if(lMDAAccountingBeanList.get(i).getAccountHeadCode().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getAccountHeadCode()) && lMDAAccountingBeanList.get(i).getPortSequence().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getPortSequence()) && lMDAAccountingBeanList.get(i).getJournalVoyage().equalsIgnoreCase(lMDAAccountingBeanListNew.get(j).getJournalVoyage())){
//						lMDAAccountingBeanList.remove(i);
//					}
//					}
//				}
//			}
//			
//			lMDAAccountingBeanList.addAll(lMDAAccountingBeanListNew);
//			
//			lMDAAccountingBeanListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH_FUNC,
//					new BeanPropertyRowMapper<>(MDAAccountingBean.class),getVoyageAndPort.getVoyageNo(),getVoyageAndPort.getPortCode(),getVoyageAndPort.getPortSequence());
//			
//			for(int i=0; i < lMDAAccountingBeanList1.size() ; i++){
//				for(int j=0 ; j < lMDAAccountingBeanListNew1.size() ; j++){
//					if(lMDAAccountingBeanList1.get(i).getAccountHeadCode().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getAccountHeadCode()) && lMDAAccountingBeanList1.get(i).getPortSequence().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getPortSequence()) && lMDAAccountingBeanList1.get(i).getJournalVoyage().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getJournalVoyage()) && lMDAAccountingBeanList1.get(i).getChargeType().equalsIgnoreCase(lMDAAccountingBeanListNew1.get(j).getChargeType())){
//						lMDAAccountingBeanList1.remove(i);
//					}
//				}
//			}
//			
//			lMDAAccountingBeanList1.addAll(lMDAAccountingBeanListNew1);
//			
//
//		}
//		
//		// END
//		
//		//list = removeDuplicatesNew(lMDAAccountingBeanList);
//		//list1 = removeDuplicates(lMDAAccountingBeanList1);
//		
//		lMDAAccountingBean.setMdaAccoutingList(lMDAAccountingBeanList);
//		lMDAAccountingBean.setMdaAccoutingListTerm(lMDAAccountingBeanList1);
//		 
//    } catch (Exception e) {
//		e.printStackTrace();
//	}
//	return lMDAAccountingBean;
//
//}



@Override
public MDAAccountingBean getvoyageUnallocatedList1(MDAAccountingBean invoiceBean) {
	List<MDAAccountingBean> lMDAAccountingBeanList = new ArrayList<>();
	List<MDAAccountingBean> lMDAAccountingBeanList1 = new ArrayList<>();
	 
	List<MDAAccountingBean> list = new ArrayList<>();
	MDAAccountingBean lMDAAccountingBean = new MDAAccountingBean();
	List<String> voyageList = new ArrayList<>();
	List<String> portList = new ArrayList<>();
	List<MDAAccountingBean> lMDAAccountingBeanListNew = new ArrayList<>();
	List<MDAAccountingBean> lMDAAccountingBeanListNew1 = new ArrayList<>();

	MDAAccountingBean MDAAccountingBean = new MDAAccountingBean();
	String whereCond = "";
	String whereCond1 = "";
	try {
		
		
			lMDAAccountingBeanListNew = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_FUNC_NEW,
					new BeanPropertyRowMapper<>(MDAAccountingBean.class),invoiceBean.getSupplierCode(),invoiceBean.getMonth(), invoiceBean.getYear(), invoiceBean.getCompanyCode());
			
			lMDAAccountingBeanList.addAll(lMDAAccountingBeanListNew);
			
			lMDAAccountingBeanListNew1 = jdbcTemplate.query(MDAAccountingUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH_FUNC_NEW,
					new BeanPropertyRowMapper<>(MDAAccountingBean.class),invoiceBean.getSupplierCode(),invoiceBean.getMonth(), invoiceBean.getYear(), invoiceBean.getCompanyCode());
			
			lMDAAccountingBeanList1.addAll(lMDAAccountingBeanListNew1);

		lMDAAccountingBean.setMdaAccoutingList(lMDAAccountingBeanList);
		lMDAAccountingBean.setMdaAccoutingListTerm(lMDAAccountingBeanList1);
		 
    } catch (Exception e) {
		e.printStackTrace();
	}
	return lMDAAccountingBean;

}

public List<MDAAccountingBean> removeDuplicatesNew(List<MDAAccountingBean> list)
{
  Set set = new HashSet();
  List<MDAAccountingBean> newList = new ArrayList();
  for (Iterator iter = list.iterator(); iter.hasNext(); ) {
	  MDAAccountingBean element = (MDAAccountingBean) iter.next();
    if (set.add(element))
      newList.add(element);
  }
  list.clear();
  list.addAll(newList);
  
  return list;
}

public List<MDAAccountingBean> removeDuplicates(List<MDAAccountingBean> list) {
    // Set set1 = new LinkedHashSet(list);
    Set set = new TreeSet(new Comparator() {

        @Override
        public int compare(Object o1, Object o2) {
            if (((MDAAccountingBean) o1).getAccountHeadCode().equalsIgnoreCase(((MDAAccountingBean) o2).getAccountHeadCode()) && ((MDAAccountingBean) o1).getPortSequence().equalsIgnoreCase(((MDAAccountingBean) o2).getPortSequence()) && ((MDAAccountingBean) o1).getJournalVoyage().equalsIgnoreCase(((MDAAccountingBean) o2).getJournalVoyage())) {
                return 0;
            }
            return 1;
        }
    });
    set.addAll(list);

    final List newList = new ArrayList(set);
    return newList;
}


public List<MDAAccountingBean> removeDADuplicates(List<MDAAccountingBean> list) {
    // Set set1 = new LinkedHashSet(list);
    Set set = new TreeSet(new Comparator() {

        @Override
        public int compare(Object o1, Object o2) {
            if (((MDAAccountingBean) o1).getVoyageNo().equalsIgnoreCase(((MDAAccountingBean) o2).getVoyageNo()) && ((MDAAccountingBean) o1).getSailedDate().equalsIgnoreCase(((MDAAccountingBean) o2).getSailedDate()) && ((MDAAccountingBean) o1).getPortSequence().equalsIgnoreCase(((MDAAccountingBean) o2).getPortSequence())) {
                return 0;
            }
            return 1;
        }
    });
    set.addAll(list);

    final List newList = new ArrayList(set);
    return newList;
}

@Override
public boolean uploadOtherDebitsFiles(MultipartFile[] files) {
	// TODO Auto-generated method stub
	boolean result = false;
	String filePath = "";
	
	for(MultipartFile file : files) {
		if (file != null) {
			File dir = new File(otherDebitsLocalPath);
			if (!dir.exists())
				dir.mkdirs();
			try {
				byte[] bytes = file.getBytes();
				File serverFile = new File(dir.getAbsolutePath() + File.separator + file.getOriginalFilename());
				BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
				stream.write(bytes);
				stream.close();
				filePath = otherDebitsServerPath + "/" + file.getOriginalFilename();
				result = true;
			} catch (Exception e) {
				e.printStackTrace();
				result = false;
			}
		}
	}
	
		

	
	return result;
}

@Override
public List<MDAAccountingBean> getRejectedDAList(String agentCode, int mon, int lastyear, String companyCode) {
	// TODO Auto-generated method stub
	List<MDAAccountingBean> rejectedDAList = new ArrayList<>();
	List<MDAAccountingBean> rejectedDAListWithStatus = new ArrayList<>();
	List<MDAAccountingBean> lMdaMonthlyList1 = new ArrayList<>();
	try{
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String mdastatus = "";
		
		Integer count = jdbcTemplate.queryForObject(
				"select count(*) from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
						mon, lastyear , agentCode, companyCode }, Integer.class);
		if(count>0){
		mdastatus = jdbcTemplate.queryForObject(
					"select is_submit from mda_hdr where month = ? and year = ? and supplier_code = ? and company_code = ?",new Object[] { 
							mon, lastyear , agentCode, companyCode }, String.class);
		}
		
		if (companyCode.equals("C0017"))
			rejectedDAListWithStatus = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST_DA, new Object[] { agentCode, mon, lastyear, companyCode, agentCode, mon, lastyear,
					companyCode, userDetails.getUserId() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

		// if(companyCode.equals("C0001")){
		
		lMdaMonthlyList1 = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_MONTHLY_LIST1_DA,
				new Object[] { agentCode, mon, lastyear, companyCode },
				new BeanPropertyRowMapper<>(MDAAccountingBean.class));
		
		// ADDED BY SUGAND	
		
					String monthyear ="";
					if(String.valueOf(mon).length()>1){
						monthyear = (String.valueOf(lastyear)+"-"+String.valueOf(mon)).trim()+"%";
					} else{
						monthyear = (String.valueOf(lastyear)+"-"+"0"+String.valueOf(mon)).trim()+"%";
					}
					
					if(!mdastatus.equalsIgnoreCase("Submitted")){
		
					rejectedDAList = jdbcTemplate.query(MDAAccountingUtil.GET_REJECTED_DA_LIST,
				new Object[] { mon, lastyear, companyCode, agentCode},
				new BeanPropertyRowMapper<>(MDAAccountingBean.class));
					
					lMdaMonthlyList1.addAll(rejectedDAList);
					
					}
					
					
					
					
					// ADDED BY SUGAND
					
					for (MDAAccountingBean disObj : lMdaMonthlyList1) {
						int invoiceCount =0;
						String query ="", query1 = " and hdr.description like '%"+disObj.getMonthOfYear()+"%'  order by hdr.invoice_no";
						
						int draftcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT, new Object[] { disObj.getSupplierCode(),
								disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
						
						int rejectcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_REJECT, new Object[] { disObj.getSupplierCode(),
								disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
						
						if (rejectcount > 0) {
							
							disObj.setStatus("Rejected");
							
						} else if (draftcount > 0) {
							
							query = DisbursementInvoiceQueryUtil.GET_PDA_NO +""+query1;

							// CODE ADDED ON 24 OCT 2016
							List<SelectivityBean> invoicedftList = jdbcTemplate.query(
									query,
									new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
											disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
							disObj.setInvoicedftList(invoicedftList);
							disObj.setStatus("Draft");

						} else {

							query = DisbursementInvoiceQueryUtil.GET_PIA_NO +""+query1;
							
							List<SelectivityBean> invoiceList = jdbcTemplate.query(query, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(),
									disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(
									SelectivityBean.class));
							disObj.setInvoiceList(invoiceList);
							invoiceCount = invoiceList.size();
							if (invoiceList.size() >= 1) {
								for (SelectivityBean selectivityBean : invoiceList) {
									if (selectivityBean.getId() != null) {
										disObj.setStatus("Approved");
									} else {
										if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
											disObj.setStatus(disObj.getStatus());
										}else{
											disObj.setStatus("Pending");
										}

									}
								}
							} else {
								if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
									disObj.setStatus(disObj.getStatus());
								}else{
									disObj.setStatus("Pending");
								}
								

							}
						}
						if(draftcount == 0 && invoiceCount ==0 && rejectcount ==0 ) {
							System.out.println("Voyage ::::::  "+disObj.getVoyageNo());
							query = DisbursementInvoiceQueryUtil.GET_PDA_NO_APPR +""+query1;
							
							List<SelectivityBean> invoicedftList = jdbcTemplate.query(query,
									new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getSupplierCode(), disObj.getVoyageNo(),
											disObj.getPortCode(), disObj.getMonthOfYear() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
							disObj.setInvoicedftList(invoicedftList);
							if(invoicedftList.size() > 0)
								disObj.setStatus("Draft");
							else
								if(disObj.getStatus()!=null && !disObj.getStatus().equalsIgnoreCase("") && disObj.getStatus().equalsIgnoreCase("Submitted")){
									disObj.setStatus(disObj.getStatus());
								}else{
									disObj.setStatus("Pending");
								}
							
						}
						
						try {
							String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode1, String.class, disObj.getSupplierCode(),
									disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear(), disObj.getCompanyCode());
						} catch (EmptyResultDataAccessException e) {
						}
						// disObj.setFiles(DisbursementAccountingDAOImpl.fetchFileName(disbursementCode));
						rejectedDAListWithStatus.add(disObj);
					}

					
					// END
		
		
		
	}catch(Exception e){
		e.getStackTrace();
	}
	return rejectedDAListWithStatus;
}

@Override
public List<MDAAccountingDtlBean> getSetOffList(String agentCode, int month, int year, String companyCode) {
	List<MDAAccountingDtlBean> lSettOffList = new ArrayList<>();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String realmonthyear = "";
	
	try {
		
		if(String.valueOf(month).length()>1){
			realmonthyear = (String.valueOf(year)+"-"+String.valueOf(month)).trim();
		} else{
			realmonthyear = (String.valueOf(year)+"-"+"0"+String.valueOf(month)).trim();
		}
		
		
		lSettOffList = jdbcTemplate.query(MDAAccountingUtil.GET_SET_OFF_LIST, new Object[] { agentCode,realmonthyear,companyCode},
				new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class)); //GET_SET_OFF
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return lSettOffList;
}

	// ADDED BY SUNDAR FOR AGENCY MONITORING FEE

	@Override
	public List<MDAAccountingDtlBean> getAgencyMonitoringList(String agentCode, int month, int year) {
		List<MDAAccountingDtlBean> lAgencyMonitoringList = new ArrayList<>();
		List<MDAAccountingDtlBean> splitupListNew = new ArrayList<>();
		try {
			if (agentCode.equalsIgnoreCase("VGLO0004")) {
				String monthYear = "";
				String realMonth = "";
				if (String.valueOf(month).length() > 1) {
					monthYear = (String.valueOf(year) + "-" + String.valueOf(month)).trim() + "%";
					realMonth = String.valueOf(month);
				} else {
					monthYear = (String.valueOf(year) + "-" + "0" + String.valueOf(month)).trim() + "%";
					realMonth = 0 + String.valueOf(month);
				}

				if (year <= 2024 || (month <= 5 && year <= 2025)) {
					lAgencyMonitoringList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST1,
							new Object[] { realMonth, year, monthYear, agentCode },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));// GET
					for (MDAAccountingDtlBean obj : lAgencyMonitoringList) {
						splitupListNew = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST,
								new Object[] { realMonth, year, monthYear, agentCode },
								new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class)); // GET
						obj.setSplitupNew(splitupListNew);
						obj.setAgencyMonitoringBCAmount(obj.getTotalAmount());
						obj.setAgencyMonitoringTCAmount(obj.getTotalAmount());
					}
				} else {
					// Step 1: Check if data exists
					int count = jdbcTemplate.queryForObject(MDAAccountingUtil.CHECK_EXISTING_AGENCY_MONITORING,
							new Object[] { realMonth, String.valueOf(year) }, Integer.class);

					// Step 2: Delete if exists
					if (count > 0) {
						jdbcTemplate.update(MDAAccountingUtil.DELETE_AGENCY_MONITORING, realMonth, String.valueOf(year));
					}

					// Step 3: Insert new data from function
					jdbcTemplate.update(MDAAccountingUtil.INSERT_AGENCY_MONITORING, realMonth, String.valueOf(year), agentCode, realMonth, year, monthYear, agentCode);

					// Step 4: Fetch new data into bean
					List<MDAAccountingDtlBean> splitupListNew1 = jdbcTemplate.query(
							MDAAccountingUtil.GET_AGENCY_MONITORING_LIST2, new Object[] { realMonth, String.valueOf(year), agentCode },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));
					
					lAgencyMonitoringList = jdbcTemplate.query(MDAAccountingUtil.GET_AGENCY_MONITORING_LIST3,
							new Object[] { realMonth, String.valueOf(year), agentCode },
							new BeanPropertyRowMapper<>(MDAAccountingDtlBean.class));// GET
					for (MDAAccountingDtlBean obj : lAgencyMonitoringList) {
						obj.setSplitupNew(splitupListNew1);
						obj.setAgencyMonitoringBCAmount(obj.getTotalAmount());
						obj.setAgencyMonitoringTCAmount(obj.getTotalAmount());
					}
					
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgencyMonitoringList;
	}
	
	//ADDED BY GOKUL

	@Override
	public boolean entirePostpone(DisbursementAccountingBean objDAAccountingBean, String userId) {
		// TODO Auto-generated method stub
		String portCode = "";
		int nextmonth = 0;
		int nextyear = 0;
		boolean results = false;
		try{
			
			int polSeq = 0;
			if (objDAAccountingBean.getPortCode() != null && !objDAAccountingBean.getPortCode().trim().isEmpty() && objDAAccountingBean.getPortCode().indexOf("-") != -1) {
				String arr[] = objDAAccountingBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
		  if(objDAAccountingBean.getMonth()==12){
			  nextmonth = 1;
			  nextyear = objDAAccountingBean.getYear()+1;
		  }else{
			  nextmonth = objDAAccountingBean.getMonth() + 1;
			  nextyear = objDAAccountingBean.getYear();
		  }
		  
		  String Sava_DA_Count = "select count(*) from disbursement_accounting_hdr_postponed where supplier_code  = ? and voyage_id = ? and port_id = ? and port_sequence = ?";
		  
		  Integer countSava_DA_Count = jdbcTemplate.queryForObject(Sava_DA_Count, new Object[] { objDAAccountingBean.getSupplierCode(),objDAAccountingBean.getVoyageNo(),portCode,polSeq }, Integer.class);
		  
		  String Sava_DA_Count_Charge_Wise = " select count(*) from disbursement_accounting_hdr where supplier_code = ? and company_code = ? "
					+ " and month = ? and year = ? and voyage_id = ? and port_sequence = ? and port_id = ? and is_postponed = true and multipostpone_flag = '1' ";
		  
		  Integer countSava_DA_Count_Charge_Wise = 0;

		  
		  if(objDAAccountingBean.getMonth() == 1) {
			   countSava_DA_Count_Charge_Wise = jdbcTemplate
						.queryForObject(Sava_DA_Count_Charge_Wise,
								new Object[] { objDAAccountingBean.getSupplierCode(), objDAAccountingBean.getCompanyCode(), 12 ,
										objDAAccountingBean.getYear() - 1, objDAAccountingBean.getVoyageNo(), polSeq, portCode },
								Integer.class);
		  }else {
			   countSava_DA_Count_Charge_Wise = jdbcTemplate
						.queryForObject(Sava_DA_Count_Charge_Wise,
								new Object[] { objDAAccountingBean.getSupplierCode(), objDAAccountingBean.getCompanyCode(), objDAAccountingBean.getMonth() - 1,
										objDAAccountingBean.getYear(), objDAAccountingBean.getVoyageNo(), polSeq, portCode },
								Integer.class);
		  }
		  
		  if (countSava_DA_Count_Charge_Wise > 0) {

				String Sava_DA_Count_Charge_Wise_DA = " select distinct disbursement_code from disbursement_accounting_hdr where supplier_code = ? and company_code = ? "
						+ " and month = ? and year = ? and voyage_id = ? and port_sequence = ? and port_id = ? and is_postponed = true and multipostpone_flag = '1' ";
				
				int prevMonth, prevYear;
				
				if(objDAAccountingBean.getMonth() == 1) {
					prevMonth = 12;
					prevYear = objDAAccountingBean.getYear() - 1;
				} else {
					prevMonth = objDAAccountingBean.getMonth() - 1;
					prevYear = objDAAccountingBean.getYear();
				}

				String countSava_DA_Count_Charge_Wise_DA = jdbcTemplate
						.queryForObject(Sava_DA_Count_Charge_Wise_DA,
								new Object[] { objDAAccountingBean.getSupplierCode(), objDAAccountingBean.getCompanyCode(), prevMonth,
										prevYear, objDAAccountingBean.getVoyageNo(), polSeq, portCode },
								String.class);

				jdbcTemplate.update(MDAAccountingUtil.UPDATE_POSTPONE_FLAG_STATUS, countSava_DA_Count_Charge_Wise_DA);

			} else {
		  
		  if(countSava_DA_Count > 0) {
			//  jdbcTemplate.update(MDAAccountingUtil.DELETE_DA_ENTIRE_POSTPONE, objDAAccountingBean.getSupplierCode(),objDAAccountingBean.getVoyageNo());
			  
			  jdbcTemplate.update(
						MDAAccountingUtil.SAVE_DA_ENTIRE_POSTPONE,
						new Object[] { nextmonth, nextyear,  objDAAccountingBean.getMonth(), objDAAccountingBean.getYear(), objDAAccountingBean.getVoyageNo(), portCode, polSeq, objDAAccountingBean.getSupplierCode(), objDAAccountingBean.getCompanyCode(), "P","2", userId  });  
		  }
			if(countSava_DA_Count==0) {
				jdbcTemplate.update(
						MDAAccountingUtil.SAVE_DA_ENTIRE_POSTPONE,
						new Object[] { nextmonth, nextyear,  objDAAccountingBean.getMonth(), objDAAccountingBean.getYear(), objDAAccountingBean.getVoyageNo(), portCode, polSeq, objDAAccountingBean.getSupplierCode(), objDAAccountingBean.getCompanyCode(), "P","1", userId  });
				
			}
			
			}
			results = true;
			
		}catch(Exception e){
			e.getStackTrace();
			e.printStackTrace();
			results = false;
		}
		return results;
	}
	
	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	public String getInvoiceNoEx(String fullYear, String Location) {
		String invoiceNo = "";

		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "MPIA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "MPIA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_SI_NO, new Object[] { sIndex,sIndex,sIndexWithPer }, String.class);
		} else {
			String sIndex = "MPIA" + fullYear.substring(2);
			String sIndexWithPer = "MPIA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO, new Object[] { sIndex,sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}

	private boolean savePurchaseInvoiceCreditHeaderProcedureCall(MDAAccountingDtlBean objDisbursementInvoiceBean,String sInvoice,String invodate,String sMdaNo) {
		boolean isSuccess = false;
		/*Connection conn = null;*/
		/*try {*/
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);			
			objGeneralLedgerProcedureBean.setTransactionNo(sInvoice);
			
			objGeneralLedgerProcedureBean.setCurrencyCode("USD");
			objGeneralLedgerProcedureBean.setExchangeRate(1.00);			
			objGeneralLedgerProcedureBean.setBcAmount(objDisbursementInvoiceBean.getTotalAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objDisbursementInvoiceBean.getTotalAmount());
			
			objGeneralLedgerProcedureBean.setLedgerDate(invodate);
			objGeneralLedgerProcedureBean.setCompanyCode("C0028");
			objGeneralLedgerProcedureBean.setSubAccountCode("VGLO0005");
			objGeneralLedgerProcedureBean.setNarration(sMdaNo + "-Submitted" + "-AGENCY MONITORING INCOME");
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(null);
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(null);
			System.out.println("LEDGERdATE::::::::::::::::"+objGeneralLedgerProcedureBean.getLedgerDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"+CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1));
			
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());

			jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(),0, "INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(),CommonUtil.DISPLAY_DATE_FORMAT1),
					objGeneralLedgerProcedureBean.getRefNo()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		/*} catch (DataAccessException e) {
			
			isSuccess = false;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}*/

		return isSuccess;
	}

	//Added by Gokul
	@Override
	public MDAAccountingResultBean approveOtherCredit(MDAAccountingBean objMDAAccountingBean) {
		boolean isSuccess = false;
		int countCheck = 0;
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		try {
			String accounthead = objMDAAccountingBean.getAccountHeadCode();
			String shtdetails = objMDAAccountingBean.getShtDetails();
			String invoiceNos = "";
			MDAAccountingBean newbean = new MDAAccountingBean();
			
			System.out.println(MDAAccountingUtil.GET_MDA_HDR);
			
			newbean = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_MDA_HDR, new Object[] { objMDAAccountingBean.getSupplierCode(), objMDAAccountingBean.getMonth(),
					objMDAAccountingBean.getYear(), objMDAAccountingBean.getCompanyCode() }, new BeanPropertyRowMapper<>(MDAAccountingBean.class));

			
			
			objMDAAccountingBean.setMdaNo(newbean.getMdaNo());
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = objMDAAccountingBean.getApproveDate();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = objPurchaseInvoiceDAO.getLocationForCompany(objMDAAccountingBean.getCompanyCode());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA, new Object[] { objMDAAccountingBean.getMdaNo() });

			rows = jdbcTemplate.queryForList(MDAAccountingUtil.GET_MDA_DATA_OCR, new Object[] { objMDAAccountingBean.getMdaNo() });
			String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
			String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
			String AccountHead = objMDAAccountingBean.getOtherCreditDetail().get(0).getAccountHeadCode();
			
			int CreditSlno = 1;

			for (Map row : rows) {

				String creditNoteNo = generateCreditNoteNumberNew(location, objMDAAccountingBean.getApproveDate());
				for (MDAAccountingDtlBean bean : objMDAAccountingBean.getlOtherCreditlist()) {
				
					  if(bean.getOtherCreditsDescrption().equalsIgnoreCase(objMDAAccountingBean.getWeekNo())) {
						
						// ADDED BY SUNDAR FOR DUPLICATE COUNT FOR PCN

						String description = "%" + bean.getOtherCreditsDescrption().trim() + "%";
						  
//						String description = bean.getOtherCreditsDescrption().trim();

						countCheck = jdbcTemplate.queryForObject(MDAAccountingUtil.pcnCountDuplicateCheck,
								new Object[] { objMDAAccountingBean.getSupplierCode().trim(), checkNullData(row.get("company_code")), description.trim() }, Integer.class);

						if (countCheck > 0) {

							objMDAAccountingResultBean.setMessage("Already Approved!!");
							objMDAAccountingResultBean.setSuccess(false);

							return objMDAAccountingResultBean;

						} 
						else {
							
							int iCNHdr = jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteData,
									new Object[] { creditNoteNo, objMDAAccountingBean.getApproveDate(), objMDAAccountingBean.getSupplierCode(),
											checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(), null, checkNullData(row.get("mda_no"))+" / "+bean.getOtherCreditsDescrption()  ,
											checkNullData(row.get("company_code")), userId, "N", null,  bean.getOtherCreditsBCAmount(),
											bean.getOtherCreditsTCAmount(), mainAcctCode, mainSubGroupCode,
											AccountHead + " (" + checkNullData(row.get("mda_no")) + ")" });

							jdbcTemplate.queryForList(
									CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
									new Object[] { mainAcctCode, mainSubGroupCode, creditNoteNo, checkNullData(row.get("VENDOR_CURR_CODE")), bean.getExchangeRate(),
											 bean.getOtherCreditsTCAmount(), 0,  bean.getOtherCreditsBCAmount(), 0, "INSERT",
											CommonUtil.stringToSqlDate(objMDAAccountingBean.getApproveDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
											objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getSupplierCode(),
											AccountHead + " (" + checkNullData(row.get("mda_no")) + ")", null, null, null });
							
							
							// ADDED BY SUGAND - SUB ACCOUNT BASED CURRENCY AND EXG RATE LOGIC
							
							bean.setVendorCurrencyCode(checkNullData(row.get("VENDOR_CURR_CODE")));
							//double exgRate = checkDoubleData(row.get("currency_default"));
							double exgRate = bean.getExchangeRate();
							
							
							if(objMDAAccountingBean.getSubaccountHeadCode()!=null && !objMDAAccountingBean.getSubaccountHeadCode().equalsIgnoreCase("")){
								
								CommonUtilityBean objBean = new CommonUtilityBean();
								CommonUtilityBean objBeanExgRate = new CommonUtilityBean();
								
								if(objMDAAccountingBean.getVendorCurrencyCode()!=null && !objMDAAccountingBean.getVendorCurrencyCode().equalsIgnoreCase("")){
									// IF FRONT END VALUES ARE CAPTURED
									bean.setVendorCurrencyCode(objMDAAccountingBean.getVendorCurrencyCode());								
								if(objMDAAccountingBean.getExgRate()>0){
									exgRate = objMDAAccountingBean.getExgRate();
								}else{
									objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objMDAAccountingBean.getVendorCurrencyCode());
									exgRate = objBeanExgRate.getExchangeRate();
								}
										
										
										
										
										if(Math.abs(bean.getOtherCreditsBCAmount()) > 0){
										bean.setOtherCreditsTCAmount(exgRate*bean.getOtherCreditsBCAmount());	;
										}
										
									
									
								}else{
									
									// IF FRONT END VALUES ARE NOT CAPTURED
									
									objBean = objCommonUtilityDAO.getSupplierCurrency(objMDAAccountingBean.getSubaccountHeadCode());
									if(objBean.getCurrencyCode()!=null && !objBean.getCurrencyCode().equalsIgnoreCase("")){
										bean.setVendorCurrencyCode(objBean.getCurrencyCode());
										objBeanExgRate = objCommonUtilityDAO.getExchangeRateWithCurrency(objBean.getCurrencyCode());
										exgRate = objBeanExgRate.getExchangeRate();
										
										
										
										if(Math.abs(bean.getOtherCreditsBCAmount()) > 0){
										bean.setOtherCreditsTCAmount(exgRate*bean.getOtherCreditsBCAmount());	;
										}
										
									}
									
									
								}
								
								
								
								
								
							}
							
							for(MDAAccountingDtlBean bean1 : objMDAAccountingBean.getOtherCreditDetail()) {

							String NarrShtdet = "";
								if(bean.getShtDetails() != null && bean.getShtDetails() != "" && !bean.getShtDetails().equalsIgnoreCase("null")) {
									NarrShtdet = bean1.getNarration()+" / "+ bean.getShtDetails();
								}else {
									NarrShtdet = bean1.getNarration();
								}
								
							String vendorCurrency = "";
								if(bean1.getVendorCurrencyCode() != null && bean1.getVendorCurrencyCode() != "" && !bean1.getVendorCurrencyCode().equalsIgnoreCase("null")) {
									vendorCurrency = bean1.getVendorCurrencyCode();
								}else {
									vendorCurrency = bean.getVendorCurrencyCode();
								}
								String  vessel = "";
								String  sector = "";
								
								 String voyagecode = bean1.getVoyageNo();
								 
								 vessel = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_VESSEL, new Object[] { voyagecode }, String.class);
								 
								 sector = jdbcTemplate.queryForObject(MDAAccountingUtil.GET_SECTOR, new Object[] { voyagecode }, String.class);

							 jdbcTemplate.update(
									MDAAccountingUtil.saveCreditNoteDetailData,
									new Object[] { creditNoteNo, bean1.getAccountHeadCode(),bean1.getSubaccountHeadCode(), vendorCurrency,
											bean1.getExchangeRate(), bean1.getTcAmount(),NarrShtdet, bean1.getBcAmount(), CreditSlno,
											bean1.getAccountHeadCode().substring(0, 4), objMDAAccountingBean.getCompanyCode(), objMDAAccountingBean.getCompanyCode(),bean1.getVoyageNo(),vessel.trim(),sector.trim() });
		
							CreditSlno++;
							System.out.println(creditNoteNo);
						}
					}
						
					}
					
			}
		}
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMDAAccountingResultBean;
	}
	
//	@Override
//	public List<MDAAccountingBean> getMsaList() throws Exception {
//		List<MDAAccountingBean> msaList = new ArrayList<>();
//		try {
//			msaList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_STATUS_LIST, new BeanPropertyRowMapper<>(MDAAccountingBean.class));
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return msaList;
//	}
	
	@Override
	public MDAAccountingResultBean getMsaList() throws CustomException {
		MDAAccountingResultBean resultBean=new MDAAccountingResultBean();
		List<MDAAccountingBean> msaList = new ArrayList<>();
		
		try {
			
			msaList = jdbcTemplate.query(MDAAccountingUtil.GET_MDA_STATUS_LIST, new BeanPropertyRowMapper<>(MDAAccountingBean.class));
			
			resultBean.setDataList(msaList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public CommonUtilityBean approveAMF(MDAAccountingBean objMDAAccountingBean) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		boolean isSucc = false;
		boolean check = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			String estimateCode = "";
			String SectorCode = "";
			String VesselCode = "";
			String VesselOwner = "";
			String created_date = "";
			String companycode = "";
			String PortSeq = "";
			String Port = "";
			String OtherRemarks = "";
			boolean approval = false;
			String journalNumber = "";
			String refernceNo = "";
			int iJvDtlCount = 0;
			// String message = "";

			StringBuilder message = new StringBuilder();

			String drAccountHead = "", crAccountHead = "", crsubAcctCode = "", drSubAcctCode = "";
			boolean isJvHeader = true;

			Map<String, String> approvedVoyages = new HashMap<>();

			for (MDAAccountingDtlBean row : objMDAAccountingBean.getApproveList()) {
				check = false;
				
				int count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_HDR,
						new Object[] { row.getVoyage() }, Integer.class);

				PortSeq = row.getPortSeq();
				Port = row.getPort();

				if (count == 0) {
					estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery,
							String.class);
					String query = " set datestyle to DMY";
					jdbcTemplate.execute(query);

					int VoyageTPCheckCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_VOYAGE_TP_CHECK,
							new Object[] { row.getVoyage() }, Integer.class);

					if (VoyageTPCheckCount == 0) {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DATA, new Object[] {
								estimateCode, userId, row.getVoyage(), convertNullString(PortSeq), Port });
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DATA_TP,
								new Object[] { estimateCode, userId, row.getVoyage(), Long.parseLong(PortSeq), Port });
					}

				}

				VesselCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_VESSEL_CODE,
						new Object[] { row.getVoyage() }, String.class);

				SectorCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_SECTOR_CODE,

						new Object[] { row.getVoyage() }, String.class);

				VesselOwner = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.VOYAGE_OPERATOR,
						new Object[] { row.getVoyage() }, String.class);

				created_date = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.CREATED_DATE,
						new Object[] { row.getVoyage() }, String.class);

				companycode = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.COMPANY_CODE,
						new Object[] { row.getVoyage() }, String.class);

				estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,
						new Object[] { row.getVoyage() }, String.class);

				int slnoothercost = 0;

				int VoyageTPCheckCount = jdbcTemplate.queryForObject(
						"select count(*) from estimates_dtl where estimatecode='" + estimateCode + "'", Integer.class);

				if (VoyageTPCheckCount == 0) {
					slnoothercost = 0;
				} else {
					slnoothercost = jdbcTemplate.queryForObject(
							"select max(sl_no)+1 from estimates_dtl where estimatecode='" + estimateCode + "'",
							Integer.class);
				}

				int SlNo = slnoothercost;

				String query = " set datestyle to DMY";
				jdbcTemplate.execute(query);

				drAccountHead = "50010006";
				crAccountHead = "20050031";
				crsubAcctCode = crAccountHead.substring(0, 4);
				drSubAcctCode = drAccountHead.substring(0, 4);

				OtherRemarks = "NET AGENCY MONITORING FEE - " + row.getVoyage();

				String AgencyMonitoringFeeCheck = " select count(*) as count from estimates_dtl where costtype = 'Agency Monitoring Fee' and VOYAGE_CODE = ? and port = ? "
						+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

				Integer AgencyMonitoringFeeDuplicateCount = jdbcTemplate.queryForObject(AgencyMonitoringFeeCheck,
						new Object[] { row.getVoyage(), Port, Integer.parseInt(PortSeq) }, Integer.class);

				String AgencyMonitoringFeeCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050031' and journal_narration ilike '%AGENCY MONITORING FEE%' and journal_no ilike '%JVPR%' ";

				Integer AgencyMonitoringFeeJournalDuplicateCount = jdbcTemplate.queryForObject(
						AgencyMonitoringFeeCheckJournal,
						new Object[] { row.getVoyage().trim(), Port.trim(), PortSeq.trim() }, Integer.class);

				if (AgencyMonitoringFeeDuplicateCount == 0 && AgencyMonitoringFeeJournalDuplicateCount == 0) {
					
					String deleteExisting = "delete from estimates_dtl where costtype ='Agency Monitoring Fee' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

					jdbcTemplate.update(deleteExisting,
							new Object[] { estimateCode, row.getVoyage(), Port, Integer.parseInt(PortSeq) });
					
					jdbcTemplate.update(EstimatesQueryUtil.INSERT_EMIRATES_DETAIL_temp,
							new Object[] { estimateCode, "Agency Monitoring Fee", row.getTotalTues(),
									row.getTotalTues(), row.getTotalTues(), OtherRemarks, drAccountHead, SlNo, Port,
									crAccountHead, row.getVoyage(), Long.parseLong(PortSeq), null, null });

					jdbcTemplate.update(EstimatesQueryUtil.INSERT_EMIRATES_DETAIL_temp_msa,
							new Object[] { estimateCode, "Agency Monitoring Fee", row.getTotalTues(), OtherRemarks,
									SlNo, Port, row.getVoyage(), Long.parseLong(PortSeq), userId });

					check = true;
					
				} 

				if (check) {
					if (!approvedVoyages.containsKey(row.getVoyage())) {

						journalNumber = generateJournalNumber(companycode, objMDAAccountingBean, created_date);
						approvedVoyages.put(row.getVoyage(), journalNumber);

						// System.out.println("journalNo=> " + journalNumber);
						refernceNo = getRefernceNo(companycode, journalNumber);

						String jvdate = "";
						if (objMDAAccountingBean.getJvDate() != null) {
							jvdate = objMDAAccountingBean.getJvDate();
						} else {
							DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							Date date = new Date();
							// System.out.println(dateFormat.format(date));
							String strDate = dateFormat.format(date);

							jvdate = strDate;

						}
						objMDAAccountingBean.setJvDate(jvdate);
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNumber, objMDAAccountingBean.getJvDate(),
										"Estimate accounting- " + row.getVoyage(), "M001", companycode, refernceNo,
										userId });
						iJvDtlCount = 1;

						// message+=row.getVoyage()+"-"+ journalNumber+"\n";

						message.append(row.getVoyage()).append(" - ").append(journalNumber).append("\n");

					} else {
						journalNumber = approvedVoyages.get(row.getVoyage());
						refernceNo = getRefernceNo(companycode, journalNumber);
						iJvDtlCount = jdbcTemplate.queryForObject(
								"select max(sl_no) + 1 from journalvoucher_dtl jd where jd.journal_no = ?",
								new Object[] { journalNumber }, Integer.class);
					}

					if (crAccountHead.equalsIgnoreCase("20050031")) {
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, drAccountHead, "USD", 1, row.getTotalTues(), 0,
										OtherRemarks, null, row.getVoyage(), VesselCode, SectorCode,
										drAccountHead.substring(0, 4), row.getTotalTues(), 0, iJvDtlCount, null, null,
										Port, null, null, null, null, null, companycode, null, null, null,
										Long.parseLong(PortSeq), refernceNo, null, 0, null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, crAccountHead, "USD", 1, 0, row.getTotalTues(),
										OtherRemarks, null, row.getVoyage(), VesselCode, SectorCode,
										crAccountHead.substring(0, 4), 0, row.getTotalTues(), iJvDtlCount, null, null,
										Port, null, null, null, null, null, companycode, null, null, null,
										Long.parseLong(PortSeq), refernceNo, null, 0, null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "40020007", "USD", 1, 0, row.getTotalTues(),
										"NET AGENCY MONITORING INCOME - " + row.getVoyage(), null, row.getVoyage(),
										VesselCode, SectorCode, "4002", 0, row.getTotalTues(), iJvDtlCount, null, null,
										Port, null, null, null, null, null, "C0028", null, null, null,
										Long.parseLong(PortSeq), refernceNo, null, 0, null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "10090030", "USD", 1, row.getTotalTues(), 0,
										"NET AGENCY MONITORING INCOME - " + row.getVoyage(), null, row.getVoyage(),
										VesselCode, SectorCode, "1009", row.getTotalTues(), 0, iJvDtlCount, null, null,
										Port, null, null, null, null, null, "C0028", null, null, null,
										Long.parseLong(PortSeq), refernceNo, null, 0, null });
						iJvDtlCount++;
					}

					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY,
							new Object[] { journalNumber, row.getTotalTues(), estimateCode, SlNo });

					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_DTL_MSA_AMF,
							new Object[] { journalNumber, row.getTotalTues(), estimateCode, SlNo });

				}
			}
			responseBean.setMessage(message.toString());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return responseBean;
	}
	
	private String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	private String generateJournalNumber(String sCompanyCode, MDAAccountingBean objMDAAccountingBean, String created_date) {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
//			if (estObj.getCreated_date() != null) {
//
//				sCurrentYear = estObj.getCreated_date();
//			} else {
//				sCurrentYear = estObj.getJvDate();
//
//			}
			
			if (objMDAAccountingBean.getJvDate() != null) {

				sCurrentYear = objMDAAccountingBean.getJvDate();
			} else {
				sCurrentYear = created_date;

			}
			// sCurrentYear = "18";

			// System.out.println("BEFO=> " + sCurrentYear);
			sCurrentYear = sCurrentYear.substring(8);
			// System.out.println("AFT=> " + sCurrentYear);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private String convertNullString(String value) {
		if (!value.equals("null") && value != null) {
			value = value.trim();
		} else {
			value = "0.0";
		}
		return value;
	}
	
}