package com.feedertech.financial.collectionforecast;

public class CollectionForecastQueryUtill {

	public static final String Get_Expected_Date(double expectedDays){
		String query="select to_char(to_date(?,'dd/mm/yyyy') + interval '"+expectedDays+"day' ,'dd/mm/yyyy')     ;";
		
		return query;
	}

	public static final String CONSOLIDATED_SOA = "select * from vw_collection_forecast(?,?,?)   where  company_code = ?";
	
	public static final String Customer_List ="select acct_head_code as id from mlo_master";
	
	public static final String customerList  =	"select acct_head_code as id,mlo_short_name||'-'||mlo_name  as text from MLO_MASTER ORDER BY mlo_name";

	public static String Customer(String customerids) {
		// TODO Auto-generated method stub
		String query="select acct_head_code as id,acct_head_code|| ' - ' || mlo_name as text from mlo_master where acct_head_code in ("+customerids+") order by text";
		return query;
		
		
	}
	
	public static String CustomerByAmount(String customerids) {
		// TODO Auto-generated method stub
		String query="select acct_head_code as id,acct_head_code|| ' - ' || mlo_name as text from mlo_master where acct_head_code in ("+customerids+") ";
		return query;
		
		
	}
	
	public static String CUSTOMER_LIST(String custName , String accountHead)
	{
		String query="select mlo_name as customer  from mlo_master where acct_head_code in ("+custName+") order by "+accountHead+" ";
		return query;
	}
 
	public static final String GET_CUS_ACC_CODE = "select acct_head_code from mlo_master where UPPER(mlo_name)=UPPER(?) ";
}
