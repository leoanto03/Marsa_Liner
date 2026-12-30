package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestQueryUtil;

@Repository
public class VesselWiseAuditorsReportDAOImpl implements VesselWiseAuditorsReportDAO {
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselWiseAuditorsReportDAOImpl.class);

	@Override
	public List<VesselWiseAuditorsReportBean> getSlotAc() {
		List<VesselWiseAuditorsReportBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.SLOT_ACT);

			for (Map row : rows) {
				VesselWiseAuditorsReportBean bean = new VesselWiseAuditorsReportBean();
				bean.setId((String) row.get("mlo_CODE"));
				bean.setText((String) row.get("mlo_NAME"));
				bean.setMlocode((String) row.get("mlo_CODE"));
				bean.setMloname((String) row.get("mlo_NAME"));
				lVesselWiseAuditorsReportBean.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return lVesselWiseAuditorsReportBean;
	}

	@Override
	public List<VesselWiseAuditorsReportBean> getPort(String voyage) {
		List<VesselWiseAuditorsReportBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.GET_PORT, new Object[] { voyage });

			for (Map row : rows) {
				VesselWiseAuditorsReportBean bean = new VesselWiseAuditorsReportBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortSeq(String.valueOf(row.get("portseq")));
				lVesselWiseAuditorsReportBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lVesselWiseAuditorsReportBean;
	}

	@Override
	public List<VesselWiseAuditorsReportExcelBean> generateDynamicExcel(VesselWiseAuditorsReportBean bean) {
		List<VesselWiseAuditorsReportExcelBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		String vessel = bean.getVessel();
		String voyage = bean.getVoyage();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String mlo = bean.getMlo();
		String validFrom = bean.getValidFrom();
		String validTo = bean.getValidTo();
		String slotac = bean.getSlotac();
		try{
			String query =VesselWiseAuditorsReportQueryUtil.GET_SUBMIT_DATA;
			 
			if (!toString(voyage).equals("")) {
				query += " and VOYAGE_id='" + voyage + "'";
			}
			if (!toString(pol).isEmpty()) {
				String[] polarr = pol.split("-");
				pol = polarr[1];
				query += " and pol='" + pol + "'";
			}
			if (!toString(pod).isEmpty()) {
				String[] podarr = pod.split("-");
				pod = podarr[1];
				query += " and pod='" + pod + "'";
				
			}
			if (!toString(slotac).equals("")) {
				query += " and slot='" + slotac + "'";
			}

			if (!toString(mlo).equals("")) {
				query += " and mlo='" + mlo + "'";
			}
			if (!toString(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!toString(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			query=query+ " order by VOYAGE_id ";
		/*	  select voyage_id,pol,pod,fpod,get_company(slot) slot,get_company(mlo) customer,to_char(sailing_dt,'dd/mm/YYYY'),
			     ladenteus,emptyteus,quotation_no,sur_id,sur_name,empty_rate,laden_rate,laden_20,laden_40,laden_45,empty_20,empty_40,empty_45,
			            m20,m40,m45,d20,d40,d45,creditnote_no,credit_amount,debitnote_no,debit_amount from vessel_wise_audi_exexcel_report limit 10*/
			System.out.println("query"+query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselWiseAuditorsReportBean = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(VesselWiseAuditorsReportExcelBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return lVesselWiseAuditorsReportBean;
	}
	@Override
	public List<VesselWiseAuditorsReportExcelBean> generateDynamicInvoiceExcel(VesselWiseAuditorsReportBean bean) {
		List<VesselWiseAuditorsReportExcelBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		String vessel = bean.getVessel();
		String voyage = bean.getVoyage();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String mlo = bean.getMlo();
		String validFrom = bean.getValidFrom();
		String validTo = bean.getValidTo();
		String slotac = bean.getSlotac();
		try{
			String query =VesselWiseAuditorsReportQueryUtil.GET_INVOICE_REC_DATA;
			 
			if (!toString(voyage).equals("")) {
				query += " and VOYAGE_id='" + voyage + "'";
			}
			if (!toString(pol).isEmpty()) {
				String[] polarr = pol.split("-");
				pol = polarr[1];
				query += " and pol='" + pol + "'";
			}
			if (!toString(pod).isEmpty()) {
				String[] podarr = pod.split("-");
				pod = podarr[1];
				query += " and pod='" + pod + "'";
				
			}
			if (!toString(slotac).equals("")) {
				query += " and slot_code='" + slotac + "'";
			}

			if (!toString(mlo).equals("")) {
				query += " and mlo='" + mlo + "'";
			}
			if (!toString(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!toString(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			query=query+ " order by VOYAGE_id ";
			System.out.println("query"+query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselWiseAuditorsReportBean = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(VesselWiseAuditorsReportExcelBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0212","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lVesselWiseAuditorsReportBean;
	}
	
	@Override
	
	public List<VesselWiseAuditorsReportBean> generateDynamicContainer(VesselWiseAuditorsReportBean bean) {

		List<VesselWiseAuditorsReportBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		String vessel = bean.getVessel();
		String voyage = bean.getVoyage();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String mlo = bean.getMlo();
		String validFrom = bean.getValidFrom();
		String validTo = bean.getValidTo();
		String slotac = bean.getSlotac();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (!toString(pol).isEmpty()) {
				String[] polarr = pol.split("-");
				pol = polarr[1];
			}
			if (!toString(pod).isEmpty()) {
				String[] podarr = pod.split("-");
				pod = podarr[1];
			}
			
			String query1 = "      select distinct  ladenteus,emptyteus,sh.total,l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE) slotcode,  sd.INVOICE_NO,  "
					+ "   b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,loading_no,sh.QUOTATION_NO,sur_id,sur_name,l.M20 M20qty, l.M40 M40qty,  l.M45 M45qty,"
					+ "  l.D20 D20qty,  l.D40 D40qty,  l.D45 D45qty,  l.R20 R20qty, "
					+ " l.R40 R40qty,  l.OOG20 OOG20qty,  l.OOG40 OOG40qty,  l.RI20 RI20qty,  l.RI40 RI40qty,"
					
					+ "  (l.RI20*1)+(l.M20*1)+(l.M40*2)+(l.M45*2)+(l.D20*1)+(l.D40*2)+"
					+ "(l.D45*2)+(l.R20*1)+(l.R40*2)+(l.OOG20*1)+"
					+ " (l.OOG40*2)+(l.RI40*2)+(IMCO_20*1)+(IMCO_40*2)+(FLEXI_20*1)+(FLEXI_40*2) as sumqty,to_char(l.SAILING_DT,'DD/MM/YYYY') SAILING_DT,rate rev"
					+ ",laden_20,laden_40,laden_45,empty_20,empty_40,empty_45,empty_rate,laden_rate,empty_20*M20+empty_40*M40+empty_45*M45 emptyrev ,(d20+r20+ri20+oog20+flexi_20+imco_20)*laden_20+(d40+d45+r40+ri40+oog40+flexi_40+imco_40)*laden_40 as ladenrev  from  (     SELECT LOADING_ID,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,"
					+ "  LOADING_DT,  VOYAGE_ID,  BOOK_DTL_ID,  POL,  POD,  POT,  FPOD,    MLO,   COUNTRY_OF_ORIGIN,  FORWARDING_AGENT,  FORWARDING_AGENT_REF,"
					+ " PLACE_OF_RECEIPT,  FREIGHT_TO_PAID_AT,  CONSIGNEE,  NOTIFY_PARTY,  NO_OF_TEUS,  TOTAL_WEIGHT,  OOG_SLOT_LOSS,"
					+ " MH40,  DH40,  RH40,  DI20,  DI40,  STATUS,  PORT_SEQUENCE,  REMARKS,  CREATED_BY,  CREATED_DT,  MODIFIED_BY,  MODIFIED_DT,"
					+ "  APPROVED_BY,  APPROVED_DT,  TRANSSHIPMENT_COMPLETION_FLAG,  EXVOYAGE,  BL_GENERATED,  UNLOCK_BY,  UNLOCK_DT,  SAILING_DT,"
					+ "  POD_SEQ,  SLOT_CODE,  FLAG,  IMCO_FLAG,  FLEXI_FLAG,  DRAFT_APPROVED_BY,  DRAFT_APPROVED_DT,  MI20,  MI40,   STACK_TYPE,"
					+ " POT2,  POT3,  POT4, ((d20+r20+ri20+oog20+flexi_20+imco_20) +2*(d40+d45+r40+ri40+oog40+flexi_40+imco_40)) ladenteus,(m20+2*(m40+m45)) emptyteus, M20,  M40,  M45,  D20,  D40,  D45,  R20,  R40,  OOG20,  OOG40,  RI20,  RI40,  INCHARGE,  INVOICE_TO,"
					+ " SHIPMENT,  SUBSLOT,  WO_NO,    TOTAL_MOVES FROM LOADING_SUMMARY "
					+ "where  VOYAGE_id LIKE '"
					+ toString(voyage)
					+ "%' and pol LIKE '" + toString(pol) + "%'  " + " and pod LIKE '" + toString(pod) + "%'" + "";
			if (!toString(slotac).equals("")) {
				query1 += " and slot_code='" + slotac + "'";
			}

			if (!toString(mlo).equals("")) {
				query1 += " and mlo='" + mlo + "'";
			}
			if (!toString(validFrom).equals("")) {
				query1 += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!toString(validTo).equals("")) {
				query1 += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}

			query1 += "   " + ") l, (select sum(empty_rate) empty_rate,sum(laden_rate) laden_rate,sum(rate) rate, INVOICE_NO,sur_id,sum(laden_20) laden_20,sum(laden_40) laden_40,sum(laden_45) laden_45,sum(empty_20) empty_20,sum(empty_40) empty_40, "
+ "sum(empty_45) empty_45 from ( "
+ "select qty*rate  rate,INVOICE_NO,sur_id, "
		+" case when  container_type not like 'M%' then  qty*rate else 0 end   laden_rate,"
		+"case when  container_type   like 'M%' then  qty*rate else 0 end   empty_rate,"
+ "case when container_type like '%20' and container_type not like 'M%' then  qty else 0 end laden_20, "
+ "case when container_type like '%40' and container_type not like 'M%' then  qty else 0 end  laden_40, "
+ "case when container_type like '%45' and container_type not like 'M%' then qty else 0 end  as laden_45 , "
+ "case when container_type like '%20' and container_type  like 'M%' then  qty else 0 end empty_20, "
+ "case when container_type like '%40' and container_type  like 'M%' then  qty else 0 end  empty_40, "
+ "case when container_type like '%45' and container_type  like 'M%' then qty else 0 end  as empty_45  from invoice_con_dtl,container_type_master "
+ "where container_type_master.container_type_id=invoice_con_dtl.container_id  ) a group by INVOICE_NO,sur_id) i,bill_of_lading_hdr b,SINGLEINVOICE_BL_DTL sd, SINGLEINVOICE_HDR sh,surcharge_master sm "
					+ " where l.loading_id=loading_no and b.bl_no = sd.bl_no"
					+ " and sd.INVOICE_NO = sh.INVOICE_NO and sd.INVOICE_NO = i.INVOICE_NO and SUR_ID=SUR_CODE  ";

			System.out.println("query1"+query1);
			List container = getContainer();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query1);
			double rev = 0.0f;
			double sumofqty = 0.0f;
			for (Map row : rows) {

				VesselWiseAuditorsReportBean beans = new VesselWiseAuditorsReportBean();
				beans.setEmptyrev(toDouble(String.valueOf(row.get("emptyrev"))));
				beans.setLadenrev(toDouble(String.valueOf(row.get("ladenrev"))));
				beans.setVoyage(String.valueOf(row.get("VOYAGE_id")));
				beans.setPol(toString(String.valueOf(row.get("pol"))));
				beans.setPod(toString(String.valueOf(row.get("pod"))));
				beans.setFpod(toString(String.valueOf(row.get("fpod"))));
				beans.setMlo(toString(String.valueOf(row.get("mlo"))));
				beans.setMloname(toString(String.valueOf(row.get("mlo"))));
				beans.setSlotac(toString(String.valueOf(row.get("slotcode"))));
				beans.setQuotation(toString(String.valueOf(row.get("QUOTATION_NO"))));
				beans.setInvoiceNo(toString(String.valueOf(row.get("INVOICE_NO"))));
				beans.setSurcharge(toString(String.valueOf(row.get("sur_name"))));
				beans.setSailingdate(toString(String.valueOf(row.get("SAILING_DT"))));
				beans.setM20qty(toInteger(String.valueOf(row.get("empty_20"))));
				beans.setM40qty(toInteger(String.valueOf(row.get("empty_40"))));
				beans.setM45qty(toInteger(String.valueOf(row.get("empty_45"))));
				beans.setD20qty(toInteger(String.valueOf(row.get("laden_20"))));
				beans.setD40qty(toInteger(String.valueOf(row.get("laden_40"))));
				beans.setD45qty(toInteger(String.valueOf(row.get("laden_45"))));
				beans.setLadenrate(toDouble(String.valueOf(row.get("laden_rate"))));
				beans.setEmptyrate(toDouble(String.valueOf(row.get("empty_rate"))));
				beans.setLadenteus(toInteger(String.valueOf(row.get("Ladenteus"))));
				beans.setEmptyteus(toInteger(String.valueOf(row.get("Emptyteus"))));
				
				HashMap<String, Double> qtyrateMap = new HashMap<>();
				rev = 0.0f;
				sumofqty = 0.0f;
			 
				List<Map<String, Object>> raterows1 = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.GET_QUOTATION_RATE,
						new Object[] {  toString(String.valueOf(row.get("QUOTATION_NO"))),
								row.get("pol"), row.get("fpod") ,toString(String.valueOf(row.get("sur_id"))) , toString(String.valueOf(row.get("QUOTATION_NO"))),
								row.get("pol"), row.get("fpod"),toString(String.valueOf(row.get("sur_id"))) });

				
				for (Map raterow : raterows1) {
					beans.setM20rate(toDouble(String.valueOf(raterow.get("M20"))));
					beans.setM40rate(toDouble(String.valueOf(raterow.get("M40"))));
					beans.setM45rate(toDouble(String.valueOf(raterow.get("M45"))));
					beans.setD20rate(toDouble(String.valueOf(raterow.get("D20"))));
					beans.setD40rate(toDouble(String.valueOf(raterow.get("D40"))));
					beans.setD45rate(toDouble(String.valueOf(raterow.get("D45"))));
					 
				}
				List<Map<String, Object>> creditrow = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.creditQuery, new Object[] {
						row.get("INVOICE_NO"), row.get("SUR_ID") });
				beans.setCreditNo("-");
				beans.setCreditAmt(0.0);
				for (Map credit : creditrow) {
					beans.setCreditNo(toString(String.valueOf(credit.get("creditnote_no"))));
					beans.setCreditAmt(toDouble(String.valueOf(credit.get("CREDITNOTE_AMOUNT"))));
				}
				List<Map<String, Object>> lodamt = jdbcTemplate.queryForList(
						VesselWiseAuditorsReportQueryUtil.LoadingAmount,
						new Object[] { row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no"),
								row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no") });
				for (Map amount : lodamt) {
					beans.setOogSlot(toString(String.valueOf(amount.get("OOG_SLOT_LOSS"))));
					beans.setRemarks(toString(String.valueOf(amount.get("REMARKS"))));
					beans.setSailingdate(toString(String.valueOf(amount.get("SAILING_DT"))));
					beans.setOogAmt(toDouble(String.valueOf(amount.get("oogAmt"))));
					beans.setPhcNo(toString(String.valueOf(amount.get("invoice_no"))));
					beans.setPhcAmt(toDouble(String.valueOf(amount.get("invoice_amt"))));
					beans.setDebitNo(toString(String.valueOf(amount.get("DEBITNOTE_NO"))));
					beans.setDebitAmt(toDouble(String.valueOf(amount.get("DEBITNOTE_AMOUNTUSD"))));

				}
				rev = toDouble(String.valueOf(row.get("rev")));
				sumofqty = Float.parseFloat(String.valueOf(row.get("sumqty")));
				 
				beans.setInvoiceAmt(toDouble(String.valueOf(row.get("total"))));
				beans.setQtyrate(qtyrateMap);
				beans.setTotalteus(toInteger(String.valueOf(sumofqty)));
				beans.setRevenue(toDouble(String.valueOf(row.get("laden_rate")))+toDouble(String.valueOf(row.get("empty_rate"))));
				lVesselWiseAuditorsReportBean.add(beans);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0212","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lVesselWiseAuditorsReportBean;

	}

	@Override
public List<VesselWiseAuditorsReportBean> generateDynamicInvoiceContainer(VesselWiseAuditorsReportBean bean) {


		List<VesselWiseAuditorsReportBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		String vessel = bean.getVessel();
		String voyage = bean.getVoyage();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String mlo = bean.getMlo();
		String validFrom = bean.getValidFrom();
		String validTo = bean.getValidTo();
		String slotac = bean.getSlotac();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (!toString(pol).isEmpty()) {
				String[] polarr = pol.split("-");
				pol = polarr[1];
			}
			if (!toString(pod).isEmpty()) {
				String[] podarr = pod.split("-");
				pod = podarr[1];
			}
			
			String query1 = "      select distinct  ladenteus,emptyteus,sh.total,l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE) slotcode,  sd.INVOICE_NO,  "
					+ "   b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,loading_no,sh.QUOTATION_NO,sur_id,sur_name,l.M20 M20qty, l.M40 M40qty,  l.M45 M45qty,"
					+ "  l.D20 D20qty,  l.D40 D40qty,  l.D45 D45qty,  l.R20 R20qty, "
					+ " l.R40 R40qty,  l.OOG20 OOG20qty,  l.OOG40 OOG40qty,  l.RI20 RI20qty,  l.RI40 RI40qty,"
					
					+ "  (l.RI20*1)+(l.M20*1)+(l.M40*2)+(l.M45*2)+(l.D20*1)+(l.D40*2)+"
					+ "(l.D45*2)+(l.R20*1)+(l.R40*2)+(l.OOG20*1)+"
					+ " (l.OOG40*2)+(l.RI40*2)+(IMCO_20*1)+(IMCO_40*2)+(FLEXI_20*1)+(FLEXI_40*2) as sumqty,to_char(l.SAILING_DT,'DD/MM/YYYY') SAILING_DT,rate rev"
					+ ",laden_20,laden_40,laden_45,empty_20,empty_40,empty_45,empty_rate,laden_rate,empty_20*M20+empty_40*M40+empty_45*M45 emptyrev ,(d20+r20+ri20+oog20+flexi_20+imco_20)*laden_20+(d40+d45+r40+ri40+oog40+flexi_40+imco_40)*laden_40 as ladenrev  from  (     SELECT LOADING_ID,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,"
					+ "  LOADING_DT,  VOYAGE_ID,  BOOK_DTL_ID,  POL,  POD,  POT,  FPOD,    MLO,   COUNTRY_OF_ORIGIN,  FORWARDING_AGENT,  FORWARDING_AGENT_REF,"
					+ " PLACE_OF_RECEIPT,  FREIGHT_TO_PAID_AT,  CONSIGNEE,  NOTIFY_PARTY,  NO_OF_TEUS,  TOTAL_WEIGHT,  OOG_SLOT_LOSS,"
					+ " MH40,  DH40,  RH40,  DI20,  DI40,  STATUS,  PORT_SEQUENCE,  REMARKS,  CREATED_BY,  CREATED_DT,  MODIFIED_BY,  MODIFIED_DT,"
					+ "  APPROVED_BY,  APPROVED_DT,  TRANSSHIPMENT_COMPLETION_FLAG,  EXVOYAGE,  BL_GENERATED,  UNLOCK_BY,  UNLOCK_DT,  SAILING_DT,"
					+ "  POD_SEQ,  SLOT_CODE,  FLAG,  IMCO_FLAG,  FLEXI_FLAG,  DRAFT_APPROVED_BY,  DRAFT_APPROVED_DT,  MI20,  MI40,   STACK_TYPE,"
					+ " POT2,  POT3,  POT4, ((d20+r20+ri20+oog20+flexi_20+imco_20) +2*(d40+d45+r40+ri40+oog40+flexi_40+imco_40)) ladenteus,(m20+2*(m40+m45)) emptyteus, M20,  M40,  M45,  D20,  D40,  D45,  R20,  R40,  OOG20,  OOG40,  RI20,  RI40,  INCHARGE,  INVOICE_TO,"
					+ " SHIPMENT,  SUBSLOT,  WO_NO,    TOTAL_MOVES  FROM LOADING_SUMMARY "
					+ "where  VOYAGE_id LIKE '"
					+ toString(voyage)
					+ "%' and pol LIKE '" + toString(pol) + "%'  " + " and pod LIKE '" + toString(pod) + "%'" + "";
			if (!toString(slotac).equals("")) {
				query1 += " and slot_code='" + slotac + "'";
			}

			if (!toString(mlo).equals("")) {
				query1 += " and mlo='" + mlo + "'";
			}
			if (!toString(validFrom).equals("")) {
				query1 += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!toString(validTo).equals("")) {
				query1 += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}

			query1 += "   " + ") l"
					
+ " inner join bill_of_lading_hdr b on l.loading_id=loading_no "
+ " left join SINGLEINVOICE_BL_DTL sd on b.bl_no = sd.bl_no"
+ " left join  SINGLEINVOICE_HDR sh on  sd.INVOICE_NO = sh.INVOICE_NO"
+ " left join (select sum(empty_rate) empty_rate,sum(laden_rate) laden_rate,sum(rate) rate, INVOICE_NO,sur_id,sum(laden_20) laden_20,sum(laden_40) laden_40,sum(laden_45) laden_45,sum(empty_20) empty_20,sum(empty_40) empty_40, "
+ "sum(empty_45) empty_45 from ( "
+ "select qty*rate  rate,INVOICE_NO,sur_id, "
		+" case when  container_type not like 'M%' then  qty*rate else 0 end   laden_rate,"
		+"case when  container_type   like 'M%' then  qty*rate else 0 end   empty_rate,"
+ "case when container_type like '%20' and container_type not like 'M%' then  qty else 0 end laden_20, "
+ "case when container_type like '%40' and container_type not like 'M%' then  qty else 0 end  laden_40, "
+ "case when container_type like '%45' and container_type not like 'M%' then qty else 0 end  as laden_45 , "
+ "case when container_type like '%20' and container_type  like 'M%' then  qty else 0 end empty_20, "
+ "case when container_type like '%40' and container_type  like 'M%' then  qty else 0 end  empty_40, "
+ "case when container_type like '%45' and container_type  like 'M%' then qty else 0 end  as empty_45  from invoice_con_dtl,container_type_master "
+ "where container_type_master.container_type_id=invoice_con_dtl.container_id  ) a group by INVOICE_NO,sur_id) i on sd.INVOICE_NO = i.INVOICE_NO"  
+ "  left join surcharge_master sm   on SUR_ID=SUR_CODE  ";

			System.out.println("query1"+query1);
			List container = getContainer();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query1);
			double rev = 0.0f;
			double sumofqty = 0.0f;
			for (Map row : rows) {

				VesselWiseAuditorsReportBean beans = new VesselWiseAuditorsReportBean();
				beans.setEmptyrev(toDouble(String.valueOf(row.get("emptyrev"))));
				beans.setLadenrev(toDouble(String.valueOf(row.get("ladenrev"))));
				beans.setVoyage(String.valueOf(row.get("VOYAGE_id")));
				beans.setPol(toString(String.valueOf(row.get("pol"))));
				beans.setPod(toString(String.valueOf(row.get("pod"))));
				beans.setFpod(toString(String.valueOf(row.get("fpod"))));
				beans.setMlo(toString(String.valueOf(row.get("mlo"))));
				beans.setMloname(toString(String.valueOf(row.get("mlo"))));
				beans.setSlotac(toString(String.valueOf(row.get("slotcode"))));
				beans.setQuotation(toString(String.valueOf(row.get("QUOTATION_NO"))));
				beans.setInvoiceNo(toString(String.valueOf(row.get("INVOICE_NO"))));
				beans.setSurcharge(toString(String.valueOf(row.get("sur_name"))));
				beans.setSailingdate(toString(String.valueOf(row.get("SAILING_DT"))));
				beans.setM20qty(toInteger(String.valueOf(row.get("empty_20"))));
				beans.setM40qty(toInteger(String.valueOf(row.get("empty_40"))));
				beans.setM45qty(toInteger(String.valueOf(row.get("empty_45"))));
				beans.setD20qty(toInteger(String.valueOf(row.get("laden_20"))));
				beans.setD40qty(toInteger(String.valueOf(row.get("laden_40"))));
				beans.setD45qty(toInteger(String.valueOf(row.get("laden_45"))));
				beans.setLadenrate(toDouble(String.valueOf(row.get("laden_rate"))));
				beans.setEmptyrate(toDouble(String.valueOf(row.get("empty_rate"))));
				beans.setLadenteus(toInteger(String.valueOf(row.get("Ladenteus"))));
				beans.setEmptyteus(toInteger(String.valueOf(row.get("Emptyteus"))));
				
				HashMap<String, Double> qtyrateMap = new HashMap<>();
				rev = 0.0f;
				sumofqty = 0.0f;
			 
				List<Map<String, Object>> raterows1 = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.GET_QUOTATION_RATE,
						new Object[] {  toString(String.valueOf(row.get("QUOTATION_NO"))),
								row.get("pol"), row.get("fpod") ,toString(String.valueOf(row.get("sur_id"))) , toString(String.valueOf(row.get("QUOTATION_NO"))),
								row.get("pol"), row.get("fpod"),toString(String.valueOf(row.get("sur_id"))) });

				
				for (Map raterow : raterows1) {
					beans.setM20rate(toDouble(String.valueOf(raterow.get("M20"))));
					beans.setM40rate(toDouble(String.valueOf(raterow.get("M40"))));
					beans.setM45rate(toDouble(String.valueOf(raterow.get("M45"))));
					beans.setD20rate(toDouble(String.valueOf(raterow.get("D20"))));
					beans.setD40rate(toDouble(String.valueOf(raterow.get("D40"))));
					beans.setD45rate(toDouble(String.valueOf(raterow.get("D45"))));
					 
				}
				List<Map<String, Object>> creditrow = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.creditQuery, new Object[] {
						row.get("INVOICE_NO"), row.get("SUR_ID") });
				beans.setCreditNo("-");
				beans.setCreditAmt(0.0);
				for (Map credit : creditrow) {
					beans.setCreditNo(toString(String.valueOf(credit.get("creditnote_no"))));
					beans.setCreditAmt(toDouble(String.valueOf(credit.get("CREDITNOTE_AMOUNT"))));
				}
				List<Map<String, Object>> lodamt = jdbcTemplate.queryForList(
						VesselWiseAuditorsReportQueryUtil.LoadingAmount,
						new Object[] { row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no"),
								row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no") });
				for (Map amount : lodamt) {
					beans.setOogSlot(toString(String.valueOf(amount.get("OOG_SLOT_LOSS"))));
					beans.setRemarks(toString(String.valueOf(amount.get("REMARKS"))));
					beans.setSailingdate(toString(String.valueOf(amount.get("SAILING_DT"))));
					beans.setOogAmt(toDouble(String.valueOf(amount.get("oogAmt"))));
					beans.setPhcNo(toString(String.valueOf(amount.get("invoice_no"))));
					beans.setPhcAmt(toDouble(String.valueOf(amount.get("invoice_amt"))));
					beans.setDebitNo(toString(String.valueOf(amount.get("DEBITNOTE_NO"))));
					beans.setDebitAmt(toDouble(String.valueOf(amount.get("DEBITNOTE_AMOUNTUSD"))));

				}
				rev = toDouble(String.valueOf(row.get("rev")));
				sumofqty = Float.parseFloat(String.valueOf(row.get("sumqty")));
				 
				beans.setInvoiceAmt(toDouble(String.valueOf(row.get("total"))));
				beans.setQtyrate(qtyrateMap);
				beans.setTotalteus(toInteger(String.valueOf(sumofqty)));
				beans.setRevenue(toDouble(String.valueOf(row.get("laden_rate")))+toDouble(String.valueOf(row.get("empty_rate"))));
				lVesselWiseAuditorsReportBean.add(beans);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return lVesselWiseAuditorsReportBean;

	
	}
	public List<VesselWiseAuditorsReportBean> generateDynamicInvoiceContainer_old(VesselWiseAuditorsReportBean bean) {
		List<VesselWiseAuditorsReportBean> lVesselWiseAuditorsReportBean = new ArrayList<>();
		String vessel = toString(bean.getVessel());
		String voyage = toString(bean.getVoyage());
		String pol = toString(bean.getPol());
		String pod = toString(bean.getPod());
		String mlo = toString(bean.getMlo());
		String validFrom = toString(bean.getValidFrom());
		String validTo = toString(bean.getValidTo());
		String slotac = toString(bean.getSlotac());
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (!toString(pol).isEmpty()) {
				String[] polarr = pol.split("-");
				pol = polarr[1];
			}
			if (!toString(pod).isEmpty()) {
				String[] podarr = pod.split("-");
				pod = podarr[1];
			}
			String query1 = " select * from LOADING_SUMMARY " + "where  VOYAGE_id LIKE '" + voyage + "%' and pol LIKE '" + pol + "%'  "
					+ " and pod LIKE '" + pod + "%'" + "";
			if (!slotac.equals("")) {
				query1 += " and slot_code='" + slotac + "'";
			}

			if (!mlo.equals("")) {
				query1 += " and mlo='" + mlo + "'";
			}
			if (!toString(validFrom).equals("")) {
				query1 += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!toString(validTo).equals("")) {
				query1 += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}

			String loading = "   select distinct l.pol,l.pod,l.fpod,to_char(l.sailing_dt,'dd/mm/yyyy') sailing_dt,l.mlo, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE) slotcode, sh.QUOTATION_NO,"
					+ " sd.INVOICE_NO,  b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,sh.QUOTATION_NO,l.loading_id,l.M20,  l.M40,  l.M45,  l.D20,  l.D40,  l.D45,  l.R20,  l.R40,"
					+ " l.OOG20,  l.OOG40,  l.RI20,  l.RI40 ,(l.M20*1)+(l.M40)*2+(l.M45*2)+(l.D20*1)+(l.D40*2)+(l.D45*2)+(l.R20*1)+(l.R40*2)+ (l.OOG20*1)+(l.OOG40*2)+(l.RI20*1)+(l.RI40*2)+(IMCO_20*1)+(IMCO_40*2)+(FLEXI_20*1)+(FLEXI_40*2) as sumqty "
					+ " from ("
					+ query1
					+ ") l"
					+ " left join  bill_of_lading_hdr b on loading_id=loading_no "
					+ " left join SINGLEINVOICE_BL_DTL sd on b.bl_no = sd.bl_no "
					+ " left join SINGLEINVOICE_HDR sh on sd.INVOICE_NO = sh.INVOICE_NO";

			
			List container = getContainer();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(loading);
			double rev = 0.0f;
			float sumofqty = 0.0f;
			for (Map row : rows) {

				VesselWiseAuditorsReportBean objVesselWiseAuditorsReportBean = new VesselWiseAuditorsReportBean();

				String quotationNo = toString(String.valueOf(row.get("QUOTATION_NO")));
				objVesselWiseAuditorsReportBean.setQuotation(quotationNo);

				rev = 0.0f;
				sumofqty = 0.0f;
				List<Map<String, Object>> lodamt = jdbcTemplate.queryForList(
						VesselWiseAuditorsReportQueryUtil.LoadingAmount,
						new Object[] { row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no"),
								row.get("loading_no"), row.get("loading_no"), row.get("loading_no"), row.get("loading_no") });
				for (Map amount : lodamt) {
					objVesselWiseAuditorsReportBean.setOogSlot(toString(String.valueOf(amount.get("OOG_SLOT_LOSS"))));
					objVesselWiseAuditorsReportBean.setRemarks(toString(String.valueOf(amount.get("REMARKS"))));
					objVesselWiseAuditorsReportBean.setSailingdate(toString(String.valueOf(amount.get("SAILING_DT"))));
					objVesselWiseAuditorsReportBean.setOogAmt(toDouble(String.valueOf(amount.get("oogAmt"))));
					objVesselWiseAuditorsReportBean.setPhcNo(toString(String.valueOf(amount.get("invoice_no"))));
					objVesselWiseAuditorsReportBean.setPhcAmt(toDouble(String.valueOf(amount.get("invoice_amt"))));
					objVesselWiseAuditorsReportBean.setDebitNo(toString(String.valueOf(amount.get("DEBITNOTE_NO"))));
					objVesselWiseAuditorsReportBean.setDebitAmt(toDouble(String.valueOf(amount.get("DEBITNOTE_AMOUNTUSD"))));

				}
				objVesselWiseAuditorsReportBean.setSailingdate(toString(String.valueOf(row.get("SAILING_DT"))));
				if (!quotationNo.isEmpty()) {
					List<Map<String, Object>> quotsur = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.QuotationSurchrge, new Object[] {
							row.get("QUOTATION_NO"), row.get("INVOICE_NO") });
					for (Map surQuot : quotsur) {
						HashMap<String, Double> qtyrateMap = new HashMap<>();
						VesselWiseAuditorsReportBean sbean = new VesselWiseAuditorsReportBean();
						sbean.setVoyage(toString(String.valueOf(row.get("VOYAGE_id"))));
						sbean.setPol(toString(toString(String.valueOf(row.get("pol")))));
						sbean.setPod(toString(toString(String.valueOf(row.get("pod")))));
						sbean.setFpod(toString(toString(String.valueOf(row.get("fpod")))));
						sbean.setMlo(toString(toString(String.valueOf(row.get("mlo")))));
						sbean.setMloname(toString(toString(String.valueOf(row.get("mlo")))));
						sbean.setSlotac(toString(toString(String.valueOf(row.get("slotcode")))));
						sbean.setQuotation(toString(toString(String.valueOf(row.get("QUOTATION_NO")))));

						sbean.setSurcharge(toString(String.valueOf(surQuot.get("sur_name"))));
						sbean.setOogSlot(toString(objVesselWiseAuditorsReportBean.getOogSlot()));
						sbean.setRemarks(toString(objVesselWiseAuditorsReportBean.getRemarks()));
						sbean.setSailingdate(toString(objVesselWiseAuditorsReportBean.getSailingdate()).isEmpty()?"-":toString(objVesselWiseAuditorsReportBean.getSailingdate()));
						sbean.setOogAmt(objVesselWiseAuditorsReportBean.getOogAmt()==0.0?0.0:objVesselWiseAuditorsReportBean.getOogAmt());
						sbean.setPhcNo(toString(objVesselWiseAuditorsReportBean.getPhcNo()).isEmpty()?"-":toString(objVesselWiseAuditorsReportBean.getPhcNo()));
								
						sbean.setPhcAmt(objVesselWiseAuditorsReportBean.getPhcAmt()==0.0?0.0:objVesselWiseAuditorsReportBean.getPhcAmt());
						sbean.setDebitNo(toString(objVesselWiseAuditorsReportBean.getDebitNo()).isEmpty()?"-":toString(objVesselWiseAuditorsReportBean.getDebitNo()));
						sbean.setDebitAmt(objVesselWiseAuditorsReportBean.getDebitAmt()==0.0?0.0:objVesselWiseAuditorsReportBean.getDebitAmt());
								

						String invoiceno = toString(String.valueOf(surQuot.get("INVOICE_NO")));
						if (!invoiceno.isEmpty()) {
							sbean.setInvoiceQuot(quotationNo);
							sbean.setInvoiceNo(invoiceno);

						} else {
							sbean.setInvoiceQuot("-");
							sbean.setInvoiceNo("-");
						}
						List<Map<String, Object>> creditrow = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.creditQuery, new Object[] {
								row.get("INVOICE_NO"), surQuot.get("SUR_ID") });
						sbean.setCreditNo("-");
						sbean.setCreditAmt(0.0);
						for (Map credit : creditrow) {
							sbean.setCreditNo(toString(String.valueOf(credit.get("creditnote_no"))));
							sbean.setCreditAmt(toDouble(String.valueOf(credit.get("CREDITNOTE_AMOUNT"))));
						}
					
						List<Map<String, Object>> invoiceAmount = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.InvoiceAmountQuery,
								new Object[] { surQuot.get("SUR_ID"), row.get("INVOICE_NO") });
						sbean.setInvoiceAmt(0.0);
						for (Map invoiceAmountrow : invoiceAmount) {
							sbean.setInvoiceAmt(toDouble(String.valueOf(invoiceAmountrow.get("Amount_usd"))));

						}

						qtyrateMap.put("M20qty", toDouble(String.valueOf(row.get("M20"))));
						qtyrateMap.put("M40qty", toDouble(String.valueOf(row.get("M40"))));
						qtyrateMap.put("M45qty", toDouble(String.valueOf(row.get("M45"))));
						qtyrateMap.put("D20qty", toDouble(String.valueOf(row.get("D20"))));
						qtyrateMap.put("D40qty", toDouble(String.valueOf(row.get("D40"))));
						qtyrateMap.put("D45qty", toDouble(String.valueOf(row.get("D45"))));
						qtyrateMap.put("R20qty", toDouble(String.valueOf(row.get("R20"))));
						qtyrateMap.put("R40qty",toDouble(String.valueOf(row.get("R40"))));
						qtyrateMap.put("OOG20qty", toDouble(String.valueOf(row.get("OOG20"))));
						qtyrateMap.put("OOG40qty", toDouble(String.valueOf(row.get("OOG40"))));
						qtyrateMap.put("RI20qty", toDouble(String.valueOf(row.get("RI20"))));
						qtyrateMap.put("RI40qty", toDouble(String.valueOf(row.get("RI40"))));
						

						List<Map<String, Object>> raterows = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.GET_QUOTATION_CHARGES_DATA,
								new Object[] { toString(String.valueOf(row.get("QUOTATION_NO"))),
										row.get("pol"), row.get("fpod") });

						  
						if (raterows.size() > 0) {
							for (Map raterow : raterows) {
								qtyrateMap.put("M20rate", toDouble(String.valueOf(raterow.get("M20"))));
								qtyrateMap.put("M40rate", toDouble(String.valueOf(raterow.get("M40"))));
								qtyrateMap.put("M45rate", toDouble(String.valueOf(raterow.get("M45"))));
								qtyrateMap.put("D20rate", toDouble(String.valueOf(raterow.get("D20"))));
								qtyrateMap.put("D40rate", toDouble(String.valueOf(raterow.get("D40"))));
								qtyrateMap.put("D45rate", toDouble(String.valueOf(raterow.get("D45"))));
								qtyrateMap.put("R20rate", toDouble(String.valueOf(raterow.get("R20"))));
								qtyrateMap.put("R40rate", toDouble(String.valueOf(raterow.get("R40"))));
								qtyrateMap.put("OOG20rate", toDouble(String.valueOf(raterow.get("OOG20"))));
								qtyrateMap.put("OOG40rate", toDouble(String.valueOf(raterow.get("OOG40"))));
								qtyrateMap.put("RI20rate", toDouble(String.valueOf(raterow.get("RI20"))));
								qtyrateMap.put("RI40rate", toDouble(String.valueOf(raterow.get("RI40"))));

								rev = toDouble(String.valueOf(surQuot.get("rate")));
							}
						} else {
							qtyrateMap.put("M20rate", 0.0);
							qtyrateMap.put("M40rate", 0.0);
							qtyrateMap.put("M45rate", 0.0);
							qtyrateMap.put("D20rate",0.0);
							qtyrateMap.put("D40rate", 0.0);
							qtyrateMap.put("D45rate", 0.0);
							qtyrateMap.put("R20rate",0.0);
							qtyrateMap.put("R40rate", 0.0);
							qtyrateMap.put("OOG20rate", 0.0);
							qtyrateMap.put("OOG40rate", 0.0);
							qtyrateMap.put("RI20rate", 0.0);
							qtyrateMap.put("RI40rate", 0.0);
							rev = 0.0;
						}

						if ("SC0001".equals(surQuot.get("SUR_NO"))) {

							sumofqty = Float.parseFloat(String.valueOf(row.get("sumqty")));

						} else {
							sumofqty = 0.0f;
						}

						sbean.setQtyrate(qtyrateMap);
						sbean.setTotalteus(toInteger(String.valueOf(sumofqty)));
						sbean.setRevenue(toDouble(String.valueOf(rev)));
						lVesselWiseAuditorsReportBean.add(sbean);
					}
				} else {
					HashMap<String, Double> qtyrateMap = new HashMap<>();
					VesselWiseAuditorsReportBean sbean = new VesselWiseAuditorsReportBean();
					sbean.setVoyage(String.valueOf(row.get("VOYAGE_id")));
					sbean.setPol(toString(String.valueOf(row.get("pol"))));
					sbean.setPod(toString(String.valueOf(row.get("pod"))));
					sbean.setFpod(toString(String.valueOf(row.get("fpod"))));
					sbean.setMlo(toString(String.valueOf(row.get("mlo"))));
					sbean.setMloname(toString(toString(String.valueOf(row.get("mlo")))));
					sbean.setSlotac(toString(String.valueOf(row.get("slotcode"))));

					sbean.setSurcharge("");
					sbean.setOogSlot(objVesselWiseAuditorsReportBean.getOogSlot());
					sbean.setRemarks(objVesselWiseAuditorsReportBean.getRemarks());
					sbean.setSailingdate(objVesselWiseAuditorsReportBean.getSailingdate());
					sbean.setOogAmt(objVesselWiseAuditorsReportBean.getOogAmt());
					sbean.setPhcNo(objVesselWiseAuditorsReportBean.getPhcNo());
					sbean.setPhcAmt(objVesselWiseAuditorsReportBean.getPhcAmt());
					sbean.setDebitNo(objVesselWiseAuditorsReportBean.getDebitNo());
					sbean.setDebitAmt(objVesselWiseAuditorsReportBean.getDebitAmt());
					sbean.setInvoiceQuot("-");
					sbean.setInvoiceNo("-");
					sbean.setInvoiceAmt(0.0);
					sbean.setCreditNo("-");
					sbean.setCreditAmt(0.0);
					

					qtyrateMap.put("M20qty", toDouble(String.valueOf(row.get("M20"))));
					qtyrateMap.put("M20rate", 0.0);
					qtyrateMap.put("M40qty", toDouble(String.valueOf(row.get("M40"))));
					qtyrateMap.put("M40rate", 0.0);
					qtyrateMap.put("M45qty", toDouble(String.valueOf(row.get("M45"))));
					qtyrateMap.put("M45rate", 0.0);
					qtyrateMap.put("D20qty", toDouble(String.valueOf(row.get("D20"))));
					qtyrateMap.put("D20rate", 0.0);
					qtyrateMap.put("D40qty", toDouble(String.valueOf(row.get("D40"))));
					qtyrateMap.put("D40rate", 0.0);
					qtyrateMap.put("D45qty", toDouble(String.valueOf(row.get("D45"))));
					qtyrateMap.put("D45rate", 0.0);
					qtyrateMap.put("R20qty", toDouble(String.valueOf(row.get("R20"))));
					qtyrateMap.put("R20rate",0.0);
					qtyrateMap.put("R40qty", toDouble(String.valueOf(row.get("R40"))));
					qtyrateMap.put("R40rate", 0.0);
					qtyrateMap.put("OOG20qty", toDouble(String.valueOf(row.get("OOG20"))));
					qtyrateMap.put("OOG20rate", 0.0);
					qtyrateMap.put("OOG40qty", toDouble(String.valueOf(row.get("OOG40"))));
					qtyrateMap.put("OOG40rate", 0.0);
					qtyrateMap.put("RI20qty", toDouble(String.valueOf(row.get("RI20"))));
					qtyrateMap.put("RI20rate", 0.0);
					qtyrateMap.put("RI40qty", toDouble(String.valueOf(row.get("RI40"))));
					qtyrateMap.put("RI40rate", 0.0);

					sumofqty = Float.parseFloat(String.valueOf(row.get("sumqty")));

					sbean.setQtyrate(qtyrateMap);
					sbean.setTotalteus(toInteger(String.valueOf(sumofqty)));
					sbean.setRevenue(toDouble(String.valueOf(rev)));
					lVesselWiseAuditorsReportBean.add(sbean);
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return lVesselWiseAuditorsReportBean;
	}
	
	public int toInteger(String value) {
		int val=0;
		try {
			if (value == null || value.equals("null") || value.isEmpty()) {
				value = "0.0";
			}else{
				val=Integer.parseInt(value);
			}
		} catch (Exception e) {
			val = 0;
		}
		return val;

	}


	public double toDouble(String value) {
		double val=0.0;
		try {
			if (value == null || value.equals("null") || value.isEmpty()) {
				value = "0.0";
			}else{
				val=Double.parseDouble(value);
			}
		} catch (Exception e) {
			val = 0.0;
		}
		return val;

	}

	public String toString(String value) {
		try {
			if (value == null || value.equals("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
		}
		return value;

	}

	public List getContainer() {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.containersQuery);

			for (Map row : rows) {

				lTransQuotBean.add(row.get("CONTAINER_TYPE_ID"));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}
	
	
	@Override
	public List invoiceDateWiseexcelexport(VesselWiseAuditorsReportBean objWholeData) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String  CustomerAcctHead = jdbcTemplate.queryForObject(VesselWiseAuditorsReportQueryUtil.sgetCustomerAcctHead, new Object[] { objWholeData.getMlo() }, String.class);
			rows = jdbcTemplate.queryForList(VesselWiseAuditorsReportQueryUtil.sgetinvoiceDateWiseexcelexportData, new Object[] { objWholeData.getInvoiceValidFrom(),objWholeData.getInvoiceValidTo(),CustomerAcctHead });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in invoiceDateWiseexcelexport", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0212","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<VesselWiseAuditorsReportBean> getgeneralinvoiceDtls(VesselWiseAuditorsReportBean bean) {
		
		List<VesselWiseAuditorsReportBean> lbean=new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println("Vessel Wise Audit Report : " + bean.getVoyage()+" "+bean.getVessel() );
			
			String voygeNo = "%",vessel="%",whrCon="";
			if (bean.getVoyage() != null && !bean.getVoyage().trim().isEmpty()) {
				voygeNo = bean.getVoyage();
			}
			if (bean.getVessel() != null && !bean.getVessel().trim().isEmpty()) {
				vessel = bean.getVessel();
			}
			
			System.out.println("WHERE CONDITION: "+whrCon);
			
			if ( bean.getVoyage() != null && !bean.getVoyage().trim().isEmpty()) {
//				System.out.println("");
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  ", new Object[] {
						voygeNo, bean.getSlotac() + "%" });
				
              System.out.println("GI Details-> " + FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  ");
				for (Map row : rows) {
					VesselWiseAuditorsReportBean bean1 =new VesselWiseAuditorsReportBean();
					bean1.setId(String.valueOf(row.get("invoice_no")));
					double d=Double.parseDouble(String.valueOf(row.get("bc_amount")));  

					bean1.setText1(d);


					bean1.setMloName(String.valueOf(row.get("customer")));				 
					bean1.setSubject(String.valueOf(row.get("subject")));
					lbean.add(bean1);
				}
			}
		 
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in s", e);
		}
		return lbean;
	}
	
	
}
