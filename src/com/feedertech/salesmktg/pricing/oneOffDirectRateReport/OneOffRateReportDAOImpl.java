package com.feedertech.salesmktg.pricing.oneOffDirectRateReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class OneOffRateReportDAOImpl implements OneOffRateReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<Map<String, Object>> getExcelList(OneOffRateReportBean oneOffBean) {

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
			query =" select q.quotation_no,mm.mlo_name,q.mlo_id as mlocode,sh.invoice_no,q.vessel,q.voyage,qpp.pol,qpp.pod,"
					+ " q.quot_proj_volume as projectvolume,crr.crr_proj_volume crrprojvolume,"
					+ " case when null_or_empty(ls.no_of_teus::text) then q.quot_teus else ls.no_of_teus::text end as tues,"
					+ " qt.m20 as m20,qt.m40 as m40,qt.m45 as m45, qt.d20 as d20,qt.d40 as d40,qt.d45 as d45,qt.r20 as r20,qt.r40 as r40,qt.r40 as r45,"
					+ " qt.imcom20 as imcom20,qt.imcom40 as imcom40,qt.imcom45 as imcom45, qt.imcod20 as imcod20,qt.imcod40 as imcod40,qt.imcod45 as imcod45,"
					+ " qt.imco51d20  as imco51d20,qt.imco51d40 as imco51d40,qt.imco51d45 as imco51d45,qt.ewrid20,qt.ewrid40,qt.ewrid45,qt.thcd20,qt.thcd40,qt.thcd45,"
					+ " qt.oog20,qt.oog40,qt.oog45,qt.thcumqd20,qt.thcumqrd20 ,qt.bafd20,qt.bafd40,qt.bafd45 "
					+ " from quotation q "
					+ " inner join quotation_port_pair qpp on qpp.quotation_no=q.quotation_no "
					+ " left join quotationmlos_tues qt on qt.quotation_no=q.quotation_no "
					+ " inner join mlo_master mm on mm.mlo_code=q.mlo_id  "
					+ " left join cust_rate_req crr on crr.created_quot_no=q.quotation_no "
					+ " left join cust_rate_req_port_pair crrpp on crrpp.quotation_no=crr.quotation_no "
					+ " left join singleinvoice_hdr sh on sh.quotation_no=q.quotation_no "
					+ " left join singleinvoice_bl_dtl sbd on sbd.invoice_no =sh.invoice_no "
					+ " left join bill_of_lading_hdr bolh on bolh.bl_no=sbd.bl_no "
					+ " left join loading_summary ls on ls.loading_id=bolh.loading_no  "
					+ " where q.quotation_type='ONEOFF' and q.active='Y' and qpp.active='Y'";
//			System.out.print(query + whereCond);
			rows = jdbcTemplate.queryForList("select * from fn_quote_crr_oneOff_rate( ?, ?,? , ?, ?, ?, ?)",oneOffBean.getMlo(),oneOffBean.getVesselId(),oneOffBean.getVoyageNo()
					,pol,pod, oneOffBean.getFromDate(), oneOffBean.getToDate());
//			rows = jdbcTemplate.queryForList(query + whereCond);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3773","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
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
