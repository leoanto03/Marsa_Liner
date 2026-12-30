package com.feedertech.operations.kpiDashboard;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportQueryUtil;

@Repository
@Transactional
public class KpiDashboardDaoImpl implements KpiDashboardDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	GeneralInvoiceDao generalInvoiceDao;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;
	
	@Autowired
	ExportLogDAO exportdao;

	 

	@Override
	public KpiDashboardResultBean getberthDelayChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
			String service = "";
 			if(vesselPerf.getService() == null ||vesselPerf.getService().isEmpty()) {
				service = "";
			}else {
				service = vesselPerf.getService();
			}
			String query = "select * from get_worstperformer_details_new('" + vesselPerf.getFromDate() + "','" + vesselPerf.getToDate() + "','" + service + "')";
			String query1 = "select * from get_worstperformer_drilldown('" + vesselPerf.getFromDate() + "','" + vesselPerf.getToDate() + "','" + service + "')";

			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));

			
// 			System.out.println(query);
// 			System.out.println(query1);
 			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
				result.setPortCode(bean.getPortCode()); 
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1()))); 
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay()))); 
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime()))); 
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setTotalTeus(bean.getTotalTeus());
				modifiedSearchList.add(result); 
			}
			resultBean.setSearchList(modifiedSearchList);
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
 			     result1.setPortCode(bean1.getPortCode()); 
 		  	     result1.setVoyageCode(bean1.getVoyageCode()); 
 		    	 result1.setBerthingDelay1(Double.valueOf(numberFormat.format(bean1.getBerthingDelay1()))); 
 			     result1.setBerthStay(Double.valueOf(numberFormat.format(bean1.getBerthStay())));
 			     result1.setPortStay(Double.valueOf(numberFormat.format(bean1.getPortStay()))); 
 			     result1.setIdlePostTime(Double.valueOf(numberFormat.format(bean1.getIdlePostTime()))); 
 			     result1.setBerthProd(Double.valueOf(numberFormat.format(bean1.getBerthProd())));
 			     result1.setIdleBerth(Double.valueOf(numberFormat.format(bean1.getIdleBerth())));
  			     result1.setTotalTeus(bean1.getTotalTeus());
  			     result1.setAnchored(bean1.getAnchored());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setSearchListdata(modifiedSearchList1);

			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}



	@Override
	public KpiDashboardResultBean getWaitingChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
			String service = "";
			String whereCond = "";
			if(vesselPerf.getWaitingService() == null ||vesselPerf.getWaitingService().isEmpty()) {
				service = "";
			}else {
				service = vesselPerf.getWaitingService();
			}
			String query = "select * from get_worstperformer_details_new('" + vesselPerf.getWaitingfromDate() + "','" + vesselPerf.getWaitingtoDate() + "','" + service + "')";
			String query1 = "select * from get_worstperformer_drilldown('" + vesselPerf.getWaitingfromDate() + "','" + vesselPerf.getWaitingtoDate() + "','" + service + "')";

			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));

			
// 			System.out.println(query);
// 			System.out.println(query1);
 			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
				result.setPortCode(bean.getPortCode()); 
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1()))); 
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay()))); 
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime()))); 
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setTotalTeus(bean.getTotalTeus());
				modifiedSearchList.add(result); 
			}
			resultBean.setWaitingTimeData(modifiedSearchList);
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
 			     result1.setPortCode(bean1.getPortCode()); 
 		  	     result1.setVoyageCode(bean1.getVoyageCode()); 
 		    	 result1.setBerthingDelay1(Double.valueOf(numberFormat.format(bean1.getBerthingDelay1()))); 
 			     result1.setBerthStay(Double.valueOf(numberFormat.format(bean1.getBerthStay())));
 			     result1.setPortStay(Double.valueOf(numberFormat.format(bean1.getPortStay()))); 
 			     result1.setIdlePostTime(Double.valueOf(numberFormat.format(bean1.getIdlePostTime()))); 
 			     result1.setBerthProd(Double.valueOf(numberFormat.format(bean1.getBerthProd())));
 			     result1.setIdleBerth(Double.valueOf(numberFormat.format(bean1.getIdleBerth())));
  			     result1.setTotalTeus(bean1.getTotalTeus());
  			     result1.setAnchored(bean1.getAnchored());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setWaitingTimeDrill(modifiedSearchList1);

			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}



	@Override
	public KpiDashboardResultBean getProductivityChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
			String service = "";
 			if(vesselPerf.getProdService() == null ||vesselPerf.getProdService().isEmpty()) {
				service = "";
			}else {
				service = vesselPerf.getProdService();
			}
			String query = "select * from get_worstperformer_details_new('" + vesselPerf.getProdfromDate() + "','" + vesselPerf.getProdtoDate() + "','" + service + "')";
			String query1 = "select * from get_worstperformer_drilldown('" + vesselPerf.getProdfromDate() + "','" + vesselPerf.getProdtoDate() + "','" + service + "')";

			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));

			
// 			System.out.println(query);
// 			System.out.println(query1);
 			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
				result.setPortCode(bean.getPortCode()); 
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1()))); 
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay()))); 
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime()))); 
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setTotalTeus(bean.getTotalTeus());
				modifiedSearchList.add(result); 
			}
			resultBean.setProductivityData(modifiedSearchList);
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
 			     result1.setPortCode(bean1.getPortCode()); 
 		  	     result1.setVoyageCode(bean1.getVoyageCode()); 
 		    	 result1.setBerthingDelay1(Double.valueOf(numberFormat.format(bean1.getBerthingDelay1()))); 
 			     result1.setBerthStay(Double.valueOf(numberFormat.format(bean1.getBerthStay())));
 			     result1.setPortStay(Double.valueOf(numberFormat.format(bean1.getPortStay()))); 
 			     result1.setIdlePostTime(Double.valueOf(numberFormat.format(bean1.getIdlePostTime()))); 
 			     result1.setBerthProd(Double.valueOf(numberFormat.format(bean1.getBerthProd())));
 			     result1.setIdleBerth(Double.valueOf(numberFormat.format(bean1.getIdleBerth())));
  			     result1.setTotalTeus(bean1.getTotalTeus());
  			     result1.setAnchored(bean1.getAnchored());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setProductivityDrill(modifiedSearchList1);

			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}



	@Override
	public KpiDashboardResultBean getBunkerChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
 		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
 			String whereCond = "";
 
 			//vessel part
			if(vesselPerf.getBunkerVessel() != null && !vesselPerf.getBunkerVessel().isEmpty()) { 
					whereCond += " and voyage ilike '" + vesselPerf.getBunkerVessel() + "%' ";
			}
			if(vesselPerf.getBunkerVoyage() != null && !vesselPerf.getBunkerVoyage().isEmpty()) { 
					whereCond += " and voyage = '" + vesselPerf.getBunkerVoyage() + "' ";
			}
			
			if(vesselPerf.getBunkerService() != null && !vesselPerf.getBunkerService().isEmpty()) { 
					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getBunkerService() + "',',')) ";
			} 
			
 
			String query = 
					"SELECT Fohs_cons, Go_cons, Fovls_cons, Lsmgo_cons,proforma_fo_cons,proforma_go_cons, proforma_fovls_cons, proforma_lsmgo_cons, monthd, Quarterpart "
							+ "	FROM ( "
							+ "  SELECT SUM(COALESCE(CAST(fo_consumption AS NUMERIC), 0)) AS Fohs_cons, "
							+ "    SUM(COALESCE(CAST(go_consumption AS NUMERIC), 0)) AS Go_cons, "
							+ "    SUM(COALESCE(CAST(fovls_consumption AS NUMERIC), 0)) AS Fovls_cons, "
							+ "    SUM(COALESCE(CAST(lsmgo_consumption AS NUMERIC), 0)) AS Lsmgo_cons,"
							+ "		SUM(COALESCE((fo_proforma_cons), 0)) as proforma_fo_cons, "
							+ "		SUM(COALESCE((go_proforma_cons), 0)) as proforma_go_cons, "
							+ "		SUM(COALESCE((vlsfo_proforma_cons), 0)) as proforma_fovls_cons, "
							+ "		SUM(COALESCE((lsmgo_proforma_cons), 0)) as proforma_lsmgo_cons, "
							+ "    extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd, "
							+ "    extract(quarter from completiondate::date) quarterpart "
							+ "  FROM voyage_details vd join voyage v on v.voyage_id = vd.voyage "
							+ " LEFT JOIN get_proforma_bunker_cons(vd.voyage) pc ON true "
							+ "  WHERE completiondate::date >= to_date('" + vesselPerf.getBunkerfromDate() + "', 'dd/mm/yyyy') "
							+ "    AND completiondate::date <= to_date('" + vesselPerf.getBunkertoDate() + "', 'dd/mm/yyyy') "  +whereCond+ " "
							+ "  GROUP BY Quarterpart, monthd "
							+ "  HAVING COUNT(fo_consumption) = COUNT(*) AND COUNT(go_consumption) = COUNT(*) "
							+ "    AND COUNT(fovls_consumption) = COUNT(*) AND COUNT(lsmgo_consumption) = COUNT(*) "
							+ "   ) AS derived_table "
							+ "ORDER BY "
							+ "  EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')), "
							+ "  EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
					 
					 
			 
			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
   
// 			System.out.println(query);
   			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
				result.setMonthd(bean.getMonthd());  
				result.setFohs_cons(Double.valueOf(numberFormat.format(bean.getFohs_cons()))); 
				result.setGo_cons(Double.valueOf(numberFormat.format(bean.getGo_cons())));
				result.setFovls_cons(Double.valueOf(numberFormat.format(bean.getFovls_cons()))); 
				result.setLsmgo_cons(Double.valueOf(numberFormat.format(bean.getLsmgo_cons()))); 
				result.setProforma_fo_cons(Double.valueOf(numberFormat.format(bean.getProforma_fo_cons())));
				result.setProforma_go_cons(Double.valueOf(numberFormat.format(bean.getProforma_go_cons())));
				result.setProforma_fovls_cons(Double.valueOf(numberFormat.format(bean.getProforma_fovls_cons())));
				result.setProforma_lsmgo_cons(Double.valueOf(numberFormat.format(bean.getProforma_lsmgo_cons())));
				result.setQuarterpart(bean.getQuarterpart());
 				modifiedSearchList.add(result); 
			}
			resultBean.setBunkerData(modifiedSearchList); 
			
			
			// SETTING BUNKER COST DATA 
			
			query = "select fohsCost, goCost, fovlsCost, lsmgoCost, proformaFoCost, proformaGoCost, proformaFovlsCost, proformaLsmgoCost, monthd, Quarterpart "
					+ " from"
					+ "	("
					+ " select"
					+ "		SUM(coalesce(cast(fo_bunker_consumption_cost as numeric), 0)) as fohsCost,"
					+ "		SUM(coalesce(cast(go_bunker_consumption_cost as numeric), 0)) as goCost,"
					+ "		SUM(coalesce(cast(fovls_bunker_consumption_cost as numeric), 0)) as fovlsCost,"
					+ "		SUM(coalesce(cast(gols_bunker_consumption_cost as numeric), 0)) as lsmgoCost,"
					+ "		SUM(coalesce(null_or_empty(v.fo_rvbunker_cost,'0')::numeric)) as proformaFoCost,"
					+ "		SUM(coalesce(null_or_empty(v.go_rvbunker_cost,'0')::numeric)) as proformaGoCost,"
					+ "		SUM(coalesce(null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric)) as proformaFovlsCost,"
					+ "		SUM(coalesce(null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric)) as proformaLsmgoCost,"
					+ "		extract(month"
					+ "	from"
					+ "		completiondate::date) || '~' || get_year_by_date(completiondate::date) monthd,"
					+ "		extract(quarter"
					+ "	from"
					+ "		completiondate::date) quarterpart"
					+ "	from"
					+ "		voyage_details vd"
					+ "	join voyage v on"
					+ "		v.voyage_id = vd.voyage"
					+ "	where"
					+ "		completiondate::date >= to_date('" + vesselPerf.getBunkerfromDate() + "', 'dd/mm/yyyy')"
					+ "		and completiondate::date <= to_date('" + vesselPerf.getBunkertoDate() + "', 'dd/mm/yyyy') "  + whereCond + " "
					+ "	group by"
					+ "		Quarterpart,"
					+ "		monthd"
					+ "	having"
					+ "		COUNT(fo_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(go_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(fovls_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(gols_bunker_consumption_cost) = COUNT(*) ) as derived_table	"
					+ "	order by extract(year from TO_DATE(monthd, 'MM/YYYY')), "
					+ "	extract(month from TO_DATE(monthd, 'MM/YYYY')) asc";
			
			searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			
// 			System.out.println(query);
			List<KpiDashboardtBean> ModifiedSearchListForBunkerCost = new ArrayList<>();
			
			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
				DecimalFormat numberFormat = new DecimalFormat("#.0"); 
				
				result.setMonthd(bean.getMonthd());  
				result.setFohsCost(Double.valueOf(numberFormat.format(bean.getFohsCost()))); 
				result.setGoCost(Double.valueOf(numberFormat.format(bean.getGoCost())));
				result.setFovlsCost(Double.valueOf(numberFormat.format(bean.getFovlsCost()))); 
				result.setLsmgoCost(Double.valueOf(numberFormat.format(bean.getLsmgoCost()))); 
				result.setProformaFoCost(Double.valueOf(numberFormat.format(bean.getProformaFoCost())));
				result.setProformaGoCost(Double.valueOf(numberFormat.format(bean.getProformaGoCost())));
				result.setProformaFovlsCost(Double.valueOf(numberFormat.format(bean.getProformaFovlsCost())));
				result.setProformaLsmgoCost(Double.valueOf(numberFormat.format(bean.getProformaLsmgoCost())));
				result.setQuarterpart(bean.getQuarterpart());
				ModifiedSearchListForBunkerCost.add(result); 
			}
			resultBean.setBunkerCostData(ModifiedSearchListForBunkerCost); 
			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getBunkerDrill(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
 		try {
			String whereCond = ""; 
			String whereCond1 = ""; 
			//vessel part
			if(vesselPerf.getBunkerVessel() != null && !vesselPerf.getBunkerVessel().isEmpty()) { 
					whereCond += " and voyage ilike '" + vesselPerf.getBunkerVessel() + "%' ";
			}
			if(vesselPerf.getBunkerVoyage() != null && !vesselPerf.getBunkerVoyage().isEmpty()) { 
					whereCond += " and voyage = '" + vesselPerf.getBunkerVoyage() + "' ";
			}
			
			if(vesselPerf.getBunkerService() != null && !vesselPerf.getBunkerService().isEmpty()) { 
					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getBunkerService() + "',',')) ";
			}  
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty()) { 
				whereCond1 += "where monthd = '" + vesselPerf.getMonthd() + "' "; 
			}
			String query1 = 
					
					"SELECT voyage as voyage_no,Fohs_cons, Go_cons, Fovls_cons, Lsmgo_cons,proforma_fo_cons,proforma_go_cons, proforma_fovls_cons, proforma_lsmgo_cons, monthd, Quarterpart "
							+ "	FROM ( "
							+ "  SELECT SUM(COALESCE(CAST(fo_consumption AS NUMERIC), 0)) AS Fohs_cons, "
							+ "    SUM(COALESCE(CAST(go_consumption AS NUMERIC), 0)) AS Go_cons, "
							+ "    SUM(COALESCE(CAST(fovls_consumption AS NUMERIC), 0)) AS Fovls_cons, "
							+ "    SUM(COALESCE(CAST(lsmgo_consumption AS NUMERIC), 0)) AS Lsmgo_cons,"
							+ "		SUM(COALESCE((fo_proforma_cons), 0)) as proforma_fo_cons, "
							+ "		SUM(COALESCE((go_proforma_cons), 0)) as proforma_go_cons, "
							+ "		SUM(COALESCE((vlsfo_proforma_cons), 0)) as proforma_fovls_cons, "
							+ "		SUM(COALESCE((lsmgo_proforma_cons), 0)) as proforma_lsmgo_cons, "
							+ "    extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd, "
							+ "    extract(quarter from completiondate::date) quarterpart,voyage, RANK () OVER (  ORDER BY completiondate  )    rnk "
							+ "   FROM voyage_details vd join voyage v on v.voyage_id = vd.voyage "
							+ " LEFT JOIN get_proforma_bunker_cons(vd.voyage) pc ON true "
							+ "   WHERE completiondate::date >= to_date('" + vesselPerf.getBunkerfromDate() + "', 'dd/mm/yyyy') "
							+ "    AND completiondate::date <= to_date('" + vesselPerf.getBunkertoDate() + "', 'dd/mm/yyyy') " +whereCond+ "  "
							+ "   GROUP BY Quarterpart, monthd,voyage "
							+ "  HAVING COUNT(fo_consumption) = COUNT(*) AND COUNT(go_consumption) = COUNT(*) "
							+ "    AND COUNT(fovls_consumption) = COUNT(*) AND COUNT(lsmgo_consumption) = COUNT(*) "
							+ "   ) AS derived_table " +whereCond1+ "  "
							+ " ORDER BY rnk";
					
					
					
 			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
   
// 			System.out.println(query1); 
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
 			     result1.setVoyage_no(bean1.getVoyage_no()); 
  		    	 result1.setMonthd(bean1.getMonthd());
  		    	 result1.setFohs_cons(Double.valueOf(numberFormat.format(bean1.getFohs_cons()))); 
				 result1.setGo_cons(Double.valueOf(numberFormat.format(bean1.getGo_cons())));
				 result1.setFovls_cons(Double.valueOf(numberFormat.format(bean1.getFovls_cons()))); 
				 result1.setLsmgo_cons(Double.valueOf(numberFormat.format(bean1.getLsmgo_cons())));
				 result1.setProforma_fo_cons(Double.valueOf(numberFormat.format(bean1.getProforma_fo_cons())));
				 result1.setProforma_go_cons(Double.valueOf(numberFormat.format(bean1.getProforma_go_cons())));
				 result1.setProforma_fovls_cons(Double.valueOf(numberFormat.format(bean1.getProforma_fovls_cons())));
				 result1.setProforma_lsmgo_cons(Double.valueOf(numberFormat.format(bean1.getProforma_lsmgo_cons())));
				 result1.setQuarterpart(bean1.getQuarterpart());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setBunkerDataDrill(modifiedSearchList1);
	 

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public KpiDashboardResultBean getBunkerCostDrill(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		try {
			String whereCond = ""; 
			String whereCond1 = ""; 
			//vessel part
			if(vesselPerf.getBunkerVessel() != null && !vesselPerf.getBunkerVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + vesselPerf.getBunkerVessel() + "%' ";
			}
			if(vesselPerf.getBunkerVoyage() != null && !vesselPerf.getBunkerVoyage().isEmpty()) { 
				whereCond += " and voyage = '" + vesselPerf.getBunkerVoyage() + "' ";
			}
			
			if(vesselPerf.getBunkerService() != null && !vesselPerf.getBunkerService().isEmpty()) { 
				whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getBunkerService() + "',',')) ";
			}  
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty()) { 
				whereCond1 += "where monthd = '" + vesselPerf.getMonthd() + "' "; 
			}
			
			String query1 = "select voyage as voyage_no, fohsCost, goCost, fovlsCost, lsmgoCost, proformaFoCost, proformaGoCost, proformaFovlsCost, proformaLsmgoCost, monthd, Quarterpart"
							+ " from"
							+ "	("
							+ " select"
							+ "		SUM(coalesce(cast(fo_bunker_consumption_cost as numeric), 0)) as fohsCost,"
							+ "		SUM(coalesce(cast(go_bunker_consumption_cost as numeric), 0)) as goCost,"
							+ "		SUM(coalesce(cast(fovls_bunker_consumption_cost as numeric), 0)) as fovlsCost,"
							+ "		SUM(coalesce(cast(gols_bunker_consumption_cost as numeric), 0)) as lsmgoCost,"
							+ "		SUM(coalesce(null_or_empty(v.fo_rvbunker_cost,'0')::numeric)) as proformaFoCost,"
							+ "		SUM(coalesce(null_or_empty(v.go_rvbunker_cost,'0')::numeric)) as proformaGoCost,"
							+ "		SUM(coalesce(null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric)) as proformaFovlsCost,"
							+ "		SUM(coalesce(null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric)) as proformaLsmgoCost,"
							+ "		extract(month"
							+ "	from"
							+ "		completiondate::date) || '~' || get_year_by_date(completiondate::date) monthd,"
							+ "		extract(quarter"
							+ "	from"
							+ "		completiondate::date) quarterpart,"
							+ "		voyage,"
							+ "		rank() over (order by completiondate) rnk"
							+ "	from"
							+ "		voyage_details vd"
							+ "	join voyage v on"
							+ "		v.voyage_id = vd.voyage"
							+ "	where"
							+ "		completiondate::date >= to_date('" + vesselPerf.getBunkerfromDate() + "', 'dd/mm/yyyy')"
							+ "		and completiondate::date <= to_date('" + vesselPerf.getBunkertoDate() + "', 'dd/mm/yyyy')" + whereCond + " "
							+ "	group by"
							+ "		Quarterpart, monthd, voyage"
							+ "	having"
							+ "		COUNT(fo_bunker_consumption_cost) = COUNT(*)"
							+ "		and COUNT(go_bunker_consumption_cost) = COUNT(*)"
							+ "		and COUNT(fovls_bunker_consumption_cost) = COUNT(*)"
							+ "		and COUNT(gols_bunker_consumption_cost) = COUNT(*) ) as derived_table " + whereCond1 + " "
							+ "	order by rnk";
			
			
			
			searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			
// 			System.out.println(query1); 
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
				DecimalFormat numberFormat = new DecimalFormat("#.0");
				
				result1.setVoyage_no(bean1.getVoyage_no());
				result1.setMonthd(bean1.getMonthd());  
				result1.setFohsCost(Double.valueOf(numberFormat.format(bean1.getFohsCost()))); 
				result1.setGoCost(Double.valueOf(numberFormat.format(bean1.getGoCost())));
				result1.setFovlsCost(Double.valueOf(numberFormat.format(bean1.getFovlsCost()))); 
				result1.setLsmgoCost(Double.valueOf(numberFormat.format(bean1.getLsmgoCost()))); 
				result1.setProformaFoCost(Double.valueOf(numberFormat.format(bean1.getProformaFoCost())));
				result1.setProformaGoCost(Double.valueOf(numberFormat.format(bean1.getProformaGoCost())));
				result1.setProformaFovlsCost(Double.valueOf(numberFormat.format(bean1.getProformaFovlsCost())));
				result1.setProformaLsmgoCost(Double.valueOf(numberFormat.format(bean1.getProformaLsmgoCost())));
				result1.setQuarterpart(bean1.getQuarterpart());
				modifiedSearchList1.add(result1);
			}
			resultBean.setBunkerDataDrill(modifiedSearchList1);
			
			
			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getCharterChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
 			String whereCond = ""; 
			if(vesselPerf.getCharterService() != null && !vesselPerf.getCharterService().isEmpty()) { 
 					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getCharterService() + "',',')) ";  
			} 
			//vessel part
			if(vesselPerf.getCharterVessel() != null && !vesselPerf.getCharterVessel().isEmpty()) { 
				whereCond += " and voyage_id ilike '" + vesselPerf.getCharterVessel() + "%' ";
			}
			
			if(vesselPerf.getCharterVoyage() != null && !vesselPerf.getCharterVoyage().isEmpty()) { 
 					whereCond += " and voyage_id = '" + vesselPerf.getCharterVoyage() + "' "; 
					
			}
		 
 
			String query = "with base as ( "
					+ "  select vd.charter_hire_cost , null_or_empty( pc.proforma_charter,v.chater_hire_cost) proformaCharterCost,v.sector_id , "
					+ "extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd,  "
					+ "extract(quarter from completiondate::date) quarterpart  from voyage_details vd  "
					+ "join voyage v on v.voyage_id =vd.voyage "
					+ " LEFT JOIN get_proforma_cons(vd.voyage) pc ON true  where completiondate ::date>=to_date('" + vesselPerf.getCharterfromDate() +"','dd/mm/yyyy') "
					+ "and completiondate ::date<=to_date('" + vesselPerf.getChartertoDate() + "','dd/mm/yyyy') " +whereCond+ "  "
					+ " ) select sum(charter_hire_cost::numeric) charterHire, sum(proformaCharterCost) proformaCharterCost,monthd,quarterpart from base "
					+ "group by monthd,quarterpart ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
 
			String query1 = "select  voyage_id as voyage_no, vd.charter_hire_cost as charterHire,null_or_empty( pc.proforma_charter,0) proformaCharterCost, completiondate,v.sector_id ,"
					+ "get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd,  "
					+ "extract(quarter from completiondate::date) quarterpart  from voyage_details vd "
					+ " join voyage v on v.voyage_id =vd.voyage "
					+ "  LEFT JOIN get_proforma_cons(vd.voyage) pc ON true  where completiondate ::date>=to_date('" + vesselPerf.getCharterfromDate() + "','dd/mm/yyyy') "
					+ "and completiondate ::date<=to_date('" + vesselPerf.getChartertoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ " order by completiondate asc";

			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
  
// 			System.out.println(query);
// 			System.out.println(query1);
  			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
  			    
				result.setMonthd(bean.getMonthd());  
				result.setCharterHire(bean.getCharterHire());  
				result.setProformaCharterCost(bean.getProformaCharterCost());
				result.setQuarterpart(bean.getQuarterpart());
 				modifiedSearchList.add(result); 
			}
			resultBean.setCharterData(modifiedSearchList);
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
  			    
 			     result1.setVoyage_no(bean1.getVoyage_no()); 
  		    	 result1.setMonthd(bean1.getMonthd());
  		    	 result1.setCharterHire(bean1.getCharterHire()); 
				 result1.setQuarterpart(bean1.getQuarterpart());
 			     modifiedSearchList1.add(result1);
			}
			resultBean.setCharterDataDrill(modifiedSearchList1);
	 

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getCharterChartDrill(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
 			String whereCond = ""; 
			if(vesselPerf.getCharterService() != null && !vesselPerf.getCharterService().isEmpty()) { 
 					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getCharterService() + "',',')) ";  
			} 
			//vessel part
			if(vesselPerf.getCharterVessel() != null && !vesselPerf.getCharterVessel().isEmpty()) { 
				whereCond += " and voyage_id ilike '" + vesselPerf.getCharterVessel() + "%' ";
			}
			
			if(vesselPerf.getCharterVoyage() != null && !vesselPerf.getCharterVoyage().isEmpty()) { 
 					whereCond += " and voyage_id = '" + vesselPerf.getCharterVoyage() + "' "; 
					
			}
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty()) { 
				whereCond += " and extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) = '" + vesselPerf.getMonthd() + "' "; 
			}
			
			String query1 = "select  voyage_id as voyage_no, vd.charter_hire_cost as charterHire,null_or_empty( pc.proforma_charter,0) proformaCharterCost, completiondate,v.sector_id ,"
					+ "get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd,  "
					+ "extract(quarter from completiondate::date) quarterpart  from voyage_details vd "
					+ " join voyage v on v.voyage_id =vd.voyage "
					+ " LEFT JOIN get_proforma_cons(vd.voyage) pc ON true  where completiondate ::date>=to_date('" + vesselPerf.getCharterfromDate() + "','dd/mm/yyyy') "
					+ "and completiondate ::date<=to_date('" + vesselPerf.getChartertoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ " order by completiondate asc";

			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
  
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
  			    
 			     result1.setVoyage_no(bean1.getVoyage_no()); 
  		    	 result1.setMonthd(bean1.getMonthd());
  		    	 result1.setCharterHire(bean1.getCharterHire()); 
  		    	result1.setProformaCharterCost(bean1.getProformaCharterCost()); 
				 result1.setQuarterpart(bean1.getQuarterpart());
 			     modifiedSearchList1.add(result1);
			}
			resultBean.setCharterDataDrill(modifiedSearchList1);
	 

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getPortCostChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
		try {
 			String whereCond = "";
			if(vesselPerf.getPortService() != null && !vesselPerf.getPortService().isEmpty()) { 
 					whereCond += " and sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getPortService() + "',',')) ";
			} 
			
			//vessel part
			if(vesselPerf.getPortVessel() != null && !vesselPerf.getPortVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + vesselPerf.getPortVessel() + "%' ";
			}
			
			if(vesselPerf.getPortVoyage() != null && !vesselPerf.getPortVoyage().isEmpty()) { 
 					whereCond += " and voyage = '" + vesselPerf.getPortVoyage() + "' "; 
					
			}
 
			String query = "with portcst as ( "
					+ "  select sum(net_port_cost::numeric(18,2)) portCost, sum(null_or_empty( pc.proforma_port_cost,0)) proformaPortCost, "
					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd, "
					+ " extract(quarter from completiondate::date) quarterpart  from voyage_details vd "
					+ " join voyage v on v.voyage_id =vd.voyage  "
					+ " LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where  completiondate ::date>=to_date('" + vesselPerf.getPortfromDate() + "','dd/mm/yyyy') and "
					+ "completiondate ::date<=to_date('" + vesselPerf.getPorttoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ "  "
					+ " group by monthd,quarterpart "
					+ " ) select * from portcst  ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
 
			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
  
// 			System.out.println(query);
// 			System.out.println(query1);
  			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
  			    
				result.setMonthd(bean.getMonthd());  
				result.setPortCost(bean.getPortCost());
				result.setProformaPortCost(bean.getProformaPortCost());
				result.setQuarterpart(bean.getQuarterpart());
 				modifiedSearchList.add(result); 
			}
			resultBean.setPortCostData(modifiedSearchList);
			
			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getPortCostChartDrill(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		try {
 			String whereCond = "";
			if(vesselPerf.getPortService() != null && !vesselPerf.getPortService().isEmpty()) { 
 					whereCond += " and sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getPortService() + "',',')) ";
			} 
			
			//vessel part
			if(vesselPerf.getPortVessel() != null && !vesselPerf.getPortVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + vesselPerf.getPortVessel() + "%' ";
			}
			
			if(vesselPerf.getPortVoyage() != null && !vesselPerf.getPortVoyage().isEmpty()) { 
 					whereCond += " and voyage = '" + vesselPerf.getPortVoyage() + "' "; 
					
			}
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty()) { 
				whereCond += " and extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) = '" + vesselPerf.getMonthd() + "' "; 
			}
 
			String query1 = "select voyage as voyage_no , net_port_cost::numeric(18,2) portCost,null_or_empty( pc.proforma_port_cost,0) proformaPortCost, "
					+ "extract(month from   completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd, "
					+ " extract(quarter from completiondate::date) quarterpart  from voyage_details vd "
					+ " join voyage v on v.voyage_id =vd.voyage "
					+ "  LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where  completiondate ::date>=to_date('" + vesselPerf.getPortfromDate() + "','dd/mm/yyyy') and "
					+ "completiondate ::date<=to_date('" + vesselPerf.getPorttoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ " "
					+ " order by completiondate asc";

			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
  
// 			System.out.println(query);
// 			System.out.println(query1);
			
			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
			for (KpiDashboardtBean bean1 : searchList1) {
				KpiDashboardtBean result1 = new KpiDashboardtBean();
  			    
 			     result1.setVoyage_no(bean1.getVoyage_no()); 
  		    	 result1.setMonthd(bean1.getMonthd());
  		    	 result1.setPortCost(bean1.getPortCost()); 
  		    	 result1.setProformaPortCost(bean1.getProformaPortCost());
				 result1.setQuarterpart(bean1.getQuarterpart());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setPortCostDataDrill(modifiedSearchList1);
	 

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getMiscCostChart(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
//		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList = new ArrayList<>();
//		List<KpiDashboardtBean> searchList2 = new ArrayList<>();
		try {
 			String whereCond = "";
			if(vesselPerf.getMiscService() != null && !vesselPerf.getMiscService().isEmpty()) { 
 					whereCond += " and  sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getMiscService() + "',',')) ";
			} 
			
			//vessel part
			if(vesselPerf.getMiscVessel() != null && !vesselPerf.getMiscVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + vesselPerf.getMiscVessel() + "%' ";
			}
			
			if(vesselPerf.getMiscVoyage() != null && !vesselPerf.getMiscVoyage().isEmpty()) { 
 					whereCond += " and voyage = '" + vesselPerf.getMiscVoyage() + "' "; 
					
			}
 
			String query = "with base as (select  (coalesce(SUM(vd.misc_cost),0) + coalesce(SUM(vd.agency_cost),0) + coalesce(SUM(vd.itt_charges),0) + coalesce(SUM(vd.barging_fee),0) +\r\n"
					+ "coalesce(SUM(vd.lashing_unlashing_charges),0) + coalesce(SUM(vd.dardanelles_charges),0) + coalesce(SUM(vd.port_change_charges),0) + coalesce(SUM(vd.suez_canal_transit_charges),0) + \r\n"
					+ "coalesce(SUM(vd.restow_cost),0) + coalesce(SUM(vd.reefer_cost),0) + \r\n"
					+ "coalesce(SUM(vd.hazardous_surcharge_cost),0) + coalesce(SUM(vd.lashing_unlashing_cost),0) +\r\n"
					+ "coalesce(SUM(vd.itt_cost),0) )::numeric(18,2) AS miscCost, sum(null_or_empty( pc.proforma_misc_cost,0)) proformaMiscCost, extract(month from "
					+ "completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
					+ "extract(quarter from completiondate::date) quarterpart  "
					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
					+ "   LEFT JOIN get_proforma_cons(vd.voyage) pc ON true  where completiondate ::date>=to_date('" + vesselPerf.getMiscfromDate() + "','dd/mm/yyyy') "
					+ "and completiondate ::date<=to_date('" + vesselPerf.getMisctoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ " "
					+ " group by monthd,quarterpart)select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
 
//			String query1 = "with base as (select voyage as voyage_no, (coalesce(SUM(vd.misc_cost),0) + coalesce(SUM(vd.agency_cost),0) + coalesce(SUM(vd.itt_charges),0) + coalesce(SUM(vd.barging_fee),0) +\r\n"
//					+ "coalesce(SUM(vd.lashing_unlashing_charges),0) + coalesce(SUM(vd.dardanelles_charges),0) + coalesce(SUM(vd.port_change_charges),0) + coalesce(SUM(vd.suez_canal_transit_charges),0) + \r\n"
//					+ "coalesce(SUM(vd.restow_cost),0) + coalesce(SUM(vd.reefer_cost),0) + \r\n"
//					+ "coalesce(SUM(vd.hazardous_surcharge_cost),0) + coalesce(SUM(vd.lashing_unlashing_cost),0) +\r\n"
//					+ "coalesce(SUM(vd.itt_cost),0) )::numeric(18,2) AS miscCost,sum(null_or_empty( pc.proforma_misc_cost,0)) proformaMiscCost, "
//					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
//					+ "extract(quarter from completiondate::date) quarterpart  "
//					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
//					+ "  LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where completiondate ::date>=to_date('" + vesselPerf.getMiscfromDate() + "','dd/mm/yyyy') "
//					+ "and completiondate ::date<=to_date('" + vesselPerf.getMisctoDate() + "','dd/mm/yyyy') "
//					+ " " +whereCond+ " group by voyage )"
//					+ " select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
//		
//			String query2 = "with base as (select voyage as voyage_no, coalesce(vd.misc_cost,0)::numeric(18,2) AS miscCost,\r\n "
//					+ "coalesce(vd.agency_cost,0)::numeric(18,2) AS agencyCost, \r\n"
//					+ "coalesce(vd.itt_charges,0)::numeric(18,2) AS ittCharges,\r\n"
//					+ "coalesce(vd.barging_fee,0)::numeric(18,2) AS bargingFee,\r\n"
//					+ "coalesce(vd.lashing_unlashing_charges,0)::numeric(18,2) AS lashAndunlashChrg,\r\n"
//					+ "coalesce(vd.dardanelles_charges,0)::numeric(18,2) AS dardanellesCharges,\r\n"
//					+ "coalesce(vd.port_change_charges,0)::numeric(18,2) AS portChangeChrg,\r\n"
//					+ "coalesce(vd.suez_canal_transit_charges,0)::numeric(18,2) AS suezCanalCharges,\r\n"
//					+ "coalesce(vd.restow_cost,0)::numeric(18,2) AS restowCost,\r\n"
//					+ "coalesce(vd.reefer_cost,0)::numeric(18,2) AS reeferCost,\r\n"
//					+ "coalesce(vd.hazardous_surcharge_cost,0)::numeric(18,2) AS hazardousSurCost,\r\n"
//					+ "coalesce(vd.lashing_unlashing_cost,0)::numeric(18,2) AS lashAndunlashCost,\r\n"
//					+ "coalesce(vd.itt_cost,0)::numeric(18,2) AS ittCost,"
//					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
//					+ "extract(quarter from completiondate::date) quarterpart  "
//					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
//					+ "where completiondate ::date>=to_date('" + vesselPerf.getMiscfromDate() + "','dd/mm/yyyy') "
//					+ "and completiondate ::date<=to_date('" + vesselPerf.getMisctoDate() + "','dd/mm/yyyy') "
//					+ " " +whereCond+ " group by voyage )"
//					+ " select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
	
			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
//			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
//			 searchList2 = jdbcTemplate.query(query2, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
  
// 			System.out.println("Misc Month wise === "+query);
// 			System.out.println("Misc voyage wise === "+query1);
// 			System.out.println("Misc voyage drilldown === "+query2);
  			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
  			    
 			   result.setMonthd(bean.getMonthd());  
				result.setMiscCost(bean.getMiscCost());
				result.setProformaMiscCost(bean.getProformaMiscCost());
				result.setQuarterpart(bean.getQuarterpart()); 
 				modifiedSearchList.add(result); 
			}
			resultBean.setMiscCostData(modifiedSearchList);
			
//			List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
//			for (KpiDashboardtBean bean1 : searchList1) {
//				KpiDashboardtBean result1 = new KpiDashboardtBean();
//  			    
// 			   result1.setVoyage_no(bean1.getVoyage_no()); 
//		    	 result1.setMonthd(bean1.getMonthd());
//		    	 result1.setMiscCost(bean1.getMiscCost()); 
//		    	 result1.setProformaMiscCost(bean1.getProformaMiscCost());
//				 result1.setQuarterpart(bean1.getQuarterpart());
// 			    modifiedSearchList1.add(result1);
//			}
//			resultBean.setMiscCostDataDrill(modifiedSearchList1);
//			
//			List<KpiDashboardtBean> modifiedSearchList2 = new ArrayList<>();
//			for (KpiDashboardtBean bean2 : searchList2) {
//				KpiDashboardtBean result2 = new KpiDashboardtBean();
//  			    
//				result2.setVoyage_no(bean2.getVoyage_no()); 
//				result2.setMonthd(bean2.getMonthd());
//				result2.setMiscCost(bean2.getMiscCost()); 
//				result2.setAgencyCost(bean2.getAgencyCost());
//				result2.setIttCharges(bean2.getIttCharges());
//				result2.setBargingFee(bean2.getBargingFee());
//				result2.setLashAndunlashChrg(bean2.getLashAndunlashChrg());
//				result2.setDardanellesCharges(bean2.getDardanellesCharges());
//				result2.setPortChangeChrg(bean2.getPortChangeChrg());
//				result2.setSuezCanalCharges(bean2.getSuezCanalCharges());
//				result2.setRestowCost(bean2.getRestowCost());
//				result2.setReeferCost(bean2.getReeferCost());
//				result2.setHazardousSurCost(bean2.getHazardousSurCost());
//				result2.setLashAndunlashCost(bean2.getLashAndunlashCost());
//				result2.setIttCost(bean2.getIttCost());
//				result2.setQuarterpart(bean2.getQuarterpart());
// 			    modifiedSearchList2.add(result2);
//			}
//			resultBean.setMiscVoyageDataDrill(modifiedSearchList2);
	 

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public KpiDashboardResultBean getMiscCostChartDrill(KpiDashboardtBean vesselPerf) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<KpiDashboardtBean> searchList1 = new ArrayList<>();
		List<KpiDashboardtBean> searchList2 = new ArrayList<>();
		try {
 			String whereCond = "";
			if(vesselPerf.getMiscService() != null && !vesselPerf.getMiscService().isEmpty()) { 
 					whereCond += " and  sector_id in (select * from regexp_split_to_table( '" + vesselPerf.getMiscService() + "',',')) ";
			}
			
			//vessel part
			if(vesselPerf.getMiscVessel() != null && !vesselPerf.getMiscVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + vesselPerf.getMiscVessel() + "%' ";
			}
			
			if(vesselPerf.getMiscVoyage() != null && !vesselPerf.getMiscVoyage().isEmpty()) { 
 					whereCond += " and voyage = '" + vesselPerf.getMiscVoyage() + "' "; 
			}
			
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty() && vesselPerf.getMonthd().contains("~") ) { 
				/////drill down for month based////
				whereCond += " and extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) = '" + vesselPerf.getMonthd() + "' "; 
				String query1 = "with base as (select voyage as voyage_no, (coalesce(SUM(vd.misc_cost),0) + coalesce(SUM(vd.agency_cost),0) + coalesce(SUM(vd.itt_charges),0) + coalesce(SUM(vd.barging_fee),0) +\r\n"
						+ "coalesce(SUM(vd.lashing_unlashing_charges),0) + coalesce(SUM(vd.dardanelles_charges),0) + coalesce(SUM(vd.port_change_charges),0) + coalesce(SUM(vd.suez_canal_transit_charges),0) + \r\n"
						+ "coalesce(SUM(vd.restow_cost),0) + coalesce(SUM(vd.reefer_cost),0) + \r\n"
						+ "coalesce(SUM(vd.hazardous_surcharge_cost),0) + coalesce(SUM(vd.lashing_unlashing_cost),0) +\r\n"
						+ "coalesce(SUM(vd.itt_cost),0) )::numeric(18,2) AS miscCost,sum(null_or_empty( pc.proforma_misc_cost,0)) proformaMiscCost, "
						+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
						+ "extract(quarter from completiondate::date) quarterpart  "
						+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
						+ "  LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where completiondate ::date>=to_date('" + vesselPerf.getMiscfromDate() + "','dd/mm/yyyy') "
						+ "and completiondate ::date<=to_date('" + vesselPerf.getMisctoDate() + "','dd/mm/yyyy') "
						+ " " +whereCond+ " group by voyage order by completiondate )"
						+ " select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
				
				searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
				List<KpiDashboardtBean> modifiedSearchList1 = new ArrayList<>();
				for (KpiDashboardtBean bean1 : searchList1) {
					KpiDashboardtBean result1 = new KpiDashboardtBean();
	  			    
	 			   result1.setVoyage_no(bean1.getVoyage_no()); 
			    	 result1.setMonthd(bean1.getMonthd());
			    	 result1.setMiscCost(bean1.getMiscCost()); 
			    	 result1.setProformaMiscCost(bean1.getProformaMiscCost());
					 result1.setQuarterpart(bean1.getQuarterpart());
	 			    modifiedSearchList1.add(result1);
				}
				resultBean.setMiscCostDataDrill(modifiedSearchList1);
			}
			
			if(vesselPerf.getMonthd() != null && !vesselPerf.getMonthd().isEmpty() && vesselPerf.getMonthd().contains("-") ) { 
				/////drill down for voyage split up ////
				whereCond +=  " and voyage ilike '" + vesselPerf.getMonthd() + "%' "; 
				String query2 = "with base as (select voyage as voyage_no, coalesce(vd.misc_cost,0)::numeric(18,2) AS miscCost,\r\n "
						+ "coalesce(vd.agency_cost,0)::numeric(18,2) AS agencyCost, \r\n"
						+ "coalesce(vd.itt_charges,0)::numeric(18,2) AS ittCharges,\r\n"
						+ "coalesce(vd.barging_fee,0)::numeric(18,2) AS bargingFee,\r\n"
						+ "coalesce(vd.lashing_unlashing_charges,0)::numeric(18,2) AS lashAndunlashChrg,\r\n"
						+ "coalesce(vd.dardanelles_charges,0)::numeric(18,2) AS dardanellesCharges,\r\n"
						+ "coalesce(vd.port_change_charges,0)::numeric(18,2) AS portChangeChrg,\r\n"
						+ "coalesce(vd.suez_canal_transit_charges,0)::numeric(18,2) AS suezCanalCharges,\r\n"
						+ "coalesce(vd.restow_cost,0)::numeric(18,2) AS restowCost,\r\n"
						+ "coalesce(vd.reefer_cost,0)::numeric(18,2) AS reeferCost,\r\n"
						+ "coalesce(vd.hazardous_surcharge_cost,0)::numeric(18,2) AS hazardousSurCost,\r\n"
						+ "coalesce(vd.lashing_unlashing_cost,0)::numeric(18,2) AS lashAndunlashCost,\r\n"
						+ "coalesce(vd.itt_cost,0)::numeric(18,2) AS ittCost,"
						+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
						+ "extract(quarter from completiondate::date) quarterpart  "
						+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
						+ "where completiondate ::date>=to_date('" + vesselPerf.getMiscfromDate() + "','dd/mm/yyyy') "
						+ "and completiondate ::date<=to_date('" + vesselPerf.getMisctoDate() + "','dd/mm/yyyy') "
						+ " " +whereCond+ " group by voyage )"
						+ " select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
				
				searchList2 = jdbcTemplate.query(query2, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
				
				List<KpiDashboardtBean> modifiedSearchList2 = new ArrayList<>();
				for (KpiDashboardtBean bean2 : searchList2) {
					KpiDashboardtBean result2 = new KpiDashboardtBean();
	  			    
					result2.setVoyage_no(bean2.getVoyage_no()); 
					result2.setMonthd(bean2.getMonthd());
					result2.setMiscCost(bean2.getMiscCost()); 
					result2.setAgencyCost(bean2.getAgencyCost());
					result2.setIttCharges(bean2.getIttCharges());
					result2.setBargingFee(bean2.getBargingFee());
					result2.setLashAndunlashChrg(bean2.getLashAndunlashChrg());
					result2.setDardanellesCharges(bean2.getDardanellesCharges());
					result2.setPortChangeChrg(bean2.getPortChangeChrg());
					result2.setSuezCanalCharges(bean2.getSuezCanalCharges());
					result2.setRestowCost(bean2.getRestowCost());
					result2.setReeferCost(bean2.getReeferCost());
					result2.setHazardousSurCost(bean2.getHazardousSurCost());
					result2.setLashAndunlashCost(bean2.getLashAndunlashCost());
					result2.setIttCost(bean2.getIttCost());
					result2.setQuarterpart(bean2.getQuarterpart());
	 			    modifiedSearchList2.add(result2);
				}
				resultBean.setMiscCostDataDrill(modifiedSearchList2);
			}

			resultBean.setMessage("success");
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Chart");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public KpiDashboardResultBean getVoyageList(String vesselCode) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAgent = userDetails.isAgent();
		String userPort = userDetails.getUserPortStr();
		try {
			if (isAgent == false) {
				voyageList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVoyageByVesselId(null), new BeanPropertyRowMapper<>(SelectivityBean.class),
						vesselCode);
			} else if (userPort != null && !userPort.isEmpty()) {
				voyageList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVoyageByVesselId(userPort), new BeanPropertyRowMapper<>(SelectivityBean.class),
						vesselCode);
			}
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}



	@Override
	public List<KpiDashboardtBean> getBunkerExcel(KpiDashboardtBean bean) { 
		List<KpiDashboardtBean> listbean = new ArrayList<>(); 
		try {
			String whereCond = ""; 

			if(bean.getBunkerVessel() != null && !bean.getBunkerVessel().isEmpty()) { 
					whereCond += " and voyage ilike '" + bean.getBunkerVessel() + "%' ";
			}
			
			if(bean.getBunkerVoyage() != null && !bean.getBunkerVoyage().isEmpty()) { 
					whereCond += " and voyage = '" + bean.getBunkerVoyage() + "' ";
			} 
			if(bean.getBunkerService() != null && !bean.getBunkerService().isEmpty()) { 
					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + bean.getBunkerService() + "',',')) ";
			}  
			
			
			String query =  "SELECT voyage as voyage_no,sector_id,Fohs_cons, Go_cons, Fovls_cons, Lsmgo_cons,proforma_fo_cons,proforma_go_cons, proforma_fovls_cons, proforma_lsmgo_cons,completiondate, weekno,monthd, quarterpart "
					+ "	FROM ( "
					+ "  	SELECT SUM(COALESCE(CAST(fo_consumption AS NUMERIC), 0)) AS Fohs_cons, "
					+ "    SUM(COALESCE(CAST(go_consumption AS NUMERIC), 0)) AS Go_cons, "
					+ "    SUM(COALESCE(CAST(fovls_consumption AS NUMERIC), 0)) AS Fovls_cons, "
					+ "    SUM(COALESCE(CAST(lsmgo_consumption AS NUMERIC), 0)) AS Lsmgo_cons, "
					+ "		SUM(COALESCE((fo_proforma_cons), 0)) as proforma_fo_cons, "
					+ "		SUM(COALESCE((go_proforma_cons), 0)) as proforma_go_cons, "
					+ "		SUM(COALESCE((vlsfo_proforma_cons), 0)) as proforma_fovls_cons, "
					+ "		SUM(COALESCE((lsmgo_proforma_cons), 0)) as proforma_lsmgo_cons, "
					+ "    get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "    extract(month from completiondate::date) ||'~'||get_year_by_date(completiondate::date) monthd, "
					+ "    extract(quarter from completiondate::date) quarterpart,voyage, "
					+ "    to_char(completiondate::date,'dd/mm/yyyy') completiondate,v.sector_id "
					+ "   	FROM voyage_details vd join voyage v on v.voyage_id = vd.voyage "
					+ "    LEFT JOIN get_proforma_bunker_cons(vd.voyage) pc ON true"
					+ "  	 WHERE completiondate::date >= to_date('" + bean.getBunkerfromDate() +  "', 'dd/mm/yyyy') "
					+ "    AND completiondate::date <= to_date('" + bean.getBunkertoDate() +  "', 'dd/mm/yyyy') " +whereCond+ "  "
					+ "  	 GROUP BY quarterpart, monthd,voyage,weekno,sector_id "
					+ "  	HAVING COUNT(fo_consumption) = COUNT(*) AND COUNT(go_consumption) = COUNT(*) "
					+ "    AND COUNT(fovls_consumption) = COUNT(*) AND COUNT(lsmgo_consumption) = COUNT(*) "
					+ " 	  ) AS derived_table "
					+ "    ORDER BY "
					+ "    EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')), "
					+ "    EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc , weekno asc"; 
			 
//			System.out.println(query);		
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class)); 
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Report");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;
	}
	
	@Override
	public List<KpiDashboardtBean> getBunkerCostExcel(KpiDashboardtBean bean) { 
		List<KpiDashboardtBean> listbean = new ArrayList<>(); 
		try {
			String whereCond = ""; 
			
			if(bean.getBunkerVessel() != null && !bean.getBunkerVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + bean.getBunkerVessel() + "%' ";
			}
			
			if(bean.getBunkerVoyage() != null && !bean.getBunkerVoyage().isEmpty()) { 
				whereCond += " and voyage = '" + bean.getBunkerVoyage() + "' ";
			} 
			if(bean.getBunkerService() != null && !bean.getBunkerService().isEmpty()) { 
				whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + bean.getBunkerService() + "',',')) ";
			}  
			
			
			String query = "select"
					+ "	voyage as voyage_no, sector_id, fohsCost, goCost, fovlsCost, lsmgoCost, proformaFoCost, proformaGoCost, proformaFovlsCost, proformaLsmgoCost, completiondate, weekno, monthd, quarterpart"
					+ " from"
					+ "	("
					+ "	select"
					+ "		SUM(coalesce(cast(fo_bunker_consumption_cost as numeric), 0)) as fohsCost,"
					+ "		SUM(coalesce(cast(go_bunker_consumption_cost as numeric), 0)) as goCost,"
					+ "		SUM(coalesce(cast(fovls_bunker_consumption_cost as numeric), 0)) as fovlsCost,"
					+ "		SUM(coalesce(cast(gols_bunker_consumption_cost as numeric), 0)) as lsmgoCost,"
					+ "		SUM(coalesce(null_or_empty(v.fo_rvbunker_cost,'0')::numeric)) as proformaFoCost,"
					+ "		SUM(coalesce(null_or_empty(v.go_rvbunker_cost,'0')::numeric)) as proformaGoCost,"
					+ "		SUM(coalesce(null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric)) as proformaFovlsCost,"
					+ "		SUM(coalesce(null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric)) as proformaLsmgoCost,"
					+ "		get_week_no(completiondate::date)|| '~' || get_year_by_date(completiondate::date) weekno,"
					+ "		extract(month"
					+ "	from"
					+ "		completiondate::date) || '~' || get_year_by_date(completiondate::date) monthd,"
					+ "		extract(quarter"
					+ "	from"
					+ "		completiondate::date) quarterpart,"
					+ "		voyage,"
					+ "		to_char(completiondate::date, 'dd/mm/yyyy') completiondate,"
					+ "		v.sector_id"
					+ "	from"
					+ "		voyage_details vd"
					+ "	join voyage v on"
					+ "		v.voyage_id = vd.voyage"
					+ "	where"
					+ "		completiondate::date >= to_date('" + bean.getBunkerfromDate() + "',"
					+ "		'dd/mm/yyyy')"
					+ "		and completiondate::date <= to_date('" + bean.getBunkertoDate() + "',"
					+ "		'dd/mm/yyyy')" + whereCond + "  "
					+ "	group by"
					+ "		quarterpart, monthd, voyage, weekno, sector_id"
					+ "	having"
					+ "		COUNT(fo_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(go_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(fovls_bunker_consumption_cost) = COUNT(*)"
					+ "		and COUNT(gols_bunker_consumption_cost) = COUNT(*) ) as derived_table "
					+ " order by"
					+ "	extract(year from TO_DATE(monthd, 'MM/YYYY')),\r\n"
					+ "	extract(month from TO_DATE(monthd, 'MM/YYYY')) asc,"
					+ "	weekno asc";
			
//			System.out.println(query);		
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class)); 
			
			try {
				auditLogDao.auditLogForInsertList("", "F3780", "", "Report");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;
	}



	@Override
	public List<KpiDashboardtBean> getcharterExcel(KpiDashboardtBean bean) { 
		List<KpiDashboardtBean> listbean = new ArrayList<>(); 
		try {
			String whereCond = "";
			String query =  "select voyage as voyage_no, charter_hire_cost as charterCost, v.chater_hire_cost proformaCharterCost, completiondate ,v.sector_id "
					+ ",get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  extract(quarter from completiondate::date) quarterpart ,null_or_empty( pc.proforma_charter, 0) proformaCharterCost "
					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
					+ "   LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where  completiondate ::date>=to_date('" + bean.getCharterfromDate() + "','dd/mm/yyyy') and "
					+ "completiondate ::date<=to_date('" + bean.getChartertoDate() + "','dd/mm/yyyy')";

 			if(bean.getCharterService() != null && !bean.getCharterService().isEmpty()) { 
 					whereCond += " and v.sector_id in (select * from regexp_split_to_table( '" + bean.getCharterService() + "',',')) ";  
			} 
 			
 			//vessel part
			if(bean.getCharterVessel() != null && !bean.getCharterVessel().isEmpty()) { 
				whereCond += " and voyage_id ilike '" + bean.getCharterVessel() + "%' ";
			}
			
			if(bean.getCharterVoyage() != null && !bean.getCharterVoyage().isEmpty()) { 
 					whereCond += " and voyage_id = '" + bean.getCharterVoyage() + "' "; 
					
			} 
			query = query +  whereCond;
//			System.out.println(query);		
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class)); 
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;
	}



	@Override
	public List<KpiDashboardtBean> getPortExcel(KpiDashboardtBean bean) { 
		List<KpiDashboardtBean> listbean = new ArrayList<>(); 
		try {
			String whereCond = "";
			String query =  "select voyage as voyage_no, net_port_cost as portCost, completiondate,v.sector_id ,"
					+ "get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  extract(quarter from completiondate::date) quarterpart, null_or_empty( pc.proforma_port_cost,0) proformaPortCost "
					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
					+ "  LEFT JOIN get_proforma_cons(vd.voyage) pc ON true  where  completiondate ::date>=to_date('" + bean.getPortfromDate() + "','dd/mm/yyyy') and "
					+ "completiondate ::date<=to_date('" + bean.getPorttoDate() + "','dd/mm/yyyy')";

				if(bean.getPortService() != null && !bean.getPortService().isEmpty()) { 
							whereCond += " and sector_id in (select * from regexp_split_to_table( '" + bean.getPortService() + "',',')) ";
				} 
				
				//vessel part
				if(bean.getPortVessel() != null && !bean.getPortVessel().isEmpty()) { 
					whereCond += " and voyage ilike '" + bean.getPortVessel() + "%' ";
				}
				
				if(bean.getPortVoyage() != null && !bean.getPortVoyage().isEmpty()) { 
							whereCond += " and voyage = '" + bean.getPortVoyage() + "' "; 
						
				}
			query = query +  whereCond;
//			System.out.println(query);		
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class)); 
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;
	}



	@Override
	public List<KpiDashboardtBean> getmiscExcel(KpiDashboardtBean bean) { 
		List<KpiDashboardtBean> listbean = new ArrayList<>(); 
		String whereCond = "";
		try {
			 
			//vessel part
			if(bean.getMiscVessel() != null && !bean.getMiscVessel().isEmpty()) { 
				whereCond += " and voyage ilike '" + bean.getMiscVessel() + "%' ";
			}
			 
			if(bean.getMiscVoyage() != null && !bean.getMiscVoyage().isEmpty()) { 
						whereCond += " and voyage = '" + bean.getMiscVoyage() + "' ";  
			}
			if(bean.getMiscService() != null && !bean.getMiscService().isEmpty()) { 
				whereCond += " and  sector_id in (select * from regexp_split_to_table( '" + bean.getMiscService() + "',',')) ";
			} 
			
			
			String query = "with base as (select voyage as voyage_no, coalesce(vd.misc_cost,0)::numeric(18,2) AS miscCost,\r\n "
					+ "coalesce(vd.agency_cost,0)::numeric(18,2) AS agencyCost, \r\n"
					+ "coalesce(vd.itt_charges,0)::numeric(18,2) AS ittCharges,\r\n"
					+ "coalesce(vd.barging_fee,0)::numeric(18,2) AS bargingFee,\r\n"
					+ "coalesce(vd.lashing_unlashing_charges,0)::numeric(18,2) AS lashAndunlashChrg,\r\n"
					+ "coalesce(vd.dardanelles_charges,0)::numeric(18,2) AS dardanellesCharges,\r\n"
					+ "coalesce(vd.port_change_charges,0)::numeric(18,2) AS portChangeChrg,\r\n"
					+ "coalesce(vd.suez_canal_transit_charges,0)::numeric(18,2) AS suezCanalCharges,\r\n"
					+ "coalesce(vd.restow_cost,0)::numeric(18,2) AS restowCost,\r\n"
					+ "coalesce(vd.reefer_cost,0)::numeric(18,2) AS reeferCost,\r\n"
					+ "coalesce(vd.hazardous_surcharge_cost,0)::numeric(18,2) AS hazardousSurCost,\r\n"
					+ "coalesce(vd.lashing_unlashing_cost,0)::numeric(18,2) AS lashAndunlashCost,\r\n"
					+ "coalesce(vd.itt_cost,0)::numeric(18,2) AS ittCost,completiondate,v.sector_id ,"
					+ "get_week_no(completiondate::date)||'~'||get_year_by_date(completiondate::date) weekno, "
					+ "extract(month from completiondate::date)||'~'||get_year_by_date(completiondate::date) monthd,  "
					+ "extract(quarter from completiondate::date) quarterpart, null_or_empty( pc.proforma_misc_cost,0) proformaMiscCost "
					+ "from voyage_details vd join voyage v on v.voyage_id =vd.voyage "
					+ " LEFT JOIN get_proforma_cons(vd.voyage) pc ON true where completiondate ::date>=to_date('" + bean.getMiscfromDate() + "','dd/mm/yyyy') "
					+ "and completiondate ::date<=to_date('" + bean.getMisctoDate() + "','dd/mm/yyyy') "
					+ " " +whereCond+ " group by voyage,sector_id, null_or_empty( pc.proforma_misc_cost,0) )"
					+ " select * from base ORDER BY EXTRACT(YEAR FROM TO_DATE(monthd, 'MM/YYYY')),"
					+ "EXTRACT(MONTH FROM TO_DATE(monthd, 'MM/YYYY')) asc";
 
			 
//			System.out.println(query);		
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class)); 
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;
	}



	@Override
	public KpiDashboardResultBean getRateChart(KpiDashboardtBean bean) {
		KpiDashboardResultBean resultBean = new KpiDashboardResultBean();
 		List<KpiDashboardtBean> searchList = new ArrayList<>();
		String whereCond = "";
		String orderBy = " order by  bp.from_date ::date asc";
		try {
 			if(bean.getBunkerPort() != null && !bean.getBunkerPort().isEmpty()) { 
 					whereCond += " and  port = '" + bean.getBunkerPort() + "' ";
			}  
 
			String query = "select bp.from_date::date || '~' || port as fromDate,null_or_empty(low_sulphur,'0')::numeric lowSulphur, "
					+ "null_or_empty(high_sulphur,'0')::numeric highSulphur,null_or_empty(mgo_sulphur,'0')::numeric mgoSulphur, "
					+ "null_or_empty(mgo_high_sulphur,'0')::numeric mgoHighSulphur,null_or_empty(mops_sulphur,'0')::numeric mopsSulphur, "
					+ "port from bunker_platts bp "
					+ "where bp.from_date::date "
					+ "BETWEEN to_date('" + bean.getBunkerfromDate() + "', 'dd/mm/yyyy') "
							+ "AND to_date('" + bean.getBunkertoDate() + "', 'dd/mm/yyyy')";
  
			 query = query +  whereCond + orderBy;
			
			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(KpiDashboardtBean.class));
			
// 			System.out.println(query);
   			List<KpiDashboardtBean> modifiedSearchList = new ArrayList<>();

			for (KpiDashboardtBean bean1 : searchList) {
				KpiDashboardtBean result = new KpiDashboardtBean();
  			    
 			   result.setMonthd(bean1.getFromDate());  
				result.setLowSulphur(bean1.getLowSulphur());
				result.setHighSulphur(bean1.getHighSulphur()); 
				result.setMgoSulphur(bean1.getMgoSulphur());
				result.setMgoHighSulphur(bean1.getMgoHighSulphur());
				result.setMopsSulphur(bean1.getMopsSulphur());
 				modifiedSearchList.add(result); 
			}
			resultBean.setRateData(modifiedSearchList); 

			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	
	@Override
	public void bunkerExcelNew( KpiDashboardtBean reffbean) {
		List<KpiDashboardtBean> bunkerConsumptionList = getBunkerExcel(reffbean);
		List<KpiDashboardtBean> bunkerCostList = getBunkerCostExcel(reffbean);
		
		
		String Formcode = "F3780";
		String Exporttype=".xls";
		String ExportName="KpiDashboardBunker";
		
		try {
			HSSFWorkbook workBook = new HSSFWorkbook();
			
			HSSFCellStyle headerStyle = workBook.createCellStyle();
			headerStyle.setFillBackgroundColor(HSSFColor.ROYAL_BLUE.index);
			headerStyle.setFillForegroundColor(HSSFColor.ROYAL_BLUE.index);
			headerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Font headerFont = workBook.createFont();
			headerFont.setFontHeight((short) 320);
			headerFont.setFontName("Arial");
			headerFont.setColor(HSSFColor.WHITE.index);
			headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			headerFont.setFontHeightInPoints((short) 10);
			headerStyle.setFont(headerFont);
			
			HSSFCellStyle dataStyle = workBook.createCellStyle();
			
			Font dataFont = workBook.createFont();
			dataFont.setFontHeight((short) 300);
			dataFont.setFontName("Arial");
			dataFont.setFontHeightInPoints((short) 10);
			dataStyle.setFont(dataFont);
			
			HSSFSheet consumptionSheet = workBook.createSheet("Bunker Consumption");
			List<String> consumptionHeaders = Arrays.asList("Voyage Number", "Sector Code", "FOHS Cons", "GO Cons", "FOVLS Cons",
											 "ISMGO Cons","Proforma FO Cons","Proforma MGO Cons","Proforma FOVLS Cons","Proforma LSMGO Cons", "Completion Date", "Week No", "Month", "Quarter Part");
			
			HSSFSheet costSheet = workBook.createSheet("Bunker Cost");
			List<String> costHeaders = Arrays.asList("Voyage Number", "Sector Code", "FOHS Cost", "GO Cost", "FOVLS Cost",
											 "ISMGO Cost","Proforma FO Cost","Proforma MGO Cost","Proforma FOVLS Cost","Proforma LSMGO Cost", "Completion Date", "Week No", "Month", "Quarter Part");

			
			setExcelHeader(consumptionSheet, headerStyle, consumptionHeaders);
			
			int rowNo = 1;
			
			for(KpiDashboardtBean bean : bunkerConsumptionList) {
				int colNo = 0;
				Row row = consumptionSheet.createRow(rowNo++);
				
				Cell cell1 = row.createCell(colNo++);
				cell1.setCellValue(bean.getVoyage_no());
				
				Cell cell2 = row.createCell(colNo++);
				cell2.setCellValue(bean.getSector_id());
				
				Cell cell3 = row.createCell(colNo++);
				cell3.setCellValue(bean.getFohs_cons());
				
				Cell cell4 = row.createCell(colNo++);
				cell4.setCellValue(bean.getGo_cons());
				
				Cell cell5 = row.createCell(colNo++);
				cell5.setCellValue(bean.getFovls_cons());
				
				Cell cell6 = row.createCell(colNo++);
				cell6.setCellValue(bean.getLsmgo_cons());
				
				Cell cell7 = row.createCell(colNo++);
				cell7.setCellValue(bean.getProforma_fo_cons());
				
				Cell cell8 = row.createCell(colNo++);
				cell8.setCellValue(bean.getProforma_go_cons());
				
				Cell cell9 = row.createCell(colNo++);
				cell9.setCellValue(bean.getProforma_fovls_cons());
				
				Cell cell10 = row.createCell(colNo++);
				cell10.setCellValue(bean.getProforma_lsmgo_cons());
				
				Cell cell11 = row.createCell(colNo++);
				cell11.setCellValue(bean.getCompletiondate());
				
				Cell cell12 = row.createCell(colNo++);
				cell12.setCellValue(bean.getWeekno());
				
				Cell cell13 = row.createCell(colNo++);
				cell13.setCellValue(bean.getMonthd());
				
				Cell cell14 = row.createCell(colNo++);
				cell14.setCellValue(bean.getQuarterpart());
			}
			
			rowNo = 1;
			setExcelHeader(costSheet, headerStyle, costHeaders);
			for(KpiDashboardtBean bean : bunkerCostList) {
				int colNo = 0;
				Row row = costSheet.createRow(rowNo++);
				
				Cell cell1 = row.createCell(colNo++);
				cell1.setCellValue(bean.getVoyage_no());
				
				Cell cell2 = row.createCell(colNo++);
				cell2.setCellValue(bean.getSector_id());
				
				Cell cell3 = row.createCell(colNo++);
				cell3.setCellValue(bean.getFohsCost());
				
				Cell cell4 = row.createCell(colNo++);
				cell4.setCellValue(bean.getGoCost());
				
				Cell cell5 = row.createCell(colNo++);
				cell5.setCellValue(bean.getFovlsCost());
				
				Cell cell6 = row.createCell(colNo++);
				cell6.setCellValue(bean.getLsmgoCost());
				
				Cell cell7 = row.createCell(colNo++);
				cell7.setCellValue(bean.getProformaFoCost());
				
				Cell cell8 = row.createCell(colNo++);
				cell8.setCellValue(bean.getProformaGoCost());
				
				Cell cell9 = row.createCell(colNo++);
				cell9.setCellValue(bean.getProformaFovlsCost());
				
				Cell cell10 = row.createCell(colNo++);
				cell10.setCellValue(bean.getProformaLsmgoCost());
				
				Cell cell11 = row.createCell(colNo++);
				cell11.setCellValue(bean.getCompletiondate());
				
				Cell cell12 = row.createCell(colNo++);
				cell12.setCellValue(bean.getWeekno());
				
				Cell cell13 = row.createCell(colNo++);
				cell13.setCellValue(bean.getMonthd());
				
				Cell cell14 = row.createCell(colNo++);
				cell14.setCellValue(bean.getQuarterpart());
			}
			
			for (int i = 0; i < consumptionHeaders.size(); i++) {
				consumptionSheet.autoSizeColumn(i);
				costSheet.autoSizeColumn(i);
			}
			
			writeExcel(workBook, ConfigurationProps.exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE WRITING EXCEL");
		}
	}
	
	private void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle style, List<String> headers) {

		try {

			HSSFRow headerRow = excelSheet.createRow((short) 0);
			for (int colNo = 0; colNo < headers.size(); colNo++) {
				HSSFCell cell = headerRow.createCell(colNo);
				cell.setCellStyle(style);
				cell.setCellValue(headers.get(colNo));
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE WRITING EXCEL HEADER");
		}
	}
	
	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/KpiDashboardBunker.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
			myWorkBook.write(fileOut);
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
 
	
}
