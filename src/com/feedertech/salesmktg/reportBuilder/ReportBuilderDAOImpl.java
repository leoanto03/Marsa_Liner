package com.feedertech.salesmktg.reportBuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Repository
public class ReportBuilderDAOImpl implements ReportBuilderDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ReportBuilderDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<ReportBuilderBean> getList(ReportBuilderBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<ReportBuilderBean> objbean = new ArrayList<ReportBuilderBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String whereCond = " where 1=1 ";
		try {
			
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && (bean.getToDate() == null || bean.getToDate().isEmpty()) ) {
				whereCond = whereCond + " and  VACD.from_date::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";
			}
			if ( (bean.getFromDate() == null || bean.getFromDate().isEmpty()) && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + "  and VACD.to_Date::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')";
			}
			
			if ( bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and (VACD.from_date::date,VACD.to_Date::date ) overlaps (to_date('" + bean.getFromDate() + "','dd/mm/yyyy'),to_date('"+bean.getToDate()+"','dd/mm/yyyy')) ";
			}
			
			if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
				whereCond = whereCond + " and  h.VESSEL_CODE ='" + bean.getVesselCode() + "'";
			}
			if (bean.getVessel() != null && !bean.getVessel().isEmpty()) {
				whereCond = whereCond + " and  h.VESSEL_CODE ='" + bean.getVessel() + "'";
			}
			
			
			if (bean.getCharterCode() != null && !bean.getCharterCode().isEmpty()) {
				whereCond = whereCond + " and CHARTERER_CODE ='" + bean.getCharterCode() + "'";
			}
				objbean = jdbcTemplate.query(ReportBuilderQueryUtil.GET_NEW_LIST + whereCond + "group by  h.VESSEL_CODE , vessel_name,CHARTERER_CODE,VACD.from_Date,VACD.to_Date,on_hire_date,VACD.CHARTER_HIRE_AMOUNT,VACD.JV_CHARTER_HIRE_AMOUNT, VACD.ADD_COMM,h.communication, "
						+ "VACD.LASHING,VACD.OWNERS_EXPENSES ORDER BY vesselCode,VACD.to_Date",new BeanPropertyRowMapper<ReportBuilderBean>(ReportBuilderBean.class));
	
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0353","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objbean;
	}
	@Override
	public List<ReportBuilderBean> getVesselData(String formCode, String userId) {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_VESSEL_DATA, new Object[] { formCode, userId });

			for (Map row : rows) {
				System.out.println(formCode);
				System.out.println(userId);
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("id")));
				bean.setText(String.valueOf(row.get("text")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getVoyageData(String vessel) {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_VOYAGE_DATA, new Object[] { vessel });

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("VOYAGE_ID")));
				bean.setText(String.valueOf(row.get("VOYAGE_ID")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getLocationData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_LOCATION_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("country_id")));
				bean.setText(String.valueOf(row.get("country_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getActivityData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_ACTIVITY_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("activity_code")));
				bean.setText(String.valueOf(row.get("activity_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getPortData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_PORT_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("port_code")));
				bean.setText(String.valueOf(row.get("port_code")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getCostCenterData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_COSTCENTER_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("cost_code")));
				bean.setText(String.valueOf(row.get("cost_centre_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getServiceData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_SERVICE_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("sector_code")));
				bean.setText(String.valueOf(row.get("sector_code")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;

	}

	@Override
	public List<ReportBuilderBean> getSlotData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_SLOT_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("mlo_code")));
				bean.setText(String.valueOf(row.get("mlo_short_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> getCustomerData() {
		List<ReportBuilderBean> list = new ArrayList<ReportBuilderBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_CUSTOMER_MASTER_DATA);

			for (Map row : rows) {
				ReportBuilderBean bean = new ReportBuilderBean();
				bean.setId(String.valueOf(row.get("mlo_code")));
				bean.setText(String.valueOf(row.get("mlo_short_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<ReportBuilderBean> viewReport(ReportBuilderBean reportBuilderBean) {
		List<ReportBuilderBean> reportBuilderBeanList = new ArrayList<ReportBuilderBean>();
		List<ReportHeaderBean> reportGroupHeadTemp = new ArrayList<ReportHeaderBean>();
		try {
			// System.out.println(reportBuilderBean.getVessel());
			// System.out.println(reportBuilderBean.getVoyage());
			// System.out.println(reportBuilderBean.getCustomer());
			// System.out.println(reportBuilderBean.getPol());

			String whereCondition = " ls.voyage_id=v.voyage_id and v.vessel_id=vs.vessel_code and ";
			String joinConditions = "";
			if (reportBuilderBean.getVessel() != null && !reportBuilderBean.getVessel().isEmpty()) {
				whereCondition = whereCondition + " v.vessel_id ='" + reportBuilderBean.getVessel() + "' and ";
			}

			if (reportBuilderBean.getVoyage() != null && !reportBuilderBean.getVoyage().isEmpty()) {
				whereCondition = whereCondition + " ls.VOYAGE_ID ='" + reportBuilderBean.getVoyage() + "' and ";
			}
			if (reportBuilderBean.getCustomer() != null && !reportBuilderBean.getCustomer().isEmpty()) {
				whereCondition = whereCondition + " ls.MLO ='" + reportBuilderBean.getCustomer() + "' and ";

			}
			if (reportBuilderBean.getPol() != null && !reportBuilderBean.getPol().isEmpty()) {
				whereCondition = whereCondition + " ls.POL='" + reportBuilderBean.getPol() + "' and ";
			}
			if (reportBuilderBean.getPod() != null && !reportBuilderBean.getPod().isEmpty()) {
				whereCondition = whereCondition + " ls.POD='" + reportBuilderBean.getPod() + "' and ";
			}
			if (reportBuilderBean.getPot() != null && !reportBuilderBean.getPot().isEmpty()) {
				whereCondition = whereCondition + " ls.POT='" + reportBuilderBean.getPot() + "' and ";
			}
			if (reportBuilderBean.getSlotact() != null && !reportBuilderBean.getSlotact().isEmpty()) {
				whereCondition = whereCondition + " ls.slot_code='" + reportBuilderBean.getSlotact() + "' and ";
			}
			if (reportBuilderBean.getService() != null && !reportBuilderBean.getService().isEmpty()) {
				whereCondition = whereCondition + " v.sector_id='" + reportBuilderBean.getService() + "' and ";
			}

			if (reportBuilderBean.getLocation() != null && !reportBuilderBean.getLocation().isEmpty()) {
				whereCondition = whereCondition + " V.COMPANY_WISE='" + reportBuilderBean.getLocation() + "' and ";
			}

			if (reportBuilderBean.getFromDate() != null && !reportBuilderBean.getFromDate().isEmpty()) {
				whereCondition = whereCondition + " ls.loading_dt>=to_date('" + reportBuilderBean.getFromDate() + "','DD/MM/YYYY') and ";
			}
			if (reportBuilderBean.getToDate() != null && !reportBuilderBean.getToDate().isEmpty()) {
				whereCondition = whereCondition + " ls.loading_dt<=to_date('" + reportBuilderBean.getToDate() + "','DD/MM/YYYY') and ";
			}
			if (reportBuilderBean.getActivity() != null && !reportBuilderBean.getActivity().isEmpty()) {
				whereCondition = whereCondition + " v.ACTIVITY_CODE='" + reportBuilderBean.getActivity() + "' and ";
			}

			// System.out.println("Where=" + whereCondition);
			HashMap<String, String> groupHeadNamesMp = new HashMap<String, String>();
			groupHeadNamesMp.put("VESSEL", "v.vessel_id,vs.vessel_name ");
			groupHeadNamesMp.put("VOYAGE", "ls.VOYAGE_ID");
			groupHeadNamesMp.put("SLOT A/C", "ls.slot_code ");
			groupHeadNamesMp.put("POL", "ls.pol");
			groupHeadNamesMp.put("POD", "ls.pod");
			groupHeadNamesMp.put("POT", "ls.pot");
			groupHeadNamesMp.put("SERVICE", "v.sector_id");
			groupHeadNamesMp.put("CUSTOMER", "ls.MLO");
			groupHeadNamesMp.put("REMARKS", "ls.remarks");
			groupHeadNamesMp.put("WO_NO", "ls.wo_no");
			groupHeadNamesMp.put("IM5.1", "im51");
			groupHeadNamesMp.put("STACK", "ls.stack_type");
			groupHeadNamesMp.put("IMCharge", "ls.incharge");
			groupHeadNamesMp.put("INVOICE TO", "ls.invoice_to");
			groupHeadNamesMp.put("SHIPMENT", "ls.shipment");
			groupHeadNamesMp.put("FROM DATE", "vs.from_date");
			groupHeadNamesMp.put("TO DATE", "vs.to_date");
			/*groupHeadNamesMp.put("ON HIRE# DATE", "vs.from_date as fromDate");
			groupHeadNamesMp.put("CHARTER HIRE AMOUNT", "vs.to_date as toDate");
			groupHeadNamesMp.put("JV CHARTER HIRE AMOUNT", "vs.from_date as fromDate");
			groupHeadNamesMp.put("TOTAL CHARGES", "vs.to_date as toDate");
			groupHeadNamesMp.put("OWNER EXPENSES", "vs.from_date as fromDate");
			groupHeadNamesMp.put("COMMISSION", "vs.to_date as toDate");
			groupHeadNamesMp.put("COMMUNICATION", "vs.from_date as fromDate");
			groupHeadNamesMp.put("LASHING", "vs.to_date as toDate");
			groupHeadNamesMp.put("CHARTER EXPENSES", "vs.from_date as fromDate");
			groupHeadNamesMp.put("NET DUE AMOUNT", "vs.to_date as toDate");*/

			HashMap<String, String> groupHeadNamesSelMp = new HashMap<String, String>();
			groupHeadNamesSelMp.put("VESSEL", "v.vessel_id,vs.vessel_name as vessel");
			groupHeadNamesSelMp.put("VOYAGE", "ls.VOYAGE_ID as voyage");
			groupHeadNamesSelMp.put("SLOT A/C", "ls.slot_code");
			groupHeadNamesSelMp.put("POL", "ls.pol");
			groupHeadNamesSelMp.put("POD", "ls.pod");
			groupHeadNamesSelMp.put("POT", "ls.pot");
			groupHeadNamesSelMp.put("SERVICE", "v.sector_id ");
			groupHeadNamesSelMp.put("CUSTOMER", "ls.MLO");
			groupHeadNamesSelMp.put("REMARKS", "ls.remarks remarks");
			groupHeadNamesSelMp.put("WO_NO", "ls.wo_no woNo");
			groupHeadNamesSelMp.put("IM5.1", "'' im51");
			groupHeadNamesSelMp.put("STACK", "ls.stack_type stack");
			groupHeadNamesSelMp.put("IMCharge", "ls.incharge imCharge");
			groupHeadNamesSelMp.put("INVOICE TO", "ls.invoice_to invoiceTo");
			groupHeadNamesSelMp.put("SHIPMENT", "ls.shipment shipment");


			HashMap<String, String> headNamesMp = new HashMap<String, String>();
			headNamesMp.put("FROM DATE", "vs.from_date as fromDate");
			headNamesMp.put("TO DATE", "vs.to_date as toDate");
			/*headNamesMp.put("ON HIRE DATE", "vs.from_date as fromDate");
			headNamesMp.put("CHARTER HIRE AMOUNT", "v.chater_hire_cost as toDate");
			headNamesMp.put("JV CHARTER HIRE AMOUNT", "vs.from_date as fromDate");
			headNamesMp.put("TOTAL CHARGES", "vs.to_date as toDate");
			headNamesMp.put("OWNER EXPENSES", "vs.from_date as fromDate");
			headNamesMp.put("COMMISSION", "vs.to_date as toDate");
			headNamesMp.put("COMMUNICATION", "vs.from_date as fromDate");
			headNamesMp.put("LASHING", "vs.to_date as toDate");
			headNamesMp.put("CHARTER EXPENSES", "vs.from_date as fromDate");
			headNamesMp.put("NET DUE AMOUNT", "vs.to_date as toDate");*/
			headNamesMp.put("D20", "sum(D20) D20");
			headNamesMp.put("D40", "sum(D40) D40");
			headNamesMp.put("D45", "sum(D45) D45");
			headNamesMp.put("M20", "sum(M20) M20");
			headNamesMp.put("M40", "sum(M40) M40");
			headNamesMp.put("M45", "sum(M45) M45");
			headNamesMp.put("R20", "sum(R20) R20");
			headNamesMp.put("R40", "sum(R40) R40");
			headNamesMp.put("OOG20", "sum(OOG20) OOG20");
			headNamesMp.put("OOG40", "sum(OOG40) OOG40");
			headNamesMp.put("RI20", "sum(RI20) RI20");
			headNamesMp.put("RI40", "sum(RI40) RI40");
			headNamesMp.put("TOTAL TEUS", "sum(((M20+D20+R20+OOG20+RI20)+2*(M40+M45+D40+D45+R40+RI40+OOG40))) as totalteus");
			headNamesMp.put("RH40", "sum(RH40) RH40");
			headNamesMp.put("DH40", "sum(DH40) DH40");
			headNamesMp.put("MH40", "sum(MH40) MH40");
			headNamesMp.put("DI20", "sum(DI20) DI20");
			headNamesMp.put("DI40", "sum(DI40) DI40");
			headNamesMp.put("MI20", "sum(MI20) MI20");
			headNamesMp.put("MI40", "sum(MI40) MI40");
			headNamesMp.put("OOG SLOT LOSS", "sum(OOG_SLOT_LOSS) oogSlotLoss");
			headNamesMp.put("TOTAL WEIGHT", "sum(ls.total_weight) totalWeight");
			headNamesMp.put("FLEXI", "0 as flexi");
			headNamesMp.put("TOTAL EMPTY", "sum((ls.M20+ ls.M40 + ls.M45)) totalEmpty");
			headNamesMp.put("TOTAL REEFER", "sum((ls.RI20+ ls.RI40)) totalReefer");
			headNamesMp.put("TOTAL OOGSLOT", "sum((ls.OOG20+ ls.OOG40)) totaloogSlot");
			headNamesMp.put("TOTAL EMPTY MOVES", "sum((2*(ls.M20+ ls.M40 +   ls.M45))) totalEmptyMoves");
			headNamesMp.put("TOTAL LADEN MOVES",
					"sum((2*(ls.M20+ls.D20+ls.R20+ls.OOG20+ls.M40+ls.M45+ls.D40+ls.D45+ls.R40+ls.OOG40))) totalLatentMoves");
			headNamesMp.put("TOTAL MOVES",
					"sum((2*(ls.M20+ls.D20+ls.R20+ls.OOG20+ls.M40+ls.M45+ls.D40+ls.D45+ls.R40+ls.OOG40)+2*(ls.M20+ ls.M40 + ls.M45))) totalMoves");

			String selectCondition = "", groupHeaderCondition = "", groupHeaderSelectCoulmn = "", joinColumn = "";
			for (ReportHeaderBean reportHdr : reportBuilderBean.getHeaderList()) {
				if (headNamesMp.get(reportHdr.getTitle().toUpperCase()) != null) {
					selectCondition = selectCondition + headNamesMp.get(reportHdr.getTitle().toUpperCase()) + ",";

				}
			}
			
			reportGroupHeadTemp.addAll(reportBuilderBean.getGroupHeaderList());
			reportGroupHeadTemp.addAll(reportBuilderBean.getHeaderList());
			//reportBuilderBean.getGroupHeaderList().addAll(reportBuilderBean.getHeaderList());
			// System.out.println("Select=" + selectCondition);
			for (ReportHeaderBean reportGroupHdr : reportGroupHeadTemp) {
				// System.out.println(groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()));
				if (groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) != null) {
					groupHeaderCondition = groupHeaderCondition + groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ",";
					if(groupHeadNamesSelMp.get(reportGroupHdr.getTitle().toUpperCase()) !=null){
						groupHeaderSelectCoulmn = groupHeaderSelectCoulmn + groupHeadNamesSelMp.get(reportGroupHdr.getTitle().toUpperCase()) + ",";
					}
					
					if (reportGroupHdr.getTitle().trim().equalsIgnoreCase("CUSTOMER")) {
						joinConditions = joinConditions + ",mlo_master mlo ";
						whereCondition = whereCondition + " ls.MLO=mlo.mlo_code and ";
						selectCondition = selectCondition + "mlo.mlo_name as customer,";
						groupHeaderCondition = groupHeaderCondition + "mlo.mlo_name,";
					}

					if (reportGroupHdr.getTitle().trim().equalsIgnoreCase("Slot A/c")) {
						joinConditions = joinConditions + ",mlo_master sa ";
						whereCondition = whereCondition + " ls.slot_code=sa.mlo_code and ";
						selectCondition = selectCondition + "sa.mlo_name as slotact,";
						groupHeaderCondition = groupHeaderCondition + "sa.mlo_name,";
					}
					if (reportGroupHdr.getTitle().trim().equalsIgnoreCase("Slot A/c")) {
						joinConditions = joinConditions + ",sector_master sec ";
						whereCondition = whereCondition + " v.sector_id =sec.sector_code and ";
						selectCondition = selectCondition + "sec.sector_name as service,";
						groupHeaderCondition = groupHeaderCondition + "sec.sector_name,";
					}

				}
			}
			// System.out.println("Group by=" + groupHeaderCondition);
			String query = "";
			if (selectCondition.trim().length() > 0) {
				selectCondition = selectCondition.trim().substring(0, selectCondition.trim().length() - 1);
				query += "Select " + groupHeaderSelectCoulmn + selectCondition + " from  loading_summary ls, voyage v,vessel_master vs "
						+ joinConditions;
			}
			if (whereCondition.trim().length() >= 3) {
				whereCondition = whereCondition.trim().substring(0, whereCondition.trim().length() - 3);
				query += "where " + whereCondition;
			}
			if (groupHeaderCondition.trim().length() >= 3) {
				groupHeaderCondition = groupHeaderCondition.trim().substring(0, groupHeaderCondition.trim().length() - 1);
				query += " group by " + groupHeaderCondition;
			}

			System.out.println("Query=" + query);

			reportBuilderBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<ReportBuilderBean>(ReportBuilderBean.class));

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return reportBuilderBeanList;
	}
}