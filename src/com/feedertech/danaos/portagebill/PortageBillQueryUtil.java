package com.feedertech.danaos.portagebill;

public class PortageBillQueryUtil {
	/*
	public static final String listLpo = "select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') DOCUMENT_DATE,"
			+ "req.ORDER_CODE as  lpoNo,req.VESSEL_CODE,ves.VESSEL_NAME as vessel,dep.NAME as department,req.DEPARTMENT as departmentCode,"
			+ "TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') ORDER_DATE,req.ORDER_PORT,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') "
			+ " lpoDate,req.ORDER_DUE_DATE as ORDER_DUE_DT,req.requisition_code,req.SHIPS_REQUISITION_NO,req.ORDER_AGENT,"
			+ "req.ORDER_SUPPLIER,sup.SHORT_NAME as suplier,si.ORDER_CURRENCY,si.ORDER_RATE,req.DELIVERY_PORT,"
			+ "TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') "
			+ " as deliverydate,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as EST_DATE, req.REFERENCE,req.LINE_TYPE   "
			+ "	from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code "
			+ "inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ "inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ "inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+ "where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') "
			+ "and req.ORDER_DUE_DATE>=to_Date('09/01/2014','MM/DD/YYYY' ) and APPROVER is not null " + "order by req.VESSEL_CODE,req.DEPARTMENT asc";
	*/
	
	public static String portageBillLPOList = "select *  from (  "
			+ " (select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.DOCUMENT_DATE as DOCUMENT_DATE1,"
			+ " req.DOCUMENT_CODE as documentNo,req.ORDER_CODE as orderCode,req.ORDER_CODE as lpoCode,req.VESSEL_CODE,ves.VESSEL_NAME as vesselName, "
			+ " dep.NAME as department,req.DEPARTMENT as department_code,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as lpoDate1,req.ORDER_DATE as orderDate,"
			+ " req.ORDER_PORT as orderPort,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') as ORDER_DUE_DT,req.ORDER_DUE_DATE ,req.requisition_code,"
			+ " req.SHIPS_REQUISITION_NO,req.ORDER_AGENT,req.ORDER_SUPPLIER as supplierCode,sup.NAME as supplier,sup.SHORT_NAME as SUPPLIER_SHORT_NAME,"
			+ "req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as EST_DATE,"
			+ "si.ORDER_RATE as exchangeRate,req.REFERENCE,req.LINE_TYPE,req.CURRENCY as currency,TO_CHAR(req.DOCUMENT_DATE ,'DD-MM-YYYY') as lpoDate,pb.jv_no as jvNo,pb.status,TO_CHAR(pb.lpo_date,'DD-MM-YYYY') as migratedLpoDate  "
			+" from DANAOS_SUPPLY_ITEMS si inner join (select * from DANAOS_REQUISITIONS where VESSEL_CODE not in('42','43','47','48') "
            +" union select * from DANAOS_REQUISITIONS where VESSEL_CODE  in('42','43','47','48') and DOCUMENT_DATE::date>=to_Date('01/05/2016','DD/MM/YYYY')) req on  si.ORDER_CODE=req.ORDER_CODE "
			+ " inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE "
			+ " inner join DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE "
			+ " inner join DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER "
			+" left join danaos_portage_bill_hdr pb on pb.lpo_no=req.ORDER_CODE "
			+ " where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and APPROVER is  not null  and req.ORDER_SUPPLIER in('0001Q') "
			+ " and DOCUMENT_DATE::date>=to_Date('01/01/2016','DD/MM/YYYY')::date  "
			+ " and req.ORDER_CODE not in(select substr(description,0,CASE  WHEN 21<LENGTH(description) THEN LENGTH(description)-10 "
			+ " ELSE LENGTH(description)  END) from LPO_HDR where is_danaos='YES') )" + " ) aa order by jvNo,DOCUMENT_DATE1 asc ";

	public static final String viewQuery = "select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY')  as lpoDate,req.ORDER_CODE as lpoNo,req.VESSEL_CODE,ves.VESSEL_NAME as vessel,dep.NAME as DEPARTMENT_NAME,req.DEPARTMENT,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as orderdate,req.ORDER_PORT as delivery,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') as duedate,"
			+ "req.ORDER_DUE_DATE ,req.requisition_code,req.SHIPS_REQUISITION_NO,req.ORDER_AGENT as agent,req.ORDER_SUPPLIER,sup.SHORT_NAME as SUPPLIER_short_NAME,sup.NAME as vendor,sup.ADDRESS_1 as a1,sup.ADDRESS_2 as a2,sup.COUNTRY as city,sup.CITY,req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as estdate,"
			+ "req.REFERENCE as reference,req.APPROVER,emp.EMP_SURNAME,emp.EMP_NAME as ename,emp.MOBILE_NUMBER as tnumber,emp.JOB_DESCRIPTION as designation,drc.ADVANCE_PAYMENT_TXT,TO_CHAR(pb.lpo_date,'DD-MM-YYYY') as migratedLpoDate 	from DANAOS_SUPPLY_ITEMS si "
			+ "inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code left join danaos_portage_bill_hdr pb on pb.lpo_no=req.ORDER_CODE  left join   DANAOS_EMPLOYEES emp on req.APPROVER=emp.USER_LOGIN  left join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE  left join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE  left join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER  left join DANAOS_REQUISITIONS_CUSTOM drc on drc.DOCUMENT_CODE=si.DOCUMENT_CODE  where req.order_Code is not null and (req.LINE_TYPE='SO' or req.LINE_TYPE='O')  and req.order_code =?";

	
	public static final String detailTableQuery = "select req.DOCUMENT_DATE,req.ORDER_CODE,si.ITEM_REF_CODE as item,SI.ITEM_FULL_DESC as full,si.ITEM_SHORT_DESC as short,si.ORDER_MARKED,si.ORDER_QTY as orderQty,si.ORDER_ABBREVIATION as packing, si.ORDER_PRICE  as unitPrice,si.ORDER_CURRENCY,si.ORDER_RATE,  si.ORDER_DISCOUNT  as discount from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code  inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE  inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE  inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and  req.order_code= ?";
	
	final static String INSERT_PORAGE_BILL_HDR = "insert into danaos_portage_bill_hdr " + "(lpo_no,lpo_date,supplier, currency," + "Exchange_Rate,description,"
			+ "amount_local,amount_usd,company_code,created_by,created_date,is_danaos,REF_NO,jv_no,status) values" + "(?,to_date(?,'dd/mm/yyyy'),?,"
			+ "?,?,?,?,?,?,?,NOW(),'YES',?,?,'A')";
	
	final static String INSERT_PORAGE_BILL_DTL = "insert into danaos_portage_bill_dtl(lpo_no,ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,company,DEPARTMENT,vessel,voyage,SECTOR,REF_NO) "
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
}
