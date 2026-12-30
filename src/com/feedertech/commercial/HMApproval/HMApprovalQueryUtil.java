package com.feedertech.commercial.HMApproval;

public class HMApprovalQueryUtil {

	public static final String GET_HM_APPROVAL_LIST = "SELECT im.INSURANCE_MASTER_ID insuranceMasterId ,v.vessel_name vesselName,im.vessel_code, INSURANCE_TYPE_ID insuranceTypeId, BROKER_CODE brokerCode, INSURER_CODE insurerCode, "
				+" TO_CHAR(hm.FROM_DATE,'dd/mm/yyyy') as fromDate, TO_CHAR(hm.TO_DATE,'dd/mm/yyyy') as toDate, "
				+" round(VALUE,2) as values, round(INCREASED_VALUE,2) as increasedValue, round(RATE_VALUE,2) as rateValue, round(RATE_INCREASED_VALUE,2) as rateIncreasedValue, round(RATE_WAR_RISK,2) as rateWarRisk, "
				+" round(PREMIUM_VALUE,2) as premiumValue, round(PREMIUM_INCREASED_VALUE,2) as premiumIncreasedValue,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005,2) as issuanceFee,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE+((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005 )),2)as totalIssuance, "
				+" round(PREMIUM_WAR_RISK,2) premiumWarRisk,round((PREMIUM_WAR_RISK*0.005),2) warIssuance,round(PREMIUM_WAR_RISK+(PREMIUM_WAR_RISK*0.005),2) totalWar, round(DEDUCTIBLES,2) deductibles, round(MDAD,2) as mdad, round(TOTAL,2) as total,TO_CHAR(vessel_sold_date,'dd/mm/yyyy') as vesselSolddate FROM INSURANCE_TYPE_HM hm "
				+" join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ?";
	
	public static final String GET_HM_APPROVED_LIST = "select hm_id as id,insurance_type as insuranceType,quarter as quarter,vessel_name as vesselName,purchase_invoice_no as purchaseInvNO, "
													+"	due_date as dueDate,invoice_no as invoiceNo, "
													+"	cal_amount as calcAmount,actual_amount as actualAmount,remarks as remarks from hm_approval_dtl where year::numeric = ?::numeric";
	
	public static final String SAVE_HM_APPROVAL_HEADER_DETAIL = "INSERT INTO hm_approval_hdr(for_year, from_date, to_date, created_by,created_dt) VALUES (?, ?, ?, ?,now()) returning hm_id";

	public static final String SAVE_HM_APPROVAL_IV_DETAIL = "INSERT INTO hm_approval_dtl(hm_id, vessel_name, insurance_type, quarter, invoice_no, due_date, cal_amount,actual_amount, remarks,purchase_invoice_no,year) "
			+ "                                                                        VALUES (?::int, ?::text, ?::text, ?::text, ?::text, to_date(?,'dd/mm/yyyy'), ?::numeric,?::numeric, ?::text,?::text,?::numeric)";

	public static final String SAVE_HM_APPROVAL_WAR_RISK_DETAIL = "INSERT INTO hm_approval_dtl(hm_id, vessel_name, insurance_type, quarter, invoice_no, due_date, cal_amount,actual_amount, remarks,purchase_invoice_no,year) VALUES (?, ?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?::numeric,?, ?,?,?::numeric)";

	public static final String SAVE_HM_APPROVAL_INSURANCE_ID = "INSERT INTO hm_approval_map(hm_id, insurance_master_id) VALUES (?::int, ?::int)";
	
	
//	public static String INSERT_PURCHASE_INVOICE_HDR= " insert into purchase_invoice_hdr "+ 
//			 " (invoice_no,invoice_dt,supplier,due_dt,currency,exchange_rate,description,tc_amount,bc_amount,partyinvoice_no,partyinvoice_dt,company_code,"
//			 + "main_account_code,sub_group_code,ref_no,status,created_by,created_dt)"
//			 + "values (?,now(),?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,now(),?"
//			 + " ,?,?,?,'T',?,now())";
//	
//	public static String INSERT_PURCHASE_INVOICE_DTL= "  INSERT INTO purchase_invoice_dtl("+ 
//			" purchase_inv_no, act_name, sht_details, currency, exchange_rate, "+ 
//            " tc_amount, bc_amount,  subgroup_code, "+ 
//            "             sl_no,sub_account_code,   company,  ref_no) values"
//            + "(?,?,?,?,?,?,?,?,?,?,?,?)"; 
	
	public static final String Update_HM_DETAIL=" update hm_approval_dtl set invoice_no= ?, due_date=to_date(?,'dd/mm/yyyy') ,cal_amount= ?,actual_amount= ? ,remarks=? where hm_id::numeric= ?::numeric " ;

	public static final String update_HM_APPROVAL_IV_DETAIL =  " update hm_approval_dtl set purchase_invoice_no= ? where hm_id::numeric=? ::numeric ";
	
	public static final String getVessellist=" select distinct simvesselname(vessel_code) vessel_code,for_year from insurance_master where nullif(simvesselname(vessel_code),'') is not null ";
	
	public static final String getVesselCode="  select distinct vessel_code from insurance_master inner join vessel_master using(vessel_code) where upper(vessel_name)= ?  ";

	public static final String getPremium="  select distinct b.vessel_code vessel_code,a.for_year for_year,c.premium_value hm_premium_value,c.premium_war_risk premium_war_risk "+
                                         " from insurance_master a inner join vessel_master b using(vessel_code) inner join insurance_type_hm c  using(insurance_master_id)  where a.for_year=? and upper(vessel_name)=? ";

	public static final String getHmAppAmt ="  select insurance_type,sum(actual_amount) amt,vessel_name,year from hm_approval_dtl inner join hm_approval_hdr using (hm_id)  where year::int  =?::int and upper(vessel_name)=? and upper(insurance_type)=?  group by insurance_type,vessel_name,year" ;


	public static String sAddPurchaseInvoice_HDR_draft_1= " insert into purchase_invoice_hdr_temp_ins "+ 
			 " (invoice_no,invoice_dt,supplier,due_dt,"
			 + "currency,exchange_rate,description,tc_amount,bc_amount,"
			 + "partyinvoice_no,partyinvoice_dt,company_code,"
			 + "main_account_code,sub_group_code,ref_no,status,created_by,created_dt,DRAFT_MODE)"
			 + "values "
			 + "(?,now(),?,to_date(?,'dd/mm/yyyy'),"
			 + "?,?,?,?,?,"
			 + "?,now(),?,"
			 + "?,?,?,'T',?,now(),?)";
	
	public static final String sAddPurchaseInvoice_HDR_draft = ""
			+ "INSERT INTO purchase_invoice_hdr_temp_ins "
			+ "(INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, "
			+ " CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,"
			+ "BC_AMOUNT,TC_AMOUNT,"
			+ "STATUS,COMPANY_CODE,DESCRIPTION,"
			+ "MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,DRAFT_MODE)  "
			+ " VALUES"
			+ "(?,now(),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),"
			+ "?,?,"
			+ "?,now(),?,to_date(?,'dd-mm-yy'),"
			+ "?,?,"
			+ "'T',?,?,"
			+ "?,?,?,?)";

	
	public static String sAddPurchaseInvoice_DTL_draft= "  INSERT INTO purchase_invoice_dtl_temp_ins("+ 
			" purchase_inv_no, act_name, sht_details, currency, exchange_rate, "+ 
            " tc_amount, bc_amount,  subgroup_code, "+ 
            "             sl_no,sub_account_code,   company,  ref_no) values"
            + "(?,?,?,?,?,?,?,?,?,?,?,?)"; 
}
