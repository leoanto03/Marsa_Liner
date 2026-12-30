package com.feedertech.finance.transaction.approvals.disputeCorrection;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.JasperConstants;
import com.feedertech.finance.creditnote.CreditNoteService;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.generalInvoice.PrintGeneralInvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDetailBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDAO;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.lowagie.text.Anchor;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.html.simpleparser.HTMLWorker;
import com.lowagie.text.html.simpleparser.StyleSheet;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Repository
public class DisputeCorrectionDAOImpl implements DisputeCorrectionDAO {

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	CommonUtilityService objCommonService;
	@Autowired
	private InvoiceService invoiceService;
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;
	@Autowired
	InvoiceDAO invoicedao;

	// on clicking view report

	@Override
	public List<DisputeCorrectionBean> getSOACustomerDtlReport(DisputeCorrectionBean objSOACustomerBean) {
		List<DisputeCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			String sToDate = "", formDate = "";
			String sCompanyCode = "";
			String chkCmpCode = "", isComapany = "";

			if (objSOACustomerBean.getToDate() != null && objSOACustomerBean.getToDate() != "") {
				sToDate = objSOACustomerBean.getToDate();
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}

			if (objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
				formDate = objSOACustomerBean.getFromDate();

			if (objSOACustomerBean != null) {
				if (objSOACustomerBean.getCompanyCode() != null && objSOACustomerBean.getCompanyCode().trim() != "")
					isComapany = "COMPANYWISE";
				else
					isComapany = "PAYMENTCENTERWISE";

				String dynamicQuery = DisputeCorrectionQueryUtil.CONSOLIDATED_CN;
				lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery,
						new Object[] { isComapany, objSOACustomerBean.getCompanyCode(), objSOACustomerBean.getFilterCustomerCode(), objSOACustomerBean.getFilterPayerCode(),
								formDate, sToDate }, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			/*
			 * if (userDetails.isAgent()) { dynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 * 
			 * if (objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" &&
			 * objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { System.out.println(
			 * "FromDate:::::::::::::::::::::excel:::::::::::::::::::"
			 * +objSOACustomerBean.getFromDate()); dynamicQuery
			 * +=" AND INVOICE_DT between to_date('"
			 * +objSOACustomerBean.getFromDate
			 * ()+"','DD/MM/YYYY') and to_date('"+
			 * objSOACustomerBean.getToDate()+"','DD/MM/YYYY') " +
			 * "order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getFilterPayerCode(),
			 * objSOACustomerBean.getFilterPayerCode(),sToDate, sCompanyCode },
			 * new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * }else{
			 */
			// dynamicQuery
			// +=" order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";

			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<DisputeCorrectionBean> getList() {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<DisputeCorrectionBean> objSoaCustomerList = new ArrayList<>();
		String orderBy = "order by dispute_id desc";
		String wherecond = "";

		if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
			wherecond = " and (pol in (select pm.port_code from port_master pm where pm.country_id='C0017' and pm.port_status='Y') or pod in (select pm.port_code from port_master pm where pm.country_id='C0017' and pm.port_status='Y') or dc.created_by ='"+userDetails.getUserId()+"') " + "";
		} else if (userDetails.getUserId().equalsIgnoreCase("E312") || userDetails.getUserId().equalsIgnoreCase("E365") || userDetails.getUserId().equalsIgnoreCase("E231")
				|| userDetails.getUserId().equalsIgnoreCase("M001") || userDetails.getUserId().equalsIgnoreCase("E1226") || userDetails.getUserId().equalsIgnoreCase("E1255")
				|| userDetails.getUserId().equalsIgnoreCase("E1383")) {

			wherecond = "";
		}

		else if (!userDetails.getUserId().equalsIgnoreCase("E312") && !userDetails.getUserId().equalsIgnoreCase("E365") && !userDetails.getUserId().equalsIgnoreCase("E231") 
				&& !userDetails.getUserId().equalsIgnoreCase("M001") && !userDetails.getUserId().equalsIgnoreCase("E894") && !userDetails.getUserId().equalsIgnoreCase("E1226") 
				&& !userDetails.getUserId().equalsIgnoreCase("E1255") && !userDetails.getUserId().equalsIgnoreCase("E1383")) {
			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails.getUserId() }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}

		objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

		return objSoaCustomerList;
	}
	
	

	@Override
	public List<DisputeCorrectionBean> getListData(String deptId) {
		// TODO Auto-generated method stub
		String userDetails ="M001";

		List<DisputeCorrectionBean> objSoaCustomerList = new ArrayList<>();
		String orderBy = "order by dispute_id desc";
		String wherecond = "";

		if (userDetails.equalsIgnoreCase("E312") || userDetails.equalsIgnoreCase("E365") || userDetails.equalsIgnoreCase("E231")  || userDetails.equalsIgnoreCase("E1226")
				|| userDetails.equalsIgnoreCase("M001") || userDetails.equalsIgnoreCase("E1255") || userDetails.equalsIgnoreCase("E1383")) {

			wherecond = "";
		}

		else if (!userDetails.equalsIgnoreCase("E312") && !userDetails.equalsIgnoreCase("E365") && !userDetails.equalsIgnoreCase("E1226") 
				&& !userDetails.equalsIgnoreCase("E231") && !userDetails.equalsIgnoreCase("M001") && !userDetails.equalsIgnoreCase("E1255")
				&& !userDetails.equalsIgnoreCase("E1383")) {
			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}
		
		wherecond = " and dm.dept_code = " + "'" + deptId + "'" + "";

		objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST1 + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

		return objSoaCustomerList;
	}

	@Override
	public List<DisputeCorrectionDTO> getCustomerDetail(DisputeCorrectionDTO objSoaCustomerDTO) {
		List<DisputeCorrectionDTO> objCustomerDtlList = new ArrayList<>();
		try {
			Object[] params = new Object[] { objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(),
					objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getFromDate(), objSoaCustomerDTO.toString(), objSoaCustomerDTO.getFromDate(),
					objSoaCustomerDTO.getToDate(), objSoaCustomerDTO.getMlo(), objSoaCustomerDTO.getCompany() };
			System.out.println(params.length);
			System.out.println(params);
			System.out.println();
			// objCustomerDtlList =
			// jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_CUSTOMER_DTL,
			// params, new BeanPropertyRowMapper<>(DisputeCorrectionDTO.class));
		} catch (Exception e) {

		}
		return objCustomerDtlList;
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {
			// lCompanyList =
			// jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_COMPANY_LIST,
			// new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCompanyList;
	}

	@Override
	public List<SelectivityBean> getPaymentCentreList() {
		List<SelectivityBean> lPaymentCentreList = new ArrayList<>();
		try {
			// lPaymentCentreList =
			// jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_PAYMENT_CENTRE_LIST,
			// new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPaymentCentreList;
	}

	// View consolidated Report on selecting company wise
	/*
	 * @Override public List<DisputeCorrectionBean> getSOAConsolidatedReport
	 * (String type) { List<DisputeCorrectionBean> lSoaCustomerHdrDtlList = new
	 * ArrayList<>(); try { CONSOLIDATED_CW } catch (Exception e) {
	 * e.printStackTrace(); } return lSoaCustomerHdrDtlList; }
	 */

	@Override
	public List<SelectivityBean> getSOAConsolidatedReport(String type,String invNo) {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {
			
			

			if (type.equalsIgnoreCase("GI")) {
				String query =DisputeCorrectionQueryUtil.CONSOLIDATED_GI;
				
				query = query +" and INVOICE_NO Ilike '%"+invNo+"%'  limit 50";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				
				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("id"));
					bean.setText((String) row.get("text"));					
					lSoaCustomerHdrDtlList.add(bean);

				}
				
			} else if (type.equalsIgnoreCase("SI")) {
				
				String query =DisputeCorrectionQueryUtil.CONSOLIDATED_SI;
				
				query = query +" and INVOICE_NO Ilike '%"+invNo+"%'  limit 50";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				
				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("id"));
					bean.setText((String) row.get("text"));					
					lSoaCustomerHdrDtlList.add(bean);

				}			
				
				

			} else if (type.equalsIgnoreCase("PHC")) {
				
				String query =DisputeCorrectionQueryUtil.CONSOLIDATED_PHC;
				
				query = query +" and INVOICE_NO Ilike '%"+invNo+"%'  limit 50";
				
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				
				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("id"));
					bean.setText((String) row.get("text"));					
					lSoaCustomerHdrDtlList.add(bean);

				}

			} else if (type.equalsIgnoreCase("CN")) {
				
				String query =DisputeCorrectionQueryUtil.CONSOLIDATED_CN;
				
				query = query +" and creditnote_no Ilike '%"+invNo+"%'  limit 50";
				
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				
				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("id"));
					bean.setText((String) row.get("text"));					
					lSoaCustomerHdrDtlList.add(bean);

				}

			} else if (type.equalsIgnoreCase("DN")) {
				
				String query =DisputeCorrectionQueryUtil.CONSOLIDATED_DN;
				
				query = query +" and debitnote_no Ilike '%"+invNo+"%'  limit 50";
				
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				
				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("id"));
					bean.setText((String) row.get("text"));					
					lSoaCustomerHdrDtlList.add(bean);

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<SelectivityBean> departmentList() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.Department_List, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<SelectivityBean> departmentListforCNReq() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.Department_List_For_CNReq, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<SelectivityBean> createdByList() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.createdByList, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<SelectivityBean> assigneeList() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.assignee_List, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	// Export Consolidated Excel/view Consolidated if payment center
	@Override
	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentre(String invoiceNumber, String invoiceType) {
		List<DisputeCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			if (invoiceType.equalsIgnoreCase("GI")) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.DISPUTED_GI, new Object[] { invoiceNumber }, new BeanPropertyRowMapper<>(
						DisputeCorrectionBean.class));
			} else if (invoiceType.equalsIgnoreCase("SI")) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.DISPUTED_SI, new Object[] { invoiceNumber }, new BeanPropertyRowMapper<>(
						DisputeCorrectionBean.class));

			} else if (invoiceType.equalsIgnoreCase("PHC")) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.DISPUTED_PHC, new Object[] { invoiceNumber }, new BeanPropertyRowMapper<>(
						DisputeCorrectionBean.class));

			} else if (invoiceType.equalsIgnoreCase("CN")) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.DISPUTED_CN, new Object[] { invoiceNumber, invoiceNumber, invoiceNumber },
						new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			} else if (invoiceType.equalsIgnoreCase("DN")) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query(DisputeCorrectionQueryUtil.DISPUTED_DN, new Object[] { invoiceNumber, invoiceNumber, invoiceNumber },
						new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<DisputeCorrectionBean> getSOAConsolidatedReportIws(DisputeCorrectionBean objSOACustomerBean) {
		List<DisputeCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			String sToDate = "", formDate = "";
			if (objSOACustomerBean.getToDate() != null && objSOACustomerBean.getToDate() != "") {
				sToDate = objSOACustomerBean.getToDate();
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}

			if (objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
				formDate = objSOACustomerBean.getFromDate();

			String dynamicQuery = DisputeCorrectionQueryUtil.CONSOLIDATED_CN;
			lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new Object[] { objSOACustomerBean.getCompanyCode(), objSOACustomerBean.getPayerCode(), formDate, sToDate },
					new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
			/*
			 * String consolidatedDynamicQuery =
			 * SoaCustomerQueryUtil.GET_CONSOLIDATED_SOA_CUSTOMER_REPORT_IWS;
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext
			 * ().getAuthentication().getPrincipal(); if (userDetails.isAgent())
			 * { dynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; } if
			 * (userDetails.isAgent()) { consolidatedDynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 * 
			 * if (objSOACustomerBean.getPayerCode() != null &&
			 * objSOACustomerBean.getPayerCode() != "") {
			 * if((objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ||
			 * (objSOACustomerBean.getToDate() !=null) &&
			 * objSOACustomerBean.getToDate() != "")){
			 * if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){ dynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"
			 * +objSOACustomerBean.getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { dynamicQuery +=
			 * "AND INVOICE_DT <= to_date('"
			 * +objSOACustomerBean.getToDate()+"','DD/MM/YYYY') "; }
			 * dynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getCompanyCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * }else{ dynamicQuery
			 * +=" order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getCompanyCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class)); }
			 * } else if((objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ||
			 * (objSOACustomerBean.getToDate() !=null) &&
			 * objSOACustomerBean.getToDate() != "")){ if
			 * (objSOACustomerBean.getPayerCode() != null &&
			 * objSOACustomerBean.getPayerCode() != "") {
			 * if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){ dynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"
			 * +objSOACustomerBean.getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { dynamicQuery +=
			 * "AND INVOICE_DT <= to_date('"
			 * +objSOACustomerBean.getToDate()+"','DD/MM/YYYY') "; }
			 * dynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getCompanyCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * }else{ if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){
			 * consolidatedDynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"+objSOACustomerBean
			 * .getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { consolidatedDynamicQuery
			 * += "AND INVOICE_DT <= to_date('"+objSOACustomerBean.getToDate()+
			 * "','DD/MM/YYYY') "; } consolidatedDynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList =
			 * jdbcTemplate.query(consolidatedDynamicQuery, new Object[] {
			 * sToDate,objSOACustomerBean.getCompanyCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class)); }
			 * 
			 * }else { consolidatedDynamicQuery
			 * +=" order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList =
			 * jdbcTemplate.query(consolidatedDynamicQuery, new Object[] {
			 * sToDate,objSOACustomerBean.getCompanyCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * 
			 * }
			 */
			System.out.println(dynamicQuery);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Override
	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentreIws(DisputeCorrectionBean objSOACustomerBean) {
		List<DisputeCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			String sToDate = "", formDate = "";
			if (objSOACustomerBean.getToDate() != null && objSOACustomerBean.getToDate() != "") {
				sToDate = objSOACustomerBean.getToDate();
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}

			if (objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
				formDate = objSOACustomerBean.getFromDate();

			String dynamicQuery = DisputeCorrectionQueryUtil.CONSOLIDATED_CN;
			lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new Object[] { objSOACustomerBean.getCompanyCode(), objSOACustomerBean.getPayerCode(), formDate, sToDate },
					new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			/*
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext
			 * ().getAuthentication().getPrincipal(); if (userDetails.isAgent())
			 * { dynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 * 
			 * String consolidatedDynamicQuery =
			 * SoaCustomerQueryUtil.GET_CONSOLIDATED_SOA_CUSTOMER_REPORT_PAYMENT_IWS
			 * ; if (userDetails.isAgent()) { consolidatedDynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; } if
			 * (objSOACustomerBean.getPayerCode() != null &&
			 * objSOACustomerBean.getPayerCode() != "") {
			 * if((objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ||
			 * (objSOACustomerBean.getToDate() !=null) &&
			 * objSOACustomerBean.getToDate() != "")){
			 * if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){ dynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"
			 * +objSOACustomerBean.getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { dynamicQuery +=
			 * "AND INVOICE_DT <= to_date('"
			 * +objSOACustomerBean.getToDate()+"','DD/MM/YYYY') "; }
			 * dynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getPaymentCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * }else{ dynamicQuery
			 * +=" order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getPaymentCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class)); }
			 * 
			 * } else if((objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ||
			 * (objSOACustomerBean.getToDate() !=null) &&
			 * objSOACustomerBean.getToDate() != "")){ if
			 * (objSOACustomerBean.getPayerCode() != null &&
			 * objSOACustomerBean.getPayerCode() != "") {
			 * if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){ dynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"
			 * +objSOACustomerBean.getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { dynamicQuery +=
			 * "AND INVOICE_DT <= to_date('"
			 * +objSOACustomerBean.getToDate()+"','DD/MM/YYYY') "; }
			 * dynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery, new
			 * Object[] { objSOACustomerBean.getPayerCode(),
			 * objSOACustomerBean.getPayerCode(),sToDate,
			 * objSOACustomerBean.getPaymentCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class));
			 * }else{
			 * System.out.println("CONSOLIDATED:::::WITHOUT_PAYER:::::::::::::::"
			 * ); if(objSOACustomerBean.getFromDate() !=null &&
			 * objSOACustomerBean.getFromDate() != "" ){
			 * consolidatedDynamicQuery
			 * +=" AND INVOICE_DT >= to_date('"+objSOACustomerBean
			 * .getFromDate()+"','DD/MM/YYYY')";
			 * 
			 * } if(objSOACustomerBean.getToDate() !=null &&
			 * objSOACustomerBean.getToDate() != "") { dynamicQuery +=
			 * "AND INVOICE_DT <= to_date('"
			 * +objSOACustomerBean.getToDate()+"','DD/MM/YYYY') "; }
			 * consolidatedDynamicQuery +=
			 * " order by PM.PAYER_NAME ASC,INVOICE_DT ASC ,INVOICE_NO ASC";
			 * 
			 * lSoaCustomerHdrDtlList =
			 * jdbcTemplate.query(consolidatedDynamicQuery, new Object[]
			 * {sToDate, objSOACustomerBean.getPaymentCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class)); }
			 * 
			 * } else { consolidatedDynamicQuery
			 * +=" order by PM.PAYER_NAME ASC,INVOICE_DT ASC,INVOICE_NO ASC";
			 * lSoaCustomerHdrDtlList =
			 * jdbcTemplate.query(consolidatedDynamicQuery, new Object[]
			 * {sToDate, objSOACustomerBean.getPaymentCode() }, new
			 * BeanPropertyRowMapper<SOACustomerBean>(SOACustomerBean.class)); }
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}

	@Autowired
	CreditNoteService objCreditNoteService;

	// code added for bulk mail
	// @Override
	// public synchronized boolean bulkMail(DisputeCorrectionBean
	// objSOACustomerBean, HttpServletRequest request, HttpServletResponse
	// response) {
	// List<SelectivityBean> lInvoiceList = objSOACustomerBean.getBulkInvoice();
	// UserDetail userDetails = (UserDetail)
	// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	// BunkerRateEmployeeBean objEmployeeBean =
	// getUserMail(userDetails.getUserId());
	// try {
	// Email email = new Email();
	// // get payer email
	// String sPayerMailId = getPayerMail(objSOACustomerBean.getPayerCode());
	// //String sPayerName =
	// jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.GETPAYERNAME, new
	// Object[] { objSOACustomerBean.getPayerCode() }, String.class);
	// String path = ConfigurationProps.exportFilesPath;
	// path += "/" + objSOACustomerBean.getPayerCode();
	// String sFromAddress = "appsupport@marsaocean.com";
	//
	// if (objEmployeeBean.getEmployeeEmailId().contains("simatech"))
	// sFromAddress = objEmployeeBean.getEmployeeEmailId();
	//
	// email.setFromEmailAddress(sFromAddress);
	//
	// sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId();
	// sPayerMailId = sPayerMailId.replaceFirst("joel@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId.replaceFirst("appsupport@marsaocean.com", "");
	// sPayerMailId = sPayerMailId.replaceFirst("wahid@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId + "," + "appsupport@marsaocean.com" +
	// ",wahid@paragondynamics.in , joel@paragondynamics.in ";
	// sPayerMailId = sPayerMailId.replaceAll(",,", ",");
	//
	// /*
	// * if("C0003".equals(objSOACustomerBean.getCompanyCode()))
	// * sPayerMailId = sPayerMailId +","+"timothy.oh@paragondynamics.in.sg";
	// */
	//
	// String[] toEmailIds = sPayerMailId.split(",");
	// email.setToEmailAddress(toEmailIds);
	// // email.setSubject(sPayerName.toUpperCase());
	// String excelPath = path + "/SOACustomer.xls";
	// StringBuffer sb = new StringBuffer();
	//
	// sb.append("Dear Customer \n\n");
	// sb.append("Please find the attachment for Invoice details:\n\n");
	//
	// sb.append("Best Regards" + "\n\n");
	//
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
	// + "\n\n" +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) +
	// "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName())
	// + "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress())
	// + "\n\n");
	// sb.append("T: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) +
	// "\n\nF: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
	// + "\n\nEmail: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
	//
	// email.setBodyText(sb.toString());
	// // lFilePathList.add(excelPath);
	//
	// /*for (SelectivityBean objSelectivityBean : lInvoiceList) {
	// String filePath = "";
	// if (objSelectivityBean.getId().contains("PHC"))
	// filePath = createPHCInvoice(objSelectivityBean.getId(), request, path);
	// else if (objSelectivityBean.getId().contains("DGI") ||
	// objSelectivityBean.getId().contains("SIGI"))
	// filePath = generateGIPDF(email, request, path,
	// objSelectivityBean.getId());
	// else if (objSelectivityBean.getId().contains("SIN") ||
	// objSelectivityBean.getId().contains("DIN"))
	// filePath = createSIInvoice(objSelectivityBean.getId(), email, request,
	// path);
	// else if (objSelectivityBean.getId().contains("CN"))
	// filePath =
	// objCreditNoteService.createPDFFormat(objSelectivityBean.getId(), request,
	// response, path);
	// else if (objSelectivityBean.getId().contains("DR"))
	// filePath = GeneratedDebitNotePDFformat(objSelectivityBean.getId(), email,
	// request);
	// lFilePathList.add(filePath);
	// }*/
	//
	// //
	// objSoaCustomerService.exportSOAconsolidatedReport(path,objSOACustomerBean);
	//
	// MailUtility.sendMailMultipleAttachments(email);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// return true;
	//
	// }

	// code added for bulk mail
	// @Override
	// public synchronized boolean bulkMail2(DisputeCorrectionBean
	// objSOACustomerBean, HttpServletRequest request, HttpServletResponse
	// response) {
	// List<SelectivityBean> lInvoiceList = objSOACustomerBean.getBulkInvoice();
	// UserDetail userDetails = (UserDetail)
	// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	// BunkerRateEmployeeBean objEmployeeBean =
	// getUserMail(userDetails.getUserId());
	// try {
	// Email email = new Email();
	// // get payer email
	// String sPayerMailId = getPayerMail(objSOACustomerBean.getPayerCode());
	// String sPayerMailId1 = "support@paragondynamics.in";
	//
	// //String sPayerName =
	// jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.GETPAYERNAME, new
	// Object[] { objSOACustomerBean.getPayerCode() }, String.class);
	// String path = ConfigurationProps.exportFilesPath;
	// path += "/" + objSOACustomerBean.getPayerCode();
	// String sFromAddress = "appsupport@marsaocean.com";
	//
	// if (objEmployeeBean.getEmployeeEmailId().contains("simatech"))
	// sFromAddress = objEmployeeBean.getEmployeeEmailId();
	//
	// email.setFromEmailAddress(sFromAddress);
	//
	// sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId();
	// sPayerMailId = sPayerMailId.replaceFirst("joel@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId.replaceFirst("appsupport@marsaocean.com", "");
	// sPayerMailId = sPayerMailId.replaceFirst("wahid@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId + "," + "appsupport@marsaocean.com" +
	// ",wahid@paragondynamics.in , joel@paragondynamics.in";
	// sPayerMailId = sPayerMailId.replaceAll(",,", ",");
	//
	// System.out.println("PAYERMAILLIST::" + sPayerMailId);
	//
	// /*
	// * if("C0003".equals(objSOACustomerBean.getCompanyCode()))
	// * sPayerMailId = sPayerMailId +","+"timothy.oh@paragondynamics.in.sg";
	// */
	//
	// String[] toEmailIds = sPayerMailId.split(",");
	// email.setToEmailAddress(toEmailIds);
	// String[] bccEmailAddress = sPayerMailId1.split(",");
	// email.setBccEmailAddress(bccEmailAddress);
	// //email.setSubject(sPayerName.toUpperCase());
	// String excelPath = path + "/SOACustomer.xls";
	// StringBuffer sb = new StringBuffer();
	//
	// sb.append("Dear Customer \n\n");
	// sb.append("Please find the attachment for Invoice details:\n\n");
	//
	// sb.append("Best Regards" + "\n\n");
	//
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
	// + "\n\n" +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) +
	// "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName())
	// + "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress())
	// + "\n\n");
	// sb.append("T: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) +
	// "\n\nF: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
	// + "\n\nEmail: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
	//
	// email.setBodyText(sb.toString());
	// List<String> lFilePathList = new ArrayList<>();
	// lFilePathList.add(excelPath);
	// //
	// ///////////////////////////////////////////////////////////////////////////////////////////
	// for (SelectivityBean objSelectivityBean : lInvoiceList) {
	// String filePath = "";
	// if (objSelectivityBean.getId().contains("PHC"))
	// filePath = createPHCInvoice2(objSelectivityBean.getId(), request, path);
	// else if (objSelectivityBean.getId().contains("DGI") ||
	// objSelectivityBean.getId().contains("SIGI"))
	// filePath = generateGIPDF2(email, request, path,
	// objSelectivityBean.getId());
	// else if (objSelectivityBean.getId().contains("SIN") ||
	// objSelectivityBean.getId().contains("DIN"))
	// filePath = createSIInvoice2(objSelectivityBean.getId(), email, request,
	// path);
	// else if (objSelectivityBean.getId().contains("CN"))
	// filePath =
	// objCreditNoteService.createPDFFormat2(objSelectivityBean.getId(),
	// request, response, path);
	// else if (objSelectivityBean.getId().contains("DR"))
	// filePath = GeneratedDebitNotePDFformat2(objSelectivityBean.getId(),
	// email, request);
	// lFilePathList.add(filePath);
	// }
	//
	// //
	// objSoaCustomerService.exportSOAconsolidatedReport(path,objSOACustomerBean);
	//
	// MailUtility.sendMailMultipleAttachments(email);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// return true;
	//
	// }

	/*
	 * @Autowired private SoaCustomerService objSoaCustomerService;
	 */

	// @Override
	// public synchronized boolean sendSOA(DisputeCorrectionBean
	// objSOACustomerBean, HttpServletRequest request, HttpServletResponse
	// response) {
	// UserDetail userDetails = (UserDetail)
	// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	// BunkerRateEmployeeBean objEmployeeBean =
	// getUserMail(userDetails.getUserId());
	// try {
	// Email email = new Email();
	// // get payer email
	// String sPayerMailId1 = "support@paragondynamics.in";
	// String sPayerMailId = getPayerMail(objSOACustomerBean.getPayerCode());
	//
	// //String sPayerName =
	// jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.GETPAYERNAME, new
	// Object[] { objSOACustomerBean.getPayerCode() }, String.class);
	// String path = ConfigurationProps.exportFilesPath;
	// path += "/" + objSOACustomerBean.getPayerCode();
	// String sFromAddress = "appsupport@marsaocean.com";
	//
	// if (objEmployeeBean.getEmployeeEmailId().contains("simatech"))
	// sFromAddress = objEmployeeBean.getEmployeeEmailId();
	//
	// email.setFromEmailAddress(sFromAddress);
	//
	// sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId();
	// sPayerMailId = sPayerMailId.replaceFirst("joel@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId.replaceFirst("appsupport@marsaocean.com", "");
	// sPayerMailId = sPayerMailId.replaceFirst("wahid@paragondynamics.in", "");
	// sPayerMailId = sPayerMailId + "," + "appsupport@marsaocean.com" +
	// ",wahid@paragondynamics.in,joel@paragondynamics.in";
	// sPayerMailId = sPayerMailId.replaceAll(",,", ",");
	//
	// System.out.println("PAYERMAILLIST::" + sPayerMailId);
	//
	// /*
	// * if("C0003".equals(objSOACustomerBean.getCompanyCode()))
	// * sPayerMailId = sPayerMailId ;
	// */
	//
	// String[] toEmailIds = sPayerMailId.split(",");
	// // String[] toEmailIds = "sjkkannan@gmail.com".split(",");
	// email.setToEmailAddress(toEmailIds);
	// String[] bccEmailAddress = sPayerMailId1.split(",");
	// email.setBccEmailAddress(bccEmailAddress);
	//
	// //email.setSubject(sPayerName.toUpperCase());
	// String excelPath = path + "/SOACustomer.xls";
	// StringBuffer sb = new StringBuffer();
	//
	// sb.append("Dear Customer \n\n");
	// sb.append("Please find the attachment for Invoice details:\n\n");
	//
	// sb.append("Best Regards" + "\n\n");
	//
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
	// + "\n\n" +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) +
	// "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName())
	// + "\n\n");
	// sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress())
	// + "\n\n");
	// sb.append("T: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) +
	// "\n\nF: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
	// + "\n\nEmail: " +
	// CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
	//
	// email.setBodyText(sb.toString());
	// List<String> lFilePathList = new ArrayList<>();
	// lFilePathList.add(excelPath);
	//
	// //
	// objSoaCustomerService.exportSOAconsolidatedReport(path,objSOACustomerBean);
	//
	// MailUtility.sendMailMultipleAttachments(email);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// return true;
	//
	// }

	@Autowired
	DebitNoteDAO objDebitNoteDAO;

	private String GeneratedDebitNotePDFformat(String debitNoteNo, Email email, HttpServletRequest request) {

		ServletContext context = request.getServletContext();
		String path = ConfigurationProps.debitNoteFilePath;
		DebitNoteBean objDebitNoteBean = objDebitNoteDAO.getDebitNoteForView(debitNoteNo);
		DebitNoteBean objDebitNoteVslVoyBean = objDebitNoteDAO.getVesselVoyageWithInvoice(objDebitNoteBean.getInvoiceNo());
		String payer_For_India_Bank_Details = objDebitNoteDAO.checkPayerForIndiaBankDetails(debitNoteNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		objDebitNoteBean.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		path = path + objDebitNoteVslVoyBean.getVoyage() + "/" + objDebitNoteBean.getAcctHeadName().trim() + "/" + debitNoteNo + "/";
		System.out.println("Usd PDF" + path);

		String payerId = objDebitNoteBean.getAccountHeadCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {

			PdfWriter writer = null;

			writer = PdfWriter.getInstance(document, new FileOutputStream(path + debitNoteNo + ".pdf"));

			document.open();
			// String path2 = "/home/sathya/raghavan/Feeder/feb 2016/1122016";
			// String path2 = "D//";
			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell(new Paragraph("DEBIT NOTE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getAcctHeadName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getPayerAddress(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Tel No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerTelNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Fax No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Email: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerEmail()), tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Debit Note No :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(debitNoteNo), tableFont));
			nestedAddRight.addCell(new Paragraph("Date :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getDebitNoteDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Reference. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVoyage()), tableFont));

			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.45f, 0.15f, 0.15f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount " + "(" + objDebitNoteBean.getCurrencyCode() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount " + "(" + objDebitNoteBean.getCompanyCurrency() + ")", tableFont));

			PdfPCell cell2;
			PdfPCell cellSubject;
			// narration - subject - start
			Iterator<DebitNoteDetailBean> it = objDebitNoteBean.getDebittables().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				DebitNoteDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String narration = objDebitNoteBean.getNarration();
				std.append("Subject : " + narration + "\n\n\n");
				std.append("Sub Group Code : " + invoiceDtl.getSubGroupCode() + "\n");
				std.append(invoiceDtl.getSubGroupName() + "\n");
				std.append("Account Code:Â­ " + invoiceDtl.getDrdtlAccountHead() + "\n");
				std.append(invoiceDtl.getAccountHeadName() + "\n");
				std.append("Narration:Â­ " + invoiceDtl.getDtlNarration() + "\n");

				countDtl++;
			} // while close
				// narration - subject - end

			cellSubject = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			nestedTblHeader.addCell(cellSubject);

			// cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			// cell2.setFixedHeight(270f);
			// nestedTblHeader.addCell(cell2);

			StringBuffer stamt = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc = objDebitNoteBean.getDebittables().iterator();
			int countDtls = 1;
			while (itsubacc.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc.next();
				if (invoiceDtl1.getTcAmount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getTcAmount());
					stamt.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<DebitNoteDetailBean> it2 = objDebitNoteBean.getDebittables().iterator();
			while (it2.hasNext()) {
				DebitNoteDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getBcAmount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getBcAmount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Exchange Rate : " + objDebitNoteBean.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalTCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalBCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objDebitNoteBean.getTotalBCAmountInWords() + " \n" + objDebitNoteBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");

			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES, PLEASE NOTIFY WITHIN 10 DAYS FROM THE DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(1);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("INDIA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("SRILANKA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {


				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				// nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(),
				// tablenormal));
			}

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nestedForSignature.addCell(cell2);
			} else {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);
				nestedForSignature.addCell(cell2);
			}

			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.setTotalWidth(800);

			document.add(table);

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		String emailAttachment = path + debitNoteNo + ".pdf";

		return emailAttachment;
	}

	private String GeneratedDebitNotePDFformat2(String debitNoteNo, Email email, HttpServletRequest request) {

		ServletContext context = request.getServletContext();
		String path ="/root/MARSA1/MARSA1/MARSALINER/GeneratedFiles/debitnote/";
		DebitNoteBean objDebitNoteBean = objDebitNoteDAO.getDebitNoteForView2(debitNoteNo);
		DebitNoteBean objDebitNoteVslVoyBean = objDebitNoteDAO.getVesselVoyageWithInvoice(objDebitNoteBean.getInvoiceNo());
		String payer_For_India_Bank_Details = objDebitNoteDAO.checkPayerForIndiaBankDetails(debitNoteNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		objDebitNoteBean.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		path = path + objDebitNoteVslVoyBean.getVoyage() + "/" + objDebitNoteBean.getAcctHeadName().trim() + "/" + debitNoteNo + "/";
		System.out.println("Usd PDF" + path);

		String payerId = objDebitNoteBean.getAccountHeadCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {

			PdfWriter writer = null;

			writer = PdfWriter.getInstance(document, new FileOutputStream(path + debitNoteNo + ".pdf"));

			document.open();
			// String path2 = "/home/sathya/raghavan/Feeder/feb 2016/1122016";
			// String path2 = "D//";
			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell(new Paragraph("DEBIT NOTE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getAcctHeadName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getPayerAddress(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Tel No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerTelNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Fax No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Email: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerEmail()), tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Debit Note No :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(debitNoteNo), tableFont));
			nestedAddRight.addCell(new Paragraph("Date :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getDebitNoteDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Reference. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVoyage()), tableFont));

			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.45f, 0.15f, 0.15f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount " + "(" + objDebitNoteBean.getCurrencyCode() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount " + "(" + objDebitNoteBean.getCompanyCurrency() + ")", tableFont));

			PdfPCell cell2;
			PdfPCell cellSubject;
			// narration - subject - start
			Iterator<DebitNoteDetailBean> it = objDebitNoteBean.getDebittables().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				DebitNoteDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String narration = objDebitNoteBean.getNarration();
				std.append("Subject : " + narration + "\n\n\n");
				std.append("Sub Group Code : " + invoiceDtl.getSubGroupCode() + "\n");
				std.append(invoiceDtl.getSubGroupName() + "\n");
				std.append("Account Code:Â­ " + invoiceDtl.getDrdtlAccountHead() + "\n");
				std.append(invoiceDtl.getAccountHeadName() + "\n");
				std.append("Narration:Â­ " + invoiceDtl.getDtlNarration() + "\n");

				countDtl++;
			} // while close
				// narration - subject - end

			cellSubject = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			nestedTblHeader.addCell(cellSubject);

			// cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			// cell2.setFixedHeight(270f);
			// nestedTblHeader.addCell(cell2);

			StringBuffer stamt = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc = objDebitNoteBean.getDebittables().iterator();
			int countDtls = 1;
			while (itsubacc.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc.next();
				if (invoiceDtl1.getTcAmount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getTcAmount());
					stamt.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<DebitNoteDetailBean> it2 = objDebitNoteBean.getDebittables().iterator();
			while (it2.hasNext()) {
				DebitNoteDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getBcAmount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getBcAmount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Exchange Rate : " + objDebitNoteBean.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalTCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalBCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objDebitNoteBean.getTotalBCAmountInWords() + " \n" + objDebitNoteBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");

			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES, PLEASE NOTIFY WITHIN 10 DAYS FROM THE DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(1);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("INDIA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("SRILANKA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {


				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				// nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(),
				// tablenormal));
			}

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nestedForSignature.addCell(cell2);
			} else {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);
				nestedForSignature.addCell(cell2);
			}

			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.setTotalWidth(800);

			document.add(table);

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		String emailAttachment = path + debitNoteNo + ".pdf";

		return emailAttachment;
	}

	public BunkerRateEmployeeBean getUserMail(String userId) {
		BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
		try {
			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId }, new BeanPropertyRowMapper<>(
					BunkerRateEmployeeBean.class));

		} catch (DataAccessException e) {
		}
		return objEmployeeBean;
	}

	public String getPayerMail(String payerId) {
		String sPayerMail = "";
		try {
			sPayerMail = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GETPAYERMAILID, new Object[] { payerId }, String.class);

		} catch (DataAccessException e) {
		}
		return sPayerMail;
	}

	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceDAO;

	public String createPHCInvoice(String phcInvoiceNo, HttpServletRequest request, String path1) {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;
		ServletContext context = request.getServletContext();
		// String path = "/home/sathya/raghavan/Feeder/mail/";
		String path = ConfigurationProps.phcInvoiceFilesPath;
		List<Invoice> searchList = new ArrayList();
		List<PHCInvoiceNewDetailBean> containerSlotMsgList = new ArrayList();
		PHCInvoiceNewBean invoice = objPHCInvoiceDAO.getPHCInvoiceForView(phcInvoiceNo);

		String payer_For_India_Bank_Details = objPHCInvoiceDAO.checkPayerForIndiaBankDetails(phcInvoiceNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		invoice.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		containerSlotMsgList = invoice.getSlotMsgList();
		// containerSlotMsgList = invoicedao.slotmessagedtlList(invoice, list);

		path = path + invoice.getVoyage() + "/" + invoice.getAccountName().trim() + "/" + phcInvoiceNo + "/";
		System.out.println("Usd PDF" + path);

		String mloId = invoice.getCustomerCode();
		String payerId = invoice.getPayerAcctCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {

			PdfWriter writer = null;
			writer = PdfWriter.getInstance(document, new FileOutputStream(path + phcInvoiceNo + "BOTH.pdf"));
			document.open();
			// String path2 = "/home/sathya/raghavan/Feeder/mail/";
			// String path2 = "D//";
			if ("DUBAI".equals(invoice.getLocationName())) {
				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(invoice.getLocationName())) {
				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(invoice.getLocationName())) {
				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(invoice.getLocationName())) {
				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell(new Paragraph("INVOICE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(invoice.getAccountName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress1(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Fax No :" + CommonUtil.returnEmptyForNull(invoice.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(invoice.getPayerTelNo()), tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Inv. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceCode()), tableFont));
			nestedAddRight.addCell(new Paragraph("Inv. Date", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVoyage()), tableFont));

			nestedAddRight.addCell(new Paragraph("Invoice No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("B/L No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getBlNo()), tableFont));
			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.7f, 0.15f, 0.15f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount-" + "(" + invoice.getCompanyCurrency() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount-" + invoice.getCurrencyCode(), tableFont));

			PdfPCell cell2;
			Iterator<PHCInvoiceNewDetailBean> it = invoice.getPhcInvQtyDescList().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String pol = invoiceDtl.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {
						std.append("\n\n");
					} // serial num not empty
					if (!"".equals(pol) && pol != null) {
						std.append("Subject :" + invoiceDtl.getPolISOCode() + " - " + invoiceDtl.getPodISOCode() + "\n");
					}
				} // acc head not empty
				std.append(invoiceDtl.getAccountHeadName() + " ");
				std.append("\n " + invoiceDtl.getDescription());
				countDtl++;
			} // while close

			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			nestedTblHeader.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> its = invoice.getPhcInvQtyDescList().iterator();
			int countDtls = 1;
			while (its.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl1 = its.next();
				if (invoiceDtl1.getBcamount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					String pol = invoiceDtl1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getBcamount());
					stamt.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> it2 = invoice.getPhcInvQtyDescList().iterator();
			while (it2.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTcamount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					String pol = invoiceDtl2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getTcamount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Exchange Rate : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getBcamountWords() + " \n" + invoice.getTcamountWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(2);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(invoice.getLocationName())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(invoice.getLocationName())) {

				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {
				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(), tablenormal));
			}
			cell2 = new PdfPCell(new Paragraph("FOR " + invoice.getCompany() + "\n\n" + invoice.getInvCreatedUser(), tableFont));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nestedForSignature.addCell(cell2);
			if ("DUBAI".equals(invoice.getLocationName())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");

			PdfPTable nestedFooterTbl = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			st2.append(invoice.getCompanyAddress() + "\n");
			st2.append("Tel.: " + invoice.getCompanyPhoneNo() + "FAX: " + invoice.getCompanyFaxNo() + " e-mail: " + invoice.getCompanyEmail() + "\n");

			Anchor anchor = new Anchor("Website: www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));
			anchor.setReference("http://www.marsaocean.com");

			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			table.addCell(nestedFooterTbl);
			table.setTotalWidth(800);

			document.add(table);

			if (!containerSlotMsgList.isEmpty() && containerSlotMsgList.size() != 0) {
				document.newPage();
				document = generatedPHCInvoiceContainerDocument(document, containerSlotMsgList);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		if (invoice.getInvoiceNo() != null && !"".equals(invoice.getInvoiceNo())) {
			// do nothing here..
		}
		/** End */

		String emailAttachment = path + phcInvoiceNo + "BOTH" + ".pdf";

		return emailAttachment;

	}

	public String createPHCInvoice2(String phcInvoiceNo, HttpServletRequest request, String path1) {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;
		ServletContext context = request.getServletContext();
		// String path = "/home/sathya/raghavan/Feeder/mail/";
		String path = ConfigurationProps.phcInvoiceFilesPath;
		List<Invoice> searchList = new ArrayList();
		List<PHCInvoiceNewDetailBean> containerSlotMsgList = new ArrayList();
		PHCInvoiceNewBean invoice = objPHCInvoiceDAO.getPHCInvoiceForView(phcInvoiceNo);

		String payer_For_India_Bank_Details = objPHCInvoiceDAO.checkPayerForIndiaBankDetails(phcInvoiceNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		invoice.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		containerSlotMsgList = invoice.getSlotMsgList();
		// containerSlotMsgList = invoicedao.slotmessagedtlList(invoice, list);

		path = path + invoice.getVoyage() + "/" + invoice.getAccountName().trim() + "/" + phcInvoiceNo + "/";
		System.out.println("Usd PDF" + path);

		String mloId = invoice.getCustomerCode();
		String payerId = invoice.getPayerAcctCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {

			PdfWriter writer = null;
			writer = PdfWriter.getInstance(document, new FileOutputStream(path + phcInvoiceNo + "BOTH.pdf"));
			document.open();
			// String path2 = "/home/sathya/raghavan/Feeder/mail/";
			// String path2 = "D//";
			if ("DUBAI".equals(invoice.getLocationName())) {
				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(invoice.getLocationName())) {
				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(invoice.getLocationName())) {
				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(invoice.getLocationName())) {
				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell(new Paragraph("INVOICE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(invoice.getAccountName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress1(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Fax No :" + CommonUtil.returnEmptyForNull(invoice.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(invoice.getPayerTelNo()), tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Inv. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceCode()), tableFont));
			nestedAddRight.addCell(new Paragraph("Inv. Date", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVoyage()), tableFont));

			nestedAddRight.addCell(new Paragraph("Invoice No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("B/L No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getBlNo()), tableFont));
			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.7f, 0.15f, 0.15f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount-" + "(" + invoice.getCompanyCurrency() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount-" + invoice.getCurrencyCode(), tableFont));

			PdfPCell cell2;
			Iterator<PHCInvoiceNewDetailBean> it = invoice.getPhcInvQtyDescList().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String pol = invoiceDtl.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {
						std.append("\n\n");
					} // serial num not empty
					if (!"".equals(pol) && pol != null) {
						std.append("Subject :" + invoiceDtl.getPolISOCode() + " - " + invoiceDtl.getPodISOCode() + "\n");
					}
				} // acc head not empty
				std.append(invoiceDtl.getAccountHeadName() + " ");
				std.append("\n " + invoiceDtl.getDescription());
				countDtl++;
			} // while close

			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			nestedTblHeader.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> its = invoice.getPhcInvQtyDescList().iterator();
			int countDtls = 1;
			while (its.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl1 = its.next();
				if (invoiceDtl1.getBcamount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					String pol = invoiceDtl1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getBcamount());
					stamt.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> it2 = invoice.getPhcInvQtyDescList().iterator();
			while (it2.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTcamount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					String pol = invoiceDtl2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getTcamount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Exchange Rate : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getBcamountWords() + " \n" + invoice.getTcamountWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(2);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(invoice.getLocationName())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(invoice.getLocationName())) {

				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {
				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(), tablenormal));
			}
			cell2 = new PdfPCell(new Paragraph("FOR " + invoice.getCompany() + "\n\n" + invoice.getInvCreatedUser(), tableFont));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nestedForSignature.addCell(cell2);
			if ("DUBAI".equals(invoice.getLocationName())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");

			PdfPTable nestedFooterTbl = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			st2.append(invoice.getCompanyAddress() + "\n");
			st2.append("Tel.: " + invoice.getCompanyPhoneNo() + "FAX: " + invoice.getCompanyFaxNo() + " e-mail: " + invoice.getCompanyEmail() + "\n");

			Anchor anchor = new Anchor("Website: www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));
			anchor.setReference("http://www.marsaocean.com");

			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			table.addCell(nestedFooterTbl);
			table.setTotalWidth(800);

			document.add(table);

			if (!containerSlotMsgList.isEmpty() && containerSlotMsgList.size() != 0) {
				document.newPage();
				document = generatedPHCInvoiceContainerDocument(document, containerSlotMsgList);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		if (invoice.getInvoiceNo() != null && !"".equals(invoice.getInvoiceNo())) {
			// do nothing here..
		}
		/** End */

		String emailAttachment = path + phcInvoiceNo + "BOTH" + ".pdf";

		return emailAttachment;

	}

	private Document generatedPHCInvoiceContainerDocument(Document document, List<PHCInvoiceNewDetailBean> containerSlotMsgList) throws DocumentException {
		try {
			PdfPCell cell;
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
			Font heading = FontFactory.getFont("Helvetica", 9, Font.BOLD, Color.black);

			float[] widths = { 0.06f, 0.10f, 0.10f, 0.06f, 0.06f, 0.05f, 0.17f, 0.08f, 0.08f, 0.05f, 0.07f, 0.08f };
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable container = new PdfPTable(widths);
			container.setWidthPercentage(95f);
			cell = new PdfPCell(new Paragraph("CONTAINERS DETAILS", heading));
			cell.setColspan(12);

			cell.setHorizontalAlignment(haligment);
			container.addCell(cell);
			container.addCell(new Paragraph("S.NO", heading));
			container.addCell(new Paragraph("Voyage", heading));
			container.addCell(new Paragraph("MLO", heading));
			container.addCell(new Paragraph("POL", heading));
			container.addCell(new Paragraph("POD", heading));
			container.addCell(new Paragraph("TYPE", heading));
			container.addCell(new Paragraph("Container_No", heading));
			container.addCell(new Paragraph("Slot_Size", heading));
			container.addCell(new Paragraph("Weight", heading));
			container.addCell(new Paragraph("IMCO", heading));
			container.addCell(new Paragraph("REFER", heading));
			container.addCell(new Paragraph("Remarks", heading));
			Iterator itc = containerSlotMsgList.iterator();
			int s = 1;
			while (itc.hasNext()) {
				PHCInvoiceNewDetailBean slotMessageDtl = (PHCInvoiceNewDetailBean) itc.next();
				container.addCell(new Paragraph(String.valueOf(s), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getVoyageCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getMloName(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getPolISOCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getPodISOCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getContainerType(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getContainerNumber(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getSlotSize(), tableFont));
				container.addCell(new Paragraph(String.valueOf(slotMessageDtl.getWeight()), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getImcoCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getRefer(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getRemarks(), tableFont));
				s++;
			}
			document.add(container);
		} catch (DataAccessException ae) {
			ae.printStackTrace();
		}

		return document;
	}

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;

	public String generateGIPDF(Email email, HttpServletRequest request, String path, String invoiceNo) {
		Properties pr = System.getProperties();
		ServletContext context = request.getServletContext();
		String sFinalOutputPath = "";
		List contr_slotmsg_list = new ArrayList();

		PrintGeneralInvoiceBean objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);
		if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
			contr_slotmsg_list = objGeneralInvoiceBean.getSlotMsgContainerList();
		} else if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")) {
			contr_slotmsg_list = objGeneralInvoiceBean.getStackUsageContList();
		}
		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		com.lowagie.text.Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {
			// step 2:
			// we create a writer that listens to the document
			// and directs a PDF-stream to a file
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf"));
			// step 3: we open the document
			System.out.println("Gi serv path2=" + path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf");
			sFinalOutputPath = path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf";
			document.open();
			// String path2
			// ="/home/sathya/workspace/FeederTech_New_WS/3042015/feedertech_new/webapp/";
			String path2 = ConfigurationProps.invoiceFilesPath;
			// String path2="/home/sathya/raghavan/Feeder/mail/";
			if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress1()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));

			//
			// Paragraph p = new Paragraph(st.toString(), tableFont);
			// p.setExtraParagraphSpace(0.05f);
			// PdfPCell cell = new PdfPCell(p);

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));

			nested22.addCell(new Paragraph("Pol", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPol()), tableFont));

			nested22.addCell(new Paragraph("Pod", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPod()), tableFont));

			nested22.addCell(new Paragraph("Sailing Date", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));

			nested22.addCell(new Paragraph("BL No", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));

			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			PdfPTable nested3 = new PdfPTable(width2);
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			nested3.addCell(new Paragraph("BC Amount-" + objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" + objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGiDtl();
			Iterator<GeneralInvoiceDetailBean> it = alDetailList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				GeneralInvoiceDetailBean invoice0 = it.next();
				String acchead = invoice0.getAccountHeadName();

				int slno = invoice0.getSlNo();

				if (slno == 1) {
					std.append("Subject:" + objGeneralInvoiceBean.getSubject() + " ");
					std.append("\n");

				} // serial num not empty
				if (slno == 1) {
					std.append("\n");
				}

				std.append("\n" + invoice0.getAccountHeadName() + " ");
				// acchead not empty

				std.append("\n " + invoice0.getNarration() + "\n");

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt.append("\n\n ");
				stamt.append(invoice1.getBcAmount());
				stamt.append("\n ");

			} // while close

			StringBuffer stamtl = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> it2 = alDetailList.iterator();
			while (it2.hasNext()) {
				GeneralInvoiceDetailBean invoice2 = it2.next();

				String acchead = invoice2.getAccountHeadName();
				int slno = invoice2.getSlNo();
				// String pol = invoice2.getPol();
				if (slno == 1) {
					stamtl.append("\n");

				}

				stamtl.append("\n\n");

				stamtl.append(invoice2.getTcAmount());
				stamtl.append("\n");

			} // while close
			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			nested3.addCell(new Paragraph("Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nested4 = new PdfPTable(width3);
			nested4.getDefaultCell().setBorder(0);
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			// StringBuffer st11 = new StringBuffer();

			if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode())) || ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
			}

			if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {


				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {

			}

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nested42.addCell(cell2);
			nested4.addCell(nested41);
			nested4.addCell(nested42);

			table.addCell(nested4);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			/*
			 * st2.append(generalInvoice.getFooteraddr() + "\n");
			 * st2.append("Tel.:" + generalInvoice.getFooterph_no() + " FAX:" +
			 * generalInvoice.getFooterfax_no() + " e-mail :" +
			 * generalInvoice.getFootermail() + "\n");
			 */
			// st2.append("Website:www.simatech.com\n");
			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			// nested5.addCell(anchor);
			table.addCell(nested5);
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		try {
			if (contr_slotmsg_list != null) {
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					document.newPage();
					document = generatedcontainerdoc2(document, contr_slotmsg_list);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * try { String BLgenerated = generalInvoice.getBlgenerated(); String
		 * compcode = generalInvoice.getCompanyCode(); if
		 * ("Y".equals(BLgenerated)) { if ("C0006".equals(compcode)) {
		 * 
		 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
		 * { document.newPage(); document = generatedcontainerdoc2(document,
		 * contr_slotmsg_list); } } }
		 * 
		 * } catch (DocumentException de) { System.err.println(de.getMessage());
		 * }
		 */
		// step 5: we close the document
		document.close();

		return sFinalOutputPath;
	}

	public String generateGIPDF2(Email email, HttpServletRequest request, String path, String invoiceNo) {
		Properties pr = System.getProperties();
		ServletContext context = request.getServletContext();
		String sFinalOutputPath = "";
		List contr_slotmsg_list = new ArrayList();

		PrintGeneralInvoiceBean objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView2(invoiceNo);
		if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
			contr_slotmsg_list = objGeneralInvoiceBean.getSlotMsgContainerList();
		} else if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")) {
			contr_slotmsg_list = objGeneralInvoiceBean.getStackUsageContList();
		}
		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		com.lowagie.text.Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {
			// step 2:
			// we create a writer that listens to the document
			// and directs a PDF-stream to a file
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf"));
			// step 3: we open the document
			System.out.println("Gi serv path2=" + path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf");
			sFinalOutputPath = path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf";
			document.open();
			// String path2
			// ="/home/sathya/workspace/FeederTech_New_WS/3042015/feedertech_new/webapp/";
			String path2 = ConfigurationProps.invoiceFilesPath;
			// String path2="/home/sathya/raghavan/Feeder/mail/";
			if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress1()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));

			//
			// Paragraph p = new Paragraph(st.toString(), tableFont);
			// p.setExtraParagraphSpace(0.05f);
			// PdfPCell cell = new PdfPCell(p);

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));

			nested22.addCell(new Paragraph("Pol", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPol()), tableFont));

			nested22.addCell(new Paragraph("Pod", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPod()), tableFont));

			nested22.addCell(new Paragraph("Sailing Date", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));

			nested22.addCell(new Paragraph("BL No", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));

			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			PdfPTable nested3 = new PdfPTable(width2);
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			nested3.addCell(new Paragraph("BC Amount-" + objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" + objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGiDtl();
			Iterator<GeneralInvoiceDetailBean> it = alDetailList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				GeneralInvoiceDetailBean invoice0 = it.next();
				String acchead = invoice0.getAccountHeadName();

				int slno = invoice0.getSlNo();

				if (slno == 1) {
					std.append("Subject:" + objGeneralInvoiceBean.getSubject() + " ");
					std.append("\n");

				} // serial num not empty
				if (slno == 1) {
					std.append("\n");
				}

				std.append("\n" + invoice0.getAccountHeadName() + " ");
				// acchead not empty

				std.append("\n " + invoice0.getNarration() + "\n");

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt.append("\n\n ");
				stamt.append(invoice1.getBcAmount());
				stamt.append("\n ");

			} // while close

			StringBuffer stamtl = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> it2 = alDetailList.iterator();
			while (it2.hasNext()) {
				GeneralInvoiceDetailBean invoice2 = it2.next();

				String acchead = invoice2.getAccountHeadName();
				int slno = invoice2.getSlNo();
				// String pol = invoice2.getPol();
				if (slno == 1) {
					stamtl.append("\n");

				}

				stamtl.append("\n\n");

				stamtl.append(invoice2.getTcAmount());
				stamtl.append("\n");

			} // while close
			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			nested3.addCell(new Paragraph("Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nested4 = new PdfPTable(width3);
			nested4.getDefaultCell().setBorder(0);
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			// StringBuffer st11 = new StringBuffer();

			if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode())) || ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
			}

			if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {

			}

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nested42.addCell(cell2);
			nested4.addCell(nested41);
			nested4.addCell(nested42);

			table.addCell(nested4);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			/*
			 * st2.append(generalInvoice.getFooteraddr() + "\n");
			 * st2.append("Tel.:" + generalInvoice.getFooterph_no() + " FAX:" +
			 * generalInvoice.getFooterfax_no() + " e-mail :" +
			 * generalInvoice.getFootermail() + "\n");
			 */
			// st2.append("Website:www.simatech.com\n");
			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			// nested5.addCell(anchor);
			table.addCell(nested5);
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		try {
			if (contr_slotmsg_list != null) {
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					document.newPage();
					document = generatedcontainerdoc2(document, contr_slotmsg_list);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * try { String BLgenerated = generalInvoice.getBlgenerated(); String
		 * compcode = generalInvoice.getCompanyCode(); if
		 * ("Y".equals(BLgenerated)) { if ("C0006".equals(compcode)) {
		 * 
		 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
		 * { document.newPage(); document = generatedcontainerdoc2(document,
		 * contr_slotmsg_list); } } }
		 * 
		 * } catch (DocumentException de) { System.err.println(de.getMessage());
		 * }
		 */
		// step 5: we close the document
		document.close();

		return sFinalOutputPath;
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

	@Autowired
	InvoiceService objInvoiceService;

	@Autowired
	InvoiceDAO objInvoiceDAO;

	// create single invoice pdf
	public String createSIInvoice(String invoiceValue, Email email, HttpServletRequest request, String path) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();

		ServletContext context = request.getServletContext();
		try {

			BillOfLadingBean billofLading = new BillOfLadingBean();
			boolean bl_realted_flag = false;

			path = ConfigurationProps.invoiceFilesPath;

			List<Invoice> searchList = new ArrayList();
			List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();
			Invoice invoice = objInvoiceService.printInvoice(invoiceValue, compLoc, "");
			searchList = objInvoiceService.printInvoiceList(invoiceValue, "");
			List<InvoiceServiceTAX> invtaxList = objInvoiceDAO.printInvoicetaxList(invoiceValue);

			bl_realted_flag = objInvoiceDAO.checkbLRelated_payer(invoice.getAgent().trim());

			if (bl_realted_flag) {

				billofLading = objInvoiceDAO.viewBL(invoice, "BL");
			}

			String payer_For_India_Bank_Details = objInvoiceDAO.checkPayerForIndiaBankDetails(invoiceValue);
			System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
			invoice.setPaymentCenter(payer_For_India_Bank_Details);
			List<Invoice> list = new ArrayList<>();

			contr_slotmsg_list = objInvoiceDAO.slotmessagedtlList(invoice, list);

			path = path + "/" + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

			System.out.println("Usd PDF" + path);

			String mloid = invoice.getCustomer();
			String payerid = invoice.getAgent();

			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}

			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			try {

				PdfWriter writer = null;
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTH.pdf"));

				document.open();
				String path2 = ConfigurationProps.invoiceFilesPath;

				if ("DUBAI".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_new.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);

				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else {
					table.addCell("\n");
				}

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("TAX INVOICE \n", font8));
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("TAX INVOICE \n", font8));
				} else {
					table.addCell(new Paragraph("INVOICE \n", font8));
				}

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);
				if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
					nestedadd.addCell(new Paragraph(invoice.getCoBean(), tableFont));
				}
				nestedadd.addCell(new Paragraph(invoice.getAgent(), tableFont));
				nestedadd.addCell(new Paragraph(invoice.getAddress1(), tableFont));
				nestedadd.addCell(new Paragraph(invoice.getAddress2(), tableFont));
				/*
				 * if (!"".equals(invoice.getAddress3()) &&
				 * invoice.getAddress3() != null) { nestedadd.addCell(new
				 * Paragraph(invoice.getAddress3(), tableFont)); }
				 */
				nestedadd.addCell(new Paragraph("Tel No :" + invoice.getOfficeTelephone(), tableFont));
				nestedadd.addCell(new Paragraph("", tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");

				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(2);
				nested22.getDefaultCell().setBorder(0);

				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getInvoiceno(), tableFont));
				nested22.addCell(new Paragraph("Inv. Date", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getInvoiceDate(), tableFont));

				nested22.addCell(new Paragraph("Vessel", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getVessel(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getVoyage(), tableFont));

				nested22.addCell(new Paragraph("Sailing Date", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getSailingdate(), tableFont));

				nested22.addCell(new Paragraph("B/L No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getBlno(), tableFont));

				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getWoNo(), tableFont));

				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");

				PdfPTable nested3 = null;
				PdfPCell cell2;
				int ks = 0;

				float[] width2 = { 0.7f, 0.15f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-US$", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

				Iterator it = searchList.iterator();
				StringBuffer std = new StringBuffer();
				while (it.hasNext()) {
					Invoice invoice0 = (Invoice) it.next();
					String acchead = invoice0.getAccountHead();

					int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						if (slno != 1) {

							std.append("\n\n");

						} // serial num not empty
						std.append(invoice0.getAccountHead() + " ");

					} // acchead not empty

					if (!"".equals(pol) && pol != null) {
						std.append(invoice0.getPol() + " - " + invoice0.getPod());

					}
					std.append("\n " + invoice0.getVoyageIdwithhdr());

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = searchList.iterator();
				while (its.hasNext()) {
					Invoice invoice1 = (Invoice) its.next();

					String acchead = invoice1.getAccountHead();
					int slno = invoice1.getSlNo();
					String pol = invoice1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");

						}
					} // acchead not empty
					stamt.append(invoice1.getAmountusd());
					stamt.append("\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = searchList.iterator();
				while (it2.hasNext()) {
					Invoice invoice2 = (Invoice) it2.next();

					String acchead = invoice2.getAccountHead();
					int slno = invoice2.getSlNo();
					String pol = invoice2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");

						}
					} // acchead not empty
					stamtl.append(invoice2.getAmountaed());
					stamtl.append("\n");

				} // while close
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();
					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					} // while close

					StringBuffer stamt2 = new StringBuffer();
					Iterator it23 = invtaxList.iterator();
					while (it23.hasNext()) {
						InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

						stamt2.append(invoice2.getStrinvTaxLocal());
						stamt2.append("\n");

					} // while close
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);
					cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {

					nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
					nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}
				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(invoice.getUsdwords() + " \n",

				tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				table.addCell(new Paragraph("Bank Details :", fontk));
				table.addCell("\n");
				float[] width3 = { 0.5f, 0.5f };
				PdfPTable nested4 = new PdfPTable(width3);
				nested4.getDefaultCell().setBorder(0);
				PdfPTable nested41 = new PdfPTable(1);
				PdfPTable nested42 = new PdfPTable(1);
				nested42.getDefaultCell().setBorder(0);
				StringBuffer st1 = new StringBuffer();

				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {

				} else if ("C0007".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {

				} /*
				 */
				else if ("MUMBAI".equals(invoice.getLocationName())) {


				} else if ("AMERICA".equals(invoice.getLocationName())) {


				} else {


				}
				if (!"C0001".equalsIgnoreCase(payer_For_India_Bank_Details) || !"DUBAI".equals(invoice.getLocationName())) {
					nested41.addCell(new Paragraph(st1.toString(), tablenormal));
				}
				cell2 = new PdfPCell(new Paragraph("     FOR	" + invoice.getCompanyName() + "\n\n" + invoice.getInvCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);

				nested4.addCell(nested41);

				nested4.addCell(nested42);

				table.addCell(nested4);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				PdfPTable nested5 = new PdfPTable(1);
				StringBuffer st2 = new StringBuffer();
				st2.append(invoice.getFooteraddr() + "\n");
				st2.append("Tel.:" + invoice.getFooterphno() + " FAX:" + invoice.getFooterfaxno() + " e-mail :" + invoice.getFootermail() + "\n");

				Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

				anchor.setReference("http://www.marsaocean.com");

				// st2.append(anchor);
				PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
				cell3.setHorizontalAlignment(haligment);
				cell3.setBorder(0);
				nested5.addCell(cell3);
				cell3 = new PdfPCell(new Paragraph(anchor));
				cell3.setHorizontalAlignment(haligment);
				cell3.setBorder(0);
				nested5.addCell(cell3);
				table.addCell(nested5);
				table.setTotalWidth(800);

				document.add(table);

				document.newPage();

				if (bl_realted_flag) {

					document = generatebldoc2(document, billofLading, invoice, path2, payer_For_India_Bank_Details);

					document = generatetermsString(document, tableFont);
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					document.newPage();
					document = generatedcontainerdoc2(document, contr_slotmsg_list);
				}

			} catch (DocumentException de) {
				System.err.println(de.getMessage());
				de.printStackTrace();
			} catch (IOException ioe) {
				System.err.println(ioe.getMessage());
			}

			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		String emailAttachment = path + invoiceValue + "BOTH" + ".pdf";

		return emailAttachment;

	}

	// create single invoice pdf
	public String createSIInvoice2(String invoiceValue, Email email, HttpServletRequest request, String path) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();

		ServletContext context = request.getServletContext();
		try {

			BillOfLadingBean billofLading = new BillOfLadingBean();
			boolean bl_realted_flag = false;

			path = ConfigurationProps.invoiceFilesPath;

			List<Invoice> searchList = new ArrayList();
			List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();
			Invoice invoice = objInvoiceService.printInvoice2(invoiceValue, compLoc);
			searchList = objInvoiceService.printInvoiceList(invoiceValue, "");
			List<InvoiceServiceTAX> invtaxList = objInvoiceDAO.printInvoicetaxList(invoiceValue);

			bl_realted_flag = objInvoiceDAO.checkbLRelated_payer(invoice.getAgent().trim());

			if (bl_realted_flag) {

				billofLading = objInvoiceDAO.viewBL(invoice, "BL");
			}

			String payer_For_India_Bank_Details = objInvoiceDAO.checkPayerForIndiaBankDetails(invoiceValue);
			System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
			invoice.setPaymentCenter(payer_For_India_Bank_Details);
			List<Invoice> list = new ArrayList<>();

			contr_slotmsg_list = objInvoiceDAO.slotmessagedtlList(invoice, list);

			path = path + "/" + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

			System.out.println("Usd PDF" + path);

			String mloid = invoice.getCustomer();
			String payerid = invoice.getAgent();

			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}

			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			try {

				PdfWriter writer = null;
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTH.pdf"));

				document.open();
				String path2 = ConfigurationProps.invoiceFilesPath;

				if ("DUBAI".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_new.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoice.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);

				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("GST regn NO :  \n", font1));
				} else {
					table.addCell("\n");
				}

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("TAX INVOICE \n", font8));
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					table.addCell(new Paragraph("TAX INVOICE \n", font8));
				} else {
					table.addCell(new Paragraph("INVOICE \n", font8));
				}

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);
				if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
					nestedadd.addCell(new Paragraph(invoice.getCoBean(), tableFont));
				}
				nestedadd.addCell(new Paragraph(invoice.getAgent(), tableFont));
				nestedadd.addCell(new Paragraph(invoice.getAddress1(), tableFont));
				nestedadd.addCell(new Paragraph(invoice.getAddress2(), tableFont));
				/*
				 * if (!"".equals(invoice.getAddress3()) &&
				 * invoice.getAddress3() != null) { nestedadd.addCell(new
				 * Paragraph(invoice.getAddress3(), tableFont)); }
				 */
				nestedadd.addCell(new Paragraph("Tel No :" + invoice.getOfficeTelephone(), tableFont));
				nestedadd.addCell(new Paragraph("", tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");

				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(2);
				nested22.getDefaultCell().setBorder(0);

				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getInvoiceno(), tableFont));
				nested22.addCell(new Paragraph("Inv. Date", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getInvoiceDate(), tableFont));

				nested22.addCell(new Paragraph("Vessel", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getVessel(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getVoyage(), tableFont));

				nested22.addCell(new Paragraph("Sailing Date", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getSailingdate(), tableFont));

				nested22.addCell(new Paragraph("B/L No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getBlno(), tableFont));

				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getWoNo(), tableFont));

				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");

				PdfPTable nested3 = null;
				PdfPCell cell2;
				int ks = 0;

				float[] width2 = { 0.7f, 0.15f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-US$", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

				Iterator it = searchList.iterator();
				StringBuffer std = new StringBuffer();
				while (it.hasNext()) {
					Invoice invoice0 = (Invoice) it.next();
					String acchead = invoice0.getAccountHead();

					int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						if (slno != 1) {

							std.append("\n\n");

						} // serial num not empty
						std.append(invoice0.getAccountHead() + " ");

					} // acchead not empty

					if (!"".equals(pol) && pol != null) {
						std.append(invoice0.getPol() + " - " + invoice0.getPod());

					}
					std.append("\n " + invoice0.getVoyageIdwithhdr());

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = searchList.iterator();
				while (its.hasNext()) {
					Invoice invoice1 = (Invoice) its.next();

					String acchead = invoice1.getAccountHead();
					int slno = invoice1.getSlNo();
					String pol = invoice1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");

						}
					} // acchead not empty
					stamt.append(invoice1.getAmountusd());
					stamt.append("\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = searchList.iterator();
				while (it2.hasNext()) {
					Invoice invoice2 = (Invoice) it2.next();

					String acchead = invoice2.getAccountHead();
					int slno = invoice2.getSlNo();
					String pol = invoice2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");

						}
					} // acchead not empty
					stamtl.append(invoice2.getAmountaed());
					stamtl.append("\n");

				} // while close
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();
					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					} // while close

					StringBuffer stamt2 = new StringBuffer();
					Iterator it23 = invtaxList.iterator();
					while (it23.hasNext()) {
						InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

						stamt2.append(invoice2.getStrinvTaxLocal());
						stamt2.append("\n");

					} // while close
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);
					cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {

					nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
					nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}
				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(invoice.getUsdwords() + " \n",

				tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				table.addCell(new Paragraph("Bank Details :", fontk));
				table.addCell("\n");
				float[] width3 = { 0.5f, 0.5f };
				PdfPTable nested4 = new PdfPTable(width3);
				nested4.getDefaultCell().setBorder(0);
				PdfPTable nested41 = new PdfPTable(1);
				PdfPTable nested42 = new PdfPTable(1);
				nested42.getDefaultCell().setBorder(0);
				StringBuffer st1 = new StringBuffer();

				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {

				} else if ("C0007".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {


				} /*
				 */
				else if ("C0003".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}
				else if ("MUMBAI".equals(invoice.getLocationName())) {


				} else if ("AMERICA".equals(invoice.getLocationName())) {


				} else {


				}
				if (!"C0001".equalsIgnoreCase(payer_For_India_Bank_Details) || !"DUBAI".equals(invoice.getLocationName())) {
					nested41.addCell(new Paragraph(st1.toString(), tablenormal));
				}
				cell2 = new PdfPCell(new Paragraph("     FOR	" + invoice.getCompanyName() + "\n\n" + invoice.getInvCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);

				nested4.addCell(nested41);

				nested4.addCell(nested42);

				table.addCell(nested4);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				PdfPTable nested5 = new PdfPTable(1);
				StringBuffer st2 = new StringBuffer();
				st2.append(invoice.getFooteraddr() + "\n");
				st2.append("Tel.:" + invoice.getFooterphno() + " FAX:" + invoice.getFooterfaxno() + " e-mail :" + invoice.getFootermail() + "\n");

				Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

				anchor.setReference("http://www.marsaocean.com");

				// st2.append(anchor);
				PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
				cell3.setHorizontalAlignment(haligment);
				cell3.setBorder(0);
				nested5.addCell(cell3);
				cell3 = new PdfPCell(new Paragraph(anchor));
				cell3.setHorizontalAlignment(haligment);
				cell3.setBorder(0);
				nested5.addCell(cell3);
				table.addCell(nested5);
				table.setTotalWidth(800);

				document.add(table);

				document.newPage();

				if (bl_realted_flag) {

					document = generatebldoc2(document, billofLading, invoice, path2, payer_For_India_Bank_Details);

					document = generatetermsString(document, tableFont);
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					document.newPage();
					document = generatedcontainerdoc2(document, contr_slotmsg_list);
				}

			} catch (DocumentException de) {
				System.err.println(de.getMessage());
				de.printStackTrace();
			} catch (IOException ioe) {
				System.err.println(ioe.getMessage());
			}

			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		String emailAttachment = path + invoiceValue + "BOTH" + ".pdf";

		return emailAttachment;

	}

	private Document generatedcontainerdoc2(Document document, List contr_slotmsg_list) throws DocumentException {
		PdfPCell cell;
		int valigment = Element.ALIGN_MIDDLE;
		int haligment = Element.ALIGN_CENTER;
		Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
		Font heading = FontFactory.getFont("Helvetica", 9, Font.BOLD, Color.black);

		float[] widths = { 0.06f, 0.10f, 0.10f, 0.06f, 0.06f, 0.05f, 0.17f, 0.08f, 0.08f, 0.05f, 0.07f, 0.08f };
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		PdfPTable container = new PdfPTable(widths);
		container.setWidthPercentage(95f);
		cell = new PdfPCell(new Paragraph("CONTAINERS DETAILS", heading));
		cell.setColspan(12);

		cell.setHorizontalAlignment(haligment);
		container.addCell(cell);
		container.addCell(new Paragraph("S.NO", heading));
		container.addCell(new Paragraph("Voyage", heading));
		container.addCell(new Paragraph("Customer", heading));
		container.addCell(new Paragraph("POL", heading));
		container.addCell(new Paragraph("POD", heading));
		container.addCell(new Paragraph("TYPE", heading));
		container.addCell(new Paragraph("Container No", heading));
		container.addCell(new Paragraph("Size", heading));
		container.addCell(new Paragraph("Weight", heading));
		container.addCell(new Paragraph("IMCO", heading));
		container.addCell(new Paragraph("REFER", heading));
		container.addCell(new Paragraph("Remarks", heading));
		Iterator itc = contr_slotmsg_list.iterator();
		int s = 1;
		while (itc.hasNext()) {
			SlotMessageDtlBean slotMessageDtl = (SlotMessageDtlBean) itc.next();
			container.addCell(new Paragraph(String.valueOf(s), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getVoyage(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getMloname(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPol(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPod(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContainerType(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContainerNO(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getSlotsize(), tableFont));
			container.addCell(new Paragraph(String.valueOf(slotMessageDtl.getWeight()), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getImco(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getRefer(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getRemarks(), tableFont));
			s++;
		}
		document.add(container);
		return document;
	}

	private Document generatetermsString(Document document, Font tableFont) {

		StringBuffer simpleHtmlCode = new StringBuffer("<html>");
		try {
			document.newPage();

			simpleHtmlCode.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
			simpleHtmlCode
					.append("<font style='font-family:arial;font-size: 5px;font-weight: regular;font-style: normal;text-align: justify;line-height: 5;	letter-spacing:normal;'><table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center height='100%'><tr><TD align='left'><TABLE cellpadding='4' cellspacing='0' ><tr><td class='blterms' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
							+ " 1.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	DEFINITIONS: Carrier means the party on whose behalf the Bill of Lading has been signed.<br>"
							+ "“Goods means the cargo accepted form the Shipper and includes any Container not supplied by or on behalf of the Carrier.<br><br>"
							+ "“Merchant” includes the Shipper, Holder, Consignee, the receiver of the Goods, any person owning or entitled to the possession of the Goods or this Bill of Lading and anyone acting on behalf on any such persons.<br>"
							+ "“Holder means any person for the time being in possession of this Bill of Lading to whom the property in the Goods has passed on by reason of the consignment of the Goods or the endorsement of this Bill or otherwise.<br>"
							+ "References to the internal law of a State shall be deemed to exclude all principles of private international law applied by such state.<br><br>"
							+ "2&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; CARRIER’S TARIFF The terms of the Carrier’s applicable Tariff are incorporated herein. Copies of the relevant provisions of the applicable Tariff are obtainable from the Carrier upon request in the case of inconsistency between the Bill of Lading and the applicable Tariff the Bill of Lading shall prevail.<br><br>"
							+ "3.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	WARRANTY, the Merchant warrants that in agreeing to the terms hereof he is or has the authority of the person owing or entitled to the possession of the goods and the Bill of Lading.<br>"
							+ "4.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	SUB-CONTRACTING (i) The Carrier shall be entitled to sub-contract on any terms and the whole or part of the person owning or entitled to the possession of the Goods and the Bill of Lading<br>"
							+ "(ii) The Merchant undertakes that no claim or allegation shall be made against any servant, agent or sub-contractor, including, without limiting he generality of the foregoing terminal and depot operators, of the Carrier which imposes or attempts to impose upon any of them or any vessel owned by any of hem any liability whatsoever in connection with the Goods, and, if any such claim or allegation should nevertheless be made, to indemnity the Carrier against all consequences thereof. Without prejudice to the foregoing, every such servant, agent and sub-contractor, including without limiting the generality of the foregoing terminal and depot operators, shall have the benefit of all provisions herein benefiting the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier, to the extent of those provisions, does so not only on its own behalf, but also as agent and trustee for such servants, agents and Sub-contractors, including, without limiting the generality of the foregoing terminal and depot operators.<br>"
							+ "<br>(iii) The expression ‘sub-contractor’ in this clause shall include direct and indirect sub-contractors and their respective servants and agents.<br>"
							+ "5.	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;CARRIER’S RESPONSIBILITY, (i) The Carrier shall be liable for loss of or damage to the Goods occurring between the time when he receives the Goods for transportation and the time of delivery.<br>"
							+ "(ii) The Carrier shall, however, be relieved of liability for any loss or damages if such   loss or damage   arose or resulted from:<br>"
							+ "(a)&nbsp;	&nbsp;&nbsp;The wrongful act or neglect of the Merchant.<br><br>(b)&nbsp;&nbsp;&nbsp;	Compliance with the instructions of the person entitled to give them:<br>"
							+ "(c)&nbsp;&nbsp;&nbsp;	The lack of or insufficient of or defective conditions of packing in the case of Goods which, by their nature, are liable to wastage or to be damaged when not packed or when not properly packed.<br>"
							+ "(d)&nbsp;&nbsp;&nbsp;	Handling loading, stowage or unloading of the Goods by or on behalf of the Merchant.<br>"
							+ "(e)&nbsp;&nbsp;&nbsp;	Inherent vice of the goods:<br><br>	(f)&nbsp;&nbsp;&nbsp;	Insufficiency or inadequacy of marks or numbers on the Goods, covering or containers;<br>"
							+ "(g)&nbsp;&nbsp;&nbsp;	Strikes or lock-outs or stoppage or restraints of labour from whatever cause whether partial or general’<br>"
							+ "(h)&nbsp;&nbsp;&nbsp;	Any cause or event which the Carrier could not avoid and the consequence whereof he could not prevent by the exercise of reasonable diligence.<br>"
							+ "(iii) Where under sub-clause (ii) the Carrier is not under any liability in respect of some of the factors causing the loss or damage he shall only be liable to the extent that those factors for which he is liable under this Clause have <br>contributed to the loss or damage.<br><br>"
							+ "(iv) The burden  of proving that the loss or damage was due to one or more  of the causes, or events specified in (a) (b) and (h) of sub-clause (ii) shall rest upon the  Carrier.<br><br>"
							+ "When the Carrier establishes that in the circumstances of the case, the loss or damage could be attributed to one or more of the causes, or events, specified in (c) to (g) of sub-clause (ii), it shall be presumed that it was so caused. The Merchant shall, however be entitled to prove that the loss or damage was not in fact, caused either wholly or partly by one or more of the causes or events.<br><br>"
							+ "6.	&nbsp;&nbsp;&nbsp;THE AMOUNT OF COMPENSATION, (i) When the carrier is liable for compensation in respect of loss or damage of the Goods such compensation shall be calculated by reference to the invoice value of the goods plus freight charges and insurance if paid.<br><br>"
							+ "(ii) If there is no invoice value of the Goods, such compensation shall be calculated by reference to the value of such Goods at the place and time they are delivered to the Merchant in accordance with the contract or should have been delivered. The value of the Goods shall be fixed according to the commodity exchange price of, if there be no such price according to the current market price or if there be no commodity exchange price or current market place, by reference to the normal value of goods of the same kind and quality.<br><br>"
							+ "(iii) Compensation shall not, however, exceed US$2 per kilo or gross weight of the goods lost or damaged.<br><br>"
							+ "(iv) Higher compensation may be claimed only when with the consent of the Carrier the value of the Goods declared by the shipper which exceeds the limits laid down in this clause has been stated in this Bill of Lading. In that case the amount of the declared value shall be substituted for that limit. Any partial loss or damage shall be adjusted pro rata on the basis of such declared value.<br><br>"
							+ "7.	&nbsp;&nbsp;&nbsp;SPECIAL PROVISIONS (1) Notwithstanding anything provided for in Clauses 5 and 6 of this Bill of Lading and subject to Clauses 18 and 19, if it can be proved where the loss of damage occurred, the Carrier and the Merchant shall, as to the liability of the Carrier, be entitled to require such liability to be determined<br>"
							+ "(a)	by the provisions contained in any international convention or national law, <br><br>"
							+ "(b) cannot be departed from by private contract to the detriment of the Merchant (claimant), and <br><br>"
							+ "	(c) would have applied if the Merchant had made a separate and direct contract with the Carrier in respect of the particular  stage of transport where the loss or damage occurred and received as evidence thereof any particular document which must be issued if such international convention or national law shall apply.<br>"
							+ "Provided that an international convention or national  law may be invoked as aforesaid only if it would have been applicable, if the contract referred to in (b) above were governed.<br><br>"
							+ "	(2)	Where the loss or damage occurred between the time that the Goods were received by the Carrier for transportation and the time that the Goods were loaded at the port of loading, by the  national law of the State of the place or receipt, or <br><br>"
							+ "	(3) where the loss or damage occurred during damage by sea, by the  national law of the final port of discharge, or <br><br>"
							+ "(4)	Where the loss or damage occurred between the time that the Goods were discharged at the final port of discharge and the time that the Goods were delivered to the Merchant by the  national law of the State of the place of delivery or<br><br>"
							+ " 	"
							+ "	(i)by the Hague Rules contained in the international Convention at Brussels for the Unification of Certain Rules Relating to Bill of Lading dated 25th August, 1924 as amended by the Brussels Protocol of 23rd February 1968, if the loss or damage is proved to have occurred at sea or on inland waterways, for the purposes of this sub-clause the limitation of liability under the Hague Rules shall be deemed to be £100 sterling, lawful money of the United Kingdom per package or until and references in the Hague Rules to carriage by sea shall be deemed to include references to carriage by inland waterways and the Hague Rules shall be construed accordingly, or<br>"
							+ "(ii) by standard Japanese Railway Transportation Clauses if the loss or damage is proved to have occurred during carriage by road in Japan, or<br><br>"
							+ "	(iii) by Japanese Railway Transportation Business  law and Ministerial Ordinance for Railway Transportation  if the loss or damage is proved to have occurred during carriage by rail in Japan.<br><br>"
							+ "	(5) If the whole of the carriage undertaken by the Carrier is limited to carriage from a Container Yard CY or Container Freight Station (CFS) in or immediately adjacent to sea terminal at the port of loading to a  Container Yard or CFS in or immediately adjacent to the sea terminal at the port of discharge, the liability of the Carrier shall be determined by the national law which shall be applicable to the carriage by sea under paragraph (a) above or ailing which by the Hague Rules referred to in (1) (b) (i) above irrespective of whether the loss or damage is proved to have occurred during the period of carriage at sea or port or subsequent thereto.<br> "
							+ "(8)&nbsp; GENERAL (i) The Carrier does not undertake that the Goods shall arrive at the port of discharge or place of delivery at any particular time or to meet any particular market or  so and save as provided in Clause 8(ii) the  Carrier shall in no circumstances be liable for any direct, indirect or consequential loss or damage caused by delay and shall in no cases exceed the freight for the transport covered by the Bill of Lading.<br>"
							+ "(ii) Save as otherwise provided herein, the Carrier shall in no circumstances be liable for direct or indirect or consequential loss or damage arising from any other cause whatsoever.<br>"
							+ "(iii) The terms of this Bill of Lading shall govern the responsibility of the Carrier in connection with or arising out of the supply of a Container to the Merchant whether before or after the Goods are received by the Carrier for transportation or delivered to the Merchant.<br><br>"
							+ "(9) &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;NOTICE OF LOSS, TIME BAR (i) Unless notice of loss or damage to the Goods and the general nature of it be given in writing to the Carrier at the place of delivery before or at the time of removal of the Goods into the custody of the person entitled to delivery thereof under this Bill of Lading, or if the loss or damage be not apparent within seven consecutive days thereafter, such removal shall be prima facie evidence of the delivery by the Carrier of the Goods as described in this Bills of Lading.<br>"
							+ "(ii) Subject to paragraph (iii) below the Carrier shall be discharged of all liability under this Bill of Lading unless suit is brought and written Notice thereof given to the Carrier within nine months after the delivery if the goods have been received for transportation or the date when the goods should have been delivered<br>"
							+ "(iii) Notwithstanding paragraph (ii) above, if the whole of the carriage undertaken by the Carrier is limited to the carriage from a CY or CFS in or immediately adjacent to the sea terminal at the port of loading to a CY or CFS in or adjacent to the sea terminal at the port of discharge, the Carrier shall be discharged from all liability whatsoever in respect of the Goods, unless suit is brought within one year  after  delivery of the goods or of the date when they should have been delivered.<br><br>"
							+ "10. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DEFENCES AND LIMITS FOR THE CARRIER, (i) The defences and limits of liability provided for in this  Bill of Lading shall apply in any action against the Carrier for loss of damage to the Goods whether the action can be founded in  contract or in tort.<br>(ii) The Carrier shall be entitled to the benefit of the limitation of liability provided for in Clause 6, sub-clause (iii) if it is proved that the loss or damage resulted  from an act or omission of the Carrier done with intent to cause damage or recklessly and  with knowledge that damage would probably result. "
							+ "<br> 11. SHIPPER-PACKED CONTAINERS, If a container  has not been filled, packed, stuffed, stowed or loaded by the Carrier, the Carrier shall not be liable for loss or damage to the content  and the Merchant shall indemnify the Carrier against any loss, damage, liability or expense incurred by the carrier, if such loss, damage, liability or expense has been cause by.:<br> "
							+ "a)  the manner in which the container has been filled, packed, stuffed, stowed or loaded; or<br>"
							+ "b) The unsuitability of the contents for carriage in Containers: or<br> c) The unsuitability  or defective condition of the Container arising without any want of due diligence on the part of the Carrier to make the Container reasonably fit for the purpose for which it is required; or<br>d) The unsuitability or defective condition of the container which would have been apparent upon reasonable inspection by the merchant at or prior to the time when the Container was filled, packed, stuffed, stowed or loaded.<br> "
							+ "e) The provisions contained in this Clause also apply with respect to trailers, transportable tanks, flats and pallets which have not been filled, packed, stuffed, stowed or loaded by the Carrier.<br> "
							+ "f) the Carrier does not accept liability for damage due to the unsuitability or defective condition of reefer equipment or trailers supplied by the Merchant.<br>"
							+ "</td><td class='blterms'>12. INSPECTION OF GOODS The carrier shall be entitled but under no obligation, to open any Container at any time and to inspect the contents. If it thereupon appears that the contents or any part thereof cannot safely or properly be carried or carried further at all or without incurring any additional expense or taking any measure in relation to the Container or its contents or any part thereof, the Container may abandon the transportation thereof and/or take any measures and/or incur any reasonable additional expense to carry or to continue the carriage or to store the same ashore or afloat under cover or in the open at any place, which storage shall be deemed to constitute due delivery under this Bill of Lading. The Merchant shall  indemnify the Carrier against any reasonable additional expense so incurred.<br>"
							+ "13. DESCRIPTION OF GOODS, (i) This Bill of lading shall be prima facie evidence of the receipt by the Carrier in apparent good order and condition except as otherwise noted of the total number of Containers or other packages or units enumerated overleaf. Proof to the contrary shall not be admissible when this Bill of Lading has been transferred to a third party acting in good faith.<br> "
							+ "(ii) No representation is made by the Carrier as to the weight, contents, measures, quantity, quality, description, condition, marks numbers or value of the Goods and the Carrier shall be under no responsibility whatsoever in respect of such description or particulars.<br> "
							+ "14.SHIPPER’S RESPONSIBILITY (i) The Shipper warrants to the Carrier that the particulars relating to the Goods as set overleaf have been checked by the Shippers on receipt of this Bill of Lading and that such particulars and any other particulars furnished by or on behalf of the Shippers are correct.<br>"
							+ "(ii) The Shippers shall indemnify the Carrier against all loss, damage expenses arising or resulting from inaccuracies in or inadequacy of such particulars. The right of the Carrier to such indemnity shall in no way limit his responsibility and liability under this Bill of Lading to any person other than the Shipper.<br>"
							+ "15. FREIGHT AND CHARGES, (i) Freight and charges shall be deemed fully earned receipt of the Goods by the Carrier and shall be paid and non-refundable in any event.<br>"
							+ "(ii) The Merchant’s attention is drawn to the stipulations concerning currency in which the freight and charges are to be paid rate of exchange, devaluation and other contingencies relative to freight and charges in the applicable Tariff.<br>"
							+ "(iii) The freight has been calculated on the basis of particulars furnished by or on behalf of the Shippers. The Carrier may at any time open any container or other package or unit in order to reweigh, re-measure or revalue the contents, and if the particulars furnished by or behalf of the Shippers are incorrect, it is agreed that a sum equal to either by or on behalf of the Shipper are incorrect, it is agreed that a sum equal to either five times the difference between the correct freight and the freight charged or to double the correct freight less the freight charged, whichever sum is the smaller, shall be payable as liquidated damages to the Carrier.<br>"
							+ "(iv) Full freight hereunder shall be due and payable at the place where this Bill of Lading is issued, by the Shipper in cash without deduction on receipt of the Goods or part thereof by the Carrier for Shipment even if stated in this Bill of Lading to be payable elsewhere and shall be deemed to have been fully earned upon such receipt of such goods. All charges due there under together with freight (if not paid at the port of loading as aforesaid) shall be due from and payable on demand by the Shipper, and severally liable to the Carrier therefore) at such port or place as the Carrier may require, vessel or cargo lost or not lost from any cause whatsoever.<br>"
							+ "16.LIEN, The Carrier shall have a lien on the Goods and any documents relating thereto for any amount  payable to the Carrier under this Contract and for general average contributions to whomsoever due and for the costs of recovering the same and also for all previously unsatisfied debts whatsoever due to the carrier by the Merchant, and for that purpose shall have the right to enforce such lien in any manner, including  selling the Goods by public auction or private treaty without notice to the Merchant.<br>"
							+ "17. OPTIONAL STOWAGE (i) The goods may be stowed by Carrier in Containers or similar article or transport used to consolidate goods.<br>"
							+ "(ii) Goods stowed in Containers other than flats or pallets whether by the Carrier or the Merchant may be carried on or under deck without notice to the merchant Such Goods (other than livestock) whether carried on deck or under deck shall participate in general average and shall be deemed to be within the definition of goods for the purpose of Hague Rules.<br>"
							+ "18.DECK CARGO Goods (not being Goods stowed in Containers other than flats or pallets) which are stated herein to be carried on deck are carried without responsibility on the part of the Carrier for loss or damage of whatsoever nature arising during carriage by sea whether caused by unseaworthiness  or negligence or any other cause whatsoever.<br>"
							+ "19. LIVESTOCK, Livestock are carried at the sole risk of the Merchant. The Carrier shall be under no liability whatsoever for any injury illness, delay or destruction howsoever arising even though caused or unfitness of any vessel, craft, conveyance, container or other place existing at any tine in the event of the Master, in his sole discretion, considering that any livestock is likely to be injurious to the health of any other livestock or of any person on board or to cause the vessel to be delayed or impeded in the prosecution of the voyage, such livestock may be destroyed and thrown overboard without any liability attaching to the Carrier. The Merchant shall indemnify the Carrier against the cost of vetenary services on the voyage and of providing forage for any period during which the carriage delayed for any reason whatsoever, and of complying with the regulations of any authority if any country whatsoever with regard to such livestock. "
							+ "<br>20. METHODS AND ROUTES OF TRANSPORTATION (i) The Carrier may at any time and without notice to the Merchant.<br>"
							+ "(a) use any means of transport or storage whatsoever. <br>"
							+ "(b) transfer the Goods from one conveyance to another including transshipping or carrying the same as another vessel than the vessel named overleaf or on any other means of transport whatsoever.<br>"
							+ "(c) proceed by any route to his discretion/whether or not the nearest or most direct or customary or advertised route) and proceed to or stay at any place or port whatsoever once or more often and in any order.<br>"
							+ "(d) load and unload the Goods at any place or port (whether or not any such port is named overleaf as the Port of Discharge and store the Goods at any such place or port.<br>"
							+ "(e) comply with any orders or recommendations given by any government or any person or body acting or purporting to act as or on behalf or such government or authority or having the terms of the insurance on the conveyance employed by the Carrier the right to give orders or directions.<br>"
							+ "(ii) The liberties set out in sub clause (i) may be invoked by the Carrier for any purpose whatsoever including undergoing repairs, towing or being towed, adjusting instruments, dry-docking, and assisting vessels in all situations and anything done in accordance with clause  (i) or any delay arising there from shall be deemed to be within the contractual carriage and shall not be a deviation.<br>"
							+ "21.MATTERS AFFECTING PERFORMACE if at any time the performance if the contract evidenced by this Bill of Lading is likely to be affected by any hindrance, risk, delay difficulty or disadvantage or whatsoever kind which cannot be avoided by the exercise of reasonable endeavors the Carrier (whether or not the transport is commenced) may without notice to the Merchant treat the performance of this contract as terminated and place the goods or any part to them at the Merchant’s disposal at any place or port which the Carrier may deem safe and convenient, whereupon the responsibility of the Carrier in respect to such Goods shall cease. The carrier shall nevertheless  be entitled to full freight and charges on Goods received for transportation and the /merchant shall pay any additional costs of the carriage to and delivery and the storage at such place or  port. Notwithstanding the above, the Carrier reserves the right to reship the Goods without the Merchant’s consent and without this act constituting an act of conversion and the merchant shall indemnify and  hold the Carrier harmless for all liabilities and expenses incurred.<br>"
							+ "22. DANGEROUS GOODS (i) The Merchant shall comply with all internationally recognised requirements and all rules which apply according to national law or by reason of international Convention, relating to the carriage of goods of a dangerous nature. The Merchant undertakes not to tender for transportation any Goods which are of a dangerous, inflammable, radio-active, or damaging nature without  giving prior written notice of  exact nature of the danger to the Carrier, indicating to the Carrier, if need be, the precautions to be taken and marking the Goods and the Container or other covering on the outside as required by any laws or regulations which may be applicable during the carriage.<br>"
							+ "(ii) If the requirements of sub-clause (i) are not complied with the Merchant shall indemnify the Carrier against all loss, damage or expense arising out of the Goods being tendered for transportation or handled or carried by the carrier.<br> "
							+ "(iii) goods which are or at any time become dangerous, inflammable, radio-active or damaging may, at any time or place, be unloaded, destroyed or rendered harmless without compensation and [if the Merchant has not given no liability to make any general average contribution in respect of such Goods phrase not clear].<br>"
							+ "23.REFRIGERATED CARGO, (1) The Merchant undertakes not to tender for transportation any goods which require refrigeration without  giving prior written notice of their nature and particular temperature range to be maintained and in the  case of a refrigerated  Container packed by or on behalf of the Merchant further undertakes that the Goods have been properly stowed in the container and that the thermostatic controls have been adequately set by him before receipt of the Goods by the Carrier, if the above requirements are not compiled with the Carrier shall not be liable for any loss or damage to the goods howsoever arising.<br>"
							+ "(2)The Carrier shall not be liable of any loss of or damage to the Goods arising  from talent defects derangement, breakdown, stoppage of the refrigerating machinery plant, insulation  and/or any apparatus of the Container, vessel, conveyance and any other facilities, provided that the Carrier shall before or at the beginning of the transport exercise due diligence to maintain the refrigerated Container in an efficient state.<br>"
							+ "24.REGULATIONS RELATING TO GOODS The Merchant shall comply with all regulations or requirements of Customs, port and authorities and shall bear and pay all duties, taxes, fines, imports expenses or losses incurred suffered by reason thereof or reason of any illegal, incorrect or insufficient marking, numbering or addressing of the Goods and indemnity the Carrier respect thereof.<br>"
							+ "25.NOTIFICATION AND DELIVERY (i) Any mention in this Bill of Lading of parties to be notified of the arrival of the Goods to safety for formation of the Carrier, and failure to give such notification shall not involve the Carrier in any liability nor receive the Merchant of any obligation hereunder.<br>"
							+ "(ii)The Merchant shall take delivery of the Goods within the time provided for in the Carrier’s applicable Tariff.<br>"
							+ "(iii) If the Merchant fails to take delivery of the Goods or part of them in accordance with this Bill of Lading, the Carrier may without notice unstow the Goods or that part thereof and/or store the Goods or that part thereof shore afloat, in the open or under cover. Such storage shall constitute due delivery hereunder, and thereupon all liability whatsoever of the carrier in respect of the Goods or that part thereof shall cease.<br>"
							+ "(iv) The Merchant’s attention is drawn to the stipulations concerning free storage time and demurrage contained in the Carrier’s applicable Tariff which is incorporated into this Bill of Lading.<br>"
							+ "26.BOTH-TO-BLAME, COLLISION, If the (carrying) ship comes into collision with another ship as a result of the negligence of the other ship and act, neglect or default in the navigation or the management of the carrying ship, the Merchant undertakes to pay the Carrier or where the carrier is not owners and in possession of the carrying ship, to pay to the Carrier as trustee for the owner and/or demise charterer of the carrying ship a sum sufficient to indemnify the Carrier and/or the owners and/or demise charterer of the carrying ship against all loss or liability represents loss of or damage to, or any claim whatsoever of the  merchant, paid of payable by the other or non-carrying ship or her owners to the Merchant and set off recouped or recovered by the other or non-carrying ship or her owners, operators, or those in charge of any ship or ships or objects, other than or in addition to the colliding ships or objects are at fault in respect of a collision, contact stranding or other accident.<br>"
							+ "27. GENERAL AVERAGE, (i) General average shall be adjusted at any port or place at the option of the Carrier and subject to Clause 17(ii) in accordance with the York Antwerp Rules 1974 as mended 1990, provided that where an adjustment is made in accordance with the law and practice of the United States of America or of any other country having the same or similar law or practice the following clause shall apply.<br>"
							+ "New Jason Clause<br> (a) In the event of accident, danger, damage or disaster before of after the commencement of the voyage resulting from any cause whatsoever, whether due to negligence or not, for which or for the consequence of which, the Carrier is not responsible, by statute, contract or otherwise the  Goods and the Merchant shall contribute with the Carrier in general average to the payment of any sacrifices, losses or expenses of a general average nature that may be made or incurred and shall pay salvage and special charges in respect of the Goods.<br>(b) If a saving vessel is owned or operated by the Carrier salvage shall be paid for  as fully as if the said-salving vessel belonged to stranger.<br>(ii) If the Carrier delivers the Goods without obtaining security for general average contribution , the merchant by taking delivery of the Goods, undertakes personal responsibility to pay such contribution  and provide such cash deposit or other security for the estimated amount of such contribution   as the Carrier  may deem sufficient ??.<br> (iii) The Carrier shall be under no obligation to exercise any lien for general average contribution due to the Merchant.<br>28. VARIATION OF THE CONTRACT ETC, No servant or agent of the Carrier shall have power to waive of vary any form of this Bill of Lading unless such waiver or variations is in writing and is specifically authorized or ratified in writing by the Carrier.<br>29. VESSELS ON CHARTER, In case of goods being carried by a vessel not belonging to the Carrier but chartered by him then the Carrier shall be entitled to any or all right, demurrers prescriptions exemptions from and limitations of liability available to the Owners of the Vessel, as if the Bill of lading  has been issued by the Owner of the Vessel on his behalf.<br>30. LAW AND JURISDICTIONS, The Contract evidence hereby or contained herein shall be governed by English Law. Any Claim or other dispute there under shall be solely determined by the English Courts unless the Carrier otherwise agrees in writing.<br>31. WAR RISK CLAUSE, The ship shall have liberty to comply with any orders or directions as to departure, arrival routes, ports to call, stoppages, destination delivery or otherwise howsoever given by the government of the nation under whose flag the vessel sails or any other department thereof, or by any other Government or any department thereof, of any person acting or purporting to act with the authority of such Government or any department thereof, or by any committee or person having under the terms of the War Risks insurance on the ship, the right to give such orders or directions and if by reason or and in compliance with any such orders or directions anything is done or is not done the same shall be a fulfillment of the contract voyage and freight shall be payable accordingly.<br>32. DEMISE CLAUSE, If the ship is not owned or chartered by demise to the Company or line by whom this Bill of Lading is issued as may be the case notwithstanding anything that appears to the contrary as the case may be as Principal made through the agency of the said Company or line who act as agents only and shall be under no personal liability whatsoever in respect thereof."
							+ "<br></td><tr></table></TD></tr><tr><td class='normal' style='text-align: right'>Page 2 of 2</td></tr> </TABLE>");
			simpleHtmlCode.append("</body></html>");
			// FontFactory.register("c:\\windows\\fonts\\arialuni.ttf");
			StyleSheet sty = new StyleSheet();
			sty.loadTagStyle("body", "face", "Arial");
			sty.loadTagStyle("body", "encoding", "Identity-H");
			sty.loadTagStyle("body", "leading", "10,0");

			HTMLWorker worker = new HTMLWorker(document);
			StringReader stringReader = new StringReader(simpleHtmlCode.toString());
			Font tableFont2 = FontFactory.getFont("Helvetica", 2, Font.BOLD, Color.black);

			ArrayList pk = HTMLWorker.parseToList(stringReader, sty);
			Iterator it = pk.iterator();
			Paragraph s;
			PdfPCell noteQuestionCell = new PdfPCell();
			PdfPTable nestedterms = new PdfPTable(1);
			nestedterms.getDefaultCell().setBorder(0);
			nestedterms.setWidthPercentage(100f);
			// float[] wid={0.9f};
			// nested1.setWidths(wid);
			float leading = tableFont.getSize() * 0.1f;

			while (it.hasNext()) {
				Element e = (Element) it.next();
				// s= new Paragraph(e, tableFont2);
				noteQuestionCell.addElement(e);
				int halgn = Element.ALIGN_JUSTIFIED_ALL;
				noteQuestionCell.setHorizontalAlignment(halgn);
				noteQuestionCell.setLeading(leading, 0);
				noteQuestionCell.setBorder(0);
				nestedterms.addCell(noteQuestionCell);

			}

			document.add(nestedterms);
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		return document;

	}

	private Document generatebldoc2(Document document, BillOfLadingBean billofLading, Invoice invoice1, String path, String payer_For_India_Bank_Details)
			throws MalformedURLException, IOException {

		try {
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tablesmall = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tableBold = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable pdfPTable = new PdfPTable(2);
			pdfPTable.getDefaultCell().setBorder(0);
			pdfPTable.setWidthPercentage(90f);
			float[] width = { 0.45f };
			PdfPTable nested1 = new PdfPTable(width);
			PdfPTable nested2 = new PdfPTable(width);
			PdfPCell nes1cell = new PdfPCell(new Paragraph("  Shipper\n\n " + billofLading.getAshipper(), tableFont));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(70f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n " + billofLading.getConsignee() + "", tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(80f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  NotifyParty\n\n\n " + billofLading.getNotifyParty(), tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(60f);
			nested1.addCell(nes1cell);

			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Sailing Date   :  " + billofLading.getSailingDate(), tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(20f);
			nested1.addCell(nes1cell);

			PdfPTable pdfPTable11 = new PdfPTable(3);
			pdfPTable11.getDefaultCell().setBorder(0);
			PdfPCell nescell11 = new PdfPCell(new Paragraph("  Place of Receipt\n\n " + billofLading.getPol(), tableFont));
			nescell11.setPadding(0f);
			nescell11.setBorderColorLeft(Color.white);
			nescell11.setBorderColorTop(Color.white);
			nescell11.setBorderColorBottom(Color.white);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(nescell11);
			nescell11 = new PdfPCell(new Paragraph("  Port of Loading \n\n " + billofLading.getPol(), tableFont));
			nescell11.setPadding(0);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(nescell11);
			PdfPCell cells234 = new PdfPCell(pdfPTable11);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested1.addCell(cells234);

			PdfPCell newscell = new PdfPCell(new Paragraph("  Terms of Shipment \n\n " /*
																						 * +
																						 * billofLading
																						 * .
																						 * getTermsOfShipMent
																						 * (
																						 * )
																						 */, tableFont));
			nescell11.setPadding(0);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(newscell);

			PdfPTable pdfPTable1s = new PdfPTable(2);
			pdfPTable1s.getDefaultCell().setBorder(0);
			PdfPCell nescell1s = new PdfPCell(new Paragraph("  Vessel\n \n" + billofLading.getVessel() + ", " + billofLading.getVoyage(), tableFont));
			// nescell1s.setPadding(0f);
			// nescell1s.setBorderColorLeft(Color.white);
			// nescell1s.setBorderColorTop(Color.white);
			// nescell1s.setBorderColorBottom(Color.white);
			nescell1s.setFixedHeight(30f);
			pdfPTable1s.addCell(nescell1s);
			nescell1s = new PdfPCell(new Paragraph("  Port of Discharge \n\n " + billofLading.getPod(), tableFont));
			nescell1s.setPadding(0);
			nescell1s.setFixedHeight(30f);
			// pdfPTable1s.addCell(nescell11);
			pdfPTable1s.addCell(nescell1s);
			cells234 = new PdfPCell(pdfPTable1s);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested1.addCell(cells234);
			PdfPCell cells = new PdfPCell(nested1);
			cells.setPadding(0);

			pdfPTable.addCell(cells);
			PdfPCell nes2cell = new PdfPCell(new Paragraph("  SERVICE BILL OF LADING", tableBold));
			// nes2cell.setColspan(4);
			nes2cell.setFixedHeight(20f);
			nested2.addCell(nes2cell);
			PdfPTable pdfPTable2 = new PdfPTable(2);
			pdfPTable2.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph("  Country of Origin", tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(30f);
			pdfPTable2.addCell(nes2cell);
			nes2cell = new PdfPCell(new Paragraph("  Bill of lading No \n\n " + billofLading.getBillNo(), tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(30f);
			pdfPTable2.addCell(nes2cell);
			cells234 = new PdfPCell(pdfPTable2);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			StringBuffer strBL = new StringBuffer();
			StringBuffer strBL1 = new StringBuffer();
			/*
			 * if (billofLading.getAgentName() == null) { strBL.append(" -"); }
			 * else { strBL.append(billofLading.getAgentName()); }
			 */
			if (billofLading.getShipperReference() == null) {
				strBL1.append(" -");
			} else {
				strBL1.append(billofLading.getShipperReference());
			}
			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph("  F/Agent Name & Ref\n\n " + strBL.toString(), tableFont));
			// nes2cell.setColspan(3);
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(50f);
			pdfPTable3.addCell(nes2cell);
			nes2cell = new PdfPCell(new Paragraph("  Shipper's Ref.\n\n " + strBL1.toString(), tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(50f);
			pdfPTable3.addCell(nes2cell);

			cells234 = new PdfPCell(pdfPTable3);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			PdfPTable pdfPTable4 = new PdfPTable(1);
			pdfPTable4.getDefaultCell().setBorder(0);
			int halign = Element.ALIGN_CENTER;
			int valign = Element.ALIGN_MIDDLE;

			if ("DUBAI".equals(invoice1.getLocationName())) {
				Image jpg = Image.getInstance(path + "img" + File.separator + "marsalogo.png");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("MUMBAI".equals(invoice1.getLocationName())) {
				Image jpg = Image.getInstance(path + "img" + File.separator + "marsalogo.png");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("SINGAPORE".equals(invoice1.getLocationName())) {
				Image jpg = Image.getInstance(path + "img" + File.separator + "marsalogo.png");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			}

			nes2cell = new PdfPCell(new Paragraph("  " + invoice1.getFooteraddr() + "Tel.:" + invoice1.getFooterphno() + " FAX:" + invoice1.getFooterfaxno(), tableFont));
			// nes2cell.setColspan(4);
			nes2cell.setFixedHeight(30f);
			nes2cell.setPadding(0);
			nes2cell.setVerticalAlignment(valign);
			nes2cell.setBorderColorTop(Color.white);
			pdfPTable4.addCell(nes2cell);
			cells234 = new PdfPCell(pdfPTable4);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);

			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			nes2cell = new PdfPCell(new Paragraph("", tableFont));
			nes2cell.setColspan(4);
			nes2cell.setFixedHeight(20f);
			nested2.addCell(nes2cell);
			String crr = "";
			String paid = "";
			if (billofLading.getCarraige() == null) {
				crr = "";
			} else {
				crr = billofLading.getCarraige();
			}

			if (billofLading.getPaidAt() == null) {
				paid = "";
			} else {

				paid = billofLading.getPaidAt();
			}
			PdfPTable pdfPTable2q = new PdfPTable(2);
			pdfPTable2q.getDefaultCell().setBorder(0);
			PdfPCell pdfPTable21 = new PdfPCell(new Paragraph("  Pre Carriage by:\n\n " + crr, tableFont));
			pdfPTable21.setPadding(0);
			pdfPTable21.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21);
			pdfPTable21 = new PdfPCell(new Paragraph("  Freight to be paid at:\n\n  " + paid, tableFont));
			pdfPTable21.setPadding(0);
			pdfPTable21.setFixedHeight(40f);
			pdfPTable2q.addCell(pdfPTable21);
			cells234 = new PdfPCell(pdfPTable2q);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			// nested1.addCell(cells234);
			nested2.addCell(cells234);

			PdfPTable pdfPTable2k = new PdfPTable(2);
			pdfPTable2k.getDefaultCell().setBorder(0);
			PdfPCell pdfPTable21k = new PdfPCell(new Paragraph("  Place of Delivery:\n\n " + billofLading.getPod(), tableFont));
			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21k);

			pdfPTable21k = new PdfPCell(new Paragraph("  No. of Bills of lading:\n\n  " + "1", tableFont));
			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(40f);
			pdfPTable2q.addCell(pdfPTable21k);

			cells234 = new PdfPCell(pdfPTable2k);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			// nested1.addCell(cells234);
			nested2.addCell(cells234);
			cells = new PdfPCell(nested2);
			cells.setPadding(0);
			pdfPTable.addCell(cells);
			document.add(pdfPTable);
			PdfPTable pdfPTableg = new PdfPTable(1);
			float[] wid = { 0.13f, 0.18f, 0.35f, 0.12f, 0.11f };
			PdfPTable nest10 = new PdfPTable(wid);
			// table.getDefaultCell().setBorder(0);
			nest10.addCell(new Paragraph("  Marks&Numbers ", tableBold));
			nest10.addCell(new Paragraph("  No.of Pkgs. or Shipping  ", tableBold));
			nest10.addCell(new Paragraph("  Description of Goods & Pkgs.  ", tableBold));
			nest10.addCell(new Paragraph("  Gross Weight  ", tableBold));
			nest10.addCell(new Paragraph("  Measurement  ", tableBold));
			PdfPCell cellnest = new PdfPCell(new Paragraph("   " + billofLading.getMarks(), tableFont));
			cellnest.setFixedHeight(40f);
			cellnest.setBorderColorBottom(Color.WHITE);
			cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("   " + billofLading.getPackages(), tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("    " + billofLading.getGoods() + " (AS PER ATTACHED LIST)", tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("    " + billofLading.getGrossWeight(), tableFont));
			cellnest.setBorderColorBottom(Color.WHITE);
			cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);

			String msg = "";
			String temp = "";
			if (billofLading.getMeasurement() == null) {
				msg = "";
			} else {

				msg = billofLading.getMeasurement();
			}
			nest10.addCell(new Paragraph("  " + msg, tableFont));
			nest10.addCell(new Paragraph("  "));
			if (billofLading.getTempControl() == null) {
				temp = " ";
			} else {

				temp = billofLading.getTempControl();
			}
			nest10.addCell(new Paragraph(" Total: \n    " + billofLading.getTotal(), tableFont));
			nest10.addCell(new Paragraph(" Temperature control Instructions:\n " + temp, tableFont));
			nest10.addCell(new Paragraph("  "));
			nest10.addCell(new Paragraph("  "));
			PdfPCell cell24 = new PdfPCell(nest10);
			cell24.setPadding(0f);

			pdfPTableg.addCell(cell24);
			String conleft = "\n The term 'carriage by sea' by definition being	transport goods, merchandise or their packing inclusive of "
					+ "containers and any type between one port and another port, the	carrier is not and shall not be responsible for \n\n"
					+ "  a) Any damage occasioned to the goods arising out of or in relation	to the loading of containers on or of the vessel and/or\n\n"
					+ "  b) Any damage containers before the loading and after the unloading of the said containers from the vessel;\n\n"
					+ "  c) Any damage caused to containers on board the vessel by other containers in the course of loading or unloading of those other"
					+ "     containers on board the vessel by stevedores;and/or\n\n "
					+ "  d) Any damage caused to containers prior to the loading and	subsequent to the unloading of other containers arising out of the"
					+ "     vessels ancillary equipment(or any part there of)coming into contact with the said containers lying on the quayside should \n\n"
					+ "  e) Any mis-information on the Import General Manifest and re-export of import containers and where appropriate to fumish guarantees to the carrier's agent if these are breached.\n";

			String conleft2 = "RECEIVED on board vessel at port of receipt named herein the container  as enumerated below apparent good	order and condition	unless otherwise stated (weight,measure,brand contents,quality"
					+ " and value unknown).to be transported	as provided herein for delivery alongside at mentioned port of discharge (for as\n "
					+ " near to as the vessel may safety get)subject always to the exceptions,limitations condition and liberties mentioned on this and the reverse side here of ,which are	mutually agreed upon by	acceptance of this Bill of Lading in witness where of the stated "
					+ " number of original Bill of Lading all of this tenor and date have been signed,one of which being accomplished the other(s) to stand void.\n\n	Place and date of issue   DUBAI  \n	Signed on behalf of the Carrier: \n\n by\n  As"
					+ " Agents\n";
			float[] s = { 0.57f, 0.38f };
			PdfPTable pdflast = new PdfPTable(s);
			PdfPCell cell245 = new PdfPCell(new Paragraph(conleft, tablesmall));
			cell245.setFixedHeight(200f);
			// int h=Element.ALIGN_JUSTIFIED_ALL;
			// cell245.setHorizontalAlignment(h);
			pdflast.addCell(cell245);

			cell245 = new PdfPCell(new Paragraph("\n" + conleft2, tablesmall));
			// cell245.setHorizontalAlignment(h);
			cell245.setFixedHeight(200f);
			pdflast.addCell(cell245);
			PdfPCell cell24l = new PdfPCell(pdflast);
			cell24l.setPadding(0f);
			pdfPTableg.addCell(cell24l);

			pdfPTableg.setWidthPercentage(90f);

			document.add(pdfPTableg);
			document.add(new Paragraph(
					"\n              ***This is a Computer Generated BL and does not requires signature and seal*****                                                                               Page 1 of 2",
					tableFont));

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		}
		return document;

	}

	private DisputeCorrectionService objSoaCustomerService;

	@Override
	public synchronized boolean bulkMailCheck(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());
		
		try {
			//String disputeId = "D176";
			String url = "";
			String url1 = "";
			String mailtoSrilanka = "";
			List<String> filepath1 = new ArrayList<>();
			String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId, new Object[] { objSOACustomerBean.getTransactionNo() }, String.class);
			objSOACustomerBean = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dispute_dtls, new Object[] { disputeId }, new BeanPropertyRowMapper<>(
					DisputeCorrectionBean.class));
			url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/disputeCorrection/Edit/"+disputeId;
			System.out.println("URL:" + url);

			String sPayerMailId = null;
			Email email = new Email();
			if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP002")) {
				sPayerMailId = "operations@paragondynamics.in";
			}

			else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP013")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP016")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP003")) {
				sPayerMailId = "CSRDXB@paragondynamics.in";
			} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP018")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
			
			//new dept
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP019")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
  			
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP020")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP021")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP008")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP015")) {
					sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
  			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP022")) {
					sPayerMailId = "appsupport@marsaocean.com";
				} 
  			else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP023")) {
				sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
			} 
			
			
			else {

				sPayerMailId = "support@paragondynamics.in";
			}

			String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userDetails.getUserId() }, String.class);

			String path = ConfigurationProps.exportFilesPath;
			path += "/" + objSOACustomerBean.getPayerCode();
			String sFromAddress = emailEmp;

			email.setFromEmailAddress(sFromAddress);

//			String ccMail = null;
//			ccMail = "support@paragondynamics.in";
			String ccMail = "appsupport@marsaocean.com";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			String sailingDate = null;
			if (objSOACustomerBean.getSailingDate() == null) {

				sailingDate = " ";
			} else {
				sailingDate = objSOACustomerBean.getSailingDate();
			}

			String voyageCode = null;
			if (objSOACustomerBean.getVoyageCode() == null) {
				voyageCode = "";
			} else {
				voyageCode = objSOACustomerBean.getVoyageCode();
			}
			String pol = null;
			if (objSOACustomerBean.getPol() == null) {
				pol = "";
			} else {
				pol = objSOACustomerBean.getPol();

				if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP002")) {
					if ((mailtoSrilanka == null || mailtoSrilanka.isEmpty() || mailtoSrilanka.equalsIgnoreCase("")) && (pol.equalsIgnoreCase("SAGT") || pol.equalsIgnoreCase("CICT") || pol.equalsIgnoreCase("JCT"))) {
						mailtoSrilanka = ", cs@gfslanka.com, marketing@gfslanka.com, azad@gfslanka.com";
						sPayerMailId += mailtoSrilanka;
					}
					String polemail ="";
					try{
						polemail = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.get_port_based_ops_mailId, new Object[] { pol }, String.class);	
					}catch(Exception e){
						e.printStackTrace();
						polemail = "";
					}
					sPayerMailId =sPayerMailId +","+polemail;
				}
			}
			String pod = null;
			if (objSOACustomerBean.getPod() == null) {
				pod = "";
			} else {
				pod = objSOACustomerBean.getPod();
			}

			String[] toEmailIds = sPayerMailId.split(",");
			email.setToEmailAddress(toEmailIds);


			email.setSubject("DISPUTE CORRECTION - " + " " + objSOACustomerBean.getTransactionNo());
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP002")) {
				sb.append("<div>Dear Operation Team,</div><br><br>");
			} else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP013")) {
				sb.append("<div>Dear Pricing Team,</div><br><br>");
			} else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP016")) {
				sb.append("<div>Dear Billing Team,</div><br><br>");
			} else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP003")) {
				sb.append("<div>Dear CSR Team,</div><br><br>");
			} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP018")) {
					sb.append("<div>Dear Ind agents,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP019")) {
					sb.append("<div>Dear SIN AGENTS,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP020")) {
					sb.append("<div>Dear Management,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP021")) {
					sb.append("<div>Dear TDR Team,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP008")) {
					sb.append("<div>Dear Sales Team,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP015")) {
					sb.append("<div>Dear Trade Team,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP022")) {
					sb.append("<div>Dear Tender Team,</div><br><br>");
				} 
			 else if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP023")) {
					sb.append("<div>Dear RED SEA Team,</div><br><br>");
				} 
			
			
			else {
				sb.append("<div>Dear Team,</div><br><br>");
			}

			sb.append("<div style=\"width:100%\"> Please respond and close the dispute immediately." + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Customer</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Payer</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction No</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction Date</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Total Amount</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Pol</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pod</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">AgeIn Days</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pending Days</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Dispute Created by</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Query</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";		
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getCustomer() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getPayer() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><a style=\"text-decoration:none; color: blue;\" href=\"";
			sTrHtml = sTrHtml.concat(url);
			sTrHtml += "\"> <span class=tool-tip-span font-blue>" + objSOACustomerBean.getTransactionNo() + "</span></a></td>";

			
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getTransactionDate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyageCode + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pol + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pod + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + sailingDate + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getAgeInDays() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getPendingDays() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getCreatedby() + "</td>";
			sTrHtml += "<td style=\"padding: 10px;font-size: 14px;color: #000;\">" + objSOACustomerBean.getQuery() + "</td>";
			sTrHtml += "<td style=\"padding: 1px;text-align: center;color: #000;\"></td>";
			sTrHtml += "</tr> ";
			sTrHtml += "</tbody>";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString()); 
			int checkCount = 0;

			checkCount = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.filecount, new Object[] {disputeId}, Integer.class);
			
			String where = " where dispute_correction_no = '"+disputeId+"'";
			 //filepath1 = jdbcTemplate.query(DisputeCorrectionQueryUtil.getFilePath+where, new  BeanPropertyRowMapper<>(String.class));
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisputeCorrectionQueryUtil.getFilePath + where);
				for (Map row : rows) {
					filepath1.add((String) row.get("filePath"));
				}
			
			String filepath = ConfigurationProps.exportFilesPath+"/"+disputeId;
			if (objSOACustomerBean.getDepartment().equalsIgnoreCase("DP013")) {
				if ((objSOACustomerBean.getTransactionNo().contains("MGI") || objSOACustomerBean.getTransactionNo().contains("GSUGI"))) {
					email.setBodyText(sb.toString());
					PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
					objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(objSOACustomerBean.getTransactionNo());
					String sFilePath = objGeneralInvoiceService.generatePDF(objGeneralInvoiceBean, path);
					List<String> files = new ArrayList<>();
					files.add(sFilePath);
					files.addAll(filepath1);
					if(checkCount >0){
						MailUtility.sendMailMultipleAttachments(email, files);		
					}else{
						MailUtility.sendMail(email, sFilePath);
					}
					

				} else if ((objSOACustomerBean.getTransactionNo().contains("PHC"))) {

				} else if ((objSOACustomerBean.getTransactionNo().contains("MCN"))) {
					String userId = userDetails.getUserId();
					String path1 = ConfigurationProps.exportFilesPath;
					String sFilePath = objCreditNoteService.createPDFFormat2(objSOACustomerBean.getTransactionNo(), request, response, path1);
					List<String> files = new ArrayList<>();
					files.add(sFilePath);
					
					List<String> files1 = new ArrayList<>();
					files1.addAll(filepath1);
					if(checkCount >0){
						MailUtility.sendMailMultipleAttachments(email, files1);		
					}else{
						MailUtility.sendMail(email, sFilePath);
					}

				}

				else if ((objSOACustomerBean.getTransactionNo().contains("MDN"))) {
					ServletContext context = request.getServletContext();
					DebitNoteResultBean iResultBean = new DebitNoteResultBean();
					iResultBean.setSuccess(false);
					iResultBean.setObjDebitNoteBean(objDebitNoteDAO.getDebitNoteForView(objSOACustomerBean.getTransactionNo()));
					String payerShortName = objPHCInvoiceDAO.getUserPayerId(iResultBean.getObjDebitNoteBean().getAccountHeadCode(), "payer");
					String compLoc = userDetails.getCompanyCode();
					String sFilePath = GeneratedDebitNotePDFformat1(objSOACustomerBean.getTransactionNo(), compLoc, payerShortName, email, context);
					List<String> files = new ArrayList<>();
					files.add(sFilePath);
					
					List<String> files1 = new ArrayList<>();
					files1.addAll(filepath1);
					if(checkCount >0){
						MailUtility.sendMailMultipleAttachments(email, files1);		
					}else{
						MailUtility.sendMail(email, sFilePath);
					}

				}

				else if ((objSOACustomerBean.getTransactionNo().contains("MIN"))) {

					String selectedDropDown = "BOTH";
					String compLoc = userDetails.getCompanyCode();
					InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
					invoiceResultBean.setInvoice(invoiceService.printInvoice(objSOACustomerBean.getTransactionNo(), compLoc, selectedDropDown));
					invoiceResultBean.setSearchList(invoiceService.printInvoiceList(objSOACustomerBean.getTransactionNo(), selectedDropDown));

					String userMailId = invoiceService.getUserMailId(userDetails.getUserId(), "user");
					String payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");

					int seq = invoiceService.insertMailSentDetails(objSOACustomerBean.getTransactionNo(), compLoc, "PDF" + selectedDropDown, userMailId, payerMailId);
					;
					
					String attach_file_format = invoiceService.getattachedformat(objSOACustomerBean.getTransactionNo());

					sendMailPDF1(objSOACustomerBean.getTransactionNo(), compLoc, selectedDropDown, email, seq);
					List<String> files = new ArrayList<>();
					files.add(attach_file_format);
					
					List<String> files1 = new ArrayList<>();
					files.addAll(filepath1);
					//Normal Mail sending made as comment based on Joel advise to remove two mail alerts for Pricing team based on mail Sub(Y duplicate disputes are goin ?)
					
					/*
					 * if(checkCount >0){ email.setBodyText("");
					 * MailUtility.sendMailMultipleAttachments(email,
					 * filepath1); }else{ MailUtility.sendMail(email, ""); }
					 */

				}

			}

			else {
				List<String> files1 = new ArrayList<>();
			    files1.addAll(filepath1);
			    email.setBodyText(sb.toString());
				if(checkCount >0){
					MailUtility.sendMailMultipleAttachments(email, files1);		
				}else{
					MailUtility.sendMail(email, "");
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public boolean exportSOAconsolidatedReport(String sFilePath, DisputeCorrectionBean objSOA) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public synchronized DisputeCorrectionResultBean save(DisputeCorrectionBean objSOACustomerBean) {
		List<SelectivityBean> lInvoiceList = objSOACustomerBean.getBulkInvoice();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());
		DisputeCorrectionResultBean disputeresultBean = new DisputeCorrectionResultBean();
		String dcautoId = "";
		dcautoId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.dcautoId, String.class);
		boolean isSuccess = false;
		try {

			String sailingDate = null;

			if (objSOACustomerBean.getSailingDate() == null) {

				sailingDate = null;
			} else {

				sailingDate = objSOACustomerBean.getSailingDate();
			}
			int checkCount = 0;

			 checkCount = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.checkCount, new Object[] { objSOACustomerBean.getTransactionNo() }, Integer.class);

			if (checkCount == 0) {

				int count = 0;

				count = jdbcTemplate.update(
						DisputeCorrectionQueryUtil.insertQuery,
						new Object[] { dcautoId, objSOACustomerBean.getTransactionNo(), objSOACustomerBean.getTransactionDate(), objSOACustomerBean.getTcAmount(),
								objSOACustomerBean.getVessel(), objSOACustomerBean.getVoyageCode(), objSOACustomerBean.getPol(), objSOACustomerBean.getPod(),
								objSOACustomerBean.getAgeInDays(), objSOACustomerBean.getQuery(), objSOACustomerBean.getDepartment(), sailingDate,
								objSOACustomerBean.getCompanytype(), userDetails.getUserId(), objSOACustomerBean.getBcAmount(),objSOACustomerBean.getCnApplicable(),objSOACustomerBean.getCnType() });

				if (count > 0) {
					disputeresultBean.setSuccess(true);
					disputeresultBean.setDisputeCode(dcautoId);
					isSuccess = true;
				} else {
					disputeresultBean.setSuccess(false);
					isSuccess = false;
				}
			} else {
				disputeresultBean.setSuccess(false);
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return disputeresultBean;

	}

	@Override
	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws CustomException {
		DisputeCorrectionBean objBean = new DisputeCorrectionBean();
		List<DisputeCorrectionBean> newBean = new ArrayList<>();
		String isActive = "", mand = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objBean = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.edit_list, new Object[] { disputeId }, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisputeCorrectionQueryUtil.GET_VIEW_DATA_NEW, new Object[] { disputeId });
			
			for (Map row : rows) {
				DisputeCorrectionBean bean = new DisputeCorrectionBean();
				bean.setTransactionDate((String) row.get("modifiedDate"));
				bean.setOldDept((String) row.get("oldDept"));		
				bean.setDepartment((String) row.get("department"));		
				bean.setRemarks((String) row.get("remarks"));		
				bean.setModifiedBy((String) row.get("modifiedBy"));					
				newBean.add(bean);
			}
			
			objBean.setEdit(true);
			objBean.setDeptChangeLog(newBean);

		}

		catch (DataAccessException e) {
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public boolean update(DisputeCorrectionBean objChequeDepositCollectionBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());

		List<String> filepath1 = new ArrayList<>();
		String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId, new Object[] { objChequeDepositCollectionBean.getTransactionNo() }, String.class);
		String createdBy = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeCreatedBy, new Object[] { objChequeDepositCollectionBean.getTransactionNo() }, String.class);
		try {
			String mailtoSrilanka = "";

			String oldDept = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.department, new Object[] { objChequeDepositCollectionBean.getDisputeId() }, String.class);
			boolean deptFlag = false;
			if (oldDept != objChequeDepositCollectionBean.getDepartmentId()) {
				deptFlag = true;
			} else {
				deptFlag = false;
			}

			jdbcTemplate.update(DisputeCorrectionQueryUtil.updateQuery,
					new Object[] { objChequeDepositCollectionBean.getDepartmentId(), objChequeDepositCollectionBean.getRemarks(), objChequeDepositCollectionBean.getStatus(),
							userDetails.getUserId(), objChequeDepositCollectionBean.getBcAmount(), deptFlag, objChequeDepositCollectionBean.getDisputeId() });

			if (!oldDept.equalsIgnoreCase(objChequeDepositCollectionBean.getDepartmentId())) {

				jdbcTemplate.update(
						DisputeCorrectionQueryUtil.departmentInsert,
						new Object[] { objChequeDepositCollectionBean.getDisputeId(), objChequeDepositCollectionBean.getTransactionNo(),
								objChequeDepositCollectionBean.getTransactionDate(), oldDept, objChequeDepositCollectionBean.getDepartmentId(),
								objChequeDepositCollectionBean.getBcAmount(), objChequeDepositCollectionBean.getStatus(), objChequeDepositCollectionBean.getRemarks(),
								userDetails.getUserId() });

				if (!objChequeDepositCollectionBean.getStatus().equalsIgnoreCase("C")) {
					String sPayerMailId = null;
					Email email = new Email();
					if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
						sPayerMailId = "operations@paragondynamics.in";					
					}

					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP013")) {
						sPayerMailId = "appsupport@marsaocean.com";
					} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP016")) {
						sPayerMailId = "appsupport@marsaocean.com";
						
					} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP003")) {
						sPayerMailId = "CSRDXB@paragondynamics.in";
					} 
					
					
					//newdept
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP018")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP019")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP020")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP021")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP008")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP015")) {
						sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
		  			else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP022")) {
		  				sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in";
					} 
		  			else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP023")) {
		  				sPayerMailId = "appsupport@marsaocean.com,leo@paragondynamics.in ";
					}
					
					
					else {

						sPayerMailId = "support@paragondynamics.in";
					}

					String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userDetails.getUserId() }, String.class);

					String path = ConfigurationProps.exportFilesPath;
					path += "/" + objChequeDepositCollectionBean.getPayerCode();
					String sFromAddress = emailEmp;

					email.setFromEmailAddress(sFromAddress);

//					String ccMail = null;
//					ccMail = "support@paragondynamics.in";
					String ccMail = "appsupport@marsaocean.com,leo@paragondynamics.in";
					String[] ccMail1 = ccMail.split(",");
					email.setCcEmailAddress(ccMail1);
					String[] bccMail = { "support@paragondynamics.in" };
					email.setBccEmailAddress(bccMail);
					String sailingDate = null;
					if (objChequeDepositCollectionBean.getSailingDate() == null) {

						sailingDate = " ";
					} else {
						sailingDate = objChequeDepositCollectionBean.getSailingDate();
					}

					String voyageCode = null;
					if (objChequeDepositCollectionBean.getVoyageCode() == null) {
						voyageCode = "";
					} else {
						voyageCode = objChequeDepositCollectionBean.getVoyageCode();
					}
					String pol = null;
					if (objChequeDepositCollectionBean.getPol() == null) {
						pol = "";
					} else {
						pol = objChequeDepositCollectionBean.getPol();
						
						if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
							if ((mailtoSrilanka == null || mailtoSrilanka.isEmpty() || mailtoSrilanka.equalsIgnoreCase("")) && (pol.equalsIgnoreCase("SAGT") || pol.equalsIgnoreCase("CICT") || pol.equalsIgnoreCase("JCT"))) {
								mailtoSrilanka = ", cs@gfslanka.com, marketing@gfslanka.com, azad@gfslanka.com";
								sPayerMailId += mailtoSrilanka;
							}
							String polemail ="";
							try{
								polemail = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.get_port_based_ops_mailId, new Object[] { pol }, String.class);	
							}catch(Exception e){
								e.printStackTrace();
								polemail = "";
							}
							sPayerMailId =sPayerMailId +","+polemail;
						}
					}
					String pod = null;
					if (objChequeDepositCollectionBean.getPod() == null) {
						pod = "";
					} else {
						pod = objChequeDepositCollectionBean.getPod();
					}

					String[] toEmailIds = sPayerMailId.split(",");
					email.setToEmailAddress(toEmailIds);

					email.setSubject("DISPUTE CORRECTION - " + " " + objChequeDepositCollectionBean.getTransactionNo());
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
						sb.append("<div>Dear Operation Team,</div><br><br>");
					} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP013")) {
						sb.append("<div>Dear Pricing Team,</div><br><br>");
					} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP016")) {
						sb.append("<div>Dear Billing Team,</div><br><br>");
					} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP003")) {
						sb.append("<div>Dear CSR Team,</div><br><br>");
					} 
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP018")) {
						sb.append("<div>Dear Ind agents,</div><br><br>");
					}
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP019")) {
						sb.append("<div>Dear SIN AGENTS,</div><br><br>");
					}
					
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP020")) {
						sb.append("<div>Dear Management,</div><br><br>");
					}
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP021")) {
						sb.append("<div>Dear TDR Team,</div><br><br>");
					}
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP008")) {
						sb.append("<div>Dear Sales Team,</div><br><br>");
					}
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP015")) {
						sb.append("<div>Dear Trade Team,</div><br><br>");
					}
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP022")) {
							sb.append("<div>Dear Tender Team,</div><br><br>");
					} 
					else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP023")) {
						sb.append("<div>Dear RED SEA Team,</div><br><br>");
				    }
					
					
					
					else {
						sb.append("<div>Dear Team,</div><br><br>");
					}

					sb.append("<div style=\"width:100%\"> Please respond and close the dispute immediately." + "</b></div><br><br>");
					sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");					
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Customer</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Payer</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction No</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Total Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pol</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Pod</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">AgeIn Days</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pending Days</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Dispute Created by</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Query</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";					
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getCustomer() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getPayer() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionNo() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionDate() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getBcAmount() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyageCode + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pol + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pod + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + sailingDate + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getAgeInDays() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getPendingDays() + "</td>");
					sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + createdBy + "</td>");
					sb.append("<td style=\"padding: 10px;font-size: 14px;color: #000;\">" + objChequeDepositCollectionBean.getRemarks() + "</td>");
					sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
					sb.append("</tr> ");

					
					sb.append("</tbody>");
					sb.append("</table>");
					sb.append("</body>");

					sb.append("</table></body></html><br>");

					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					int checkCount = 0;

					checkCount = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.filecount, new Object[] {disputeId}, Integer.class);
					String where = " where dispute_correction_no = '"+disputeId+"'";
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisputeCorrectionQueryUtil.getFilePath + where);
						for (Map row : rows) {
							filepath1.add((String) row.get("filePath"));
						}
						List<String> files1 = new ArrayList<>();
						files1.addAll(filepath1);
						if(checkCount >0){
							email.setBodyText("");
							MailUtility.sendMailMultipleAttachments(email, filepath1);		
						}else{
							MailUtility.sendMail(email, "");
						}
				}
			}

			System.out.println("Closed");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public boolean replyMail(DisputeCorrectionBean objChequeDepositCollectionBean1) {

		DisputeCorrectionBean objChequeDepositCollectionBean = new DisputeCorrectionBean();
		objChequeDepositCollectionBean = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.edit_list1, new Object[] { objChequeDepositCollectionBean1.getTransactionNo(),
				objChequeDepositCollectionBean1.getTransactionNo() }, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());
		
		List<String> filepath1 = new ArrayList<>();
		String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId, new Object[] { objChequeDepositCollectionBean1.getTransactionNo() }, String.class);

		try {
			String mailtoSrilanka = "";
			
			Email email = new Email();
			// get payer email
			// String emailID =
			// jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new
			// Object[] { objChequeDepositCollectionBean.getCreatedBy() },
			// String.class);

			String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userDetails.getUserId() }, String.class);

			String emailID = "";
			if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
				emailID = "operations@paragondynamics.in";
			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP013")) {
				emailID = "appsupport@marsaocean.com";
			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP016")) {
				emailID = "appsupport@marsaocean.com";

			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP003")) {
				emailID = "CSRDXB@paragondynamics.in";
			} 
			
			
			//new dept
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP018")) {
					emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				}
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP019")) {
					emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				}
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP020")) {
					emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				}
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP021")) {
					emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				}
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP008")) {
					emailID = "chaanchal@paragondynamics.in,vyom@paragondynamics.in";
				}
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP015")) {
					emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
	  			else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP022")) {
	  				emailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
				} 
	  			else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP023")) {
	  				emailID = "appsupport@marsaocean.com,leo@paragondynamics.in ";
				}
			
			else {

				emailID = "support@paragondynamics.in";
			}

			String sPayerMailId1 = emailID;

			String path = ConfigurationProps.exportFilesPath;
			path += "/" + objChequeDepositCollectionBean.getPayerCode();
			String sFromAddress = emailEmp;

			email.setFromEmailAddress(sFromAddress);
//			String ccMail = null;
//			ccMail = "support@paragondynamics.in";
			String ccMail = "appsupport@marsaocean.com,leo@paragondynamics.in";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);

			String sailingDate = null;
			if (objChequeDepositCollectionBean.getSailingDate() == null) {

				sailingDate = "";
			} else {
				sailingDate = objChequeDepositCollectionBean.getSailingDate();
			}

			String voyageCode = null;
			if (objChequeDepositCollectionBean.getVoyageCode() == null) {
				voyageCode = "";
			} else {
				voyageCode = objChequeDepositCollectionBean.getVoyageCode();
			}
			String pol = null;
			if (objChequeDepositCollectionBean.getPol() == null) {
				pol = "";
			} else {
				pol = objChequeDepositCollectionBean.getPol();

				if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
					if ((mailtoSrilanka == null || mailtoSrilanka.isEmpty() || mailtoSrilanka.equalsIgnoreCase("")) && (pol.equalsIgnoreCase("SAGT") || pol.equalsIgnoreCase("CICT") || pol.equalsIgnoreCase("JCT"))) {
						mailtoSrilanka = ", cs@gfslanka.com, marketing@gfslanka.com, azad@gfslanka.com";
						sPayerMailId1 += mailtoSrilanka;
					}
					String polemail ="";
					try{
						polemail = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.get_port_based_ops_mailId, new Object[] { pol }, String.class);	
					}catch(Exception e){
						e.printStackTrace();
						polemail = "";
					}
					sPayerMailId1 = sPayerMailId1+","+polemail;
				}
			}
			String pod = null;
			if (objChequeDepositCollectionBean.getPod() == null) {
				pod = "";
			} else {
				pod = objChequeDepositCollectionBean.getPod();
			}

			String query = null;
			if (objChequeDepositCollectionBean.getQuery() == null) {
				query = "";
			} else {
				query = objChequeDepositCollectionBean.getQuery();
			}

			String remarks = null;
			if (objChequeDepositCollectionBean1.getRemarks() == null) {
				remarks = "";
			} else {
				remarks = objChequeDepositCollectionBean1.getRemarks();
			}

			String[] toEmailIds = sPayerMailId1.split(",");
			// String[] toEmailIds = "sjkkannan@gmail.com".split(",");
			email.setToEmailAddress(toEmailIds);
			String[] bccEmailAddress = sPayerMailId1.split(",");
			email.setBccEmailAddress(bccEmailAddress);

			email.setSubject("DISPUTE CORRECTION -" + " " + objChequeDepositCollectionBean.getTransactionNo());
			StringBuffer sb = new StringBuffer();

			// String createdBy =
			// jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new
			// Object[] { objChequeDepositCollectionBean.getCreatedBy() },
			// String.class);

			sb.append("<html><body>");

			// sb.append("<div>Dear " + "\t" + createdBy + "</div><br><br>");

			if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP002")) {
				sb.append("<div>Dear Operation Team,</div><br><br>");
			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP013")) {
				sb.append("<div>Dear Pricing Team,</div><br><br>");
			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP016")) {
				sb.append("<div>Dear Billing Team,</div><br><br>");
			} else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP003")) {
				sb.append("<div>Dear CSR Team,</div><br><br>");
			} 
			//new dept
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP018")) {
					sb.append("<div>Dear Ind agents,</div><br><br>");
				} 
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP019")) {
					sb.append("<div>Dear SIN AGENTS,</div><br><br>");
				} 
			
			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP020")) {
					sb.append("<div>Dear Management,</div><br><br>");
				} 
  			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP021")) {
					sb.append("<div>Dear TDR Team,</div><br><br>");
				} 
  			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP008")) {
					sb.append("<div>Dear Sales Team,</div><br><br>");
				} 
  			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP015")) {
					sb.append("<div>Dear Trade Team,</div><br><br>");
				} 
  			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP022")) {
					sb.append("<div>Dear Tender Team,</div><br><br>");
				} 
  			 else if (objChequeDepositCollectionBean.getDepartmentId().equalsIgnoreCase("DP023")) {
					sb.append("<div>Dear RED SEA Team,</div><br><br>");
				} 
			
			
			
			
			
			else {
				sb.append("<div>Dear Team,</div><br><br>");
			}

			sb.append("<div style=\"width:100%\"> Dispute Closed" + "</b></div><br><br>");
			// sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Customer</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Payer</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Transaction No</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Transaction Date</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Total Amount</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Pol</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Pod</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">AgeIn Days</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Dispute Created by</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Query</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Status</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Remarks</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getCustomer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getPayer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionNo() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionDate() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getBcAmount() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyageCode + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pol + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pod + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + sailingDate + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getAgeInDays() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getCreatedBy() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;color: #000;\">" + query + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + "Closed" + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + remarks + "</td>");
			sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
			sb.append("</tr> ");

			// trTag = trTag + sTrHtml;

			// sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			int checkCount = 0;

			checkCount = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.filecount, new Object[] {disputeId}, Integer.class);
			String where = " where dispute_correction_no = '"+disputeId+"'";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisputeCorrectionQueryUtil.getFilePath + where);
				for (Map row : rows) {
					filepath1.add((String) row.get("filePath"));
				}
				List<String> files1 = new ArrayList<>();
				files1.addAll(filepath1);
				if(checkCount >0){
					email.setBodyText("");
					MailUtility.sendMailMultipleAttachments(email, filepath1);		
				}else{
					MailUtility.sendMail(email, "");
				}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public boolean bulkMail(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean bulkMail2(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean sendSOA(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public DisputeCorrectionBean cnrequest(String disputeId) throws CustomException {
		DisputeCorrectionBean objBean = new DisputeCorrectionBean();
		String isActive = "", mand = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			try {
				objBean.setEdit(true);
				String creditNoteNo = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.cnrequestCheck, new Object[] { disputeId }, String.class);
				int count;
				if (creditNoteNo != null) {
					count = 1;
				} else {
					count = 0;
				}
				if (creditNoteNo == null) {
					objBean.setEdit(true);
					objBean.setCreditNoteNo("");
				}
				if (count > 0) {
					objBean.setCreditNoteNo(creditNoteNo);
					objBean.setEdit(false);
				} else {
					objBean.setCreditNoteNo("");
					objBean.setEdit(true);
				}
			} catch (EmptyResultDataAccessException e) {

			}

		} catch (DataAccessException e) {
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List<DisputeCorrectionBean> searchByFilter(DisputeCorrectionBean res) throws Exception {
		List<DisputeCorrectionBean> objSoaCustomerList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String wherecond = "";
		String orderBy = "order by dispute_id desc";
		if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
			wherecond = "and ( pol in (select pm.port_code from port_master pm where pm.country_id='C0017' and pm.port_status='Y') or pod in (select pm.port_code from port_master pm where pm.country_id='C0017' and pm.port_status='Y') or dc.created_by ='"+userDetails.getUserId()+"')" + "";
			if (!res.getDepartment().equalsIgnoreCase("")) {
				wherecond = wherecond + "and dc.department = " + "'" + res.getDepartment() + "'" + "";
			}
		} else if ((!res.getDepartment().equalsIgnoreCase("")) && (userDetails.getUserId().equalsIgnoreCase("E312") || userDetails.getUserId().equalsIgnoreCase("E365")
				|| userDetails.getUserId().equalsIgnoreCase("E231") || userDetails.getUserId().equalsIgnoreCase("E1226") || userDetails.getUserId().equalsIgnoreCase("M001") 
				|| userDetails.getUserId().equalsIgnoreCase("E1255") || userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			wherecond = "and dc.department = " + "'" + res.getDepartment() + "'" + "";
		}

		else if ((res.getDepartment().equalsIgnoreCase(""))
				&& (!userDetails.getUserId().equalsIgnoreCase("E312") && !userDetails.getUserId().equalsIgnoreCase("E365") && !userDetails.getUserId().equalsIgnoreCase("E231") && !userDetails
						.getUserId().equalsIgnoreCase("M001") && !userDetails.getUserId().equalsIgnoreCase("E894") && !userDetails.getUserId().equalsIgnoreCase("E1226") 
						&& !userDetails.getUserId().equalsIgnoreCase("E1255") && !userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails.getUserId() }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}

		else if ((!res.getDepartment().equalsIgnoreCase(""))
				&& (!userDetails.getUserId().equalsIgnoreCase("E312") && !userDetails.getUserId().equalsIgnoreCase("E365") && !userDetails.getUserId().equalsIgnoreCase("E231") 
						&& !userDetails.getUserId().equalsIgnoreCase("E1226") && !userDetails.getUserId().equalsIgnoreCase("M001") && !userDetails.getUserId().equalsIgnoreCase("E1255")
						&& !userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails.getUserId() }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}

		if (!res.getCreatedBy().equalsIgnoreCase("")) {

			wherecond += "and dc.created_by = " + "'" + res.getCreatedBy() + "'" + "";
		}
		if (res.getStatus().equalsIgnoreCase("C")) {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST_Closed + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
		} else if (res.getStatus().equalsIgnoreCase("P")) {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
		} else {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST_All + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

		}
		return objSoaCustomerList;
	}

	@Override
	public List<DisputeCorrectionBean> searchByFilter1(String status, String department, String createdBy) throws Exception {
		List<DisputeCorrectionBean> objSoaCustomerList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String wherecond = "";
		String orderBy = "order by dispute_id desc";
		if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
			wherecond = "and pol in (select pm.port_code from port_master pm where pm.country_id='C0017' and pm.port_status='Y')" + "";
			if (!department.equalsIgnoreCase("")) {
				wherecond = wherecond + "and dc.department = " + "'" + department + "'" + "";
			}
		} else if ((!department.equalsIgnoreCase("")) && (userDetails.getUserId().equalsIgnoreCase("E312") || userDetails.getUserId().equalsIgnoreCase("E365")
				|| userDetails.getUserId().equalsIgnoreCase("E231") || userDetails.getUserId().equalsIgnoreCase("M001") || userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			wherecond = "and dc.department = " + "'" + department + "'" + "";
		}

		else if ((department.equalsIgnoreCase(""))
				&& (!userDetails.getUserId().equalsIgnoreCase("E312") && !userDetails.getUserId().equalsIgnoreCase("E365") && !userDetails.getUserId().equalsIgnoreCase("E231")  && !userDetails.getUserId().equalsIgnoreCase("E1226") && !userDetails
						.getUserId().equalsIgnoreCase("M001") && !userDetails.getUserId().equalsIgnoreCase("E1255") && !userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails.getUserId() }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}

		else if ((!department.equalsIgnoreCase(""))
				&& (!userDetails.getUserId().equalsIgnoreCase("E312") && !userDetails.getUserId().equalsIgnoreCase("E365") && !userDetails.getUserId().equalsIgnoreCase("E231") && !userDetails.getUserId().equalsIgnoreCase("E1226") && !userDetails
						.getUserId().equalsIgnoreCase("M001") && !userDetails.getUserId().equalsIgnoreCase("E1255") && !userDetails.getUserId().equalsIgnoreCase("E1383"))) {

			String depcode = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.Get_dep_code, new Object[] { userDetails.getUserId() }, String.class);

			wherecond = "and dc.department = " + "'" + depcode + "'" + "";
		}

		if (!createdBy.equalsIgnoreCase("")) {

			wherecond += "and dc.created_by = " + "'" + createdBy + "'" + "";
		}

		if (status.equalsIgnoreCase("C")) {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST_Closed + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
		} else if (status.equalsIgnoreCase("P")) {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
		} else {
			objSoaCustomerList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_LIST_All + wherecond + orderBy, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

		}
		return objSoaCustomerList;
	}

	@Override
	public List<DisputeCorrectionBean> getViewData(String department) {
		List<DisputeCorrectionBean> lChqDepoHdrList = new ArrayList<>();
		try {
			lChqDepoHdrList = jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_VIEW_DATA, new Object[] { department }, new BeanPropertyRowMapper(DisputeCorrectionBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lChqDepoHdrList;
	}

	private String GeneratedDebitNotePDFformat1(String debitNoteNo, String compLoc, String payerShortName, Email email, ServletContext context) {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;

		String path = ConfigurationProps.exportFilesPath;
		// String path = "D//";

		List<Invoice> searchList = new ArrayList();
		DebitNoteBean objDebitNoteBean = objDebitNoteDAO.getDebitNoteForView(debitNoteNo);
		DebitNoteBean objDebitNoteVslVoyBean = objDebitNoteDAO.getVesselVoyageWithInvoice(objDebitNoteBean.getInvoiceNo());
		String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(debitNoteNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		objDebitNoteBean.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();
		List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();

		try {
			contr_slotmsg_list = objDebitNoteDAO.slotmessagedtlList(debitNoteNo);
		} catch (CustomException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		path = path + objDebitNoteVslVoyBean.getVesselvoyagelist().get(0).getVoyage() + "/" + payerShortName.trim() + "/" + debitNoteNo + "/";
		System.out.println("Usd PDF" + path);

		String payerId = objDebitNoteBean.getAccountHeadCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		Font font3 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 7);
		try {

			PdfWriter writer = null;

			writer = PdfWriter.getInstance(document, new FileOutputStream(path + debitNoteNo + ".pdf"));

			document.open();
			String path2 = ConfigurationProps.exportFilesPath;
			// String path2 = "D//";
			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			// table.addCell(new Paragraph("VAT Reg. No. : TRN100441908900003 \n",
			// font3));
			table.addCell(new Paragraph("DEBIT NOTE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getAcctHeadName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getPayerAddress(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Tel No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerTelNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Fax No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Email: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerEmail()), tableFont));
			// nestedaddLeft.addCell(new Paragraph("Vat Reg.No: - "
			// ,tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Debit Note No :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(debitNoteNo), tableFont));
			nestedAddRight.addCell(new Paragraph("Date :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getDebitNoteDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Reference. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVoyage()), tableFont));

			if (objDebitNoteVslVoyBean.getInvoiceNo() == null) {
				nestedAddRight.addCell(new Paragraph("Supplier code", tableFont));
				nestedAddRight.addCell(new Paragraph(": " + " ", tableFont));

			} else {
				nestedAddRight.addCell(new Paragraph("Supplier code", tableFont));
				nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getCustomerCode()), tableFont));
			}

			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.55f, 0.20f, 0.20f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("Amount-US$ " + "(" + objDebitNoteBean.getCurrencyCode() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("Amount- " + "(" + objDebitNoteBean.getCompanyCurrency() + ")", tableFont));

			PdfPCell cell2;
			PdfPCell cellSubject;
			// narration - subject - start
			Iterator<DebitNoteDetailBean> it = objDebitNoteBean.getDebittables().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				DebitNoteDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String narration = objDebitNoteBean.getNarration();
				std.append("Subject : " + narration + "\n\n\n");
				std.append("Sub Group Code : " + invoiceDtl.getSubGroupCode() + "\n");
				std.append(invoiceDtl.getSubGroupName() + "\n");
				std.append("Account Code:Â­ " + invoiceDtl.getDrdtlAccountHead() + "\n");
				std.append(invoiceDtl.getAccountHeadName() + "\n");
				std.append("Narration:Â­ " + invoiceDtl.getDtlNarration() + "\n");

				countDtl++;
			} // while close
				// narration - subject - end

			cellSubject = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			nestedTblHeader.addCell(cellSubject);

			StringBuffer stamtta = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc4 = objDebitNoteBean.getDebittables().iterator();
			int countDtls4 = 1;
			while (itsubacc4.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc4.next();
				// if (invoiceDtl1.getTotalTCAmount() > 0) {
				String acchead = invoiceDtl1.getAccountHeadName();
				int slno = countDtls4;
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtta.append("\n\n\n");
					} // serial num not empty
					if (slno != 1) {
						stamtta.append("\n\n");
					}
				} // acchead not empty
				stamtta.append(invoiceDtl1.getTcAmount());
				stamtta.append("\n ");
				// }

			} // while close

			StringBuffer stamttu = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc5 = objDebitNoteBean.getDebittables().iterator();
			int countDtls5 = 1;
			while (itsubacc5.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc5.next();
				// if (invoiceDtl1.getTotalTCAmount() > 0) {
				String acchead = invoiceDtl1.getAccountHeadName();
				int slno = countDtls5;
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamttu.append("\n\n\n");
					} // serial num not empty
					if (slno != 1) {
						stamttu.append("\n\n");
					}
				} // acchead not empty
				stamttu.append(invoiceDtl1.getBcAmount());
				stamttu.append("\n ");
				// }

			} // while close

			StringBuffer stamtttc = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc = objDebitNoteBean.getDebittables().iterator();
			int countDtls = 1;
			while (itsubacc.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc.next();
				if (invoiceDtl1.getTotalTCAmount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtttc.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtttc.append("\n\n");
						}
					} // acchead not empty
					stamtttc.append(invoiceDtl1.getTotalTCAmount());
					stamtttc.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamttbc = new StringBuffer();
			Iterator<DebitNoteDetailBean> it2 = objDebitNoteBean.getDebittables().iterator();
			while (it2.hasNext()) {
				DebitNoteDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTotalBCAmount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamttbc.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamttbc.append("\n\n");
						}
					} // acchead not empty
					stamttbc.append(invoiceDtl2.getTotalBCAmount());
					stamttbc.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;

			cell2 = new PdfPCell(new Paragraph(stamtta.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamttu.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("Exchange Rate         : " + objDebitNoteBean.getExchangeRate() + "                     						 Total", tableFont));

			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalTCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalBCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objDebitNoteBean.getTotalBCAmountInWords() + " \n" + objDebitNoteBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");

			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES, PLEASE NOTIFY WITHIN 10 DAYS FROM THE DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(1);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
			} else if ("INDIA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("SRILANKA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {


				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				// nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(),
				// tablenormal));
			}

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nestedForSignature.addCell(cell2);
			} else {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);
				nestedForSignature.addCell(cell2);
			}

			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.setTotalWidth(800);

			document.add(table);

			if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, contr_slotmsg_list);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		if (objDebitNoteBean.getInvoiceNo() != null && !"".equals(objDebitNoteBean.getInvoiceNo())) {
			// do nothing here..
		}
		/** End */

		final Email emailData = email;
		final String emailAttachment = path + debitNoteNo + ".pdf";

		return emailAttachment;
	}

	private String checkPayerForIndiaBankDetails(String debitNoteNo) {
		// TODO Auto-generated method stub
		return objDebitNoteDAO.checkPayerForIndiaBankDetails(debitNoteNo);
	}

	@Override
	public void sendMailPDF1(String invoiceValue, String compLoc, String selectedDropDown, Email dispemail, int seq) throws Exception {
		// ServletContext context = request.getServletContext();
		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;

		// String path = "/home/paragon/invoice/";
		String path = ConfigurationProps.invoiceFilesPath;
		 //String path = "/root/MARSA1/MARSALINER/GeneratedFiles/invoice/";
		// path = "/home/paragon-anandan/Downloads/Anandh/2017/invoice/";
		List<Invoice> searchList = new ArrayList();
		List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();
		Invoice invoice = invoicedao.printInvoice(invoiceValue, compLoc, "");
		searchList = invoicedao.printInvoiceList(invoiceValue, "");
		List<InvoiceServiceTAX> invtaxList = invoicedao.printInvoicetaxList(invoiceValue);

		bl_realted_flag = checkBLRelatedWithPayerCode(invoice.getPayerId());

		if (bl_realted_flag) {
		}

		billofLading = invoicedao.viewBL(invoice, "BL");

		String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(invoiceValue);

		invoice.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		contr_slotmsg_list = invoicedao.slotmessagedtlList(invoice, list);

		path = path + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

		System.out.println("Usd PDF" + path);

		String mloid = invoice.getCustomer();
		String payerid = invoice.getAgent();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
		try {
			String imagePath = "https://80.227.247.14:8041/MARSALINER";
			PdfWriter writer = null;
			if (selectedDropDown.trim().equalsIgnoreCase("BOTH")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTH.pdf"));

			} else if (selectedDropDown.trim().equalsIgnoreCase("USD")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "USD.pdf"));
			} else if (selectedDropDown.trim().equalsIgnoreCase("LOCAL")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "LOCAL.pdf"));
			}

			document.open();

			String path2 = ConfigurationProps.invoiceFilesPath;
			if ("DUBAI".equals(invoice.getLocationName())) {
				String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(invoice.getLocationName())) {
				// String logoImage =
				// context.getRealPath("/MARSALINER/img/marsalogo.png");
				String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(invoice.getLocationName())) {
				// String logoImage =
				// context.getRealPath("/MARSALINER/img/marsalogo.png");
				String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(invoice.getLocationName())) {
				// String logoImage =
				// context.getRealPath("/MARSALINER/img/America_logo.jpg");
				String logoImage = imagePath + "/MARSALINER/img/America_logo.jpg";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(95f);

			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0001".equals(invoice.getLocationId())) {
				table.addCell(new Paragraph(" VAT Reg. No. : TRN100441908900003"));
			} else {
				table.addCell("\n");
			}

			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0001".equals(invoice.getLocationId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);
			if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
				nestedadd.addCell(new Paragraph(invoice.getCoBean(), tableFont));
			}
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAgent()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAddress1()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAddress2()), tableFont));
			/*
			 * if (!"".equals(invoice.getAddress3()) && invoice.getAddress3() !=
			 * null) { nestedadd.addCell(new Paragraph(invoice.getAddress3(),
			 * tableFont)); }
			 */
			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(invoice.getOfficeTelephone()), tableFont));
			if (!CommonUtil.returnEmptyForNull(billofLading.getShipment()).isEmpty()) {
				nestedadd.addCell(new Paragraph("Shipment Terms :" + billofLading.getShipment(), tableFont));
			} else {
				nestedadd.addCell(new Paragraph("Shipment Terms :FI/FO", tableFont));
			}

			if (!CommonUtil.returnEmptyForNull(billofLading.getCreditDays()).isEmpty()) {
				if ("SINGAPORE".equals(invoice.getLocationName())) {
					nestedadd.addCell(new Paragraph("Business Terms : ", tableFont));
				} else {
					nestedadd.addCell(new Paragraph("Business Terms : " + billofLading.getCreditDays() + " days", tableFont));
				}
			}

			if ("Y".equalsIgnoreCase(invoice.getVatTax())) {

				if (invoice.getTaxNo() != null && !"null".equalsIgnoreCase(invoice.getTaxNo()))
					nestedadd.addCell(new Paragraph("VAT Reg. No.      : " + invoice.getTaxNo(), tableFont));
				else
					nestedadd.addCell(new Paragraph("VAT Reg. No.      : - ", tableFont));
			}
			nestedadd.addCell(new Paragraph("", tableFont));

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);

			/* Code added for LPO on 26.6.15 */
			/*
			 * if (invoice.getLpoFlag().equalsIgnoreCase("Y") &&
			 * !invoice.getLpoFlag().isEmpty()) { nested22.addCell(new
			 * Paragraph("LPO No", tableFont)); nested22.addCell(new Paragraph(
			 * ": " + invoice.getLpo(), tableFont)); }
			 */
			/* End */

			/*
			 * if (payerid.equals("BA0140") || mloid.equals("ML3329") ||
			 * mloid.equals("BA0140") || payerid.equals("ML3329")) {
			 * 
			 * nested22.addCell(new Paragraph("Wo. No", tableFont));
			 * nested22.addCell(new Paragraph(": " + invoice.getWonum(),
			 * tableFont));
			 * 
			 * }
			 */

			// 23-12-2016
			nested22.addCell(new Paragraph("Customer", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getCustomer(), tableFont));

			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getInvoiceno(), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getInvoiceDate(), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVessel()), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVoyage()), tableFont));

			nested22.addCell(new Paragraph("Sailing Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getSailingdate(), tableFont));

			nested22.addCell(new Paragraph("B/L No", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getBlno(), tableFont));

			if (invoice.getWoNo() != null && !invoice.getWoNo().isEmpty()) {
				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getWoNo()), tableFont));
			}
			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");

			PdfPTable nested3 = null;
			PdfPCell cell2;
			int ks = 0;

			if (selectedDropDown.trim().equalsIgnoreCase("BOTH")) {

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {

					float[] width2 = { 0.47f, 0.10f, 0.08f, 0.08f, 0.11f, 0.11f };
					nested3 = new PdfPTable(width2);
					nested3.addCell(new Paragraph("Description	of Charges", tableFont));
					nested3.addCell(new Paragraph("VAT ( % )", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-US$", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-" + invoice.getCurrency(), tableFont));

					nested3.addCell(new Paragraph("Amount-US$", tableFont));
					nested3.addCell(new Paragraph("Amount-" + invoice.getCurrency(), tableFont));

					Iterator it = searchList.iterator();
					StringBuffer std = new StringBuffer();
					while (it.hasNext()) {
						Invoice invoice0 = (Invoice) it.next();
						String acchead = invoice0.getAccountHead();

						int slno = invoice0.getSlNo();

						String pol = invoice0.getPol();

						if (!"".equals(acchead) && acchead != null) {
							if (slno != 1) {

								std.append("\n\n");

							} // serial num not empty
							std.append(invoice0.getAccountHead() + " ");

						} // acchead not empty

						if (!"".equals(pol) && pol != null) {
							std.append(invoice0.getPol() + " - " + invoice0.getPod());

						}
						std.append("\n " + invoice0.getVoyageIdwithhdr());

					} // while close
					cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

					// cell2.setFixedHeight(270f);

					nested3.addCell(cell2);

					StringBuffer stamtvat1 = new StringBuffer();
					Iterator itsvat1 = searchList.iterator();
					while (itsvat1.hasNext()) {
						Invoice invoice1 = (Invoice) itsvat1.next();

						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamtvat1.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamtvat1.append("\n\n");

							}
						} // acchead not empty
						stamtvat1.append(invoice1.getVatCode().trim());
						stamtvat1.append("\n");

					} // while close

					cell2 = new PdfPCell(new Paragraph(stamtvat1.toString(), tablenormal));

					// cell2.setFixedHeight(270f);

					nested3.addCell(cell2);

					StringBuffer stamtvat2 = new StringBuffer();
					Iterator itsvat2 = searchList.iterator();
					while (itsvat2.hasNext()) {
						Invoice invoice1 = (Invoice) itsvat2.next();

						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamtvat2.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamtvat2.append("\n\n");

							}
						} // acchead not empty
						stamtvat2.append(invoice1.getVatUsd());
						stamtvat2.append("\n ");

					} // while close

					StringBuffer stamtvat3 = new StringBuffer();
					Iterator itsvat3 = searchList.iterator();
					while (itsvat3.hasNext()) {
						Invoice invoice1 = (Invoice) itsvat3.next();

						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamtvat3.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamtvat3.append("\n\n");

							}
						} // acchead not empty
						stamtvat3.append(invoice1.getVatAed());
						stamtvat3.append("\n ");

					} // while close

					StringBuffer stamt = new StringBuffer();
					Iterator its = searchList.iterator();
					while (its.hasNext()) {
						Invoice invoice1 = (Invoice) its.next();

						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamt.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamt.append("\n\n");

							}
						} // acchead not empty
						stamt.append(invoice1.getAmountusd());
						stamt.append("\n ");

					} // while close

					StringBuffer stamtl = new StringBuffer();
					Iterator it2 = searchList.iterator();
					while (it2.hasNext()) {
						Invoice invoice2 = (Invoice) it2.next();

						String acchead = invoice2.getAccountHead();
						int slno = invoice2.getSlNo();
						String pol = invoice2.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamtl.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamtl.append("\n\n");

							}
						} // acchead not empty
						stamtl.append(invoice2.getAmountaed());
						stamtl.append("\n");

					} // while close
					ks = Element.ALIGN_RIGHT;

					cell2 = new PdfPCell(new Paragraph(stamtvat2.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(stamtvat3.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);

					cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);

					if (invtaxList.size() > 0) {
						PdfPCell cell32;
						Iterator itt = invtaxList.iterator();
						StringBuffer std2 = new StringBuffer();
						while (itt.hasNext()) {
							InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
							String acchead = invoice0.getInvTaxAC();
							std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
							if ("SERVICE TAX PAYABLE".equals(acchead)) {
								std2.append("" + acchead + " @12%\n");

							}
							if ("EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @2%\n");

							}
							if ("HIGHER EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @1%\n");

							}

						} // while close
						cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
						cell32.setBorderWidthTop(0);
						cell32.setFixedHeight(30f);
						cell32.setBorderColorTop(Color.WHITE);

						nested3.addCell(cell32);
						StringBuffer stamt3 = new StringBuffer();
						Iterator it3s = invtaxList.iterator();
						while (it3s.hasNext()) {
							InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

							stamt3.append(invoice1.getStrinvTaxUSD());
							stamt3.append("\n ");

						} // while close

						StringBuffer stamt2 = new StringBuffer();
						Iterator it23 = invtaxList.iterator();
						while (it23.hasNext()) {
							InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

							stamt2.append(invoice2.getStrinvTaxLocal());
							stamt2.append("\n");

						} // while close
						int ks2 = Element.ALIGN_RIGHT;
						cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
						// cell32.setFixedHeight(25f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);
						cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
						// cell32.setFixedHeight(25f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);

					}
					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total VAT                                           						    ", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount                                        						    ", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSDwithVat(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAEDwithVat(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					/* Tax End */

				} else {
					float[] width2 = { 0.7f, 0.15f, 0.15f };
					nested3 = new PdfPTable(width2);
					nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
					nested3.addCell(new Paragraph(" Amount-US$", tableFont));
					nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

					Iterator it = searchList.iterator();
					StringBuffer std = new StringBuffer();
					while (it.hasNext()) {
						Invoice invoice0 = (Invoice) it.next();
						String acchead = invoice0.getAccountHead();

						int slno = invoice0.getSlNo();

						String pol = invoice0.getPol();

						if (!"".equals(acchead) && acchead != null) {
							if (slno != 1) {

								std.append("\n\n");

							} // serial num not empty
							std.append(invoice0.getAccountHead() + " ");

						} // acchead not empty

						if (!"".equals(pol) && pol != null) {
							std.append(invoice0.getPol() + " - " + invoice0.getPod());

						}
						std.append("\n " + invoice0.getVoyageIdwithhdr());

					} // while close
					cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

					// cell2.setFixedHeight(270f);

					nested3.addCell(cell2);
					StringBuffer stamt = new StringBuffer();
					Iterator its = searchList.iterator();
					while (its.hasNext()) {
						Invoice invoice1 = (Invoice) its.next();

						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamt.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamt.append("\n\n");

							}
						} // acchead not empty
						stamt.append(invoice1.getAmountusd());
						stamt.append("\n ");

					} // while close

					StringBuffer stamtl = new StringBuffer();
					Iterator it2 = searchList.iterator();
					while (it2.hasNext()) {
						Invoice invoice2 = (Invoice) it2.next();

						String acchead = invoice2.getAccountHead();
						int slno = invoice2.getSlNo();
						String pol = invoice2.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								stamtl.append("\n");

							} // serial num not empty
							if (slno != 1) {
								stamtl.append("\n\n");

							}
						} // acchead not empty
						stamtl.append(invoice2.getAmountaed());
						stamtl.append("\n");

					} // while close
					ks = Element.ALIGN_RIGHT;
					cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);

					if (invtaxList.size() > 0) {
						PdfPCell cell32;
						Iterator itt = invtaxList.iterator();
						StringBuffer std2 = new StringBuffer();
						while (itt.hasNext()) {
							InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
							String acchead = invoice0.getInvTaxAC();
							std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
							if ("SERVICE TAX PAYABLE".equals(acchead)) {
								std2.append("" + acchead + " @12%\n");

							}
							if ("EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @2%\n");

							}
							if ("HIGHER EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @1%\n");

							}

						} // while close
						cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
						cell32.setBorderWidthTop(0);
						cell32.setFixedHeight(30f);
						cell32.setBorderColorTop(Color.WHITE);

						nested3.addCell(cell32);
						StringBuffer stamt3 = new StringBuffer();
						Iterator it3s = invtaxList.iterator();
						while (it3s.hasNext()) {
							InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

							stamt3.append(invoice1.getStrinvTaxUSD());
							stamt3.append("\n ");

						} // while close

						StringBuffer stamt2 = new StringBuffer();
						Iterator it23 = invtaxList.iterator();
						while (it23.hasNext()) {
							InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

							stamt2.append(invoice2.getStrinvTaxLocal());
							stamt2.append("\n");

						} // while close
						int ks2 = Element.ALIGN_RIGHT;
						cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
						cell32.setFixedHeight(30f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);
						cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
						cell32.setFixedHeight(30f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);

					}
					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					if (invoice.getSector().equals("Y")) {

						nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100) + "", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "",
								tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalAED()) + ((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100)) + "",
								tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}

					/* Tax */

					if (invoice.getsTax() != null && invoice.getsTax().equals("Y")) {

						nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*SBC Tax Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*KKC Tax Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}

					/* Tax End */

				}
			} else if (selectedDropDown.trim().equalsIgnoreCase("USD")) {

				float[] width2 = { 0.7f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-US$", tableFont));

				Iterator it = searchList.iterator();
				StringBuffer std = new StringBuffer();
				while (it.hasNext()) {

					Invoice invoice0 = (Invoice) it.next();
					String acchead = invoice0.getAccountHead();

					int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						if (slno != 1) {

							std.append("\n\n");

						} // serial num not empty
						std.append(invoice0.getAccountHead() + " ");

					} // acchead not empty

					if (!"".equals(pol) && pol != null) {
						std.append(invoice0.getPol() + " - " + invoice0.getPod());

					}
					std.append("\n " + invoice0.getVoyageIdwithhdr());

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				// cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = searchList.iterator();
				while (its.hasNext()) {
					Invoice invoice1 = (Invoice) its.next();

					String acchead = invoice1.getAccountHead();
					int slno = invoice1.getSlNo();
					String pol = invoice1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");

						}
					} // acchead not empty
					stamt.append(invoice1.getAmountusd());
					stamt.append("\n ");

				}
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				// cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();

					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					}
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if (invoice.getSector().equals("Y")) {

					nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

				/* Tax Usd */

				if (invoice.getsTax() != null && invoice.getsTax().equals("Y")) {

					nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("*SBC Payable@ 0.15%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("*KKC Payable@ 0.15%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

			} else if (selectedDropDown.trim().equalsIgnoreCase("LOCAL")) {

				float[] width2 = { 0.7f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

				Iterator it = searchList.iterator();
				StringBuffer std = new StringBuffer();
				while (it.hasNext()) {

					Invoice invoice0 = (Invoice) it.next();
					String acchead = invoice0.getAccountHead();

					int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						if (slno != 1) {

							std.append("\n\n");

						} // serial num not empty
						std.append(invoice0.getAccountHead() + " ");

					} // acchead not empty

					if (!"".equals(pol) && pol != null) {
						std.append(invoice0.getPol() + " - " + invoice0.getPod());

					}
					std.append("\n " + invoice0.getVoyageIdwithhdr());

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				// cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = searchList.iterator();
				while (its.hasNext()) {
					Invoice invoice1 = (Invoice) its.next();

					String acchead = invoice1.getAccountHead();
					int slno = invoice1.getSlNo();
					String pol = invoice1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n");

						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");

						}
					} // acchead not empty
					stamt.append(invoice1.getAmountaed());
					stamt.append("\n ");

				}
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				// cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();

					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					}
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if (invoice.getSector().equals("Y")) {

					nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalAED()) + ((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100)) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

				if (invoice.getsTax() != null) {
					if (invoice.getsTax().equals("Y")) {

						nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*SBC Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*KKC Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}
				}

			}

			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. ", tableFont));

			table.addCell(new Paragraph(invoice.getUsdwords() + " \n", tablenormal));
			if (!invoice.getUsdwords().equals(invoice.getAedwords())) {
				table.addCell(new Paragraph(invoice.getAedwords() + " \n", tablenormal));
			}
			// table.addCell("\n");
			String note11 = "Note:- ";
			String note12 = " 1. ";
			String note13 = "In case of any discrepancies, please notify within 10 days from date of receipt";
			String note = "";
			if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
				note = note11 + note12 + note13;
			} else {
				note = note11 + note13;
			}
			table.addCell(new Paragraph(note, tableFont));

			// table.addCell(getCell(new Paragraph("For "+
			// invoice.getCompanyName() , tableFont) , PdfPCell.ALIGN_RIGHT));
			// table.addCell(getCell(new Paragraph( invoice.getInvCreatedUser()
			// , tableFont) , PdfPCell.ALIGN_RIGHT));
			table.addCell("\n");

			if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
				if (CommonUtil.returnEmptyForNull(invoice.getPodChk()).matches(
						"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")
						&& (invoice.getsTaxAmountUsd() == null || invoice.getsTaxAmountUsd() == "" || invoice.getsTaxAmount() == null || invoice.getsTaxAmount() == "")) {
					table.addCell("\n");
					table.addCell(new Paragraph(
							"Note:- 2. \"With reference to Service tax notification  1/2/3-2017-Service tax,  dated 12  January  2017. Non Payment of Service tax liability @4.5% applicable on Import  freights including interest, penalty, if any will be solely borne by the customer  or by their authorized Agents in India under their registered Indian service tax\".",
							tableFont));
					table.addCell("\n");
					table.addCell("\n");
				}
			}

			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);
			table.addCell(new Paragraph("Bank Details :", fontk));

			float[] width3 = { 0.7f, 0.15f, 0.15f };
			int haligment32 = Element.ALIGN_CENTER;
			float[] width4 = { 0.2f, 0.3f, 0.2f };
			PdfPTable nested41 = new PdfPTable(width3);

			PdfPCell cell11;
			PdfPCell cell12;
			PdfPCell cell13;
			PdfPCell cell14;
			PdfPCell cell15;
			PdfPCell cell16;
			PdfPCell cell17;
			PdfPCell cell18;
			PdfPCell cell19;
			PdfPCell cell10;

			StringBuffer st1 = new StringBuffer();
			StringBuffer st3 = new StringBuffer();
			StringBuffer st5 = new StringBuffer();

			if ("C0004".equalsIgnoreCase(payer_For_India_Bank_Details)) {

				if ((invoice.getVessel().equalsIgnoreCase("BMS LIBRA") || invoice.getVessel().equalsIgnoreCase("BMS VIRGO")) && (invoice.getSectorCode().equalsIgnoreCase("WEX"))) {
				}

				else {


				}

			} else if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {

				float[] width5 = { 0.1f };
				PdfPTable nested4 = new PdfPTable(width5);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				table.addCell(nested4);

			} else if ("C0007".equalsIgnoreCase(payer_For_India_Bank_Details)) {
			} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				PdfPTable nested4 = new PdfPTable(width4);
				nested4 = new PdfPTable(width4);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("Emirates NBD PJSC\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("EBILAEAD\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("1025810767502\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("AE320260001025810767502\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("1015810767501 \n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("AE240260001015810767501 \n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);

			}

			else if ("C0003".equalsIgnoreCase(payer_For_India_Bank_Details)) {

			}

			else if ("SINGAPORE".equals(invoice.getLocationName())) {

			}

			else if ("MUMBAI".equals(invoice.getLocationName())) {

				// , SERVICE TAX NO : AAJCS7502DST001
			} else if ("AMERICA".equals(invoice.getLocationName())) {


			}

			if (!"C0001".equalsIgnoreCase(payer_For_India_Bank_Details) || !"DUBAI".equals(invoice.getLocationName())) {
				table.addCell(new Paragraph(st1.toString(), tablenormal));
			}

			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));

			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();

			if ("C0004".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				st2.append(" A-6-2, 6th Floor, South Tower (Tower A), BBT One The Towers, LebuhBatuNilam 1,\n Bandar Bukit Tinggi, 41200 Klang. Selangor Darul Ehsan.\n");
				st2.append("Tel.: +603-3325 2501 FAX: +603-3325 2502 e-mail : support@paragondynamics.in\n");
			} else {
				st2.append(invoice.getFooteraddr() + "\n");
				st2.append("Tel.:" + invoice.getFooterphno() + " FAX:" + invoice.getFooterfaxno() + " e-mail :" + invoice.getFootermail().toLowerCase() + "\n");
			}

			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			table.addCell(nested5);
			table.setTotalWidth(800);

			document.add(table);

			document.newPage();

			if (bl_realted_flag) {

				document = generatebldoc2(document, billofLading, invoice, path2, payer_For_India_Bank_Details);

				document = generatetermsString(document, tableFont);
			}
			if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, contr_slotmsg_list);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}

		document.close();

		final String emailAttachment = path + invoiceValue + selectedDropDown.trim().toUpperCase() + ".pdf";
		final int emailSeq = seq;

		MailUtility.sendMail(dispemail, emailAttachment);

	}

	@Override
	public boolean checkBLRelatedWithPayerCode(String payerId) {

		boolean chk_bl_related = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceQueryUtil.CHECK_BL_RELATED_WITH_PAYER_CODE, new Object[] { payerId });
			if (!rows.isEmpty())
				chk_bl_related = true;
		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return chk_bl_related;
	}


	@Override
	public boolean bulkMailCheck1(List<DisputeCorrectionBean> objSOACustomerBeanlist) {
		
		String userId = "M001";	

		try {
			
			Email email = new Email();
			
			String sPayerMailId = null;
			
			if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP002")) {
				sPayerMailId = "operations@paragondynamics.in";
				
			}else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP013")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP016")) {
				sPayerMailId = "appsupport@marsaocean.com";					
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP003")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP015")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP022")) {
				sPayerMailId = "appsupport@marsaocean.com";
			}else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP023")) {
				sPayerMailId = "appsupport@marsaocean.com ";
			}else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP008")) {
				sPayerMailId = "appsupport@marsaocean.com";
			} else {
				sPayerMailId = "support@paragondynamics.in";
			}
			
			String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userId }, String.class);

			//from Mail
			String path = ConfigurationProps.exportFilesPath;
			path += "/" + objSOACustomerBeanlist.get(0).getPayerCode();
			String sFromAddress = emailEmp;
			email.setFromEmailAddress(sFromAddress);

			//CC Mail
//			String ccMail = null;
//			ccMail = "support@paragondynamics.in";
			String ccMail = "appsupport@marsaocean.com";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			
			//subject
			email.setSubject("DISPUTE CORRECTION");
			
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP002")) {
				sb.append("<div>Dear Operation Team,</div><br><br>");
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP013")) {
				sb.append("<div>Dear Pricing Team,</div><br><br>");
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP016")) {
				sb.append("<div>Dear Billing Team,</div><br><br>");
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP003")) {
				sb.append("<div>Dear CSR Team,</div><br><br>");
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP015")) {
				sb.append("<div>Dear Trade Team,</div><br><br>");
			} else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP022")) {
				sb.append("<div>Dear Tender Team,</div><br><br>");
			}else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP023")) {
					sb.append("<div>Dear RED SEA Team,</div><br><br>");
			}else if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP008")) {
					sb.append("<div>Dear Sales Team,</div><br><br>");
			} else {
				sb.append("<div>Dear Team,</div><br><br>");
			}

			sb.append("<div style=\"width:100%\"> Please respond and close the dispute immediately." + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");

			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Customer</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Payer</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction No</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction Date</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Total Amount</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Pol</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pod</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">AgeIn Days</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pending Days</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Dispute Created by</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Query</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");
			
			
			
			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "";
			String mailtoSrilanka = "";	
			
			
			
			//iteration Procress
			for(DisputeCorrectionBean objSOACustomerBean : objSOACustomerBeanlist){				
				String url = "";
				String url1 = "";		
				
				Integer count=jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId_count, new Object[] { objSOACustomerBean.getTransactionNo() }, Integer.class);
				
				if(count > 1){
					String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.dispute_get_one, new Object[] { objSOACustomerBean.getTransactionNo() }, String.class);					
					url = "https://80.227.247.14:8041/MARSALINER/#/transaction/approvals/disputeCorrection/Edit/"+disputeId;	
					
				}else if(count == 1){
					String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId, new Object[] { objSOACustomerBean.getTransactionNo() }, String.class);					
					url = "https://80.227.247.14:8041/MARSALINER/#/transaction/approvals/disputeCorrection/Edit/"+disputeId;	
				}
				
							

				String sailingDate = null;
				if (objSOACustomerBean.getSailingDate() == null) {

					sailingDate = " ";
				} else {
					sailingDate = objSOACustomerBean.getSailingDate();
				}

				String voyageCode = null;
				if (objSOACustomerBean.getVoyageCode() == null) {
					voyageCode = "";
				} else {
					voyageCode = objSOACustomerBean.getVoyageCode();
				}
				String pol = null;
				if (objSOACustomerBean.getPol() == null) {
					pol = "";
				} else {
					pol = objSOACustomerBean.getPol();

					if (objSOACustomerBeanlist.get(0).getDepartment().equalsIgnoreCase("DP002")) {
						if ((mailtoSrilanka == null || mailtoSrilanka.isEmpty() || mailtoSrilanka.equalsIgnoreCase("")) && (pol.equalsIgnoreCase("SAGT") || pol.equalsIgnoreCase("CICT") || pol.equalsIgnoreCase("JCT"))) {
							mailtoSrilanka = ", cs@gfslanka.com, marketing@gfslanka.com, azad@gfslanka.com";
							sPayerMailId += mailtoSrilanka;
						}
						String polemail ="";
						try{
							polemail = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.get_port_based_ops_mailId, new Object[] { pol }, String.class);	
						}catch(Exception e){
							e.printStackTrace();
							polemail = "";
						}
						sPayerMailId =sPayerMailId +","+polemail;
					}
				}
				String pod = null;
				if (objSOACustomerBean.getPod() == null) {
					pod = "";
				} else {
					pod = objSOACustomerBean.getPod();
				}				

				
				sb.append("<tr>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getCustomer() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getPayer() + "</td>");	
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><a style=\"text-decoration:none; color: blue;\" href=\""+url+"\"> <span class=tool-tip-span font-blue>" + objSOACustomerBean.getTransactionNo() + "</span></a></td>");				
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getTransactionDate() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getBcAmount() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyageCode + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pol + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pod + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + sailingDate + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getAgeInDays() + "</td>");
                sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getPendingDays() + "</td>");
                sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objSOACustomerBean.getCreatedby() + "</td>");
				sb.append("<td style=\"padding: 10px;font-size: 14px;color: #000;\">" + objSOACustomerBean.getQuery() + "</td>");
				sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
				sb.append("</tr>");
				
				
				
			}

			
			//To Mail
			String[] toEmailIds = sPayerMailId.split(",");
			email.setToEmailAddress(toEmailIds);
			
			
			sb.append("</tbody>");
			trTag = trTag + sTrHtml;

			sb.append(trTag);

			

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userId }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			

			
			MailUtility.sendMail(email, "");

			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}
	
	private String GeneratedDebitNotePDFformat2(String debitNoteNo, String compLoc, String payerShortName, Email email) {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;
		
		String live_url = "https://80.227.247.14:8041/MARSALINER";

		String path = ConfigurationProps.exportFilesPath;
		// String path = "D//";

		List<Invoice> searchList = new ArrayList();
		DebitNoteBean objDebitNoteBean = objDebitNoteDAO.getDebitNoteForView(debitNoteNo);
		DebitNoteBean objDebitNoteVslVoyBean = objDebitNoteDAO.getVesselVoyageWithInvoice(objDebitNoteBean.getInvoiceNo());
		String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(debitNoteNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		objDebitNoteBean.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();
		List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();

		try {
			contr_slotmsg_list = objDebitNoteDAO.slotmessagedtlList(debitNoteNo);
		} catch (CustomException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		path = path + objDebitNoteVslVoyBean.getVesselvoyagelist().get(0).getVoyage() + "/" + payerShortName.trim() + "/" + debitNoteNo + "/";
		System.out.println("Usd PDF" + path);

		String payerId = objDebitNoteBean.getAccountHeadCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		Font font3 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 7);
		try {

			PdfWriter writer = null;

			writer = PdfWriter.getInstance(document, new FileOutputStream(path + debitNoteNo + ".pdf"));

			document.open();
			String path2 = ConfigurationProps.exportFilesPath;
			// String path2 = "D//";
			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageDubai = "live_url" +"/MARSALINER/img/marsalogo.png";
				Image img = Image.getInstance(logoImageDubai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageMumbai = "live_url" + "/MARSALINER/img/marsalogo.png";
				Image img = Image.getInstance(logoImageMumbai);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageSingapore = "live_url" + "/MARSALINER/img/marsalogo.png";
				Image img = Image.getInstance(logoImageSingapore);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(objDebitNoteBean.getCompanyLocation())) {
				String logoImageAmerica = "live_url"+"/MARSALINER/img/America_logo.jpg";
				Image img = Image.getInstance(logoImageAmerica);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			// table.addCell(new Paragraph("VAT Reg. No. : 100058440700003 \n",
			// font3));
			table.addCell(new Paragraph("DEBIT NOTE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);

			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getAcctHeadName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(objDebitNoteBean.getPayerAddress(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Tel No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerTelNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Fax No: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Email: " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getPayerEmail()), tableFont));
			// nestedaddLeft.addCell(new Paragraph("Vat Reg.No: - "
			// ,tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Debit Note No :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(debitNoteNo), tableFont));
			nestedAddRight.addCell(new Paragraph("Date :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteBean.getDebitNoteDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Reference. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel :", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getVoyage()), tableFont));

			if (objDebitNoteVslVoyBean.getInvoiceNo() == null) {
				nestedAddRight.addCell(new Paragraph("Supplier code", tableFont));
				nestedAddRight.addCell(new Paragraph(": " + " ", tableFont));

			} else {
				nestedAddRight.addCell(new Paragraph("Supplier code", tableFont));
				nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objDebitNoteVslVoyBean.getCustomerCode()), tableFont));
			}

			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");

			float[] widthDtl = { 0.55f, 0.20f, 0.20f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("Amount-US$ " + "(" + objDebitNoteBean.getCurrencyCode() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("Amount- " + "(" + objDebitNoteBean.getCompanyCurrency() + ")", tableFont));

			PdfPCell cell2;
			PdfPCell cellSubject;
			// narration - subject - start
			Iterator<DebitNoteDetailBean> it = objDebitNoteBean.getDebittables().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				DebitNoteDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String narration = objDebitNoteBean.getNarration();
				std.append("Subject : " + narration + "\n\n\n");
				std.append("Sub Group Code : " + invoiceDtl.getSubGroupCode() + "\n");
				std.append(invoiceDtl.getSubGroupName() + "\n");
				std.append("Account Code:Â­ " + invoiceDtl.getDrdtlAccountHead() + "\n");
				std.append(invoiceDtl.getAccountHeadName() + "\n");
				std.append("Narration:Â­ " + invoiceDtl.getDtlNarration() + "\n");

				countDtl++;
			} // while close
				// narration - subject - end

			cellSubject = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			nestedTblHeader.addCell(cellSubject);

			StringBuffer stamtta = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc4 = objDebitNoteBean.getDebittables().iterator();
			int countDtls4 = 1;
			while (itsubacc4.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc4.next();
				// if (invoiceDtl1.getTotalTCAmount() > 0) {
				String acchead = invoiceDtl1.getAccountHeadName();
				int slno = countDtls4;
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtta.append("\n\n\n");
					} // serial num not empty
					if (slno != 1) {
						stamtta.append("\n\n");
					}
				} // acchead not empty
				stamtta.append(invoiceDtl1.getTcAmount());
				stamtta.append("\n ");
				// }

			} // while close

			StringBuffer stamttu = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc5 = objDebitNoteBean.getDebittables().iterator();
			int countDtls5 = 1;
			while (itsubacc5.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc5.next();
				// if (invoiceDtl1.getTotalTCAmount() > 0) {
				String acchead = invoiceDtl1.getAccountHeadName();
				int slno = countDtls5;
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamttu.append("\n\n\n");
					} // serial num not empty
					if (slno != 1) {
						stamttu.append("\n\n");
					}
				} // acchead not empty
				stamttu.append(invoiceDtl1.getBcAmount());
				stamttu.append("\n ");
				// }

			} // while close

			StringBuffer stamtttc = new StringBuffer();
			Iterator<DebitNoteDetailBean> itsubacc = objDebitNoteBean.getDebittables().iterator();
			int countDtls = 1;
			while (itsubacc.hasNext()) {
				DebitNoteDetailBean invoiceDtl1 = itsubacc.next();
				if (invoiceDtl1.getTotalTCAmount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtttc.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtttc.append("\n\n");
						}
					} // acchead not empty
					stamtttc.append(invoiceDtl1.getTotalTCAmount());
					stamtttc.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamttbc = new StringBuffer();
			Iterator<DebitNoteDetailBean> it2 = objDebitNoteBean.getDebittables().iterator();
			while (it2.hasNext()) {
				DebitNoteDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTotalBCAmount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamttbc.append("\n\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamttbc.append("\n\n");
						}
					} // acchead not empty
					stamttbc.append(invoiceDtl2.getTotalBCAmount());
					stamttbc.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;

			cell2 = new PdfPCell(new Paragraph(stamtta.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamttu.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("Exchange Rate         : " + objDebitNoteBean.getExchangeRate() + "                     						 Total", tableFont));

			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalTCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objDebitNoteBean.getTotalBCAmount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);

			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objDebitNoteBean.getTotalBCAmountInWords() + " \n" + objDebitNoteBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");

			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES, PLEASE NOTIFY WITHIN 10 DAYS FROM THE DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(1);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
			} else if ("INDIA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("MUMBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else if ("SRILANKA".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
			} else {


				nestedBankDtlsDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				// nestedBankDtlsDubai.addCell(new Paragraph(st11.toString(),
				// tablenormal));
			}

			if ("SINGAPORE".equals(objDebitNoteBean.getCompanyLocation())) {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nestedForSignature.addCell(cell2);
			} else {
				cell2 = new PdfPCell(new Paragraph("FOR " + objDebitNoteBean.getCompanyName() + "\n\n\n\n" + objDebitNoteBean.getCreatedUser(), tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);
				nestedForSignature.addCell(cell2);
			}

			if ("DUBAI".equals(objDebitNoteBean.getCompanyLocation())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
			}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.setTotalWidth(800);

			document.add(table);

			if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, contr_slotmsg_list);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		if (objDebitNoteBean.getInvoiceNo() != null && !"".equals(objDebitNoteBean.getInvoiceNo())) {
			// do nothing here..
		}
		/** End */

		final Email emailData = email;
		final String emailAttachment = path + debitNoteNo + ".pdf";

		return emailAttachment;
	}

	@Override
	public String getWeekdays() {
		
		String weekDay = null;
		
		try{
			
			weekDay = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.get_week_days, new Object[] {  }, String.class);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return weekDay;
	}
	

	@Override
	public void insertFiles(String id, String filename, String path) {
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DisputeCorrectionQueryUtil.INSERT_FILES, new Object[] { id, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	
	public List<QuotationFileBean> fetchFileName(String id) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		List<DisputeCorrectionBean> files = new ArrayList<>();
		try {

			String filepath = ConfigurationProps.exportFilesPath + "/" +id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" +id);
						bean.setDisputeCode(id);
						quotCharges.add(bean);

					}
				}
			}

			

		
			
		/*
			jdbcTemplate = new JdbcTemplate(dataSource);
			files = jdbcTemplate.query(DisputeCorrectionQueryUtil.getDisputeFilePath, new Object[]{id},new BeanPropertyRowMapper<DisputeCorrectionBean>(DisputeCorrectionBean.class));
			if(files != null)
			{
				
				for(int i=0;i<files.size();i++)
				{
					
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilepath(files.get(i).getDisputepath() + "/" +files.get(i).getFilename());
						bean.setFilename(files.get(i).getFilename());
						bean.setDisputeCode(id);
						quotCharges.add(bean);

					}
				}*/
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

		@Override
	public List<SelectivityBean> caNumList() {
		List<SelectivityBean> caNumList = new ArrayList<>();

		try {

			caNumList = jdbcTemplate.query(DisputeCorrectionQueryUtil.CA_NUM_List, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return caNumList;
	}
	
	
	
	

}