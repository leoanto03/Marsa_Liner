package com.feedertech.finance.invoice.invoicegenerate;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class InvoiceGenerateDAOImpl implements InvoiceGenerateDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	CommonUtilityService commonUtilityService;

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceGenerateDAOImpl.class);
	private static InvoiceGenerateDAOImpl instance;
	@Autowired
	DataSource dataSource;
	
	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceDAO;
	
	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;

	@Override
	public List<SelectivityBean> getInvoiceSectorList() throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSectorList);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("SECTOR_CODE").toString());
				objbean.setText(row.get("SECTOR_NAME").toString());
				sectorList.add(objbean);
			}
			return sectorList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<SelectivityBean> getInvoiceVesselList() throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> vesselList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVesselList);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				if(row.get("vessel_code") != null)
				objbean.setId(row.get("vessel_code").toString());
				if(row.get("vesselName") != null)
				objbean.setText(row.get("vesselName").toString());
				vesselList.add(objbean);
			}
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoiceDefaultVoyageList() throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> voyageList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVoyageDefaultList);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("voyage_id").toString());
				objbean.setText(row.get("voyage_id").toString());

				voyageList.add(objbean);
			}
			return voyageList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<SelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> voyageList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVoyageList, vesselcode);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("voyage_id").toString());
				objbean.setText(row.get("voyage_id").toString());

				voyageList.add(objbean);
			}
			return voyageList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoicePolList(String voyageId,InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
			String portList=userDetails.getUserPortStr();
			
			List<Map<String, Object>> rows;
			
			if(userDetails.isAgent())
			
			{
				invoiceGenerateResultBean.setAgent(true);
				String Query= "SELECT DISTINCT POL,PORT_SEQUENCE FROM LOADING_SUMMARY  where voyage_id = '" + voyageId + "'  AND pol in(" + portList + ") order by PORT_SEQUENCE";

				 rows = jdbcTemplate.queryForList(Query);
			}
			else
			{
				 rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPollist, voyageId);

			}
			List polList = new ArrayList();
			String polseqc, polc, concat;
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				polseqc = row.get("POL").toString();
				polc = row.get("PORT_SEQUENCE").toString();
				concat = polseqc + '-' + polc;
				objbean.setId(concat);
				objbean.setText(concat);

				polList.add(objbean);
			}
			return polList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List podList = new ArrayList();
			String podseqc, podc, concat;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPodlist, voyageId);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				podseqc = row.get("POD").toString();
				podc = row.get("POD_SEQ").toString();
				concat = podseqc + '-' + podc;
				objbean.setId(concat);
				objbean.setText(concat);

				podList.add(objbean);
			}
			return podList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List slotList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotlist, voyageId);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("Slot_Ac").toString());
				objbean.setText(row.get("mlo_short_name").toString());
				slotList.add(objbean);
			}
			return slotList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List customerList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcustomerlist, voyageId);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("mlo_short_name").toString());
				objbean.setText(row.get("mlo_short_name").toString());
				customerList.add(objbean);
			}
			return customerList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<InvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException {
		List<InvoiceGenerateBean> countryForInvoicePaymentList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			countryForInvoicePaymentList = jdbcTemplate.query(InvoiceGenerateQuery.selectCountryforpaymentterms,new BeanPropertyRowMapper<>(InvoiceGenerateBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return countryForInvoicePaymentList;
	}

	@Override
	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanycode, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}

	@Override
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanycode_by_voyage, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("company_wise").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}	
	
	@Override
	public String getVesselName(String vesselCode) throws CustomException {
		String vesselName = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVesselName, vesselCode);
			for (Map<String, Object> row : rows) {
				vesselName = row.get("vessel_name").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return vesselName;
	}

	@Override
	public String getTaxStatuse(String voyageId) throws CustomException {
		String taxStatus = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getTaxStatus, voyageId);
			if (rows != null) {
				taxStatus = "Y";
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return taxStatus;
	}

	@Override
	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException {
		int whereappend = 0;
		String blnoquery = null;
		if (viewlist.getVoyageId() != null && !viewlist.getVoyageId().isEmpty()) {
			blnoquery = InvoiceGenerateQuery.blnolistquery + " where a.voyage='" + viewlist.getVoyageId().trim() + "'";
			whereappend = 1;
		}

		if (viewlist.getCustomer() != null && !viewlist.getCustomer().isEmpty()) {
			if (whereappend == 1) {
				blnoquery = blnoquery + " and a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 2;
			} else {

				blnoquery = InvoiceGenerateQuery.blnolistquery + " where a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 3;
			}
		}

		if (viewlist.getSlot() != null && !viewlist.getSlot().isEmpty()) {

			if (whereappend == 2) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 3) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 1) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else {
				blnoquery = blnoquery + " where a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			}

		}
		System.out.println("Invoice BL query start-"+viewlist.getVoyageId().trim() +System.currentTimeMillis());
		ArrayList billnoList = getBillNoList(blnoquery, viewlist,mode);
		System.out.println("Invoice Bl query end-"+viewlist.getVoyageId().trim() +System.currentTimeMillis());
		ArrayList viewlistpage = getQuotationList(billnoList, viewlist);
		System.out.println("Invoice quote query end-" +viewlist.getVoyageId().trim() +System.currentTimeMillis());
		return viewlistpage;
	}

	private ArrayList getBillNoList(String blnoquery, InvoiceGenerationValue invoiceGenerateVal,String mode) {


		ArrayList<String> billNoList = new ArrayList();
		try {
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			String userId = userDetails.getUserId();
			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
					blnoquery = blnoquery + " and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' "
							+ " and c.pod||'-'||trim(c.POD_SEQ)='" + invoiceGenerateVal.getPod().trim() + "'";
				} else {
					blnoquery = blnoquery + "  and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' ";
				}
			} else if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				blnoquery = blnoquery + " and a.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPol().length() - 2) + "'";
			}

			blnoquery = blnoquery + "  and a.slot_ac='BA1000' and a.bl_no not in (select bl_no from singleinvoice_bl_dtl) " +
					" and a.bl_no  not in (select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Not to be Invoiced%'   " +
					" union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Dead Freight%' " +
					" union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'JV Loading%' " +
					" union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'T/S Loading%' " +
					" union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Swap Loading%' ) " +
					" and a.BL_NO=b.BL_NO and b.LOADING_NO=c.LOADING_ID and c.no_of_teus > 0 "
					+ " and null_or_empty(c.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(c.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
//					+ " and (case when a.sector='UAE-UMQ' and a.mlo='C00301' then (c.special='SWAP' or c.billing_terms='SWAP') else c.special!='SWAP' and c.billing_terms!='SWAP' end ) "
//					+ "and c.LOADING_ID not in (select loading_id from loading_summary where special in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP') "
//					+ " or billing_terms in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP')) "
					+ " and (case when null_or_empty(c.remarks)=false then c.remarks not like '%LCA1%' else true end) and a.bl_no not in (select bl_no from (select dtl.invoice_no,crd.invoice,h.bl_no from proforma_invoice_request r "
					+ " left join proforma_invoice_bl_dtl dtl on dtl.bl_no = r.book_dtl_id "
					+ " left join loading_summary l on l.book_dtl_id = r.book_dtl_id "
					+ " left join bill_of_lading_hdr h on h.loading_no = l.loading_id "
					+ " left join cb_receipt_invoice_dtl_proforma crd on crd.invoice = dtl.invoice_no) t where bl_no is not null and invoice is null) ";
					

				/*if(!userId.equals("E108")){
					blnoquery = blnoquery + " and (a.mlo,c.pol,c.pod) not in(select mlo_id,pol,pod  from quotation, quotation_port_pair where quotation.quotation_no=quotation_port_pair.quotation_no and is_private='Y')";
				}*/
			if(!mode.isEmpty() && mode.equals("M")){
				blnoquery = blnoquery +  " and (case when a.sector='UAE-UMQ' and a.mlo='C00301' and (null_or_empty(c.special,'')='SWAP' or null_or_empty(c.billing_terms,'')='SWAP') and a.bl_no not in(select quotation_no from generalinvoice_hdr  where null_or_empty(quotation_no)=false ) then true else null_or_empty(c.special,'')!='SWAP' and null_or_empty(c.billing_terms,'')!='SWAP' end) ";
			}
			if(!mode.isEmpty() && mode.equals("A")){
				blnoquery = blnoquery + "  and null_or_empty(c.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(c.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP')  "
						+ " and (a.bl_no not in (select replace(bl_no,'R','') from singleinvoice_bl_dtl  where bl_no like '%R%'  union select replace(bl_no,'A','') from singleinvoice_bl_dtl  where bl_no like '%A%') ) "
						+ "and (c.LOADING_ID not in (select unnest(string_to_array(string_agg(loading_restrict,','), ',')) from exclude_voyage_inv_automation where loading_restrict !='' and loading_restrict is not null )) "
						+ "and ((c.voyage_id,c.subslot) not in(select voyage,subslot from exclude_voyage_inv_automation where voyage!='' and voyage is not null and subslot !='' and subslot is not null)) "
						+ "and ((c.voyage_id,c.pol) not in(select voyage,pol from exclude_voyage_inv_automation where voyage!='' and voyage is not null and pol !='' and pol is not null))"
						+ "and ((select count(*) from (select invoice_no   from correction_advise  where invoice_no is not null and invoice_no!='' and fc_advise_no in(select fc_advise_no from correction_advise_detail where  ref_loading_id = c.loading_id))a)=0) "
						+ " and (c.LOADING_ID not in ( select loading_id from loading_summary  where ( r20 +r40 )>0 and voyage_id in(select voyage_id  from voyage where  sector_id in('GALEX','CIX') ) )) " ;
			}
			
			blnoquery = blnoquery +" and  ((select count(*) from (select loading_no from correction_advise where (status  ='W' or status='PA') and loading_no= c.loading_id)at)=0) "
					+ "and ((a.sector,a.mlo,c.pol) not in(select 'CCG SERVICE'::text,'C00982'::text,'INIXY'::text) ) "
					+ " and case when ((a.sector,a.mlo,c.fpod) in(select 'CCG SERVICE'::text,'C00982'::text,'INIXY'::text) ) and ( (c.m20+c.m40+c.m45)>0 ) then false else true end " 
			+ " and case when (a.sector='CCG SERVICE' and c.pod<>c.fpod and get_port_iso(c.pod) in ('INCOK','LKCMB') ) then get_sailing_date(c.voyage_id,c.pod,c.pod_seq)::date<=now()::date else true end "
			+ " and case when ((c.pol='VNITC' or c.pol='VNCMT') and c.pod<>c.fpod) then get_ts_assign_status(c.LOADING_ID)='Y' else true end"
			+ " and (split_part(c.voyage_id, '-', 1) not in (select distinct vessel from exclude_voyage_inv_automation where vessel!='' and vessel is not null)) "
			+ " order by c.PORT_SEQUENCE,a.POD,a.MLO ";
			
			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(blnoquery);
			
			System.out.println("blnoquery ==> "+blnoquery);

			for (Map<String, Object> row : rows) {
				billNoList.add(row.get("billno").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return billNoList;
	}

	private ArrayList getQuotationList(ArrayList billnoList, InvoiceGenerationValue invoiceGenerateVal) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList showlist = new ArrayList();
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		String subslotCodeCheck = "C00312";
		String subslotNameCheck = "BTL";
		ArrayList retlist = new ArrayList();
		List<Map<String, Object>> resultOneoff;
		List<Map<String, Object>> result;
		
		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = new Date();
			Date boxDate = df.parse("23/12/2017");
			
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;

		//	String oneOffTeusCond="";
			
			for (int i = 0; i < billnoList.size(); i++) {
//				System.out.println(billnoList.get(i).toString());
				Boolean groupInvoice = false;
				 
				//13-04-2017 -- anandh
				/*String polrestrict = "";
				String podrestrict = "";
				
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList(InvoiceGenerateQuery.getBillDetail, billnoList.get(i).toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
				}*/
				
				String polrestrict = "";
				String podrestrict = "";
				String mloRestrict = "";
				String fpodrestrict = "";
				String billingTerms = "",slShipment="";
				String specialTerm = getSpecialTerm(billnoList.get(i).toString());
				String subSlotOFLoading = gettingSubSlotOFLoading(billnoList.get(i).toString());
//				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//				String location = userDetails.getCompanyCode();
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD,mlo  FROM BILL_OF_LADING_HDR WHERE BL_NO = ?",billnoList.get(i).toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
					mloRestrict = (String) row1.get("mlo");
				}
				
				String sailingDate = new String();
				List<Map<String, Object>> loadDetails = jdbcTemplate.queryForList("select to_char(sailing_dt,'dd/mm/yyyy') as sailingDate,null_or_empty(billing_terms,'') as billingTerms,null_or_empty(shipment,'') as shipment from loading_summary where loading_id in ("
							 +"	select loading_no from bill_of_lading_hdr where bl_no=?)",billnoList.get(i).toString().toUpperCase());
				for (Map<String, Object> row1 : loadDetails) {
					sailingDate = (String) row1.get("sailingDate");
					billingTerms = (String) row1.get("billingTerms");
					slShipment = (String) row1.get("shipment");
				}
				
//				String sailingDate = jdbcTemplate.queryForObject(
//						"select to_char(sailing_dt,'dd/mm/yyyy') from loading_summary where loading_id in ("
//							 +"	select loading_no from bill_of_lading_hdr where bl_no=?)",new Object[] {billnoList.get(i).toString().toUpperCase()}, String.class);
				 
				sailDate = df.parse(sailingDate);
				List<Map<String, Object>> polPod = gettingPortOFLoading(billnoList.get(i).toString());
				String blPol = polPod.get(0).get("pol").toString();
				String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{polPod.get(0).get("pol").toString()},String.class);
				String blPod = polPod.get(0).get("pod").toString();
				String blFpod = polPod.get(0).get("fpod").toString();
				String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{billnoList.get(i).toString().toUpperCase()},String.class);
				
//				boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
				boolean isIsoBased = true;

				
				/////to check either POL or POd based ISO
				if(isIsoBased==false){
					isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
				}
				boolean checkOneOffGrouping = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_loading_oneoff_group,new Object[]{ billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase() },Boolean.class);
				
				if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					if(mloRestrict.equals("C00207") ){
						////hmm customer check/////
						int hmmteus = 0;
						List<Map<String, Object>> hmmteusBl = jdbcTemplate.queryForList("select null_or_empty(sum(no_of_teus )::integer,0) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where L.WO_NO!='TBA' and (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.pod in('AEJE1','AEJE2','AEJE3','AEJE4') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'",billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase());
//						"select sum(no_of_teus ) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3') or l.pod in('AEJE1','AEJE2','AEJE3') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'";
						for (Map<String, Object> rw : hmmteusBl) {
							if(rw.get("tteus")!=null){
								hmmteus = (int) rw.get("tteus");								
							}
						}
				//		oneOffTeusCond = " and ( "+hmmteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer or b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer) ";
					} else if (checkOneOffGrouping && ( (specialTerm != null && !specialTerm.isEmpty() && specialTerm.equalsIgnoreCase("One-Off Rate") ) || 
							(billingTerms != null && !billingTerms.isEmpty() && billingTerms.equalsIgnoreCase("One-Off Rate") ) ) && blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")){
						int totteus = 0;
						List<Map<String, Object>> combineTeusBl = jdbcTemplate.queryForList("with a1 as ( "
								+ "	select ls.voyage_id ,ls.mlo ,ls.pol,ls.pod,ls.fpod,ls.wo_no ,ls.special ,ls.billing_terms ,ls.slot_code ,ls.subslot,ls.invoice_to,null_or_empty(ls.shipment,'FIFO') as shipment from loading_summary ls inner join bill_of_lading_hdr bl  on ls.loading_id=bl.loading_no  where bl.bl_no =? "
								+ " )"
								+ " select null_or_empty(sum(no_of_teus )::integer,0) tteus,string_agg(bl_no,',') blnoss from loading_summary l join a1 on  (l.voyage_id,l.mlo ,get_port_iso(l.pol),(l.pod),(l.fpod),null_or_empty(l.wo_no,'') ,null_or_empty(l.special,'') ,null_or_empty(l.billing_terms,'') ,l.slot_code ,l.subslot,null_or_empty(l.invoice_to,''),null_or_empty(l.shipment,'FIFO')) in (select a1.voyage_id ,a1.mlo ,get_port_iso(a1.pol),(a1.pod),(a1.fpod),null_or_empty(a1.wo_no,'') ,null_or_empty(a1.special,'') ,null_or_empty(a1.billing_terms,'') ,a1.slot_code ,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'FIFO') from a1)  inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where   (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =get_bl_voyage( ? ) "
								+ " and l.loading_id not in(select COALESCE(NULLIF(loading_id, ''), ref_loading_id) from correction_advise join correction_advise_detail using(fc_advise_no) where ((status  ='W' or status='PA') or ( status='A' and null_or_empty(invoice_no)=false)) )  ",billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase());
						for (Map<String, Object> rw : combineTeusBl) {
							if(rw.get("tteus")!=null){
								totteus = (int) rw.get("tteus");								
							}
						}
				//		oneOffTeusCond = " and ( "+totteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer ) ";
					}else{
				//		oneOffTeusCond = " and b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer ";						
					}
				}
				
				if( ( ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT")&&(blFpod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("WIS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("WIS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312") || subSlotOFLoading.equalsIgnoreCase("C01224") || subSlotOFLoading.equalsIgnoreCase("C01225")) && ((blPol.matches("INKRI")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INKRI")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.equalsIgnoreCase("CCG SERVICE")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && ((blPol.matches("INIXE")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INIXE")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.matches("IWCS|CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST")&& blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")&& blFpod.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && (  sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INVTZ")&& blFpod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT")&& blFpod.matches("INVTZ"))) ) || 
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INKRI")&&(blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4"))) || (blFpod.matches("INKRI")&&(blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")))) && sector.matches("CCG SERVICE|PIX2")) ) || (subSlotOFLoading.equalsIgnoreCase("C01289")) ){
					
					groupInvoice = true;
				}
				if(sailDate.compareTo(boxDate)>0 && subSlotOFLoading.equalsIgnoreCase("C00286")){
					subslotNameCheck = "BOX";
					subslotCodeCheck = "C00286";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01225")){
					subslotNameCheck = "XPF";
					subslotCodeCheck = "C01225";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01289")){
					subslotNameCheck = "FPL";
					subslotCodeCheck = "C01289";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01224")){
					subslotNameCheck = "TWF";
					subslotCodeCheck = "C01224";
				}
//				System.out.println("Subslot-"+subslotNameCheck+"--Code-"+subslotCodeCheck);
				/*String countEmtContQry = "select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and " 
										+" ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and "
										+" ls.loading_id = bh.loading_no and d20 = 0 and d40 = 0 and d45 = 0  and r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
										+" mh40 = 0 and dh40 = 0 and rh40 = 0 and di20 = 0 and di40 = 0	and (m20 !=0 or m40 !=0 or m45 !=0) "
										+" and bh.bl_no = ?";*/
				
				int oogcount = jdbcTemplate.queryForObject(
						"select count(*) from bill_of_lading_hdr where loading_no in ("
							 +"	select loading_id from loading_summary where (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )  +(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) =COALESCE(OOG20, 0)+COALESCE(OOG40, 0) and special in ('OOG'))"
							  + " and bl_no=?",new Object[] {billnoList.get(i).toString().toUpperCase()}, Integer.class);
				 
				
				String countEmtContQry = " select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and  "
				+" ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and" 
				+" ls.loading_id = bh.loading_no "
				//+ "and  r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
				//+" mh40 = 0 and dh40 = 0 and rh40 = 0 	and (m20 !=0 or m40 !=0 or m45 !=0 or d20 = 0 or d40 = 0 or d45 = 0 or di20 = 0 or di40 = 0 or di45 = 0) " 
				+" and bh.bl_no = ?";
				
				int countCont = 0;
				countCont = jdbcTemplate .queryForObject(countEmtContQry, new Object[]{ billnoList.get(i).toString().toUpperCase() },Integer.class);
				
				String ports = ""; 
				List<Map<String, Object>> portsInd;
				portsInd = jdbcTemplate.queryForList("select port_code as port from port_master where country_id = ?", "C0017");			
				for(Map<String, Object> port : portsInd){
					ports += (String) port.get("port")+"|";
				}
				
//				System.out.println("ports:=> "+ports.substring(0, ports.length()-1));
						
//				System.out.println(polrestrict+" "+podrestrict);
				/*if((CommonUtil.returnEmptyForNull(polrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") &&
					  CommonUtil.returnEmptyForNull(podrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") &&
				      CommonUtil.returnEmptyForNull(fpodrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) ){
				     System.out.println("UAE ports Restricted ....");
			    } else*/ if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")) && !(countCont>0) && !(sector.equalsIgnoreCase("IWCS"))){
//					System.out.println("indian ports with non-empty cntr");
				}else{
							
//						System.out.println("all ports also with indian ports with empty cntr generate invoice");
						String slot = gettingSlotName(billnoList.get(i).toString());
//						String subSlot = gettingSubSlotName(billnoList.get(i).toString());
						
//						String specialTerm = getSpecialTerm(billnoList.get(i).toString());
//						String ship = getShipment(billnoList.get(i).toString());
						String tsFlag = getTs(billnoList.get(i).toString());	
//						String onlySG_OOG = "false";
//						if(company.equals("C0003")){		
//						onlySG_OOG = checkSingaporeLoadingOnlyOOG(billnoList.get(i).toString());
//						}
						resultOneoff = new ArrayList<>();
						if (((specialTerm != null && !specialTerm.isEmpty()) || (billingTerms != null && !billingTerms.isEmpty()))
								&& (specialTerm.equalsIgnoreCase("One-Off Rate") || billingTerms.equalsIgnoreCase("One-Off Rate")) ) {
						if ("BA1000".equals(slot)) {
							
							//if ("BA1000".equals(subSlot)) {
							if(tsFlag.endsWith("1")){
							if(oogcount>0){
							//	resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery2+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

							}else{
						//		resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
 
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery2+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

							}
							
							}else{
					//		resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery3+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
						
							resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery3+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	

							}
							
							////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							//}
							
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck)  && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
							//}
	
							///////checking for FPL subslot/////
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") &&  groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
							/////
						} else {
							resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
						}
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && resultOneoff.size() == 0){
						
							if ("BA1000".equals(slot)) {
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
						
//						if(company.equals("C0003") && onlySG_OOG.equalsIgnoreCase("true")){
//							if ("BA1000".equals(slot)) {
//								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%' and c.quot_cont='OOG'", billnoList.get(i).toString().toUpperCase());
//							}
//						}
		 				
						if (resultOneoff.size() == 0) {
							if ("BA1000".equals(slot)) {
								if(tsFlag.endsWith("1")){
//									resultOneoff = jdbcTemplate.queryForList("select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
//											+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
//									
									
									resultOneoff = jdbcTemplate.queryForList("select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
											+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}else{
								
//									resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+" and a.QUOTATION_NO like '%QO%' "+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

									
									resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+" and a.QUOTATION_NO like '%QO%' "+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}
								
								
							////checking for BTL & BOX subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
								
							////checking for XPF subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && groupInvoice){
									resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
									}
								/////end ////
								
							////checking for FPL subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck)  && subslotCodeCheck.equals("C01289") && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
							} else {
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
							}
							
							if("BA1000".equals(slot) &&  ( (polrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") || podrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|CNSHK|CNNSA|VNSGN|VNCMT|VNITC")) 
									|| ( (polrestrict.toUpperCase().matches("DEHAM|NLRTM") && podrestrict.toUpperCase().matches("KRPUS") && slShipment.equalsIgnoreCase("CY/TK") ) || 
											(polrestrict.toUpperCase().matches("KRPUS") && podrestrict.toUpperCase().matches("DEHAM|NLRTM") && slShipment.equalsIgnoreCase("CY/TK")  ) ) 
									|| (((polrestrict.toUpperCase().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") && podrestrict.toUpperCase().matches("SOBBO")) || (polrestrict.toUpperCase().matches("SOBBO") && podrestrict.toUpperCase().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF"))) && (slShipment.equalsIgnoreCase("FI/CY") || slShipment.equalsIgnoreCase("FICY")))
									|| ((polrestrict.toUpperCase().matches("AEJE1|AEJE2|AEJE3|AEJE4") && podrestrict.toUpperCase().matches("PSA") )  && (slShipment.equalsIgnoreCase("FI/CY") || slShipment.equalsIgnoreCase("FICY"))) ) )
							
							{
								//	resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery4_NEW+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
	
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery4_NEW+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								
									//resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery4+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
							if(billingTerms.equalsIgnoreCase("VESSEL SKIPPING") || specialTerm.equalsIgnoreCase("VESSEL SKIPPING")){
								////added this condition to pick one off quotes of QO if loading is also one off///
//								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
							if(specialTerm.matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
								////added this condition to pick one off quotes of QO if loading is also one off///
								
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

							//	resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
						}
						
						
						if (resultOneoff.size() == 0  && ( !specialTerm.equalsIgnoreCase("One-Off Rate") && !billingTerms.equalsIgnoreCase("One-Off Rate") ) ) {
		
						if ("BA1000".equals(slot)) {
							result = new ArrayList<>();
							
							//if ("BA1000".equals(subSlot)) {
							if(tsFlag.endsWith("1")){	
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery2, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery3, billnoList.get(i).toString().toUpperCase());	
							}
							//}
						////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")   && groupInvoice){
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && groupInvoice){
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for FPL subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289")  && groupInvoice){
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						} else {
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
						}
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && result.size() == 0){
						
							if ("BA1000".equals(slot)) {
								
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerySinTs, billnoList.get(i).toString().toUpperCase());
								
								if (result.size() == 0) {
								
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerySin, billnoList.get(i).toString().toUpperCase());
								
								}
							}	
							
						}
						
						if (result.size() == 0) {
							
							if ("BA1000".equals(slot)) {
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, billnoList.get(i).toString().toUpperCase());
							} else {
								result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
							}
							
						}
						
						}else{
						
							result = resultOneoff;
							
						}
						
						if (result.size() > 0) {
//							if(sector.matches("BMS|JJS|UAE-UMQ") && (blPol.contains("JEA") || blFpod.contains("JEA") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (blPol.matches("JCT|CICT|SAGT") || blFpod.matches("JCT|CICT|SAGT") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("GALEX|CISC|CSC") && (blPol.matches("MYPKL|MYPKG") || blFpod.matches("MYPKL|MYPKG") ) ){
//								isIsoBased = true;
//							}
							String tempBl1 = "";
							String tempBl2 = "";
										
						//////picking non imco quote for non imco loadings with POL or POD as HAMAD////
							if( (polrestrict.matches("QAHMD") || podrestrict.matches("QAHMD") || fpodrestrict.matches("QAHMD")) && !groupInvoice){
								Boolean checkImco = false;
								checkImco = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_imco,new Object[]{billnoList.get(i).toString()},Boolean.class);									
								if(result.size()>1 && !checkImco){
									String quotNoList = "";
									String quotNoIMCOList = "";
									for (Map<String, Object> row : result) {
										quotNoList = quotNoList.isEmpty() ? (String) row.get("QUOTATION_NO") : quotNoList+","+(String) row.get("QUOTATION_NO");
									}
									/////////getting imco containing quotes/////////
									List<Map<String, Object>> rowss = null;
									rowss = jdbcTemplate.queryForList(InvoiceGenerateQuery.get_imco_quote_list, billnoList.get(i).toString(),quotNoList);
									if( (rowss==null || rowss.size()==0) && isIsoBased){
										rowss = jdbcTemplate.queryForList(InvoiceGenerateQuery.get_imco_quote_list_iso, billnoList.get(i).toString(),quotNoList);										
									}

									for (Map<String, Object> ro : rowss) {
										quotNoIMCOList = ro.get("quot").toString();
									}
//									quotNoIMCOList = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_imco_quote_list,new Object[]{billnoList.get(i).toString(),quotNoList},String.class);
									if(quotNoIMCOList!=null && !quotNoIMCOList.isEmpty()){
										String[] quotNoIMCOListArr = quotNoIMCOList.split(",");
//										Collections.reverse(result);
										//////removal of imco quote from quote list to get non imco quote list///
										List<Map<String, Object>> nonImco = new ArrayList<>();
										if(quotNoIMCOListArr!=null && quotNoIMCOListArr.length<result.size()){
											///checked count for - imco quotes are removed if only non imco quotes are present//////
											for(Map<String, Object> row : result){
												Boolean isAvailable = false;
													for(int z=0;z<quotNoIMCOListArr.length;z++){
														if(((String) row.get("QUOTATION_NO")).equals(quotNoIMCOListArr[z])){
															isAvailable =true;
															break;
														}
													}
													if(!isAvailable){
														nonImco.add(row);
													}
											}
											result = nonImco;
										}
									}
								}
							}
						//////end of picking non imco quote for non imco loadings with POL or POD as HAMAD////	
							boolean proformastatus = false;
							List<Map<String, Object>> rowsPI = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_PROFORMA_INV_QUOTATION, billnoList.get(i).toString());
							if (rowsPI.size()>0) {
								for (Map<String, Object> row : result) {
									if (row.get("QUOTATION_NO").toString().equalsIgnoreCase(rowsPI.get(0).get("QUOTATION_NO").toString())) {
										proformastatus = true;
									}
								}
								/*
								 * if (!proformastatus && result.size()>1) { int
								 * index = rowsPI.size() - 1;
								 * result.remove(index); }
								 */
							}
							
							for (Map<String, Object> row : result) {
								String quotno = (String) row.get("QUOTATION_NO");
								
								
								List<Map<String, Object>> rowsPQ = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_PROFORMA_INV_QUOTATION, billnoList.get(i).toString());
								for (Map<String, Object> row22 : rowsPQ) {
									if (row22.get("QUOTATION_NO").toString().equalsIgnoreCase(row.get("QUOTATION_NO").toString())) {
										quotno = row22.get("quotation_no").toString();
									}
								}
								
								String quotPayer = (String) row.get("shipper_id");
								int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?"
										,new Object[] {quotno,invoiceGenerateVal.getVoyageId()}, Integer.class);
								InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billnoList.get(i).toString(),quotPayer);
								if(company.equals("C0003")){
								if(oogcount>0){
									
									
									if(oogquotation==0){
										invoiceGenVal=null;
									}
									
									}else{
										if(oogquotation>0){
											invoiceGenVal=null;
										}
									}
								}
								//anandh
								if (invoiceGenVal != null) {
									
									tempBl2 = invoiceGenVal.getSubmitBlno();
									
									if(tempBl1.equals("")){
									tempBl1 = tempBl2;	
									invoiceGenVal.setMultiQuot("N");
									}else if(tempBl1.equals(tempBl2)){
										invoiceGenVal.setMultiQuot("Y");	
									}else{
										tempBl1 = tempBl2;
										invoiceGenVal.setMultiQuot("N");
									}
		
									showlist.add(invoiceGenVal);
									// /////////////////////////////Added code to be
									// checked///////////////////////////////////////////
									if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
										String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
										if (!"NoNeed".equals(imcoThcmsg)) {
											if ("".equals(imcoThc)) {
												imcoThc = imcoThcmsg;
											} else {
												imcoThc += "," + imcoThcmsg;
											}
										}
									}
		
									String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcomssg)) {
										if ("".equals(imcomsg)) {
											imcomsg = imcomssg;
										} else {
											imcomsg += "," + imcomssg;
										}
									}
		
									String slotlossalert = checkslotlossrate(invoiceGenVal);
									if (!"NoNeed".equals(slotlossalert)) {
										if ("".equals(slotlossmsg)) {
											slotlossmsg = slotlossalert;
										} else {
											slotlossmsg += "," + slotlossalert;
										}
									}
		
									if (!"".equals(imcomsg)) {
										passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
									}
									if (!"".equals(slotlossmsg)) {
										passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
									}
									if (!"".equals(imcoThc)) {
										passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
									}
		
									if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
										passmsg = passmsg1 + passmsg2 + passmsg3;
									}
		
								}
							}
						}
						
						//11.1.16
						
						else{
							
						String pol = "";
						String pod = "";
						
						List<Map<String, Object>> maps;
						maps = jdbcTemplate.queryForList(InvoiceGenerateQuery.getBillDetail, billnoList.get(i).toString().toUpperCase());
						
						for (Map<String, Object> row1 : maps) {
						pol = (String) row1.get("POL");
						pod = (String) row1.get("POD");
						}
						
						if(pol.matches("JA3|JEB") || pod.matches("JA3|JEB")){
						boolean isPolChange = false;
						
						if ("BA1000".equals(slot)) {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotlistPolChange, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotlistPodChange, billnoList.get(i).toString().toUpperCase());	
							}
							
						} else {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatechPol, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquerynonsimatechPod, billnoList.get(i).toString().toUpperCase());	
							}
		
						}
					
						for (Map<String, Object> row : result) {
							 
							String quotno = (String) row.get("QUOTATION_NO");
							
							List<Map<String, Object>> rowsPQ = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_PROFORMA_INV_QUOTATION, billnoList.get(i).toString());
							for (Map<String, Object> row22 : rowsPQ) {
								quotno = row22.get("quotation_no").toString();
							}
//							boolean isIsoBased =false;
							InvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billnoList.get(i).toString(), isPolChange,isIsoBased);
							int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'"
									,new Object[] {quotno}, Integer.class);
							if(company.equals("C0003")){
							if(oogcount>0){								
								if(oogquotation==0){
									invoiceGenVal=null;
								}								
								}else{
									if(oogquotation>0){
										invoiceGenVal=null;
									}
								}
							}
							if (invoiceGenVal != null) {
		
								//showlist.add(invoiceGenVal);
								// /////////////////////////////Added code to be
								// checked///////////////////////////////////////////
								if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
									String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcoThcmsg)) {
										if ("".equals(imcoThc)) {
											imcoThc = imcoThcmsg;
										} else {
											imcoThc += "," + imcoThcmsg;
										}
									}
								}
		
								String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
								if (!"NoNeed".equals(imcomssg)) {
									if ("".equals(imcomsg)) {
										imcomsg = imcomssg;
									} else {
										imcomsg += "," + imcomssg;
									}
								}
		
								String slotlossalert = checkslotlossrate(invoiceGenVal);
								if (!"NoNeed".equals(slotlossalert)) {
									if ("".equals(slotlossmsg)) {
										slotlossmsg = slotlossalert;
									} else {
										slotlossmsg += "," + slotlossalert;
									}
								}
		
								if (!"".equals(imcomsg)) {
									passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
								}
								if (!"".equals(slotlossmsg)) {
									passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
								}
								if (!"".equals(imcoThc)) {
									passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
								}
		
								if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
									passmsg = passmsg1 + passmsg2 + passmsg3;
								}
								
								invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
								invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());
														
								invoiceGenVal.setSubmitPol(pol);
								invoiceGenVal.setSubmitPod(pod);
								
								showlist.add(invoiceGenVal);
		
							}
						}
						
						}
					
						}	
						//
				}	// indian port
			}
			retlist.add(showlist);
			retlist.add(passmsg);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;

	}

	// //////////////getting slot name in quotation
	// list///////////////////////////////////

	private String gettingSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.selectslotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SLOT_AC").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String getBillingTerms(String blNo) {
		String billingTerms = new String();
		try{
			List<Map<String, Object>> loadDetails;
			loadDetails = jdbcTemplate.queryForList("select  null_or_empty(billing_terms,'') as billingTerms from loading_summary where loading_id in ("
					 +"	select loading_no from bill_of_lading_hdr where bl_no=?)", blNo.toUpperCase());
		
			for (Map<String, Object> row1 : loadDetails) {
				billingTerms = (String) row1.get("billingTerms");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return billingTerms;
	}
	
	private String gettingSubSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.selectSubSlotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SUBSLOT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String gettingSubSlotOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.select_SubSlotAC_loading, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("subslot").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private List<Map<String, Object>> gettingPortOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList("select pol,pod,fpod from loading_summary where loading_id in(select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
//			for (Map<String, Object> row : rows) {
//				slotname = row.get("subslot").toString();
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	
	private String getInvoiceToPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String payer = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_INVOICE_TO_PAYER, blno);

			for (Map<String, Object> row : rows) {
				
				if (row.get("invoice_to") != null) {
				payer = row.get("invoice_to").toString();
				}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return payer;
	}
	
	private String gettingSubSlotPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.selectPayerCode, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("PAYER_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	// New code added at 24.12.15

	private String getSpecialTerm(String blno) {

		List<Map<String, Object>> rows = null;
		String special = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return special;
	}
	
	private String getShipment(String blno) {

		List<Map<String, Object>> rows = null;
		String ship = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShipment, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SHIPMENT") != null)
					ship = row.get("SHIPMENT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ship;
	}
	
	private String getTs(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getTs, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("FLAG") != null)
					flag = row.get("FLAG").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private String checkSingaporeLoadingOnlyOOG(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.checkSingaporeLoadingOnlyOOG, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("check") != null)
					flag = row.get("check").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	//

	// ///////////////////getshowlist//////////////////////////////
	private InvoiceGenerateResultBean getShowList(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		InvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = InvoiceGenerateQuery.samplequery;
			String bboQuery=InvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			String flsSpecial = "";
			
//			String updateQuery = 
//				    "UPDATE quotation_port_pair " +
//				    "SET SHIPPER_ID = ? " +
//				    "WHERE quotation_no = ?";
//
//				jdbcTemplate.update(updateQuery, invoiceToPayer, quotno);
			
			//invoiceToPayer,quotPayer
			String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
			String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
//			System.out.println("bbo query=>"+bboQry);
//			System.out.println("not bbo query=>"+notBBOQry);
			/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
			
			//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
			String BTLQUERY = " select * from(with a as( "
					+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
					+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
					+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
					+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  l.remarks, l.invoice_to as shipper_id, vq.sector FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
					+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
					+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
					+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
					+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
					+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
					+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
					+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
					+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
					+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
					+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no and  " + " a.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)) tt";
//			System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
			
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID") == null ? "" : row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}
				
				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					flsSpecial = (String) row.get("SPECIAL");
				} else {
					flsSpecial="";
				}
				
				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
//				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//				else System.out.println("PAYER INACTIVE--===========");
//				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
				if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
						|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
						|| !(quotno.contains("QT")) ) 
						|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
							&& chkShipment && chkPyrAct>0    ){
					String blSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = true;
//					isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
					///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
//					 System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
					invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
					}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
					invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				} else {
					invoiceGenerateRes.setSubmitWoNo("");
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());
				try{
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_billing, row.get("quotation_no").toString(),invoiceGenerateRes.getSubmitSailingDate());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitQuotContainerType(row1.get("container_type").toString());
						invoiceGenerateRes.setSubmitQuotContainerTypeBilling(row1.get("container_type_billing").toString());
						invoiceGenerateRes.setQuoteCurrency(row1.get("currency").toString());
						invoiceGenerateRes.setSubmitQuotWoNo(row1.get("quote_wo_qo").toString());
						
						 if ("AED".equals(row1.get("currency").toString().trim())) {
						    invoiceGenerateRes.setQuoteCurrencyExRate("3.6725");
						}
						else
						{
							if (row1.get("value") != null) {
							    invoiceGenerateRes.setQuoteCurrencyExRate(row1.get("value").toString());
							}

						}
					}
//					invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
//					invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,new Object[]{row.get("quotation_no").toString()},String.class));

//					isTsJalAct = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
				}catch (Exception e) {
				    e.printStackTrace();
				}
				

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				String payCurrency = getPayerCurrency(Pyr);
				
				if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());
					}					
				}else{
					List<Map<String, Object>> rows2 = new ArrayList<Map<String,Object>>(); 
					if(invoiceGenerateRes.getSubmitPol().matches("VNITC|VNCMT") && row.get("fls_pod").toString().matches("VNITC|VNCMT") && !invoiceGenerateRes.getSubmitPod().equals(row.get("fls_pod").toString())) {
						rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate_VN_2ndleg_exrate,invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPayer());		
					}else {
						rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
					}
					for (Map<String, Object> row2 : rows2) {
	                    String exRate = "";
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						
						if(row2.get("round")!= null){
							exRate = row2.get("round").toString();
						}
	//anandh
						if (Pyr.equals("P00275")) {
							invoiceGenerateRes.setSubmitex_rate("3.685");
						}else if (Pyr.equals("P00046")) {
							invoiceGenerateRes.setSubmitex_rate("3.67");
						}else if (Pyr.equals("P01753")) {
							invoiceGenerateRes.setSubmitex_rate("3.67");
						}else if (Pyr.equals("P00290")) {
							invoiceGenerateRes.setSubmitex_rate("3.68");
						}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
							//'CMA' - C00167
							//'CMACGMPKL' - P01695
							invoiceGenerateRes.setSubmitex_rate("4.00");
						}else if(Pyr.matches("P04085|P00694")){
							invoiceGenerateRes.setSubmitex_rate("3.674");
						}else if (Pyr.equals("P04355")) {
							invoiceGenerateRes.setSubmitex_rate("3.6725");
						}
						else if ("AED".equals(row2.get("currency").toString().trim())) {
						    invoiceGenerateRes.setSubmitex_rate("3.6725");
						}
						else {
	
							invoiceGenerateRes.setSubmitex_rate(exRate);
	
						}
	
					}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				
				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//				int	vesselskpcount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//						isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
						invoiceGenerateRes.setTsJalAct(isTsJalAct);
					}
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				
//				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(payerEmail != null && !payerEmail.trim().isEmpty()){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

//				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////
				String blSectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
						&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
					msg = "pass";
				}
				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String cntaoTHCCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				String tankSurchargeCheck = "pass";
				String entryexitSurchargeCheck = "pass";
				String emptyThcCheck = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|BMT|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|BMT|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				/////shangaiTHC Check///////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
					
					}
				
				//////////Ningbo(CNNGB) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
					
					}
				
				//////////QINGDAO(CNTAO) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
							cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
							
				}
				
				//////////MESAIEED THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
							
				}
				
				////////// Vietnam(VNITC) THC check/////////
				if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
								|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
								|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

					vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
							invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

				}
						
				//////////PORT SUDAN THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
							
				}
						
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
				
			//// checked - SDPZU
				if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
					//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
				/*	emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
				} 
				
				//////////IMCO+OOG special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
					imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
					imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
				}
				//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL") || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
					flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
					flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
					flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
					flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
					flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
					flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
				}

				//////////TANK SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
					tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0077",isIsoBased);
				}

				//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
					entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
				}
				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					if(remarks != null && remarks.toLowerCase().contains("bundle")){
						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
							if(count >0){
							slotCheck="GREEN";
							}else{
								slotCheck="RED";
							}
						
					}else{
					 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"GREEN".equals(slotCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode(slotCheck);	
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
					}  if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
//					if (!"NoNeed".equals(odoCheck) && invgen) {
//						invoiceGenerateRes.setSubmitDisableMode("ODO");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} */ if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(emptyThcCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (!invoiceGenerateRes.getQuoteCurrency().equals("USD") && (invoiceGenerateRes.getQuoteCurrencyExRate()==null || invoiceGenerateRes.getQuoteCurrencyExRate().isEmpty()) ) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  
//					if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
//						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					} 
					if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }*/  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") && !invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") || invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			    //    }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){  
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            
						Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
			            
						Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
						
						if (!sailingDatePOLISOCheck && !sailingDateCheck) {
			            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}
			            ///HAP loading with WO should be invoiced against quotation with same WO number/// 
//			            if(invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && 
//			            		!invoiceGenerateRes.getSubmitWoNo().isEmpty() && !invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() && invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")<0  && !invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") 
//			            		&& (invoiceGenerateRes.getBlSector().matches("SPM|STS") && !invoiceGenerateRes.getSubmitWoNo().equals(invoiceGenerateRes.getSubmitQuotWoNo() )) ){
//			            	invoiceGenerateRes.setSubmitDisableMode("HAPWONOMISMATCHALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }
//			          if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
//				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//				        	
//				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            }
//				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            } 
//				        }
//			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//			        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//			        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//			        	
//			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
//			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            } 
//			        } 
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
			        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
			        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for CHINA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getFlsPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getFlsPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
				                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
				                } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK")  || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
		        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
		        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNITC ports with certain shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches("MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for CHINA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getFlsPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getFlsPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("CNNGB|CNSHA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA") && (invoiceGenerateRes.getSubmitPod().matches("PSA") && invoiceGenerateRes.getBookShip().equals("CY/CY")))){
			                	   /////to allow direct quotation only for CNSHA China ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
			                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
			                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(tankSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else{
							List<Map<String, Object>> altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									InvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
						Boolean checkHapWOGrpInv = false;
						if(isIsoBased){
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
							if(invoiceGenerateRes.getBlSector().matches("SPM|STS")) {
								List<Map<String, Object>> altrRows = new ArrayList<>();
								altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP_SPMSTS_INDVDL_INV(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo(),quotno));
								for (Map row1 : altrRows) {
									if (row1.get("bl_no") != null) {
										InvoiceGenerationValue invGenVal= invoiceGenerateVal;
										invGenVal.setPol("");
										invGenVal.setPod("");
										InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
										if(rsBean != null && rsBean.getCheckalt()==true){
											invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
											invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
											invgen = false;	
											break;										
										}
									}
								}
							}else {
							invoiceGenerateRes.setSubmitDisableMode("HAPGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
							}
						}else{
							List<Map<String, Object>> altrRows = new ArrayList<>();
							if(invoiceGenerateRes.getBlSector().matches("SPM|STS")) {
								altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP_SPMSTS_INDVDL_INV(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo(),quotno));
							}else {
								altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));								
							}
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									InvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					}
					if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
						Boolean checkHapWOGrpInv = false;
						if(isIsoBased){
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("GSLINECHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						} else {
							List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(invoiceGenerateVal.getVoyageId(),
									invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitMlo(), invoiceGenerateRes.getSubmitWoNo()));

							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									InvoiceGenerationValue invGenVal = invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"), quotPayer);
									if (rsBean.getCheckalt() == true) {
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;
										break;
									}
								}
							}
						}
					}
					String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{ invoiceGenerateRes.getSubmitPol() },String.class);
					if (invgen && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && (blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")  ) ) {
						Boolean checkOneOffGrpInv = false;
						if(isIsoBased){
							checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
						}else{
							checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
						}
						if(checkOneOffGrpInv!=null && checkOneOffGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("ONEOFFGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else {
							List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_ONEOFF(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno() ));
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									InvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					} 
					if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}

	//11.1.16 Start
	
	private InvoiceGenerateResultBean getShowListWithPortChange(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno, boolean polFlag,boolean isIsoBased) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;

		InvoiceGenerateResultBean invoiceGenerateRes = null;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; // old
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; // old
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG; // old
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT; // old

			String company = invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = "";
			    
			if(polFlag){
				query = query + InvoiceGenerateQuery.getQuotDetailsPortChange;	
			}else{
				query = query + InvoiceGenerateQuery.getQuotDetailsPodChange;	
			}
			
			query = query 
					+ " where a.quotation_no= ? and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no= ? ";
			
			
			if (!"select".equals(invoiceGenerateVal.getMlo())) {
				query =
					query + " and c.mlo='" + invoiceGenerateVal.getMlo() + "'";

			}

			if (!"select".equals(invoiceGenerateVal.getSlot())) {
				query =
					query
						+ " and c.slot_ac='"
						+ invoiceGenerateVal.getSlot()
						+ "'";
			}

		 
			query =
				query
					+ " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
			
			String queryforexecute = query;
//			System.out.println("SHOWLIST ==> "+queryforexecute);
			//String queryforexecute = filteringQuery(invoiceGenerateVal, query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			for (Map<String, Object> row : rows) {
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("to_char(b.SAILING_DT,'dd/mm/yyyy')").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getex_ratenew, invoiceGenerateRes.getSubmitPayer(),
						invoiceGenerateRes.getSubmitSailingDate());
				for (Map<String, Object> row2 : rows2) {

					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());

					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}else {

						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}

				}

				int	vesselskpcount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1") && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));

				if (row.get("SPECIAL") != null) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));

				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(),"",false,isIsoBased);

				/* Code added at 10.11.15 */
				String referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF,"",false,isIsoBased);

				String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO,"",false,isIsoBased);

				String oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG,"",false,isIsoBased);

				
				String ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT,"",false);

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					if(remarks != null && remarks.toLowerCase().contains("bundle")){
						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
							if(count >0){
							slotCheck="GREEN";
							}else{
								slotCheck="RED";
							}
						
					}else{
					 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}
					
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);

					String imcoThcCheck = "NoNeed";
					if (invoiceGenerateRes.getSubmitPol().matches("DOH|UMQ|ICT|IQS")
							|| invoiceGenerateRes.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
						imcoThcCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					}

					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg)) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(oogCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
					}else if (!"pass".equals(ricecargoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
					}
					 else if (!"GREEN".equals(slotCheck)) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoThcCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
					} else {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	
	
	//
	
	// //////////////////////////filtering
	// query////////////////////////////////////
	

	private String filteringQuery(InvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer,String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol||'-'||trim(b.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				query = query + " and c.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPod().indexOf("-")) + "'";
			}
			
			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C01349".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)
					|| "C00982".equals(subSlot)
					|| "C02340".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+"','"+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
				else if ("C01349".equals(subSlot)){
				     payer ="P03680";
			    }else if ("C00982".equals(subSlot)){
				     payer ="P00026";
			    }else if ("C02340".equals(subSlot)){
				     payer ="P04901";
			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and b.invoice_to in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and b.invoice_to='" +invoiceToPayer+ "'";
				
			}
//			else{
//				if(!quotPayer.equals("P00165")){
//					query = query + " and b.invoice_to='" +quotPayer+ "'";
//				}else{
//					query = query + " and b.invoice_to !='P00165'";	
//				}
//				
//			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
//			System.out.println("Test ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}

	// ///////////////////////get Mlo code and short name when it is not
	// explicitly given//////////////////////////////

	private InvoiceGenerateResultBean getMloCodeShortName(String blno) {
		List<Map<String, Object>> rows;
		String mloname = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();
		try {

			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setMlo(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortMlo(row.get("COMPANY_SHORT_NAME").toString());

			}
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setSetSlot(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortSlot(row.get("COMPANY_SHORT_NAME").toString());
			}

		} catch (Exception e) {
		}
		return invoiceRes;
	}

	private ArrayList getMloSlotcodeValue(String blno) {
		ArrayList mlocodeslotlist = new ArrayList();
		List<Map<String, Object>> rows;
		List<Map<String, Object>> rows1;
		String mloname = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();

		try {
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));
			}
			rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows1) {

				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlocodeslotlist;
	}

	@Override
	public synchronized ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId,
			String submitVesselName, String company, List list,String mode) throws CustomException {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList listofInvoice = new ArrayList();

		try {
			String avlblFlag = fetchingBlAvalStatusFlag(generateList.getSubmitBlno());
			String isMloSame = mloCompareBLwithQuots(generateList.getSubmitBlno(), generateList.getQuotationNo());
			if ("No".equals(avlblFlag)) {
				// if ("YES".equals(isMloSame)) {	
				
				
				//  13-04-2017 -- anandh	
//				System.out.println("Inv gen dao-"+generateList.getSubmitBlno()+"-"+generateList.getSubmitPod() + "-" +generateList.getSubmitPol()+"-" +generateList.getQuotationNo());
				String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{generateList.getSubmitBlno()},String.class);
				generateList.setSectorCode(sector);
				
				String polrestrict = "";
				String podrestrict = "";
				String fpodrestrict = "";
				
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?",generateList.getSubmitBlno().toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
				}
				//generateList.getSubmitPod()
				if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
					&& !(generateList.getSectorCode().equalsIgnoreCase("IWCS")) && generateList.getSubmitSubSlot().matches("SSFIND")){
					generateList.setSubmitPayer("P00026");//PSIM0001 - P00026	SIMA MARINE generateList.getSectorCode().equalsIgnoreCase("COASTAL")
				}
				
				
				InvoiceGenerationList listinvoice = showListOfInvoice(generateList, userId, submitVoyageId, submitVesselName, company,mode);

				listofInvoice.add(listinvoice);
				// }
			}

			// listofInvoice = findingContainerDiff(listofInvoice);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return listofInvoice;
	}
	
	@Override
	public synchronized ArrayList showBulkInvoice( InvoiceGenerationValue obj) throws CustomException {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList listofInvoice = new ArrayList();
		ArrayList list = new ArrayList();

		try {
			String bulkViewQuery = null;
			String polName = "";
			String podName = "";
			
			if (obj.getVoyageId() != null && !obj.getVoyageId().isEmpty()) {
				bulkViewQuery = InvoiceGenerateQuery.SEARCH_BULK_INVOICE + " and b.voyage='" + obj.getVoyageId().trim() + "'";
				
			}
			if (obj.getCustomer() != null && !obj.getCustomer().isEmpty()) {
					bulkViewQuery = bulkViewQuery + " and a.customer='" + obj.getMlo().trim().toUpperCase() + "'";
				
			}
			if (obj.getPol() != null && !obj.getPol().isEmpty()) {
				String pollist[] = getStringSplit1(obj.getPol());
				//polSequence = Integer.parseInt(pollist[0]);
				polName = pollist[0];
				
				
				String podlist[] = getStringSplit1(obj.getPod());
				//polSequence = Integer.parseInt(pollist[0]);
				podName = podlist[0];
				
				
				
				if (obj.getPod() != null && !obj.getPod().isEmpty()) {
					bulkViewQuery = bulkViewQuery + " and bl.pol='" + polName + "' "
							+ " and pod='" + podName + "'";
				} else {
					bulkViewQuery = bulkViewQuery + "  and bl.pol='" + polName + "' ";
				}
			} else if (obj.getPod() != null && !obj.getPod().isEmpty()) {
				bulkViewQuery = bulkViewQuery + " and a.pod='" + podName + "'";
			}
			
		bulkViewQuery += " order by a.created_dt desc) as temp ";
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(bulkViewQuery,
				new Object[] { obj.getUserId() });
		
		for (Map row : rows) {
			list = new ArrayList();
		    InvoiceGenerationList listinvoice = new InvoiceGenerationList();
		    listinvoice.setInvoiceNumber(row.get("invoice_no").toString().trim());
		    listinvoice.setSubmitShortMlo(row.get("customer").toString().trim());
		    listinvoice.setsubmitShortPayer(row.get("payerName").toString().trim());
		    listinvoice.setSubmitPol(row.get("pol").toString().trim());
		    listinvoice.setSubmitPod(row.get("pod").toString().trim());
		    listinvoice.setSubmitBlno(row.get("blno").toString().trim());
		    listinvoice.setQuotationNo(row.get("quotationNo").toString().trim());
		    listinvoice.setSailingDate(row.get("InvoiceDate").toString().trim());
		    list.add(listinvoice);
		    listofInvoice.add(list);
		
		}
		

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listofInvoice;
	}
	
	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}


	private ArrayList findingContainerDiff(ArrayList listofInvoice) {

		try {
			Iterator ite = listofInvoice.iterator();
			while (ite.hasNext()) {
				InvoiceGenerationValue listinvoice = (InvoiceGenerationValue) ite.next();
				// listinvoice.setContDiffFlag(invoiceDAO.fetchingContainerDiffFlag(listinvoice.getInvoiceNumber()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listofInvoice;
	}

	// ////////fetching status balance/////////////////
	public String fetchingBlAvalStatusFlag(String blno) {

//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String blavlflag = "No";
		try {
			List rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fetchingBlAvalStatusFlag, blno);
			if (rows.size() > 0) {
				blavlflag = "Yes";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blavlflag;
	}

	// /////////MLO CompareBL with Quots//////////////////////////////
	public String mloCompareBLwithQuots(String submitBlno, String submitQuotationNo) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String isMloSame = "No";
		try {
			List rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getmloCompareBLwithQuots, submitBlno, submitQuotationNo);
			if (rows.size() > 0) {
				isMloSame = "YES";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isMloSame;
	}

	public InvoiceGenerationList showListOfInvoice(InvoiceGenerationList invoiceval, String userId, String voyageid, String vesselname,
			String company,String mode) throws Exception {

//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		String userName = userDetails.getUsername();
		try {
			String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{invoiceval.getSubmitBlno()},String.class);

			InvoiceGenerateResultBean invoiceGenerateResultBean = null;
			String comapnyCode_mlo_master = getcompanyCode(invoiceval.getSubmitPayer());
			int invoicedBlCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_INVOICED_COUNT,new Object[]{invoiceval.getSubmitBlno(),invoiceval.getSubmitBlno(),voyageid },Integer.class);
			if(invoicedBlCount==0){
				
			//			String paymentCenterCntry = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {invoiceval.getSubmitPayer()}, String.class);
//			if(mode.equals("M") || ( mode.equals("A") && !paymentCenterCntry.equalsIgnoreCase("C0007"))){
				/////for automation except srilanka payment center country
	
			/*
			 * if (invoiceval.getCompanyCode().equalsIgnoreCase("C0001") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0002") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0003 ") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0004") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0005 ") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0006")) { //
			 * invoiceGenerateResultBean.setCode(invoiceval.getCompanyCode()); }
			 * else { //
			 * invoiceGenerateResultBean.setCode(comapnyCode_mlo_master); }
			 */
			
			
			/*Code added on 12.1.16*/
					
			if(invoiceval.getQuotPol() != null && !invoiceval.getQuotPol().equals("")){
			if(!invoiceval.getQuotPol().equals(invoiceval.getSubmitPol())){
				invoiceval.setSubmitPol(invoiceval.getQuotPol());
			}
			}
						
			if(invoiceval.getQuotPod() != null && !invoiceval.getQuotPod().equals("")){
			if(!invoiceval.getQuotPod().equals(invoiceval.getSubmitPod())){
				invoiceval.setSubmitPod(invoiceval.getQuotPod());
			}
			}			
			invoiceval.setSubmitVessel(vesselname);	
			/*End*/
			
			if ("No".equals(invoiceval.getsubmitDisableMode())) {
				String special = getSpecialTerm(invoiceval.getSubmitBlno());
				String billingTerms = getBillingTerms(invoiceval.getSubmitBlno());
				String total = getAmount(invoiceval, userId, company, true,mode);
				String JelPorts="'AEJE1','AEJE2','AEJE3','AEJE4'";
				String khalifaPort="'AEKLF'";
				String altrPol="";
				if (total != null && Double.parseDouble(total) > 0) {
					insertInvoice1(invoiceval, voyageid, vesselname,maxSlNo(invoiceval.getInvoiceNumber()));
				}
				
				
				
				/* CODE ADDED FOR GSLINE INVOICE ON 21.9.16 */
				
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C02375") ) {

					String woNo = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);

					if (woNo == null) {
						woNo = "";
					}

					if (!woNo.equals("")) {

						String pol = invoiceval.getSubmitPol();
						String pod = invoiceval.getSubmitPod();

						List<Map<String, Object>> altrRows = jdbcTemplate
								.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(voyageid, invoiceval.getSubmitBlno(), invoiceval.getSubmitMlo(), woNo));
						for (Map row : altrRows) {
							if (row.get("bl_no") != null) {
								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//								boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								boolean isIsoBased = true;
								
								/////to check either POL or POd based ISO
								if(isIsoBased==false){
									isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								}
								int quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);
								if(quoteCount==0 && isIsoBased ){
									quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR_ISO,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);				
								}
								
								if(quoteCount>0){
									invoiceval.setReversePol(row.get("pol").toString());
									invoiceval.setReversePod(row.get("fpod").toString());
									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
										updateInvoiceForCOMMON(invoiceval, userId,"GSLINE COMMON WO NO Group Invoice");
									}

								}

							}
						}

					}
				}
				
/* CODE ADDED FOR HAPAG INVOICE ON 21.9.16 */
				
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00234") ) {

					String woNo = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);

					if (woNo == null) {
						woNo = "";
					}

					if (!woNo.equals("")) {

						String pol = invoiceval.getSubmitPol();
						String pod = invoiceval.getSubmitPod();
						List<Map<String, Object>> altrRows = new ArrayList<>();
						if(sector.matches("SPM|STS")) {
							altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP_SPMSTS_INDVDL_INV(voyageid, invoiceval.getSubmitBlno(),   woNo,invoiceval.getQuotationNo()));
						}else if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) {
							altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(voyageid, invoiceval.getSubmitBlno(),   woNo));
						}
						
						for (Map row : altrRows) {
							if (row.get("bl_no") != null) {
								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//								boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								boolean isIsoBased = true;

								/////to check either POL or POd based ISO
								if(isIsoBased==false){
									isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								}
								int quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);
								if(quoteCount==0 && isIsoBased ){
									quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR_ISO,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);				
								}
								
								if(quoteCount>0){
									invoiceval.setReversePol(row.get("pol").toString());
									invoiceval.setReversePod(row.get("fpod").toString());
									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
										updateInvoiceForHAP(invoiceval, userId);
									}

								}

							}
						}

					}
				} 
				
				//////FOr HMM MLO based on wo group invoicing if POL/POD has JAL ports ////
				
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00207") &&
						(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).contains("JEA") || 
								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).contains("JEA")) ) {

					String woNo = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);

					if (woNo == null) {
						woNo = "";
					}

					if (!woNo.equals("")) {
						String pol = invoiceval.getSubmitPol();
						String pod = invoiceval.getSubmitPod();

						List<Map<String, Object>> altrRows = jdbcTemplate
								.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(voyageid, invoiceval.getSubmitBlno(), woNo));
						
						for (Map row : altrRows) {
							if (row.get("bl_no") != null) {
								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//								boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								
								boolean isIsoBased = true;

								
								/////to check either POL or POd based ISO
								if(isIsoBased==false){
									isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
								}
								
//								if(sector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("fpod").toString().contains("JEA") ) ){
//									isIsoBased = true;
//								}
//								if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("fpod").toString().matches("JCT|CICT|SAGT") ) ){
//									isIsoBased = true;
//								}
//								if(sector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("fpod").toString().matches("MYPKL|MYPKG") ) ){
//									isIsoBased = true;
//								}
								int quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);
								if(quoteCount==0 && isIsoBased ){
									quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR_ISO,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);				
								}
								if(quoteCount>0){
									invoiceval.setReversePol(row.get("pol").toString());
									invoiceval.setReversePod(row.get("fpod").toString());
									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
										updateInvoiceForCOMMON(invoiceval, userId,"HMM COMMON WO NO Group Invoice");
									}
								}else{/*
									List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
									for (Map<String, Object> row1 : result) {
										invoiceval.setQuotationNo((String) row1.get("QUOTATION_NO"));
										break;
									}
									invoiceval.setReversePol(row.get("pol").toString());
									invoiceval.setReversePod(row.get("pod").toString());
									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
										updateInvoiceForCOMMON(invoiceval, userId,"HMM COMMON WO NO Group Invoice");
									}
									jdbcTemplate.update("insert into invoice_of_bl_quote_map (invoice_no,bl_no,quotation_no) values(?,?,?)", invoiceval.getInvoiceNumber(), invoiceval.getReverseBlno(), invoiceval.getQuotationNo() );
								*/}
							}
						}
					}
				}
				
				
			//////FOr ONE OFF group invoicing if POL has JAL ports ////
				String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{invoiceval.getSubmitPol()},String.class);
							if(CommonUtil.returnEmptyForNull(blPolISO).matches("AEJEA|INNSA|INMUN|SAJED") && 
									(special.equalsIgnoreCase("One-Off Rate") || billingTerms.equalsIgnoreCase("One-Off Rate")) ) {

									String pol = invoiceval.getSubmitPol();
									String pod = invoiceval.getSubmitPod();

									List<Map<String, Object>> altrRows = jdbcTemplate
											.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_ONEOFF(voyageid, invoiceval.getSubmitBlno() ));
									
									for (Map row : altrRows) {
										if (row.get("bl_no") != null) {
											invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//											boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
											
											boolean isIsoBased = true;

											
											/////to check either POL or POd based ISO
											if(isIsoBased==false){
												isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
											}
											
											int quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);
											if(quoteCount==0 && isIsoBased ){
												quoteCount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR_ISO,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);				
											}
											if(quoteCount>0){
												invoiceval.setReversePol(row.get("pol").toString());
												invoiceval.setReversePod(row.get("fpod").toString());
												String altrTotal = getAmountBBO(invoiceval, userId, company, true);
												total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
												if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
													updateInvoiceForCOMMON(invoiceval, userId,"One Off Group Invoice");
												}
											}else{ 
												}
											}
										}
									}
				
				
				/* END */
				
				
				////start of GOA - CMB PORTS WITH BTL & BOX SUBSLOT IWCS service MULTI INVOICE//////
				////start of INCOK - CMB PORTS WITH BTL & BOX SUBSLOT IWCS service MULTI INVOICE//////
			////start of CMB - INCOK PORTS WITH BTL & BOX SUBSLOT CCG service MULTI INVOICE//////

				if( ( ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INMRM|INGOA|SAGT|JCT|CICT") && 
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INGOA|SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) || 
						((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) ||
								((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("CCG SERVICE") ) ||
										((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK") &&
												sector.equalsIgnoreCase("CCG SERVICE")) || 
										((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) &&
												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("WIS") ) || 
												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) && 
														(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
														sector.equalsIgnoreCase("WIS")) || 
												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) && 
														(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
														sector.equalsIgnoreCase("IWCS")) ||
														((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("TWF"))||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF"))) &&
																( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || 
																		(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")) ) &&
																		sector.equalsIgnoreCase("CCG SERVICE")) ||
																			((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
																					( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INIXE") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || 
																							(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INIXE") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")) ) &&
																							sector.matches("IWCS|CCG SERVICE")) ||
																								((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF"))
																										&& ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod())
																												.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && (  sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) || 
																												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF")) && ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol())
																														.matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ")))) || 
																															(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) &&
																																	( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
																																			(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) ) &&
																																			sector.matches("CCG SERVICE|PIX2")) ) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("FPL")) ){
					
					String pol=invoiceval.getSubmitPol();
					String pod=invoiceval.getSubmitPod();
					String polQuery="";
					String podQuery="";
					String[] revBl = invoiceval.getReverseBlno().split(",");
					for (String row : revBl) {
						if(row != null && !row.isEmpty()){
						invoiceval.setReverseBlno(row.toString().trim());
						
						List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
						String quotno = "";
						boolean isQuotMatch = true;
						
						for (Map<String, Object> row1 : result) {
						quotno = (String) row1.get("QUOTATION_NO");
						if(quotno.equals(invoiceval.getQuotationNo())){
							isQuotMatch = true;	
						}
						}
						
						if(isQuotMatch){
						
						invoiceval.setReversePol(invoiceval.getSubmitPol());
						invoiceval.setReversePod(invoiceval.getSubmitPod());
						String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
						if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
							updateInvoiceForBTL(invoiceval,userId);
						}
												
						}
						
						}
					}
					
					
									
				}
				////END OF GOA - CMB PORTS WITH BTL & BOX SUBSLOT MULTI INVOICE /////////////////
				
			////start of XPF SUBSLOT UAE-UMQ MULTI INVOICE//////

//							if( ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) && sector.equalsIgnoreCase("UAE-UMQ") &&
//									(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3")) ||
//									( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")))) || 
//									((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) &&
//											(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) ||
//													( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ"))))
//									 ){
//								
//								String pol=invoiceval.getSubmitPol();
//								String pod=invoiceval.getSubmitPod();
//								String[] revBl = invoiceval.getReverseBlno().split(",");
//								for (String row : revBl) {
//									if(row != null){
//									invoiceval.setReverseBlno(row.toString().trim());
//									
//									List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//									String quotno = "";
//									boolean isQuotMatch = true;
//									
//									for (Map<String, Object> row1 : result) {
//									quotno = (String) row1.get("QUOTATION_NO");
//									if(quotno.equals(invoiceval.getQuotationNo())){
//										isQuotMatch = true;	
//									}
//									}
//									
//									if(isQuotMatch){
//									
//									invoiceval.setReversePol(invoiceval.getSubmitPol());
//									invoiceval.setReversePod(invoiceval.getSubmitPod());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//									total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//									if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//										updateInvoiceForBTL(invoiceval,userId);
//									}
//															
//									}
//									
//									}
//								}
//								
//								
//												
//							}
							////END OF UAE-UMQ with XPF SUBSLOT MULTI INVOICE /////////////////
							
							////start of FPL SUBSLOT MULTI INVOICE//////

//							if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("FPL")   ){
//								
//								String pol=invoiceval.getSubmitPol();
//								String pod=invoiceval.getSubmitPod();
//								String[] revBl = invoiceval.getReverseBlno().split(",");
//								for (String row : revBl) {
//									if(row != null){
//									invoiceval.setReverseBlno(row.toString().trim());
//									
//									List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//									String quotno = "";
//									boolean isQuotMatch = true;
//									
//									for (Map<String, Object> row1 : result) {
//									quotno = (String) row1.get("QUOTATION_NO");
//									if(quotno.equals(invoiceval.getQuotationNo())){
//										isQuotMatch = true;	
//									}
//									}
//									
//									if(isQuotMatch){
//									
//									invoiceval.setReversePol(invoiceval.getSubmitPol());
//									invoiceval.setReversePod(invoiceval.getSubmitPod());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//									total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//									if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//										updateInvoiceForBTL(invoiceval,userId);
//									}
//															
//									}
//									
//									}
//								}
//								
//								
//												
//							}
							////END OF FPL SUBSLOT MULTI INVOICE /////////////////
							
//				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).equals("SOBBO")
//						){
//					String pol=invoiceval.getSubmitPol();
//					String pod=invoiceval.getSubmitPod();
//					
//					/*JEBEL ALI OR KHALIFA LOADING*/
//					
//					/*if(pol.matches("AEJE1|AEJE2|AEJE3")){
//						altrPol=khalifaPort;
//					}else if(pol.equalsIgnoreCase("AEKLF")){
//						altrPol=JelPorts;
//					}*/
//					List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER(voyageid,pol));
//					for (Map row : altrRows) {
//						if(row.get("bl_no") != null){
//						invoiceval.setReverseBlno(row.get("bl_no").toString().trim());	
//						invoiceval.setReversePol(row.get("pol").toString());
//						invoiceval.setReversePod(row.get("pod").toString());
//						String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//						if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//							updateInvoiceForBBO(invoiceval,userId);
//						}
//						}
//					}
//					/*REVERSE LOADING */
//					List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.REVERSE_BL_NUMBER,
//							new Object[] { voyageid });
//					for (Map row : rows) {
//						if(row.get("bl_no") != null){
//						invoiceval.setReverseBlno(row.get("bl_no").toString().trim());	
//						invoiceval.setReversePol(row.get("pol").toString());
//						invoiceval.setReversePod(row.get("pod").toString());
//						String total1 = getAmountBBO(invoiceval, userId, company, true);	
//						total	=""+(Double.parseDouble(total1)+Double.parseDouble(total));
//						if(!total1.isEmpty() && Double.parseDouble(total1)>0){
//							updateInvoiceForBBO(invoiceval,userId);
//						}
//						}
//					}
//					
//				}
				invoiceval.setInvoiceAmount(total);
				invoiceval.setCompanyCode(company);

//			}

			if (Double.parseDouble(invoiceval.getInvoiceAmount()) > 0) {
				System.out.println("final insert invoice");
				if(invoiceval.getSubmitShortMlo() .equals("HMM")){
					insertPendingPCSInvoiceList(invoiceval,userId);
				}
				insertInvoice2(invoiceval);

				insertInvoice3(invoiceval);

				insertInvoice4(invoiceval);
				
				slotMessageUpdate(voyageid,invoiceval.getSubmitBlno(),invoiceval.getInvoiceNumber());
				
				stackUsageAndTransDischarg(invoiceval.getSubmitBlno());				
				 
				//transPortCost(voyageid);
//				System.out.println("invoiceval.getQuotationNo()"+invoiceval.getQuotationNo());
				
				if(invoiceval.getQuotationNo().startsWith("QT")){
					revenuedata(invoiceval.getInvoiceNumber());
				}
				
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL") && 
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL")){
				insertGSTForInvoice(invoiceval,voyageid);
				}
				
				/*if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")){
				insertServiceTax(invoiceval,voyageid);
				}*/

				invoiceval.setCreatedBy(userId);
			}
		}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceval;
	}
	private int maxSlNo(String invoiceNo){
		int slNo=1;
		try{
			try{
			slNo=jdbcTemplate.queryForObject(InvoiceGenerateQuery.MAX_SL_NO,new Object[]{invoiceNo},Integer.class);
			slNo++;
			}catch(NullPointerException em){}
		}catch(Exception e){
			e.printStackTrace();
		}
		return slNo;
	}

	private String getcompanyCode(String payerCode) throws SQLException {
		String locationCode = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanyCode, payerCode);
			for (Map<String, Object> row : rows) {

				locationCode = row.get("PAYMENT_CENTER_COUNTRY").toString();
			}

		} catch (Exception e) {

		}
		return locationCode;
	}
	private String getAmountBBO(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax) throws SQLException {

		String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{listinvoice.getSubmitBlno()},String.class);

//		boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);
		
		boolean isIsoBased = true;

		
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);
		}
		
//		if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getReversePol().contains("JEA") || listinvoice.getReversePod().contains("JEA") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getReversePol().matches("JCT|CICT|SAGT") || listinvoice.getReversePod().matches("JCT|CICT|SAGT") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getReversePol().matches("MYPKL|MYPKG") || listinvoice.getReversePod().matches("MYPKL|MYPKG") ) ){
//			isIsoBased = true;
//		}
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),isIsoBased);

		listinvoice.setSectorCode(sector);
		
		String sectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{listinvoice.getSubmitBlno()},String.class);
		
		boolean isSectorQuot = false;
		
		ArrayList surchargeList = null;
				
				if(!phcPayer.equals("")){
					surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),"",false,isIsoBased);
				}else{
					surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),"",false,isIsoBased);	
				}		


				List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerTEUS, listinvoice.getSubmitBlno());
				Integer totBrkBULKCntQty =0;
				for (Map<String, Object> row : brkBulkQty) {
					totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
				}
				
		//surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod());
				
		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String special = getSpecialTerm(listinvoice.getReverseBlno());
		String billingTerms = getBillingTerms(listinvoice.getReverseBlno());
		
		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getReverseBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;
		
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
		String SURCHARGE_CODE_THC_QAMES = AccountsConstants.SURCHARGE_CODE_THC_MESAIEED;
		String SURCHARGE_CODE_THC_SDPZU = AccountsConstants.SURCHARGE_CODE_THC_PORTSUDAN;
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap hmQuotCurr = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate=0;
		
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getReversePol(),listinvoice.getReversePod(),sector);
		
		for (Map<String, Object> row3 : rows5) {
		
			if(row3.get("sector") != null){
			isSectorQuot = true;
			}
								
		}
		
		
		try {
			ArrayList imcoList = getDI20DI40(listinvoice.getReverseBlno());
			String imcoRemarks = "";
			
			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = df.parse(listinvoice.getSailingDate() );
			for (int i = 0; i < surchargeList.size(); i++) {
//				System.out.println("Surcharge Id - "+surchargeList.get(i).toString());
				float tot = 0;
				float total = 0;
				float totQuotCurr = 0;
				float totalQuotCurr = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {

					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container Id - "+containerNameList.get(j).toString());
						float tmpTotal = 0;
						
						quantity = gettingQuantityNew(listinvoice.getReverseBlno(), containerNameList.get(j).toString());
						
						
						/*THC UMQASR*/
						String listString =  StringUtils.join(surchargeList);
						if ( (surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_QAMES) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SDPZU)) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
								&& Integer.parseInt(imcoList.get(2).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
								&& Integer.parseInt(imcoList.get(3).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
								&& Integer.parseInt(imcoList.get(0).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
								&& Integer.parseInt(imcoList.get(1).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(1).toString());
							}
							
                            if (containerIdList.get(j).toString().equals("43") 
                            		|| containerIdList.get(j).toString().equals("52")
                            		|| containerIdList.get(j).toString().equals("24")
                            		|| containerIdList.get(j).toString().equals("26")
                            		|| containerIdList.get(j).toString().equals("53")
                            		|| containerIdList.get(j).toString().equals("54")) {
                                quantity = 0;
						    }


                            // /////////BREAKBULK///////
   							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
//   								quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
   								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
   										totBrkBULKCntQty,isIsoBased);
   								rate = lumpsumrate;
   							}
   							// ///////////BREAKBULK//////

						}
						
						/*End*/

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getReversePol(),
								listinvoice.getReversePod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);

						
						/*Code added for OOG at 19.1.16*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {
							
							quantity = 0;
							
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								
								if (containerIdList.get(j).toString().equals("11")) {

									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);

								}
								
					   }
							

						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
							
							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
								quantity = 0;	
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
								
							}

							if (containerIdList.get(j).toString().equals("14")) {
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}  
							}
							
							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
								
								
								if(sectorCompany.equals("C0003")){
									
							     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
							    	 
											   float lumpsumRate = 0;
											   
											   lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getReversePol(),listinvoice.getReversePod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
											   if(lumpsumRate > 0){
												   //rate = lumpsumRate;
												 //  rate = (lumpsumRate/quantity);
												   tmpTotal = lumpsumRate+(quantity*rate);
												   lumpsumrate=lumpsumRate;
											   }
											   
								}
							     
							}
								
							}
							
						 
						}
						
						/*SGC for OOG THC*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)  && !(special.equalsIgnoreCase("OT/FR IG") && special.equalsIgnoreCase("IMCO+IG")) ) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							

						}
						
						/*End*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}
						/*SGC for OOG*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							
							if (listinvoice.getReversePol().matches("UQR|ICT") || listinvoice.getReversePod().matches("UQR|ICT")) {

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							}

						}
						
						/*End*/
						

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if ( referQtyList.size() >0 && Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();
							
												
							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(16).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(17).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}
							
							
						}
						
						if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
							//////For reefer IMCO alone///////
							quantity = 0;
							if (containerIdList.get(j).toString().equals("53")) {
									quantity = Integer.parseInt(imcoList.get(6).toString());
							}

							if (containerIdList.get(j).toString().equals("54")) {
								quantity = Integer.parseInt(imcoList.get(7).toString());
							}
						}
						
						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							
							
							//OOG IMCO 31.3.16
							
							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									//if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									//}
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									//if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									//}
								} else {
									quantity = 0;
								}
							}
							
							//END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getReverseBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
								//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
								if (containerIdList.get(j).toString().equals("57")) {
									if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(2).toString());
//										System.out.println("57" + quantity);
									} else {
										quantity = 0;
									}
								}

								if (containerIdList.get(j).toString().equals("58")) {
									if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(3).toString());
//										System.out.println("58" + quantity);
									} else {
										quantity = 0;
									}
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
									&& (!(containerIdList.get(j).toString().equals("53"))) 
									&& (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
						/*	String listString =  StringUtils.join(surchargeList);
							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
									&& (listinvoice.getReversePol().equals("QAHMD") || (listinvoice.getReversePod().equals("QAHMD")))){
						  
									quantity = 0;
								 
							}*/
						}

						
				/////////LOW_SULPHUR_SURCHARGE////////
//										if (surchargeList.get(i).toString().matches("SC0059|SC0016|SC0011|SC0054") ) {
////											float lumpsumRate = 0;
////											rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
////											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot);
//											if (containerIdList.get(j).toString().equals("43") ) {
//												 quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
////												 lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
////												 if(lumpsumRate > 0){
////											   //rate = lumpsumRate;
////											 //  rate = (lumpsumRate/quantity);
////												   tmpTotal = lumpsumRate+(quantity*rate);
////												 lumpsumrate=lumpsumRate;
////												 }
//											 }
//											if (containerIdList.get(j).toString().equals("52")) {
//												 lumpsumrate = 0;
//											}
//										}
										
						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//							quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getReverseBlno());
								// ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().matches("1")) {
									if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(0).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("2")) {
									if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(1).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("3")) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
							}
						}
								
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
						}
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						
						if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {
							////////added slot loss along with oog quantity/////////
							Date bafDate = df.parse("17/12/2019");
							if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX|CSC") && sailDate.compareTo(bafDate)>=0){
								///// to allow default oog20 qty alone, excluding slot loss/////	
							} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 
									( (listinvoice.getSubmitPol().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
											(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && listinvoice.getSubmitPod().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ||
											(sector.matches("CCG SERVICE|IWCS")) ) ){
								///// to allow default oog20 qty alone, excluding slot loss/////	
							} else{
								if (containerIdList.get(j).toString().equals("43")) {
									quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
									rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getReversePol(),
											listinvoice.getReversePod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						}
						
				//////////For IMCO+OOG//////
										if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
												surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
											if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
												if(containerIdList.get(j).toString().matches("43")){
													quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
												}else if(containerIdList.get(j).toString().matches("52")){
													quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0061")){
												if(containerIdList.get(j).toString().matches("43")){
													quantity = Integer.parseInt(imcoList.get(14).toString());									
												}else if(containerIdList.get(j).toString().matches("52")){
													quantity = Integer.parseInt(imcoList.get(15).toString());	
												}
											}
										}
										
										if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
											quantity = 0;
										}
										//////////For IMCO+OOG//////
										/////////For IMCO+IG//////
										if(special.equals("IMCO+IG") && containerIdList.get(j).toString().matches("11|14") && 
												surchargeList.get(i).toString().matches("SC0025|SC0042|SC0073") ){
											if(surchargeList.get(i).toString().matches("SC0025")){
												/////ot fr surcharge for non imco////
												if(containerIdList.get(j).toString().matches("11")){
													quantity = 0;									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = 0;	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0042")){
												/////ot fr surcharge for non imco////
												if(containerIdList.get(j).toString().matches("11")){
													quantity = quantity- Integer.parseInt(imcoList.get(0).toString());									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = quantity- Integer.parseInt(imcoList.get(1).toString());	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0073")){
												if(containerIdList.get(j).toString().matches("11")){
													quantity = Integer.parseInt(imcoList.get(0).toString());									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = Integer.parseInt(imcoList.get(1).toString());	
												}
											}
										}
										
										if( (!special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073")) || (special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073") && !containerIdList.get(j).toString().matches("11|14")) ){
											quantity = 0;
										}
										
										
										//////////For IMCO+IG//////
										
										
										if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
												(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
												(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
												(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
												(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
												(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if(!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
											quantity = 0;
										}
										if(!special.matches("ENTRY AND EXIT SURCHARGE") && !billingTerms.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
											quantity = 0;
										}
//										if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//												 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//												(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//														&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//											quantity = 0;
//										}
										
						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						
						Date parDate = df.parse("09/12/2019");
						if(sailDate.compareTo(parDate)>=0){
							if ( sector.matches("GALEX|CIX|CSC") && (surchargeList.get(i).toString().matches("SC0059")) ) {
								////////reefer to be 1.5 times of D type container rates/////////
								if (containerIdList.get(j).toString().matches("24|26")) {
									rate = rate* ((float) 1.50);
								}
							}
						}
						
						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod());

						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector, isSectorQuot,
									totBrkBULKCntQty,isIsoBased);
							rate = lumpsumrate;
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(totBrkBULKCntQty));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
							condtllist.add(rate);
//							System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
							lodingContainerList.add(condtllist);
						}else{
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0 ) {
								if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
										sector.matches("UAE-UMQ") && listinvoice.getSubmitMlo().equalsIgnoreCase("C00207") && 
										containerIdList.get(j).toString().equals("43")){
									if( Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate/2));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
										condtllist.add(rate/2);
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
										condtllist.add(rate);
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}
									
								}else{
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
									condtllist.add(rate);
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}
							}
						}
						
						
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR)  || surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))&& !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
							//rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
							//rate=0;
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
								&& (listinvoice.getSubmitPol().matches("UQR") || (listinvoice.getSubmitPod().matches("UQR"))) && (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280")) ){
							//// removed all THC calculation for ONE customer for UQR ports alone/////////////
							quantity = 0;
						}

						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							total =  quoteWithOtherCurrRateToUSD(listinvoice, rate);
							totalQuotCurr = rate;
						}else{
							total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);	
							totalQuotCurr = quantity * rate;
						}
						
						if (tmpTotal > 0) {
							total = quoteWithOtherCurrRateToUSD(listinvoice, tmpTotal);
							totalQuotCurr = tmpTotal;
						}
						tot = tot + total;
						totQuotCurr = totQuotCurr + totalQuotCurr;

						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
					hmQuotCurr.put(surchargeList.get(i), String.valueOf(fractionTruncating(totQuotCurr)));

				}
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {
				String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);
				String invoiceNumber = listinvoice.getInvoiceNumber();
				listinvoice.setInvoiceNumber(invoiceNumber);

			//	int inscount = insertInvoice(invoiceNumber, listinvoice, String.valueOf(wholetotal), userId, company, chktax);
				

				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// here store the amt on general ledger
				//callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);  -- Commented to add the VAT in header of GL.

				try {
					int slno=1;
					try{
					 slno = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INV_MAX_SLNO,new Object[]{invoiceNumber},Integer.class);
					}catch(EmptyResultDataAccessException e){}
					
					double totalUSDTaxAmount = 0;
					double aedRate = commonUtilityService.getLocalCurrencyExRate(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							//Commented to add vat details in invoice_con_dtl table.
							/*ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

							for (int cnt = 0; cnt < condtllist.size(); cnt++) {
								ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
								//CMA, POL=AEJE1,POD=SOBBO,
								addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
										Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
										listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()));
							}*/

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);
							if(!listinvoice.getQuoteCurrency().equals("USD")) {
								totwithExrate = Double.parseDouble(hmQuotCurr.get(surchargeList.get(k)).toString());
							}
							double settotal = Double.parseDouble(caltotal);
							jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, surNum, exchangeRate, settotal, totwithExrate, settotal * aedRate);
							++slno;

							//Insert VAT Details in invoice  DUBAI...
							
							if ("C0001".equals(company) || "C0028".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getReversePol()))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getReversePod())) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer())) ){
									
									/*String allInRate = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHK_ALL_IN_RATE,new Object[]{listinvoice.getQuotationNo()},String.class);
									
									String portChk = "select count(*) from ( select  country_id from port_master where  port_code in ('"+listinvoice.getSubmitPol()+"' , '"+listinvoice.getSubmitPod()+"') ) A";
									
									int countryCnt = jdbcTemplate.queryForObject(portChk,Integer.class);*/
									
									String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{listinvoice.getSubmitPayer()},String.class);
										
									String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);

									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
									String serviceProvided = "";
										
									if(listinvoice.getReversePod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
											listinvoice.getReversePol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
										
											serviceProvided = "domestic";
											
									}else{
										
										if("Freight Service".equalsIgnoreCase(serviceType.trim())){
											serviceProvided = "Both";
											
										}else {
											
											if(listinvoice.getReversePod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
													listinvoice.getReversePol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}
									
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
											new Object[] { serviceType,serviceProvided,clientType });
									for (Map row : rows) {
										if(row.get("tax_type") != null){
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());	
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}
									
									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate, taxsettotal * aedRate);
									++slno;
									
									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									///Insert Invoice Coontainer Details with VAT
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										//CMA, POL=AEJE1,POD=SOBBO,
										addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
												listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()),
												listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate, Float.parseFloat(condtlvallist.get(4).toString()),listinvoice);
									}
									
								}
							}else{
								
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
									//CMA, POL=AEJE1,POD=SOBBO,
									addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
											listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()),"","",exchangeRate,Float.parseFloat(condtlvallist.get(4).toString()),listinvoice);
								}
							}
							
							
							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
							Date taxDate = sdf.parse("01/04/2024");
							Date sailingDate = sdf.parse(listinvoice.getSailingDate());

							if (sailingDate.after(taxDate) || sailingDate.equals(taxDate)) {
								//////// malaysia company sst tax//////////
								if (CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0004") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0029")) {
									if (!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getReversePod()))
											&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getReversePod()))
											&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer()))) {

										String serviceProvided = "";
										List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX_STS_MALAYSIA,
												new Object[] { "Freight Service", "domestic", "Local" });
										for (Map row : rows) {
											if (row.get("tax_type") != null) {
												listinvoice.setTaxCode(row.get("tax_type").toString().trim());
												listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
												listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
												double taxtotwithExrate = totwithExrate * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

												double taxsettotal = settotal * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

												jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal,
														taxtotwithExrate, taxsettotal * aedRate);
												++slno;

												totalUSDTaxAmount = totalUSDTaxAmount + taxsettotal;
											}
										}

									}
								}
							}
					
						}
						
						
						
					}

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float
								.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
						
							int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, slno, invtax2.getInvTaxAC(),
									String.valueOf(listinvoice.getExRate()), invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal(),0);
							++slno;
						}

					}//getAmountBBO
					
					wholetotal+=totalUSDTaxAmount;
					
					// here store the amt on general ledger
					callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);
					
					//general ledger
					jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR,invoiceNumber,invoiceNumber,invoiceNumber);
					
					//04-02-2017
					jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	
		
	}
	private String getAmount(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax,String mode) throws SQLException {

		String special = getSpecialTerm(listinvoice.getSubmitBlno());
		String billingTerms = getBillingTerms(listinvoice.getSubmitBlno());
		String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{listinvoice.getSubmitBlno()},String.class);
//		boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		
		boolean isIsoBased = true;

		
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		}
		
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),isIsoBased);
		
		listinvoice.setSectorCode(sector);
		
		String sectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{listinvoice.getSubmitBlno()},String.class);
		
		boolean isSectorQuot = false;
		
		
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		if( (rows5==null || rows5.size()==0 ) && isIsoBased){
			rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector_Iso, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		}
		for (Map<String, Object> row3 : rows5) {
		
			if(row3.get("sector") != null){
			isSectorQuot = true;
			}
								
		}
		
		List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerTEUS, listinvoice.getSubmitBlno());
		Integer totBrkBULKCntQty =0;
		for (Map<String, Object> row : brkBulkQty) {
			totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
		}
		
		List<Map<String, Object>> checkTHCPayer = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_thc_payer, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		if( (checkTHCPayer==null || checkTHCPayer.size()==0 ) && isIsoBased){
			checkTHCPayer = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_thc_payer_Iso, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		}
		String  IPA_payer ="";
		String  IPA_payer_curr ="";
		Double  IPA_payer_ex_rate =1.0;
		String  thc_UQR_payer ="";
		String  thc_UQR_payer_curr ="";
		Double  thc_UQR_payer_ex_rate =1.0;
		String  thc_QAHMD_payer ="";
		String  thc_QAHMD_payer_curr ="";
		Double  thc_QAHMD_payer_ex_rate =1.0;
		String  mt_monitor_payer="";
		String  mt_monitor_payer_curr ="";
		Double  mt_monitor_payer_ex_rate =1.0;
		String phcGIpayer = "";
		String  phcGIpayer_curr ="";
		Double  phcGIpayer_ex_rate =1.0;
		for (Map<String, Object> row : checkTHCPayer) {
			mt_monitor_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
			thc_UQR_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer")));
			thc_QAHMD_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
			phcGIpayer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
			IPA_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("ipa_payer")));
		}

		String sailing_date = "",voyage="",chkloading = "",loadmlo="",loadpol="",loadpod="",loadfpod="";
		int unit20=0,unit40=0;
		boolean chdate = false;
		List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId,mlo,m20 unit20,m40+45 unit40,pol,pod,fpod from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", listinvoice.getSubmitBlno());
		for (Map<String, Object> row : rowsda) {
			sailing_date = String.valueOf(row.get("sailingDt"));
			voyage = String.valueOf(row.get("voyage"));
			chkloading = String.valueOf(row.get("loadingId"));
			loadmlo = String.valueOf(row.get("mlo"));
			unit20= Integer.parseInt(String.valueOf(row.get("unit20")));
			unit20= Integer.parseInt(String.valueOf(row.get("unit40")));
			loadpol = String.valueOf(row.get("pol"));
			loadpod = String.valueOf(row.get("pod"));
			loadfpod = String.valueOf(row.get("fpod"));
		}
		ArrayList surchargeList = null;
		ArrayList surchargeTHCList = surchargeTHCList();
				
		if(!phcPayer.equals("")){
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);
		}else{
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);	
		}
		
		
		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getSubmitBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		String SURCHARGE_CODE_WAR_RISK_RF  = AccountsConstants.SURCHARGE_CODE_WAR_RISK_RF ;
		String SURCHARGE_CODE_WAR_RISK  = AccountsConstants.SURCHARGE_CODE_WAR_RISK ;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		//umq thc
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		
		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_THC=  AccountsConstants.SURCHARGE_CODE_THC;
		String SURCHARGE_CODE_OVERWEIGHT=  AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;	
		
		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;	
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
		String SURCHARGE_CODE_THC_QAMES = AccountsConstants.SURCHARGE_CODE_THC_MESAIEED;
		String SURCHARGE_CODE_THC_SDPZU = AccountsConstants.SURCHARGE_CODE_THC_PORTSUDAN;
		
		String FLEXI_AROMATIC_WHITE_SPIRIT = AccountsConstants.FLEXI_AROMATIC_WHITE_SPIRIT;
		String FLEXI_BASE = AccountsConstants.FLEXI_BASE;
		String FLEXI_BITUMEN = AccountsConstants.FLEXI_BITUMEN;
		String FLEXI_FURNACE = AccountsConstants.FLEXI_FURNACE;
		String FLEXI_LINEAR_ALKYL_BENZENE = AccountsConstants.FLEXI_LINEAR_ALKYL_BENZENE;
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap hmQuotCurr = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate=0;
		try {
			ArrayList imcoList = getDI20DI40(listinvoice.getSubmitBlno());
			String imcoRemarks = "";
			
			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
			String currentdate=dateFormat.format(new Date());
			
			
			List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
			List<GeneralInvoiceDetailBean> giPHCDtlList=new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCQAHMDDtlList=new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCUMQDtlList=new ArrayList<>();
			List<GeneralInvoiceDetailBean> giSwapTHCDtlList=new ArrayList<>();
			List<GeneralInvoiceDetailBean> giIPAInvList=new ArrayList<>();
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = df.parse(listinvoice.getSailingDate() );
			for (int i = 0; i < surchargeList.size(); i++) {
				float tot = 0;
				float total = 0;
				float totQuotCurr = 0;
				float totalQuotCurr = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
//					System.out.println("Surcharge :: "+surchargeList.get(i).toString()  );
					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container no :: "+containerNameList.get(j).toString() );
						float tmpTotal = 0;

						quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
						
						// making qty zero for SC0045 - Thc at QAHMD port fot passing GI
						/*if("SC0045".equalsIgnoreCase(surchargeList.get(i).toString()) && listinvoice.getSubmitPod().matches("QAHMD") && !"-".equalsIgnoreCase(thc_QAHMD_payer)){
							if(!thc_QAHMD_payer.equalsIgnoreCase(listinvoice.getSubmitPayer())){
							quantity=0;
							}
						}*/
						/*THC UMQASR*/
						String listString =  StringUtils.join(surchargeList);
						 
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_QAMES) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SDPZU)) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
								&& Integer.parseInt(imcoList.get(2).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
								&& Integer.parseInt(imcoList.get(3).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
								&& Integer.parseInt(imcoList.get(0).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
								&& Integer.parseInt(imcoList.get(1).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(1).toString());
							}
							
                            if (containerIdList.get(j).toString().equals("43") 
                            		|| containerIdList.get(j).toString().equals("52")
                            		|| containerIdList.get(j).toString().equals("24")
                            		|| containerIdList.get(j).toString().equals("26")
                            		|| containerIdList.get(j).toString().equals("53")
                            		|| containerIdList.get(j).toString().equals("54")) {
                                quantity = 0;
						    }
                           //added by harsha to make uqr thc zero to pass GI 	
                           /* if(!"-".equalsIgnoreCase(thc_UQR_payer) && !thc_UQR_payer.equalsIgnoreCase(listinvoice.getSubmitPayer())){
                            quantity = 0;
                            }*/
                         // /////////BREAKBULK///////
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
//								quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
										totBrkBULKCntQty,isIsoBased);
								rate = lumpsumrate;
							}
							// ///////////BREAKBULK//////

						}
						
						/*End*/

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
								listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
//						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
////							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
//							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
//									totBrkBULKCntQty);
//							rate = lumpsumrate;
//						}
						/*OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016*/
						
						if (listinvoice.getQuotationNo().equals("QT1654950")) {
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
						
						float m20Rate =0; 
						float m40Rate =0;
						float m45Rate =0;

						float d20Rate =0;
						float d40Rate =0;
						float d45Rate =0;
						
						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getTHCRate, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());

							for (Map<String, Object> row2 : rows1) {
							
							m20Rate = Float.parseFloat(row2.get("M20").toString());
							m40Rate = Float.parseFloat(row2.get("M40").toString());
							m45Rate = Float.parseFloat(row2.get("M45").toString());

							d20Rate = Float.parseFloat(row2.get("D20").toString());
							d40Rate = Float.parseFloat(row2.get("D40").toString());
							d45Rate = Float.parseFloat(row2.get("D45").toString());
										

							}
							
							if(containerNameList.get(j).toString().equals("D20")){
							rate = rate - d20Rate;	
							}else if(containerNameList.get(j).toString().equals("D40")){
								rate = rate - d40Rate;		
							}else if(containerNameList.get(j).toString().equals("D45")){
								rate = rate - d45Rate;	
							}else if(containerNameList.get(j).toString().equals("M20")){
								rate = rate - m20Rate;	
							}else if(containerNameList.get(j).toString().equals("M40")){
								rate = rate - m40Rate;	
							}else if(containerNameList.get(j).toString().equals("M45")){
								rate = rate - m45Rate;	
							}
							
						}
						
						
						}
						
						
						if(surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)){
							quantity = 0;
							int count=0;
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_VOYAGE_DATA, listinvoice.getSubmitBlno());

							for (Map<String, Object> row : rows) {

								 
									count = Integer.parseInt(String.valueOf(row.get("countdata")));
							 
								} 
							
							
							String companySer = getcompcodebysector(voyage) ;
							Integer chkSailDate = 0;
							List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
							for (Map<String, Object> row : rowsCount) {
								chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
							}
								SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");							
								String[] dates=sailing_date.split("-");
								String[] sdates="15-06-2017".split("-");
								Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
								Date date = sdf.parse("15-06-2017");
								
								if(Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[0])>Integer.parseInt(sdates[2])){
									chdate = true;
								}
								
//								System.out.println("listinvoice.getSubmitVessel()"+listinvoice.getSubmitVessel()+"listinvoice.getQuotationNo()"+listinvoice.getQuotationNo());
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT") && count>0){
//							 System.out.println("N INMAA POD");
								if ((listinvoice.getSubmitPol().equals("INMAA") || listinvoice.getSubmitPol().equals("INKAT") || listinvoice.getSubmitPol().equals("INVTZ") || listinvoice.getSubmitPol().equals("INKRI")) &&
										(listinvoice.getSubmitPod().equals("OMSOH") || listinvoice.getSubmitPod().equals("SAGT") || listinvoice.getSubmitPod().equals("JCT") || listinvoice.getSubmitPod().equals("CICT")
												 || listinvoice.getSubmitPod().equals("AEJE1") || listinvoice.getSubmitPod().equals("AEJE2") || listinvoice.getSubmitPod().equals("AEJE3") || listinvoice.getSubmitPod().equals("AEJE4") )){
								if (containerIdList.get(j).toString().equals("11")) {
									quantity =Math.round(gettingSlotMessage(listinvoice.getSubmitBlno()));
									
									rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						 }
						 
						 
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT")){
//							 System.out.println("INMAA POD " +chkSailDate);
								if((listinvoice.getSubmitPod().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0){
									 //|| listinvoice.getSubmitPol().equals("INMAA") 
									 quantity = 0;//String.valueOf((int) Double.parseDouble(String.valueOf(9.876543210E9)));
									 quantity = Math.round(gettingSlotMessageINMAA(listinvoice.getSubmitBlno()));
									 
									 rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								 }								
						 }
						 
							
						}
						/*END*/

						
						/*Code added for OOG at 19.1.16*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {
							
							quantity = 0;
							
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {
									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);
								}
								
					   }
							

						}
						
if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {
							
							
							int qty=quantity;
							quantity = 0;
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {

									quantity = qty;

								}
					   }
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
							
							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
								quantity = 0;	
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}  
							}
							
							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
								
								
								if(sectorCompany.equals("C0003")){
									
							     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
							    	 
											   float lumpsumRate = 0;
											   
											   lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
											   if(lumpsumRate > 0){
												   //rate = lumpsumRate;
												 //  rate = (lumpsumRate/quantity);
												   tmpTotal = lumpsumRate+(quantity*rate);
												   lumpsumrate=lumpsumRate;
											   }
											   
								}
							     
							}
								
							}
							
							
						 
						}
						
						/*SGC for OOG THC*/
						
                 if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !(special.equalsIgnoreCase("OT/FR IG") && special.equalsIgnoreCase("IMCO+IG")) ) {

						quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							

						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}
						
						/*End*/
						
						/*SGC for OOG*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							
							if (listinvoice.getSubmitPol().matches("UQR|ICT") || listinvoice.getSubmitPod().matches("UQR|ICT")) {

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());
									
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							}

						}
						
						/*End*/
						

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}
						
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_WAR_RISK_RF)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}
						
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_WAR_RISK)) {

						    int baseQty = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
						    ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());
						    
						    int reeferDeduction = 0;
						    String currentContainerId = containerIdList.get(j).toString();

						    // Check if there are elements returned in the reefer breakdown list
						    if (referQtyList != null && referQtyList.size() >= 4) {
						        if (currentContainerId.equals("24")) {         // R20
						            reeferDeduction = Integer.parseInt(referQtyList.get(0).toString());
						        } else if (currentContainerId.equals("26")) {  // R40
						            reeferDeduction = Integer.parseInt(referQtyList.get(1).toString());
						        } else if (currentContainerId.equals("53")) {  // RI20 (Reefer IMCO 20)
						            reeferDeduction = Integer.parseInt(referQtyList.get(2).toString());
						        } else if (currentContainerId.equals("54")) {  // RI40 (Reefer IMCO 40)
						            reeferDeduction = Integer.parseInt(referQtyList.get(3).toString());
						        }
						    }

						    // Set quantity to total minus the reefer component
						    quantity = Math.max(0, baseQty - reeferDeduction);
						}
						
						
						

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						
						}

						/* End */
						
						//ODO S/C 21.6.16
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();
							
												
							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(16).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(17).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}
							
							
						}
						
						
						if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
							//////For reefer IMCO alone///////
							quantity = 0;
							if (containerIdList.get(j).toString().equals("53")) {
									quantity = Integer.parseInt(imcoList.get(6).toString());
							}

							if (containerIdList.get(j).toString().equals("54")) {
								quantity = Integer.parseInt(imcoList.get(7).toString());
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							
							
							
							
							//OOG IMCO 31.3.16
							
							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									//if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									//}
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									//if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									//}
								} else {
									quantity = 0;
								}
							}
							
							//END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
									
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
									
								} else {
									quantity = 0;
								}
							}
							
							
							//DI45
							
							if (containerIdList.get(j).toString().equals("20")) {
								if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(18).toString());
									
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getSubmitBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
								//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
								if (containerIdList.get(j).toString().equals("57")) {
									if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(2).toString());
//										System.out.println("57" + quantity);
									} else {
										quantity = 0;
									}
								}

								if (containerIdList.get(j).toString().equals("58")) {
									if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(3).toString());
//										System.out.println("58" + quantity);
									} else {
										quantity = 0;
									}
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
									&& (!(containerIdList.get(j).toString().equals("20"))) 
									&& (!(containerIdList.get(j).toString().equals("53"))) 
									&& (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
							
//							System.out.println( listinvoice.getSubmitPol() +"--"+ listinvoice.getSubmitPod());
 							/* listString =  StringUtils.join(surchargeList);
							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
									&& (listinvoice.getSubmitPol().equals("QAHMD") || (listinvoice.getSubmitPod().equals("QAHMD")))){
						  
									quantity = 0;
								 
							}*/
						}
						
						
						if (surchargeList.get(i).toString().equals("SC0034")) {
						   if (Integer.parseInt(OOGSlotClassValue) > 0) {
							   if((listinvoice.getSubmitPol().contains("JEA") && (listinvoice.getSubmitPod().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPod().equalsIgnoreCase("KWSWK"))) || 
									   (listinvoice.getSubmitPod().contains("JEA") && (listinvoice.getSubmitPol().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPol().equalsIgnoreCase("KWSWK")))){
								   if (containerIdList.get(j).toString().equals("59")) {
										rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
										
										quantity = Integer.parseInt(OOGSlotClassValue);	
									}
							   }
									
									
						   }
							

						}

						
				/////////LOW_SULPHUR_SURCHARGE////////
//						if (surchargeList.get(i).toString().equals("SC0059")) {
////							float lumpsumRate = 0;
////							rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
////							listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot);
//							if (containerIdList.get(j).toString().equals("43") ) {
//								 quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
////								 lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
////								 if(lumpsumRate > 0){
////							   //rate = lumpsumRate;
////							 //  rate = (lumpsumRate/quantity);
////								   tmpTotal = lumpsumRate+(quantity*rate);
////								 lumpsumrate=lumpsumRate;
////								 }
//							 }
//							if (containerIdList.get(j).toString().equals("52")) {
//								 lumpsumrate = 0;
//							}
//						}
										
						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());
										// /////////BREAKBULK///////
//										if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
//											lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
//													totBrkBULKCntQty);
//											rate = lumpsumrate;
//										}
										// ///////////BREAKBULK//////

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						
						///////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

							quantity = 0;
//							if((listinvoice.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")  )
//									||(  (listinvoice.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")) )){
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
//							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
//						}
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
						}
						
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}
						
						if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {
							////////added slot loss along with oog quantity/////////
							Date bafDate = df.parse("17/12/2019");
							if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX|CSC") && sailDate.compareTo(bafDate)>=0){
								///// to allow default oog20 qty alone, excluding slot loss/////
							} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 
									( (listinvoice.getSubmitPol().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
											(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && listinvoice.getSubmitPod().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ||
											(sector.matches("CCG SERVICE|IWCS")) ) ){
								///// to allow default oog20 qty alone, excluding slot loss/////	
							} else{
								if (containerIdList.get(j).toString().equals("43")) {
									quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
									rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						}
						
						 listString =  StringUtils.join(surchargeList);
						if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())){
							//"SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
							if (listString.contains(SURCHARGE_CODE_RF_THC)){
								

								ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								 
										quantity = 0;
 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								 
										quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								 
										quantity = 0;
  
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
									 
										quantity = 0;
								 
								}

							
								
							}
							
							
							if (listString.contains(SURCHARGE_CODE_OOG_THC)) {

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("43")) {								 
										quantity = 0;
								}

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("52")) {
									quantity = 0;
								}

							}
							if(listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC))
									{


								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();
								
								
								//OOG IMCO 31.3.16
								
								/*if (containerIdList.get(j).toString().equals("43")) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals("52")) {
									 
										quantity = 0;
									 
								}*/
								
								if (containerIdList.get(j).toString().equals("57")) {
									 
									quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals("58")) {
									 
									quantity = 0;
								 
								}
								
								//END

								/*if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								 
										quantity = 0;
									 
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
							 
										quantity = 0;
									 
								}
								
								
								//DI45
								
								if (containerIdList.get(j).toString().equals("20")) {
								  
										quantity = 0;
									 
								}*/

							 
								 
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
									 
										quantity = 0;
 
								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {
 
										quantity = 0;
									 
								}

							  

							
									}
						}

						if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
								&& (listinvoice.getSubmitPol().matches("UQR") || (listinvoice.getSubmitPod().matches("UQR"))) && (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280")) ){
							//// removed all THC calculation for ONE customer for UQR ports alone/////////////
							quantity = 0;
						}
						
						
						//////////For IMCO+OOG//////
						if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
								surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
							if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
								if(containerIdList.get(j).toString().matches("43")){
									quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
								}else if(containerIdList.get(j).toString().matches("52")){
									quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0061")){
								if(containerIdList.get(j).toString().matches("43")){
									quantity = Integer.parseInt(imcoList.get(14).toString());									
								}else if(containerIdList.get(j).toString().matches("52")){
									quantity = Integer.parseInt(imcoList.get(15).toString());	
								}
							}
						}
						
						if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
							quantity = 0;
						}
						//////////For IMCO+OOG//////
				/////////For IMCO+IG//////
						if(special.equals("IMCO+IG") && containerIdList.get(j).toString().matches("11|14") && 
								surchargeList.get(i).toString().matches("SC0025|SC0042|SC0073") ){
							if(surchargeList.get(i).toString().matches("SC0025")){
								/////ot fr surcharge for non imco////
								if(containerIdList.get(j).toString().matches("11")){
									quantity = 0;									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = 0;	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0042")){
								/////ot fr surcharge for non imco////
								if(containerIdList.get(j).toString().matches("11")){
									quantity = quantity- Integer.parseInt(imcoList.get(0).toString());									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = quantity- Integer.parseInt(imcoList.get(1).toString());	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0073")){
								if(containerIdList.get(j).toString().matches("11")){
									quantity = Integer.parseInt(imcoList.get(0).toString());									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = Integer.parseInt(imcoList.get(1).toString());	
								}
							}
						}
						
						if( (!special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073")) || (special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073") && !containerIdList.get(j).toString().matches("11|14")) ){
							quantity = 0;
						}
						
						
						//////////For IMCO+IG//////
						
						if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
								(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
								(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
								(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
								(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
								(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if(!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
							quantity = 0;
						}
						if(!special.matches("ENTRY AND EXIT SURCHARGE") && !billingTerms.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
							quantity = 0;
						}
						
//						if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//								 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//								(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//										&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//							quantity = 0;
//						}
						
						if(!mt_monitor_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0037") && quantity>0 && rate>0){
							
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), mt_monitor_payer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
									mt_monitor_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								mt_monitor_payer_curr = row2.get("currency").toString();
								if("USD".equals(mt_monitor_payer_curr)){
									mt_monitor_payer_ex_rate=1.0;	
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0037");
							giDtlBean.setAccountHead(surNum);
							if (containerIdList.get(j).toString().matches("1")) {
								giDtlBean.setNarration(quantity+" X 20 MTY @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							}else if (containerIdList.get(j).toString().matches("2")) {
								giDtlBean.setNarration(quantity+" X 40 MTY @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							}else if (containerIdList.get(j).toString().matches("3")) {
								giDtlBean.setNarration(quantity+" X 45 MTY @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							}
							
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*mt_monitor_payer_ex_rate);
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(mt_monitor_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						
						if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
							//rate=0;
							quantity = 0;
						}
						
//						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0045") && quantity>0){
						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().trim().matches("SC0045|SC0025|SC0026|SC0027") && quantity>0 && rate>0){
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_QAHMD_payer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
								thc_QAHMD_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								thc_QAHMD_payer_curr = row2.get("currency").toString();
								if("USD".equals(thc_QAHMD_payer_curr)){
									thc_QAHMD_payer_ex_rate=1.0;	
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*thc_QAHMD_payer_ex_rate);
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(thc_QAHMD_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giTHCQAHMDDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						
						if ((surchargeList.get(i).toString().equals("SC0012") ) && ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
								||(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")) )) && (containerIdList.get(j).toString().matches("1|2|3")) ){
							//rate=0;
							quantity = 0;
						}
						
						if(!phcGIpayer.isEmpty() && surchargeList.get(i).toString().equals("SC0012") && quantity>0 && rate>0){
							
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), phcGIpayer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
								phcGIpayer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								phcGIpayer_curr = row2.get("currency").toString();
								if("USD".equals(phcGIpayer_curr)){
									phcGIpayer_ex_rate = 1.0;
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0012");
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*phcGIpayer_ex_rate);
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(phcGIpayer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giPHCDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						
						if(!IPA_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0074") && quantity>0 && rate>0){
							
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), IPA_payer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
									IPA_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								IPA_payer_curr = row2.get("currency").toString();
								if("USD".equals(IPA_payer_curr)){
									IPA_payer_ex_rate = 1.0;
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0074");
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*IPA_payer_ex_rate);
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(IPA_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giIPAInvList.add(giDtlBean);							
							quantity=0;
							
						}
						
//						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0014") && quantity>0){
						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().matches("SC0014|SC0025|SC0026|SC0027") && quantity>0 && rate>0){

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_UQR_payer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								thc_UQR_payer_curr = row2.get("currency").toString();
								if("USD".equals(thc_UQR_payer_curr)){
									thc_UQR_payer_ex_rate = 1.0;
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*thc_UQR_payer_ex_rate);
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(thc_UQR_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giTHCUMQDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						
						if( (billingTerms.contains("SWAP") || special.contains("SWAP")) && !listinvoice.getSubmitPayer().isEmpty() && new ArrayList<>(surchargeTHCList).contains(surchargeList.get(i).toString())  && quantity>0 && rate>0){

//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), listinvoice.getSubmitPayer());
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								thc_UQR_payer_curr = row2.get("currency").toString();
//								if("USD".equals(thc_UQR_payer_curr)){
//									thc_UQR_payer_ex_rate = 1.0;
//								}
//							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)*Double.parseDouble(listinvoice.getExRate()));
							giDtlBean.setSubAccountCode("");
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(listinvoice.getSubmitPayer(), surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giSwapTHCDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						
//						///////////////
//						if((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001") ){
//							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
//							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, totBrkBULKCntQty);
//							rate = lumpsumrate ;
//						}
//						///////////////
						
						Date parDate = df.parse("09/12/2019");
						if(sailDate.compareTo(parDate)>=0){
							if ( sector.matches("GALEX|CIX|CSC") && (surchargeList.get(i).toString().matches("SC0059")) ) {
								////////reefer to be 1.5 times of D type container rates/////////
								if (containerIdList.get(j).toString().matches("24|26")) {
									rate = rate* ((float) 1.50);
								}
							}
						}
						
						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
						
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
									totBrkBULKCntQty,isIsoBased);
							rate = lumpsumrate;
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(totBrkBULKCntQty));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
							condtllist.add(rate);
//							System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
							lodingContainerList.add(condtllist);
						}else{
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0) {
								if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
										sector.matches("UAE-UMQ") && listinvoice.getSubmitMlo().equalsIgnoreCase("C00207") && 
										containerIdList.get(j).toString().equals("43")){
									if( Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate/2));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
										condtllist.add(rate/2);
										lodingContainerList.add(condtllist);
									}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
										condtllist.add(rate);
										lodingContainerList.add(condtllist);
									}
									
								}else{
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
									condtllist.add(rate);
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}
							}
						}
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
							//rate=0;
							quantity = 0;
						}						
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || 
								surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
							//rate=0;
							quantity = 0;
						}
						
						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							total =  quoteWithOtherCurrRateToUSD(listinvoice, rate);
							totalQuotCurr = rate;
						}else{
							total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);	
							totalQuotCurr = quantity * rate;
						}
						
						
						if(tmpTotal > 0){
						total	= quoteWithOtherCurrRateToUSD(listinvoice, tmpTotal);
						totalQuotCurr = tmpTotal;
						}
						tot = tot + total;
						totQuotCurr = totQuotCurr + totalQuotCurr;
						
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
				hmQuotCurr.put(surchargeList.get(i), String.valueOf(fractionTruncating(totQuotCurr)));
				}
				/*
				 * if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
				 * (sectorCompany.equals("C0001") ||
				 * sectorCompany.equals("C0028")) ) { break; }
				 */
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {
				
				String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);

				String invoiceNumber  ="";
				String refNumber="";
				if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0003") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0028")){
					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
//					 refNumber= generatingRefNoSingapore(listinvoice, company);

				}	
				else if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0004") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0029")){
					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
//					 refNumber= generatingRefNoMalaysia(listinvoice, company);
				}
				else {
					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
				}
//				invoiceNumber = jdbcTemplate.queryForObject("select invoice_no from inv_tempp where bl_no= ? ", new Object[] {listinvoice.getSubmitBlno()}, String.class);

				if(listinvoice.getSectorCode().equals("CSC")){
					company="C0028";
				}
				listinvoice.setInvoiceNumber(invoiceNumber);
				listinvoice.setReferenceNo(refNumber);
	
				
				int inscount = 0;
				if(!billingTerms.equals("SWAP") && !special.equals("SWAP") ){
					inscount = insertInvoice(invoiceNumber, listinvoice, String.valueOf(wholetotal), userId, company, chktax,mode);
					System.out.println("INSERT HDR = "+inscount);
				}


				
				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				
               if(giPHCDtlList.size() >0 ){
            	   GIGenrate(phcGIpayer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giPHCDtlList,userId,phcGIpayer_curr,phcGIpayer_ex_rate,mode,"");
               }
               if(giDtlList.size() >0 ){
            	   GIGenrate(mt_monitor_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giDtlList,userId,mt_monitor_payer_curr,mt_monitor_payer_ex_rate,mode,"");
               }
               if(giTHCQAHMDDtlList.size() >0 ){
            	   GIGenrate(thc_QAHMD_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCQAHMDDtlList,userId,thc_QAHMD_payer_curr,thc_QAHMD_payer_ex_rate,mode,"");
               }
               if(giTHCUMQDtlList.size() >0 ){
            	   GIGenrate(thc_UQR_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCUMQDtlList,userId,thc_UQR_payer_curr,thc_UQR_payer_ex_rate,mode,"");
               }
               if(giIPAInvList.size() >0 ){
            	   GIGenrate(IPA_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giIPAInvList,userId,IPA_payer_curr,IPA_payer_ex_rate,mode,"");
               }
               if(giSwapTHCDtlList.size() >0 ){
            	   GIGenrate(IPA_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giSwapTHCDtlList,userId,listinvoice.getCurrency() ,Double.parseDouble(listinvoice.getExRate()),mode,"SWAP THC");
               }
               
				// here store the amt on general ledger
				if(inscount > 0){
					
					
				//callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);
				double totalUSDTaxAmount = 0;
				try {
					int slno = 1;

					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);
							if(!listinvoice.getQuoteCurrency().equals("USD")) {
								totwithExrate = Double.parseDouble(hmQuotCurr.get(surchargeList.get(k)).toString());
							}
							double settotal = Double.parseDouble(caltotal);
							double dExchangeRate = 0.0;
							String todayDate = LocalDate.now()
							        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
							dExchangeRate = commonUtilityService.getLocalCurrencyExRate(todayDate);
							
							double AEDTotal = dExchangeRate * settotal;
							jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, surNum, exchangeRate, settotal, totwithExrate,AEDTotal);
							++slno;

							
							//Insert VAT Details in invoice  DUBAI...
							
							if ("C0001".equals(company) || "C0028".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod())) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer())) ){
									
								/*	String allInRate = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHK_ALL_IN_RATE,new Object[]{listinvoice.getQuotationNo()},String.class);
									
									String portChk = "select count(*) from ( select distinct country_id from port_master where port_code in ('"+listinvoice.getSubmitPol()+"' , '"+listinvoice.getSubmitPod()+"') ) A";
									
									int countryCnt = jdbcTemplate.queryForObject(portChk,Integer.class);*/
									
										String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{listinvoice.getSubmitPayer()},String.class);
										
										String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
										
										String serviceProvided = "";
										
									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
										if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
												listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
											
												serviceProvided = "domestic";
												
										}else{
											
											if("Freight Service".equalsIgnoreCase(serviceType.trim())){
												serviceProvided = "Both";
												
											}else {
												
												if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
														listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
													serviceProvided = "domestic";
												else
													serviceProvided = "international";
											}
										}
											List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
													new Object[] { serviceType,serviceProvided,clientType });
											for (Map row : rows) {
												if(row.get("tax_type") != null){
													listinvoice.setTaxCode(row.get("tax_type").toString().trim());	
													listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
													listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
												}
											}
									
									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate, taxsettotal * dExchangeRate);
									++slno;
									
									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//									System.out.println("Inv container start");
									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										System.out.println("cont"+cnt);
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										System.out.println("INV No."+invoiceNumber);
										System.out.println("Con."+condtlvallist.get(0).toString());
										System.out.println("Sur."+surchargeList.get(k).toString());
										addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
												listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), Float.parseFloat(condtlvallist.get(3).toString()),
												listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate,Float.parseFloat(condtlvallist.get(4).toString()),listinvoice);
										
									}
//									System.out.println("Inv container end");
									
								}
							}else{
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//								System.out.println("Inv container start");
								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//									System.out.println("cont"+cnt);
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									System.out.println("INV No."+invoiceNumber);
//									System.out.println("Con."+condtlvallist.get(0).toString());
//									System.out.println("Sur."+surchargeList.get(k).toString());
									addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
											listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), Float.parseFloat(condtlvallist.get(3).toString()),
											"","",exchangeRate,Float.parseFloat(condtlvallist.get(4).toString()),listinvoice);
									
								}
//								System.out.println("Inv container end");
							}
							
							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
							Date taxDate = sdf.parse("01/04/2024");
							Date sailingDate = sdf.parse(listinvoice.getSailingDate());

							if (sailingDate.after(taxDate) || sailingDate.equals(taxDate)) {
							////////malaysia company sst tax//////////
							if (CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0004") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0029")) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod())) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer())) ){
									
									
										String serviceProvided = "";
											List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX_STS_MALAYSIA,
													new Object[] { "Freight Service","domestic","Local"});
											for (Map row : rows) {
												if(row.get("tax_type") != null){
													listinvoice.setTaxCode(row.get("tax_type").toString().trim());	
													listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
													listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
													double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
													
													double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
													
													jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate, taxsettotal * dExchangeRate);
													++slno;
													
													totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
												}
											}
									
									
									
								}
							}
							}
							
						}
					}
					
					listinvoice.setSlNo(slno);

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float
								.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
						
							int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, slno, invtax2.getInvTaxAC(),
									String.valueOf(listinvoice.getExRate()), invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal(),0);
							++slno;
						}

					}
				} catch (Exception e) {
					e.printStackTrace();
				}//getAmount
				
			//To update VAT in General Ledger
				
			wholetotal+=totalUSDTaxAmount;
			callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);
			
			
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR,invoiceNumber,invoiceNumber,invoiceNumber);
			
				//general ledger update
			//jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_LEDGER_DTL, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(), invoiceNumber);	
			//04-02-2017
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());
			
			
			/* Code added for PHC Invoice Generation for PHC payer on 15.07.2016 */
			
//			if(!phcPayer.equals("")){
//				
//			System.out.println("PHC INVOICE FOR "+listinvoice.getSubmitBlno());
//			
//            String bookDtlId  = "";
//            int legFlag = 0;
//            
//            List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_BOOK_DTL_ID,listinvoice.getSubmitBlno());
//			
//			for (Map<String, Object> row1 : rows1) {
//
//				if(row1.get("BOOK_DTL_ID") != null)
//				bookDtlId = row1.get("BOOK_DTL_ID").toString();
//				legFlag = Integer.parseInt(row1.get("FLAG").toString());
//			}
//				
//				
//			PHCInvoiceNewResultBean phcResultbean = objPHCInvoiceDAO.viewPhcPendingList(listinvoice.getSubmitBlno(),legFlag,bookDtlId);
//			
//			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_SYSDATE);
//			for (Map<String, Object> row2 : rows2) {
//
//			phcResultbean.getPhcInvoice().setInvoiceDate(row2.get("systemdate").toString());
//			
//			}
//		
//			String companyCode = company;
//			String mlo = phcResultbean.getPhcInvoice().getMlo();
//			if(phcResultbean.getPhcInvoice().getFlag().equals("0")){
//				phcResultbean.getPhcInvoice().setFlag("1");
//			}
//			
//			phcResultbean.getPhcInvoice().setCustomerCode(mlo);
//			phcResultbean.getPhcInvoice().setCompanyCode(companyCode);
//			phcResultbean.getPhcInvoice().setCurrencyCode("SGD");
//			phcResultbean.getPhcInvoice().setAccountName(phcPayer);
//	      
//			double feeRate = phcResultbean.getPhcInvoice().getFeeRate();
//			
//			int noOfBill =  0;
//			
//			if(phcResultbean.getPhcInvoice().getNoOfBill() != null)
//			noOfBill =  Integer.parseInt(phcResultbean.getPhcInvoice().getNoOfBill()); 
//			
//			double tcamount = (feeRate * noOfBill);
//			phcResultbean.getPhcInvoice().setTotalTCFee(tcamount); 
//			
//	        if (phcResultbean.getPhcInvoice().getExchangeRate() != 0) {
//	        	
//	            double bcAmt = tcamount / phcResultbean.getPhcInvoice().getExchangeRate();
//	            phcResultbean.getPhcInvoice().setTotalBCFee(bcAmt) ;
//	            
//				double sum_local = 0.0;
//				double sum_usd = 0.0;
//				
//				List<PHCInvoiceNewDetailBean> crTableData = phcResultbean.getPhcInvoice().getCredittables();
//				int index = 1;
//				for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
//					sum_local += objPHCInvoiceDetailBean.getTcamount();
//					sum_usd += objPHCInvoiceDetailBean.getBcamount();
//				
//				}
//				
//				phcResultbean.getPhcInvoice().setTotalBCAmount(sum_usd + phcResultbean.getPhcInvoice().getTotalBCFee());
//				phcResultbean.getPhcInvoice().setTotalTCAmount(sum_local + phcResultbean.getPhcInvoice().getTotalTCFee());
//				            
//	            
//	        } else {
//	        	
//	            double bcAmt = tcamount / 1;
//	            phcResultbean.getPhcInvoice().setTotalBCFee(bcAmt) ;
//				
//	            double sum_local = 0.0;
//				double sum_usd = 0.0;
//				
//				List<PHCInvoiceNewDetailBean> crTableData = phcResultbean.getPhcInvoice().getCredittables();
//				int index = 1;
//				for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
//					sum_local += objPHCInvoiceDetailBean.getTcamount();
//					sum_usd += objPHCInvoiceDetailBean.getBcamount();
//				
//				}
//				
//				phcResultbean.getPhcInvoice().setTotalBCAmount(sum_usd + phcResultbean.getPhcInvoice().getTotalBCFee());
//				phcResultbean.getPhcInvoice().setTotalTCAmount(sum_local + phcResultbean.getPhcInvoice().getTotalTCFee());
//	         	            
//	        }
//	        
//	        String phcInvNo = "";
//	        
//			if(phcResultbean.getPhcInvoice().getCredittables().size() > 0){
//				List<PHCInvoiceNewBean> lPHCInvoiceBean = objPHCInvoiceDAO.saveTempData(phcResultbean.getPhcInvoice(), userId,mode);
//				if(lPHCInvoiceBean.size() > 0){
//					if(lPHCInvoiceBean.get(0).getInvoiceNo() != null)
//					phcInvNo = lPHCInvoiceBean.get(0).getInvoiceNo(); 
//				}
//			}
//			
//			jdbcTemplate.update(InvoiceGenerateQuery.ADD_LOG_PHC_INVOICE, listinvoice.getSubmitBlno(),phcInvNo,invoiceNumber,phcResultbean.getPhcInvoice().getInvoiceDate(),phcPayer,userId );
//			
//			
//			}
			
			        /*GI GENERATION FOR THC JAL ADDED ON 8.9.2016*/
			
					//if (listinvoice.getQuotationNo().equals("QT1654950")) {
			
		/*	if((!"-".equalsIgnoreCase(thc_QAHMD_payer) && !thc_QAHMD_payer.equalsIgnoreCase(listinvoice.getSubmitPayer())) ||
			(!"-".equalsIgnoreCase(thc_UQR_payer) &&   !thc_UQR_payer.equalsIgnoreCase(listinvoice.getSubmitPayer()))){
			if(listinvoice.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|QAHMD")){

						GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
						
						List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_SYSDATE);
						for (Map<String, Object> row2 : rows2) {
							objGeneralInvoiceBean.setInvoiceDate(row2.get("systemdate").toString());
						
						}
						
						
						int m20 =0;
						int m40 =0;
						int m45 =0;

						int d20 =0;
						int d40 =0;
						int d45 =0;
						String surchargeName="";
						
						float m20Rate =0; 
						float m40Rate =0;
						float m45Rate =0;

						float d20Rate =0;
						float d40Rate =0;
						float d45Rate =0;


						List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, listinvoice.getSubmitBlno());

						for (Map<String, Object> row : rows) {

							m20 = Integer.parseInt(row.get("M20").toString());
							m40 = Integer.parseInt(row.get("M40").toString());
							m45 = Integer.parseInt(row.get("M45").toString());

							d20 = Integer.parseInt(row.get("D20").toString());
							d40 = Integer.parseInt(row.get("D40").toString());
							d45 = Integer.parseInt(row.get("D45").toString());



						}
						String surcode="";
						  String tempPayer="";
						  String acctHead="";
						if(listinvoice.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")){
							  surcode=AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
							  acctHead="40010001";
								if(!"-".equalsIgnoreCase(thc_UQR_payer)){
									tempPayer= thc_UQR_payer;
								}else{
									tempPayer=listinvoice.getSubmitPayer();
								}
						}
						
						if(listinvoice.getSubmitPod().matches("QAHMD")){
							  surcode=AccountsConstants.SURCHARGE_CODE_THC_QAHMD;
							  acctHead="40010167";
								if(!"-".equalsIgnoreCase(thc_QAHMD_payer)){
									tempPayer= thc_QAHMD_payer;
								}else{
									tempPayer=listinvoice.getSubmitPayer();
								}
						}
							
						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getTHCRate, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),surcode);

							for (Map<String, Object> row2 : rows1) {
							surchargeName =row2.get("surchargename").toString();
							m20Rate = Float.parseFloat(row2.get("M20").toString());
							m40Rate = Float.parseFloat(row2.get("M40").toString());
							m45Rate = Float.parseFloat(row2.get("M45").toString());

							d20Rate = Float.parseFloat(row2.get("D20").toString());
							d40Rate = Float.parseFloat(row2.get("D40").toString());
							d45Rate = Float.parseFloat(row2.get("D45").toString());
										

							}
							
							
							int twenty = m20+d20;
							int fourty = m40+d40 + m45+d45;
							
							double totalUsd = ((m20Rate * m20) + (m40Rate * m40) + (m45Rate * m45) + (d20Rate * d20) + (d40Rate * d40) + (d45Rate * d45) ) ;
							double totalLocal = totalUsd * Double.parseDouble(listinvoice.getExRate());
							
							String narration = "UNITS : ";
							
							if(m20 > 0 ){
								narration = narration + m20 +" MT @ USD "+m20Rate;
							}
							if(m40 > 0 ){
								narration = narration + m40 +" MT @ USD "+m40Rate;
							}
							if(m45 > 0 ){
								narration = narration + m45 +" MT @ USD "+m45Rate;
							}
							
							if(d20 > 0 ){
								narration = narration + d20 +" DRY @ USD "+d20Rate;
							}
							if(d40 > 0 ){
								narration = narration + d40 +" DRY @ USD "+d40Rate;
							}
							if(d45 > 0 ){
								narration = narration + d45 +" DRY @ USD "+d45Rate;
							}
							
							 
						String voyageSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getVoyageSector,new Object[]{listinvoice.getSubmitVoyageId()},String.class);
						
						
						String payerAcctHeadCode = jdbcTemplate.queryForObject(InvoiceGenerateQuery.payerAcctHeadCode,new Object[]{tempPayer},String.class);	
						
						objGeneralInvoiceBean.setCompanyCode(company);
						objGeneralInvoiceBean.setBlRelated("True");
						objGeneralInvoiceBean.setCustomerName(listinvoice.getSubmitMlo().trim());
						objGeneralInvoiceBean.setSubject(surchargeName);
						objGeneralInvoiceBean.setCurrencyCode(listinvoice.getCurrency());
						objGeneralInvoiceBean.setCurrencyName(listinvoice.getCurrency());
						objGeneralInvoiceBean.setExchangeRate(listinvoice.getExRate());
						objGeneralInvoiceBean.setFromCurrency(0);
						objGeneralInvoiceBean.setToCurrency(0);
						objGeneralInvoiceBean.setVoyage(listinvoice.getSubmitVoyageId());
						objGeneralInvoiceBean.setServiceName(voyageSector);
						objGeneralInvoiceBean.setUnit20(twenty);
						objGeneralInvoiceBean.setUnit40(fourty);
						objGeneralInvoiceBean.setTotalBCamount(totalUsd);
						objGeneralInvoiceBean.setTotalTCamount(totalLocal);
						objGeneralInvoiceBean.setMloName(payerAcctHeadCode);
						objGeneralInvoiceBean.setVesselName(listinvoice.getSubmitVesselName());
						objGeneralInvoiceBean.setPol(listinvoice.getSubmitPol());
						objGeneralInvoiceBean.setPod(listinvoice.getSubmitPod());
						objGeneralInvoiceBean.setBl(listinvoice.getSubmitBlno());

						List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();

						// DTL
						GeneralInvoiceDetailBean objGeneralInvoiceDetailBean = new GeneralInvoiceDetailBean();

						objGeneralInvoiceDetailBean.setAccountHead(acctHead);
						objGeneralInvoiceDetailBean.setNarration(narration);
						objGeneralInvoiceDetailBean.setBcAmount(totalUsd);
						objGeneralInvoiceDetailBean.setTcAmount(totalLocal);
						objGeneralInvoiceDetailBean.setSubAccountCode("");
						objGeneralInvoiceDetailBean.setVesselCode(listinvoice.getSubmitVesselName());
						objGeneralInvoiceDetailBean.setSectorCode(voyageSector);
						objGeneralInvoiceDetailBean.setVoyageCode(listinvoice.getSubmitVoyageId());
						objGeneralInvoiceDetailBean.setEmployeeCode("");
						objGeneralInvoiceDetailBean.setPortCode("");
						objGeneralInvoiceDetailBean.setPortSequence("");
						objGeneralInvoiceDetailBean.setDepartmentCode("");
						objGeneralInvoiceDetailBean.setAgentCode("");
						objGeneralInvoiceDetailBean.setCountryCode("");
						objGeneralInvoiceDetailBean.setCustomerCode("");
						objGeneralInvoiceDetailBean.setSupplierCode("");
						objGeneralInvoiceDetailBean.setDesignationCode("");
						objGeneralInvoiceDetailBean.setCostCenter("");
						objGeneralInvoiceDetailBean.setCompanyCode("");
						objGeneralInvoiceDetailBean.setQuantityGO("");
						objGeneralInvoiceDetailBean.setQuantityFO("");

						lgeneralInvoiceDetList.add(objGeneralInvoiceDetailBean);
						objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

						objGeneralInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean);
				
			}
			}*/
			/*End*/
			
		}else{
			
			wholetotal = 0;
			listinvoice.setInvoiceNumber("-");
			
		}
						
			/*End*/
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	}


	private void findVatAccount(String payer,String surNum,String pol,String pod,GeneralInvoiceDetailBean  bean){
		String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payer},String.class);
		
		String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
		
		String serviceProvided = "";
		
	/*if("Y".equalsIgnoreCase(allInRate)){
		serviceType = "Freight Service";
	}*/
	
		if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
				pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
			
				serviceProvided = "domestic";
				
		}else{
			
			if("Freight Service".equalsIgnoreCase(serviceType.trim())){
				serviceProvided = "Both";
				
			}else {
				
				if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
						pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}
		}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
					new Object[] { serviceType,serviceProvided,clientType });
			for (Map row : rows) {
				if(row.get("tax_type") != null){
					bean.setVatType(row.get("tax_type").toString().trim());	
					bean.setVatPerc(row.get("tax_perc").toString().trim());
					bean.setVatAccount(row.get("tax_account_id").toString().trim());
				}
			}
	}

	private ArrayList surchargeList(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = null;
					
			if(sectorFlag){	
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeNewSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod,blSector, quotationNo,pol,pod,quotationNo,pol,pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeNewSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod,blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}else{
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeNew, quotationNo, pol, pod, quotationNo, pol,
				pod,quotationNo,pol,pod,quotationNo,pol,pod);				
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeNew_Iso, quotationNo, pol, pod, quotationNo, pol,
							pod,quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	private ArrayList surchargeTHCList() throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeTHC_LIST );

			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("sur_code").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}
	
	private void insertInvoice1(InvoiceGenerationList listinvoice, String voyageid, String vesselname,int slNo) throws Exception {
		String vesselid = getVesselId(vesselname);
		String countrypay = null;
		try {
			//String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_short_name = ? ", new Object[] {listinvoice.getsubmitShortPayer()}, String.class);
			String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);
			if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0015")){
				paymentCenter = "";
//				if(listinvoice.getInvoiceNumber().contains("MIN")){
					paymentCenter = "C0001";				
//				}else{
//					paymentCenter = "C0003";
//				}
			}
			/*if(paymentCenter.equalsIgnoreCase("C0016")){
				paymentCenter = "";
				paymentCenter = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id = ? ", new Object[] {voyageid}, String.class);
			}*/
			
			int rows = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice1, listinvoice.getInvoiceNumber(),slNo,listinvoice.getSubmitBlno(), listinvoice.getSubmitBlno(),
					listinvoice.getSubmitBlno(), paymentCenter);//listinvoice.getCompanyCode()
//			System.out.println("---------------------------------------------------------------------anan");
//			System.out.println("  listinvoice.getsubmitShortPayer()=> "+listinvoice.getsubmitShortPayer()+"  paymentCenter=> "+paymentCenter+"  listinvoice.getCompanyCode()=> "+listinvoice.getCompanyCode()+"  listinvoice.getSubmitPayer()=> "+listinvoice.getSubmitPayer());
			if ("-".equalsIgnoreCase(listinvoice.getCompanyCode())) {
				countrypay = "";
			} else {
				countrypay = listinvoice.getCompanyCode();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void insertInvoice1ForBBO(InvoiceGenerationList listinvoice, String voyageid, String vesselname,int slNo) throws Exception {
		String vesselid = getVesselId(vesselname);
		String countrypay = null;
		try {
			int rows = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice1, listinvoice.getInvoiceNumber(),slNo, listinvoice.getReverseBlno(), listinvoice.getReverseBlno(),
					listinvoice.getReverseBlno(), listinvoice.getCompanyCode());
			if ("-".equalsIgnoreCase(listinvoice.getCompanyCode())) {
				countrypay = "";
			} else {
				countrypay = listinvoice.getCompanyCode();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void updateInvoiceForBBO(InvoiceGenerationList listinvoice,String userId) throws Exception {
		String blNo="";
		try {
			try{
				String otherblNo=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INVOICE_BLNO,new Object[]{listinvoice.getInvoiceNumber()},String.class);
				blNo+=(otherblNo != null)?otherblNo+","+listinvoice.getReverseBlno():listinvoice.getReverseBlno();
			}catch(EmptyResultDataAccessException em){
				blNo=listinvoice.getReverseBlno();
			}
			 jdbcTemplate.update(InvoiceGenerateQuery.updateInvoice1, blNo, listinvoice.getInvoiceNumber());
			 jdbcTemplate.update(InvoiceGenerateQuery.INSERT_REVENUE_COMPLETION_CLOSE,listinvoice.getReverseBlno(),userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void updateInvoiceForHAP(InvoiceGenerationList listinvoice,String userId) throws Exception {
		String blNo="";
		try {
			try{
				String otherblNo=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INVOICE_BLNO,new Object[]{listinvoice.getInvoiceNumber()},String.class);
				blNo+=(otherblNo != null)?otherblNo+","+listinvoice.getReverseBlno():listinvoice.getReverseBlno();
			}catch(EmptyResultDataAccessException em){
				blNo=listinvoice.getReverseBlno();
			}
			 jdbcTemplate.update(InvoiceGenerateQuery.updateInvoice1, blNo, listinvoice.getInvoiceNumber());
			 jdbcTemplate.update(InvoiceGenerateQuery.INSERT_REVENUE_COMPLETION_CLOSE_HAP,listinvoice.getReverseBlno(),userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateInvoiceForBTL(InvoiceGenerationList listinvoice,String userId) throws Exception {
		String blNo="";
		try {
			try{
				String otherblNo=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INVOICE_BLNO,new Object[]{listinvoice.getInvoiceNumber()},String.class);
				blNo+=(otherblNo != null)?otherblNo+","+listinvoice.getReverseBlno():listinvoice.getReverseBlno();
			}catch(EmptyResultDataAccessException em){
				blNo=listinvoice.getReverseBlno();
			}
			 jdbcTemplate.update(InvoiceGenerateQuery.updateInvoice1, blNo, listinvoice.getInvoiceNumber());
			 jdbcTemplate.update(InvoiceGenerateQuery.INSERT_REVENUE_COMPLETION_CLOSE_BTL,listinvoice.getReverseBlno(),"Billed in "+listinvoice.getSubmitSubSlot()+" Invoice",userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateInvoiceForCOMMON(InvoiceGenerationList listinvoice,String userId,String remarks) throws Exception {
		String blNo="";
		try {
			try{
				String otherblNo=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INVOICE_BLNO,new Object[]{listinvoice.getInvoiceNumber()},String.class);
				blNo+=(otherblNo != null)?otherblNo+","+listinvoice.getReverseBlno():listinvoice.getReverseBlno();
			}catch(EmptyResultDataAccessException em){
				blNo=listinvoice.getReverseBlno();
			}
			 jdbcTemplate.update(InvoiceGenerateQuery.updateInvoice1, blNo, listinvoice.getInvoiceNumber());
			 jdbcTemplate.update(InvoiceGenerateQuery.INSERT_REVENUE_COMPLETION_CLOSE_COMMON,listinvoice.getReverseBlno(),"Billed in "+remarks,userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String getVesselId(String vesselname) {

		String vesselcode = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVesselId, vesselname);
			for (Map<String, Object> row : rows) {
				vesselcode = row.get("vessel_code").toString();
			}
		} catch (Exception e) {
		}
		return vesselcode;
	}

	private void insertInvoice2(InvoiceGenerationList invoiceGenerationList) throws SQLException {
		try {
			int value = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice4, invoiceGenerationList.getInvoiceNumber().trim());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void insertInvoice3(InvoiceGenerationList listinvoice) throws SQLException {
		try {
			int value = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice5, listinvoice.getQuotationNo().trim());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void insertInvoice4(InvoiceGenerationList listinvoice) throws SQLException {

		try {
			int value = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice6, listinvoice.getInvoiceNumber().trim());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private ArrayList containerList() throws SQLException {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map=new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerDetailsNew);
			// Checks whether the result set contains more than a value
			// and matches the result to country Id and country Name
			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
				map.put(row.get("container_type_id").toString(), row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
			list.add(map);
		} catch (Exception e) {
		}
		return list;
	}

	private String getOOGSlotValue(String blno) {
		String OOGSlotVal = null;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.oogslotclassquery, blno);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}

		return OOGSlotVal;
	}

	private String getsurcode() {

		String surcode = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getsurcode);
			for (Map<String, Object> row : rows) {
				surcode = row.get("SUR_CODE").toString();
			}
		} catch (Exception e) {
		}
		return surcode;
	}

	/*
	 * private String getImcoSurcode() {
	 * 
	 * String imcosurcodeval = null; try { JdbcTemplate jdbcTemplate = new
	 * JdbcTemplate(dataSource); List<Map<String, Object>> rows =
	 * jdbcTemplate.queryForList(InvoiceGenerateQuery.imcosurcode); for
	 * (Map<String, Object> row : rows) { imcosurcodeval =
	 * row.get("SUR_CODE").toString(); }
	 * 
	 * } catch (Exception e) { } return imcosurcodeval; }
	 */

	/* New Code added on 9.11.15 */

	private ArrayList getReeferQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_REFER_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("R20").toString());
				vallist.add(row.get("R40").toString());
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}
	
	private ArrayList getOOGQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());
				

			}

		} catch (Exception e) {
		}
		return vallist;
	}
	

	/* End */

	private ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";
				
				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();
				
				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
				
				vallist.add(row.get("DI20").toString());//0
				vallist.add(row.get("DI40").toString());//1
				vallist.add(row.get("mi20").toString());//2
				vallist.add(row.get("mi40").toString());//3
				vallist.add(row.get("FLEXI_20").toString());//4

				vallist.add(remarks);//5
				vallist.add(row.get("RI20").toString());//6
				vallist.add(row.get("RI40").toString());//7

				vallist.add(row.get("IMCO_20").toString());//8
				vallist.add(row.get("IMCO_40").toString());//9

				vallist.add(row.get("FLEXI_40").toString());//10
				
				vallist.add(row.get("OOG20").toString());//11
				vallist.add(row.get("OOG40").toString());//12
				
				vallist.add(special);//13
				
				vallist.add(row.get("OOGI20").toString());//14
				vallist.add(row.get("OOGI40").toString());//15
				
				vallist.add(row.get("ODO20").toString());//16
				vallist.add(row.get("ODO40").toString());//17
				
				vallist.add(row.get("DI45").toString());//18

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private ArrayList getIMCOFLEXI(String blno) {
		ArrayList vallist = new ArrayList();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();

				vallist.add(row.get("FLEXI_20").toString());
				vallist.add(row.get("FLEXI_40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(special);

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private int gettingQuantity(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQty, blno, contid);

			for (Map<String, Object> row : rows) {
				quantity = Integer.parseInt(row.get("QUANTITY").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}

	private String fractionTruncating(float tot) {
		String retAmount = null;
		String temp = String.valueOf(tot);
		String full = null;
		String fraction = null;

		for (int i = 1; i < temp.length(); i++) {
			char tempchar = temp.charAt(i);
			if (".".equals(String.valueOf(tempchar))) {
				full = temp.substring(0, i);
				fraction = temp.substring(i + 1, temp.length());
				if (fraction.length() > 2) {
					fraction = fraction.substring(0, 2);
				}
				if (fraction.length() == 1) {
					fraction = fraction + "0";
				}
			}
		}
		retAmount = full + "." + fraction;
		return retAmount;
	}

//	private float gettingRate(String quotnum, String contid, String pol, String pod, String surid) {
//		float rate = 0;
//		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteCharges, quotnum, contid, pol, pod, surid);
//
//			for (Map<String, Object> row : rows) {
//				rate = Float.parseFloat(row.get("RATE").toString());
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return rate;
//	}

/*	private String getOOG20Id() {

		String id = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getIdforOOGD20);

			for (Map<String, Object> row : rows) {
				id = row.get("CONTAINER_TYPE_ID").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return id;

	}*/
	


	private float fetchingD20Rate(String pol, String pod, String quotationNo) {
		float d20rate = 0;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fetchD20Rate, pol, pod, quotationNo);

			for (Map<String, Object> row : rows) {
				d20rate = Integer.parseInt(row.get("rate").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20rate;
	}

/*	private float fetchingslotloss(String pol, String pod, String quotationNo) {

		float slotloss = 0;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.slotlossqry, pol, pod, quotationNo);

			for (Map<String, Object> row : rows) {
				slotloss = Integer.parseInt(row.get("slotloss").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotloss;
	}*/

	private String convertDecimal(int fraction, double myDouble) {

		StringBuffer decimalPart = new StringBuffer("");
		for (int i = 1; i <= fraction; i++) {
			decimalPart.append("0");

		}
		DecimalFormat format = new DecimalFormat("###0." + decimalPart);
		FieldPosition f = new FieldPosition(0);
		StringBuffer s = new StringBuffer();
		format.format(myDouble, s, f);
		String decimalValue = new String(s);
		return decimalValue;

	}

	private ArrayList getd20d40id() {

		ArrayList d20d40idlist = new ArrayList();

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getIdforD20);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getIdforD40);

			for (Map<String, Object> row : rows) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}
			for (Map<String, Object> row : rows1) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}

			d20d40idlist.add("1"); // M20 FOR MI20
			d20d40idlist.add("2"); // M40 FOR MI40

			d20d40idlist.add("24"); // R20
			d20d40idlist.add("26"); // R40

			d20d40idlist.add("43"); // OOG20
			d20d40idlist.add("52"); // OOG40

			d20d40idlist.add("53"); // RI20
			d20d40idlist.add("54"); // RI40

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20d40idlist;
	}

	private HashMap getingContQtyValueForRI20RI40(String blno) {
		HashMap mapp = new HashMap();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.RI20RI40LoadingQty, blno);

			for (Map<String, Object> row : rows) {
				mapp.put(row.get("CONTAINER_TYPE").toString(), row.get("QUANTITY").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}
//shakthi added - 23-10-2018
	
	private String generatingRefNoSingapore(InvoiceGenerationList listinvoice, String company) throws Exception {
		String query = null;
		String appendstring = null;
		String invoiceNum = null;
		try {
			String location = fetchingLocation(company);
			String year = gettingYear();
//			if (!"DU".equals(location.substring(0, 2).toUpperCase())) {
//				
//           } else {
               int len = ("GSIN" + year).length() + 1;
				
				String sIndexWithPer = "GSIN" + year + "%";
				String sIndex =  "GSIN" + year;
				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_NO_SINGAPORE, 
						new Object[] {sIndex, sIndexWithPer }, String.class);
				
//			}
			System.out.println(invoiceNum);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNum;
	}
	
	private String generatingRefNoMalaysia(InvoiceGenerationList listinvoice, String company) throws Exception {
		String query = null;
		String appendstring = null;
		String invoiceNum = null;
		try {
			String location = fetchingLocation(company);
			String year = gettingYear();
//			if (!"DU".equals(location.substring(0, 2).toUpperCase())) {
//				
//           } else {
               int len = ("GMIN" + year).length() + 1;
				
				String sIndexWithPer = "GMIN" + year + "%";
				String sIndex =  "GMIN" + year;
				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_NO_MALAYSIA, 
						new Object[] {sIndex, sIndexWithPer }, String.class);
				
//			}
//			System.out.println(invoiceNum);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNum;
	}
	//
//	private String generatingInvoicenumber(InvoiceGenerationList listinvoice, String company) throws Exception {
//		String query = null;
//		String appendstring = null;
//		String invoiceNum = null;
//		try {
//			String location = fetchingLocation(company);
//			String year = gettingYear();
////			if (!"DU".equals(location.substring(0, 2).toUpperCase())) {
//				
////				if ("SINGAPORE".equals(location.toUpperCase())){
////				appendstring = "GSIN";
////				}else{
////				appendstring = "GSI"+location.substring(0, 2).toUpperCase();
////				}
////
////				int len = (appendstring + year).length() + 1;
////
////				/*String generateInvoiceNoExceptDubai = "|| coalesce(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
////						+ ")))+1) , decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,5,2,5,3,5,5,5, length(to_char"
////						+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'00001') as CODE "
////						+ "from singleinvoice_hdr	where invoice_no like ";
////
////					query = "select '"+appendstring +year+ "' ";
////					query = query + generateInvoiceNoExceptDubai + "'"+appendstring + year + "%'";*/
////				String sIndexWithPer = appendstring + year + "%";
////				String sIndex = appendstring + year;
////				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_SIN_INVOICE_NO, 
////						new Object[] {sIndex,sIndexWithPer }, String.class);
//				
//
////			} else {
//
//				int len = ("MOS" + year).length() + 1;
//				/*String generateInvoiceNo = "|| coalesce(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
//						+ ")))+1), decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,5,2,5,3,5,5,5, length(to_char"
//						+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'00001') as CODE "
//						+ "from singleinvoice_hdr	where invoice_no like ";
//
//				query = "select 'DIN" + year + "' ";
//				query = query + generateInvoiceNo + "'DIN" + year + "%'";
//*/
//				String sIndexWithPer = "MOS" + year + "%";
//				String sIndex =  "MOS" + year;
//				if( listinvoice.getSectorCode().equals("CSC")){
//					sIndexWithPer = "SSI" + year + "%";
//					sIndex =  "SSI" + year;	
//				}
//				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_NO, 
//						new Object[] {sIndex, sIndexWithPer }, String.class);
//				
////			}
//			System.out.println(invoiceNum);
//		
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return invoiceNum;
//	}
	
	
	private String generatingInvoicenumber(InvoiceGenerationList listinvoice, String company) throws Exception {
	    String invoiceNum = null;
	    try {

	        String year = gettingYear();

	        // Step 1: Get max MIN value (fixed position)
	        Integer maxMin = jdbcTemplate.queryForObject(
	                "SELECT COALESCE(MAX(SUBSTRING(invoice_no, 6)::INT),0) " +
	                "FROM singleinvoice_hdr WHERE invoice_no LIKE ?",
	                new Object[]{"MIN" + year + "%"},
	                Integer.class
	        );

	        String sIndex;
	        String sIndexWithPer;

	        // Step 2: Decide pattern
	        if (maxMin < 500) {
	            sIndex = "MIN" + year;
	            sIndexWithPer = sIndex + "%";
	        } else {
	            sIndex = "MOS" + year;
	            sIndexWithPer = sIndex + "%";
	        }

	        // Step 3: Sector override
	        if ("CSC".equals(listinvoice.getSectorCode())) {
	            sIndex = "SSI" + year;
	            sIndexWithPer = sIndex + "%";
	        }

	        // Step 4: Generate next invoice number
	        invoiceNum = jdbcTemplate.queryForObject(
	                "SELECT ? || LPAD((" +
	                "CASE " +
	                " WHEN ? LIKE 'MOS%' THEN " +
	                "   GREATEST(COALESCE(MAX(SUBSTRING(invoice_no, 6)::INT),0), 500) + 1 " +
	                " ELSE " +
	                "   COALESCE(MAX(SUBSTRING(invoice_no, 6)::INT),0) + 1 " +
	                "END" +
	                ")::TEXT,5,'0') " +
	                "FROM singleinvoice_hdr WHERE invoice_no LIKE ?",
	                new Object[]{sIndex, sIndex, sIndexWithPer},
	                String.class
	        );

	        System.out.println("Generated Invoice No: " + invoiceNum);

	    } catch (Exception e) {
	        e.printStackTrace();
	        throw e;
	    }
	    return invoiceNum;
	}

	private String fetchingLocation(String company) throws SQLException {
		String locationName = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fetchingLocation, company);

			for (Map<String, Object> row : rows) {
				locationName = row.get("LOCATION").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return locationName;
	}

	private String gettingYear() {
		String year = null;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.gettingYear);

			for (Map<String, Object> row : rows) {
				year = row.get("year").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return year;
	}

	private int insertInvoice(String invoiceNumber, InvoiceGenerationList listinvoice, String total, String userId, String company, boolean chktax,String mode)
			throws Exception {
		int cnt = 0;

		double totLocal = 0;
		double totUSD = 0;
		// listinvoice.setExRate("1");
		if ("C0002".equals(company) && chktax) {

			double finaltotalWithExrate = Integer.parseInt(listinvoice.getExRate()) * Double.parseDouble(total);

			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));

			float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));

			float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

			// Here calculating the total for every surcharges
			totLocal = finaltotalWithExrate + serviceTaxL + educationCESSL + Higher_edu_cessL;
			// System.out.println(finaltotalWithExrate+":"+serviceTaxL+":"+educationCESSL+""+Higher_edu_cessL);
			float serviceTaxUSD = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((Double.parseDouble(total) * 12) / 100))));
			float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
			float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));
			// Here calculating the total for every surcharges
			totUSD = Double.parseDouble(total) + serviceTaxUSD + educationCESSUSD + Higher_edu_cessUSD;
			// System.out.println(Double.parseDouble(total)+":"+serviceTaxUSD+":"+educationCESSUSD+":"+Higher_edu_cessUSD);
		} else {
			totLocal = Double.parseDouble(listinvoice.getExRate()) * Double.parseDouble(total);
			totUSD = Double.parseDouble(total);
		}
		try {

			List sectorList = new ArrayList();
			String taxFlag = "N";
			if("C0002".equals(company)){
				taxFlag = "Y";
			}
//			if(listinvoice.getSectorCode()!=null && listinvoice.getSectorCode().equals("CCG SERVICE")) {
//				cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice_Man_crtdt_HDR, invoiceNumber,listinvoice.getSailingDate(), listinvoice.getSubmitMlo().trim(), listinvoice.getSubmitPayer(),
//						listinvoice.getCurrency(), Double.valueOf((listinvoice.getExRate())), totUSD, totLocal, userId, listinvoice.getQuotationNo(), company,taxFlag, "",mode,listinvoice.getReferenceNo());				
//			}else {
			double dExchangeRate = 0.0;
			String todayDate = LocalDate.now()
			        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			dExchangeRate = commonUtilityService.getLocalCurrencyExRate(todayDate);
			
			double AEDTotal = dExchangeRate * totUSD;
			
				cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice_HDR, invoiceNumber, listinvoice.getSubmitMlo().trim(), listinvoice.getSubmitPayer(),
						listinvoice.getCurrency(), Double.valueOf((listinvoice.getExRate())), totUSD, totLocal, userId, listinvoice.getQuotationNo(), company,taxFlag, "",mode,listinvoice.getReferenceNo(),AEDTotal, listinvoice.getAllInRate() != null ? listinvoice.getAllInRate() : false);	
//			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cnt;
	}
	

	private String getAccountHead(String payerid) {
		String accountHead = "";
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getAccount, payerid);

			for (Map<String, Object> row : rows) {
				accountHead = row.get("ACCT_HEAD_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return accountHead;

	}

	private String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}

	private void addInvoiceConDtl(String invoiceNo, String containerId, String surchageid, int quantity, float rate,String pol,String pod, float lumpsumrate,String vatType,String vatPerc, String exgRate,float quotCurrencyRate,InvoiceGenerationList listinvoice) throws Exception {

		try {

			/*
			 * if (surchageid.equals("SC0065") && containerId.equals("11"))
			 * containerId = "24";
			 * 
			 * if (surchageid.equals("SC0065") && containerId.equals("14"))
			 * containerId = "26";
			 */

			double bc_amount =0,tc_amount =0,bc_vat =0,tc_vat=0,aed_vat =0,aed_of =0, aed_exg_rate = 3.6725 , vat_per =0;
			
			bc_amount = quantity * rate + lumpsumrate ;
			
			if(!listinvoice.getQuoteCurrency().equals("USD")) {
				tc_amount = quantity * quotCurrencyRate;
			}else {
				tc_amount = bc_amount * Double.parseDouble(exgRate);				
			}
			
			aed_of = bc_amount * aed_exg_rate;
			
			
			if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatType))){
				
				if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatPerc))){
					
					vat_per = Double.parseDouble(vatPerc);
					
					bc_vat = bc_amount * Double.parseDouble(vatPerc) / 100;
					
					tc_vat = tc_amount * Double.parseDouble(vatPerc) / 100;
					
					aed_vat = aed_of * Double.parseDouble(vatPerc) / 100;
				}
				
			}
			
		///	invoice_no, container_id, sur_id, qty, rate,pol,pod,lumpsum_rate,vat_type,vat_perc,vat_amt_aed,vat_exg_rate,of_amount_aed,vat_bc,vat_tc,amount_bc,amount_tc
			double dExchangeRate = 0.0;
			String todayDate = LocalDate.now()
			        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			dExchangeRate = commonUtilityService.getLocalCurrencyExRate(todayDate);
			
			double AEDTotal = dExchangeRate * bc_amount;
			
			int rows = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice2, invoiceNo.toUpperCase(), Integer.parseInt(containerId),
					surchageid.toUpperCase(), quantity, rate,pol,pod,lumpsumrate,CommonUtil.returnEmptyForNull(vatType),vat_per,
					aed_vat,aed_exg_rate,aed_of,bc_vat,tc_vat,bc_amount,tc_amount,quotCurrencyRate,AEDTotal);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public InvoiceGenerateResultBean gettingShowingDetails(InvoiceSummary summaryList, InvoiceGenerateResultBean invoiceGenerateResultBean)
			throws CustomException {

//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.gettingShowingDetails, summaryList.getSummryQuotationNo(),
				summaryList.getSummryPol(), summaryList.getSummryPod());

		for (Map<String, Object> row : rows) {
			String remarks = "";
			if (row.get("remarks") != null)
				remarks = row.get("remarks").toString();

			invoiceGenerateResultBean.setSummaryMlo(row.get("mlo_id").toString());
			invoiceGenerateResultBean.setSummaryPayer(row.get("shipper_id").toString());
			invoiceGenerateResultBean.setSumaryRemarks(remarks);

		}

		return invoiceGenerateResultBean;
	}

	@Override
	public String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException {
		String validtill = "";
		String slot = gettingslotcode(summryBlno);
		String subSlot = gettingSubSlotName(summryBlno);
		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows;


		if ("BA1000".equals(slot)) {
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTill, summryQuotationNo, summryBlno);
		} else {
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTill1, summryQuotationNo, summryBlno);
		}
		for (Map<String, Object> row : rows) {
			validtill = row.get("validdate").toString();
		}

		return validtill;
	}
	
	@Override
	public String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException {
		String validtill = "";
		String slot = gettingslotcode(summryBlno);

//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows;


		if ("BA1000".equals(slot)) {
			if(isPolChange){
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTillPortChange, summryQuotationNo, summryBlno);
			}else{
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTillPodChange, summryQuotationNo, summryBlno);	
			}
		} else {
			if (isPolChange) {
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTillNonSSFPolChange, summryQuotationNo, summryBlno);
			}else{
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.validTillNonSSFPodChange, summryQuotationNo, summryBlno);	
			}
		}
		for (Map<String, Object> row : rows) {
			validtill = row.get("validdate").toString();
		}

		return validtill;
	}
	

	private String gettingslotcode(String blno) {
		String slotcode = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotname, blno);
			for (Map<String, Object> row : rows) {
				slotcode = row.get("COMPANY_CODE").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotcode;
	}

	@Override
	public ArrayList container() throws CustomException {

		ArrayList container_typeList = new ArrayList();

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerType);
			for (Map<String, Object> row : rows) {
				InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
				invoiceGenerateResultBean.setContainerType(row.get("container_type").toString());
				container_typeList.add(invoiceGenerateResultBean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return container_typeList;

	}

	@Override
	public ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		ArrayList newList;

		ArrayList containerList = new ArrayList();

		String special = getSpecialTerm(summryBlno);
		
		String billingTerms = getBillingTerms(summryBlno);
		
		String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{summryBlno},String.class);
		
		String sectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{summryBlno},String.class);
		
		boolean isSectorQuot = false;
		
		String OOGSlotClassValue = getOOGSlotValue(summryBlno);

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		
		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		
		
		String SURCHARGE_CODE_THC=AccountsConstants.SURCHARGE_CODE_THC;
		int quantity = 0;
		float rate = 0;
		float slotloss = 0;
		int sno = 1;
		float ofrate = 0;
		try {
//			boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,summryPol,summryPod},Boolean.class);
			
			boolean isIsoBased = true;

			
			/////to check either POL or POd based ISO
			if(isIsoBased==false){
				isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,summryPol,summryPod},Boolean.class);	
			}
			
//			if(sector.matches("BMS|JJS|UAE-UMQ") && (summryPol.contains("JEA") || summryPod.contains("JEA") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (summryPol.matches("JCT|CICT|SAGT") || summryPod.matches("JCT|CICT|SAGT") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("GALEX|CISC|CSC") && (summryPol.matches("MYPKL|MYPKG") || summryPod.matches("MYPKL|MYPKG") ) ){
//				isIsoBased = true;
//			}
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, summryQuotationNo,summryPol,summryPod,sector);
			
			for (Map<String, Object> row3 : rows5) {
			
				if(row3.get("sector") != null){
				isSectorQuot = true;
				}
									
			}		
			
			String phcPayer = getPhcPayer(summryQuotationNo, summryPol, summryPod,isIsoBased);
			ArrayList surchargeList = null; 
			
		
				
				if(!phcPayer.equals("")){
					surchargeList = surchargeListWithoutThc(summryQuotationNo, summryPol, summryPod,sector,isSectorQuot,isIsoBased);
				}else{
					surchargeList = surchargeList(summryQuotationNo, summryPol, summryPod,sector,isSectorQuot,isIsoBased);	
				}	
				
				
	
			
			//ArrayList surchargeList = surchargeList(summryQuotationNo, summryPol, summryPod);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);
			ArrayList imcoList = getDI20DI40(summryBlno);

			String imcoRemarks = "";
			// if (imcoList.get(5) != null && !imcoList.get(5).equals("")) {
			// imcoRemarks = imcoList.get(5).toString();
			// }

			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			for (int i = 0; i < surchargeList.size(); i++) {
				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				newList = new ArrayList();
				InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeName, surchargeList.get(i).toString());

				for (Map<String, Object> row : rows) {

					invoiceGenerateResultBean.setSurchargeName(row.get("sur_name").toString());
					invoiceGenerateResultBean.setSummarySlno(String.valueOf(sno));
					sno++;
				}

				for (int j = 0; j < containerIdList.size(); j++) {
					
					float tmpTotal = 0;

					quantity = gettingQuantityNew(summryBlno, containerNameList.get(j).toString());
					
					
					/*THC UMQASR*/
					String listString =  StringUtils.join(surchargeList);
					 
					if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD)) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

						if (containerIdList.get(j).toString().equals("1")
							&& Integer.parseInt(imcoList.get(2).toString())
								> 0) {
							quantity =
								quantity
									- Integer.parseInt(
										imcoList.get(2).toString());
						}

						if (containerIdList.get(j).toString().equals("2")
							&& Integer.parseInt(imcoList.get(3).toString())
								> 0) {
							quantity =
								quantity
									- Integer.parseInt(
										imcoList.get(3).toString());
						}

						if (containerIdList.get(j).toString().equals("11")
							&& Integer.parseInt(imcoList.get(0).toString())
								> 0) {
							quantity =
								quantity
									- Integer.parseInt(
										imcoList.get(0).toString());
						}

						if (containerIdList.get(j).toString().equals("14")
							&& Integer.parseInt(imcoList.get(1).toString())
								> 0) {
							quantity =
								quantity
									- Integer.parseInt(
										imcoList.get(1).toString());
						}
						
                        if (containerIdList.get(j).toString().equals("43") 
                        		|| containerIdList.get(j).toString().equals("52")
                        		|| containerIdList.get(j).toString().equals("24")
                        		|| containerIdList.get(j).toString().equals("26")
                        		|| containerIdList.get(j).toString().equals("53")
                        		|| containerIdList.get(j).toString().equals("54")) {
                            quantity = 0;
					    }

					}
					
					/*End*/

					rate = gettingRateNew(summryQuotationNo, containerNameList.get(j).toString(), summryPol, summryPod,	surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);

					
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
						
						if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
							quantity = 0;	
						}
						
						ArrayList imcoflexilist = getIMCOFLEXI(summryBlno);

						if (containerIdList.get(j).toString().equals("11")) {
							if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
								quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
							}
							
							if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
								quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
							}
							
						}

						if (containerIdList.get(j).toString().equals("14")) {
							
							if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
								quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
							}
							
							if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
								quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
							}  
						}
						
						
						
						
						if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
							
							
							if(sectorCompany.equals("C0003")){
								
						     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity> 0) {
						    	 
										   float lumpsumRate = 0;
										   
										   lumpsumRate = gettingLumpsumRate(summryQuotationNo, summryPol,summryPod, sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
											
										   if(lumpsumRate > 0){
											   //rate = lumpsumRate;
											   rate = (lumpsumRate/quantity);
											   tmpTotal = lumpsumRate;
										   }
										   
							}
						     
						}
							
						}						
						
					 
					}
					
					/*OOG THC*/
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)) {

						quantity = 0;

						ArrayList getOOGQty = getOOGQty(summryBlno);

						//ArrayList d20d40idlist = getd20d40id();
						

						if (containerIdList.get(j).toString().equals("43")) {
							if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
								quantity = Integer.parseInt(getOOGQty.get(0).toString());

							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("52")) {
							if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
								quantity = Integer.parseInt(getOOGQty.get(1).toString());
							} else {
								quantity = 0;
							}
						}
						

					}
					
					/*End*/
					
					/*SGC for OOG*/
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

						quantity = 0;

						ArrayList getOOGQty = getOOGQty(summryBlno);

						//ArrayList d20d40idlist = getd20d40id();
						
						if (summryPol.matches("UQR|ICT") || summryPod.matches("UQR|ICT")) {

						if (containerIdList.get(j).toString().equals("43")) {
							if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
								quantity = Integer.parseInt(getOOGQty.get(0).toString());

							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("52")) {
							if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
								quantity = Integer.parseInt(getOOGQty.get(1).toString());
							} else {
								quantity = 0;
							}
						}
						
						}

					}
					
					/*End*/
					
					/*Code added for OOG at 19.1.16*/
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {

						quantity = 0;
						
				     if (Integer.parseInt(OOGSlotClassValue) > 0) {
				    	 
							
							if (containerIdList.get(j).toString().equals("11")) {
								
								   float lumpsumRate = 0;
								   
								   lumpsumRate = gettingLumpsumRate(summryQuotationNo, summryPol,summryPod, sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
									
								   if(lumpsumRate > 0){
									   rate = lumpsumRate;
								   }
								   
								
								quantity = Integer.parseInt(OOGSlotClassValue);
                               

							} 
						
					}


					}
					
					
					/*End*/
					

					// New Code added at 9.11.15

					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

						quantity = 0;

						ArrayList referQtyList = getReeferQty(summryBlno);

						ArrayList d20d40idlist = getd20d40id();

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
							if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
								quantity = Integer.parseInt(referQtyList.get(0).toString());

							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
							if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
								quantity = Integer.parseInt(referQtyList.get(1).toString());
							} else {
								quantity = 0;
							}
						}
						
						if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
							if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
								quantity = Integer.parseInt(referQtyList.get(2).toString());

							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
							if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
								quantity = Integer.parseInt(referQtyList.get(3).toString());
							} else {
								quantity = 0;
							}
						}

					}

					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

						quantity = 0;
					
					}

					// End
					
					//ODO S/C 21.6.16
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

						quantity = 0;

						ArrayList di20di40list = getDI20DI40(summryBlno);

						ArrayList d20d40idlist = getd20d40id();
						
						
						if (containerIdList.get(j).toString().equals("11")) {
							if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(16).toString());
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("14")) {
							if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(17).toString());
							} else {
								quantity = 0;
							}
						}
						
						
						if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
							quantity = 0;
						}
						
						
					}

					if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
						//////For reefer IMCO alone///////
						quantity = 0;
						if (containerIdList.get(j).toString().equals("53")) {
								quantity = Integer.parseInt(imcoList.get(6).toString());
						}

						if (containerIdList.get(j).toString().equals("54")) {
							quantity = Integer.parseInt(imcoList.get(7).toString());
						}
					}
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
							|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
						quantity = 0;

						ArrayList di20di40list = getDI20DI40(summryBlno);
						ArrayList d20d40idlist = getd20d40id();
						
						
						
						
						//OOG IMCO 31.3.16
						
						if (containerIdList.get(j).toString().equals("43")) {
							if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
								//if(special.equals("IMOOG20")){
								quantity = Integer.parseInt(di20di40list.get(14).toString());
								//}
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("52")) {
							if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
								//if(special.equals("IMOOG40")){
								quantity = Integer.parseInt(di20di40list.get(15).toString());
								//}
							} else {
								quantity = 0;
							}
						}
						
						//END

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
							if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(0).toString());
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
							if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(1).toString());
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
							if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
								/*
								 * Code changed for MTY IMCO Containers to
								 * Take charge from IMCO Surchrge at 6.3.14
								 */
								quantity = Integer.parseInt(di20di40list.get(2).toString());
								// quantity = 0;
								/* End */
								
							} else {
								quantity = 0;
							}
						}
						if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
							if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
								/*
								 * Code changed for MTY IMCO Containers to
								 * Take charge from IMCO Surchrge at 6.3.14
								 */
								// quantity = 0;
								quantity = Integer.parseInt(di20di40list.get(3).toString());
								
							} else {
								quantity = 0;
							}
						}
						
						
						//DI45
						
						if (containerIdList.get(j).toString().equals("20")) {
							if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(18).toString());
								
							} else {
								quantity = 0;
							}
						}

						// here fetch RI20,RI40 values
						HashMap Imcomap = new HashMap();
						// Imcomap =
						// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
						Imcomap = getValueRI20RI40(summryBlno);

						String RI20QTY = null;
						String RI40QTY = null;
						if (Imcomap.isEmpty()) {
							RI20QTY = "0";
							RI40QTY = "0";
						} else {
							RI20QTY = String.valueOf(Imcomap.get("RI20"));
							RI40QTY = String.valueOf(Imcomap.get("RI40"));
						}
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
							if (!"null".equals(RI20QTY)) {
								quantity = Integer.parseInt(RI20QTY);
							} else {
								quantity = 0;

							}
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

							if (!"null".equals(RI40QTY)) {
								quantity = Integer.parseInt(RI40QTY);

							} else {

								quantity = 0;
							}
						}
						
						ArrayList imcoflexilist = getIMCOFLEXI(summryBlno);
						if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
							//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
//									System.out.println("57" + quantity);
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
//									System.out.println("58" + quantity);
								} else {
									quantity = 0;
								}
							}
						}

						if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
								&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
								&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
								&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
								&& (!(containerIdList.get(j).toString().equals("20"))) 
								&& (!(containerIdList.get(j).toString().equals("53"))) 
								&& (!(containerIdList.get(j).toString().equals("54")))
								&& (!(containerIdList.get(j).toString().equals("43")))
								&& (!(containerIdList.get(j).toString().equals("52")))
								&& (!(containerIdList.get(j).toString().equals("57")))
								&& (!(containerIdList.get(j).toString().equals("58")))) {
							quantity = 0;
						}
						// hidden at 25.08.14
						// }
						
							/* listString =  StringUtils.join(surchargeList);
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
								&& (listinvoice.getSubmitPol().equals("QAHMD") || (listinvoice.getSubmitPod().equals("QAHMD")))){
					  
								quantity = 0;
							 
						}*/
					}

					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

						quantity = 0;
						if (!ImcoFiveOne) {

							ArrayList di20di40list = getDI20DI40(summryBlno);
							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

								quantity = 0;

							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

								quantity = 0;

							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;

								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

									quantity = Integer.parseInt(di20di40list.get(3).toString());

								} else {
									quantity = 0;

								}
							}
						}

					}

					// /////////MT CONTAINERCHARGES//////////
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//						quantity = 0;
						if ((summryPol.matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") && (summryPod.matches("AEJE1|AEJE2|AEJE3|AEJE4")))
								|| (summryPol.matches("AEJE1|AEJE2|AEJE3|AEJE4") && (summryPod.matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")))) {
							ArrayList di20di40list = gettingQuantity(summryBlno);
							// ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
						}
					}
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

						quantity = 0;
						ArrayList di20di40list = gettingQuantity(summryBlno);

						if (containerIdList.get(j).toString().matches("1")) {
							if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(0).toString());

							} else {
								quantity = 0;
							}
						}
						if (containerIdList.get(j).toString().matches("2")) {
							if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(1).toString());

							} else {
								quantity = 0;
							}
						}
						if (containerIdList.get(j).toString().matches("3")) {
							if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
								quantity = Integer.parseInt(di20di40list.get(2).toString());

							} else {
								quantity = 0;
							}
						}
					}
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

						quantity = 0;

						ArrayList imcoflexilist = getIMCOFLEXI(summryBlno);

						//ArrayList d20d40idlist = getd20d40id();

						if (containerIdList.get(j).toString().equals("57")) {
							if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
								quantity = Integer.parseInt(imcoflexilist.get(2).toString());
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("58")) {
							if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
								quantity = Integer.parseInt(imcoflexilist.get(3).toString());
							} else {
								quantity = 0;
							}
						}

					}

					/* End */

					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
						ArrayList imcoflexilist = getIMCOFLEXI(summryBlno);
						ArrayList d20d40idlist = getd20d40id();
						quantity = 0;

						if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
							if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
								quantity = Integer.parseInt(imcoflexilist.get(0).toString());
							} else {
								quantity = 0;
							}
						}

						if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
							if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
								quantity = Integer.parseInt(imcoflexilist.get(1).toString());
							} else {
								quantity = 0;
							}
						}

					}
					
					boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),summryQuotationNo, summryPol, summryPod);

					if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
						rate=0;
					}
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
						//rate=0;
						quantity = 0;
					}
					
					if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
						//rate=0;
						quantity = 0;
					}
					
					if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
						//rate=0;
						quantity = 0;
					}
					
					if ((surchargeList.get(i).toString().equals("SC0014") || surchargeList.get(i).toString().equals("SC0031") || surchargeList.get(i).toString().equals("SC0045")) && special.equals("OT/FR IG") ){
						//rate=0;	
						quantity = 0;
					}
					if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
						quantity = 0;
					}
					//////////For IMCO+OOG//////
					/////////For IMCO+IG//////
					if(special.equals("IMCO+IG") && containerIdList.get(j).toString().matches("11|14") && 
							surchargeList.get(i).toString().matches("SC0025|SC0042|SC0073") ){
						if(surchargeList.get(i).toString().matches("SC0025")){
							/////ot fr surcharge for non imco////
							if(containerIdList.get(j).toString().matches("11")){
								quantity = 0;									
							}else if(containerIdList.get(j).toString().matches("14")){
								quantity = 0;	
							}
						}
						if(surchargeList.get(i).toString().matches("SC0042")){
							/////ot fr surcharge for non imco////
							if(containerIdList.get(j).toString().matches("11")){
								quantity = quantity- Integer.parseInt(imcoList.get(0).toString());									
							}else if(containerIdList.get(j).toString().matches("14")){
								quantity = quantity- Integer.parseInt(imcoList.get(1).toString());	
							}
						}
						if(surchargeList.get(i).toString().matches("SC0073")){
							if(containerIdList.get(j).toString().matches("11")){
								quantity = Integer.parseInt(imcoList.get(0).toString());									
							}else if(containerIdList.get(j).toString().matches("14")){
								quantity = Integer.parseInt(imcoList.get(1).toString());	
							}
						}
					}
					
					if( (!special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073")) || (special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073") && !containerIdList.get(j).toString().matches("11|14")) ){
						quantity = 0;
					}
					
					
					//////////For IMCO+IG//////
					
					
					if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
							(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
						quantity = 0;
					}
					if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
							(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
						quantity = 0;
					}
					if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
							(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
						quantity = 0;
					}
					if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
							(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
						quantity = 0;
					}
					if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
							(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
						quantity = 0;
					}
					if(!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
						quantity = 0;
					}
					if(!special.matches("ENTRY AND EXIT SURCHARGE") && !billingTerms.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
						quantity = 0;
					}
					
					if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
						//rate=0;
						quantity = 0;
					}

					newList.add(new Integer(quantity));
					newList.add(new Float(rate));
					invoiceGenerateResultBean.setRatelist(newList);
					total = quantity * rate;
					
					if(tmpTotal > 0){
					total	= tmpTotal;
					}

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

					tot = tot + total;
				}

				invoiceGenerateResultBean.setMtQty(mtQty);
				invoiceGenerateResultBean.setMtAmt(fractionTruncating(mtAmt));

				invoiceGenerateResultBean.setLdnQty(ldnQty);
				invoiceGenerateResultBean.setLdnAmt(fractionTruncating(ldnAmt));

				invoiceGenerateResultBean.setTotQty(mtQty + ldnQty);
				invoiceGenerateResultBean.setTotal(fractionTruncating(tot));

				containerList.add(invoiceGenerateResultBean);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return containerList;

	}


/*	private String CheckingImcoForRI20(String quotno, String pol, String pod, String surCode) {
		String sendmsg = "no";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoRI20New, quotno, quotno, pol, pod, surCode);

			if (rows.size() > 0) {
				sendmsg = "yes";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sendmsg;
	}*/

/*	private String CheckingImcoForRI40(String quotno, String pol, String pod, String surCode) {
		String sendmsg = "no";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoRI40New, quotno, quotno, pol, pod, surCode);

			if (rows.size() > 0) {
				sendmsg = "yes";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sendmsg;
	}*/

	private String CheckingImcoForRI20RI40(String quotno, String pol, String pod) {
		String sendmsg = "no";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImco, quotno, quotno, pol, pod);

			if (rows.size() > 0) {
				sendmsg = "yes";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sendmsg;
	}

	private String checkslotlossrate(InvoiceGenerateResultBean invoiceGenVal) throws SQLException {
		String flag = null;
		String msg = null;
		int oogslotlossqty = 0;
		try {
			oogslotlossqty = getoogslotlossqty(invoiceGenVal.getSubmitBlno());

			if (oogslotlossqty > 0) {

//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.slotlossqry, invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), invoiceGenVal.getSubmitQuotationNo());
				if (rows.size() > 0) {
					for (Map<String, Object> row : rows) {
						if (Double.parseDouble(String.valueOf(row.get("slotloss"))) >= 0) {
							flag = "yes";
						} else {
							flag = "no";
						}
					}
				} else {
					flag = "no";
				}

			} else {
				msg = "NoNeed";
			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}

	private int getoogslotlossqty(String blno) throws SQLException {
		ResultSet rs = null;
		int slotlossqty = 0;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.oogslotclassquery, blno);

			for (Map<String, Object> row : rows) {
				slotlossqty = Integer.parseInt(row.get("OOG_SLOT_LOSS").toString());

			}

		} catch (Exception e) {
		}

		return slotlossqty;
	}

//	private String CheckOFQtyandRate(String quotno, String blno, String pol, String pod) {
//		int quantity = 0;
//		int rate = 0;
//		String flag = "pass";
//		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";
//
//		ArrayList oflist = new ArrayList();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//		try {
//
//			ArrayList container_List = containerListForCheckOf();
//			ArrayList containerIdList = (ArrayList) container_List.get(0);
//			ArrayList containerNameList = (ArrayList) container_List.get(1);
//
//			// Get container quantity and rates for each container id
//			for (int j = 0; j < containerIdList.size(); j++) {
//
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQty, blno,
//						containerIdList.get(j).toString());
//
//				for (Map<String, Object> row : rows) {
//
//					if ("pass".equals(flag)) {
//						if (Integer.parseInt(row.get("CONTAINER_TYPE_ID").toString()) > 0) {
//							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteCharges, quotno,
//									containerIdList.get(j).toString(), pol, pod, SURCHARGE_CODE_OF);
//
//							for (Map<String, Object> row2 : rows1) {
//								if (Integer.parseInt(row2.get("rate").toString()) == 0) {
//									flag = blno;
//								} else {
//									flag = "pass";
//								}
//							}
//						} else {
//							flag = blno;
//						}
//
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return flag;
//	}

	private ArrayList containerListForCheckOf() throws SQLException {
		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerlistforOF);

			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id"));
				nameList.add(row.get("container_type"));

			}

			list.add(idList);
			list.add(nameList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return list;

	}

	private String checkSlotssfAvail(String blno) {
		ResultSet rs = null;
		String flag = "GREEN";
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.checkSlotssfAvail, blno);

			for (Map<String, Object> row : rows) {
				flag = row.get("SLOT_CODE").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/*
	 * private String checkSlotAvail(String blno) { String flag = "RED"; try {
	 * 
	 * JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	 * 
	 * List<Map<String, Object>> rows =
	 * jdbcTemplate.queryForList(InvoiceGenerateQuery.checkSlotAvail, blno);
	 * 
	 * for (Map<String, Object> row : rows) { flag = row.get("FLAG").toString();
	 * 
	 * } System.out.println(blno + "-" + flag);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return flag; }
	 */

	@Override
	public InvoicePrint printInvoice(String invoiceNo, String compLoc) {
		InvoicePrint invoice = new InvoicePrint();
		String payer = "";
		String currency = "";
		double totalAED = 0;
		double totalUSD = 0;

		ResultSet rs = null;
		double aed = 0;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";

		try {
			invoice.setLoginlocationName(compLoc);
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.printAddress, invoiceNo);
			for (Map<String, Object> row : rows) {
				invoice.setInvoiceNo(row.get("INVOICE_NO").toString());
				String tax = taxValue(row.get("taxdate").toString());
				invoice.setTaxValue(tax);
				invoice.setInvoiceDate(row.get("taxdate").toString());
				invoice.setAddress1(row.get("ADDRESS1").toString());
				invoice.setAddress2(row.get("ADDRESS2").toString());
				invoice.setFaxNo(row.get("FAX_NO").toString());
				invoice.setPhoneNo(row.get("OFFICE_TELEPHONE").toString());
				currency = trim(row.get("CURRENCY").toString());
				invoice.setExchangeRate(row.get("EXCHANGE_RATE").toString());
				totalUSD = Double.parseDouble(row.get("TOTAL").toString());
				totalAED = Double.parseDouble(row.get("AMTTOTAL").toString());
				invoice.setCurrency(currency);

				String voyagewithdir = getVoyage(row.get("INVOICE_NO").toString());

				invoice.setVoyageIdwithdir(voyagewithdir);
				invoice.setTotalUSD(totalUSD);
				invoice.setTotalAED(totalAED);

				invoice.setPayerId(row.get("agent").toString());
				invoice.setMloId(row.get("customer").toString());
				String sPayerName = "";

				if (payer.matches("BA0159|BA0161|BA0162|BA1314|BA1846|ML2207|ML2262|ML2263|ML2886|BA0163")) {

					sPayerName = payer(payer);

					invoice.setCoBean("MAERSK LINE A/S");
					invoice.setPayer("C/O " + sPayerName);
					invoice.setCoBeanFlag("Y");
				} else {
					invoice.setPayer(payer(payer));
				}

				invoice.setPayerName(payershort(payer));
				invoice.setCurrencyName(currency(currency));
				invoice.setAedWords(currencyInWords(invoice.getTotalAED(), invoice.getCurrency(), ""));
				invoice.setUsdWords(currencyInWords(invoice.getTotalUSD(), "USD", ""));
				printInvoice1(invoiceNo, invoice);

				String wonum = woNo(invoiceNo);
				invoice.setWonum(wonum);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			currFractionAED = currencyFraction(currency);
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
			invoice.setStrTotalAED(strTotalAED);
			invoice.setStrTotalUSD(strTotalUSD);

		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcomaddress, invoiceNo);

			for (Map<String, Object> row : rows) {
				invoice.setLocationId(row.get("SI_COMPANY_CODE").toString());
				invoice.setSubInvoice(row.get("invoice").toString());
				invoice.setLocationname(row.get("LOCATION").toString());
				invoice.setOfficeName(row.get("company_name").toString());
				invoice.setFooteraddr(row.get("address").toString());
				invoice.setFooterph_no(row.get("ph_no").toString());
				invoice.setFooterfax_no(row.get("fax_no").toString());
				invoice.setFootermail(row.get("email").toString());

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return invoice;
	}

	public String taxValue(String date) {
		String tax = null;

//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.taxquery, date);

			for (Map<String, Object> row : rows) {
				tax = row.get("SERV_TAX").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tax;
	}

	protected String trim(String str) {
		String returnString = "";
		if (str != null)
			returnString = str.trim();
		else
			returnString = "-";
		return returnString;
	}

	private String getVoyage(String invoice_id) throws SQLException {

		String voyagewithdir = null;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getVoyagewithdir, invoice_id);

			for (Map<String, Object> row : rows) {
				voyagewithdir = row.get("voyage").toString();
			}

			if ("".equals(voyagewithdir) || voyagewithdir == null) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.vesselVoyage1, invoice_id);

				for (Map<String, Object> row : rows1) {
					voyagewithdir = row.get("voyage").toString();
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyagewithdir;
	}

	private String payer(String payer) throws SQLException {
		String payerName = null;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPayer, payer);

			for (Map<String, Object> row : rows) {
				payerName = row.get("company_name").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payerName;

	}

	private String payershort(String payer) throws SQLException {

		String payershrtName = null;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.payershortname, payer);

			for (Map<String, Object> row : rows) {
				payershrtName = row.get("mlo").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payershrtName;
	}

	private String currency(String currency) throws SQLException {
		String currencyName = "";

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getCurrency, currency);

			for (Map<String, Object> row : rows) {
				currencyName = row.get("currency_name").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return currencyName;

	}

	public String currencyInWords(double amount, String curr, String smallCurrency) {

		String return_str = "";
		if (amount == 0) {
			return_str = "Zero";
		}
		double dupAmount = amount;
		long intAmount = (long) amount;
		int fils = 0;
		String str_amount = inWords(intAmount);
		String str_fils = inWords(fils);

		if (intAmount == 0) {

			if (fils == 0) {
				return_str = "Zero";
			} else {
				return_str = str_fils + smallCurrency;

			}

		} else {

			if (fils == 0) {

				return_str = "(" + curr + str_amount + ")";

			} else {

				return_str = "(" + curr + str_amount + " and " + fils + "/100 only)";
			}

		}
		return return_str;

	}

	public String inWords(long val) {

		double ibillion = val / 1000000000;

		long billion = (long) (ibillion);

		val = val - billion * 1000000000;

		float imillion = val / 1000000;

		int million = (int) (imillion);

		val = val - million * 1000000;

		float ithousand = val / 1000;

		int thousand = (int) ithousand;

		float ihundred = (val - (thousand * 1000));

		int hundred = Math.abs((int) (ihundred));

		String return_str = convert1(hundred);

		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		if (billion != 0) {

			String str_billion = convert1(billion);

			if (return_str == "")
				return_str = str_billion + " Billion";
			else
				return_str = str_billion + " Billion  " + return_str;

		}
		return return_str;

	}

	public String convert1(long value) {
		float ihundred;
		int ten;
		long val;
		val = value;
		String convert = null;

		if (val > 99) {
			ihundred = val / 100;
			int hundred = (int) ihundred;
			val = (val - (hundred * 100));
			String str_hundred = "";

			if (hundred >= 1)
				str_hundred = convert1(hundred);

			if (val == 0)
				convert = str_hundred + " Hundred ";

			else
				convert = str_hundred + " Hundred " + convert1(val);

		} else {

			if (val > 19) {
				float iten = (val / 10);
				ten = (int) iten;
				val = (val - (ten * 10));

				switch (ten) {
				case 2:
					convert = " Twenty " + convert1(val);
					break;
				case 3:
					convert = " Thirty " + convert1(val);
					break;
				case 4:
					convert = " Fourty " + convert1(val);
					break;
				case 5:
					convert = " Fifty " + convert1(val);
					break;
				case 6:
					convert = " Sixty " + convert1(val);
					break;
				case 7:
					convert = " Seventy " + convert1(val);
					break;
				case 8:
					convert = " Eighty " + convert1(val);
					break;
				case 9:
					convert = " Ninety " + convert1(val);
					break;

				}

			} else {

				switch ((int) val) {
				case 1:
					convert = " One ";
					break;
				case 2:
					convert = " Two ";
					break;
				case 3:
					convert = " Three ";
					break;
				case 4:
					convert = " Four ";
					break;
				case 5:
					convert = " Five ";
					break;
				case 6:
					convert = " Six ";
					break;
				case 7:
					convert = " Seven ";
					break;
				case 8:
					convert = " Eight ";
					break;
				case 9:
					convert = " Nine ";
					break;
				case 10:
					convert = " Ten ";
					break;
				case 11:
					convert = " Eleven ";
					break;
				case 12:
					convert = " Twelve ";
					break;
				case 13:
					convert = " Thirteen ";
					break;
				case 14:
					convert = " Fourteen ";
					break;
				case 15:
					convert = " Fifteen ";
					break;
				case 16:
					convert = " Sixteen ";
					break;
				case 17:
					convert = " Seventeen ";
					break;
				case 18:
					convert = " Eighteen ";
					break;
				case 19:
					convert = " Nineteen ";
					break;
				default:
					convert = "";

				}

			}

		}
		return convert;

	}

	private void printInvoice1(String invoiceNo, InvoicePrint invoice) {
		String blNo = "";

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.printInvoice, invoiceNo);

			for (Map<String, Object> row : rows) {
				invoice.setVoyageId(row.get("VOYAGE").toString());
				invoice.setVesselId(row.get("vessel_name").toString());
				blNo = row.get("bl_no").toString();
			}

			invoice.setBlNo(blNo);
			invoice.setSailingDate(sailingDate(blNo));

		} catch (Exception e) {
			e.printStackTrace();
			;
		}

	}

	private String sailingDate(String blNo) {
		String sailingDate = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.printSailingDate, blNo);

			for (Map<String, Object> row : rows) {
				sailingDate = row.get("sailing").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return sailingDate;

	}

	public String woNo(String invNo) throws SQLException {

		String woNo = "-";

//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.woquery, invNo);

			for (Map<String, Object> row : rows) {
				woNo = row.get("WO_NO").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		return woNo;

	}

	private int currencyFraction(String currency) throws SQLException {
		int currFractionAED = 0;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fraction, currency);

			for (Map<String, Object> row : rows) {
				currFractionAED = Integer.parseInt(row.get("currency_fraction").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return currFractionAED;
	}

	@Override
	public String getattachedformat(String invoiceNo) throws CustomException {
		String format = "";

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fileformat, invoiceNo);

			for (Map<String, Object> row : rows) {
				format = row.get("ATTACH_FILE_FORMAT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return format;
	}

	@Override
	public void Generatedinvoicedocument(String invoiceValue, String comploc) {

		try {
			InvoiceGenerateDAOImpl invoiceService = InvoiceGenerateDAOImpl.getInstance();
			Properties pr = System.getProperties();
			InvoiceBillofLading billofLading = new InvoiceBillofLading();
			boolean bl_realted_flag = false;
			String path = pr.getProperty("file.invoicepath");

			ArrayList searchList = new ArrayList();
			ArrayList contr_slotmsg_list = new ArrayList();
			InvoicePrint invoice = printInvoice(invoiceValue, comploc);

			searchList = printInvoiceList(invoiceValue);
			ArrayList invtaxList = invoiceService.printInvoicetaxList(invoiceValue);

			String payer_For_India_Bank_Details = check_payer_For_India_Bank_Details(invoiceValue);
			invoice.setPaymentCenter(payer_For_India_Bank_Details);

			bl_realted_flag = checkbLRelated_payer(invoice.getPayerId().trim());

			if (bl_realted_flag) {
				// to be checked BillofLadingService blService =
				// BillofLadingService.getInstance();
				// to be checked billofLading =
				// blService.viewBL(invoice.getBlNo(), "BL");
			}
			// to be checked contr_slotmsg_list =
			// getslotmsghdr(invoice.getVoyageId(), invoice.getMloId(),
			// searchList);
			try {

				path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/";

				File fc = new File(path);
				if (fc.exists()) {

				} else {
					fc.mkdirs();
				}

				StringBuffer str = new StringBuffer();
				StringBuffer strBL = new StringBuffer();
				StringBuffer strcont = new StringBuffer();
				StringBuffer strUSD = new StringBuffer();
				str.append("<html>");
				str.append("<head>");
				str.append("<meta http-equiv='Content-Type' content='text/html; charset=iso-8859-1'>");

				str.append(
						"<style> .normal {  font-family: Arial, Helvetica, sans-serif; font-size: 8pt; font-style: normal; font-weight: normal; color: #000000; text-decoration: none} ");
				str.append(
						".bold {  font-family: Arial, Helvetica, sans-serif; font-size: 8pt; font-style: normal; font-weight: bold ; color: #000000; text-decoration: none;padding-left:6px; }");
				str.append(
						".blterms {font-family:Bookman OLD style;font-size: 5px;font-weight: bold;font: normal;font-style: normal;text-align: justify;width: 30%;}.blprint {vertical-align: top;font-family: verdana;font-size: 11px;font-weight: bold;}");
				str.append(".blprint1 {font-family: verdana;font-size: 10px;line-height: 1.5;text-align: justify;}");
				str.append("</style>");

				str.append("</head>");
				str.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
				str.append("<TABLE align='center' border='0' cellPadding='0' cellSpacing='0' width='95%'>");
				str.append("<TR>");
				str.append("<td><br>");
				str.append("<br>");
				str.append("<table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center><tr><td>");

				if ("C0001".equals(payer_For_India_Bank_Details)) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				}

				else if ("DUBAI".equals(invoice.getLocationname())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("MUMBAI".equals(invoice.getLocationname())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("SINGAPORE".equals(invoice.getLocationname())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("AMERICA".equals(invoice.getLocationname())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/America_logo.jpg'>");
				}
				str.append("</td></tr>");
				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getSubInvoice())
						&& !"C0004".equals(invoice.getLoginlocationName())) {
					str.append("<tr><td>");
					str.append("GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getSubInvoice())
						&& "C0004".equals(invoice.getLoginlocationName())) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getSubInvoice())) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				}  else if ("C0001".equals(invoice.getLocationId())) {
					str.append("<tr><td>");
					str.append(" VAT regn NO : TRN100441908900003");
					str.append("</td></tr>");
				}else {
					str.append("");
				}
				if(invoice.getInvoiceNo() != "" && invoice.getInvoiceNo()!= null && (invoice.getInvoiceNo().contains("SSI"))){
					str.append("<tr><td>");
					str.append(" GST Reg. No.: ");
					str.append("</td></tr>");
				}

				str.append("</table><br>");
				str.append("<TABLE align='center' border='0' cellPadding='0' cellSpacing='0' width='100%'>");

				str.append("<tr style='border: 0px'>");
				str.append("<td style='border: 0px'>");

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getSubInvoice())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getSubInvoice())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else {
					str.append("<font face= 'arial' size='4'><b>INVOICE</b></font>");
				}

				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td style='border: 0px'>");
				str.append("&nbsp;");
				str.append("</td>");
				str.append("</tr>");

				str.append("<TR style='border: 0px'>");
				str.append("<TD width='24%'>");
				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width=100%>");
				str.append("<TR>");

				str.append("<TD align=left><span class='normal'><b>");
				if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
					str.append(invoice.getCoBean());
					str.append("<br>");
				}
				str.append(invoice.getPayer());
				str.append("<br>");

				str.append(invoice.getAddress1());
				str.append("<br>");

				str.append(invoice.getAddress2());
				str.append("<br>");
				if (!"".equals(invoice.getAddress3()) && invoice.getAddress3() != null) {

					str.append(invoice.getAddress3());
				}
				str.append("<br>");
				str.append("Fax No :");
				str.append(invoice.getFaxNo());
				str.append("<br>");
				str.append("Tel No:");
				str.append(invoice.getPhoneNo());
				str.append("<br>");
				str.append("</b></span></td>");

				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");

				str.append("<TD width='2%' style='border: 0px'>&nbsp;</td>");

				str.append("<TD width='24%' height='100%'>");
				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width='100%' height='100%'>");
				str.append("<TR>");
				str.append("<TD align='left' height='100%'>");
				str.append("<Table width='100%' border='0' cellspacing='0' cellpadding='0' height='100%'>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Inv. No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getInvoiceNo());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Inv. Date</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getInvoiceDate());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Vessel</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getVesselId());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Voyage</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getVoyageIdwithdir());
				str.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Sailing Date</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getSailingDate());

				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>B/L No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getBlNo());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");
				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td colspan=3>&nbsp;</td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td colspan=3>");

				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width='100%' height='350'>");
				str.append("<TR>");
				str.append("<TD width='70%' height='10' valign='top'><span class='normal'><b>Description of Charges</b></span></td>");

				str.append("<TD align='center' width='15%' height='10' valign='top'><span class='normal'><b>Amount-US$</b></span></td>");
				strUSD.append(str.toString());

				str.append("<TD align=center width=15% height=10 valign=top><span class=normal><b>Amount-");
				str.append(invoice.getCurrency());
				str.append("</b></span></td>");
				// strUSD.append("</b></span></td>");
				str.append("</tr>");
				strUSD.append("</tr>");
				str.append("<tr>");
				strUSD.append("<tr>");
				if (invtaxList.size() > 0) {
					str.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
					strUSD.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
				} else {
					str.append("<TD align=left width=70% valign=top >");
					strUSD.append("<TD align=left width=70% valign=top>");
				}

				Iterator it = searchList.iterator();
				while (it.hasNext()) {
					Invoice invoice0 = (Invoice) it.next();

					str.append("<span class=normal>");
					strUSD.append("<span class=normal>");
					String acchead = invoice0.getAccountHead();

					// to be checked int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						// to be checked if (slno != 1) {

						str.append("<br><br>");
						strUSD.append("<br><br>");
					}
					str.append("<B>" + invoice0.getAccountHead() + "</B>");
					strUSD.append("<B>" + invoice0.getAccountHead() + "</B>");

				}
				// to be checked
				/*
				 * if (!"".equals(pol) && pol != null) { str.append("&nbsp;<b>"
				 * + invoice0.getPol() + " - " + invoice0.getPod() + "</b>");
				 * strUSD.append("&nbsp;<b>" + invoice0.getPol() + " - " +
				 * invoice0.getPod() + "</b>"); }
				 */
				// to be checked str.append("<br> " + invoice0.getTitle());
				str.append("</span>");
				// to be checked strUSD.append("<br> " + invoice0.getTitle());
				strUSD.append("</span>");
				// to be checked } // while close
				if (invtaxList.size() > 0) {
					str.append("</td><TD width=15% align=right valign=top style='border-bottom: 0'>");

					// to be checked
					// strUSD.append("</td><TD width=15% align=right valign=top
					// style='border-bottom: 0'>");

				} else {
					str.append("</td><TD width=15% align=right valign=top>");

					strUSD.append("</td><TD width=15% align=right valign=top>");
				}
				Iterator its = searchList.iterator();
				while (its.hasNext()) {
					Invoice invoice1 = (Invoice) its.next();
					str.append("<span class=normal>");
					strUSD.append("<span class=normal>");
					String acchead = invoice1.getAccountHead();
					// to be checked int slno = invoice1.getSlNo();
					String pol = invoice1.getPol();
					// to be checked if (!"".equals(acchead) && acchead != null)
					// {
					// to be checked if (slno == 1) {
					str.append("<br>");
					strUSD.append("<br>");
					// to be checked }
					// to be checked if (slno != 1) {
					// to be checked str.append("<br><br>");
					// to be checked strUSD.append("<br><br>");
					// to be checked }
					// to be checked }
					// to be checked str.append(invoice1.getStrAmountUSD());
					str.append("<br> ");
					str.append("</span>");
					// to be checked strUSD.append(invoice1.getStrAmountUSD());
					strUSD.append("<br> ");
					strUSD.append("</span>");
				}
				strUSD.append("</td>");
				if (invtaxList.size() > 0) {
					str.append("</td><TD width=15% align=right valign=top style='border-bottom: 0'>");
				} else {
					str.append("</td><TD width=15% align=right valign=top>");
				}

				Iterator it2 = searchList.iterator();
				while (it2.hasNext()) {
					Invoice invoice2 = (Invoice) it2.next();
					str.append("<span class=normal>");

					String acchead = invoice2.getAccountHead();
					// to be checked int slno = invoice2.getSlNo();
					String pol = invoice2.getPol();
					// to be checked if (!"".equals(acchead) && acchead != null)
					// {
					// to be checked if (slno == 1) {
					// to be checked str.append("<br>");

					// to be checked } // serial num not empty
					// to be checked if (slno != 1) {
					// to be checked str.append("<br><br>");

					// to be checked }
				}
				// to be checked str.append(invoice2.getStrAmountAED());
				// to be checked str.append("<br> ");
				str.append("</span>");

				// to be checked }
				str.append("</td>");

				str.append("</tr>");
				if (invtaxList.size() > 0) {
					str.append("<tr>");
					str.append("<TD align=left width=70% valign=bottom height=30% style='border-top: 0'>");

					strUSD.append("<tr>");
					strUSD.append("<TD align=left width=70% valign=bottom height=30% style='border-top: 0'>");

					Iterator it5 = invtaxList.iterator();
					while (it5.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) it5.next();

						str.append(
								"<span class=normal> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
						strUSD.append(
								"<span class=normal>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
						String acchead = invoice0.getInvTaxAC();
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							str.append("<B>" + acchead + " @12%<br></B>");
							strUSD.append("<B>" + acchead + " @12%<br></B>");
						}
						if ("EDUCATION CESS".equals(acchead)) {
							str.append("<B>" + acchead + " (On Service Tax) @2%<br></B>");
							strUSD.append("<B>" + acchead + " (On Service Tax) @2%<br></B>");
						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							str.append("<B>" + acchead + " (On Service Tax) @1%<br></B>");
							strUSD.append("<B>" + acchead + " (On Service Tax) @1%<br></B>");
						}

					}

					str.append("</span>");

					strUSD.append("</span>");

					str.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");

					strUSD.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");
					Iterator its6 = invtaxList.iterator();
					while (its6.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) its6.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");

						str.append(invoice1.getStrinvTaxUSD());
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getStrinvTaxUSD());
						strUSD.append("<br> ");
						strUSD.append("</span>");
					}
					strUSD.append("</td>");

					str.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");

					Iterator it26 = invtaxList.iterator();
					while (it26.hasNext()) {
						InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it26.next();
						str.append("<span class=normal>");

						str.append(invoice2.getStrinvTaxLocal());
						str.append("<br> ");
						str.append("</span>");

					} // while close
					str.append("</td>");

					str.append("</tr>");
				}
				str.append("<tr>");

				str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Exchange Rate&nbsp;&nbsp;:&nbsp;&nbsp;");

				strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
				str.append(invoice.getExchangeRate());

				str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total</b></span></td>");
				str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
				str.append(invoice.getStrTotalUSD() + "</b></span></td>");

				strUSD.append("Total</b></span></td>");
				strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
				strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

				str.append("<TD width=10% align=right valign=top><span class=normal><b>");
				str.append(invoice.getStrTotalAED() + "</b></span></td>");
				str.append("</tr>");

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getSubInvoice())
						&& !"C0004".equals(invoice.getLoginlocationName())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@zero&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@zero</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");

				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getSubInvoice())
						&& "C0004".equals(invoice.getLoginlocationName())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@ 6%&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@ 6%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getSubInvoice())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@ 6%&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@ 6%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");
				}
				str.append("</table></td>	</tr></table>");

				strUSD.append("</tr></table></td>	</tr></table>");

				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<TD align=left><span class=normal><b>E &amp;O.E.</b> <br>");
				str.append(invoice.getUsdWords());

				strUSD.append("</td>");
				strUSD.append("</tr>");

				strUSD.append("<tr>");
				strUSD.append("<TD align=left><span class=normal><b>E &amp;O.E.</b> <br>");
				strUSD.append(invoice.getUsdWords());

				str.append("<br>");
				str.append(invoice.getAedWords());
				str.append("</span></td>");
				strUSD.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");

				str.append("<TD align=left><br>");
				str.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
				str.append("Note: IN CASE OF ANY DISCREPANCIES , <BR>");
				str.append(
						"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLEASE NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT</font></td>");
				str.append("</tr>");
				str.append("<BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}
				else if ("SINGAPORE".equals(invoice.getLocationname())) {
				}
				else if ("MUMBAI".equals(invoice.getLocationname())) {
				} else if ("AMERICA".equals(invoice.getLocationname())) {
				} else {
				}
				str.append(
						"<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR ");
				str.append(invoice.getOfficeName()
						+ "&nbsp;&nbsp;</TD></tr></table></td></TR><tr><td valign='bottom'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				str.append(
						"</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				str.append(invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterph_no() + "&nbsp;FAX:" + invoice.getFooterfax_no());
				str.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + invoice.getFootermail()
						+ "</u><br>&nbsp;Website:www.marsaocean.com&nbsp;</span></td></tr></table>");
				str.append("</td>");
				str.append("</tr>");
				str.append("</table>");
				// to be checked strBL = generatebldoc(strBL, billofLading,
				// invoice, payer_For_India_Bank_Details);
				// to be checked strcont = generatedcontainerdoc(strcont,
				// contr_slotmsg_list);
				if (bl_realted_flag) {
					str.append(strBL.toString());
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					str.append(strcont.toString());
				}
				str.append("</body></html>");

				strUSD.append("</tr>");

				strUSD.append("<tr>");

				strUSD.append("<TD align=left><br>");
				strUSD.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
				strUSD.append("Note: IN CASE OF ANY DISCREPANCIES , <BR>");
				strUSD.append(
						"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLEASE NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT</font></td>");
				strUSD.append("</tr>");
				strUSD.append("<BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				// by harsha
				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}
				else if ("SINGAPORE".equals(invoice.getLocationname())) {
				}
				else if ("MUMBAI".equals(invoice.getLocationname())) {
				} else {
				}
				strUSD.append(
						"<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR");
				strUSD.append(invoice.getOfficeName()
						+ "&nbsp;&nbsp;</TD></tr></table></td></TR><tr><td valign='bottom'colspan='2'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				strUSD.append("</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				strUSD.append(invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterph_no() + "&nbsp;FAX:" + invoice.getFooterfax_no());
				strUSD.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + invoice.getFootermail()
						+ "</u><br>&nbsp;Website:www.marsaocean.com&nbsp;</span></td></tr></table>");

				strUSD.append("</td>");
				strUSD.append("</tr>");
				strUSD.append("</table>");
				if (bl_realted_flag) {

					strUSD.append("<BR>" + strBL.toString());
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					strUSD.append("<br>" + strcont.toString());
				}
				// strUSD.append("</td> </tr></table>");
				strUSD.append("</body></html>");
				BufferedWriter fileOut = new BufferedWriter(new FileWriter(path + invoiceValue + "Both.html", false));
				BufferedWriter fileOut2 = new BufferedWriter(new FileWriter(path + invoiceValue + "USD.html", false));

				fileOut.write(str.toString());
				fileOut2.write(strUSD.toString());
				// Write to the file, using the text from our textfield
				fileOut.close();
				fileOut2.close();

			} catch (IOException ioe) {

				ioe.printStackTrace();
				// TODO: handle exception
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void GeneratedinvoiceEDIformat(String invoiceNo) {

	}

	@Override
	public void GeneratedinvoicePDFformat(String invoiceNo, String compLocs) {

	}

	public ArrayList printInvoiceList(String invoiceNo) throws CustomException {

		ArrayList invoiceList = new ArrayList();

		String prevAccountHead = "";
		String accountHead = "";
		int slNo = 1;
		String currency = "";
		int currFractionAED = 0;
		int currFractionUSD = 2;
		double amountAED = 0;
		double amountUSD = 0;
		String strAmountAED = "";
		String strAmountUSD = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getCurrencyCode, invoiceNo);

			for (Map<String, Object> row : rows) {
				currency = trim(row.get("CURRENCY").toString());
			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.printInvoiceList, invoiceNo);
			currFractionAED = currencyFraction(currency);

			for (Map<String, Object> row : rows1) {

				InvoicePrint invoice = new InvoicePrint();
				String voyagewithdir = getVoyage(row.get("subtitle").toString());
				invoice.setVoyageIdwithdir(voyagewithdir);

				invoice.setSlNo(slNo);
				invoice.setTitle(row.get("subtitle").toString());
				accountHead = row.get("acct_head_name").toString();
				amountAED = Integer.parseInt(row.get("amount").toString());
				amountUSD = Integer.parseInt(row.get("AMOUNT_USD").toString());
				invoice.setAmountAED(amountAED);
				invoice.setAmountUSD(amountUSD);
				strAmountAED = convertDecimal(currFractionAED, amountAED);
				strAmountUSD = convertDecimal(currFractionUSD, amountUSD);
				invoice.setStrAmountAED(strAmountAED);
				invoice.setStrAmountUSD(strAmountUSD);

				if (prevAccountHead.equals(accountHead))
					invoice.setAccountHead(null);
				else
					invoice.setAccountHead(accountHead);
				// to be checked polPod(invoiceNo, invoice, rows1.size());

				invoice.setPortSeq(getportseq(invoiceNo));
				invoice.setSailingDate(getSailingDate(invoiceNo));

				invoiceList.add(invoice);
				prevAccountHead = accountHead;
				slNo++;

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return invoiceList;

	}

	public ArrayList printInvoicetaxList(String invoiceValue) {
		ArrayList invoiceList = new ArrayList();

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.printInvoiceTaxList, invoiceValue);

			for (Map<String, Object> row : rows) {
				InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
				invTax1.setInvTaxAC(row.get("ACCT_HEAD_NAME").toString());
				invTax1.setStrinvTaxLocal(convertDecimal(2, Integer.parseInt(row.get("amount").toString())));
				invTax1.setStrinvTaxUSD(convertDecimal(2, Integer.parseInt(row.get("amount_usd").toString())));
				invoiceList.add(invTax1);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return invoiceList;
	}

	public static InvoiceGenerateDAOImpl getInstance() {
		if (instance == null)
			synchronized (InvoiceGenerateDAOImpl.class) {
				if (instance == null) {
					InvoiceGenerateDAOImpl newInstance = new InvoiceGenerateDAOImpl();
					instance = newInstance;
				}
			}
		return instance;

	}

	private String getportseq(String invoiceNo) throws SQLException {
		String portSeq = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.portseq, invoiceNo);

			for (Map<String, Object> row : rows) {
				portSeq = (row.get("PORT_SEQUENCE").toString()).trim();

			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return portSeq;

	}

	private void polPod(String invoiceNo, Invoice invoice, int count) {

		String pol = "";
		String pod = "";

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.printPort, invoiceNo);

			for (Map<String, Object> row : rows) {
				pol = row.get("POL").toString();
				pod = row.get("POD").toString();

			}

			if (count == 1) {
				invoice.setPol(pol);
				invoice.setPod(pod);
			} else {
				invoice.setPol(null);
				invoice.setPod(null);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private String getSailingDate(String invoiceNo) throws SQLException {
		String sailingDate = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSailingDate, invoiceNo);

			for (Map<String, Object> row : rows) {
				sailingDate = row.get("sailingdt").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingDate;

	}

	public String check_payer_For_India_Bank_Details(String invoiceValue) throws Exception {
		String payer_For_India_Bank_Details = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.IndiadubaiRelatedpayer, invoiceValue);

			for (Map<String, Object> row : rows) {
				payer_For_India_Bank_Details = row.get("PAYMENT_COUNTRY").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payer_For_India_Bank_Details;
	}

	public boolean checkbLRelated_payer(String payerid) throws SQLException {
		boolean chk_bl_related = false;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.blRelatedpayer, payerid);

			if (rows.size() > 0) {
				chk_bl_related = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return chk_bl_related;
	}

	@Override
	public ArrayList getActivityList(String voyageId) throws CustomException {

		ArrayList activityList = new ArrayList();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.sectorActivity, voyageId);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.companyCode, voyageId);
			if (rows.size() > 0 || rows1.size() > 0) {
				for (Map<String, Object> row : rows) {
					activityList.add(row.get("sector_name").toString());
					activityList.add(row.get("activity_name").toString());

				}

				for (Map<String, Object> row : rows1) {
					activityList.add(row.get("location").toString());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return activityList;
	}

	@Override
	public String getmail(String userId, String usertype) throws CustomException {
		String query = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String email = "";

		try {

			if ("user".equals(usertype)) {
				query = "select email_id from employee_master where email_id is not null and emp_id ='" + userId + "'";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				for (Map<String, Object> row : rows) {
					email = trim(row.get("email_id").toString());

				}
			}
			if ("payer".equals(usertype)) {
				query = "select MLO_FINANCE_EMAIL from mlo_master where MLO_FINANCE_EMAIL is not null and  mlo_code ='" + userId + "'";
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query);
				for (Map<String, Object> row : rows1) {
					email = trim(row.get("MLO_FINANCE_EMAIL").toString());

				}
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		return email;
	}

	/*
	 * Below alternative methods added for new Loading summary table structure
	 */

	private String checkIMCORateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG20")){
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				//}
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG40")){
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				//}
				
				
				
			}
			
		   String sQuot="";
		   sQuot = invoiceGenVal.getSubmitQuotationNo().substring(0, 2);
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSectorTrans_iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}						
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}						
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}						
					}
					
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}	
				}

				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}	
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}	
					}
				}else{
					
					
					if (!sQuot.equalsIgnoreCase("QT")) {
						
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateTrans_Iso , invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	/*Code added at 30.1.16*/
	
	private String checkIMCO51RateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;


		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			
			if (im20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){

				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}
				}
				
			
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (im40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}	
				}
				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 


			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	
//	private String checkIMCOFlexiRateNew(InvoiceGenerateResultBean invoiceGenVal) {
//
//
//		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
//
//		String flag = "";
//		String msg = null;
//
//		int di20 = 0;
//		int di40 = 0;
//
//		int mi20 = 0;
//		int mi40 = 0;
//
//		int ri20 = 0;
//		int ri40 = 0;
//
//		int im20 = 0;
//		int im40 = 0;
//
//		int flexi20 = 0;
//		int flexi40 = 0;
//
//		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//		try {
//			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
//			if (!DI20DI40List.isEmpty()) {
//
//				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
//				di40 = Integer.parseInt(DI20DI40List.get(1).toString());
//
//				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
//				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());
//
//				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
//
//				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
//				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());
//
//				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
//				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
//				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
//			}
//			
//
//
//			if (flexi20 > 0 && !"no".equals(flag)) {
//				
//				List<Map<String, Object>> rows;
//				
//				if(invoiceGenVal.isSectorFlag()){
//				
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco20Sector,
//						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
//						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
//				
//				}else{
//					
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco20New,
//							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
//							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);		
//					
//				}
//
//				if (rows.size() > 0) {
//					flag = "yes";
//				} else {
//					flag = "no";
//				}
//
//			} 
//
//			if (flexi40 > 0 && !"no".equals(flag)) {
//				List<Map<String, Object>> rows;
//				
//				if(invoiceGenVal.isSectorFlag()){
//					
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco40Sector,
//						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
//						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
//				}else{
//					
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco40New,
//							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
//							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);	
//					
//				}
//
//				if (rows.size() > 0) {
//					flag = "yes";
//				} else {
//					flag = "no";
//				}
//
//			} 
//
//			if ("no".equals(flag)) {
//				msg = invoiceGenVal.getSubmitBlno();
//			} else {
//				msg = "NoNeed";
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return msg;
//	}
	
	
	/*End*/

	/* Code added at 10.11.15 for check Non OF Rates */

	private String CheckQtyRateRefer(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			//String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_RF)) {
					r20 = Integer.parseInt(row.get("R20").toString());
					r40 = Integer.parseInt(row.get("R40").toString());
				
					ri20 = Integer.parseInt(row.get("RI20").toString());
					ri40 = Integer.parseInt(row.get("RI40").toString());
				}

				if (surcode.equals(SURCHARGE_CODE_OOG) || surcode.equals(SURCHARGE_CODE_OOG_THC)) {
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				}


				if (r20 > 0 || r40 > 0 || ri20 > 0 || ri40 > 0 || oog20 > 0 || oog40 > 0) {
					
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
							}else{
								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {

						if ((r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
								
								|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
							    || (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							    || (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
							    || (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {
							   
							   // || ((oog20 > 0 ||  oog40 > 0) && Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0))
							flag = blno;
						} else {
							flag = "pass";
						}
						
						
						if(surcode.equals(SURCHARGE_CODE_OOG_THC)) {
							
							if ((oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
						     || (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {

								flag = blno;
							} else {
								flag = "pass";
							}	
							
						}

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckRaceCargo(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
			 
			//code added - 09- 
			
			String sailing_date = "", voyage = "", chkloading = "";
			List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
			for (Map<String, Object> row : rowsda) {
				sailing_date = String.valueOf(row.get("sailingDt"));
				voyage = String.valueOf(row.get("voyage"));
				chkloading = String.valueOf(row.get("loadingId"));
			}
			String company = getcompcodebysector(voyage) ;
			
			SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
			Date sdate = sdf.parse(sailing_date);
			Date date = sdf.parse("15-06-2017");
			
			Integer chkSailDate = 0;
			List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
			for (Map<String, Object> row : rowsCount) {
				chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
			}
			
			
			
			
			String special="";
		/*	List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					special = String.valueOf(row.get("SPECIAL"));
			 
				}

			 
					
				}*/
			int count=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_VOYAGE_DATA, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					count = Integer.parseInt(String.valueOf(row.get("countdata")));
			 
				} 
					
				}
			float weight=gettingSlotMessage(blno);

//			if (!quotno.contains("QT") && (pol.equals("INMAA") || pol.equals("INKAT") || pol.equals("INVTZ") || pol.equals("INKRI")) &&
//					(pod.equals("OMSOH") || pod.equals("SAGT") || pod.equals("JCT") || pod.equals("CICT")
//							 || pod.equals("AEJE1") || pod.equals("AEJE2") || pod.equals("AEJE3")) && count>0 && weight>0)
//					
//				 {				
//					
//					
//					
//					HashMap mapObj = new HashMap();
//					List<Map<String, Object>> rows1 = null;
//							
//							if(sectorFlag){
//							
//								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
//							quotno, pol, pod, surcode,blSector, quotno,surcode);
//								
//							}else{
//								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
//										quotno, pol, pod, surcode,quotno,surcode);	
//							}
//
//					for (Map<String, Object> row2 : rows1) {
//
//						mapObj.put("D20", row2.get("D20").toString());
//						mapObj.put("D40", row2.get("D40").toString());
//
//					}
//
//					
//						if (mapObj.isEmpty()) {
//							flag = blno;
//						} else {
//							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
//	
//								flag = blno;
//							} else {
//								flag = "pass";
//							}		
//						}
//					
//				}
			 if(!quotno.contains("QT") && (( pod.equals("INMAA")) && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0) && chkSailDate>0){
					 //|| pol.equals("INMAA") 
				HashMap mapObj = new HashMap();
				List<Map<String, Object>> rows1 = null;
						if(sectorFlag){
							rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
						}else{
							rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
									quotno, pol, pod, surcode,quotno,surcode);	
						}
				for (Map<String, Object> row2 : rows1) {
					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
				}
				
				if (mapObj.isEmpty()) {
					flag = blno+ ".";
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
						flag = blno+ ".";
					} else {
						//
						/*if(pod.equals("INMAA") && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0 && sdate.after(date)){
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
								flag = blno + ".";
							}else{
								flag = "pass";
							}
						}else{
							flag = "pass";
						}*/
						
						flag = "pass";
					}		
				}
			}

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckLumpsum(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				
				
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				


				if (oog20 > 0 || oog40 > 0) {

					if (((oog20 > 0 || oog40 > 0) && lumpsumRate == 0) || (oog20 > 0 && oog40 > 0)) {

						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckBreakBulk(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int totCont = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerTEUS, blno);

			for (Map<String, Object> row : rows) {

				totCont = Integer.parseInt(row.get("no_of_teus").toString());

				if (totCont > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, totCont,isIsoBased);

				}

				if (totCont > 0 && lumpsumRate>0) {

					flag = "pass";
				} else {
					flag = blno;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String checkHalfHeight(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
			
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
							}else{
								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

							
					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					
						if (mapObj.isEmpty()) {
							flag = blno;
						} else {
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
	
								flag = blno;
							} else {
								flag = "pass";
							}		
						}
					
			 

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/* End */

	private String CheckOFQtyandRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());
				

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OF,
					quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OF,
								quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					}	
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() <= 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() <= 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()<= 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() <= 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() <= 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() <= 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)							

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private int gettingQuantityNew(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {
				if(row.get(contid) != null)
				quantity = Integer.parseInt(row.get(contid).toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}
	
	private Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}
	
	private Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	private float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		float rate1 = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {
			
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				}	
			}else{
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);	
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);
				}				
			}

			
			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				int decimalPlace = 2;        
				BigDecimal bd = new BigDecimal(Float.toString(rate));         
				bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);    
//				System.out.println(bd.floatValue());
				rate1 = bd.floatValue();
				
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate1;
	}
	
	
	private float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}
		contType = "D20"; 
		try {
			
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);					
				}	
			}else{
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);	
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);					
				}				
			}

			
			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}
	
	
	
	
	private float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount,boolean isIsoBased ) {
		float rate = 0;

		try {
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRateSector_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);				
				}	
			}else{
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRate_ISO, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);				
				}
			}
			

			for (Map<String, Object> row : rows) {
				if(row.get("lumpsum") != null){
				rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}
	
	

	private HashMap getValueRI20RI40(String blno) {
		HashMap mapp = new HashMap();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);

			for (Map<String, Object> row : rows) {
				mapp.put("RI20", row.get("RI20").toString());
				mapp.put("RI40", row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}

	private void callGLHeader(InvoiceGenerationList listinvoice, float grdtotal, String accountHead, String company, boolean chktax) {
		try {
			double totLocal = 0;
			double totUSD = 0;
			if ("C0002".equals(company) && chktax) {

				double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * grdtotal;
				float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
				float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
				float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));
				// Here calculating the total for every surcharges
				totLocal = finaltotalWithExrate + serviceTaxL + educationCESSL + Higher_edu_cessL;
				float serviceTaxUSD = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((grdtotal * 12) / 100))));

				float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
				float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));
				// Here calculating the total for every surcharges
				totUSD = grdtotal + serviceTaxUSD + educationCESSUSD + Higher_edu_cessUSD;

			} else {
				totLocal = Double.parseDouble(listinvoice.getExRate()) * grdtotal;
				totUSD = grdtotal;
			}
			double exrate = Double.parseDouble(listinvoice.getExRate());
			// String setcurrency = currency.get(1).toString();
			String setcurrency = listinvoice.getCurrency();
			
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(trim(listinvoice.getInvoiceNumber()));
			objGeneralLedgerProcedureBean.setCurrencyCode(trim(listinvoice.getCurrency()));
			objGeneralLedgerProcedureBean.setExchangeRate(exrate);
			objGeneralLedgerProcedureBean.setBcAmount(totUSD);
			objGeneralLedgerProcedureBean.setTcAmount(totLocal);
			objGeneralLedgerProcedureBean.setNarration("");
			objGeneralLedgerProcedureBean.setLedgerDate(CommonUtil.getCurrentDate());
			objGeneralLedgerProcedureBean.setCompanyCode(company);
			objGeneralLedgerProcedureBean.setRefNo("");
			objGeneralLedgerProcedureBean.setSubAccountCode(listinvoice.getSubmitPayer());
			double dExchangeRate = 0.0;
			String todayDate = LocalDate.now()
			        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			dExchangeRate = commonUtilityService.getLocalCurrencyExRate(todayDate);
			
			double AEDTotal = dExchangeRate * totUSD;

			objGeneralLedgerProcedureBean.setLocalAmount(AEDTotal);
			
			jdbcTemplate.queryForList(InvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(), 0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.getLocalAmount()});
			
			/*con = jdbcTemplate.getDataSource().getConnection();
			CallableStatement cs = con.prepareCall("{call HEADER_GENERAL_LEDGER(?,?,?,"
					+ "?,?,?,?,?,?,?,to_date(to_char(now(),'dd/mm/yyyy'),'dd/mm/yyyy'),?,?,GET_PAYER_ACCOUNT(?) )}");

			// this method,which is used to get the Exchange rate
			// ArrayList currency =
			// getCurrencyExchangeRate(listinvoice.getInvoicePayer());

			// double exrate = Double.parseDouble(currency.get(0).toString());
			
			// double total = exrate * grdtotal;

			cs.setString(1, AccountsConstants.TRADE_DEBTORS_AH);
			cs.setString(2, AccountsConstants.TRADE_DEBTORS_SG);
			cs.setString(3, listinvoice.getInvoiceNumber());
			cs.setString(4, setcurrency);
			cs.setDouble(5, exrate);
			cs.setDouble(6, totLocal);
			cs.setDouble(7, 0);
			cs.setDouble(8, totUSD);
			cs.setDouble(9, 0);
			cs.setString(10, "INSERT");
			cs.setInt(11, 0);
			cs.setString(12, company);
			cs.setString(13, listinvoice.getSubmitPayer());
			cs.execute();
			cs.close();*/
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String getSlotStatusView(LoadingSummaryContainerBean objLoadingSummaryBean) {
		boolean flag = false, isMultiStack = false;
		String woStackCount = "", recordCount = "";
		int count = 0, woCount = 0, countStack = 0;
		String stack = "", defaultFlag = "Red";
		List<Map<String, Object>> countValues = null;
		List<Map<String, Object>> stackcountValues = null;
		String query1 = "", query5 = "";
		try {

			recordCount = "select count(*) as count,l.pol,l.pod,l.fpod,l.mlo,l.port_sequence, "
					+ " l.slot_code from loading_summary l inner join loading_summary b on l.voyage_id = b.voyage_id "
					+ " and l.pol = b.pol and l.port_sequence = b.port_sequence and l.pod = b.pod ";

			if (!objLoadingSummaryBean.getFpod().equals("-")) {
				recordCount = recordCount + " and l.fpod = b.fpod ";
			} else {
				recordCount = recordCount + " and l.fpod is null ";
			}

			woStackCount = recordCount;

			if (!objLoadingSummaryBean.getStack().equals("-")) {
				recordCount = recordCount + " and l.STACK_TYPE = b.STACK_TYPE ";
			}else{
				recordCount = recordCount + " and (l.STACK_TYPE is null or l.STACK_TYPE ='') ";
			}

			recordCount = recordCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			woStackCount = woStackCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			countValues = jdbcTemplate.queryForList(recordCount);
			for (Map<String, Object> rowValue : countValues) {
				count = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}
			stackcountValues = jdbcTemplate.queryForList(woStackCount);
			for (Map<String, Object> rowValue : stackcountValues) {
				woCount = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}

			if (objLoadingSummaryBean.getStack() != null && 
					!objLoadingSummaryBean.getStack().equals("-")) {
				/*if (objLoadingSummaryBean.getStack().contains(",")) {
					isMultiStack = true;
					//stack = objLoadingSummaryBean.getStack().trim().replaceAll(",", "','").replaceAll("\\s", "");
				}*/
				stack = objLoadingSummaryBean.getStack().trim();

				/*String queryStack = "SELECT SUM(coalesce(B.D20,0)+ coalesce(B.D40,0)+ " + " coalesce(B.M20,0) + coalesce(B.M40,0)+ " + " coalesce(B.R20,0)+ coalesce(B.R40,0)+ "
						+ " coalesce(B.OOG20,0)+ coalesce(B.OOG40,0)+ " + " coalesce(B.RI20,0)+  coalesce(B.RI40,0)+ " + " coalesce(B.DI20,0)+ coalesce(B.DI40,0)) as TOT "
						+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN VW_SLOT_INV_FLS_COMPARE B "
						+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
						+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
						+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
						+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " + " and B.STACK_TYPE in ('" + stack
						+ "') where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
						+ "' )";

				countStack = jdbcTemplate.queryForInt(queryStack);*/
			}

			// if (isMultiStack) {
			/**
			 * If Multi Stack is True and Count Stack greater Than Zero!
			 */
			/*query1 = " SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40, " + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, "
					+ " B.S_RI20,B.S_RI40, " + " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, "
					+ " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " + " sum(B.M20) as S_M20, sum(B.M40) as S_M40, "
					+ " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " + " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, "
					+ " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " + " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			*//**
			 * If Multi Stack is True and defaultFlag is Red
			 *//*

			query5 = " SELECT A.D20, A.D40, A.M20, A.M40, A.R20, A.R40,  A.OOG20, A.OOG40,  A.RI20, A.RI40, " + " A.DI20, A.DI40, "
					+ " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, " + " B.S_RI20,B.S_RI40, "
					+ " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " + " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, "
					+ " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " + " sum(B.R20) as S_R20, sum(B.R40) as S_R40, "
					+ " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " + " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, "
					+ " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') and A.BL_NO = B.BL_NO "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			// }
			String query = "SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40," + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " coalesce(B.D20,0) as S_D20, coalesce(B.D40,0) as S_D40, " + " coalesce(B.M20,0) as S_M20, coalesce(B.M40,0) as S_M40, "
					+ " coalesce(B.R20,0) as S_R20, coalesce(B.R40,0) as S_R40, " + " coalesce(B.OOG20,0) as S_OOG20, coalesce(B.OOG40,0) as S_OOG40, "
					+ " coalesce(B.RI20,0) as S_RI20,  coalesce(B.RI40,0) as S_RI40, " + " coalesce(B.DI20,0) as S_DI20, coalesce(B.DI40,0) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) ";

			String query2 = query;
			query2 = query2 + " and A.BL_NO = B.BL_NO  where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
					+ objLoadingSummaryBean.getLoadingId() + "' )";

			if (stack != null && !stack.equals("") && !isMultiStack) {
				query = query + " and B.STACK_TYPE = '" + stack + "' ";
			}else{
				query = query + " and (B.STACK_TYPE is null or B.STACK_TYPE ='') ";	
			}

			if ((count > 1 && countStack == 0) || (stack != null && !stack.equals("") && countStack == 0 && woCount > 1)) {
				query = query + " and A.BL_NO = B.BL_NO ";
			}

			query = query + " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
					+ "' )";*/

			/*if (defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query2,objLoadingSummaryBean.getLoadingId());
			}

			if (isMultiStack && defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query5,objLoadingSummaryBean.getLoadingId());
			}*/

			if (!stack.isEmpty()) {
				defaultFlag = getSlotStatusFlag(stack,objLoadingSummaryBean.getLoadingId());
			} else {
				defaultFlag = getSlotStatusFlag("",objLoadingSummaryBean.getLoadingId());
			}

			if (defaultFlag.equalsIgnoreCase("Red")) {
				defaultFlag = "RED";
			} else {
				defaultFlag = "GREEN";
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
		}

		return defaultFlag;
	}

	private String getSlotStatusFlag(String slot,String loadingId) {
		String defaultFlag = "Red";
		if(slot!=null && !slot.isEmpty()){
			slot = slot.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lmi20 = 0;
		int lmi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;
		double lweight=0;
		
		int lim5120 = 0;
		int lim5140 = 0;
		int lflexi20 = 0;
		int lflexi40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int smi20 = 0;
		int smi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;
		
		int sim5120 = 0;
		int sim5140 = 0;
		int sflexi20 = 0;
		int sflexi40 = 0;
		double sweight = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vmi20 = 0;
		int vmi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;
		
		int vim5120 = 0;
		int vim5140 = 0;
		int vflexi20 = 0;
		int vflexi40 = 0;
		double vweight = 0;
		
		String special="";
		String query="";
		List<Map<String, Object>> rows=new ArrayList<>();
		try {
			///////weight based variance checked only for slot swap and dead freight activity type voyages/////
			String voyageActivity = getVoyageActivity(loadingId);
			////////////////
			
			try{
				special=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_SPECIAL,new Object[]{loadingId},String.class);
			}catch(EmptyResultDataAccessException e){
				
			}
			int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
			if(!slot.isEmpty()){
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,slot});	
				}
			}else{
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
				}
			}
			
			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
						+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
					for (Map<String, Object> rowsToItearte : rows) {


						lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
						lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

						lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
						lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

						loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
						loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
						
						ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
						ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
						
						/*if(CommonUtil.returnEmptyForNull(special).equalsIgnoreCase("Nil Slot Loss")){
							ld20+=loog20;
							ld40+=loog40;
							loog20=0;
							loog40=0;
						}*/

						lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
						lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

						ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
						ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
						
						lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
						lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
						lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));
						
						lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
						lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
						lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
						lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
						

						sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
						sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

						sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
						sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

						sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
						sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

						soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
						soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

						sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
						sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

						sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
						sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
						
						smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
						smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));					
						
						sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
						sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
						sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
						sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
						sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

						vd20 = ld20 - sd20;
						vd40 = ld40 - sd40;
						vdi20 = ldi20 - sdi20;
						vdi40 = ldi40 - sdi40;
						
						vmi20 = lmi20 - smi20;
						vmi40 = lmi40 - smi40;
						
						vr20 = lr20 - sr20;
						vr40 = lr40 - sr40;
						voog20 = loog20 - soog20;
						voog40 = loog40 - soog40;
						vm20 = lm20 - sm20;
						vm40 = lm40 - sm40;
						vri20 = lri20 - sri20;
						vri40 = lri40 - sri40;
						
						vim5120 = lim5120 - sim5120;
						vim5140 = lim5140 - sim5140;
						vflexi20 = lflexi20 - sflexi20;
						vflexi40 = lflexi40 - sflexi40;
						if(voyageActivity.toUpperCase().matches("A0004|A0009")){
							vweight = lweight - sweight;
						}else{
							vweight = 0.0;
						}
						

						if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0
								|| vm40 != 0 || vri20 != 0 || vri40 != 0
								|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || !(vweight>-2 && vweight<2) ) {

							defaultFlag = "Red";

						} else {

							defaultFlag = "GREEN";
						}
					}
				}
//				boolean isHmmWOAvail=jdbcTemplate.queryForObject("with hmmld as ( "
//						+ "select ls.mlo  from loading_summary ls where ls.loading_id =? "
//						+ "),slot as ( "
//						+ "select case when count(*)>0 then false else true end ishmmavailable from slot_msg_dtl smd join slot_msg_hdr smh using(slot_msg_id) "
//						+ " left join iftmin_edi_jo_detail ift on ift.system_voyage =smh.voyage_no and smd.pol=ift.pol and smd.pod=ift.pod and smd.container_no=ift.container_no and smd.mlo_shrt_name=ift.customer_name "
//						+ " where null_or_empty(ift.job_order_no)=true and slot_msg_dtl_id  in(select unnest(string_to_array(?, ','))) "
//						+ ")select case when hmmld.mlo='C00207' then ishmmavailable else true end from hmmld,slot   ",new Object[]{loadingId,String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
//				if(defaultFlag.equals("GREEN") && isHmmWOAvail==false) {
//					/////HMM job order checked for EDI only if variance is cleared//
//					defaultFlag = "HMMRed";	
//				}
			}
			if (rows.size() > 1) {
				defaultFlag = "Red";
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
		}
		return defaultFlag;
	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));

				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
			}

		}
		return objLoadingSummaryBean;

	}
	
	public String getPayerPaymentCenter(String payer) {
		String paymentCountry = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPayerPaymentCenter, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	public String getPayerCurrency(String payer) {
		String currency = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPayerCurrency, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						currency = String.valueOf(rowValues.get("payer_curr_code"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return currency;
	}
	
	public String getPayerEmail(String payer) {
		String payerEmail = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GETPAYERMAILID, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						payerEmail = String.valueOf(rowValues.get("PAYER_FINANCE_EMAIL"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return payerEmail;
	}
	
	public String getSlotCount(String blno) {
		String slotCount = "N";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GETSLOTCOUNT, new Object[] { blno });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						slotCount = String.valueOf(rowValues.get("FLAG"));
						
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return slotCount;
	}
	
	public void slotMessageUpdate(String voyage, String blNo, String invNo) throws CustomException {
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
		String getSlotQuery = "", cust = "", pol = "", pod = ""	;
		try {
			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesLoadBean(blNo);

			String slotmsgquery = InvoiceGenerateQuery.SLOT_FOR_INV + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol()
					+ "' and mlo_code='" + loadingSummaryContainerBean.getMlo() + "'";

			objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(
					SlotMessageDtlBean.class));

			if (objSlotdtllist.size() == 0) {
				objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and sdbkdltid = '" + loadingSummaryContainerBean.getBookDetailId() + "'", new BeanPropertyRowMapper<>(
						SlotMessageDtlBean.class));
				if (objSlotdtllist.size() == 1) {
					getSlotQuery = slotmsgquery + " and sdbkdltid = '" + loadingSummaryContainerBean.getBookDetailId() + "'";
				}
			}else{
				getSlotQuery = slotmsgquery + " and BILL_NO = '" + blNo + "'";
			}

			if (objSlotdtllist.size() == 0) {

				if (!loadingSummaryContainerBean.getFpod().equals("-")) {
					slotmsgquery = slotmsgquery + " and sfPOD = '" + loadingSummaryContainerBean.getFpod() + "'";
				} else {
					slotmsgquery = slotmsgquery + " and sfPOD = '" + loadingSummaryContainerBean.getPod() + "'";
				}

					slotmsgquery = slotmsgquery + " and sPOD = '" + loadingSummaryContainerBean.getPod() + "'";
				
				if (!loadingSummaryContainerBean.getPortSequence().equals("-")) {
					slotmsgquery = slotmsgquery + " and PORT_SEQUENCE = '" + loadingSummaryContainerBean.getPortSequence() + "'";
				}

				if (!loadingSummaryContainerBean.getSlotId().equals("-")) {
					slotmsgquery = slotmsgquery + " and SLOT = '" + loadingSummaryContainerBean.getSlotId() + "'";
				}
				
				if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
					slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId() + "' or SUBSLOT is null or SUBSLOT = '')";
				}

				String stack = loadingSummaryContainerBean.getStack();
				if (!stack.equals("-")) {
					if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
						stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");

					}

					slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
				}

				slotmsgquery = slotmsgquery + " and null_or_empty(BILL_NO) and null_or_empty(sdbkdltid) ";

				getSlotQuery = slotmsgquery;
				
			}
			
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_SLOT_STATUS + " SLOT_MSG_DTL_ID in ("+getSlotQuery+")", invNo);
			
			jdbcTemplate.update(InvoiceGenerateQuery.GL_Narration_update,invNo,invNo);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	public LoadingSummaryContainerBean valuesLoadBean(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO,lo.book_dtl_id, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));

				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("book_dtl_id"))));
				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);

			}

		}
		return objLoadingSummaryBean;

	}
	
	
//	private String checkOdoRate(InvoiceGenerateResultBean invoiceGenVal) {
//
//		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
//
//
//		String flag = "";
//		String msg = null;
//
//		
//		int odo20 = 0;
//		int odo40 = 0;
//		
//		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//		try {
//			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
//			if (!DI20DI40List.isEmpty()) {
//
//				odo20 = Integer.parseInt(DI20DI40List.get(16).toString());
//				odo40 = Integer.parseInt(DI20DI40List.get(17).toString());
//				
//				
//			}
//			
//
//			
//			if (odo20 > 0 && !"no".equals(flag)) {
//				List<Map<String, Object>> rows;
//
//				if(invoiceGenVal.isSectorFlag()){
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
//						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO,invoiceGenVal.getBlSector());
//				}else{
//					
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
//							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO);	
//					
//				}
//
//				if (rows.size() > 0) {
//					flag = "yes";
//				} else {
//					flag = "no";
//				}
//
//			}
//
//			
//			if (odo40 > 0 && !"no".equals(flag)) {
//
//				List<Map<String, Object>> rows;
//
//				if(invoiceGenVal.isSectorFlag()){
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
//						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO,invoiceGenVal.getBlSector());
//				}else{
//					
//				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
//							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO);	
//					
//				}
//
//				if (rows.size() > 0) {
//					flag = "yes";
//				} else {
//					flag = "no";
//				}
//
//			}
//			
//			
//			if ("no".equals(flag)) {
//				msg = invoiceGenVal.getSubmitBlno();
//			} else {
//				msg = "NoNeed";
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return msg;
//	}
	
	private String checkOTFRRate(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR; 
		

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;


			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());


				HashMap mapObj = new HashMap();
				
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector, quotno,SURCHARGE_CODE_OT_FR);
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OT_FR,
					quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OT_FR, quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);	
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	
	
	
	
	private String getPhcPayer(String quotationNo, String pol, String pod,boolean isIsoBased) throws SQLException {
		
		ArrayList surchargeList = new ArrayList();
		String phcPayer = "";
		
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_PHC_PAYER_MISMATCH, quotationNo, pol, pod);

			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_PHC_PAYER_MISMATCH_ISO, quotationNo, pol, pod);	
			}
			 
			for (Map<String, Object> row : rows) {

				if(row.get("phc_payer") != null)
				phcPayer = row.get("phc_payer").toString();		
							
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return phcPayer;
	}
	
	
	private ArrayList surchargeListWithoutThc(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {
			
			

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			List<Map<String, Object>> rows = null;
					
			if(sectorFlag){		
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeWithoutThcSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,pol,pod,quotationNo,pol,pod);
			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeWithoutThcSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
			}
			}else{
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeWithoutThc, quotationNo, pol, pod, quotationNo, pol,
						pod,quotationNo,pol,pod,quotationNo,pol,pod);	
			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeWithoutThc_Iso, quotationNo, pol, pod, quotationNo, pol,
						pod,quotationNo,pol,pod,quotationNo,pol,pod);	
			}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}
	
	
	 public String generateJournalNumber(String sCompanyCode) {

		  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
		  String sCurrentYear = String.valueOf(Calendar.getInstance().get(
	  				Calendar.YEAR));
	  		sCurrentYear = sCurrentYear.substring(2);
	  	
	  		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
	  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,8,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


	  		String AUTO_GEN_PG_JOURNAL_NO = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
	  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,6,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

		  
		  String sLocnName="";
		  String journalNo = "";
		  try{
//			  System.out.println(sCompanyCode);
			 
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

			for(Map<String, Object> rs1:rows1){
				sLocnName = String.valueOf(rs1.get("LOCATION"));
			}
			
			
			  sLocnName = sLocnName.substring(0, 2);



		  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo=""; 

		   if (!sLocnName.equalsIgnoreCase("DU")) {
		    sJVYearWithLike = sLocnName+"MJVT" + sCurrentYear + "%";
		    sJVLocn = sLocnName+"MJVT";
		    sJVYear = sLocnName+"MJVT" + sCurrentYear;
		    sJVstartingNo = sLocnName+"MJVT" + sCurrentYear+"00001";

		   
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO_SIN,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
			

		   } else {
		    sJVYearWithLike = "MJVT" + sCurrentYear + "%";
		    sJVYear = "MJVT" + sCurrentYear;
		    sJVLocn = "MJVT";
		    sJVstartingNo = "MJVT" + sCurrentYear+"00001";


		 
		    
		    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
	 
		 

		   }

		  } catch (Exception e) {
			  e.printStackTrace();
		  }
		  return journalNo;
		 }
		 public String getRefernceNo(String sCompanyCode, String journalNumber)   {
			   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			   sCurrentYear = sCurrentYear.substring(2);
			  String refno = "";
			  String GET_OWNERS_COMPANY = "select company_code from owners_company";

				String GET_REF_NO_FEEDER = "select replace( 'MJVT'||" + sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT%" + sCurrentYear+"'";


				String GET_REF_NO_OWNERS ="select replace( 'OJVT'||" + sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT%" + sCurrentYear+"'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode) || "C0028".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
		 
		 public String generateJournalNumberCost(String sCompanyCode) {

			  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
			  String sCurrentYear = String.valueOf(Calendar.getInstance().get(
		  				Calendar.YEAR));
		  		sCurrentYear = sCurrentYear.substring(2);
		  	
		  		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
		  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,9,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


		  		String AUTO_GEN_PG_JOURNAL_NO = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
		  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,7,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

			  
			  String sLocnName="";
			  String journalNo = "";
			  try{
//				  System.out.println(sCompanyCode);
				 
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

				for(Map<String, Object> rs1:rows1){
					sLocnName = String.valueOf(rs1.get("LOCATION"));
				}
				
				
				  sLocnName = sLocnName.substring(0, 2);



			  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo=""; 

			   if (!sLocnName.equalsIgnoreCase("DU")) {
			    sJVYearWithLike = sLocnName+"MJVTS" + sCurrentYear + "%";
			    sJVLocn = sLocnName+"MJVTS";
			    sJVYear = sLocnName+"MJVTS" + sCurrentYear;
			    sJVstartingNo = sLocnName+"MJVTS" + sCurrentYear+"00001";

			   
				
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO_SIN,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

				for(Map<String, Object> rs1:rows2){
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}
				
				

			   } else {
			    sJVYearWithLike = "JVTS" + sCurrentYear + "%";
			    sJVYear = "JVTS" + sCurrentYear;
			    sJVLocn = "JVTS";
			    sJVstartingNo = "JVTS" + sCurrentYear+"00001";


			 
			    
			    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

				for(Map<String, Object> rs1:rows2){
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}
				
		 
			 

			   }

			  } catch (Exception e) {
				  e.printStackTrace();
			  }
			  return journalNo;
			 }
		 public void revenuedata(String invoiceNo){
			 jdbcTemplate.update("insert into revenuposting_invoice(invoice_no,created_date) values (?,now())",new Object[]{invoiceNo});
		 }
		 public String getRefernceNoCost(String sCompanyCode, String journalNumber)   {
			   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			   sCurrentYear = sCurrentYear.substring(2);
			  String refno = "";
			  String GET_OWNERS_COMPANY = "select company_code from owners_company";

				String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||" + sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT%" + sCurrentYear+"'";


				String GET_REF_NO_OWNERS ="select replace( 'OJVT'||" + sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT%" + sCurrentYear+"'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode) || "C0028".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
		 public void transPortCost(String loadingId){

				try{
					
					jdbcTemplate.update("delete from trans_posting_with_thcphc_old_Bk where loading_no=?",new Object[]{loadingId});
					jdbcTemplate.update("insert into  trans_posting_with_thcphc_old_Bk  "
			    			+ "select * from trans_posting_with_thcphc_old where loading_no=?" ,new Object[]{loadingId});
			    		
					jdbcTemplate.update("delete from jv_ts_port_cost_Bk where loading_no=?",new Object[]{loadingId});
					jdbcTemplate.update("insert into  jv_ts_port_cost_Bk  "
			    			+ "select * from jv_ts_port_cost where loading_no=?" ,new Object[]{loadingId});
					
					jdbcTemplate.update("delete from jv_ts_port_cost_Bk where loading_no=?",new Object[]{loadingId});
					jdbcTemplate.update("insert into  jv_ts_port_cost_Bk  "
			    			+ "select * from jv_ts_port_cost where loading_no=?" ,new Object[]{loadingId});
			    	 
							
					List<Map<String, Object>> rows = jdbcTemplate.queryForList("select  distinct invoice_no,si_company_code from trans_posting_with_thcphc_old_Bk "
							+ "where loading_no=? ",new Object[]{loadingId});
					for(Map<String, Object> rs:rows){	 
						String jvno=generateJournalNumber(String.valueOf(rs.get("si_company_code")));
						String ref=getRefernceNo(String.valueOf(rs.get("si_company_code")),jvno);				
						 
						String si_company_code =String.valueOf(rs.get("si_company_code"));

						jdbcTemplate.update(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
								  " JOURNAL_CREATED_BY, "+
								  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+
								  " select ?,invoice_dt,systemnarration,'M001',now(),si_company_code,? from trans_posting_with_thcphc_old_Bk  where loading_no=? and si_company_code=? limit 1   "
								  
								  
								  ,new Object[]{jvno,ref,loadingId,si_company_code} );
						
					 
						
						jdbcTemplate.update("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
								+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
								+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE, "
								+ "		 COMPANY,ref_no,port,pod) "
								+ "     SELECT ?,account_head,currency,EXCHANGE_RATE,cast( DEBIT as double precision)*EXCHANGE_RATE,cast( CREDIT as double precision)*EXCHANGE_RATE,systemnarration, "
								+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
								+ "     cast( DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by loading_no asc) as rownum,customer,si_company_code,?,curpol,curpod from trans_posting_with_thcphc_old_Bk where loading_no=? and si_company_code=?"
								  
								  
								  ,new Object[]{jvno,ref,loadingId,si_company_code} );	
						
						String cjvno=generateJournalNumberCost(String.valueOf(rs.get("si_company_code")));
						String cref=getRefernceNoCost(String.valueOf(rs.get("si_company_code")),jvno);		

						jdbcTemplate.update(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
								  " JOURNAL_CREATED_BY, "+
								  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+

					"select ?,invoice_dt,systemnarration,'M001',now(),'"+si_company_code+"', ? from (select loading_no,invoice_dt,systemnarration,sum(lcost.debit), sum(lcost.credit),"+
					"	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
					"	     lcost.account_head, lcost.sub_group_code, "+
					"	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "+
					"  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
					"	     lcost.account_head, lcost.sub_group_code, "+
					"	    lcost.exchange_rate, lcost.currency,systemnarration,invoice_dt,loading_no) a where loading_no =? limit 1 "

								
								  ,new Object[]{cjvno,cref,loadingId,loadingId} );
						
					 
						
						jdbcTemplate.update("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
								+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
								+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
								+ "		 COMPANY,ref_no,port,port_sequence) "
								+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
								+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
								+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
								+ ""
								+ "  (select loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "+
				" lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "+
				" lcost.account_head, lcost.sub_group_code,lcost.systemnarration,port,portseq "+
				" from  jv_ts_port_cost_Bk as lcost where loading_no =?  "+

				" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
				"lcost.account_head, lcost.sub_group_code,systemnarration,loading_no,port,portseq "+
				" ) jv_ts_port_cost "

								  
								  ,new Object[]{cjvno,cref,loadingId} );		
						 
					}

				}catch(Exception e){
					e.printStackTrace();
				}
			}
		 
		 
	private void stackUsageAndTransDischarg(String submitBlno) {
		String bookDtl="";
		int existcount=0;
		try{
			int count=jdbcTemplate.queryForInt(InvoiceGenerateQuery.CHECK_STACK_USAGE_PRMOC_EXIST,new Object[]{submitBlno});
			if(count > 0){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_BOOK_DTL_ID,submitBlno);
				if(rows1.size() > 0){
					for(Map<String, Object> rowVale:rows1){
						bookDtl=CommonExcelUtils.checkEmptyString(String.valueOf(rowVale.get("BOOK_DTL_ID")));
						
					}
					if(!bookDtl.equals("")){
							String blExistQuery=" select count(*) from stack_usage  "
					                    +" inner join (select distinct book_dtl_id,stack_usage_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null ) " 
					                    +" tdl on tdl.stack_usage_id=stack_usage.stack_usage_id  "
					                    +" left join loading_summary on loading_summary.book_dtl_id =tdl.book_dtl_id "
					                    +" where tdl.book_dtl_id='"+bookDtl+"'";
							existcount=jdbcTemplate.queryForInt(blExistQuery);
							
							if(existcount == 0){
							
							String stackUsageid = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_STACK_USAGE_ID,String.class);

							String insertStackUsageQuery=" INSERT INTO stack_usage (STACK_USAGE_ID,customer, voyage_name, ex_voyage_name, d20, d40, " 
			                        +" d45, m20, m40, m45, imco_20, "
			                        +" imco_40, r20, r40, ri40, ri20, oog20, oog40, pol, pod, fpod, created_by, created_dt,discharge_dt) "
			                        +" select  '"+stackUsageid+"',lo.mlo,lo.voyage_id,lo.exvoyage,d20, d40, "
			                        +" d45, m20, m40, m45, (di20 + mi20), (di40 + mi40), r20, r40, ri40, ri20, oog20, oog40, lo.pol, lo.pod, lo.fpod,lo.created_by,NOW(),(select eta from voyage_port vp where  vp.voyage_id=lo.voyage_id and from_port_id=lo.pol and vp.port_sequence::int=lo.port_sequence::int ) as eta from loading_summary lo "  
			                        +" inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no  "
			                        +" where  lo.book_dtl_id not  in  (select distinct tdl.book_dtl_id  from stack_usage "
			                        +" inner join (select distinct book_dtl_id,stack_usage_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null ) "
			                        +" tdl on tdl.stack_usage_id=stack_usage.stack_usage_id "
			                        +" left join loading_summary on loading_summary.book_dtl_id =tdl.book_dtl_id ) and lo.book_dtl_id='"+bookDtl+"'";
							
							jdbcTemplate.update(insertStackUsageQuery);
							
							
							 String trans_discharge_load =" INSERT INTO trans_discharge_load( "
			       					+ "			 curr_vessel,curr_voyage, container_no, check_digit,designation,shipment_term, stack_usage, "
			       					+ "			 mlo,line_Code,size_type,book_dtl_id,stack_usage_id ) "
			       					+ "			  ( select smh.vessel_id,lo.voyage_id, "
			       					+ "	left(container_no, length(container_no)-1) as containerno,right(container_no, length(container_no)- (length(container_no)-1)) as checkDigit, " 
			       					+ " case when lower(contr_type) ='full' then 'T/S' else contr_type end as ctype,'CYFO' ,'Y',lo.mlo,lo.stack_type,slot_size,lo.book_dtl_id,'"+stackUsageid+"' from slot_msg_hdr smh " 
			       					+ " inner join slot_msg_dtl smd on smh.slot_msg_id=smd.slot_msg_id "
			       					+ " inner join loading_summary lo on smh.VOYAGE_NO=lo.voyage_id "
			       					+ " and smd.pol=lo.pol and smd.pod=lo.pod and smd.pol_Seq=lo.port_Sequence and smd.MLO_CODE=lo.mlo " 
			       					+ " and smd.fpod=lo.fpod and smd.slot=lo.slot_code and smd.STACK_TYPE = lo.stack_type  "
			       					+ " inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no  "
			       					+ " where bl.bl_no in (select bl.bl_no from loading_summary lo inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no where  shipment='CY/FO' " 
			       					+ " AND lower(SPECIAL)='stack usage' and lower(stack_type)='prmoc' and lo.book_dtl_id ='"+bookDtl+"') "
			       					+ " and lo.book_dtl_id not  in "
			       					+ " (select distinct book_dtl_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null) ) ";
							 
							 jdbcTemplate.update(trans_discharge_load);
						}
						
					}
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	
	private String CheckUMQTHCRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					
					if ( (m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
																				

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}
				
			}

			
			if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 && (pol.matches("AEJE1|AEJE2|AEJE3|AEJE4") || pod.matches("AEJE1|AEJE2|AEJE3|AEJE4") )){//////checking for PHC SURCHARGE only for laden containers for JAL to UMQ and vv///////////
				 flag = "pass";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	/////////////// For IPA Surcharge even if the laden rate is zero, system will allow to generate invoice -- based on the mail GQT43880
	/////////////// - NIL IPA FOR LADEN UNITS NOT RELFECTING (mail Sub) as per
	/////////////// Sujatha's request discussed with Gopi on 29-06-2024
	/////////////// ///////////////
	private String CheckMT_IPARateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag, String surcode, boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector, quotno,
							surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector,
								quotno, surcode);
					}
				} else {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {

					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

				// if((surcode.equalsIgnoreCase("SC0074") && ((m20 > 0 &&
				// Double.valueOf((mapObj.get("M20").toString())).intValue() ==
				// 0)
				// || (m40 > 0 &&
				// Double.valueOf((mapObj.get("M40").toString())).intValue() ==
				// 0)
				// || (m45 > 0 &&
				// Double.valueOf((mapObj.get("M45").toString())).intValue()==
				// 0)))){
				// flag = blno;
				// }else {
				// flag = "pass";
				// }

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckFlexiRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int flexi_20 = 0;
			int flexi_40 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				flexi_20 = Integer.parseInt(row.get("FLEXI_20").toString());
				flexi_40 = Integer.parseInt(row.get("FLEXI_40").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ( (flexi_20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (flexi_40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	
	private String checkIMCOTHCRateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				
				
				
			}
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	
	/*GST*/
	
	private void insertGSTForInvoice(InvoiceGenerationList listinvoice, String voyage) throws SQLException {

		try {

			//String kkTaxFlag = "N";
			
			//kkTaxFlag = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_KK_TAX_FLAG,new Object[]{invoiceDate},String.class);
			
			double totLocal = 0;
			double totUSD = 0;

			String invoiceNumber = listinvoice.getInvoiceNumber();

			double totalAmountUsd = Double.parseDouble(listinvoice.getInvoiceAmount());
			double finaltotalWithExrateTotal = Double.parseDouble(listinvoice.getExRate())* totalAmountUsd;
			
			//double finaltotalWithExrate = (finaltotalWithExrateTotal * 100)/104.35;
			double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * totalAmountUsd;

			float serviceTaxUSD = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * 6) / 100));
			
			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 6) / 100))));
			
			ArrayList InvTaxlist = new ArrayList();
			InvoiceServiceTAX invTax = new InvoiceServiceTAX();
			invTax.setInvTaxAC("10090011");
			invTax.setInvTaxLocal(serviceTaxL);
			invTax.setInvTaxUSD(serviceTaxUSD);
			InvTaxlist.add(invTax);

			
			int slno = listinvoice.getSlNo();
			String accountHead = getAccountHead(listinvoice.getSubmitPayer());
			
			Iterator ite = InvTaxlist.iterator();
			while (ite.hasNext()) {
				InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
				

				int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
						invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal(),0);
				++slno;
				
				callGLHeader(listinvoice, (float) invtax2.getInvTaxUSD(), accountHead, listinvoice.getCompanyCode(), false);

				// here store the amt on general ledger
				
			}//insertGSTForInvoice

			totUSD = totalAmountUsd + serviceTaxUSD ;
			totLocal = Double.parseDouble(listinvoice.getExRate()) * totUSD;
			
			//general ledger
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR, invoiceNumber, invoiceNumber, invoiceNumber);
			
			//04-02-2017
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*Service Tax*/
	
	private void insertServiceTax(InvoiceGenerationList listinvoice, String voyage) throws SQLException {

		try {

			//String kkTaxFlag = "N";
			
			//kkTaxFlag = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_KK_TAX_FLAG,new Object[]{invoiceDate},String.class);
			
			double totLocal = 0;
			double totUSD = 0;

			String invoiceNumber = listinvoice.getInvoiceNumber();

			double totalAmountUsd = Double.parseDouble(listinvoice.getInvoiceAmount());
			double finaltotalWithExrateTotal = Double.parseDouble(listinvoice.getExRate())* totalAmountUsd;
			
			//double finaltotalWithExrate = (finaltotalWithExrateTotal * 100)/104.35;
			double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * totalAmountUsd;

			float serviceTaxUSD = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("4.20")) / 100));
			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 4.20) / 100))));
			
			float serviceTaxUSD1 = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("0.15")) / 100));
			float serviceTaxL1 = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 0.15) / 100))));
			
			float serviceTaxUSD2 = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("0.15")) / 100));
			float serviceTaxL2 = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 0.15) / 100))));
			
	
			
			
			ArrayList InvTaxlist = new ArrayList();
			
			InvoiceServiceTAX invTax = new InvoiceServiceTAX();
			invTax.setInvTaxAC("20020011");
			invTax.setInvTaxLocal(serviceTaxL);
			invTax.setInvTaxUSD(serviceTaxUSD);
			InvTaxlist.add(invTax);
			
			InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
			invTax1.setInvTaxAC("20020021");
			invTax1.setInvTaxLocal(serviceTaxL1);
			invTax1.setInvTaxUSD(serviceTaxUSD1);
			InvTaxlist.add(invTax1);
			
			InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
			invTax2.setInvTaxAC("20020022");
			invTax2.setInvTaxLocal(serviceTaxL2);
			invTax2.setInvTaxUSD(serviceTaxUSD2);
			InvTaxlist.add(invTax2);

			
			int slno = listinvoice.getSlNo();
			String accountHead = getAccountHead(listinvoice.getSubmitPayer());
			
			Iterator ite = InvTaxlist.iterator();
			while (ite.hasNext()) {
				InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
				

				int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
						invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal(),0);
				++slno;
				
				callGLHeader(listinvoice, (float) invtax2.getInvTaxUSD(), accountHead, listinvoice.getCompanyCode(), false);

				// here store the amt on general ledger
				
			}//insertServiceTax

			totUSD = totalAmountUsd + serviceTaxUSD ;
			totLocal = Double.parseDouble(listinvoice.getExRate()) * totUSD;
			
			//general ledger
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR, invoiceNumber, invoiceNumber, invoiceNumber);
			
			//04-02-2017
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private ArrayList  gettingQuantity (String blno) {
		int quantity = 0;
		ArrayList vallist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				vallist.add(row.get("m20").toString());
				vallist.add(row.get("m40").toString());
				vallist.add(row.get("m45").toString());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	private String CheckMTRate(String quotno, String blno, String pol, String pod,String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				if ((m20 + m40 +m45) > 0 ) {
				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}
			}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private void GIGenrate(String payer, InvoiceGenerationList listinvoice, String currentdate, String loadmlo, String loadpol, String loadpod, String loadfpod,
			String voyage, String sector, int unit20, int unit40, List<GeneralInvoiceDetailBean> giDtlList,String userId,String currency,Double exRate,String mode,String sub) {
		try{
		String accmt_monitor_payer = getAccountHead(payer);
		GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
		giHdrBean.setBlRelated("True");
		giHdrBean.setInvoiceDate(currentdate);
		giHdrBean.setQuotationNumber(listinvoice.getQuotationNo());
		giHdrBean.setCustomerName(loadmlo);
		giHdrBean.setSubject(sub);
		giHdrBean.setCurrencyName(currency);
		giHdrBean.setExchangeRate(exRate+"");			
		giHdrBean.setVoyage(voyage);
		giHdrBean.setServiceName(sector);		 
		giHdrBean.setMloName(accmt_monitor_payer);
		giHdrBean.setVesselName(listinvoice.getSubmitVesselName());
		giHdrBean.setPol(loadpol); 
		giHdrBean.setPod(loadpod);
		giHdrBean.setFpod(loadfpod);
		giHdrBean.setUnit20(unit20); 
		giHdrBean.setUnit40(unit40);	
		if(listinvoice.getSectorCode().equals("CSC")){
			giHdrBean.setCompanyCode("C0028");
		}else{
			giHdrBean.setCompanyCode("C0001");			
		}
		giHdrBean.setBl(listinvoice.getSubmitBlno());
		giHdrBean.setGIDtl(giDtlList);
		objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userId,mode);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String CheckOOGSurchargeAvail(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_SRCH_LIST, quotno,pol,pod);

			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_SRCH_LIST_ISO, quotno,pol,pod);
			}
			if(rows==null || rows.size()==0){
				flag = "fail";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	//Print Preview Changes Start
	//balaje
	
	@Override
	public synchronized ArrayList showListOfInvoicesPreview(InvoiceGenerationList generateList, String userId, String submitVoyageId,
			String submitVesselName, String company, List list,String mode) throws CustomException {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList listofInvoice = new ArrayList();

		try {
			String avlblFlag = fetchingBlAvalStatusFlag(generateList.getSubmitBlno());
			String isMloSame = mloCompareBLwithQuots(generateList.getSubmitBlno(), generateList.getQuotationNo());
			if ("No".equals(avlblFlag)) {
				// if ("YES".equals(isMloSame)) {	
				
				
				
//				System.out.println("Inv gen dao-"+generateList.getSubmitBlno()+"-"+generateList.getSubmitPod() + "-" +generateList.getSubmitPol()+"-" +generateList.getQuotationNo());
				String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{generateList.getSubmitBlno()},String.class);
				generateList.setSectorCode(sector);
				
				String polrestrict = "";
				String podrestrict = "";
				String fpodrestrict = "";
				
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?",generateList.getSubmitBlno().toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
				}
				//generateList.getSubmitPod()
				if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
					&& !(generateList.getSectorCode().equalsIgnoreCase("IWCS"))){
					generateList.setSubmitPayer("P00026");//PSIM0001 - P00026	SIMA MARINE generateList.getSectorCode().equalsIgnoreCase("COASTAL")
				}
				
				int hdr=jdbcTemplate.update(InvoiceGenerateQuery.DELETE_SINGLE_INV_HDR);
				int dtl=jdbcTemplate.update(InvoiceGenerateQuery.DELETE_SINGLE_INV_DTL);
				int bl=jdbcTemplate.update(InvoiceGenerateQuery.DELETE_SINGLE_INV_BL_DTL);
				int con=jdbcTemplate.update(InvoiceGenerateQuery.DELETE_SINGLE_INV_CON_DTL);
				
				InvoiceGenerationList listinvoice = showListOfInvoicePreview(generateList, userId, submitVoyageId, submitVesselName, company,mode);

				listofInvoice.add(listinvoice);
				// }
			}

			// listofInvoice = findingContainerDiff(listofInvoice);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return listofInvoice;
	}
	
	public InvoiceGenerationList showListOfInvoicePreview(InvoiceGenerationList invoiceval, String userId, String voyageid, String vesselname,
			String company,String mode) throws Exception {

//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		String userName = userDetails.getUsername();
		try {
			String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{invoiceval.getSubmitBlno()},String.class);

			InvoiceGenerateResultBean invoiceGenerateResultBean = null;
			String comapnyCode_mlo_master = getcompanyCode(invoiceval.getSubmitPayer());
			
			
			
			/*Code added on 09.11.18*/
					
			if(invoiceval.getQuotPol() != null && !invoiceval.getQuotPol().equals("")){
			if(!invoiceval.getQuotPol().equals(invoiceval.getSubmitPol())){
				invoiceval.setSubmitPol(invoiceval.getQuotPol());
			}
			}
						
			if(invoiceval.getQuotPod() != null && !invoiceval.getQuotPod().equals("")){
			if(!invoiceval.getQuotPod().equals(invoiceval.getSubmitPod())){
				invoiceval.setSubmitPod(invoiceval.getQuotPod());
			}
			}			
			invoiceval.setSubmitVessel(vesselname);	
			/*End*/
			
			
			if ("No".equals(invoiceval.getsubmitDisableMode())) {
				String total = getAmountPreview(invoiceval, userId, company, true,mode);
				String JelPorts="'AEJE1','AEJE2','AEJE3','AEJE4'";
				String khalifaPort="'AEKLF'";
				String altrPol="";
				if (total != null && Double.parseDouble(total) > 0) {
					insertInvoice1Preview(invoiceval, voyageid, vesselname,maxSlNo(invoiceval.getInvoiceNumber()));
				}
				
				
				
				
				
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00234") &&
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")){
					
					String woNo = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getWoNo,new Object[]{invoiceval.getSubmitBlno()},String.class);
					
					if(woNo == null){
					   woNo = "";	
					}
				
					if(!woNo.equals("")){
						
					String pol=invoiceval.getSubmitPol();
					String pod=invoiceval.getSubmitPod();
					
					List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(voyageid,invoiceval.getSubmitBlno(),invoiceval.getSubmitMlo(),woNo));
					for (Map row : altrRows) {
						if(row.get("bl_no") != null){
						invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
						
						List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
						String quotno = "";
						boolean isQuotMatch = false;
						
						for (Map<String, Object> row1 : result) {
						quotno = (String) row1.get("QUOTATION_NO");
						if(quotno.equals(invoiceval.getQuotationNo())){
							isQuotMatch = true;	
						}
						}
						
						if(isQuotMatch){
						
						invoiceval.setReversePol(row.get("pol").toString());
						invoiceval.setReversePod(row.get("pod").toString());
						String altrTotal = getAmountBBOPreview(invoiceval, userId, company, true);	
						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
											
						}
						
						}
					}
					
				}
					
									
				}
				
				/* END */
				

				if( ( ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INMRM|INGOA|SAGT|JCT|CICT") && 
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INGOA|SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) || 
						((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) ||
								((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("CCG SERVICE") ) ||
										((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK") &&
												sector.equalsIgnoreCase("CCG SERVICE")) || 
												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) && 
														(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
														sector.equalsIgnoreCase("IWCS")) || 
												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) &&
														CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
														CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("WIS") ) || 
														((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) && 
																(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
																sector.equalsIgnoreCase("WIS")) ||
														((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) &&
															( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || 
																	(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")) ) &&
																	sector.equalsIgnoreCase("CCG SERVICE")) ||
																	((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF"))
																			&& ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod())
																					.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && ( sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) || 
																					((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF")) && ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol())
																							.matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ"))))
																					|| (( CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF")  ) && ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4"))) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")))) && sector
																							.matches("CCG SERVICE|PIX2"))) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("FPL")) ){
					
					String pol=invoiceval.getSubmitPol();
					String pod=invoiceval.getSubmitPod();
					String polQuery="";
					String podQuery="";
					String[] revBl = invoiceval.getReverseBlno().split(",");
					for (String row : revBl) {
						if(row != null){
						invoiceval.setReverseBlno(row.toString().trim());
						
						List<Map<String, Object>> result = jdbcTemplate.queryForList(InvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
						String quotno = "";
						boolean isQuotMatch = true;
						
						for (Map<String, Object> row1 : result) {
						quotno = (String) row1.get("QUOTATION_NO");
						if(quotno.equals(invoiceval.getQuotationNo())){
							isQuotMatch = true;	
						}
						}
						
						if(isQuotMatch){
						
						invoiceval.setReversePol(invoiceval.getSubmitPol());
						invoiceval.setReversePod(invoiceval.getSubmitPod());
						String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
												
						}
						
						}
					}
					
					
									
				}

				invoiceval.setInvoiceAmount(total);
				invoiceval.setCompanyCode(company);

			}

			if (Double.parseDouble(invoiceval.getInvoiceAmount()) > 0) {
//				System.out.println("final Preview insert invoice");
		
				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL") && 
						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL")){
					insertGSTForInvoicePreview(invoiceval,voyageid);
				}
				
			

				invoiceval.setCreatedBy(userId);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceval;
	}
	
	private String getAmountPreview(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax,String mode) throws SQLException {

		String special = getSpecialTerm(listinvoice.getSubmitBlno());
		
		String billingTerms = getBillingTerms(listinvoice.getSubmitBlno());
		
		String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{listinvoice.getSubmitBlno()},String.class);
//		boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		boolean isIsoBased = true;

		
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);	
		}
		
//		if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getSubmitPol().contains("JEA") || listinvoice.getSubmitPod().contains("JEA") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getSubmitPol().matches("JCT|CICT|SAGT") || listinvoice.getSubmitPod().matches("JCT|CICT|SAGT") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getSubmitPol().matches("MYPKL|MYPKG") || listinvoice.getSubmitPod().matches("MYPKL|MYPKG") ) ){
//			isIsoBased = true;
//		}
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),isIsoBased);
		listinvoice.setSectorCode(sector);
		
		String sectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{listinvoice.getSubmitBlno()},String.class);
		
		boolean isSectorQuot = false;
		
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		
		for (Map<String, Object> row3 : rows5) {
		
			if(row3.get("sector") != null){
			isSectorQuot = true;
			}
								
		}
		
		List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerTEUS, listinvoice.getSubmitBlno());
		Integer totBrkBULKCntQty =0;
		for (Map<String, Object> row : brkBulkQty) {
			totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
		}
		
		List<Map<String, Object>> checkTHCPayer = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_thc_payer, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		String  thc_UQR_payer ="";
		String  thc_UQR_payer_curr ="";
		Double  thc_UQR_payer_ex_rate =1.0;
		String  thc_QAHMD_payer ="";
		String  thc_QAHMD_payer_curr ="";
		Double  thc_QAHMD_payer_ex_rate =1.0;
		String  mt_monitor_payer="";
		String  mt_monitor_payer_curr ="";
		Double  mt_monitor_payer_ex_rate =1.0;
		String phcGIpayer = "";
		String  phcGIpayer_curr ="";
		Double  phcGIpayer_ex_rate =1.0;
		for (Map<String, Object> row : checkTHCPayer) {
			mt_monitor_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
			thc_UQR_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer"))) ;
			thc_QAHMD_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
			phcGIpayer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
		}

		String sailing_date = "",voyage="",chkloading = "",loadmlo="",loadpol="",loadpod="",loadfpod="";
		int unit20=0,unit40=0;
		boolean chdate = false;
		List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId,mlo,m20 unit20,m40+45 unit40,pol,pod,fpod from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", listinvoice.getSubmitBlno());
		for (Map<String, Object> row : rowsda) {
			sailing_date = String.valueOf(row.get("sailingDt"));
			voyage = String.valueOf(row.get("voyage"));
			chkloading = String.valueOf(row.get("loadingId"));
			loadmlo = String.valueOf(row.get("mlo"));
			unit20= Integer.parseInt(String.valueOf(row.get("unit20")));
			unit20= Integer.parseInt(String.valueOf(row.get("unit40")));
			loadpol = String.valueOf(row.get("pol"));
			loadpod = String.valueOf(row.get("pod"));
			loadfpod = String.valueOf(row.get("fpod"));
		}
		ArrayList surchargeList = null; 
				
		if(!phcPayer.equals("")){
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);
		}else{
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);	
		}
		
		
		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getSubmitBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;
		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;
		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		//umq thc
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		
		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_THC=  AccountsConstants.SURCHARGE_CODE_THC;
		String SURCHARGE_CODE_OVERWEIGHT=  AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;	
		
		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;	
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
		String SURCHARGE_CODE_THC_QAMES = AccountsConstants.SURCHARGE_CODE_THC_MESAIEED;
		String SURCHARGE_CODE_THC_SDPZU = AccountsConstants.SURCHARGE_CODE_THC_PORTSUDAN;
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate=0;
		try {

			ArrayList imcoList = getDI20DI40(listinvoice.getSubmitBlno());
			String imcoRemarks = "";
			
			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
			String currentdate=dateFormat.format(new Date());
			
			
//			List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
//			List<GeneralInvoiceDetailBean> giPHCDtlList=new ArrayList<>();
//			List<GeneralInvoiceDetailBean> giTHCQAHMDDtlList=new ArrayList<>();
//			List<GeneralInvoiceDetailBean> giTHCUMQDtlList=new ArrayList<>();
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");					
			Date sailDate = df.parse(listinvoice.getSailingDate() );

			for (int i = 0; i < surchargeList.size(); i++) {
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
//					System.out.println("Surcharge :: "+surchargeList.get(i).toString()  );
					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container no :: "+containerNameList.get(j).toString() );
						float tmpTotal = 0;

						quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
						
				
						String listString =  StringUtils.join(surchargeList);
						 
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_QAMES) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SDPZU)) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
								&& Integer.parseInt(imcoList.get(2).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
								&& Integer.parseInt(imcoList.get(3).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
								&& Integer.parseInt(imcoList.get(0).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
								&& Integer.parseInt(imcoList.get(1).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(1).toString());
							}
							
                            if (containerIdList.get(j).toString().equals("43") 
                            		|| containerIdList.get(j).toString().equals("52")
                            		|| containerIdList.get(j).toString().equals("24")
                            		|| containerIdList.get(j).toString().equals("26")
                            		|| containerIdList.get(j).toString().equals("53")
                            		|| containerIdList.get(j).toString().equals("54")) {
                                quantity = 0;
						    }
                           
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {

								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
										totBrkBULKCntQty,isIsoBased);
								rate = lumpsumrate;
							}
							

						}
						
						/*End*/

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
								listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);

						
						if (listinvoice.getQuotationNo().equals("QT1654950")) {
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
						
						float m20Rate =0; 
						float m40Rate =0;
						float m45Rate =0;

						float d20Rate =0;
						float d40Rate =0;
						float d45Rate =0;
						
						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getTHCRate, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());

							for (Map<String, Object> row2 : rows1) {
							
							m20Rate = Float.parseFloat(row2.get("M20").toString());
							m40Rate = Float.parseFloat(row2.get("M40").toString());
							m45Rate = Float.parseFloat(row2.get("M45").toString());

							d20Rate = Float.parseFloat(row2.get("D20").toString());
							d40Rate = Float.parseFloat(row2.get("D40").toString());
							d45Rate = Float.parseFloat(row2.get("D45").toString());
										

							}
							
							if(containerNameList.get(j).toString().equals("D20")){
							rate = rate - d20Rate;	
							}else if(containerNameList.get(j).toString().equals("D40")){
								rate = rate - d40Rate;		
							}else if(containerNameList.get(j).toString().equals("D45")){
								rate = rate - d45Rate;	
							}else if(containerNameList.get(j).toString().equals("M20")){
								rate = rate - m20Rate;	
							}else if(containerNameList.get(j).toString().equals("M40")){
								rate = rate - m40Rate;	
							}else if(containerNameList.get(j).toString().equals("M45")){
								rate = rate - m45Rate;	
							}
							
						}
						
						
						}
						
						
						if(surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)){
							quantity = 0;
							int count=0;
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_VOYAGE_DATA, listinvoice.getSubmitBlno());

							for (Map<String, Object> row : rows) {

								 
									count = Integer.parseInt(String.valueOf(row.get("countdata")));
							 
								} 
							
							
							String companySer = getcompcodebysector(voyage) ;
							Integer chkSailDate = 0;
							List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
							for (Map<String, Object> row : rowsCount) {
								chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
							}
								SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");							
								String[] dates=sailing_date.split("-");
								String[] sdates="15-06-2017".split("-");
								Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
								Date date = sdf.parse("15-06-2017");
								
								if(Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[0])>Integer.parseInt(sdates[2])){
									chdate = true;
								}
								
//								System.out.println("listinvoice.getSubmitVessel()"+listinvoice.getSubmitVessel()+"listinvoice.getQuotationNo()"+listinvoice.getQuotationNo());
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT") && count>0){
//							 System.out.println("N INMAA POD");
								if ((listinvoice.getSubmitPol().equals("INMAA") || listinvoice.getSubmitPol().equals("INKAT") || listinvoice.getSubmitPol().equals("INVTZ") || listinvoice.getSubmitPol().equals("INKRI")) &&
										(listinvoice.getSubmitPod().equals("OMSOH") || listinvoice.getSubmitPod().equals("SAGT") || listinvoice.getSubmitPod().equals("JCT") || listinvoice.getSubmitPod().equals("CICT")
												 || listinvoice.getSubmitPod().equals("AEJE1") || listinvoice.getSubmitPod().equals("AEJE2") || listinvoice.getSubmitPod().matches("AEJE3|AEJE4"))){
								if (containerIdList.get(j).toString().equals("11")) {
									quantity =Math.round(gettingSlotMessage(listinvoice.getSubmitBlno()));
									
									rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						 }
						 
						 
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT")){
//							 System.out.println("INMAA POD " +chkSailDate);
								if((listinvoice.getSubmitPod().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0){
									 //|| listinvoice.getSubmitPol().equals("INMAA") 
									 quantity = 0;//String.valueOf((int) Double.parseDouble(String.valueOf(9.876543210E9)));
									 quantity = Math.round(gettingSlotMessageINMAA(listinvoice.getSubmitBlno()));
									 
									 rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								 }								
						 }
						 
							
						}
						/*END*/

						
						/*Code added for OOG at 19.1.16*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {
							
							quantity = 0;
							
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {
									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);
								}
								
					   }
							

						}
						
if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {
							
							
							int qty=quantity;
							quantity = 0;
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {

									quantity = qty;

								}
					   }
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
							
							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
								quantity = 0;	
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}  
							}
							
							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
								
								
								if(sectorCompany.equals("C0003")){
									
							     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
							    	 
											   float lumpsumRate = 0;
											   
											   lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
											   if(lumpsumRate > 0){
												   //rate = lumpsumRate;
												 //  rate = (lumpsumRate/quantity);
												   tmpTotal = lumpsumRate+(quantity*rate);
												   lumpsumrate=lumpsumRate;
											   }
											   
								}
							     
							}
								
							}
							
							
						 
						}
						
						/*SGC for OOG THC*/
						
                 if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !(special.equalsIgnoreCase("OT/FR IG") && special.equalsIgnoreCase("IMCO+IG")) ) {

						quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							

						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}
						
						/*End*/
						
						/*SGC for OOG*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							
							if (listinvoice.getSubmitPol().matches("UQR|ICT") || listinvoice.getSubmitPod().matches("UQR|ICT")) {

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());
									
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							}

						}
						
						/*End*/
						

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						
						}

						/* End */
						
						//ODO S/C 21.6.16
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();
							
												
							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(16).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(17).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}
							
							
						}
						
						if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
							//////For reefer IMCO alone///////
							quantity = 0;
							if (containerIdList.get(j).toString().equals("53")) {
									quantity = Integer.parseInt(imcoList.get(6).toString());
							}

							if (containerIdList.get(j).toString().equals("54")) {
								quantity = Integer.parseInt(imcoList.get(7).toString());
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							
							
							
							
							//OOG IMCO 31.3.16
							
							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									//if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									//}
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									//if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									//}
								} else {
									quantity = 0;
								}
							}
							
							//END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
									
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
									
								} else {
									quantity = 0;
								}
							}
							
							
							//DI45
							
							if (containerIdList.get(j).toString().equals("20")) {
								if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(18).toString());
									
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getSubmitBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

					if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){		
						//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////		
						if (containerIdList.get(j).toString().equals("57")) {		
							if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {		
								quantity = Integer.parseInt(imcoflexilist.get(2).toString());		
//								System.out.println("57" + quantity);		
							} else {		
								quantity = 0;		
							}		
						}		
						if (containerIdList.get(j).toString().equals("58")) {					
							if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {		
								quantity = Integer.parseInt(imcoflexilist.get(3).toString());		
//								System.out.println("58" + quantity);		
							} else {		
								quantity = 0;		
							}		
						}		
					}		


							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
									&& (!(containerIdList.get(j).toString().equals("20"))) 
									&& (!(containerIdList.get(j).toString().equals("53"))) 
									&& (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
							
//							System.out.println( listinvoice.getSubmitPol() +"--"+ listinvoice.getSubmitPod());
 							/* listString =  StringUtils.join(surchargeList);
							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
									&& (listinvoice.getSubmitPol().equals("QAHMD") || (listinvoice.getSubmitPod().equals("QAHMD")))){
						  
									quantity = 0;
								 
							}*/
						}
						
						
						if (surchargeList.get(i).toString().equals("SC0034")) {
						   if (Integer.parseInt(OOGSlotClassValue) > 0) {
							   if((listinvoice.getSubmitPol().contains("JEA") && (listinvoice.getSubmitPod().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPod().equalsIgnoreCase("KWSWK"))) || 
									   (listinvoice.getSubmitPod().contains("JEA") && (listinvoice.getSubmitPol().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPol().equalsIgnoreCase("KWSWK")))){
								   if (containerIdList.get(j).toString().equals("59")) {
										rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
										
										quantity = Integer.parseInt(OOGSlotClassValue);	
									}
							   }
									
									
						   }
							

						}

						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());


									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						
						///////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

							quantity = 0;
							//							if((listinvoice.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")  )									if((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
//							||(  (listinvoice.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")) )){
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
//							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
//						}
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
						}
						
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}
						
						
						if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {		
							////////added slot loss along with oog quantity/////////		
							Date bafDate = df.parse("17/12/2019");		
							if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX|CSC") && sailDate.compareTo(bafDate)>=0){		
								///// to allow default oog20 qty alone, excluding slot loss/////		
							} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 		
									( (listinvoice.getSubmitPol().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 		
											(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && listinvoice.getSubmitPod().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ||
											(sector.matches("CCG SERVICE|IWCS")) ) ){		
								///// to allow default oog20 qty alone, excluding slot loss/////			
							} else{		
								if (containerIdList.get(j).toString().equals("43")) {		
									quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));		
									rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),		
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);		
								}		
							}		
						}		
								

						 listString =  StringUtils.join(surchargeList);
						if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())){
							//"SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
							if (listString.contains(SURCHARGE_CODE_RF_THC)){
								

								ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								 
										quantity = 0;
 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								 
										quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								 
										quantity = 0;
  
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
									 
										quantity = 0;
								 
								}

							
								
							}
							
							
							if (listString.contains(SURCHARGE_CODE_OOG_THC)) {

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("43")) {								 
										quantity = 0;
								}

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("52")) {
									quantity = 0;
								}

							}
							if(listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC))
									{


								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();
								
								
					
								
								if (containerIdList.get(j).toString().equals("57")) {
									 
									quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals("58")) {
									 
									quantity = 0;
								 
								}
								
								//END

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
									 
										quantity = 0;
 
								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {
 
										quantity = 0;
									 
								}

							  

							
									}
						}

						if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
								&& (listinvoice.getSubmitPol().matches("UQR") || (listinvoice.getSubmitPod().matches("UQR"))) && (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280")) ){
							//// removed all THC calculation for ONE customer for UQR ports alone/////////////
							quantity = 0;
						}
						
						
				//////////For IMCO+OOG//////
										if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
												surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
											if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
												if(containerIdList.get(j).toString().matches("43")){
													quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
												}else if(containerIdList.get(j).toString().matches("52")){
													quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0061")){
												if(containerIdList.get(j).toString().matches("43")){
													quantity = Integer.parseInt(imcoList.get(14).toString());									
												}else if(containerIdList.get(j).toString().matches("52")){
													quantity = Integer.parseInt(imcoList.get(15).toString());	
												}
											}
										}
										
										if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
											quantity = 0;
										}
										//////////For IMCO+OOG//////
								/////////For IMCO+IG//////
										if(special.equals("IMCO+IG") && containerIdList.get(j).toString().matches("11|14") && 
												surchargeList.get(i).toString().matches("SC0025|SC0042|SC0073") ){
											if(surchargeList.get(i).toString().matches("SC0025")){
												/////ot fr surcharge for non imco////
												if(containerIdList.get(j).toString().matches("11")){
													quantity = 0;									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = 0;	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0042")){
												/////ot fr surcharge for non imco////
												if(containerIdList.get(j).toString().matches("11")){
													quantity = quantity- Integer.parseInt(imcoList.get(0).toString());									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = quantity- Integer.parseInt(imcoList.get(1).toString());	
												}
											}
											if(surchargeList.get(i).toString().matches("SC0073")){
												if(containerIdList.get(j).toString().matches("11")){
													quantity = Integer.parseInt(imcoList.get(0).toString());									
												}else if(containerIdList.get(j).toString().matches("14")){
													quantity = Integer.parseInt(imcoList.get(1).toString());	
												}
											}
										}
										
										if( (!special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073")) || (special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073") && !containerIdList.get(j).toString().matches("11|14")) ){
											quantity = 0;
										}
										
										
										//////////For IMCO+IG//////
										
										if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
												(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
												(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
												(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
												(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
												(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
											quantity = 0;
										}
										if(!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
											quantity = 0;
										}
										if(!special.matches("ENTRY AND EXIT SURCHARGE") && !billingTerms.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
											quantity = 0;
										}
										
//										if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//												 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//												(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//														&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//											quantity = 0;
//										}
										
//										|| (
//												special.equals("FLEXI AROMATIC WHITE SPIRIT") && !surchargeList.get(i).toString().matches("SC0064")) || (
//														special.equals("FLEXI BITUMEN") && !surchargeList.get(i).toString().matches("SC0065")) || (
//																special.equals("FLEXI LINEAR ALKYL BENZENE") && !surchargeList.get(i).toString().matches("SC0066")) || (
//																		special.equals("FLEXI BASE OIL") && !surchargeList.get(i).toString().matches("SC0067")) || (
//																				special.equals("FLEXI FURNACE OIL") && !surchargeList.get(i).toString().matches("SC0068"))
//						if(!mt_monitor_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0037") && quantity>0 && rate >0){
//							
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), mt_monitor_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//									mt_monitor_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								mt_monitor_payer_curr = row2.get("currency").toString();
//								if("USD".equals(mt_monitor_payer_curr)){
//									mt_monitor_payer_ex_rate=1.0;	
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber("SC0037");
//							giDtlBean.setAccountHead(surNum);
//							if (containerIdList.get(j).toString().matches("1")) {
//								giDtlBean.setNarration(quantity+" X 20 MTY @ USD "+rate);
//							}else if (containerIdList.get(j).toString().matches("2")) {
//								giDtlBean.setNarration(quantity+" X 40 MTY @ USD "+rate);
//							}else if (containerIdList.get(j).toString().matches("3")) {
//								giDtlBean.setNarration(quantity+" X 45 MTY @ USD "+rate);
//							}
//							
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*mt_monitor_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(mt_monitor_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
						if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
							//rate=0;
							quantity = 0;
						}
						
//						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0045") && quantity>0){
//						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().trim().matches("SC0045|SC0025|SC0026|SC0027") && quantity>0 && rate>0){
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_QAHMD_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//								thc_QAHMD_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								thc_QAHMD_payer_curr = row2.get("currency").toString();
//								if("USD".equals(thc_QAHMD_payer_curr)){
//									thc_QAHMD_payer_ex_rate=1.0;	
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*thc_QAHMD_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(thc_QAHMD_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giTHCQAHMDDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
						if ((surchargeList.get(i).toString().equals("SC0012") ) && ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
								||(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")) )) && (containerIdList.get(j).toString().matches("1|2|3")) ){
							//rate=0;
							quantity = 0;
						}
						
//						if(!phcGIpayer.isEmpty() && surchargeList.get(i).toString().equals("SC0012") && quantity>0 && rate>0){
//							
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), phcGIpayer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//								phcGIpayer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								phcGIpayer_curr = row2.get("currency").toString();
//								if("USD".equals(phcGIpayer_curr)){
//									phcGIpayer_ex_rate = 1.0;
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber("SC0012");
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*phcGIpayer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(phcGIpayer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giPHCDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
//						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0014") && quantity>0){
//						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().matches("SC0014|SC0025|SC0026|SC0027") && quantity>0 && rate>0){
//
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_UQR_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								thc_UQR_payer_curr = row2.get("currency").toString();
//								if("USD".equals(thc_UQR_payer_curr)){
//									thc_UQR_payer_ex_rate = 1.0;
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*thc_UQR_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(thc_UQR_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giTHCUMQDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
	
						// Here if we have qty and rate,these are stored in			
						// invoice container details table		
						// System.out.println("Container=		
						// "+containerIdList.get(j).toString()+" Qty =		
						// "+String.valueOf(quantity)+" Rate =		
						// "+String.valueOf(rate));		
								
//						///////////////		
//						if((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001") ){		
//							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());		
//							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, totBrkBULKCntQty);		
//							rate = lumpsumrate ;		
//						}		
//						///////////////		
								
						Date parDate = df.parse("09/12/2019");		
						if(sailDate.compareTo(parDate)>=0){		
							if ( sector.matches("GALEX|CIX|CSC") && (surchargeList.get(i).toString().matches("SC0059")) ) {		
								////////reefer to be 1.5 times of D type container rates/////////		
								if (containerIdList.get(j).toString().matches("24|26")) {		
									rate = rate* ((float) 1.50);		
								}		
							}		
						}		
								

						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
						
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
									totBrkBULKCntQty,isIsoBased);
							rate = lumpsumrate;
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(totBrkBULKCntQty));
							condtllist.add(String.valueOf(rate));
							condtllist.add(String.valueOf(lumpsumrate));
//							System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
							lodingContainerList.add(condtllist);
						}else{
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0) {
								if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 	
								sector.matches("UAE-UMQ") && listinvoice.getSubmitMlo().equalsIgnoreCase("C00207") &&
								containerIdList.get(j).toString().equals("43")){					
									if( Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate/2));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));		
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);		
										lodingContainerList.add(condtllist);		
									}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){		
										ArrayList condtllist = new ArrayList();		
										condtllist.add(containerIdList.get(j).toString());		
										condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));		
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));		
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);		
										lodingContainerList.add(condtllist);		
									}
								}else{		
									ArrayList condtllist = new ArrayList();		
									condtllist.add(containerIdList.get(j).toString());		
									condtllist.add(String.valueOf(quantity));		
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));		
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);		
									lodingContainerList.add(condtllist);		
								}
							}
						}
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
							//rate=0;
							quantity = 0;
						}						
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || 
								surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
							//rate=0;
							quantity = 0;
						}
						
						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							total =  quoteWithOtherCurrRateToUSD(listinvoice, rate);
						}else{
							total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);	
						}
						
						
						if(tmpTotal > 0){
						total	= tmpTotal;
						}
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
				}
				/*
				 * if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
				 * (sectorCompany.equals("C0001") ||
				 * sectorCompany.equals("C0028")) ) { break; }
				 */
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {
				
				String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);

				String invoiceNumber  ="";
				String refNumber="";
				if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0003") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0028")){
					 invoiceNumber = generatingInvoicePreviewNumber(listinvoice, company);
					 refNumber= generatingRefNoSingaporePreview(listinvoice, company);

				}	
				else if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0004") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0029")){
					 invoiceNumber = generatingInvoicePreviewNumber(listinvoice, company);
					 refNumber= generatingRefNoMalaysiaPreview(listinvoice, company);
				}
				else {
					 invoiceNumber = generatingInvoicePreviewNumber(listinvoice, company);
				}
//				if(listinvoice.getSubmitBlno().equals("BL0378978")){
//					invoiceNumber = "GIN1830607";	
//				}else if(listinvoice.getSubmitBlno().equals("BL0381133")){
//					invoiceNumber = "GIN1830608";	
//				}
				listinvoice.setInvoiceNumber(invoiceNumber);
				listinvoice.setReferenceNo(refNumber);
	
				
//				balaje

				int inscount = insertInvoicePreview(invoiceNumber, listinvoice, String.valueOf(wholetotal), userId, company, chktax,mode);

//				System.out.println("INSERT Invoice Preview HDR = "+inscount);
				
				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				
              
				// here store the amt on general ledger
				if(inscount > 0){
					
					
				//callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);
				double totalUSDTaxAmount = 0;
				try {
					int slno = 1;

					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);

							double settotal = Double.parseDouble(caltotal);
							jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, invoiceNumber, slno, surNum, exchangeRate, settotal, totwithExrate);
							++slno;

							
							//Insert VAT Details in invoice  DUBAI...
							
							if ("C0001".equals(company) || "C0028".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod())) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer())) ){
									
								
									
										String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{listinvoice.getSubmitPayer()},String.class);
										
										String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
										
										String serviceProvided = "";
										
									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
										if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
												listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
											
												serviceProvided = "domestic";
												
										}else{
											
											if("Freight Service".equalsIgnoreCase(serviceType.trim())){
												serviceProvided = "Both";
												
											}else {
												
												if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
														listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
													serviceProvided = "domestic";
												else
													serviceProvided = "international";
											}
										}
											List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
													new Object[] { serviceType,serviceProvided,clientType });
											for (Map row : rows) {
												if(row.get("tax_type") != null){
													listinvoice.setTaxCode(row.get("tax_type").toString().trim());	
													listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
													listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
												}
											}
									
									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate);
									++slno;
									
									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//									System.out.println("Inv preview container start");
									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//										System.out.println("cont"+cnt);
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//										System.out.println("INV No."+invoiceNumber);
//										System.out.println("Con."+condtlvallist.get(0).toString());
//										System.out.println("Sur."+surchargeList.get(k).toString());
										addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
												listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), Float.parseFloat(condtlvallist.get(3).toString()),
												listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate);
										
									}
//									System.out.println("Inv preview container end");
									
								}
							}else{
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//								System.out.println("Inv preview container start");
								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//									System.out.println("cont"+cnt);
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									System.out.println("INV No."+invoiceNumber);
//									System.out.println("Con."+condtlvallist.get(0).toString());
//									System.out.println("Sur."+surchargeList.get(k).toString());
									addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
											listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), Float.parseFloat(condtlvallist.get(3).toString()),
											"","",exchangeRate);
									
								}
//								System.out.println("Inv preview container end");
							}
							
							
						}
					}
					
					listinvoice.setSlNo(slno);

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float
								.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
						
							int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, slno, invtax2.getInvTaxAC(),
									String.valueOf(listinvoice.getExRate()), invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
							++slno;
						}

					}
				} catch (Exception e) {
					e.printStackTrace();
				}//getAmount
				
			//To update VAT in General Ledger
				
			wholetotal+=totalUSDTaxAmount;
			
			
			jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR_PREVIEW,invoiceNumber,invoiceNumber,invoiceNumber);
				
		}else{
			
			wholetotal = 0;
			listinvoice.setInvoiceNumber("-");
			
		}
						
			/*End*/
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	}
	
	private String generatingInvoicePreviewNumber(InvoiceGenerationList listinvoice, String company) throws Exception {
		String query = null;
		String appendstring = null;
		String invoiceNum = null;
		try {
			String location = fetchingLocation(company);
			String year = gettingYear();


				int len = ("DRI" + year).length() + 1;
				
				String sIndexWithPer = "DRI" + year + "%";
				String sIndex =  "DRI" + year;
				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_PREVIEW_NO, 
						new Object[] {sIndex, sIndexWithPer }, String.class);
				

//			System.out.println(invoiceNum);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNum;
	}
	
	private String generatingRefNoSingaporePreview(InvoiceGenerationList listinvoice, String company) throws Exception {
		String query = null;
		String appendstring = null;
		String invoiceNum = null;
		try {
			String location = fetchingLocation(company);
			String year = gettingYear();

               int len = ("DRSI" + year).length() + 1;
				
				String sIndexWithPer = "DRSI" + year + "%";
				String sIndex =  "DRSI" + year;
				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_PREVIEW_NO_SINGAPORE, 
						new Object[] {"DRSI", sIndexWithPer }, String.class);
				
//			System.out.println(invoiceNum);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNum;
	}
	
	private String generatingRefNoMalaysiaPreview(InvoiceGenerationList listinvoice, String company) throws Exception {
		String query = null;
		String appendstring = null;
		String invoiceNum = null;
		try {
			String location = fetchingLocation(company);
			String year = gettingYear();

               int len = ("DRMI" + year).length() + 1;
				
				String sIndexWithPer = "DRMI" + year + "%";
				String sIndex =  "DRMI" + year;
				invoiceNum = jdbcTemplate.queryForObject(InvoiceQueryUtil.GENERATE_INVOICE_PREVIEW_NO_MALAYSIA, 
						new Object[] {"DRMI", sIndexWithPer }, String.class);
				
//			System.out.println(invoiceNum);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNum;
	}
	
	private int insertInvoicePreview(String invoiceNumber, InvoiceGenerationList listinvoice, String total, String userId, String company, boolean chktax,String mode)
			throws Exception {
		int cnt = 0;

		double totLocal = 0;
		double totUSD = 0;
		// listinvoice.setExRate("1");
		if ("C0002".equals(company) && chktax) {

			double finaltotalWithExrate = Integer.parseInt(listinvoice.getExRate()) * Double.parseDouble(total);

			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));

			float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));

			float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

			// Here calculating the total for every surcharges
			totLocal = finaltotalWithExrate + serviceTaxL + educationCESSL + Higher_edu_cessL;
			// System.out.println(finaltotalWithExrate+":"+serviceTaxL+":"+educationCESSL+""+Higher_edu_cessL);
			float serviceTaxUSD = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((Double.parseDouble(total) * 12) / 100))));
			float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
			float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));
			// Here calculating the total for every surcharges
			totUSD = Double.parseDouble(total) + serviceTaxUSD + educationCESSUSD + Higher_edu_cessUSD;
			// System.out.println(Double.parseDouble(total)+":"+serviceTaxUSD+":"+educationCESSUSD+":"+Higher_edu_cessUSD);
		} else {
			totLocal = Double.parseDouble(listinvoice.getExRate()) * Double.parseDouble(total);
			totUSD = Double.parseDouble(total);
		}
		try {

			List sectorList = new ArrayList();
			String taxFlag = "N";
			if("C0002".equals(company)){
				taxFlag = "Y";
			}

			cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice_PREVIEW_HDR, invoiceNumber, listinvoice.getSubmitMlo().trim(), listinvoice.getSubmitPayer(),
					listinvoice.getCurrency(), Double.valueOf((listinvoice.getExRate())), totUSD, totLocal, userId, listinvoice.getQuotationNo(), company,taxFlag, "",mode,listinvoice.getReferenceNo());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cnt;
	}
	
	private void addInvoiceConDtlPreview(String invoiceNo, String containerId, String surchageid, int quantity, float rate,String pol,String pod, float lumpsumrate,String vatType,String vatPerc, String exgRate) throws Exception {

		try {

			

			double bc_amount =0,tc_amount =0,bc_vat =0,tc_vat=0,aed_vat =0,aed_of =0, aed_exg_rate = 3.6725 , vat_per =0;
			
			bc_amount = quantity * rate + lumpsumrate ;
			
			tc_amount = bc_amount * Double.parseDouble(exgRate);
			
			aed_of = bc_amount * aed_exg_rate;
			
			
			if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatType))){
				
				if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatPerc))){
					
					vat_per = Double.parseDouble(vatPerc);
					
					bc_vat = bc_amount * Double.parseDouble(vatPerc) / 100;
					
					tc_vat = tc_amount * Double.parseDouble(vatPerc) / 100;
					
					aed_vat = aed_of * Double.parseDouble(vatPerc) / 100;
				}
				
			}
			
		///	invoice_no, container_id, sur_id, qty, rate,pol,pod,lumpsum_rate,vat_type,vat_perc,vat_amt_aed,vat_exg_rate,of_amount_aed,vat_bc,vat_tc,amount_bc,amount_tc

			int rows = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice2Preview, invoiceNo.toUpperCase(), Integer.parseInt(containerId),
					surchageid.toUpperCase(), quantity, rate,pol,pod,lumpsumrate,CommonUtil.returnEmptyForNull(vatType),vat_per,
					aed_vat,aed_exg_rate,aed_of,bc_vat,tc_vat,bc_amount,tc_amount);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void insertInvoice1Preview(InvoiceGenerationList listinvoice, String voyageid, String vesselname,int slNo) throws Exception {
		String vesselid = getVesselId(vesselname);
		String countrypay = null;
		try {
			//String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_short_name = ? ", new Object[] {listinvoice.getsubmitShortPayer()}, String.class);
			String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);
			if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0015")){
				paymentCenter = "";
//				if(listinvoice.getInvoiceNumber().contains("MIN")){
					paymentCenter = "C0001";				
//				}else{
//					paymentCenter = "C0003";
//				}
			}
			/*if(paymentCenter.equalsIgnoreCase("C0016")){
				paymentCenter = "";
				paymentCenter = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id = ? ", new Object[] {voyageid}, String.class);
			}*/
			
			int rows = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice1Preview, listinvoice.getInvoiceNumber(),slNo,listinvoice.getSubmitBlno(), listinvoice.getSubmitBlno(),
					listinvoice.getSubmitBlno(), paymentCenter);//listinvoice.getCompanyCode()
//			System.out.println("---------------------------------------------------------------------anan");
//			System.out.println("  listinvoice.getsubmitShortPayer()=> "+listinvoice.getsubmitShortPayer()+"  paymentCenter=> "+paymentCenter+"  listinvoice.getCompanyCode()=> "+listinvoice.getCompanyCode()+"  listinvoice.getSubmitPayer()=> "+listinvoice.getSubmitPayer());
			if ("-".equalsIgnoreCase(listinvoice.getCompanyCode())) {
				countrypay = "";
			} else {
				countrypay = listinvoice.getCompanyCode();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String getAmountBBOPreview(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax) throws SQLException {

		String sector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{listinvoice.getSubmitBlno()},String.class);
//		boolean isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);
		
		boolean isIsoBased = true;

		
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);	
		}
			
//		if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getReversePol().contains("JEA") || listinvoice.getReversePod().contains("JEA") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getReversePol().matches("JCT|CICT|SAGT") || listinvoice.getReversePod().matches("JCT|CICT|SAGT") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getReversePol().matches("MYPKL|MYPKG") || listinvoice.getReversePod().matches("MYPKL|MYPKG") ) ){
//			isIsoBased = true;
//		}
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),isIsoBased);

		ArrayList surchargeList = null;
				
				if(!phcPayer.equals("")){
					surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),"",false,isIsoBased);
				}else{
					surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),  listinvoice.getReversePod(),"",false,isIsoBased);	
				}		
				
		//surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod());
				
		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String special = getSpecialTerm(listinvoice.getReverseBlno());
		
		String billingTerms = getBillingTerms(listinvoice.getReverseBlno());
		
		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getReverseBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;
		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;
		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;
		
		
		
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate=0;
		
		
		boolean isSectorQuot = false;
		
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getReversePol(),listinvoice.getReversePod(),sector);
		
		for (Map<String, Object> row3 : rows5) {
		
			if(row3.get("sector") != null){
			isSectorQuot = true;
			}
								
		}
		
		
		try {
			ArrayList imcoList = getDI20DI40(listinvoice.getReverseBlno());
			String imcoRemarks = "";
			
			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}


			for (int i = 0; i < surchargeList.size(); i++) {
//				System.out.println("Surcharge Id - "+surchargeList.get(i).toString());
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {

					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container Id - "+containerNameList.get(j).toString());
						quantity = gettingQuantityNew(listinvoice.getReverseBlno(), containerNameList.get(j).toString());
						
						
						/*THC UMQASR*/
						String listString =  StringUtils.join(surchargeList);
						if ( (surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD)) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
								&& Integer.parseInt(imcoList.get(2).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
								&& Integer.parseInt(imcoList.get(3).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
								&& Integer.parseInt(imcoList.get(0).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
								&& Integer.parseInt(imcoList.get(1).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(1).toString());
							}
							
                            if (containerIdList.get(j).toString().equals("43") 
                            		|| containerIdList.get(j).toString().equals("52")
                            		|| containerIdList.get(j).toString().equals("24")
                            		|| containerIdList.get(j).toString().equals("26")
                            		|| containerIdList.get(j).toString().equals("53")
                            		|| containerIdList.get(j).toString().equals("54")) {
                                quantity = 0;
						    }

						   

						}
						
						/*End*/

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getReversePol(),
								listinvoice.getReversePod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);

						
						/*Code added for OOG at 19.1.16*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {
							
							quantity = 0;
							
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								
								if (containerIdList.get(j).toString().equals("11")) {

									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);

								}
								
					   }
							

						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
							
							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
								quantity = 0;	
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
								
							}

							if (containerIdList.get(j).toString().equals("14")) {
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}
								
								if (imcoflexilist.size() >0 && Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}  
							}
							
						 
						}
						
						/*SGC for OOG THC*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)  && !(special.equalsIgnoreCase("OT/FR IG") && special.equalsIgnoreCase("IMCO+IG")) ) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							

						}
						
						/*End*/
						
						/*SGC for OOG*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							
							if (listinvoice.getReversePol().matches("UQR|ICT") || listinvoice.getReversePod().matches("UQR|ICT")) {

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							}

						}
						
						/*End*/
						

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if ( referQtyList.size() >0 && Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (referQtyList.size() >0 && Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						
						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							
							
							//OOG IMCO 31.3.16
							
							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									//if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									//}
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									//if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									//}
								} else {
									quantity = 0;
								}
							}
							
							//END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getReverseBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
									&& (!(containerIdList.get(j).toString().equals("53"))) 
									&& (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
						/*	String listString =  StringUtils.join(surchargeList);
							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
									&& (listinvoice.getReversePol().equals("QAHMD") || (listinvoice.getReversePod().equals("QAHMD")))){
						  
									quantity = 0;
								 
							}*/
						}

						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//							quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
								// ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().matches("1")) {
									if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(0).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("2")) {
									if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(1).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("3")) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
							}
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
						}
						
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());

						if (quantity > 0 && isDiscount && rate > 0) {
							ArrayList condtllist = new ArrayList();
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(quantity));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,rate));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice,lumpsumrate));
							lodingContainerList.add(condtllist);

						}
						
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR)  || surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))&& !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
							//rate=0;
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals("SC0014") || surchargeList.get(i).toString().equals("SC0031") || surchargeList.get(i).toString().equals("SC0045")) && special.equals("OT/FR IG") ){
							//rate=0;
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
								&& (listinvoice.getSubmitPol().matches("UQR") || (listinvoice.getSubmitPod().matches("UQR"))) && (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280")) ){
							//// removed all THC calculation for ONE customer for UQR ports alone/////////////
							quantity = 0;
						}
						
						// Here multipling the qty and rate for every container
						total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));

				}
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {

				String invoiceNumber = listinvoice.getInvoiceNumber();
				listinvoice.setInvoiceNumber(invoiceNumber);

			//	int inscount = insertInvoice(invoiceNumber, listinvoice, String.valueOf(wholetotal), userId, company, chktax);
				

				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// here store the amt on general ledger
				//callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);  -- Commented to add the VAT in header of GL.

				try {
					int slno=1;
					try{
					 slno = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_INV_MAX_SLNO_PREVIEW,new Object[]{invoiceNumber},Integer.class);
					}catch(EmptyResultDataAccessException e){}
					
					double totalUSDTaxAmount = 0;
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) > 0) {

							//Commented to add vat details in invoice_con_dtl table.
							/*ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

							for (int cnt = 0; cnt < condtllist.size(); cnt++) {
								ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
								//CMA, POL=AEJE1,POD=SOBBO,
								addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
										Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
										listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()));
							}*/

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);

							double settotal = Double.parseDouble(caltotal);
							jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, invoiceNumber, slno, surNum, exchangeRate, settotal, totwithExrate);
							++slno;

							//Insert VAT Details in invoice  DUBAI...
							
							if ("C0001".equals(company) || "C0028".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod())) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer())) ){
									
									/*String allInRate = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHK_ALL_IN_RATE,new Object[]{listinvoice.getQuotationNo()},String.class);
									
									String portChk = "select count(*) from ( select  country_id from port_master where  port_code in ('"+listinvoice.getSubmitPol()+"' , '"+listinvoice.getSubmitPod()+"') ) A";
									
									int countryCnt = jdbcTemplate.queryForObject(portChk,Integer.class);*/
									
									String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{listinvoice.getSubmitPayer()},String.class);
										
									String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);

									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
									String serviceProvided = "";
										
									if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
											listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
										
											serviceProvided = "domestic";
											
									}else{
										
										if("Freight Service".equalsIgnoreCase(serviceType.trim())){
											serviceProvided = "Both";
											
										}else {
											
											if(listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}
									
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
											new Object[] { serviceType,serviceProvided,clientType });
									for (Map row : rows) {
										if(row.get("tax_type") != null){
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());	
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}
									
									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate);
									++slno;
									
									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									///Insert Invoice Coontainer Details with VAT
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										//CMA, POL=AEJE1,POD=SOBBO,
										addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
												listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()),
												listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate);
									}
									
								}
							}else{
								
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
									//CMA, POL=AEJE1,POD=SOBBO,
									addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
											listinvoice.getReversePol(),listinvoice.getReversePod(), Float.parseFloat(condtlvallist.get(3).toString()),"","",exchangeRate);
								}
							}
						}
						
						
						
					}

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float
								.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
						
							int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, slno, invtax2.getInvTaxAC(),
									String.valueOf(listinvoice.getExRate()), invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
							++slno;
						}

					}//getAmountBBO
					
					wholetotal+=totalUSDTaxAmount;
					
					
					
					//general ledger
					jdbcTemplate.update(InvoiceGenerateQuery.UPDATE_INVOICE_HDR_PREVIEW,invoiceNumber,invoiceNumber,invoiceNumber);
					
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	
		
	}
	
/*GST*/
	
	private void insertGSTForInvoicePreview(InvoiceGenerationList listinvoice, String voyage) throws SQLException {

		try {

			//String kkTaxFlag = "N";
			
			//kkTaxFlag = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_KK_TAX_FLAG,new Object[]{invoiceDate},String.class);
			
			double totLocal = 0;
			double totUSD = 0;

			String invoiceNumber = listinvoice.getInvoiceNumber();

			double totalAmountUsd = Double.parseDouble(listinvoice.getInvoiceAmount());
			double finaltotalWithExrateTotal = Double.parseDouble(listinvoice.getExRate())* totalAmountUsd;
			
			//double finaltotalWithExrate = (finaltotalWithExrateTotal * 100)/104.35;
			double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * totalAmountUsd;

			float serviceTaxUSD = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * 6) / 100));
			
			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 6) / 100))));
			
			ArrayList InvTaxlist = new ArrayList();
			InvoiceServiceTAX invTax = new InvoiceServiceTAX();
			invTax.setInvTaxAC("10090011");
			invTax.setInvTaxLocal(serviceTaxL);
			invTax.setInvTaxUSD(serviceTaxUSD);
			InvTaxlist.add(invTax);

			
			int slno = listinvoice.getSlNo();
			String accountHead = getAccountHead(listinvoice.getSubmitPayer());
			
			Iterator ite = InvTaxlist.iterator();
			while (ite.hasNext()) {
				InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
				

				int cnt = jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3Preview, invoiceNumber, slno, invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
						invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
				++slno;
				
				

				// here store the amt on general ledger
				
			}//insertGSTForInvoice

			totUSD = totalAmountUsd + serviceTaxUSD ;
			totLocal = Double.parseDouble(listinvoice.getExRate()) * totUSD;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String getVoyageActivity(String loadingId ) {
		String activity = new String();
		try{
			activity = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VOYAGE_ACTIVITY, String.class,loadingId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return activity;
	}
	
	public boolean checkRateForDiscount(float rate, String surId, String qtnNo, String pol, String pod){
		boolean isDiscount = false;
		////// /// qtnNo param included for future purpose/////
//		For BAF discount exactly rate is -1...BAF. for baf null is -999
//		Jebel ali to Sharjah vv
//		Jebel ali to Khalifa vv
//		Jebel ali to Ajman vv
//		Jebel ali to Umm al Quwain vv
//		Khalifa to Ajman vv
//		Khalifa to Sharjah vv
		try{
			if(rate>0){
				isDiscount = true;
			} else{
				if(rate==-999){
					/////considered as null value for invoicing///
					isDiscount = false;
				} else if(surId.equals("SC0011") && rate!=-1 && rate !=0){
					isDiscount = true;
				} else if(surId.equals("SC0011") && rate==-1 && rate !=0 ){
					isDiscount = true;
				} else{
					isDiscount = false;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isDiscount;
	}
	
	private InvoiceGenerateResultBean getBLQuoteCheck(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		InvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = InvoiceGenerateQuery.samplequery;
			String bboQuery=InvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			String flsSpecial = "";
			
			//invoiceToPayer,quotPayer
			String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
			String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
//			System.out.println("bbo query=>"+bboQry);
//			System.out.println("not bbo query=>"+notBBOQry);
			/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
			
			//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
			String BTLQUERY = " select * from(with a as( "
					+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
					+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
					+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
					+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  l.remarks, l.invoice_to as shipper_id, vq.sector FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
					+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
					+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
					+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
					+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
					+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
					+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
					+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
					+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
					+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
					+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no and  " + " a.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)) tt";
//			System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
			
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID") == null ? "" : row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}
				
				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					flsSpecial = (String) row.get("SPECIAL");
				} else {
					flsSpecial="";
				}
				
				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
//				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//				else System.out.println("PAYER INACTIVE--===========");
//				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
				if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
						|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
						|| !(quotno.contains("QT")) ) 
						|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
							&& chkShipment && chkPyrAct>0    ){
					String blSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = true;
//					isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
					///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
//					 System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
				invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				}else{
				invoiceGenerateRes.setSubmitWoNo("");	
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());
				try{
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_billing, row.get("quotation_no").toString(),invoiceGenerateRes.getSubmitSailingDate());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitQuotContainerType(row1.get("container_type").toString());
						invoiceGenerateRes.setSubmitQuotContainerTypeBilling(row1.get("container_type_billing").toString());
						invoiceGenerateRes.setQuoteCurrency(row1.get("currency").toString());
						invoiceGenerateRes.setSubmitQuotWoNo(row1.get("quote_wo_qo").toString());
						if (row1.get("value") != null) {
					        invoiceGenerateRes.setQuoteCurrencyExRate(row1.get("value").toString());
					    }
					}
//					invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
//					invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,new Object[]{row.get("quotation_no").toString()},String.class));

//					isTsJalAct = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
				}catch(Exception e){
					e.printStackTrace();
				}
				

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				String payCurrency = getPayerCurrency(Pyr);

				if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
					
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}					
					
				}else{

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
				for (Map<String, Object> row2 : rows2) {
                    String exRate = "";
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					
					if(row2.get("round")!= null){
						exRate = row2.get("round").toString();
					}
//anandh
					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
						//'CMA' - C00167
						//'CMACGMPKL' - P01695
						invoiceGenerateRes.setSubmitex_rate("4.00");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}
					else {

						invoiceGenerateRes.setSubmitex_rate(exRate);

					}

				}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				
				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//				int	vesselskpcount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//						isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
						invoiceGenerateRes.setTsJalAct(isTsJalAct);
					}
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				
//				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(payerEmail != null && !payerEmail.trim().isEmpty()){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

//				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////
				String blSectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
						&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
					msg = "pass";
				}
				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String cntaoTHCCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				String tankSurchargeCheck = "pass";
				String entryexitSurchargeCheck = "pass";
				String emptyThcCheck = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				/////shangai THC Check///////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
					
					}
				
				//////////Ningbo(CNNGB) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
					
					}
				
				//////////QINGDAO(CNTAO) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
							cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
							
				}
				
				//////////MESAIEED THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
							
				}
				
				////////// Vietnam(VNITC) THC check/////////
				if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
								|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
								|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

					vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
							invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

				}
						
				//////////PORT SUDAN THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
							
				}
						
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
				
			//// checked - SDPZU
				if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
					//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
					/* emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
				}
				//////////IMCO+OOG special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
					imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
					imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
				}
				//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL")  || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
					flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
					flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
					flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
					flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
					flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
					flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
				}

				//////////TANK SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
					tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0077",isIsoBased);
				}

				//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
					entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
				}

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					if(remarks != null && remarks.toLowerCase().contains("bundle")){
						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
							if(count >0){
							slotCheck="GREEN";
							}else{
								slotCheck="RED";
							}
						
					}else{
					 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"GREEN".equals(slotCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
//					if (!"NoNeed".equals(odoCheck) && invgen) {
//						invoiceGenerateRes.setSubmitDisableMode("ODO");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} */ if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(emptyThcCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (!invoiceGenerateRes.getQuoteCurrency().equals("USD") && (invoiceGenerateRes.getQuoteCurrencyExRate()==null || invoiceGenerateRes.getQuoteCurrencyExRate().isEmpty()) ) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} 
//					if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
//						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					} 
					if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }*/  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") && !invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") || invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			     //   }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
    
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
						Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
			            
						Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
						
						if (!sailingDatePOLISOCheck && !sailingDateCheck) {
			            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}
//			            if(invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && 
//			            		!invoiceGenerateRes.getSubmitWoNo().isEmpty() && !invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() && invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")<0  && !invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") 
//			            		&& (invoiceGenerateRes.getBlSector().matches("SPM|STS") && !invoiceGenerateRes.getSubmitWoNo().equals(invoiceGenerateRes.getSubmitQuotWoNo() )) ){
//			            	invoiceGenerateRes.setSubmitDisableMode("HAPWONOMISMATCHALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }
//			          if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
//				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//				        	
//				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            }
//				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            } 
//				        }
//			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//			        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//			        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//			        	
//			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
//			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            } 
//			        } 
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
			        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
			        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for China to Germany and vice versa/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
				                } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
		        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
		        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNITC ports with certain shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for China to Germany and vice versa/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) && invoiceGenerateRes.getBlSector().equals("WIS")){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("CNNGB|CNSHA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA") && (invoiceGenerateRes.getSubmitPod().matches("PSA") && invoiceGenerateRes.getBookShip().equals("CY/CY")))){
			                	   /////to allow direct quotation only for CNSHA China ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
			                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
			                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(tankSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}
					} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	
	public void insertPendingPCSInvoiceList(InvoiceGenerationList invoiceval,String userId){
		try {
			int value = jdbcTemplate.update(InvoiceGenerateQuery.INSERT_PCS_PENDING_LIST, invoiceval.getInvoiceNumber().trim(),userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public float quoteWithOtherCurrRateToUSD(InvoiceGenerationList listinvoice,float total) {
		float tot = 0;
		if(listinvoice.getQuoteCurrency()!=null && !listinvoice.getQuoteCurrency().equals("USD") ) {
			tot = (float) (total/Double.parseDouble(listinvoice.getQuoteCurrencyExRate()));	
		}else {
			tot = total;	
		}
		return tot;
	}
	
//	public void quoteWithOtherCurrRate(InvoiceGenerationList listinvoice,double totUSD,double totLocal,String total) {
//		if(listinvoice.getQuoteCurrency()!=null && !listinvoice.getQuoteCurrency().equals("USD") ) {
//			totUSD = Double.parseDouble(total)/Double.parseDouble(listinvoice.getExRate());	
//			if(listinvoice.getCurrency().equals(listinvoice.getQuoteCurrency()) ) {
//				totLocal = Double.parseDouble(total);
//			}else {
//				totLocal = Double.parseDouble(listinvoice.getExRate()) * Double.parseDouble(total);
//			}
//		}else {
//			totLocal = Double.parseDouble(listinvoice.getExRate()) * Double.parseDouble(total);
//			totUSD = Double.parseDouble(total);	
//		}
//	}
	
}



