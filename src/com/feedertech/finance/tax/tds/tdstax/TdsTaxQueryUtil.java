package com.feedertech.finance.tax.tds.tdstax;

public class TdsTaxQueryUtil {

	final static String GET_VENDOR = "select distinct TDS_VENDOR as id,VENDOR_NAME as text from vendor_master,TDS_VENDOR_NATURE " + "where VENDOR_CODE=TDS_VENDOR order by vendor_name";

	final static String GET_TDS_NATURE = "select distinct a.TDS_NATURE as id,b.TDS_NATURE as text from TDS_VENDOR_NATURE a," + "TDS_NATURE_MASTER b where a.TDS_VENDOR=? AND a.TDS_NATURE=b.TDS_NAT_ID order by b.TDS_NATURE";

	final static String GET_TDS_NATURE_VAL = "select a.TDS_TAX_CMPY,a.TDS_TAX_INDIV,a.TDS_SUR_CMPY," + "a.TDS_SUR_INDIV,a.TDS_EC_CMPY,TDS_EC_INDIV,b.TDS_VENDOR_TYPE FROM TDS_NATURE_MASTER a," + "TDS_VENDOR_NATURE b where b.TDS_NATURE=a.TDS_NAT_ID and b.TDS_VENDOR=? and b.TDS_NATURE=?";

	final static String GET_CURRENCY = "select CURRENCY_CODE as id,CURRENCY_CODE as text,currency_default as exchangeRate from currency_master order by CURRENCY_CODE asc";

	final static String GET_EXCHANGE_REATE = "select currency_default,CURRENCY_CONVER_FROM," + "CURRENCY_CONVER_TO from currency_master " + "where currency_code=?";

	final static String GENERATE_TDSTAX_ID = "SELECT CASE WHEN MAX(TDS_NO) IS NULL THEN 'TD00001' ELSE rpad(max('TD'),2,'TD')|| lpad(cast(cast((SUBSTRING(max(TDS_NO),5)) as int)+1 as text),5,'0') END FROM tds_tax";

	final static String SAVE_TDSTAX = "insert into tds_tax (TDS_NO,TDS_VENDOR,TDS_NATURE,TDS_VENDOR_TYPE,TDS_DATE," + "TDS_CURRENCY,TDS_EX_RATE,TDS_TAX_RATE,TDS_SURCHARGE,TDS_EDU_CESS,TDS_NETAMT_LOCAL," + "TDS_NETAMT_USD,TDS_PURCHASE_AMT_LOCAL,TDS_CREDIT_AMT_LOCAL,TDS_CREATED_BY,TDS_CREATED_DT," + "TDS_DEBIT_HEAD,TDS_CREDIT_HEAD,TDS_COMPANY) " + "values (?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,current_timestamp,?,?,?)";

	final static String GET_TDSTAX_LIST = "select a.TDS_NO as tdsTaxCode,b.VENDOR_NAME as vednorName,a.TDS_NETAMT_LOCAL as tdsNetAmtLocal,a.TDS_NETAMT_USD as tdsNetAmtUsd " + " from tds_tax a,vendor_master b where a.TDS_VENDOR=b.VENDOR_CODE order by a.TDS_NO desc";

	final static String showupdatequery = "select a.TDS_NO,a.TDS_VENDOR,a.TDS_NATURE," + "a.TDS_VENDOR_TYPE,TO_CHAR(a.TDS_DATE,'DD/MM/YYYY') as tdsdate,a.TDS_CURRENCY," + "a.TDS_EX_RATE,a.TDS_PURCHASE_AMT_LOCAL,a.TDS_CREDIT_AMT_LOCAL,a.TDS_TAX_RATE," + "a.TDS_SURCHARGE,a.TDS_EDU_CESS,a.TDS_NETAMT_LOCAL,a.TDS_NETAMT_USD," + "c.CURRENCY_CONVER_FROM,c.CURRENCY_CONVER_TO,a.TDS_DEBIT_HEAD,a.TDS_CREDIT_HEAD " + "from tds_tax a,TDS_NATURE_MASTER b,currency_master c " + "where a.TDS_NATURE=b.TDS_NAT_ID and a.TDS_CURRENCY=c.CURRENCY_CODE and a.TDS_NO=?";

	final static String UPDATE_TDSTAX = "update tds_tax set TDS_VENDOR=?,TDS_NATURE=?,TDS_VENDOR_TYPE=?,TDS_DATE=to_date(?,'dd/mm/yyyy')," + "TDS_CURRENCY=?,TDS_EX_RATE=?,TDS_TAX_RATE=?,TDS_SURCHARGE=?,TDS_EDU_CESS=?," + "TDS_NETAMT_LOCAL=?,TDS_NETAMT_USD=?,TDS_PURCHASE_AMT_LOCAL=?," + "TDS_CREDIT_AMT_LOCAL=?,TDS_MODIFIED_BY=?,TDS_MODIFIED_DT=current_timestamp,TDS_DEBIT_HEAD=?,TDS_CREDIT_HEAD=? where TDS_NO=?";

	final static String viewquery = "select a.TDS_NO,d.VENDOR_NAME,b.TDS_NATURE as naturename," + "a.TDS_VENDOR_TYPE,TO_CHAR(a.TDS_DATE,'DD/MM/YYYY') as tdsdate,a.TDS_CURRENCY," + "a.TDS_EX_RATE,a.TDS_PURCHASE_AMT_LOCAL,a.TDS_CREDIT_AMT_LOCAL,a.TDS_TAX_RATE," + "a.TDS_SURCHARGE,a.TDS_EDU_CESS,a.TDS_NETAMT_LOCAL,a.TDS_NETAMT_USD,a.TDS_DEBIT_HEAD,a.TDS_CREDIT_HEAD " + "from tds_tax a,TDS_NATURE_MASTER b,vendor_master d where a.TDS_NATURE=b.TDS_NAT_ID " + "and a.TDS_VENDOR=d.VENDOR_CODE and a.TDS_NO=?";

	final static String searchquery = "select a.TDS_NO,b.VENDOR_NAME,a.TDS_NETAMT_LOCAL,a.TDS_NETAMT_USD " + "from tds_tax a,vendor_master b where a.TDS_VENDOR=b.VENDOR_CODE ";

	final static String naturequery = "select a.TDS_NATURE,b.TDS_NATURE as naturename FROM TDS_VENDOR_NATURE a," + "tds_nature_master b where a.TDS_NATURE=b.TDS_NAT_ID ";

	final static String GET_ACCT_HEAD = "select a.ACCT_HEAD_CODE as id,a.ACCT_HEAD_CODE || ' - ' || a.ACCT_HEAD_NAME as text ,a.SUBGROUP_ACCT_CODE from account_head_master a,SUB_GROUP_ACCT_MASTER b where a.SUBGROUP_ACCT_CODE=b.SUB_GROUP_ACCT_CODE and b.TYPE='G' order by a.ACCT_HEAD_NAME asc";

	final static String accheadSearchquery = "select a.ACCT_HEAD_CODE as id,a.ACCT_HEAD_NAME,a.SUBGROUP_ACCT_CODE from account_head_master a," + "SUB_GROUP_ACCT_MASTER b where a.SUBGROUP_ACCT_CODE=b.SUB_GROUP_ACCT_CODE and b.TYPE='G' ";

	final static String acccodequeryforvendor = "SELECT ACCT_HEAD_CODE FROM VENDOR_MASTER WHERE VENDOR_CODE = ?";

	final static String acheadquery = "select ACCT_HEAD_NAME,SUBGROUP_ACCT_CODE from account_head_master where ACCT_HEAD_CODE=?";

}
