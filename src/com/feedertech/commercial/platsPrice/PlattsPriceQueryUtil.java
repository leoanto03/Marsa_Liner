package com.feedertech.commercial.platsPrice;

public class PlattsPriceQueryUtil {

	  
	public static final String GET_port = "SELECT COUNT(port) FROM platts_port where port=? ";

 public static final String INSERT_port = "INSERT INTO platts_port (port) VALUES (?)";
 
	public static final String GET_PORT_LIST = "SELECT port AS id, port as text FROM platts_port ORDER BY port ASC";

	public static final String GET_PLATTS_CODE =//" SELECT CASE WHEN MAX(PLATS_ID) IS NULL THEN ? ELSE rpad(to_char(rpad(?,2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(PLATS_ID,3))+1)),5,0) END AS PLATS_ID from plats_price ";
			

" SELECT CASE WHEN MAX(PLATS_ID) IS NULL THEN ? ELSE rpad(MAX(PLATS_ID),'4',?)|| lpad(cast(cast((SUBSTRING(MAX(PLATS_ID),5)) as int)+1 as text),3,'0') END AS PLATS_ID  FROM plats_price ";

	public static final String ADD_PLATTS_PRICE = " insert into plats_price "
													+" ( "
													+" PLATS_ID  ,"
													+" 	YEAR  , "
													+" 	PLATS_PORT , "
													+" 	PLATS_DATE, "
													+" 	 MEAN_IFO_380, "
													+" 	MEAN_IFO_180, "
													+" 	MEAN_MGO, "
													+" 	MEAN_MDO, "
													+" 	LOW_IFO_380, "
													+" 	LOW_IFO_180, "
													+" 	LOW_MGO, "
													+" 	LOW_MDO, "
													+" 	High_IFO_380, "
													+" 	High_IFO_180, "
													+" 	High_MGO, "
													+" 	High_MDO, "
													+" 	created_by, "
													+" 	created_date )"
													+"  VALUES "
													+"  ( "
													+"    ?, "
													+"    ?, "
													+"    ?, to_date(  ?,'dd/mm/yyyy'), "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ? , "
													+"    ? , "
													+"    ?,  "
													+"    ?,  "
													+"    ? , "
													+"    ?,  "
													+"    ?,  "
													+"    ?,  "
													+"    ?,  "
													+"    ?,  "
													+"    current_date  "
													+"  )";
	
	public static final String ADD_PLATTS_PRICE_xl = " insert into plats_price "
			+" ( "
			+" PLATS_ID  ,"
			+" 	YEAR  , "
			+" 	PLATS_PORT , "
			+" 	PLATS_DATE, "
			+" 	 MEAN_IFO_380, "
			+" 	LOW_IFO_380,High_IFO_380, "
			+" 	MEAN_MGO, "
			+" 	LOW_MGO, "
			+" 	High_MGO, "
			+" 	created_by, "
			+" 	created_date )"
			+"  VALUES "
			+"  ( "
			+"    ?, "
			+"    ?, "
			+"    ?, "
			+"    to_date(  ?,'dd/mm/yyyy'), "
			+"    ?, "
			+"    ?, "
			+"    ?, "
			+"    ? , "
			+"    ? , "
			+"    ?,  "
			+"    ?,  "
			+"    current_date  "
			+"  )";
	
	public static final String GET_PLATTS_PRICE_LIST =" select PLATS_ID plattsPriceRefId,YEAR finYear,to_char(PLATS_DATE,'dd/mm/yyyy')  platsDate,case when PLATS_PORT='PSA' then 'SIN' else  PLATS_PORT end as port,round(MEAN_IFO_380,2) meanIfo ,round(MEAN_IFO_180,2) meanIf , "+
				" round(MEAN_MGO,2) meanMgo ,round(MEAN_MDO,2) meanMdo ,round(LOW_IFO_380,2) lowIfo ,round(LOW_IFO_180,2)  lowIf,round(LOW_MGO,2)  lowMgo,round(LOW_MDO,2) lowMdo ,round(High_IFO_380,2) highIfo ,round(High_IFO_180,2) highIf , "+
				" round(High_MGO,2) highMgo ,round(High_MDO,2)  highMdo from plats_price where year=?  order by PLATS_ID desc ";

	public static final String  GET_PLATTS_PRICE =" select PLATS_ID plattsPriceRefId,YEAR finYear,to_char(PLATS_DATE,'dd/mm/yyyy')  platsDate,PLATS_PORT port,round(MEAN_IFO_380,2) meanIfo ,round(MEAN_IFO_180,2) meanIf , "+
			" round(MEAN_MGO,2) meanMgo ,round(MEAN_MDO,2) meanMdo ,round(LOW_IFO_380,2) lowIfo ,round(LOW_IFO_180,2)  lowIf,round(LOW_MGO,2)  lowMgo,round(LOW_MDO,2) lowMdo ,round(High_IFO_380,2) highIfo ,round(High_IFO_180,2) highIf , "+
				" round(High_MGO,2) highMgo ,round(High_MDO,2)  highMdo from plats_price  where PLATS_ID =? ";
	
	public static final String  update =" update plats_price set   YEAR =? ,PLATS_PORT =?,PLATS_DATE =to_date(?,'dd/mm/yyyy')   ,MEAN_IFO_380 =? ,MEAN_IFO_180 =?, "+
			" MEAN_MGO =? ,MEAN_MDO =? ,LOW_IFO_380 =? ,LOW_IFO_180  =?,LOW_MGO =?,LOW_MDO =? ,High_IFO_380 =? ,High_IFO_180 =? , "+
			" High_MGO =? ,High_MDO =?,modified_by=?,modified_date=current_date    where PLATS_ID =? ";
	
	public static final String  Delete =" delete from plats_price   where PLATS_ID =? ";
	
	public static final String GET_PLATTS_PRICE_LIST_Date =" select PLATS_ID plattsPriceRefId,YEAR finYear,to_char(PLATS_DATE,'dd/mm/yyyy')  platsDate,case when PLATS_PORT='PSA' then 'SIN' else  PLATS_PORT end as port  ,round(MEAN_IFO_380,2) meanIfo ,round(MEAN_IFO_180,2) meanIf , "+
			" round(MEAN_MGO,2) meanMgo ,round(MEAN_MDO,2) meanMdo ,round(LOW_IFO_380,2) lowIfo ,round(LOW_IFO_180,2)  lowIf,round(LOW_MGO,2)  lowMgo,round(LOW_MDO,2) lowMdo ,round(High_IFO_380,2) highIfo ,round(High_IFO_180,2) highIf , "+
			" round(High_MGO,2) highMgo ,round(High_MDO,2)  highMdo from plats_price "
			+ "  where PLATS_DATE between  TO_DATE (?, 'DD/MM/YYYY') and   TO_DATE (?, 'DD/MM/YYYY')  order by PLATS_ID desc ";
	
	

}									
