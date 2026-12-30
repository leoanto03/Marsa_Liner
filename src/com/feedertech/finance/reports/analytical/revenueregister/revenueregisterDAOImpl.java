package com.feedertech.finance.reports.analytical.revenueregister;

import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestQueryUtil;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestReportBean;

@Repository
public class revenueregisterDAOImpl implements revenueregisterDAO {

	String whereCond = "";

	//private final static Logger LOGGER = LoggerFactory.getLogger(revenueregisterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<revenueregister> geRevenueRegisterList(revenueregister objrevenueregister) {
		List<revenueregister> revenueBean = new ArrayList<>();
		try {

			try {
				whereCond = search(objrevenueregister);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			String sql=revenueregisterQueryUtil.GET_REVENUE_REGISTER_LIST+whereCond;
			sql+=" group by v.INVOICE_NO ,v.QUOTATION_NO ,v.INVOICE_DT ,v.PAYER , pm.port_iso_code "
					+ ", pmd.port_iso_code, "
					+ "pmz.PAYER_SHORT_NAME,v.CUSTOMER ,vye.ACTIVITY_CODE ,act.ACTIVITY_SHORT, "
					+ "c.CATEGORY,c.MLO_CATEGORY ,c.TYPE_OF_CUST  ,v.SAILING_DT ,c.COMPANY_TYPE, "
					+ "c.MLO_SHORT_NAME , vye.VESSEL_ID,vye.SECTOR_ID,cm.COMPANY_NAME, "
					+ "v.VOYAGE ,v.POL ,v.POD  ,v.FPOD ,v.COMPANY_ID  ,v.CREATED_BY ,v.MONTH,pmz.payer_code , "
					+ " pay.payment_country ,mlo_code,cmm.country_name ,c.mlo_name,acct_head_name,mlo_short_name,v.bl_no,v.teus,v.special,v.currency,v.exchange_rate, v.ref_no order by v.INVOICE_DT::date asc";
			revenueBean = jdbcTemplate.query(sql,
					new BeanPropertyRowMapper<>(revenueregister.class));

			System.out.println("print the query ++++++++++++++++++++++++===" + sql);
			return revenueBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3437","","SUBMIT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return revenueBean;
	}
	
	
	@Override
	public List<revenueregister> generateExcelByVoyCompletdt(revenueregister objWholeData) {
		List<revenueregister> revenueBean = new ArrayList<>();
		try {

			String sql = "  select * from ve_get_revenue_rpt_by_voy_complete_dt('" + objWholeData.getCompany() + "','" + objWholeData.getFromDate() + "','"+ objWholeData.getToDate() + "') order by 2,1 ";
			System.out.println("sql :" + sql);
			revenueBean = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(revenueregister.class));

			return revenueBean;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return revenueBean;
	}

	@Override
	public List<revenueregister> getpayer() {
		List<revenueregister> objBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(revenueregisterQueryUtil.payerList);

			for (Map row : rows) {
				revenueregister bean = new revenueregister();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}
	
	
	@Override
	public ArrayList getContainerList(revenueregister objWholeData) {
		ArrayList containerList = new ArrayList();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			String shipement = "";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME

			String whrCon = "";
			String whrCon2 = "";
			String voyageNo = "%", vessel = "%", sector = "%", slot = "%",subSlot="%";

			String query2 = " with final as ( " + 
					" 		 " + 
					"     With ownvoy as ( " + 
					"         with wpr as ( " + 
					"           select * from vw_wpr_performance_sailing_report_test " + 
					"           ) " + 
					"           select * from ( " + 
					"           SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party , wpr.vessel_optr as vesselOptr,v.activity_code " + 
					"            ,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when " + 
					"             (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID " + 
					"             and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag " + 
					"           FROM wpr  wpr join (select voyage_id ,vessel_optr,third_party " + 
					"           from vw_wpr_performance_third_party " + 
					"   group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no " + 
					"   where COMPANY_CODE in ('"+objWholeData.getCompany()+"')  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' " + 
					"   and completion_date::date between to_date('"+objWholeData.getFromDate()+"','dd/mm/yyyy')  and to_date('"+objWholeData.getToDate()+"','dd/mm/yyyy') " + 
					"   and wpr.sector_id not in('GALEX') " + 
					"   union " + 
					"    select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party,  wpr.vessel_optr as vesselOptr,v.activity_code " + 
					"    ,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when " + 
					"     (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID " + 
					"     and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag " + 
					"     FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and COMPANY_CODE in ('"+objWholeData.getCompany()+"') and wpr.sector_id not in('IG1','CIX' ) " + 
					"     and COMPLETION_DATE::date between  to_date('"+objWholeData.getFromDate()+"','dd/mm/yyyy')  and to_date('"+objWholeData.getToDate()+"','dd/mm/yyyy') )intt " + 
					"     where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) " + 
					"     ) aa  where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and (sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or " + 
					"     third_party='S' or(third_party='T' and activity_code='A0002')) and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or " + 
					"     ( activity_code!='A0003' and sector_id in('GALEX')) ) " + 
					"  ) " + 
					"  ,tpvoy as ( " + 
					" with wpr as (   select * from vw_wpr_performance_sailing_report_test ) " + 
					" select * from ( " + 
					" SELECT distinct voyage_no, completion_date::date as completion_date, year, week, vessel_name, wpr.sector_id, company_code, location, " + 
					" wpr.third_party, wpr.vessel_optr as vesselOptr,v.activity_code,''::text as completionFlag    FROM wpr  wpr join " + 
					"   (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus, " + 
					"  vessel_optr,third_party,max(sailing_dt) sailing_dt from vw_wpr_performance_third_party " + 
					"  group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id " + 
					"  inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in ('"+objWholeData.getCompany()+"')  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' " + 
					"  and completion_date::date between to_date('"+objWholeData.getFromDate()+"','dd/mm/yyyy')  and to_date('"+objWholeData.getToDate()+"','dd/mm/yyyy') " + 
					"  and wpr.sector_id not in('CIX','IG1','GALEX') " + 
					"  union " + 
					"  SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, " + 
					"  wpr.third_party, wpr.vessel_optr as vesselOptr,v.activity_code ,''::text as completionFlag " + 
					"  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) " + 
					"  and COMPANY_CODE in ('"+objWholeData.getCompany()+"')  and COMPLETION_DATE::date between  to_date('"+objWholeData.getFromDate()+"','dd/mm/yyyy')  and to_date('"+objWholeData.getToDate()+"','dd/mm/yyyy') " + 
					"  ) aa  where ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or " + 
					"  ((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'YML'::text)) " + 
					"  or activity_code='A0003' ) and  (sector_id not in('IWCS','CIX','IG1','GALEX')) " + 
					"     ) " + 
					"		,T1 as ( " + 
					"				SELECT distinct v.vessel_name, LO.VOYAGE_ID, LO.LOADING_ID, TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY') as SAILING_DT, " + 
					"				TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY HH24:MI') as SAILING_DT1,LO.POL,LO.FPOD,LO.POD,LO.MLO,LO.SLOT_CODE,LO.SUBSLOT, " + 
					"				LO.STACK_TYPE,LO.billing_terms,LO.PORT_SEQUENCE, LO.REMARKS,LO.FLAG,  VOY.VESSEL_ID, VOY.SECTOR_ID, " + 
					"				c.mlo_short_name as mlo_name,sl.mlo_short_name as slot_ac_name,ssl.mlo_short_name as subSlotName,LO.shipment,exvoyage, " + 
					"				s.sector_name,LO.M20 as M20t, LO.M40 as M40t,LO.M45 as M45t,LO.D20 as D20t,LO.D40 as D40t,LO.D45 as D45t,LO.R20 as R20t, " + 
					"				LO.R40 as R40t,LO.RI20 as RI20t,LO.RI40 as RI40t,LO.OOG20 as OOG20t,LO.OOG40 as OOG40t,lo.flexi_20 as flexi_20t, " + 
					"				lo.flexi_40 as flexi_40t,lo.imco_20 as imco_20t,lo.imco_40 as imco_40t,NO_OF_TEUS as total_teust,LO.TOTAL_WEIGHT as Weightt, " + 
					"				LO.MH40 as MH40t,LO.DH40 as DH40t,LO.RH40 as RH40t,LO.DI20 as DI20t, LO.DI40 as DI40t,LO.OOG_SLOT_LOSS as OOG_SLOT_LOSSt, " + 
					"				LO.MI20 as MI20t,LO.MI40 as MI40t,(select * from get_ldng_dischrge_date(LO.LOADING_ID)) as dischargedate " + 
					"				FROM LOADING_SUMMARY LO " + 
					"				join VOYAGE VOY on LO.VOYAGE_ID = VOY.VOYAGE_ID " + 
					"				join vessel_master v on v.vessel_code=VOY.VESSEL_ID " + 
					"				join SECTOR_MASTER s on VOY.SECTOR_ID=s.sector_code " + 
					"				join mlo_master c on lo.MLO=c.mlo_code " + 
					"				join mlo_master sl on lo.SLOT_CODE=sl.mlo_code " + 
					"				join mlo_master ssl on lo.SUBSLOT=ssl.mlo_code " + 
					"				left join bill_of_lading_hdr BL on LO.loading_id=BL.loading_no " + 
					"				WHERE LO.APPROVED_BY IS NOT NULL " + 
					" 				and lo.VOYAGE_id in (select voyage_no from ownvoy union all select  voyage_no from tpvoy  ) " +  
					"				ORDER BY VOYAGE_id,pol,pod,MLO,lo.port_sequence " + 
					"		 ) " + 
					"		,t3 as ( " + 
					"				SELECT invoice_no, quotation_no, total, amttotal, loading_id, flag, voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id, " + 
					"				 rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,  mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss, " + 
					"				 flexi_20, flexi_40, imco_20, imco_40, tsd20qty, tsd40qty, tsd45qty, tsm20qty, tsm40qty, tsm45qty, thctsd20qty, thctsd40qty, thctsd45qty, " + 
					"				 thctsm20qty, thctsm40qty, thctsm45qty, d20qty, d40qty, d45qty, m20qty, m40qty, m45qty, vd20qty, vd40qty, vd45qty, r20qty, r40qty, " + 
					"				 ri20qty, ri40qty, oog20qty, oog40qty, imcod20qty, imcod40qty, imco51d20qty, imco51d40qty, total_empty_20, total_empty_40, total_laden_20, " + 
					"				 total_laden_40, total_teus, totalteus, rev, cust, phcd20qty, phcd40qty, phcd45qty, phcm20qty, phcm40qty, phcm45qty, thcrev, " + 
					"				 sum(cmbcost) cmbcost, sum(jeacost) jeacost, vtzcost, cokcost, shipment, invoice_dt, fpod " + 
					"				 FROM trans_revenue_cost_jv_new_may06  group by invoice_no, quotation_no, total, amttotal, loading_id, flag, voyage_id, sailing_dt, " + 
					"				 sailing_date, pol, pod, ex_voyage, transhipment_dtl_id,rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40, " + 
					"				 mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss, flexi_20, flexi_40, imco_20, imco_40, tsd20qty, tsd40qty, tsd45qty, " + 
					"				 tsm20qty, tsm40qty, tsm45qty, thctsd20qty, thctsd40qty, thctsd45qty, thctsm20qty, thctsm40qty, thctsm45qty, d20qty, d40qty, d45qty, " + 
					"				 m20qty, m40qty, m45qty, vd20qty, vd40qty, vd45qty, r20qty, r40qty, ri20qty, ri40qty, oog20qty, oog40qty, imcod20qty, imcod40qty, " + 
					"				 imco51d20qty, imco51d40qty, total_empty_20, total_empty_40, total_laden_20, total_laden_40, total_teus, totalteus, rev, cust, phcd20qty, " + 
					"				 phcd40qty, phcd45qty, phcm20qty, phcm40qty, phcm45qty, thcrev,  vtzcost, cokcost, shipment, invoice_dt, fpod " + 
					"		) " + 
					"		,t4 as ( " + 
					"				 SELECT invoice_no, quotation_no, total, amttotal, loading_id, flag,  voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id, rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,   mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,   flexi_20, flexi_40, imco_20, imco_40, total_empty_20, total_empty_40, total_laden_20,  total_laden_40, total_teus, totalteus, rev, cust, thcrev,   sum(cmbcost) cmbcost, sum(jeacost) jeacost, vtzcost, cokcost, shipment, invoice_dt, fpod  FROM trans_revenue_cost_jv_non_invoice  group by invoice_no, quotation_no, total, amttotal, loading_id, flag,    voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id,   rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,   mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,   flexi_20, flexi_40, imco_20, imco_40, total_empty_20, total_empty_40, total_laden_20,  total_laden_40, total_teus, totalteus, rev, cust,  thcrev,  vtzcost, cokcost, shipment, invoice_dt, fpod " + 
					"		), " + 
					"		 t2 as ( " + 
					"					 select vessel_name, t1.VOYAGE_ID, t1.LOADING_ID,t1.SAILING_DT, t1.SAILING_DT1,t1.POL,t1.FPOD,t1.POD, t1.MLO,t1.SLOT_CODE,t1.SUBSLOT,t1.STACK_TYPE,t1.billing_terms, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M20t end M20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M40t end M40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M45t end M45, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D20t end D20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D40t end D40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D45t end D45, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.R20t end R20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.R40t end R40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RI20t end RI20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RI40t end RI40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG20t end OOG20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG40t end OOG40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.flexi_20t end flexi_20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.flexi_40t end flexi_40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.imco_20t end imco_20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.imco_40t end imco_40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.total_teust end as total_teus, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.Weightt end AS Weight, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MH40t end MH40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DH40t end DH40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RH40t end RH40, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DI20t end DI20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DI40t end DI40, " + 
					"					PORT_SEQUENCE, t1.REMARKS,t1.FLAG,t1.VESSEL_ID, t1.SECTOR_ID,sector_name, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG_SLOT_LOSSt end AS OOG_SLOT_LOSS, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MI20t end MI20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MI40t end MI40, " + 
					"					null_or_empty(null_or_empty(inv.originalbl,inv1.originalbl),BL.BL_NO) BL_NO, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (t1.M20t+t1.D20t+t1.R20t+t1.RI20t+t1.OOG20t+t1.flexi_20t+t1.imco_20t) end AS Teus20, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (t1.M40t+t1.M45t+t1.D40t+t1.D45t+t1.R40t+t1.RI40t+t1.OOG40t+t1.flexi_40t+t1.imco_40t) end AS Teus40, " + 
					"					null_or_empty(inv.invoice_no,inv1.invoice_no) invoice_no, " + 
					"					TO_CHAR(inv.invoice_dt,'DD/MM/YYYY') as invoice_dt,inv.invoice_dt as invoice_dtFliter, " + 
					"					null_or_empty(inv.invoice_amt,inv1.invoice_amt) invoice_amt, " + 
					"					null_or_empty(inv.QUOTATION_NO,inv1.QUOTATION_NO) as QUOTATION_NO, " + 
					"					t1.mlo_name,t1.slot_ac_name,t1.subSlotName,t1.shipment,exvoyage, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else ginv.INVOICE_AMT end as ginv_amount, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then '' else ginv.INVOICE_NO end as ginv_invoice_no, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.thcrev end thcrev, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else null_or_empty(threvcost.cmbcost,t4.cmbcost) end cmbcost, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else null_or_empty(threvcost.jeacost ,t4.jeacost) end jeacost, " + 
					"					case when ((t1.pod = t1.fpod and t1.flag in( '0','1')) or null_or_empty(inv.originalbl,inv1.originalbl) like '%A') then 0 else (-1)*thft.freightinvoi end freightinvoi, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (-1)*legthft.firstleg end firstleg, " + 
					"					case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else legthsec.amount end secleg, " + 
					"					TO_CHAR(T1.dischargedate,'DD/MM/YYYY') as dischargedate " + 
					"					from T1 " + 
					"					left join bill_of_lading_hdr BL on t1.loading_id=BL.loading_no " + 
					"					left join vsi_si_amount inv on inv.loading_no=t1.loading_id and inv.pol=BL.pol and inv.pod=(case when t1.fpod is not null then t1.fpod else t1.pod end) " + 
					"					left join vsi_si_amount inv1 on inv1.loading_no=t1.loading_id and inv1.pol=BL.pol and get_port_iso(inv1.pod)=(case when t1.fpod is not null then get_port_iso(t1.fpod) else get_port_iso(t1.pod) end) " + 
					"					left join vsi_gi_amount_dul ginv on ginv.loading_no=t1.loading_id " + 
					"					left join t3 threvcost on threvcost.loading_id=t1.loading_id " + 
					"					left join t4 on t4.loading_id=t1.loading_id " + 
					"					left join trans_freight_account thft on thft.loading_no=t1.loading_id and null_or_empty(inv.invoice_no,inv1.invoice_no)=thft.invoice_no " + 
					"					left join trans_freight_account_leg legthft on legthft.loading_no=t1.loading_id " + 
					"					left join trans_freight_account_leg legthsec on legthsec.loading_no=t1.loading_id " + 
					"		) " + 
					"					select vessel_name, t2.VOYAGE_ID, t2.LOADING_ID,t2.SAILING_DT, SAILING_DT1,t2.POL,t2.FPOD,t2.POD,MLO,SLOT_CODE,SUBSLOT,STACK_TYPE, " + 
					"					billing_terms, M20,M40,M45,D20,D40,D45,R20,R40,RI20, RI40,OOG20,OOG40,flexi_20,flexi_40,imco_20,imco_40,total_teus, " + 
					"					Weight,MH40,DH40,RH40,DI20,DI40,PORT_SEQUENCE, REMARKS,t2.FLAG,VESSEL_ID,SECTOR_ID,sector_name, " + 
					"					OOG_SLOT_LOSS,MI20,MI40,t2.BL_NO,Teus20,Teus40,t2.invoice_no,t2.invoice_dt,t2.invoice_amt,t2.QUOTATION_NO, " + 
					"					phc.invoice_no as phc_invoice_no,TO_CHAR(phc.invoice_dt,'DD/MM/YYYY') as phc_invoice_dt, " + 
					"					coalesce(phc.invoice_amt,0) as phc_invoice_amt,DEBITNOTE_NO,coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD, " + 
					"					mlo_name,slot_ac_name,subSlotName, coalesce(ofc.ocean_freight,0) as ocean_freight,shipment, " + 
					"					cn.creditnote_no,coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,ginv_amount,ginv_invoice_no, cn.creditnote_no, " + 
					"					coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd, exvoyage, invt.invoice_no as tInvoiceNo, " + 
					"					TO_CHAR(invt.invoice_dt,'DD/MM/YYYY') as tinvoice_dt,  thcrev,cmbcost,jeacost,freightinvoi,firstleg,secleg,dischargeDate " + 
					"					from t2 left join vw_ocean_freight ofc on ofc.invoice_no=t2.invoice_no " + 
					"					left join phc_AMOUNT_frightmaifest phc on phc.loading_no=t2.loading_id " + 
					"					left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no like '%'||t2.invoice_no||'%' " + 
					"					left join creditnote_amtusd_frightmaifest cn on cn.invoice_no like '%'||t2.invoice_no||'%' " + 
					"					 left join vsi_si_amount_transhipment invt on invt.loading_id=t2.loading_id " + 
					"              ORDER BY VOYAGE_id,pol,pod,MLO,port_sequence " + 
					"					) " + 
					"					select *,coalesce(inv_amount,'0.0') as unbilledInvoiceAmount,pr_quot_no as unbilledQuotatioNo  from final " + 
					"					 left join prov_frt_amt_voyage on  final.voyage_id = prov_frt_amt_voyage.voyage and final.loading_id = prov_frt_amt_voyage.loading_id_prv  where coalesce(inv_amount,'0.0')::numeric >0 ";
		  
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query2, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("total_teus").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				//freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));
				
				if(row.get("unbilledInvoiceAmount").toString().equals("null") || row.get("unbilledInvoiceAmount").toString().equals("")){
				freightValue1.setUnbilledInvoiceAmount(0.0);
				}else{
					freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));	
				}
				
				
				if(row.get("unbilledQuotatioNo")==null){
					freightValue1.setUnbilledQuotatioNo("-");
				}else{
					freightValue1.setUnbilledQuotatioNo((String) row.get("unbilledQuotatioNo"));	
				}
				
				freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");

				 
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());
				shipement=(String) row.get("shipment");
				if(shipement!=null && !returnEmptyForNull(shipement).trim().isEmpty() ){
					freightValue1.setShipment(shipement);
				}else{
					freightValue1.setShipment("FIFO");
				}	
				freightValue1.setBillingTerms(returnEmptyForNull((String) row.get("billing_terms"))); 
				freightValue1.setExvoyage(returnEmptyForNull((String) row.get("exvoyage"))); 
				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setGiAmt((row.get("ginv_amount") != null) ? row.get("ginv_amount").toString() : "0");
				freightValue1.setGiNo((row.get("ginv_invoice_no") != null) ? row.get("ginv_invoice_no").toString() : "-");

				freightValue1.setPhcAmt((row.get("phc_invoice_amt") != null) ? row.get("phc_invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("phc_invoice_no") != null) ? row.get("phc_invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");
				
				freightValue1.setTsFlag(tsFlag.get(Integer.parseInt((row.get("flag").toString()))));

				String quotno1 = (row.get("QUOTATION_NO") != null) ? row.get("QUOTATION_NO").toString() : "-";
                freightValue1.setInvoiceNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setInvoiceDt((row.get("invoice_dt") != null) ? row.get("invoice_dt").toString() : "-");
				//freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");

				freightValue1.setInvoiceAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
			
				freightValue1.settInvoiceNo((row.get("tInvoiceNo") != null) ? row.get("tInvoiceNo").toString() : "");

//				double totalAmt = Double.parseDouble(freightValue1.getInvoiceAmt()) + Double.parseDouble(freightValue1.getGiAmt())
//						+ Double.parseDouble(freightValue1.getDebitAmt())-Double.parseDouble(freightValue1.getCreditNoteAmt());
				double totalAmt=Double.parseDouble(freightValue1.getInvoiceAmt())+Double.parseDouble(freightValue1.getGiAmt())+
						Double.parseDouble(freightValue1.getPhcAmt())+Double.parseDouble(freightValue1.getDebitAmt())-
						Double.parseDouble(freightValue1.getCreditNoteAmt());
			
				freightValue1.setTotalAmt(totalAmt);

				if (!quotno1.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno1);
				} else {
					freightValue1.setQuotationNO("-");
				}

				if (Integer.parseInt(row.get("flag").toString()) > 1) {
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
							new Object[] { loadingId }, typesDtl2);
					if (rows4.size() > 0) {
						for (Map row4 : rows4) {
							freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
							freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

						}
					} else {
						freightValue1.setOriginalPOL("");
						freightValue1.setOriginalPOD("");
					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}
				
				freightValue1.setThcrev(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("thcrev")))));
				freightValue1.setJeacost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("jeacost")))));
				freightValue1.setCmbcost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cmbcost")))));
				freightValue1.setFreightinvoi(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("freightinvoi")))));
				freightValue1.setFirstleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("firstleg")))));
				freightValue1.setSecleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("secleg")))));

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));
				
				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
//				containerData.add(row.get("unbilledQuotatioNo"));
//				containerData.add(row.get("dischargedate"));

				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				// System.out.println("after container list");

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}
	
	public static String returnEmptyForNull(String inputString) {
		String s = "";
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = "";
		} else {
			s = inputString;
		}
		return s;
	}
	
	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}
	
	
	@Override
	public List<revenueregister> getCustomer() {
		List<revenueregister> objBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(revenueregisterQueryUtil.customerList);

			for (Map row : rows) {
				revenueregister bean = new revenueregister();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}
	
	
	@Override
	public List<revenueregister> getportIsoCode() {
		List<revenueregister> objBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(revenueregisterQueryUtil.getPortIsoCode);

			for (Map row : rows) {
				revenueregister bean = new revenueregister();
				bean.setId((String) row.get("portIsoCode"));
				bean.setText((String) row.get("portIsoCode"));
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}


	public String search(revenueregister objrevenueregister) throws SQLException {

		String customerType = "";
		String category = "";
		String customerCategory = "";
		String pol = "";
		String pod = "";
		String payer = "";
		String customer = "";
		String voyage= "";

		String whereCond = "";
		System.out.println("Print the value of customer type");
		System.out.println(objrevenueregister.getCustomerType());
		/*if (objrevenueregister.getVoyage() != null && !objrevenueregister.getVoyage().isEmpty()) {
			whereCond += " and v.VOYAGE  = '" + objrevenueregister.getVoyage() + "'";
		}*/
		
		if ((objrevenueregister.getVoyage()).equals("") || (objrevenueregister.getVoyage()).isEmpty()) {
			voyage = " v.VOYAGE like '%'";
		} else {
			voyage = getOrConditions(objrevenueregister.getVoyage(), "v.VOYAGE", true);
			whereCond += "and " + voyage;
		}
		if (objrevenueregister.getSectorId() != null && !objrevenueregister.getSectorId().isEmpty()) {
			whereCond += " and vye.SECTOR_ID  = '" + objrevenueregister.getSectorId() + "'";
		}
		if (objrevenueregister.getCompany() != null && !objrevenueregister.getCompany().isEmpty()) {
			whereCond += " and   v.COMPANY_ID='" + objrevenueregister.getCompany() + "'";
		}
		if (objrevenueregister.getPaymentCenter() != null && !objrevenueregister.getPaymentCenter().isEmpty()) {
			whereCond += " and pay.payment_code='" + objrevenueregister.getPaymentCenter() + "'";
		}
		if((objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty())&&
				(objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty())){
			whereCond += " and (v.SAILING_DT::date >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and v.SAILING_DT::date <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy'))";
			
		}else if (objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty()) {
			whereCond += " and v.SAILING_DT::date >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy')";
			
		}else if (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty()) {
			whereCond += " and v.SAILING_DT::date <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy')";
		}
		/*if((objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty())||
				(objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty())){
			whereCond+=" or V.sailing_dt is null) ";
		}*/
		/*invoice dateee*/
		if((objrevenueregister.getInvoicefromDate() != null && !objrevenueregister.getInvoicefromDate().isEmpty())&&
				(objrevenueregister.getInvoicetoDate() != null && !objrevenueregister.getInvoicetoDate().isEmpty())){
			whereCond += " and (v.INVOICE_DT::date >= to_date('" + objrevenueregister.getInvoicefromDate() + "','dd/mm/yyyy')";
			whereCond += " and v.INVOICE_DT::date <= to_date('" + objrevenueregister.getInvoicetoDate() + "','dd/mm/yyyy'))";
			
		}else if (objrevenueregister.getInvoicefromDate() != null && !objrevenueregister.getInvoicefromDate().isEmpty()) {
			whereCond += " and v.INVOICE_DT::date >= to_date('" + objrevenueregister.getInvoicefromDate() + "','dd/mm/yyyy')";
			
		}else if (objrevenueregister.getInvoicetoDate() != null && !objrevenueregister.getInvoicetoDate().isEmpty()) {
			whereCond += " and v.INVOICE_DT::date <= to_date('" + objrevenueregister.getInvoicetoDate() + "','dd/mm/yyyy')";
			
		}
		/*if((objrevenueregister.getInvoicefromDate() != null && !objrevenueregister.getInvoicefromDate().isEmpty())||
				(objrevenueregister.getInvoicetoDate() != null && !objrevenueregister.getInvoicetoDate().isEmpty())){
			whereCond+=" or V.INVOICE_DT != null) ";
		}*/
		
/*		if (objrevenueregister.getPol() != null && !objrevenueregister.getPol().isEmpty()) {
			whereCond += " and v.POL='" + objrevenueregister.getPol() + "'";
		}
		if (objrevenueregister.getPod() != null && !objrevenueregister.getPod().isEmpty()) {
			whereCond += " and v.POD='" + objrevenueregister.getPod() + "'";
		}
		*/
		if (objrevenueregister.getPortisocode() != null && !objrevenueregister.getPortisocode().isEmpty()) {
			whereCond += " and pm.port_iso_code ='" + objrevenueregister.getPortisocode() + "'";
		}
		
		if (objrevenueregister.getPodisocode() != null && !objrevenueregister.getPodisocode().isEmpty()) {
			whereCond += " and pmd.port_iso_code ='" + objrevenueregister.getPodisocode() + "'";
		}
		if ((objrevenueregister.getCreditCategory()).equals("") || objrevenueregister.getCreditCategory().isEmpty()) {
			customerType = " c.TYPE_OF_CUST like '%'";
		} else {
			customerType = getOrConditions(objrevenueregister.getCreditCategory(), "c.TYPE_OF_CUST", true);
			whereCond += "and " + customerType;
		}

		if ((objrevenueregister.getCustomerType()).equals("") || (objrevenueregister.getCustomerType()).isEmpty()) {
			customerCategory = " c.COMPANY_TYPE like '%'";
		} else {
			customerCategory = getOrConditions(objrevenueregister.getCustomerType(), "c.COMPANY_TYPE", true);
			whereCond += "and " + customerCategory;
		}
		if ((objrevenueregister.getCategory()).equals("") || (objrevenueregister.getCategory()).isEmpty()) {
			category = " c.CATEGORY like '%'";
		} else {
			category = getOrConditions(objrevenueregister.getCategory(), "c.CATEGORY", true);
			whereCond += "and " + category;
		}
		
		if ((objrevenueregister.getPol()).equals("") || (objrevenueregister.getPol()).isEmpty()) {
			pol = " v.POL like '%'";
		} else {
			pol = getOrConditions(objrevenueregister.getPol(), "v.POL", true);
			whereCond += "and " + pol;
		}
		if ((objrevenueregister.getPod()).equals("") || (objrevenueregister.getPod()).isEmpty()) {
			pod = " v.POD like '%'";
		} else {
			pod = getOrConditions(objrevenueregister.getPod(), "v.POD", true);
			whereCond += "and " + pod;
		}
		
		if ((objrevenueregister.getPayer()).equals("") || (objrevenueregister.getPayer()).isEmpty()) {
			System.out.println("payer codes" + objrevenueregister.getPayer());
			payer = " pmz.payer_code like '%'";
		} else {
			payer = getOrConditions(objrevenueregister.getPayer(), "pmz.payer_code", true);
			System.out.println("payer codesdfdfj" + objrevenueregister.getPayer());
			whereCond += "and " + payer;
		}
		
		if ((objrevenueregister.getCustomer()).equals("") || (objrevenueregister.getCustomer()).isEmpty()) {
			customer = " c.mlo_code like '%'";
		} else {
			customer = getOrConditions(objrevenueregister.getCustomer(), "c.mlo_code", true);
			whereCond += " and " + customer;
		}
		
		
		/*
		 * if (objrevenueregister.getCustomerType() != null &&
		 * !objrevenueregister.getCustomerType().isEmpty()) { whereCond +=
		 * " and c.COMPANY_TYPE='" + objrevenueregister.getCustomerType() + "'";
		 * } if (objrevenueregister.getCreditCategory() != null &&
		 * !objrevenueregister.getCreditCategory().isEmpty()) { whereCond +=
		 * " and c.TYPE_OF_CUST='" + objrevenueregister.getCreditCategory() +
		 * "'"; } if (objrevenueregister.getCategory() != null &&
		 * !objrevenueregister.getCategory().isEmpty()) { whereCond +=
		 * " and c.CATEGORY='" + objrevenueregister.getCategory() + "'"; }
		 */

		return whereCond;
	}

	public String getOrConditions(String src, String columnName, boolean isLikeNeeded) {
		StringBuffer result = new StringBuffer("(");
		String[] splitted = (src != null) ? src.split(",") : null;
		if (splitted != null && splitted.length > 0) {
			for (int i = 0; i < splitted.length; i++) {
				if (i == 0) {
					result.append(" " + columnName + " like '" + splitted[i] + "" + ((isLikeNeeded) ? "%" : "") + "' ");
				} else {
					result.append(" or " + columnName + " like '" + splitted[i] + "" + ((isLikeNeeded) ? "%" : "") + "' ");
				}
			}
		}
		result.append(")");

		System.out.println("condition+++++++++++++++++++++++++++++++++++++++" + result.toString());
		return result.toString();
	}
}