package com.feedertech.salesmktg.pricing.invoiceDelayReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InvoiceDelayReportDAOImpl implements InvoiceDelayReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> getExcelList(InvoiceDelayReportBean oneOffBean) {

		List<Map<String, Object>> rows = new ArrayList<>();
		String query = "";
		String whereCond = "";
		try {
			String pol="",pod="";
			
			
			if (!"".equals(oneOffBean.getVesselId()) && oneOffBean.getVesselId() != null) {
				whereCond = whereCond + " and q.vessel in ('" + oneOffBean.getVesselId() + "')";
			}
			if (!"".equals(oneOffBean.getVoyageNo()) && oneOffBean.getVoyageNo() != null) {
				whereCond = whereCond + " and q.voyage in ('" + oneOffBean.getVoyageNo() + "')";
			}
			if (!"".equals(oneOffBean.getPol()) && oneOffBean.getPol() != null) {
				String[] poll = oneOffBean.getPol().split("-");
				pol = poll[1];
				
				whereCond = whereCond + " and qpp.pol in ('" + pol + "')";
			}
			if (!"".equals(oneOffBean.getPod()) && oneOffBean.getPod() != null) {
				String[] podd = oneOffBean.getPod().split("-");
				pod = podd[1];
				whereCond = whereCond + " and qpp.pod in ('" + pod + "')";
			}
			if (!"".equals(oneOffBean.getMlo()) && oneOffBean.getMlo() != null) {
				whereCond = whereCond + " and q.mlo_id in ('" + oneOffBean.getMlo() + "')";
			}
			if (!"".equals(oneOffBean.getFromDate()) && oneOffBean.getFromDate() != null) {
				whereCond = whereCond + " and sh.invoice_dt::date >= " + "to_date('" + oneOffBean.getFromDate() + "','dd-mm-yyyy')";
			}
			if (!"".equals(oneOffBean.getToDate()) && oneOffBean.getToDate() != null) {
				whereCond = whereCond + " and sh.invoice_dt::date <= " + "to_date('" + oneOffBean.getToDate() + "','dd-mm-yyyy')";
			}
			query =" select ls.pol,ls.pod,q.quotation_no,to_char(q.quotation_dt,'DD/MM/YYYY') quotationDate,em.emp_name,to_char(ls.sailing_dt,'DD/MM/YYYY') as  sailingDate,"
					+ "sm.sector_code||'-'||sm.sector_name as service_name,"
					+ "to_char(ls.approved_dt,'DD/MM/YYYY') as approveDate,sh.invoice_no,to_char(sh.invoice_dt,'DD/MM/YYYY') as invoiceDate,DATE_PART('day', AGE(q.customer_approve_date::date, ls.sailing_dt::date)) AS days_difference,"
					+ "DATE_PART('day', AGE(sh.invoice_dt::date, ls.approved_dt::date)) AS invoiceDelayDays,DATE_PART('day', AGE(ls.approved_dt::date, "
					+ "ls.sailing_dt::date)) AS tdrDelayDays, mm.mlo_short_name as customerShrtName, mm.mlo_name as customerName,TO_CHAR(q.customer_approve_date, 'DD/MM/YYYY') AS customerApproveDate from loading_summary ls "
					+ " inner join bill_of_lading_hdr bolh on bolh.loading_no=ls.loading_id "
					+ " inner join singleinvoice_bl_dtl sbd on sbd.bl_no=bolh.bl_no "
					+ " inner join singleinvoice_hdr sh on sh.invoice_no=sbd.invoice_no "
					+ " inner join quotation q on q.quotation_no=sh.quotation_no "
					+ " inner join employee_master em on em.emp_id=q.created_by"
					+ " inner join mlo_master mm on mm.acct_head_code=sh.customer  "
					+ " left join voyage v on v.voyage_id = ls.voyage_id"
					+ " left join sector_master sm on sm.sector_code = v.sector_id"
					+ " where 1=1 ";
			rows = jdbcTemplate.queryForList(query + whereCond);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
}
