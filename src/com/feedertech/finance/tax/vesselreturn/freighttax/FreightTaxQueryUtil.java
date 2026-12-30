package com.feedertech.finance.tax.vesselreturn.freighttax;

public class FreightTaxQueryUtil {
	final static String GET_VESSEL = "select vessel_code as id,vessel_name as text,gt_nt as grt,net_reg_ton as nrt from vessel_master order by vessel_name";
	final static String GET_VOYAGE = "select voyage_id as id,voyage_id as text from voyage where vessel_id = ? order by voyage_id";
	final static String GET_PORT_LIST = "select  vp.PORT_SEQUENCE||'-'||vp.from_port_id as id,pm.PORT_DESC,  vp.PORT_SEQUENCE||'-'||vp.from_port_id  as text, vp.PORT_SEQUENCE as portSequence from voyage_port vp,port_master pm " + " where voyage_id= ? and pm.PORT_CODE = vp.FROM_PORT_ID  order by port_sequence";
	final static String GET_VESSEL_ARR_DEP_DATE = "select to_char(a.VESSEL_ARRIVED_HARBOUR,'DD/MM/YYYY') as arrivalDate," + "to_char(b.bosp_dt,'DD/MM/YYYY') as departureDate  from vessel_arrival_hdr a,VESSEL_DEPARTURE_HDR b " + " where a.VOYAGE_ID=b.VOYAGE_NO and a.TO_PORT=b.PORT_ID and a.PORT_SEQUENCE=b.PORT_SEQUENCE " + " and a.VOYAGE_ID=? and a.TO_PORT=? and a.PORT_SEQUENCE=?";
	final static String GET_CURRENCY = "select CURRENCY_CODE as id,CURRENCY_CODE as text,currency_default as exchangeRate from currency_master order by CURRENCY_CODE asc";

	final static String GET_EXCHANGE_REATE = "select currency_default,CURRENCY_CONVER_FROM," + "CURRENCY_CONVER_TO from currency_master " + "where currency_code=?";

	final static String GENERATE_FREIGHT_TAX_ID = "SELECT CASE WHEN MAX(FREIGHT_TAX_NO) IS NULL THEN 'VT00001' ELSE rpad(max(FREIGHT_TAX_NO),2,'VT')|| lpad(cast(cast((substring(MAX(FREIGHT_TAX_NO),5)) as int)+1 as text),5,'0') END FROM FREIGHT_TAX";

	final static String SAVE_FREIGHT_TAX = "INSERT INTO FREIGHT_TAX (FREIGHT_TAX_NO,TAX_DATE,VESSEL_ID,VOYAGE_ID," + "PORT,PORT_SEQUENCE,CURRENCY,EX_RATE,FREIGHT_PREPAID,FREIGHT_COLLECT_EXPORT," + "FREIGHT_COLLECT_IMPORT,THC_AMT,HAULAGE_AMT,BUNKER_COLLECTION,INCOME_PERCENT,TAX_PAYABLE," + "SURCHARGE,EDU_CESS,GROSS_AMT_LOCAL,GROSS_AMT_USD,ADVANCE_TAX_PAID_AMT,NET_TAX_AMT_LOCAL," + "NET_TAX_AMT_USD,CREATED_BY,CREATED_DT)	VALUES(?,to_date(to_char(current_timestamp,'DD/MM/YYYY'),'DD/MM/YYYY'),?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,current_timestamp) ";
	final static String EDIT_FREIGHT_TAX = "SELECT F.FREIGHT_TAX_NO freightTaxCode,F.VESSEL_ID vesselCode,F.VOYAGE_ID voyageNo,F.PORT_SEQUENCE||'-'||F.PORT portName,F.PORT portCode,F.PORT_SEQUENCE portSequence,F.CURRENCY currencyCode,F.EX_RATE exchangeRate,F.FREIGHT_PREPAID prepaidAmtLocal," + "F.FREIGHT_COLLECT_EXPORT payableAtDestAmtLocal, F.FREIGHT_COLLECT_IMPORT collectedOnImportAmtLocal,F.THC_AMT thcAmtLocal,F.HAULAGE_AMT haulageAmtLocal,F.BUNKER_COLLECTION bunkerAdjustAmtLocal,"
			+ "F.INCOME_PERCENT incomePercOfGrosRate,F.TAX_PAYABLE taxPayablePercRate,F.SURCHARGE surchargePercRate,F.EDU_CESS educationalCessPercRate,F.GROSS_AMT_LOCAL grossTaxAmtLocal," + "F.GROSS_AMT_USD grossTaxAmtUsd,F.ADVANCE_TAX_PAID_AMT advanceTaxPaidAmtLocal, F.NET_TAX_AMT_LOCAL netTaxPayableAmtLocal,F.NET_TAX_AMT_USD netTaxPayableAmtUsd,to_char(a.VESSEL_ARRIVED_HARBOUR,'DD/MM/YYYY') AS arrivalDate," + "to_char(b.bosp_dt,'DD/MM/YYYY') AS departureDate FROM FREIGHT_TAX F,vessel_arrival_hdr a,VESSEL_DEPARTURE_HDR b " + " where a.VOYAGE_ID=b.VOYAGE_NO and a.TO_PORT=b.PORT_ID and a.PORT_SEQUENCE=b.PORT_SEQUENCE AND "
			+ " a.VOYAGE_ID=F.VOYAGE_ID and a.TO_PORT=F.PORT and TRIM(A.PORT_SEQUENCE)=TRIM(F.PORT_SEQUENCE) " + " and F.FREIGHT_TAX_NO = ?";
	final static String GET_FREIGHT_TAX_LIST = "SELECT FREIGHT_TAX_NO freightTaxCode,VESSEL_ID vesselCode,VOYAGE_ID voyageNo,PORT portCode,	NET_TAX_AMT_LOCAL netTaxPayableAmtLocal,NET_TAX_AMT_USD netTaxPayableAmtUsd FROM FREIGHT_TAX  order by FREIGHT_TAX_NO desc ";

	final static String DELETE_FREIGHT_TAX = "delete from freight_tax where FREIGHT_TAX_NO=?";

	final static String UPDATE_FREIGHT_TAX = "update freight_tax set VESSEL_ID=?,VOYAGE_ID=?,PORT=?,PORT_SEQUENCE=?," + "CURRENCY=?,EX_RATE=?,FREIGHT_PREPAID=?,FREIGHT_COLLECT_EXPORT=?,FREIGHT_COLLECT_IMPORT=?,THC_AMT=?," + "HAULAGE_AMT=?,BUNKER_COLLECTION=?,INCOME_PERCENT=?,TAX_PAYABLE=?,SURCHARGE=?,EDU_CESS=?,GROSS_AMT_LOCAL=?," + "GROSS_AMT_USD=?,ADVANCE_TAX_PAID_AMT=?,NET_TAX_AMT_LOCAL=?,NET_TAX_AMT_USD=?,MODIFIED_BY=?," + "MODIFIED_DT=current_timestamp where FREIGHT_TAX_NO=?";

	final static String viewquery = "select a.TDS_NO,d.VENDOR_NAME,b.TDS_NATURE as naturename," + "a.TDS_VENDOR_TYPE,TO_CHAR(a.TDS_DATE,'DD/MM/YYYY') as tdsdate,a.TDS_CURRENCY," + "a.TDS_EX_RATE,a.TDS_PURCHASE_AMT_LOCAL,a.TDS_CREDIT_AMT_LOCAL,a.TDS_TAX_RATE," + "a.TDS_SURCHARGE,a.TDS_EDU_CESS,a.TDS_NETAMT_LOCAL,a.TDS_NETAMT_USD,a.TDS_DEBIT_HEAD,a.TDS_CREDIT_HEAD " + "from tds_tax a,TDS_NATURE_MASTER b,vendor_master d where a.TDS_NATURE=b.TDS_NAT_ID " + "and a.TDS_VENDOR=d.VENDOR_CODE and a.TDS_NO=?";

	final static String searchquery = "select a.TDS_NO,b.VENDOR_NAME,a.TDS_NETAMT_LOCAL,a.TDS_NETAMT_USD " + "from tds_tax a,vendor_master b where a.TDS_VENDOR=b.VENDOR_CODE ";

	final static String naturequery = "select a.TDS_NATURE,b.TDS_NATURE as naturename FROM TDS_VENDOR_NATURE a," + "tds_nature_master b where a.TDS_NATURE=b.TDS_NAT_ID ";

	final static String GET_ACCT_HEAD = "select a.ACCT_HEAD_CODE as id,a.ACCT_HEAD_NAME as text ,a.SUBGROUP_ACCT_CODE from account_head_master a,SUB_GROUP_ACCT_MASTER b where a.SUBGROUP_ACCT_CODE=b.SUB_GROUP_ACCT_CODE and b.TYPE='G' order by a.ACCT_HEAD_NAME asc";

	final static String accheadSearchquery = "select a.ACCT_HEAD_CODE as id,a.ACCT_HEAD_NAME,a.SUBGROUP_ACCT_CODE from account_head_master a," + "SUB_GROUP_ACCT_MASTER b where a.SUBGROUP_ACCT_CODE=b.SUB_GROUP_ACCT_CODE and b.TYPE='G' ";

	final static String acccodequeryforvendor = "SELECT ACCT_HEAD_CODE FROM VENDOR_MASTER WHERE VENDOR_CODE = ?";

	final static String acheadquery = "select ACCT_HEAD_NAME,SUBGROUP_ACCT_CODE from account_head_master where ACCT_HEAD_CODE=?";

}
