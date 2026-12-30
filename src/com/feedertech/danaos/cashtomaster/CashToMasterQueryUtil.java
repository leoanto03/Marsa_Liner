package com.feedertech.danaos.cashtomaster;

public class CashToMasterQueryUtil {
	
	public static String CASH_TO_MASTER_LIST = "select distinct cm.jv_no as jvNo,mga.vessel_code as vesselCode,ves.vessel_name as vesselName,mga.period,mga.year,mga.item,mga.counter,invoice as journalRefNo,mga.currency,mga.amount as localAmount,"
		 +"mga.rate,mga.book_amount as usdAmount,mga.remarks,to_char(mga.as_of_date,'dd/mm/yyyy') as asOfDate,mga.as_of_date as as_of_date1,mga.port,mga.mga_amount,mga.finalized,"
		 +"(select CURRENCY_DEFAULT from CURRENCY_MASTER WHERE CURRENCY_CODE=(case when (mga.CURRENCY = 'INR' OR mga.CURRENCY = 'MUR') then 'INR' else mga.CURRENCY end)) as exchangeRate " 
		 +" from (select * from danaos_mga_items where vessel_code not in('42','43','47','48') " 
		 +" union select * from danaos_mga_items where vessel_code in('42','43','47','48') and  as_of_date>=to_date('01/08/2016','dd/mm/yyyy')) mga inner join DANAOS_VESSEL_DATA ves on mga.VESSEL_CODE = ves.VESSEL_CODE "  
         +" left join danaos_cashtomaster cm on cm.vessel=ves.vessel_name and cm.period=mga.period and cm.year=mga.year "
         +" and cm.counter=mga.counter and cm.item=mga.item and cm.danaos_jv_ref_no=mga.invoice "
		 +" where invoice is not null    and  mga.as_of_date>='2016-01-01' and mga.as_of_date<='2020-01-01'  order by as_of_date1 desc ";
	
	public static String CASH_TO_MASTER_VIEW = "select distinct mga.vessel_code as vesselCode,ves.vessel_name as vesselName,period,year,item,counter,invoice as journalRefNo,currency,amount as localAmount,"
			+" rate,book_amount as usdAmount,remarks,to_char(as_of_date,'DD/MM/YYYY') as asOfDate,mga.port,mga_amount,finalized,"
			+" (select CURRENCY_DEFAULT from CURRENCY_MASTER WHERE CURRENCY_CODE=(case when (mga.CURRENCY = 'INR' OR mga.CURRENCY = 'MUR') then 'INR' else mga.CURRENCY end)) as exchangeRate "
			+" from danaos_mga_items mga inner join DANAOS_VESSEL_DATA ves on mga.VESSEL_CODE = ves.VESSEL_CODE " 
			+" where invoice is not null and  mga.vessel_code =? and period=? and item=?  and counter=? and mga.port=?  order by year desc ";

	public static String CASH_TO_MASTER_SAVE = "INSERT INTO danaos_cashtomaster(vessel,as_of_date, period, year, item, counter, danaos_jv_ref_no, currency, ex_rate, bc_amount," 
			+" tc_amount, remarks, port, jv_no, status, created_by, created_date) " 
			+" VALUES(?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,'A',?,now())";
	
	public static final String viewQuery = "select  distinct TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY')  as lpoDate,req.ORDER_CODE as lpoNo,req.VESSEL_CODE,ves.VESSEL_NAME as vessel,dep.NAME as DEPARTMENT_NAME,req.DEPARTMENT,TO_CHAR(req.ORDER_DATE,'DD-MM-YYYY') as orderdate,req.ORDER_PORT as delivery,TO_CHAR(req.ORDER_DUE_DATE,'DD-MM-YYYY') as duedate,"
			+ "req.ORDER_DUE_DATE ,req.requisition_code,req.SHIPS_REQUISITION_NO,req.ORDER_AGENT as agent,req.ORDER_SUPPLIER,sup.SHORT_NAME as SUPPLIER_short_NAME,sup.NAME as vendor,sup.ADDRESS_1 as a1,sup.ADDRESS_2 as a2,sup.COUNTRY as city,sup.CITY,req.DELIVERY_PORT,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,TO_CHAR(req.REQUISITION_ETA,'DD-MM-YYYY')  as estdate,"
			+ "req.REFERENCE as reference,req.APPROVER,emp.EMP_SURNAME,emp.EMP_NAME as ename,emp.MOBILE_NUMBER as tnumber,emp.JOB_DESCRIPTION as designation,drc.ADVANCE_PAYMENT_TXT 	from DANAOS_SUPPLY_ITEMS si "
			+ "inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code left join   DANAOS_EMPLOYEES emp on req.APPROVER=emp.USER_LOGIN  left join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE  left join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE  left join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER  left join DANAOS_REQUISITIONS_CUSTOM drc on drc.DOCUMENT_CODE=si.DOCUMENT_CODE  where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and req.order_code =?";

	public static final String detailTableQuery = "select req.DOCUMENT_DATE,req.ORDER_CODE,si.ITEM_REF_CODE as item,SI.ITEM_FULL_DESC as full,si.ITEM_SHORT_DESC as short,si.ORDER_MARKED,si.ORDER_QTY as orderQty,si.ORDER_ABBREVIATION as packing, si.ORDER_PRICE  as unitPrice,si.ORDER_CURRENCY,si.ORDER_RATE,  si.ORDER_DISCOUNT  as discount from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.order_code=req.order_code  inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE  inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE  inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.ORDER_SUPPLIER = sup.SUPPLIER where req.order_Code is not null and (req.LINE_TYPE='O' or req.LINE_TYPE='SO') and  req.order_code= ?";
	
	final static String INSERT_PORAGE_BILL_HDR = "insert into danaos_portage_bill_hdr " + "(lpo_no,lpo_date,supplier, currency," + "Exchange_Rate,description,"
			+ "amount_local,amount_usd,company_code,created_by,created_date,is_danaos,REF_NO,jv_no,status) values" + "(?,to_date(?,'dd/mm/yyyy hh24:mi'),?,"
			+ "?,?,?,?,?,?,?,NOW(),'YES',?,?,'A')";
	
	final static String INSERT_PORAGE_BILL_DTL = "insert into danaos_portage_bill_dtl(lpo_no,ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,company,DEPARTMENT,vessel,voyage,SECTOR,REF_NO) "
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?) ";
	
}
