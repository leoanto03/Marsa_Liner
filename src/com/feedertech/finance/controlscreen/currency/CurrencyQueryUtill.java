package com.feedertech.finance.controlscreen.currency;

public class CurrencyQueryUtill {

	public static final String Excel = "SELECT CURRENCY_CODE as currencyCode, CURRENCY_NAME as currencyName, CURRENCY_DEFAULT as currencyDefault, CURRENCY_FRACTION as currencyFraction,currency_conver_from as fromc, currency_conver_to as toc, currency_status as isActive, book_currency as bookCurrency from CURRENCY_MASTER";

	public static String sGetCurrencyValue = "SELECT CURRENCY_CODE as currencyCode, CURRENCY_NAME as currencyName, CURRENCY_DEFAULT as currencyDefault, CURRENCY_FRACTION as currencyFraction,currency_conver_from as fromc, currency_conver_to as toc, currency_status as isActive, book_currency as bookCurrency from CURRENCY_MASTER where CURRENCY_CODE = ?";

	public static String sGetCurrencyValues = "SELECT CURRENCY_CODE as currencyCode, CURRENCY_NAME as currencyName, CURRENCY_DEFAULT as currencyDefault, CURRENCY_FRACTION as currencyFraction,currency_conver_from as fromc, currency_conver_to as toc, currency_status as isActive, book_currency as bookCurrency from CURRENCY_MASTER";

	public static String sAddCurrency = "insert into CURRENCY_MASTER (CURRENCY_CODE, CURRENCY_NAME , CURRENCY_CONVER_FROM, CURRENCY_CONVER_TO, CURRENCY_DEFAULT, CURRENCY_FRACTION, CURRENCY_STATUS, BOOK_CURRENCY, CREATED_BY, CREATED_DT) values (?,?,?,?,?,?,?,?,?, current_date )";

	public static String sDeleteCurrencyDetail = "delete from CURRENCY_MASTER where CURRENCY_CODE = ?";

	public static String sUpdatecurrency = "update currency_master set CURRENCY_NAME =? ,CURRENCY_DEFAULT =?,CURRENCY_FRACTION =?, currency_conver_from = ?, currency_conver_to = ?, CURRENCY_STATUS = ?,  BOOK_CURRENCY = ? where CURRENCY_CODE = ?";
	public static String currencyExists = "SELECT count(*) FROM currency_master WHERE  CURRENCY_NAME=?";
	public static String currencyCodeExists = "SELECT count(*) FROM currency_master WHERE  CURRENCY_CODE=?";
	public static String currencyExistsOnEDit = "SELECT count(*) FROM currency_master WHERE CURRENCY_CODE<>? and CURRENCY_NAME=?";

}
