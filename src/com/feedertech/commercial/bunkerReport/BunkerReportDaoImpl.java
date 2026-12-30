package com.feedertech.commercial.bunkerReport;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class BunkerReportDaoImpl implements BunkerReportDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<BunkerReportBean> getBunkerCostList(String selectQuery, String groupByQuery, String orderByQuery, String totalSelectQuery,
			String totalGroupByQuery, String totalSelectOuter,String pivotQuery,String year) {
		List<BunkerReportBean> bunkerCostList = null;
		try {
			String reportQuery = BunkerReportQueryUtil.concatBunkerCostReport(selectQuery, groupByQuery, orderByQuery, totalSelectQuery,
					totalGroupByQuery, totalSelectOuter, pivotQuery,year);
			System.out.println(reportQuery);
			bunkerCostList = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(BunkerReportBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
       return bunkerCostList;
	}

	@Override
	public List<BunkerReportBean> getBunkerQuantityList(String selectQuery, String groupByQuery, String orderByQuery, String whereQuery,
			String totalSelectQuery, String totalGroupByQuery, String totalOuterSelect,String pivotQuery,String year) {
		String reportQuery = BunkerReportQueryUtil.concatBunkerQuatityReport(selectQuery, groupByQuery, orderByQuery, whereQuery, totalSelectQuery,
				totalGroupByQuery, totalOuterSelect,pivotQuery, year);
		System.out.println(reportQuery);
		List<BunkerReportBean> bunkerQuantityList = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(
				BunkerReportBean.class));
		return bunkerQuantityList;
	}
	@Override
	public List<BunkerReportBean> getBunkerPlattsRateValues(String year, String port) {
		String reportQuery = BunkerReportQueryUtil.bunkerPlattRateReport(year, port );
		System.out.println(reportQuery);
		List<BunkerReportBean> bunkerCostList = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerCostList;
	}
	
	@Override
	public List<BunkerReportBean> getBunkerRegionReportValues(String year, String bunkerType) {
		String reportQuery = BunkerReportQueryUtil.bunkerRegionWiseQtyReport(year, bunkerType);
		System.out.println(reportQuery);
		List<BunkerReportBean> bunkerCostList = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerCostList;
	}
	
	@Override
	public List<BunkerReportBean> getBunkerRegionReportRateValues(String year, String bunkerType) {
		String reportQuery = BunkerReportQueryUtil.bunkerRegionWiseRateReport(year, bunkerType);
		System.out.println(reportQuery);
		List<BunkerReportBean> bunkerCostList = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerCostList;
	}
	
	
	@Override
	public ChartBean getFoBunkerRptValues(String year, String bunkerType) throws ParseException {
		ChartBean bean = new ChartBean(); 
		List<BunkerReportBean> dubai = jdbcTemplate.query(BunkerReportQueryUtil.foQtyDubai, new Object[] { bunkerType, year },
				new BeanPropertyRowMapper<>(BunkerReportBean.class));

		List<BunkerReportBean> singapore = jdbcTemplate.query(BunkerReportQueryUtil.foQtySingaPore, new Object[] { bunkerType, year },
				new BeanPropertyRowMapper<>(BunkerReportBean.class));
		
		List<BunkerReportBean> malaysia = jdbcTemplate.query(BunkerReportQueryUtil.foQtyMalaysia, new Object[] { bunkerType, year },
				new BeanPropertyRowMapper<>(BunkerReportBean.class));

		for (BunkerReportBean bunkerReportBean : dubai) {
			bean.addChartLabel(bunkerReportBean.getMonth());
				bean.addchartMesures(bunkerReportBean.getRate());
		}
		
		for (BunkerReportBean bunkerReportBean : singapore) {
			bean.addSecChartLabel(bunkerReportBean.getMonth());
				bean.addSecChartMeasures(bunkerReportBean.getRate());
		}
		
		for (BunkerReportBean bunkerReportBean : malaysia) {
			bean.addMalChartLabel(bunkerReportBean.getMonth());
				bean.addMalChartMeasures(bunkerReportBean.getRate());
		}
		return bean;
	}
	
	@Override
	public ChartBean getBunkerRateGarphValues(  String year,String port,String portIsoCode, String bunkerType) throws ParseException {
		ChartBean bean = new ChartBean(); 
		String finalPort="";
		
		if(!"".equalsIgnoreCase(checkEmptyString(port))){
			finalPort ="'"+port+"'" ;
		}else{
			finalPort= portIsoCode;
		}
		
		String reportQuery = BunkerReportQueryUtil.getBunkerRateGarphValues(year, finalPort, bunkerType );
		System.out.println(reportQuery);
		List<BunkerReportBean> obj = jdbcTemplate.query(reportQuery, new BeanPropertyRowMapper<>(BunkerReportBean.class));
		
	/*	List<BunkerReportBean> obj = jdbcTemplate.query(BunkerReportQueryUtil.getFoBunkerPlattsRate, new Object[] { year,port,portIsoCode },
				new BeanPropertyRowMapper<BunkerReportBean>(BunkerReportBean.class));*/

	  for (BunkerReportBean bunkerReportBean : obj) {
			bean.addChartLabel(bunkerReportBean.getMonth());
			
			if (bunkerReportBean.getMonth() != null){
				bean.addchartMesures(bunkerReportBean.getRate());
				bean.addSecChartMeasures(Double.parseDouble(bunkerReportBean.getMarket_Rate()));
				bean.addThirdChartMeasures(Double.parseDouble(bunkerReportBean.getDiff()));
	  }
		}
		return bean;
	}
	
	
	@Override
	public ChartBean getBunkerQtySupplierWise(String year, String bunkerType) throws ParseException {
		ChartBean ObjChartBean = new ChartBean(); 
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		List<BunkerReportBean> lSupplierList = jdbcTemplate.query(BunkerReportQueryUtil.getSupplier, new Object[] { year },
				new BeanPropertyRowMapper<>(BunkerReportBean.class));

	  for (BunkerReportBean bunkerReportBean : lSupplierList) {
		  List<BunkerReportBean> lSupplierDetailList = jdbcTemplate.query(BunkerReportQueryUtil.getQtySupplierWise, new Object[] { year, bunkerReportBean.getSupplierCode(), bunkerType },
					new BeanPropertyRowMapper<>(BunkerReportBean.class));
		  
		  bunkerReportBean.setlMonthRateList(lSupplierDetailList);
		  lFinalList.add(bunkerReportBean);
		  
		}
	  	ObjChartBean.setlFinalList(lFinalList);
		return ObjChartBean;
	}
	
	public static String checkEmptyString(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equalsIgnoreCase("undefined")) {
			return "";
		} else {
			return s1;
		}
	}
	
	@Override
	public ChartBean getBunkerRateSupplierWise(String year, String bunkerType) throws ParseException {
		ChartBean ObjChartBean = new ChartBean(); 
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		List<BunkerReportBean> lSupplierList = jdbcTemplate.query(BunkerReportQueryUtil.getSupplier, new Object[] { year },
				new BeanPropertyRowMapper<>(BunkerReportBean.class));

	  for (BunkerReportBean bunkerReportBean : lSupplierList) {
		  List<BunkerReportBean> lSupplierDetailList = jdbcTemplate.query(BunkerReportQueryUtil.getRateSupplierWise, new Object[] { year, bunkerReportBean.getSupplierCode(), bunkerType},
					new BeanPropertyRowMapper<>(BunkerReportBean.class));
		  
		  bunkerReportBean.setlMonthRateList(lSupplierDetailList);
		  lFinalList.add(bunkerReportBean);
		  
		}
	  	ObjChartBean.setlFinalList(lFinalList);
		return ObjChartBean;
	}

	@Override
	public ChartBean bunkerVesselReportGraphVal(BunkerReportBean bunkerReportBean) throws ParseException {
		ChartBean ObjChartBean = new ChartBean(); 
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		
		String finalPort="";
		String vesselType = "";
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getPort()))){
			//finalPort ="'"+bunkerReportBean.getPort()+"'" ;
			finalPort = bunkerReportBean.getPort() ;
		}else{
			finalPort= bunkerReportBean.getPortIso().replaceAll("''", "'");
		}
		
		String whereCond = "";

		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getYearId()))){
			whereCond = whereCond +" and  to_char(nominated_date,'YYYY') = '"+bunkerReportBean.getYearId()+"'";
		}
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getVesselType()))){
			if(bunkerReportBean.getVesselType().equals("S"))
				vesselType = "'V','S','O','R'";
			else
				vesselType = "'C','J'";
			whereCond = whereCond +" and  commercial_vessel_type in ("+vesselType+")";
		}
		
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getRegion()))){
			whereCond = whereCond +" and   h.company_code = '"+bunkerReportBean.getRegion()+"'";
		}
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getBunkerType()))){
			whereCond = whereCond +" and   d.bunker_type_id = '"+bunkerReportBean.getBunkerType()+"'";
		}
		
		whereCond = whereCond +" and   h.supplied_port in  ("+finalPort+")";
		
		String vesselQuery = "  select distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master inner join voyage v on vessel_id = vessel_code "
				+ " inner join po_bunker_supplied h on v.voyage_id=h.voyage_id inner join po_bunker_supplied_dtl d on d.purchase_order_no=h.purchase_order_no "
				+ " where nominated_date is not null "+whereCond+""
				+" union "+
			  " select "+
			"  distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master "+
			 " inner join voyage v on vessel_id = vessel_code "+
			  " inner join po_bunker_supplied h on h.vessel_id = v.vessel_id "
			 + " inner join po_bunker_supplied_dtl d on d.purchase_order_no=h.purchase_order_no "+
			 " where h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date is not null "+whereCond+" ";		
		List<BunkerReportBean> lVesselList = jdbcTemplate.query(vesselQuery ,	new BeanPropertyRowMapper<>(BunkerReportBean.class));
		
		 for (BunkerReportBean bunkerReportBeanDtl : lVesselList) {
			 
		String result = "  select monthname as month ,coalesce(t.rate,'0') ::Numeric as rate from (  "+
				" (    select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from(   "+
		" SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+  
		" )a     "+
		" left join    "+
		" (select to_char(nominated_date,'MON') as month,round(coalesce(sum(quantity),'0'),2) rate   "+
		" FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no   "+
		" inner join voyage v on v.voyage_id=h.voyage_id  "+
		 " inner join vessel_master vm on v.vessel_id = vm.vessel_code and  v.vessel_id = vessel_code "+
		 " WHERE nominated_date IS NOT NULL "+whereCond+ " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'" +
		  " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code   "
		  + " union"
		  + " select to_char(nominated_date,'MON') as month,round(coalesce(sum(quantity),'0'),2) rate "
		  + " FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no"
		  + " inner join vessel_master vm on h.vessel_id = vm.vessel_code "
		  + " WHERE h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date IS NOT NULL "+whereCond+ ""
		  + " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'"
		  + " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code "
		  + ") t on t.month = a.monthname)   order by extract(MONTH FROM to_date( a.monthname,'MON')) ";

	 
		  List<BunkerReportBean> lSupplierDetailList = jdbcTemplate.query(result,new BeanPropertyRowMapper<>(BunkerReportBean.class));
		  bunkerReportBeanDtl.setlMonthRateList(lSupplierDetailList);
		  lFinalList.add(bunkerReportBeanDtl);
		  
		}
	  	ObjChartBean.setlFinalList(lFinalList);
		return ObjChartBean;
	}
	
	
	@Override
	public ChartBean bunkerVesselFoRateGraph(BunkerReportBean bunkerReportBean) throws ParseException {
		ChartBean ObjChartBean = new ChartBean(); 
		
	String finalPort="";
	String vesselType = "";
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getPort()))){
			finalPort =bunkerReportBean.getPort() ;
		}else{
			finalPort= bunkerReportBean.getPortIso().replaceAll("''", "'");
		}
		
		
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		String whereCond = "";

		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getYearId()))){
			whereCond = whereCond +" and  to_char(nominated_date,'YYYY') = '"+bunkerReportBean.getYearId()+"'";
		}
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getVesselType()))){
			if(bunkerReportBean.getVesselType().equals("S"))
				vesselType = "'V','S','O','R'";
			else
				vesselType = "'C','J'";
			whereCond = whereCond +" and  commercial_vessel_type in ("+vesselType+")";
		}
		 
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getRegion()))){
			whereCond = whereCond +" and   h.company_code = '"+bunkerReportBean.getRegion()+"'";
		}
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getBunkerType()))){
			whereCond = whereCond +" and   d.bunker_type_id = '"+bunkerReportBean.getBunkerType()+"'";
		}
		
		whereCond = whereCond +" and   h.supplied_port in  ("+finalPort+")";
		
		String vesselQuery = "  select distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master inner join voyage v on vessel_id = vessel_code "
				+ " inner join po_bunker_supplied h on v.voyage_id=h.voyage_id inner join po_bunker_supplied_dtl d on d.purchase_order_no=h.purchase_order_no "
				+ " where nominated_date is not null "+whereCond+""
				+" union "+
			  " select "+
			"  distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master "+
			 " inner join voyage v on vessel_id = vessel_code "+
			  " inner join po_bunker_supplied h on h.vessel_id = v.vessel_id "
			  + " inner join po_bunker_supplied_dtl d on d.purchase_order_no=h.purchase_order_no "+
			 " where h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date is not null "+whereCond+" ";	
		
		
		List<BunkerReportBean> lVesselList = jdbcTemplate.query(vesselQuery ,	new BeanPropertyRowMapper<>(BunkerReportBean.class));
		
		 for (BunkerReportBean bunkerReportBeanDtl : lVesselList) {
			 
		String result = "  select monthname as month ,coalesce(t.rate,'0') ::Numeric as rate from (  "+
				" (    select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from(   "+
		" SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+  
		" )a     "+
		" left join    "+
		" (select to_char(nominated_date,'MON') as month,round(coalesce(sum(amount_usd),'0'),2) rate   "+
		" FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no   "+
		" inner join voyage v on v.voyage_id=h.voyage_id  "+
		 " inner join vessel_master vm on v.vessel_id = vm.vessel_code and  v.vessel_id = vessel_code "+
		 " WHERE nominated_date IS NOT NULL "+whereCond+ " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'" +
		  " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code   "
		  + " union"
		  + " select to_char(nominated_date,'MON') as month,round(coalesce(sum(amount_usd),'0'),2) rate "
		  + " FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no"
		  + " inner join vessel_master vm on h.vessel_id = vm.vessel_code "
		  + " WHERE h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date IS NOT NULL "+whereCond+ ""
		  + " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'"
		  + " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code "		  
		  + ") t on t.month = a.monthname)   order by extract(MONTH FROM to_date( a.monthname,'MON')) ";

	 
		  List<BunkerReportBean> lSupplierDetailList = jdbcTemplate.query(result,new BeanPropertyRowMapper<>(BunkerReportBean.class));
	  bunkerReportBeanDtl.setlMonthRateList(lSupplierDetailList);
		  lFinalList.add(bunkerReportBeanDtl);
		  
		}
	  	ObjChartBean.setlFinalList(lFinalList);
		return ObjChartBean;
	}
	
	@Override
	public ChartBean bunkerVesselRateGraph(BunkerReportBean bunkerReportBean) throws ParseException {
		ChartBean ObjChartBean = new ChartBean(); 
		
	String finalPort="";
	String vesselType = "";
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getPort()))){
			finalPort = bunkerReportBean.getPort();
		}else{
			finalPort= bunkerReportBean.getPortIso().replaceAll("''", "'");
		}
		
		
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		String whereCond = "";

		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getYearId()))){
			whereCond = whereCond +" and  to_char(nominated_date,'YYYY') = '"+bunkerReportBean.getYearId()+"'";
		}
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getVesselType()))){
			if(bunkerReportBean.getVesselType().equals("S"))
				vesselType = "'V','S','O','R'";
			else
				vesselType = "'C','J'";
			whereCond = whereCond +" and  commercial_vessel_type in ("+vesselType+")";
		}
		/*if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getPort()))){
			whereCond = whereCond +" and   h.supplied_port = '"+bunkerReportBean.getPort()+"'";
		}*/
		
		if(!"".equalsIgnoreCase(checkEmptyString(bunkerReportBean.getRegion()))){
			whereCond = whereCond +" and   h.company_code = '"+bunkerReportBean.getRegion()+"'";
		}
		
		whereCond = whereCond +" and   h.supplied_port in  ("+finalPort+")";
		
		String vesselQuery = "  select distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master inner join voyage v on vessel_id = vessel_code "
				+ " inner join po_bunker_supplied h on v.voyage_id=h.voyage_id where nominated_date is not null "+whereCond+""
				+" union "+
			  " select "+
			"  distinct vessel_name as vesselName ,vessel_code as vesselCode from vessel_master "+
			 " inner join voyage v on vessel_id = vessel_code "+
			  " inner join po_bunker_supplied h on h.vessel_id = v.vessel_id "+
			 " where h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date is not null "+whereCond+" ";	
		
		
		List<BunkerReportBean> lVesselList = jdbcTemplate.query(vesselQuery ,	new BeanPropertyRowMapper<>(BunkerReportBean.class));
		
		 for (BunkerReportBean bunkerReportBeanDtl : lVesselList) {
			 
		String result = "  select monthname as month ,coalesce(t.rate,'0') ::Numeric as rate from (  "+
				" (    select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from(   "+
		" SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+  
		" )a     "+
		" left join    "+
		" (select to_char(nominated_date,'MON') as month,round(coalesce(sum(amount_usd),'0')/coalesce(sum(quantity),'0'),2) rate  "+
		" FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no   "+
		" inner join voyage v on v.voyage_id=h.voyage_id  "+
		 " inner join vessel_master vm on v.vessel_id = vm.vessel_code and  v.vessel_id = vessel_code "+
		 " WHERE nominated_date IS NOT NULL      "+whereCond+ " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'" +
		  " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code   "
		  + " union"
		  + " select to_char(nominated_date,'MON') as month,round(coalesce(sum(quantity),'0'),2) rate "
		  + " FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no"
		  + " inner join vessel_master vm on h.vessel_id = vm.vessel_code "
		  + " WHERE h.voyage_id in('TP_VOYAGE','REPOSITION','ADHOC') and nominated_date IS NOT NULL "+whereCond+ ""
		  + " and vm.vessel_code = '"+bunkerReportBeanDtl.getVesselCode()+"'"
		  + " group by to_char(nominated_date,'MON'),vessel_name,to_char(nominated_date,'MM'), vessel_code "
		  + " ) t on t.month = a.monthname)   order by extract(MONTH FROM to_date( a.monthname,'MON')) ";

	 
		  List<BunkerReportBean> lSupplierDetailList = jdbcTemplate.query(result,new BeanPropertyRowMapper<>(BunkerReportBean.class));		  bunkerReportBeanDtl.setlMonthRateList(lSupplierDetailList);
		  lFinalList.add(bunkerReportBeanDtl);
		  
		}
	  	ObjChartBean.setlFinalList(lFinalList);
		return ObjChartBean;
	}
	
	@Override
	public BunkerReportResultBean getvessel(String formCode) {
		BunkerReportResultBean resultBean = new BunkerReportResultBean();
		List<BunkerReportBean> vesselList = new ArrayList<>();

		try { 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			vesselList = jdbcTemplate.query(BunkerReportQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
					BunkerReportBean.class), formCode, userId); 
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return resultBean;

	}
	
	
	@Override
	public ChartBean bunkerConsumptionValues(BunkerReportBean bunkerReportBean)  {
		ChartBean ObjChartBean = new ChartBean(); 
		
		List<BunkerReportBean> lFinalList = new ArrayList<>();
		
		String vesselQuery = "  with a as "+
				" ( "+
				" select  arrival_rpt_id,voyage_id,vessel_arrived_harbour,to_port,lag(to_port) over (order by arrival_rpt_id) as pre_port,port_sequence,bunker_type_id,quantity  "+
				"  from vessel_arrival_hdr  inner join  vessel_arrival_rob_dtl on arrival_rpt_id=vessel_arrival_id  "+
				" where vessel='"+bunkerReportBean.getVesselId()+"' and vessel_arrived_harbour >=to_date('"+bunkerReportBean.getValidFrom()+"','dd/mm/yyyy') and vessel_arrived_harbour <=to_date('"+bunkerReportBean.getValidTo()+"','dd/mm/yyyy')  and bunker_type_id='BT001' "+
				" order by vessel_arrived_harbour asc   "+
				" )  "+
				" ,b as ( "+
				" select departure_id,port_id,voyage_no,commenced_discharge, lag(commenced_discharge) over (order by departure_id) next_commenced_discharge, "+
				" next_port,speed,port_sequence,foconsumpionqty,fosuppliedqty, "+
				" coalesce(date_part('epoch'::text, commenced_discharge-lag(commenced_discharge) over (order by departure_id))/3600::double precision,'0') as dateDiff "+
				" from vessel_departure_hdr  "+
				" where vessel_name='"+bunkerReportBean.getVesselId()+"' and commenced_discharge >=to_date('"+bunkerReportBean.getValidFrom()+"','dd/mm/yyyy') and commenced_discharge <=to_date('"+bunkerReportBean.getValidTo()+"','dd/mm/yyyy')   "+ 
				" order by commenced_discharge asc "+
				" ) ,c as  "+
				" ( "+
				" select row_number() over() as id,a.arrival_rpt_id,a.voyage_id,a.vessel_arrived_harbour,a.to_port,a.port_sequence,a.bunker_type_id, "+
				" b.departure_id,b.port_id,b.voyage_no,b.commenced_discharge,b.next_port,b.speed,b.port_sequence dep_port_seq,b.foconsumpionqty  ,a.quantity,fosuppliedqty, "+
				"  coalesce(lag(quantity+fosuppliedqty) over (order by arrival_rpt_id), 0)-(quantity)   as fo_cons,dateDiff  , "+
				" (select distance  from distance_master where  (from_port=to_port and to_port=pre_port) or (from_port=pre_port and to_port=to_port ) limit 1 )  as distance    "+
				" from a inner join b on a.voyage_id= b.voyage_no and a.to_port=b.port_id  and a.port_sequence=b.port_sequence  "+
				" ) "+
				" ,d as ( select   id,arrival_rpt_id, voyage_id, vessel_arrived_harbour, to_port, port_sequence, bunker_type_id, "+
				"  departure_id, port_id, voyage_no, commenced_discharge, next_port, speed, port_sequence port_sequence1, foconsumpionqty  ,quantity,fosuppliedqty, "+
				"   fo_cons,dateDiff, "+
				"  case when id='1' then '0' else fo_cons/dateDiff end as avg,distance,round(distance/dateDiff::numeric,2) as avg_spd "+
				" from C where dateDiff<> 0 )"
				+ " select   id,arrival_rpt_id, voyage_id, vessel_arrived_harbour, to_port, port_sequence, bunker_type_id,  "+
				" departure_id, port_id, voyage_no, commenced_discharge, next_port, speed, port_sequence1, foconsumpionqty  ,quantity,fosuppliedqty,  "+
				" fo_cons,dateDiff,  avg,distance,  avg_spd ,(select min(avg) from d ) as minavg ,(select max(avg) from d ) as maxavg,(select min(avg_spd)  from d )as minavg_spd, "+
				" (select max(avg_spd) from d ) as maxavg_spd from d    ";	
		
		// minavg  maxavg minavg_spd maxavg_spd
		List<BunkerReportBean> lVesselList = jdbcTemplate.query(vesselQuery ,	new BeanPropertyRowMapper<>(BunkerReportBean.class));
		 
	  	ObjChartBean.setlFinalList(lVesselList);
	  	
		try {
			
			auditLogDao.auditLogForInsertList("", "F3536", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
	  	
		return ObjChartBean;
	}
	
}
