package com.feedertech.danaos.danaostosimamigration;

public class DanaosToSimaMigrationQueryUtil {

	/*
	 * (select distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as
	 * DOCUMENT_DATE,req.DOCUMENT_DATE as DOCUMENT_DATE1," +
	 * "req.DOCUMENT_CODE as documentNo,req.ORDER_CODE as orderCode,req.ORDER_CODE as lpoCode,req.VESSEL_CODE,ves.VESSEL_NAME as vesselName,"
	 * +
	 * "dep.NAME as department,req.DEPARTMENT as department_code,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as lpoDate1,req.ORDER_DATE as orderDate,"
	 * +
	 * "req.ORDER_PORT as orderPort,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') as ORDER_DUE_DT,req.ORDER_DUE_DATE ,req.requisition_code,"
	 * +
	 * "req.SHIPS_REQUISITION_NO,req.ORDER_AGENT,req.ORDER_SUPPLIER as supplierCode,sup.NAME as supplier,sup.SHORT_NAME as SUPPLIER_SHORT_NAME,"
	 * +
	 * "req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as EST_DATE,"
	 * +
	 * " si.ORDER_RATE as exchangeRate,req.REFERENCE,req.LINE_TYPE,req.CURRENCY as currency,TO_CHAR(req.DOCUMENT_DATE ,'DD-MM-YYYY') as lpoDate  from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.ORDER_CODE=req.ORDER_CODE "
	 * +
	 * "inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
	 * + " inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
	 * +
	 * " inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
	 * +
	 * " where req.order_code in(select order_code from DANAOS_REQUISITIONS where DOCUMENT_DATE>=to_Date('01/01/2016','DD/MM/YYYY') "
	 * + " and (order_Code is not null or order_code!='#')  and line_type='I') "
	 * + " and req.DOCUMENT_DATE<to_Date('01/01/2016','DD/MM/YYYY') " +
	 * " and (req.line_type='O' or req.line_type='SO') " +
	 * " and req.order_code not in(select substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10 "
	 * + " ELSE LENGTH(description) END) from LPO_HDR where is_danaos='YES')) +
	 * " union "
	 */

	public static String sGetDanaosToSimaMigrationLPOList = "select *  from (  "
			+ " (select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.DOCUMENT_DATE as DOCUMENT_DATE1,"
			+ " req.DOCUMENT_CODE as documentNo,req.ORDER_CODE as orderCode,req.ORDER_CODE as lpoCode,req.VESSEL_CODE,ves.VESSEL_NAME as vesselName, "
			+ " dep.NAME as department,req.DEPARTMENT as department_code,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as lpoDate1,req.ORDER_DATE as orderDate,"
			+ " req.ORDER_PORT as orderPort,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') as ORDER_DUE_DT,req.ORDER_DUE_DATE ,req.requisition_code,"
			+ " req.SHIPS_REQUISITION_NO,req.ORDER_AGENT,req.ORDER_SUPPLIER as supplierCode,sup.NAME as supplier,sup.SHORT_NAME as SUPPLIER_SHORT_NAME,"
			+ "req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as EST_DATE,"
			+ "si.ORDER_RATE as exchangeRate,req.REFERENCE,req.LINE_TYPE,req.CURRENCY as currency,TO_CHAR(req.DOCUMENT_DATE ,'DD-MM-YYYY') as lpoDate  from DANAOS_SUPPLY_ITEMS si inner join (select * from DANAOS_REQUISITIONS where VESSEL_CODE not in('42','43','47','48') "
            +" union select * from DANAOS_REQUISITIONS where VESSEL_CODE  in('42','43','47','48') and DOCUMENT_DATE::date>=to_Date('01/07/2016','DD/MM/YYYY')) req on  si.ORDER_CODE=req.ORDER_CODE "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " inner join DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " inner join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+ " where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and APPROVER is  not null  and req.ORDER_SUPPLIER not in('0001Q') "
			+ " and DOCUMENT_DATE::date>=to_Date('01/01/2016','DD/MM/YYYY')::date "
			+ " and req.ORDER_CODE not in(select substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10 "
			+ " ELSE LENGTH(description)  END) from LPO_HDR where is_danaos='YES') )" + " ) temp order by DOCUMENT_DATE1 asc ";

	public static String sGetDanaosToSimaMigrationInvoiceList = "select * from (select distinct req.VESSEL_CODE,ves.VESSEL_NAME as invoiceVessel,dep.NAME as invoiceDepartment,req.REQUISITION_CODE,req.SHIPS_REQUISITION_NO,req.DOCUMENT_CODE as invoiceDocumentNo, TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.ORDER_CODE as invoiceOrderCode,req.DELIVERY_CODE,req.INVOICE_NO as invoiceCode,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,req.DELIVERY_PORT as deliveryPort,req.CURRENCY as invoiceCurrency,req.REFERENCE,si.INVOICE_CURRENCY,si.INVOICE_RATE as invoiceExchangeRate,TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as invoice_date,si.INVOICE_FINAL_DATE as invoiceDate1,req.DEPARTMENT as department_code,req.INVOICE_SUPPLIER,sup.NAME as invoiceSupplier,sup.SHORT_NAME as SUPPLIER_SHORT_NAME,req.LINE_TYPE,rate.RATE_FIXING,rate.RATE_DATE "
			+ " from DANAOS_SUPPLY_ITEMS si inner join (select * from DANAOS_REQUISITIONS where VESSEL_CODE not in('42','43','47','48') "
            +" union select * from DANAOS_REQUISITIONS where VESSEL_CODE  in('42','43','47','48') and DOCUMENT_DATE::date>=to_Date('01/07/2016','DD/MM/YYYY')) req on  si.INVOICE_CODE=req.INVOICE_NO  "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER "
			+ " left join DANAOS_RATES rate on rate.CURRENCY=req.CURRENCY "
			+ " where  req.line_type='I' and req.APPROVER is not  null   and (req.INVOICE_NO is not null or  req.INVOICE_NO!='#') and  rate.RATE_DATE=(select max(RATE_DATE) from DANAOS_RATES where CURRENCY=req.CURRENCY) "
			+ " and req.INVOICE_NO  not in(select DANAOS_INVOICE_NO from PURCHASE_INVOICE_HDR where is_danaos='YES' and DANAOS_INVOICE_NO is not null) and req.order_code in(select substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10  ELSE LENGTH(description)  END) from LPO_HDR where is_danaos='YES') "
			+ " union "
			+ "select distinct req.VESSEL_CODE,ves.VESSEL_NAME as invoiceVessel,dep.NAME as invoiceDepartment,req.REQUISITION_CODE,req.SHIPS_REQUISITION_NO,req.DOCUMENT_CODE as invoiceDocumentNo, TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.ORDER_CODE as invoiceOrderCode,req.DELIVERY_CODE,req.INVOICE_NO as invoiceCode,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,req.DELIVERY_PORT as deliveryPort,req.CURRENCY as invoiceCurrency,req.REFERENCE,si.INVOICE_CURRENCY,si.INVOICE_RATE as invoiceExchangeRate,TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as invoice_date,si.INVOICE_FINAL_DATE as invoiceDate1,req.DEPARTMENT as department_code,req.INVOICE_SUPPLIER,sup.NAME as invoiceSupplier,sup.SHORT_NAME as SUPPLIER_SHORT_NAME,req.LINE_TYPE,rate.RATE_FIXING,rate.RATE_DATE "
			+ " from DANAOS_SUPPLY_ITEMS si inner join (select * from DANAOS_REQUISITIONS where VESSEL_CODE not in('42','43','47','48') "
            +" union select * from DANAOS_REQUISITIONS where VESSEL_CODE  in('42','43','47','48') and DOCUMENT_DATE::date>=to_Date('01/07/2016','DD/MM/YYYY')) req on  si.INVOICE_CODE=req.INVOICE_NO "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER "
			+ " left join DANAOS_RATES rate on rate.CURRENCY=req.CURRENCY "
			+ " where  req.line_type='I'   and req.APPROVER is not null  and (req.INVOICE_NO is not null or  req.INVOICE_NO!='#') and  rate.RATE_DATE=(select max(RATE_DATE) from DANAOS_RATES where CURRENCY=req.CURRENCY) "
			+ " and req.order_code in(select order_code from danaos_lpo_2015 ) "
			 +" and req.order_code in(select substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10  ELSE LENGTH(description)  END) from LPO_HDR where is_danaos='YES')"
			+ " and req.INVOICE_NO  not in(select DANAOS_INVOICE_NO from PURCHASE_INVOICE_HDR where is_danaos='YES' and DANAOS_INVOICE_NO is not null) "
			+ ") aa order by DOCUMENT_DATE asc";

	final static String checkInvVendor = "select VENDOR_NAME from VENDOR_MASTER where VENDOR_NAME like (select sup.NAME as supplier_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.INVOICE_NO=? and req.LINE_TYPE='I')";

	final static String checkInvMappedDanaosVendor = "select * from DANAOS_IWS_SUPPLIER_MAP where DANAOS_SUPPLIER_NAME like(select sup.NAME as supplier_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.INVOICE_NO=? and req.LINE_TYPE='I')";

	final static String checkInvDepartment = "select * from ACCOUNT_HEAD_MASTER where ACCT_HEAD_NAME like  (	select d.NAME as department_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.INVOICE_NO=? and req.LINE_TYPE='I')";

	final static String checkInvMappedDanaosDept = "select * from DANAOS_IWS_ACC_HEAD_MAP where DANAOS_ACC_HEAD_NAME like(select d.NAME as department_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE	 where req.INVOICE_NO=? and req.LINE_TYPE='I')";

	final static String checkLpoVendor = "select count(*) from VENDOR_MASTER where VENDOR_NAME like (select distinct sup.NAME as supplier_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.ORDER_CODE=? and sup.NAME=? and (req.LINE_TYPE='O' or req.LINE_TYPE='I'))";

	final static String checkLpoMappedDanaosVendor = "select count(*) from DANAOS_IWS_SUPPLIER_MAP where DANAOS_SUPPLIER_NAME like(select distinct sup.NAME as supplier_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.ORDER_CODE=? and sup.NAME=? and req.LINE_TYPE='O')";

	final static String checkLpoDepartment = "select count(*) from ACCOUNT_HEAD_MASTER where ACCT_HEAD_NAME like  (select distinct d.NAME as department_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.ORDER_CODE=? and req.LINE_TYPE='O')";

	final static String checkLpoMappedDanosDept = "select count(*) from DANAOS_IWS_ACC_HEAD_MAP where DANAOS_ACC_HEAD_NAME like (select distinct d.NAME as department_name from  DANAOS_REQUISITIONS req join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER join DANAOS_DEL_DEPARTMENTS d on req.DEPARTMENT=d.CODE where req.ORDER_CODE=? and req.LINE_TYPE='O')";

	final static String getCompanyLocation = "select cm.location,cm.company_code from  company_master cm join employee_master em on cm.company_code=em.company_code where em.emp_id =?";

	final static String getCompanyLoc = " select COUNTRY as location from COMPANY_MASTER where company_code=? ";

	public final static String getLpoHdr = " select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD/MM/YYYY') as DOCUMENT_DATE,req.ORDER_CODE,req.VESSEL_CODE,ves.VESSEL_NAME,dep.NAME as DEPARTMENT_NAME,"
			+ "req.DEPARTMENT,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as ORDER_DATE,req.ORDER_PORT,TO_CHAR(req.approved_Date,'MM/DD/YYYY') as ORDER_DUE_DT,req.approved_Date ,"
			+ "req.requisition_code,req.SHIPS_REQUISITION_NO,req.ORDER_AGENT,req.ORDER_SUPPLIER,sup.SHORT_NAME as SUPPLIER_short_NAME,sup.NAME as supplier_name,"
			+ "sup.ADDRESS_1,sup.ADDRESS_2,sup.COUNTRY,sup.CITY,req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as EST_DATE,"
			+ "req.REFERENCE,req.APPROVER,emp.EMP_SURNAME,emp.EMP_NAME,emp.MOBILE_NUMBER,emp.JOB_DESCRIPTION,req.CURRENCY ,si.ORDER_RATE,"
			+ "(select sum(ORDER_QTY*ORDER_PRICE) as local_amount from DANAOS_SUPPLY_ITEMS si1 where si1.order_code=req.order_code ) as total_amount, "
			+ " (select sum(discountAmount) from(select (order_discount/100)*(ORDER_QTY*ORDER_PRICE) as discountAmount  from  DANAOS_SUPPLY_ITEMS si2 "
			+ " where si2.order_code=req.order_code )  dis ) as discountAmount,"
			+ " (select CURRENCY_DEFAULT from CURRENCY_MASTER WHERE CURRENCY_CODE=(case when (req.CURRENCY = 'INR' OR req.CURRENCY = 'MUR') then 'INR' when (req.CURRENCY = 'RM' OR req.CURRENCY = 'MYR') then 'MYR'  else req.CURRENCY end)) as exchange_rate "
			+ " from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code "
			+ " left join   DANAOS_EMPLOYEES emp on req.APPROVER=emp.USER_LOGIN "
			+ " left join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " left join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " left join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+ " where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and req.order_code =? ";

	final static String getInvoiceHdr = " select  distinct req.INVOICE_NO, req.VESSEL_CODE,ves.VESSEL_NAME,ves.VESSEL_SHORT_NAME,req.VOYAGE_ID,req.VOYAGE_NUMBER,dep.NAME as DEPARTMENT_NAME,req.REQUISITION_CODE,req.SHIPS_REQUISITION_NO,req.DOCUMENT_CODE,"
			+ "TO_CHAR(req.DOCUMENT_DATE,'DD/MM/YYYY') as DOCUMENT_DATE,req.ORDER_CODE,req.DELIVERY_CODE,req.INVOICE_NO,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,"
			+ "req.ORDER_PORT,req.DELIVERY_PORT,req.CURRENCY,req.REFERENCE,"
			+ "si.INVOICE_CURRENCY,si.INVOICE_RATE,TO_CHAR(req.DOCUMENT_DATE,'DD/MM/YYYY') as INVOICE_FINAL_DATE,si.INVOICE_FINAL_DATE as invoice_date,req.DEPARTMENT,"
			+ "req.INVOICE_SUPPLIER,sup.SHORT_NAME as SHORT_SHORT_NAME,sup.NAME as SUPPLIER_NAME,rate.RATE_FIXING,rate.RATE_DATE,"
			+ "COALESCE((select sum(INVOICE_QTY*INVOICE_PRICE) from  DANAOS_SUPPLY_ITEMS si1 where si1.INVOICE_CODE=req.INVOICE_NO ),0) as total_amount,"
			+ "(select sum(discountAmount) from(select (invoice_discount/100)*(INVOICE_QTY*INVOICE_PRICE) as discountAmount  from  DANAOS_SUPPLY_ITEMS si2 "
			+ " where si2.INVOICE_CODE=req.INVOICE_NO )  dis) as discountAmount,"
			+ " (select CURRENCY_DEFAULT from CURRENCY_MASTER WHERE CURRENCY_CODE=(case when (req.CURRENCY = 'INR' OR req.CURRENCY = 'MUR') then 'INR'  when (req.CURRENCY = 'RM' OR req.CURRENCY = 'MYR') then 'MYR' else req.CURRENCY end)) as exchange_rate "
			+ " from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " left join DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " left join DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER "
			+ " left join DANAOS_RATES rate on rate.CURRENCY=req.CURRENCY "
			+ " where   req.line_type='I' and req.APPROVER is not  null and  rate.RATE_DATE=(select max(RATE_DATE) from DANAOS_RATES where CURRENCY=req.CURRENCY) and req.INVOICE_NO = ?";

	final static String getVendorCode = "select VENDOR_NAME,ACCT_HEAD_CODE from VENDOR_MASTER where VENDOR_NAME like ?";
	public final static String getMappedDanaosVendorCode = "select IWS_SUPPLIER_CODE,IWS_SUPPLIER_NAME from DANAOS_IWS_SUPPLIER_MAP where DANAOS_SUPPLIER_NAME like ?";
	final static String insertLpoHDR = "insert into lpo_hdr " + "(lpo_no,lpo_date,supplier, currency," + "Exchange_Rate,description,"
			+ "amount_local,amount_usd,company_code,created_by,created_date,is_danaos,REF_NO) values" + "(?,to_date(?,'dd/mm/yyyy hh24:mi'),?,"
			+ "?,?,?,?,?,?,?,NOW(),'YES',?)";
	final static String insertLpoDTL = "insert into lpo_dtl(lpo_no,ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,company,DEPARTMENT,vessel,voyage,SECTOR,REF_NO) "
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public final static String getLpoDtl = "select req.DOCUMENT_DATE,req.ORDER_CODE,si.ITEM_SERIAL_NO,si.ITEM_REF_CODE,SI.ITEM_FULL_DESC,si.ITEM_SHORT_DESC,si.ORDER_MARKED,si.ORDER_QTY,si.ORDER_ABBREVIATION, "
			+ "si.ORDER_PRICE,si.ORDER_CURRENCY,si.ORDER_RATE, dep.NAME as DEPARTMENT_NAME,req.DEPARTMENT,req.VESSEL_CODE,ves.VESSEL_SHORT_NAME,"
			+ "si.ORDER_DISCOUNT ,"
			+ "(select distinct exr.value from exchange_rate_table exr inner join DANAOS_REQUISITIONS exreq "
			+ " on exreq.CURRENCY=exr.CURRENCY   where exreq.order_code=req.order_code and exr.ex_date::date =req.approved_Date::date) as exchange_rate "
			+ "from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code "
			+ "inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ "inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ "inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+ " where  req.order_code= ? and (line_type='O' or line_type='SO') " + "  order by si.ITEM_SERIAL_NO ";

	final static String getAccHead = "select ACCT_HEAD_CODE,ACCT_HEAD_NAME,SUBGROUP_ACCT_CODE from ACCOUNT_HEAD_MASTER where ACCT_HEAD_NAME  like ?";

	public final static String getMappedDanaosAccHead = "select dah.IWS_ACC_HEAD_CODE,dah.IWS_ACC_HEAD_NAME,ah.SUBGROUP_ACCT_CODE from DANAOS_IWS_ACC_HEAD_MAP dah "
			+ " join account_head_master ah on dah.IWS_ACC_HEAD_CODE=ah.ACCT_HEAD_CODE  where dah.DANAOS_ACC_HEAD_NAME like ?";

	// final static String getMappedDanaosAccHead =
	// "select IWS_ACC_HEAD_CODE from DANAOS_IWS_ACC_HEAD_MAP where DANAOS_ACC_HEAD_NAME=? ";

	final static String getLPONo = "select LPO_NO,COMPANY_CODE from LPO_HDR where substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10  ELSE LENGTH(description)  END)=?";
	final static String insertHDR = "insert into PURCHASE_INVOICE_HDR " + "(invoice_no,invoice_dt,purchase_no,supplier,due_dt, currency,"
			+ "Exchange_Rate,description,partyinvoice_no,partyinvoice_dt,"
			+ "TC_AMOUNT,BC_AMOUNT,company_code,created_by,created_dt,status,is_danaos,DANAOS_INVOICE_NO) values" + "(?,now(),?,?,"
			+ "to_date(?,'dd/mm/yyyy')::date,?,?,?,?," + "to_date(?,'dd-mm-yyyy')::date,?,?,?,?,now(),'NULL','YES',?)";
	final static String insertDTL = "insert into PURCHASE_INVOICE_DTL (PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,TC_AMOUNT,BC_AMOUNT,DEPARTMENT,VESSEL,VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,EXCHANGE_RATE,COMPANY)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	final static String getAcctCode = "select ACCT_HEAD_CODE from vendor_master " + "where vendor_code= ?";

	/*
	 * final static String getInvoiceDtl =
	 * "select si.INVOICE_CODE,si.ITEM_SERIAL_NO,si.ITEM_REF_CODE,si.ITEM_SHORT_DESC,SI.ITEM_FULL_DESC,si.DELIVERD_QTY,si.INVOICE_QTY,si.INVOICE_PRICE,si.INVOICE_CURRENCY,si.INVOICE_RATE,"
	 * +
	 * "si.INVOICE_DISCOUNT,si.INVOICE_ABBREVIATION,si.DELIVERY_ABBREVIATION,dep.NAME as DEPARTMENT_NAME,req.DEPARTMENT,req.VESSEL_CODE,ves.VESSEL_SHORT_NAME,"
	 * + "si.ORDER_DISCOUNT ,rate.RATE_FIXING,rate.RATE_DATE," +
	 * " (select distinct exr.value from exchange_rate_table exr inner join DANAOS_REQUISITIONS exreq "
	 * +
	 * " on exreq.CURRENCY=exr.CURRENCY   where exreq.INVOICE_NO=req.INVOICE_NO and exr.ex_date=si.INVOICE_FINAL_DATE) as exchange_rate "
	 * +
	 * " from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO "
	 * +
	 * " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
	 * + " inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
	 * +
	 * " inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
	 * + " left join DANAOS_RATES rate on rate.CURRENCY=req.CURRENCY " +
	 * " where  req.line_type='I' and req.APPROVER is not  null  and  rate.RATE_DATE=(select max(RATE_DATE) from DANAOS_RATES where CURRENCY=req.CURRENCY) and  req.INVOICE_NO=? "
	 * + "  order by si.ITEM_SERIAL_NO";
	 */

	final static String getInvoiceDtl = "select si.INVOICE_CODE,si.ITEM_SERIAL_NO,si.ITEM_REF_CODE,si.ITEM_SHORT_DESC,SI.ITEM_FULL_DESC,si.DELIVERD_QTY,si.INVOICE_QTY,si.INVOICE_PRICE,si.INVOICE_CURRENCY,si.INVOICE_RATE,"
			+ "si.INVOICE_DISCOUNT,si.INVOICE_ABBREVIATION,si.DELIVERY_ABBREVIATION,dep.NAME as DEPARTMENT_NAME,req.DEPARTMENT,req.VESSEL_CODE,ves.VESSEL_SHORT_NAME,"
			+ "si.ORDER_DISCOUNT ,rate.RATE_FIXING,rate.RATE_DATE,"
			+ " (select distinct exr.value from exchange_rate_table exr inner join DANAOS_REQUISITIONS exreq "
			+ " on exreq.CURRENCY=exr.CURRENCY   where exreq.INVOICE_NO=req.INVOICE_NO and exr.ex_date::date = si.INVOICE_FINAL_DATE::date ) as exchange_rate "
			+ " from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+ " left join DANAOS_RATES rate on rate.CURRENCY=req.CURRENCY "
			+ " where  req.line_type='I' and req.APPROVER is not  null  and  rate.RATE_DATE=(select max(RATE_DATE) from DANAOS_RATES where CURRENCY=req.CURRENCY) and  req.INVOICE_NO=? "
			+ "  order by si.ITEM_SERIAL_NO";

	final static String getVesselAccount = "select Vessel_code,vessel_name,ACCT_HEAD_CODE from vessel_master where VESSEL_CODE=?";

	// code added for advance payment concept
	public static final String getAdvanceAmount = "select VOUCHER_NO,BC_AMOUNT,COMPANY,CURRENCY,CONVERSION_RATE from CASHBANK_PAY_DTL where ALLOCATED_BILL=? and SUB_ACCOUNT_CODE=?";

	public static final String checkVesselCompany = "select COUNT(*) from COMPANY_VESSEL_MAPPING where DANOS_VESSEL=?";

	public static final String getVesselCompany = "select COMPANY_CODE from COMPANY_VESSEL_MAPPING where DANOS_VESSEL=?";

	public static final String isSupplierExists = "select COUNT(*) from DANAOS_IWS_SUPPLIER_MAP where DANAOS_SUPPLIER_NAME=?";

	public static final String isDepartmentExists = "select count(*) from DANAOS_IWS_ACC_HEAD_MAP where DANAOS_ACC_HEAD_NAME=?";

	public static final String getSimatechSupplierCode = " select IWS_SUPPLIER_CODE from DANAOS_IWS_SUPPLIER_MAP WHERE DANAOS_SUPPLIER_NAME=?";

	public static final String getSimatechAccountCode = "select ah.ACCT_HEAD_CODE,ah.ACCT_HEAD_NAME,ah.SUBGROUP_ACCT_CODE from account_head_master ah  where ah.ACCT_HEAD_NAME like ? ";

	public static String GET_REF_NO_FEEDER = "SELECT CASE WHEN MAX(REF_NO) IS NULL  THEN 'GPO1800001' ELSE 'GPO18'|| lpad(cast(max(cast(SUBSTRING(REF_NO,6,10) as int)+1) as text),6,'0') END from LPO_HDR where REF_NO like 'GPO18%'";

	public static String GET_REF_NO_OWNERS = "SELECT CASE WHEN MAX(REF_NO) IS NULL  THEN 'OPO1800001' ELSE 'OPO18'|| lpad(cast(max(cast(SUBSTRING(REF_NO,6,10) as int)+1) as text),6,'0') END from LPO_HDR where REF_NO like 'OPO18%'";
	
	public static String GET_LPO_COUNT="SELECT count(*) from lpo_hdr where lpo_date::date=to_date(?,'dd/mm/yyyy') and  supplier =? and currency=? and description=? and  company_code=? and  amount_usd=?";

}
