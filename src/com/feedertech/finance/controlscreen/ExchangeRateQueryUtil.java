package com.feedertech.finance.controlscreen;

public class ExchangeRateQueryUtil {

	public static String GET_CURRENCY_LIST = "select CURRENCY_CODE as currencyCode,CURRENCY_CODE as id,CURRENCY_CODE as text from CURRENCY_MASTER";

	public static final String GET_BOOK_CURRENCY_LIST = "select CURRENCY_CODE as currencyCode,CURRENCY_CODE as id,CURRENCY_NAME as text from CURRENCY_MASTER where BOOK_CURRENCY=? ORDER BY CURRENCY_NAME ASC";

	public static String GET_EXCHANGE_RATE_CODE = " SELECT distinct CASE WHEN (select max(ER_ID )from EXCHANGE_RATE_TABLE where ER_ID~*?) IS NULL  THEN '00001' "
			   + " ELSE  lpad(cast(cast((SUBSTRING((select max(ER_ID) from EXCHANGE_RATE_TABLE where ER_ID ~*?),3)) as int)+1  as text),5,'0') "
			  +   " END FROM EXCHANGE_RATE_TABLE ";

	public static String SAVE_EXCHANGE_RATE = "insert into EXCHANGE_RATE_TABLE(EX_DATE,CURRENCY,BOOK_CURRENCY,VALUE,ER_ID,CREATED_BY,CREATED_DT) values(to_date(?,'dd/mm/yyyy'),?,?,?,?,?,NOW())";

	public static String UPDATE_EXCHANGE_RATE_DATA = "UPDATE EXCHANGE_RATE_TABLE SET EX_DATE = to_date(?,'dd/mm/yyyy'),CURRENCY= ?,VALUE=?,MODIFIED_BY=?,MODIFIED_DT= now () where ER_ID=?";

	public static String GET_EXCHANGE_RATE_LIST = "SELECT TO_CHAR(EX_DATE,'dd/MM/yyyy') as exchangeRateDate,CURRENCY as currencyCode,VALUE as exchangeRateValue,ER_ID as exchangeRateCode FROM EXCHANGE_RATE_TABLE order by ER_ID desc";

	public static String sDeleteExchangeRate = "delete from EXCHANGE_RATE_TABLE where ER_ID = ?";

	public static String GET_EXCHANGE_RATE_WITH_SOURCE = "select CURRENCY as currencyCode,VALUE as exchangeRateValue,ER_ID as exchangeRateCode from EXCHANGE_RATE_TABLE where EX_DATE= to_date(?,'dd/mm/yyyy')";

	public static String GET_EXCHANGE_RATE_LIST_ON_EDIT = "SELECT TO_CHAR(EX_DATE,'dd/MM/yyyy') as exchangeRateDate,CURRENCY as currencyCode, COALESCE(VALUE,'') as exchangeRateValue,ER_ID as exchangeRateCode FROM EXCHANGE_RATE_TABLE where ER_ID=?";

	public static final String CHECK_CURRENCY_CODE = "select count(currency_code) from currency_master where currency_code = ?";

	public static final String CHECK_EXCHANGE_RATE = "select count(currency) as currCount from exchange_rate_table where ex_date = to_date(?,'dd/mm/yyyy') and currency = ?";

	public static final String Excel = "  select ex_date exchangeRateDate,currency currencyCode,book_currency bookcurrency, "
			+ " value exchangeRateValue,er_id erid,TO_CHAR(created_dt,'dd/MM/yyyy') createddt "
			+ " from  EXCHANGE_RATE_TABLE order by created_dt desc";
}
