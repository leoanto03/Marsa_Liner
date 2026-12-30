package com.feedertech.danaos;

public class DanaosMappingQueryUtil {

	public static String getIwsAcHead = "select ACCT_HEAD_CODE as id,ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER order by ACCT_HEAD_NAME asc";

	public static String getIwsAcHead1 = "select CODE as id,NAME as text from DANAOS_DEL_DEPARTMENTS where  name not in(select ACCT_HEAD_NAME from ACCOUNT_HEAD_MASTER) AND NAME NOT IN(SELECT DANAOS_ACC_HEAD_NAME FROM DANAOS_IWS_ACC_HEAD_MAP)order by NAME asc";

	public static String getIwsAcHead2 = "select ACCT_HEAD_CODE as id,VENDOR_NAME as text from VENDOR_MASTER   order by VENDOR_NAME asc";

	public static String getIwsAcHead3 = "select SUPPLIER as id,NAME as text from DANAOS_SUPPLIER_DETAILX2 where NAME IS NOT NULL and SUPPLIER IS NOT NULL and NAME not in (select DANAOS_SUPPLIER_NAME from DANAOS_IWS_SUPPLIER_MAP)";

	public static String insertIWSDanaosAccountHead = "INSERT INTO DANAOS_IWS_ACC_HEAD_MAP(IWS_ACC_HEAD_CODE, IWS_ACC_HEAD_NAME, DANAOS_ACC_HEAD_NAME) VALUES(?, ?, ?)";

	public static String insertIWSDanaosSupplier = "INSERT INTO DANAOS_IWS_SUPPLIER_MAP(IWS_SUPPLIER_CODE, IWS_SUPPLIER_NAME, DANAOS_SUPPLIER_NAME) VALUES(?,?,?)";

	public static String getIwsDanaosAccHeadList = "select IWS_ACC_HEAD_CODE iwsAccountHead,IWS_ACC_HEAD_NAME iwsAccountHeadName,DANAOS_ACC_HEAD_NAME danaosAccountHeadName from DANAOS_IWS_ACC_HEAD_MAP order by IWS_ACC_HEAD_NAME asc";

	public static String getIwsDanaosSupplier = "select * from (select IWS_SUPPLIER_CODE iwsSupplier,IWS_SUPPLIER_NAME iwsSupplierName,DANAOS_SUPPLIER_NAME danaosSupplierName from DANAOS_IWS_SUPPLIER_MAP order by IWS_SUPPLIER_NAME asc) aa";
	// select * from DISBURSEMENT_ACCT_EXP_DESC;
	public static String ExpType = "select EXP_CODE as id,EXP_TYPE_NAME as text from DISBURSEMENT_ACCT_EXP_TYPE";
}
