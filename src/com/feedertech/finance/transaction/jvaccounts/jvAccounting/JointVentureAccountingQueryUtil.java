package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

public class JointVentureAccountingQueryUtil {

	public static String GET_JV_ACCOUNT_LIST = "select jv.JV_ACCT_CODE as jVAccountCode,to_char(jv.JV_ACCT_DATE,'DD-MM-YYYY') as jVAccountDate,"
			+ " vm.VESSEL_NAME as vesselName,jv.VOYAGE_ID as voyageCode,v.VENDOR_NAME as vendorName "
			+ " FROM jv_accounting_hdr jv,vendor_master v,vessel_master vm where "
			+ " vm.VESSEL_CODE = jv.VESSEL_CODE and jv.PARTNER_ID = v.VENDOR_CODE order by jv.JV_ACCT_CODE desc limit 21";

	public static String GET_VOAYGE_LIST = "select VOYAGE_ID as VoyageCode,VOYAGE_ID as id,VOYAGE_ID as text from voyage where vessel_id=? limit 20 ";

	public static String GET_VESSEL_LIST = " select distinct(jv_vessel_code) as VesselCode,vessel_name as VesselName,jv_vessel_code as id,vessel_name as text from jv_agreement_vessel, vessel_master where vessel_code=jv_vessel_code ";

	public static String GET_PARTNER_LIST = " select distinct(jv_mlo_code) as PartnerCode,jv_mlo_short_name as PartnerName,jv_mlo_code as id,jv_mlo_short_name as text,vendor_name from jv_agreement_share,"
			+ "  jv_agreement_vessel, vendor_master where JV_HDR_CODE=JV_AGREEMENT_CODE AND " + "  jv_mlo_code=vendor_code and JV_VESSEL_CODE=?";

	public static String GET_JVAGREEMENT_LIST = " select JV_ACCT_ID as AgreementNo ,JV_ACCT_ID as id,JV_ACCT_ID as text  from jv_acct_hdr JVAGR "
			+ "LEFT JOIN JV_AGREEMENT_VESSEL JVVES ON JVVES.JV_HDR_CODE = JVAGR.JV_ACCT_ID "
			+ "LEFT JOIN JV_AGREEMENT_SHARE JVSHR ON JVSHR.JV_AGREEMENT_CODE = JVAGR.JV_ACCT_ID "
			+ "where JVVES.JV_VESSEL_CODE =? and JVSHR.JV_MLO_CODE=?";

	public static String GET_CURRENCY_LIST = " select CURRENCY_CODE as CurrencyCode,CURRENCY_NAME as CurrencyName from currency_master ";

	public static String GET_VESSEL_OPERATOR_LIST = " select VENDOR_CODE as VesselOperatorCode,VENDOR_NAME as VesselOperatorName from vendor_master where vendor_type like '%JP%' ";

	public static String GET_JV_AGREEMENT_DETAIL = "select TYPE_ID as JvType,COMMENCE_DATE as CommencementDate,COMPLETION_DATE as CompletionDate ,JV_SHARE as sharingPercentage"
			+ " from jv_acct_hdr,jv_agreement_share where JV_ACCT_ID=JV_AGREEMENT_CODE and JV_AGREEMENT_CODE=?";

	public static String GET_PORT_LIST = " select FROM_PORT_ID as PortCode from voyage_port where voyage_id=? ";

	public static String GET_SLOT_LIST = " select mlo_code as SlotCode ,mlo_name as SlotName from mlo_master where SLOT_TYPE='Y' ";

	public static String GET_POOLED_QUOTE_LIST = "select pooling_matrix_id as PoolQuoteCode from pooling_matrix_hdr where sector_code=? AND POL=? "
			+ "AND POD=? AND SLOT_CODE=? AND FROM_DATE <= TO_DATE(?,'DD/MM/YYYY')	" + "AND TO_DATE >= TO_DATE(?,'DD/MM/YYYY')";

	public static String GET_SECTOR_CODE = "select SECTOR_ID as SectorCode from voyage where voyage_id= ?";

	public static String GET_POOLED_RATE_LIST = " SELECT M20,M40,D20,D40,IMCO as Imco FROM POOLING_MATRIX_DTL WHERE POOLING_ID=? "
			+ " AND MLO_CODE=(select b.MLO from loading a,bill_of_lading_hdr b,mlo_master m "
			+ " where a.LOADING_ID=b.LOADING_NO and m.MLO_CODE=a.MLO and voyage_id=  ? and a.pol=? and a.pod=? "
			+ " and a.SLOT_CODE=? and a.VOYAGE_ID=b.VOYAGE and b.MLO=a.MLO and b.SHIPPER=a.SHIPPER_ID)";

	public static String GET_JVACCOUNTING_NO_HDR = " SELECT CASE WHEN MAX(JV_ACCT_CODE) IS NULL THEN 'JA00001'   ELSE rpad (max(JV_ACCT_CODE),2,'JA') || lpad(cast(cast((SUBSTRING(MAX(JV_ACCT_CODE),5)) as int)+1 as text),5,'0')  END AS JV_NO FROM JV_ACCOUNTING_HDR";

	public static String SAVE_JV_ACCOUNTING_HDR = "	INSERT INTO JV_ACCOUNTING_HDR(JV_ACCT_CODE,VESSEL_CODE,PARTNER_ID,VOYAGE_ID,JV_ACCT_DATE,"
			+ " COMMENCE_DATE,COMPLETION_DATE,AGREEMENT_NO,JV_SHARE,JV_TYPE,OPERATING_REVENUE,OPERATING_COST, "
			+ " JV_ACCT_AMT,CREATED_BY,CREATED_DATE,CURRENCY,COMPANY_CODE,PARTNER_NAME,VSL_OPERATOR)values(?,?,?,?,TO_DATE(?,'dd-mm-yyyy'), "
			+ "  TO_DATE(?,'dd-mm-yyyy'),TO_DATE(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,current_timestamp,?,?,?,?)";

	public static String SAVE_JV_ACCOUNTING_DTL = " INSERT INTO JV_ACCOUNTING_DTL values(?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String GET_JVACCOUNTING_NO_DTL = " SELECT CASE WHEN MAX(JV_DTL_ID) IS NULL THEN 'JD000001' ELSE rpad(max(JV_DTL_ID),2,'JD')||lpad(cast(cast((SUBSTRING(MAX(JV_DTL_ID),5))as int)+1 as text),6,'0') END AS JV_ACC_DTL_NO FROM jv_accounting_dtl";

	public static String SAVE_JV_OPERATING_COST = "INSERT into JV_ACCOUNTING_OPERATING values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String GET_JV_ACCT_HDR_DTL = "Select JV_ACCT_CODE as jVAccountCode,JV_ACCT_DATE as jvAccountDate,VESSEL_CODE as vesselCode,"
			+ " VOYAGE_ID as voyageCode,AGREEMENT_NO as agreementNo,COMMENCE_DATE as commencementDate,COMPLETION_DATE as completionDate, "
			+ " JV_SHARE as sharingPercentage,JV_TYPE as jvType,PARTNER_NAME as partnerCode ,vendor_master.VENDOR_NAME as vesselOperatorCode,CURRENCY_MASTER.CURRENCY_NAME as currencyCode,OPERATING_REVENUE as revenueTotal,OPERATING_COST as operatingCostTotal,JV_ACCT_AMT as finalAmount "
			+ " from JV_ACCOUNTING_HDR " + " LEFT JOIN CURRENCY_MASTER ON JV_ACCOUNTING_HDR.CURRENCY = CURRENCY_MASTER.CURRENCY_CODE "
			+ " LEFT JOIN vendor_master ON (JV_ACCOUNTING_HDR.VSL_OPERATOR =vendor_master.VENDOR_CODE AND vendor_master.vendor_type  like '%JP%') "
			+ "  where JV_ACCT_CODE = ? ";

	public static String GET_JV_ACCT_DTL_LIST = "select POL as pol,POD as POD,mlo_master.mlo_name as slotCode,POOLING_QUOTE_ID as poolQuoteCode,D20 as d20,"
			+ " D40 as d40,M20 as m20,M40 as m40,TOTAL_20 as unit20,TOTAL_40 as unit40,TOTAL_TEUS as total,REVENUE_AMT as amount "
			+ " from JV_ACCOUNTING_DTL "
			+ " LEFT JOIN mlo_master on (mlo_master.mlo_code = JV_ACCOUNTING_DTL.SLOT_CODE and mlo_master.SLOT_TYPE='Y') " + " where JV_HDR_ID=?";

	public static String GET_JV_OPERATING_COST = " select PORT_COST as portCost,AGENCY_COST as agencyCost,CHARTERS_COST as charterLiability, SUN_EXP_COST as sundryExpenses,"
			+ " OTHER_COST as otherCost, BUN_FO_QTY as bunkerFuelOilQty, BUN_FO_RATE as bunkerFuelOilRate,BUN_FO_AMT as bunkerFuelOilAmt, "
			+ " BUN_GO_QTY as bunkerGasOilQty,BUN_GO_RATE as bunkerGasOilRate,BUN_GO_AMT as bunkerGasOilAmount,CHARTER_HIRE_DUR as charterHireCostTime, "
			+ " CHARTER_HIRE_RATE as charterHireCostRate,CHARTER_HIRE_AMT as charterHireCostAmount,OFF_HIRE_DUR as offHireCostTime,OFF_HIRE_RATE as offHireCostRate, "
			+ " OFF_HIRE_AMT as offHireCostAmount,BUN_FO_CON_QTY as bunkerFOConsumptionQty,BUN_FO_CON_RATE as bunkerFOConsumptionRate, BUN_FO_CON_AMT as bunkerFOConsumptionAmount, "
			+ " BUN_GO_CON_QTY as bunkerGOConsumptionQty,BUN_GO_CON_RATE as bunkerGOConsumptionRate, BUN_GO_CON_AMT as bunkerGOConsumptionAmount "
			+ " from JV_ACCOUNTING_OPERATING where JV_HDR_CODE =?";

	public static String DELETE_OPERATING_COST = " DELETE from JV_ACCOUNTING_OPERATING WHERE JV_HDR_CODE=? ";

	public static String DELETE_JV_ACCT_DTL = " DELETE from JV_ACCOUNTING_DTL WHERE JV_HDR_ID =? ";

	public static String DELETE_JV_ACCT_HDR = "DELETE from JV_ACCOUNTING_HDR WHERE JV_ACCT_CODE=?";

	public static String GET_JV_ACCT_HDR_DTL_EDIT = "Select JV_ACCT_CODE as jVAccountCode,JV_ACCT_DATE as jvAccountDate,VESSEL_CODE as vesselCode, "
			+ " VOYAGE_ID as voyageCode,AGREEMENT_NO as agreementNo,COMMENCE_DATE as commencementDate,COMPLETION_DATE as completionDate, "
			+ " JV_SHARE as sharingPercentage,JV_TYPE as jvType,partner_id as partnerCode ,VSL_OPERATOR as vesselOperatorCode,CURRENCY as currencyCode, "
			+ " OPERATING_REVENUE as revenueTotal,OPERATING_COST as operatingCostTotal,JV_ACCT_AMT as finalAmount " + " from JV_ACCOUNTING_HDR "
			+ " where JV_ACCT_CODE = ? ";

	public static String GET_JV_ACCT_DTL_LIST_EDIT = "select POL as pol,POD as POD,slot_code as slotCode,POOLING_QUOTE_ID as poolQuoteCode,D20 as d20, "
			+ " D40 as d40,M20 as m20,M40 as m40,TOTAL_20 as unit20,TOTAL_40 as unit40,TOTAL_TEUS as total,REVENUE_AMT as amount "
			+ " from JV_ACCOUNTING_DTL " + " where JV_HDR_ID=? ";

	public static String UPDATE_JV_ACCOUNTING_HDR = "  UPDATE JV_ACCOUNTING_HDR SET VESSEL_CODE =?,PARTNER_ID =?,VOYAGE_ID=?,JV_ACCT_DATE=?,COMMENCE_DATE=?,COMPLETION_DATE=?,AGREEMENT_NO=?, "
			+ " JV_SHARE=?,JV_TYPE=?,OPERATING_REVENUE=?,OPERATING_COST=?,JV_ACCT_AMT=?,CREATED_BY=?,CURRENCY=?,COMPANY_CODE=?,PARTNER_NAME=?,VSL_OPERATOR=? "
			+ " WHERE JV_ACCT_CODE =?";

}
