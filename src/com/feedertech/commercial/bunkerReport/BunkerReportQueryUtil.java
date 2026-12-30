package com.feedertech.commercial.bunkerReport;

public class BunkerReportQueryUtil {
 
	public static String concatBunkerCostReport(String select, String groupBy, String orderBy, String totalSelect, String totalGroupBY,
			String totalSelectOuter,String pivotQuery,String year) {
		String check ="";
		String whereCondition="";
		String whereCondition1="";
		String whereCondition2 ="";
		String whereCondition3 ="";
		String whereCondition4 ="";
		if(totalSelectOuter.contains("total ") && totalSelectOuter.contains("total1 ") ){
			check = "total ,total1  "; 
		}else{
			check = "total ";
		} 
		
		if(pivotQuery.contains("vesselName") ){
			String replace = pivotQuery.replaceAll("character varying", "");
		if("vesselName".equalsIgnoreCase(replace.trim()) ){
			check = "total1 ";
		}
		}
		
		if(pivotQuery.contains("vesselName") ){
			if("".equalsIgnoreCase(whereCondition)){
				whereCondition =whereCondition + " on t1.vesselName = t2.vesselName ";
				whereCondition1 = whereCondition1+ " ,temp3.vesselname " ;
				whereCondition2= whereCondition2+ " ,vs.VESSEL_NAME as vesselName" ;
				whereCondition3= whereCondition3+ " ,''total1'' as vesselName " ;
				whereCondition4 =whereCondition4 + ",  vs.VESSEL_NAME";
			}else{
				whereCondition =whereCondition + " and  t1.vesselName = t2.vesselName ";
				whereCondition1 = whereCondition1+ " ,temp3.vesselname " ;
				whereCondition2= whereCondition2+ " ,vs.VESSEL_NAME as vesselName" ;
				whereCondition3= whereCondition3+ " ,''total1'' as vesselName " ;
				whereCondition4 =whereCondition4 + ",  vs.VESSEL_NAME";
			}
		} 
		 
		if(pivotQuery.contains("supplierName") ){
			if("".equalsIgnoreCase(whereCondition)){
				whereCondition =whereCondition + " on t1.supplierName = t2.supplierName ";
				whereCondition1 = whereCondition1+ " ,temp3.suppliername " ;
				whereCondition2= whereCondition2+ " , vm.vendor_name as supplierName ";
				whereCondition3= whereCondition3+ " ,''total'' as supplierName " ;
				whereCondition4 =whereCondition4 + ",  vm.vendor_name ";
			}else{
				whereCondition =whereCondition + " and  t1.supplierName = t2.supplierName ";
				whereCondition1 = whereCondition1+ " ,temp3.suppliername " ;
				whereCondition2= whereCondition2+ " , vm.vendor_name as supplierName ";
				whereCondition3= whereCondition3+ " ,''total'' as supplierName " ;
				whereCondition4 =whereCondition4 + ",  vm.vendor_name ";
			}
		} 

		String bunkerRateQuery =  "   select distinct temp3.rnum"+whereCondition1+",round(coalesce(jan,0),2) jan,round(coalesce(feb,0),2) feb,round(coalesce(mar,0),2) mar,"
				+" round(coalesce(apr,0),2) apr,round(coalesce(may,0),2) may,round(coalesce(jun,0),2) jun, round(coalesce(jul,0),2) jul,round(coalesce(aug,0),2) aug, "
				+ "round(coalesce(sep,0),2) sep,round(coalesce(oct,0),2) oct,round(coalesce(nov,0),2) nov,round(coalesce(dec,0),2) as dec ,round(coalesce(jan,0)+"
				+ "coalesce(feb,0)+coalesce(mar,0)+coalesce(apr,0)+coalesce(may,0)+coalesce(jun,0)+ coalesce(jul,0)+coalesce(aug,0)+ coalesce(sep,0)+coalesce(oct,0)+"
				+ "coalesce(nov,0)+coalesce(dec,0),2)  as total from ( "
				+" SELECT * FROM crosstab( "
				+" 'select t2.rnum, t1.* from  (   select * from (select  * from (SELECT "
				+ select
				+ " FROM  ( SELECT supplier_id   po , pd.amount_usd  AS amount ,  "
				+ " NOMINATED_DATE, pbs.vessel_id as vesselId "
				+ " FROM   po_bunker_supplied_dtl pd, "
				+ " po_bunker_supplied pbs "
				+ " WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c "
				+ " inner join vendor_master vm on vm.vendor_code = c.po inner join VESSEL_MASTER vs on   vs.VESSEL_CODE = c.vesselId "
				+ " "
				//+ whereQuery
				+ " GROUP BY "
				+ groupBy
				+ " ,To_char(NOMINATED_DATE,''MM'') order by "+orderBy+" , cast(To_char(NOMINATED_DATE,''MM'') as int)) temp1 union select * from "
				+ " ( select "+check+", monthname ,sum(amount) from ( select "
				+ totalSelectOuter
				+ " from (SELECT "
				+ totalSelect
				+ " FROM   po_bunker_supplied_dtl pd, po_bunker_supplied pbs WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and  NOMINATED_DATE is not null) t1 "
				+ " where To_char(NOMINATED_DATE,''YYYY'') = ''"+year+"'"+"'" 
				 +" group by "
				+ totalGroupBY
				+ " , cast(To_char(NOMINATED_DATE,''MM'') as int) order by "+check+" , cast(To_char(NOMINATED_DATE,''MM'') as int)) t "
				+ " group by "+check+" , monthname ) t  )  as temp2 order by " +pivotQuery.replaceAll("character varying", "") +") t1  inner join "
				+ " (SELECT row_number() over() rnum "+whereCondition2 +"    FROM  "
				+ "( SELECT supplier_id   po , pbs.vessel_id as vesselId  , NOMINATED_DATE FROM   po_bunker_supplied_dtl pd, "
				+ " po_bunker_supplied pbs  WHERE PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c  inner join vendor_master vm "
				+ " on vm.vendor_code = c.po inner join VESSEL_MASTER vs  on   vs.VESSEL_CODE = c.vesselId where   to_char(NOMINATED_DATE,''YYYY'') = ''"+year+"'"+"'" 
				+" GROUP BY   "+whereCondition4.replaceFirst(",", "")+"  union select 0 as rnum "+whereCondition3+"   ) t2 " +whereCondition 
				+ "  order by rnum', "
  +" 'select to_char(t_month,''MON'') from generate_series(''"+year+"-01-01''::date,''"+year+"-12-31''::date,''1 month'') as t_month') "
 +"  as ct( rnum integer, "+pivotQuery+", JAN   numeric, FEB numeric,MAR numeric,APR numeric,MAY numeric,JUN numeric,JUL numeric,AUG numeric, SEP numeric, "+ 
  "   OCT numeric,NOV numeric,DEC numeric)) temp3 order by "+ pivotQuery.replaceAll("character varying", "")  ;

		return bunkerRateQuery;
	}
		
	 	public static String concatBunkerQuatityReport(String select, String groupBy, String orderBy, String whereQuery, String totalSelect,
				String totalGroupBY, String totalSelectOuter,String pivotQuery,String year) {
		
		String check ="";
		String whereCondition="";
		String whereCondition1="";
		String whereCondition2="";
		String whereCondition3="";
		String whereCondition4="";
		if(pivotQuery.contains("port") ){
		if(totalSelectOuter.contains("total ") && totalSelectOuter.contains("total1 ") ){
			check = "total ,total1 , port"; 
		}else{
			String replace = pivotQuery.replaceAll("character varying", "").replaceAll(" ", "");
			if("port".equalsIgnoreCase(replace.trim()) ){
				check = "port ";
			}else if("vesselName,port".equalsIgnoreCase(replace.trim()) ){
				check = "  total1,port";
			}
			else{
			check = "  total,port";
			}
		}}else{
			if(totalSelectOuter.contains("total ") && totalSelectOuter.contains("total1 ") ){
				check = " total, total1 "; 
			}else{
				check = "total ";
			}
		}
		if(pivotQuery.contains("vesselName") ){
			String replace = pivotQuery.replaceAll("character varying", "");
		if("vesselName".equalsIgnoreCase(replace.trim()) ){
			check = "total1 ";
		}
		}
		
		if(pivotQuery.contains("vesselName") ){
			if("".equalsIgnoreCase(whereCondition)){
				whereCondition =whereCondition + " on t1.vesselName = t2.vesselName ";
				whereCondition1 = whereCondition1+ " ,temp3.vesselname " ;
				whereCondition2= whereCondition2+ " ,vs.VESSEL_NAME as vesselName " ;
				whereCondition3= whereCondition3+ " ,''total1'' as vesselName " ;
				whereCondition4 =whereCondition4 + ", vs.VESSEL_NAME ";
			}else{
				whereCondition =whereCondition + " and  t1.vesselName = t2.vesselName ";
				whereCondition1 = whereCondition1+ " ,temp3.vesselname " ;
				whereCondition2= whereCondition2+ " ,vs.VESSEL_NAME as vesselName" ;
				whereCondition3= whereCondition3+ " ,''total1'' as vesselName " ;
				whereCondition4 =whereCondition4 + ",  vs.VESSEL_NAME";
			}
		} 
		if(pivotQuery.contains("port") ){
			if("".equalsIgnoreCase(whereCondition)){
				whereCondition =whereCondition + " on t1.port = t2.port ";
				whereCondition1 = whereCondition1+ " ,temp3.port " ;
				whereCondition2= whereCondition2+ " ,  port " ;
				whereCondition3= whereCondition3+ " , ''total2'' port" ;
				whereCondition4 =whereCondition4 + ", port ";
			}else{
				whereCondition =whereCondition + " and  t1.port = t2.port ";
				whereCondition1 = whereCondition1+ " ,temp3.port " ;
				whereCondition2= whereCondition2+ " ,  port " ;
				whereCondition3= whereCondition3+ " , ''total2'' port " ;
				whereCondition4 =whereCondition4 + ", port ";
			}
		} 
		if(pivotQuery.contains("supplierName") ){
			if("".equalsIgnoreCase(whereCondition)){
				whereCondition =whereCondition + " on t1.supplierName = t2.supplierName ";
				whereCondition1 = whereCondition1+ " ,temp3.suppliername " ;
				whereCondition2= whereCondition2+ " , vm.vendor_name as supplierName ";
				whereCondition3= whereCondition3+ " ,''total'' as supplierName " ;
				whereCondition4 =whereCondition4 + ", vm.vendor_name " ;
			}else{
				whereCondition =whereCondition + " and  t1.supplierName = t2.supplierName ";
				whereCondition1 = whereCondition1+ " ,temp3.suppliername " ;
				whereCondition2= whereCondition2+ " , vm.vendor_name as supplierName ";
				whereCondition3= whereCondition3+ " ,''total'' as supplierName " ;
				whereCondition4 =whereCondition4 + ",  vm.vendor_name ";
			}
		} 
		
		
			String bunkerRateQuery = " select distinct temp3.rnum"+whereCondition1+",round(coalesce(jan,0),4) jan,round(coalesce(feb,0),4) feb, "+
           " round(coalesce(mar,0),4) mar,round(coalesce(apr,0),4) apr,round(coalesce(may,0),4) may,round(coalesce(jun,0),4) jun,round(coalesce(jul,0),4) jul,"
           + " round(coalesce(aug,0),4) aug,round(coalesce(sep,0),4) sep,round(coalesce(oct,0),4) oct,round(coalesce(nov,0),4) nov,round(coalesce(dec,0),4) as dec,"
           + "round(coalesce(jan,0)+coalesce(feb,0)+coalesce(mar,0)+coalesce(apr,0)+coalesce(may,0)+coalesce(jun,0)+ coalesce(jul,0)+coalesce(aug,0)+"
           + "coalesce(sep,0)+coalesce(oct,0)+coalesce(nov,0)+coalesce(dec,0),4)  as total  from ( "
					+" SELECT * FROM crosstab( "
					+" 'select t2.rnum, t1.* from  (   select * from (select  * from (SELECT "
					+ select
					+ " FROM  ( SELECT supplier_id   po , case when pd.quantity_delivered=0 then pd.quantity else pd.quantity_delivered end AS quantity,  "
					+ " NOMINATED_DATE, pbs.vessel_id as vesselId,pbs.supplied_port as port "
					+ " FROM   po_bunker_supplied_dtl pd, "
					+ " po_bunker_supplied pbs "
					+ " WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c "
					+ " inner join vendor_master vm on vm.vendor_code = c.po inner join VESSEL_MASTER vs on   vs.VESSEL_CODE = c.vesselId "
					+ " "
					+ whereQuery
					+ " GROUP BY "
					+ groupBy
					+ " ,To_char(NOMINATED_DATE,''MM'') order by "+orderBy+" , cast(To_char(NOMINATED_DATE,''MM'') as int)) temp1 union select * from "
					+ " ( select "+check+", monthname ,sum(quantity) from ( select "
					+ totalSelectOuter
					+ " from (SELECT "
					+ totalSelect
					+ " FROM   po_bunker_supplied_dtl pd, po_bunker_supplied pbs WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and  NOMINATED_DATE is not null) t1 "
					+ " where To_char(NOMINATED_DATE,''YYYY'') = ''"+year+"'"+"'" 
					 +" group by "
					+ totalGroupBY
					+ " , cast(To_char(NOMINATED_DATE,''MM'') as int) order by "+check+" , cast(To_char(NOMINATED_DATE,''MM'') as int)) t "
					+ " group by "+check+" , monthname ) t  )  as temp2 order by " +pivotQuery.replaceAll("character varying", "") +") t1  inner join "
					+ " (SELECT row_number() over() rnum "+whereCondition2+"   FROM  "
					+ "( SELECT supplier_id   po , pbs.vessel_id as vesselId,pbs.supplied_port as port , NOMINATED_DATE FROM   po_bunker_supplied_dtl pd, "
					+ " po_bunker_supplied pbs  WHERE PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c  inner join vendor_master vm "
					+ " on vm.vendor_code = c.po inner join VESSEL_MASTER vs  on   vs.VESSEL_CODE = c.vesselId where   to_char(NOMINATED_DATE,''YYYY'') = ''"+year+"'"+"'" 
					+" GROUP BY  "+whereCondition4.replaceFirst(",", "")+"  union select 0 as rnum "+whereCondition3+" ) t2 " +whereCondition 
					+ "  order by rnum', "
      +" 'select to_char(t_month,''MON'') from generate_series(''"+year+"-01-01''::date,''"+year+"-12-31''::date,''1 month'') as t_month') "
     +"  as ct( rnum integer, "+pivotQuery+", JAN   numeric, FEB numeric,MAR numeric,APR numeric,MAY numeric,JUN numeric,JUL numeric,AUG numeric, SEP numeric, "+ 
      "   OCT numeric,NOV numeric,DEC numeric)) temp3 order by "+ pivotQuery.replaceAll("character varying", "") ;

			return bunkerRateQuery;
		}
	
	public static String bunkerPlattRateReport(String year, String port) {

		String bunkerRateQuery = " select month,rate,market_Rate from ( "
				+ " select count(*),To_char(NOMINATED_DATE,'MON') as month ,To_char(NOMINATED_DATE,'MM') as month_num, "
				+ " round(sum(coalesce(AMOUNT_USD,0)/coalesce(QUANTITY,0))/count(*),2) as rate,round(sum(coalesce(p.MARKET_RATE,d.MARKET_RATE))/count(*),2) MARKET_RATE  "
				+ " from po_bunker_supplied p inner join po_bunker_supplied_dtl d on p.PURCHASE_ORDER_NO=d.PURCHASE_ORDER_NO where  "
				+ " NOMINATED_DATE is not null and VERIFY_FLAG='Y' and BUNKER_TYPE_ID='BT001'  and To_char(NOMINATED_DATE,'YYYY') = "
				+ "'"+year+"'" 
				 + " and SUPPLIED_PORT='"+ port+"'"
				+ "	group by To_char(NOMINATED_DATE,'MON') ,To_char(NOMINATED_DATE,'MM') " + " union all "
				+ "	select count(*),'AVERGAE' as month ,'13' as month_num,round(sum(coalesce(AMOUNT_USD,0)/coalesce(QUANTITY,0))/count(*),2) as rate, "
				+ "	round(sum(coalesce(p.MARKET_RATE,d.MARKET_RATE))/count(*),2) MARKET_RATE "
				+ "	 from po_bunker_supplied p inner join po_bunker_supplied_dtl d on p.PURCHASE_ORDER_NO=d.PURCHASE_ORDER_NO where "
				+ "	NOMINATED_DATE is not null and VERIFY_FLAG='Y' and BUNKER_TYPE_ID='BT001' and To_char(NOMINATED_DATE,'YYYY') ="
				+ "'"+year+"'" 
				+ " and SUPPLIED_PORT='"+ port+"'	) A order by month_num ";

		return bunkerRateQuery;
	}
	
	public static String bunkerRegionWiseRateReport(String year, String bunkerType){
		String bunkerRateQuery = "   select (coalesce(sum(JAN),0)+coalesce(sum(feb),0)+coalesce(sum(mar),0)+coalesce(sum(apr),0)+coalesce(sum(may),0)+ "+
 " coalesce(sum(jun),0)+coalesce(sum(jul),0)+ coalesce(sum(aug),0)+ coalesce(sum(sep),0)+coalesce(sum(oct),0)+ "+
 "  coalesce(sum(nov),0)+coalesce(sum(dec),0)) as total, sum(JAN) jan,sum(feb) feb,sum(mar) mar,sum(apr) apr,sum(may) may, "+
 "   sum(jun) jun,sum(jul) jul,sum(aug) aug,sum(sep) sep, sum(oct) oct,sum(nov) nov,sum(dec) as  dec , company from ( "+
 " select CASE WHEN  to_char(nominated_date,'MM')='01'  THEN round(sum(coalesce(amount_usd,0)),2) END AS JAN,CASE WHEN  to_char(nominated_date,'MM')='02'  THEN round(sum(coalesce(amount_usd,0)),2) END AS FEB, "+
 " case when to_char(nominated_date,'MM')='03' then  round(sum(coalesce(amount_usd,0)),2)  end as MAR,CASE WHEN  to_char(nominated_date,'MM')='04'  THEN round(sum(coalesce(amount_usd,0)),2) END AS APR, "+
 " case when to_char(nominated_date,'MM')='05' then  round(sum(coalesce(amount_usd,0)),2)  end as MAY,case when to_char(nominated_date,'MM')='06' then  round(sum(coalesce(amount_usd,0)),2)  end as JUN, "+
 " case when to_char(nominated_date,'MM')='07' then  round(sum(coalesce(amount_usd,0)),2)   end as JUL, case when to_char(nominated_date,'MM' )= '08' then  round(sum(coalesce(amount_usd,0)),2)   end as AUG , "+
 "  case when to_char(nominated_date,'MM')='09' then  round(sum(coalesce(amount_usd,0)),2)   end as SEP, case when to_char(nominated_date,'MM')='10' then  round(sum(coalesce(amount_usd,0)),2)   end as OCT, "+
 " case when to_char(nominated_date,'MM')='11' then  round(sum(coalesce(amount_usd,0)),2)   end as NOV,case when to_char(nominated_date,'MM')='12' then  round(sum(coalesce(amount_usd,0)),2)   end as DEC  , "+
 " case when company_code='C0001' then 'DUBAI' when company_code='C0028' then 'SINGAPORE' when company_code='C0021' then 'MALAYSIA' else '' end as company  from po_bunker_supplied h  "+
 " inner join po_bunker_supplied_dtl d on h.purchase_order_no=d.purchase_order_no where nominated_date is not null and bunker_type_id in ('"+bunkerType+"') and To_char(NOMINATED_DATE,'YYYY') = "+
 "'"+year+"'" +
 " group by company_code,to_char(h.nominated_date,'MM')  order by to_char "+
 " (nominated_date,'MM')) temp group by company "+
 " union all "+
 " select (coalesce(sum(JAN),0)+coalesce(sum(feb),0)+coalesce(sum(mar),0)+coalesce(sum(apr),0)+coalesce(sum(may),0)+ "+
 "  coalesce(sum(jun),0)+coalesce(sum(jul),0)+ coalesce(sum(aug),0)+ coalesce(sum(sep),0)+coalesce(sum(oct),0)+ "+
 "  coalesce(sum(nov),0)+coalesce(sum(dec),0)) as total, sum(JAN) jan,sum(feb) feb,sum(mar) mar,sum(apr) apr,sum(may) may, "+
 "   sum(jun) jun,sum(jul) jul,sum(aug) aug,sum(sep) sep, sum(oct) oct,sum(nov) nov,sum(dec) as  dec ,'TOTAL' as company from( "+
 " select CASE WHEN  to_char(nominated_date,'MM')='01'  THEN round(sum(coalesce(amount_usd,0)),2) END AS JAN,CASE WHEN  to_char(nominated_date,'MM')='02'  THEN round(sum(coalesce(amount_usd,0)),2) END AS FEB, "+
 " case when to_char(nominated_date,'MM')='03' then  round(sum(coalesce(amount_usd,0)),2)  end as MAR,CASE WHEN  to_char(nominated_date,'MM')='04'  THEN round(sum(coalesce(amount_usd,0)),2) END AS APR, "+
 " case when to_char(nominated_date,'MM')='05' then  round(sum(coalesce(amount_usd,0)),2)  end as MAY,case when to_char(nominated_date,'MM')='06' then  round(sum(coalesce(amount_usd,0)),2)  end as JUN, "+
 " case when to_char(nominated_date,'MM')='07' then  round(sum(coalesce(amount_usd,0)),2)   end as JUL, case when to_char(nominated_date,'MM' )= '08' then  round(sum(coalesce(amount_usd,0)),2)   end as AUG , "+
 "  case when to_char(nominated_date,'MM')='09' then  round(sum(coalesce(amount_usd,0)),2)   end as SEP, case when to_char(nominated_date,'MM')='10' then  round(sum(coalesce(amount_usd,0)),2)   end as OCT, "+
 " case when to_char(nominated_date,'MM')='11' then  round(sum(coalesce(amount_usd,0)),2)   end as NOV,case when to_char(nominated_date,'MM')='12' then  round(sum(coalesce(amount_usd,0)),2)   end as DEC   "+
 "  from po_bunker_supplied h  "+
 " inner join po_bunker_supplied_dtl d on h.purchase_order_no=d.purchase_order_no where nominated_date is not null and bunker_type_id in ('"+bunkerType+"')  and To_char(NOMINATED_DATE,'YYYY') = "+
 "'"+year+"'" +
 " group by company_code,to_char(h.nominated_date,'MM')  order by to_char "+
 " (nominated_date,'MM'))temp1   ";///coalesce(quantity,0) and bunker_type_id='BT001'

		return bunkerRateQuery;
	}
	
	
	public static String bunkerRegionWiseQtyReport(String year, String bunkerType){
		 	String bunkerRateQuery = "   select (coalesce(sum(JAN),0)+coalesce(sum(feb),0)+coalesce(sum(mar),0)+coalesce(sum(apr),0)+coalesce(sum(may),0)+ "+
				"   coalesce(sum(jun),0)+coalesce(sum(jul),0)+ coalesce(sum(aug),0)+ coalesce(sum(sep),0)+coalesce(sum(oct),0)+ "+
  "   coalesce(sum(nov),0)+coalesce(sum(dec),0)) as total, coalesce(sum(JAN),0) jan,coalesce(sum(feb),0) feb,coalesce(sum(mar),0) mar, "+
"  coalesce(sum(apr),0) apr,  coalesce(sum(may),0) may,coalesce(sum(jun),0) jun,coalesce(sum(jul),0) jul,coalesce(sum(aug),0) aug,coalesce(sum(sep),0) sep, "+
  "   coalesce(sum(oct),0) oct,coalesce(sum(nov),0) nov,  coalesce(sum(dec),0) as  dec , company from ( "+
 " select CASE WHEN  to_char(nominated_date,'MM')='01'  THEN round(sum(quantity_delivered),3) END AS JAN,CASE WHEN  to_char(nominated_date,'MM')='02'  THEN round(sum(quantity_delivered),3) END AS FEB, "+
 " case when to_char(nominated_date,'MM')='03' then  round(sum(quantity_delivered),3)  end as MAR,CASE WHEN  to_char(nominated_date,'MM')='04'  THEN round(sum(quantity_delivered),3) END AS APR, "+
 " case when to_char(nominated_date,'MM')='05' then  round(sum(quantity_delivered),3)  end as MAY,case when to_char(nominated_date,'MM')='06' then  round(sum(quantity_delivered),3)  end as JUN, "+
 " case when to_char(nominated_date,'MM')='07' then  round(sum(quantity_delivered),3)   end as JUL, case when to_char(nominated_date,'MM' )= '08' then round(sum(quantity_delivered),3)   end as AUG , "+
 "  case when to_char(nominated_date,'MM')='09' then  round(sum(quantity_delivered),3)   end as SEP, case when to_char(nominated_date,'MM')='10' then  round(sum(quantity_delivered),3)   end as OCT, "+
 " case when to_char(nominated_date,'MM')='11' then round(sum(quantity_delivered),3)   end as NOV,case when to_char(nominated_date,'MM')='12' then  round(sum(quantity_delivered),3)   end as DEC  , "+
 " case when company_code='C0001' then 'DUBAI' when company_code='C0028' then 'SINGAPORE' when company_code='C0021' then 'MALAYSIA' else '' end as company  from po_bunker_supplied h  "+
 " inner join po_bunker_supplied_dtl d on h.purchase_order_no=d.purchase_order_no where nominated_date is not null and bunker_type_id='"+bunkerType+"'  and To_char(NOMINATED_DATE,'YYYY') = "+
 "'"+year+"'" +
 " group by company_code,to_char(h.nominated_date,'MM')  order by to_char "+
 " (nominated_date,'MM')) temp group by company "+
 " union all "+
 " select (coalesce(sum(JAN),0)+coalesce(sum(feb),0)+coalesce(sum(mar),0)+coalesce(sum(apr),0)+coalesce(sum(may),0)+ "+
 "  coalesce(sum(jun),0)+coalesce(sum(jul),0)+ coalesce(sum(aug),0)+ coalesce(sum(sep),0)+coalesce(sum(oct),0)+ "+
 "   coalesce(sum(nov),0)+coalesce(sum(dec),0)) as total,coalesce(sum(JAN),0) jan,coalesce(sum(feb),0) feb,coalesce(sum(mar),0) mar, "+
 "   coalesce(sum(apr),0) apr,  coalesce(sum(may),0) may,coalesce(sum(jun),0) jun,coalesce(sum(jul),0) jul,coalesce(sum(aug),0) aug,coalesce(sum(sep),0) sep, "+
 "   coalesce(sum(oct),0) oct,coalesce(sum(nov),0) nov,  coalesce(sum(dec),0) as  dec  ,'TOTAL' as company from("+
 " select CASE WHEN  to_char(nominated_date,'MM')='01'  THEN round(sum(quantity_delivered),3) END AS JAN,CASE WHEN  to_char(nominated_date,'MM')='02'  THEN round(sum(quantity_delivered),3) END AS FEB, "+
 " case when to_char(nominated_date,'MM')='03' then  round(sum(quantity_delivered),3)  end as MAR,CASE WHEN  to_char(nominated_date,'MM')='04'  THEN round(sum(quantity_delivered),3) END AS APR, "+
 " case when to_char(nominated_date,'MM')='05' then  round(sum(quantity_delivered),3)  end as MAY,case when to_char(nominated_date,'MM')='06' then  round(sum(quantity_delivered),3)  end as JUN, "+
 " case when to_char(nominated_date,'MM')='07' then  round(sum(quantity_delivered),3)   end as JUL, case when to_char(nominated_date,'MM' )= '08' then  round(sum(quantity_delivered),3)   end as AUG , "+
 "  case when to_char(nominated_date,'MM')='09' then  round(sum(quantity_delivered),3)   end as SEP, case when to_char(nominated_date,'MM')='10' then  round(sum(quantity_delivered),3)   end as OCT, "+
 " case when to_char(nominated_date,'MM')='11' then  round(sum(quantity_delivered),3)   end as NOV,case when to_char(nominated_date,'MM')='12' then  round(sum(quantity_delivered),3)  end as DEC   "+
 " from po_bunker_supplied h  "+
 " inner join po_bunker_supplied_dtl d on h.purchase_order_no=d.purchase_order_no where nominated_date is not null and bunker_type_id='"+bunkerType+"'  and To_char(NOMINATED_DATE,'YYYY') =  "+
 "'"+year+"'" +
 " group by company_code,to_char(h.nominated_date,'MM')  order by to_char "+
 " (nominated_date,'MM'))temp1  ";//and bunker_type_id='BT001'  and bunker_type_id='BT001'

 return bunkerRateQuery;
		}
	
	public static final String foQtyDubai = "	  select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate from ( "+
			" (  "+
					" select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
					 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+
			 " )a  "+
			" left join "+  
			" (select month,sum(rate) rate from ( "+
					  " select to_char(nominated_date,'MON') as month,sum(coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0)) rate FROM po_bunker_supplied h "+  
			" INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id = ? "+ 
					" and company_code='C0001' AND to_char(nominated_date,'YYYY') = ? group by to_char(nominated_date,'MON') ) t   "+
					  " group by month    ) t1 on t1.month = a.monthname "+
			  " )  order by extract(MONTH FROM to_date( a.monthname,'MON')) ";
			
			public static final String foQtySingaPore = "	  select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate from ( "+
			" (  "+
					" select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
					 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+
			 " )a  "+
			" left join "+  
			" (select month,sum(rate) rate from ( "+
					  " select to_char(nominated_date,'MON') as month,sum(coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0)) rate FROM po_bunker_supplied h "+  
			" INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id=? "+ 
					" and company_code='C0003' AND to_char(nominated_date,'YYYY') = ? group by to_char(nominated_date,'MON') ) t   "+
					  " group by month    ) t1 on t1.month = a.monthname "+
			  " )  order by extract(MONTH FROM to_date( a.monthname,'MON')) ";
			
	public static final String foQtyMalaysia = "	  select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate from ( "+
					" (  "+
							" select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
							 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+
					 " )a  "+
					" left join "+  
					" (select month,sum(rate) rate from ( "+
							  " select to_char(nominated_date,'MON') as month,sum(coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0)) rate FROM po_bunker_supplied h "+  
					" INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id=? "+ 
							" and company_code='C0021' AND to_char(nominated_date,'YYYY') = ? group by to_char(nominated_date,'MON') ) t   "+
							  " group by month    ) t1 on t1.month = a.monthname "+
					  " )  order by extract(MONTH FROM to_date( a.monthname,'MON')) ";		

	public static final String foRateDubai = "	  select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate from ( "+
	" (  "+
			" select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
			 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+
	 " )a  "+
	" left join "+  
	" (select month,sum(rate) rate from ( "+
			  " select to_char(nominated_date,'MON') as month,sum(round(coalesce(amount_usd,0)/coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0),2)) rate FROM po_bunker_supplied h "+  
	" INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id='BT001' "+ 
			" and company_code='C0001' AND to_char(nominated_date,'YYYY') = ? group by to_char(nominated_date,'MON') ) t   "+
			  " group by month    ) t1 on t1.month = a.monthname "+
	  " )  order by extract(MONTH FROM to_date( a.monthname,'MON')) ";
	
	public static final String foRateSingaPore = "	  select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate from ( "+
	" (  "+
			" select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
			 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "+
	 " )a  "+
	" left join "+  
	" (select month,sum(rate) rate from ( "+
			  " select to_char(nominated_date,'MON') as month,sum(round(coalesce(amount_usd,0)/coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0),2)) rate FROM po_bunker_supplied h "+  
	" INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id='BT001' "+ 
			" and company_code='C0003' AND to_char(nominated_date,'YYYY') = ? group by to_char(nominated_date,'MON') ) t   "+
			  " group by month    ) t1 on t1.month = a.monthname "+
	  " )  order by extract(MONTH FROM to_date( a.monthname,'MON')) ";
	
	
 	public static String getBunkerRateGarphValues(String year,String finalPort, String bunkerType) {
 		
	  String getFoBunkerPlattsRate  = "   select monthname as month ,coalesce(t1.rate,'0') ::Numeric as rate,coalesce(t1.market_rate,'0') ::Numeric as  market_rate , "+
			" (coalesce(t1.rate,'0') ::Numeric - coalesce(t1.market_rate,'0') ::Numeric) as diff "+
" from (   "+
		  " (    select to_char(mon_series,'MON') AS monthname, 0 AS rate,0 as market_rate,to_char(mon_series,'YYYY') AS yearname from( "+ 
		 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t   "+
		 " )a    "+
 " left join "+  
 " (select month, rate ,market_rate from ( "+  
		 " select to_char(nominated_date,'MON') as month,round(sum(coalesce(amount_usd,0)/coalesce(case when quantity_delivered=0 then quantity else quantity_delivered end,0,0))/count(*),2) rate, "+
 " round(sum(h.market_rate)/count(*),2) market_rate,count(*)   FROM po_bunker_supplied h "+    
 " INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no WHERE nominated_date IS NOT NULL AND bunker_type_id in ('"+bunkerType+"') "+   
		  "   AND to_char(nominated_date,'YYYY') = '"+year+"'  and supplied_port in ("+finalPort+") group by to_char(nominated_date,'MON') ) t   "+
  "   ) t1 on t1.month = a.monthname   "+
 " )  order by extract(MONTH FROM to_date( a.monthname,'MON'))" ;
	  
	  return getFoBunkerPlattsRate;
	}
	
	
	public static final String getSupplier = " select distinct vendor_code as supplierCode, split_part(vendor_name, ' ', 1) as supplierName  FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no inner join vendor_master on vendor_code=supplier_id  WHERE nominated_date IS NOT NULL    AND to_char(nominated_date,'YYYY') = ? order by supplierName " ;
	
	public static final String getQtySupplierWise 	="  select monthname as month ,coalesce(t.rate,'0') ::Numeric as rate from (  "+
			 "(    select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from(  "+
			 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t   "+
			 " )a    "+
			 "left join   "+
			 "(select to_char(nominated_date,'MON') as month,round(coalesce(sum(case when quantity_delivered=0 then quantity else quantity_delivered end),'0'),2) rate  "+
			 "FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no  "+
			 	" inner join vendor_master on vendor_code=supplier_id  WHERE nominated_date IS NOT NULL     "+
			  "  AND to_char(nominated_date,'YYYY') = ? and vendor_code= ? and d.bunker_type_id=? "+
			  "   group by to_char(nominated_date,'MON'),vendor_name,to_char(nominated_date,'MM'), vendor_code  "+
			 " order by vendor_name,to_char(nominated_date,'MM')) t on t.month = a.monthname)   order by extract(MONTH FROM to_date( a.monthname,'MON'))" ;
				 

	
	public static final String getRateSupplierWise 	="  select monthname as month ,coalesce(t.rate,'0') ::Numeric as rate from (  "+
 "(    select to_char(mon_series,'MON') AS monthname, 0 AS rate,to_char(mon_series,'YYYY') AS yearname from(  "+
 " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t   "+
 " )a    "+
 "left join   "+
 "(select to_char(nominated_date,'MON') as month,round(coalesce(sum(amount_usd),'0')/coalesce(sum(case when quantity_delivered=0 then quantity else quantity_delivered end),'0'),2) rate  "+
 "FROM po_bunker_supplied h  INNER JOIN po_bunker_supplied_dtl d ON h.purchase_order_no=d.purchase_order_no  "+
 	" inner join vendor_master on vendor_code=supplier_id  WHERE nominated_date IS NOT NULL    "+
  "  AND to_char(nominated_date,'YYYY') = ? and vendor_code= ? and d.bunker_type_id=? "+
  "   group by to_char(nominated_date,'MON'),vendor_name,to_char(nominated_date,'MM'), vendor_code  "+
 " order by vendor_name,to_char(nominated_date,'MM')) t on t.month = a.monthname)   order by extract(MONTH FROM to_date( a.monthname,'MON'))" ;



	public final static String GET_VESSEL = "select distinct  v.vessel_code as id , v.vessel_code||'-'||V.vessel_name as text,vessel_name from   vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where   vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? order by  v.vessel_code ";
	 
	

}
