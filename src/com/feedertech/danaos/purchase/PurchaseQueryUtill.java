package com.feedertech.danaos.purchase;

public class PurchaseQueryUtill {

	/*
	 * public static String sGetpurchaselistValues =
	 * "select distinct req.VESSEL_CODE,ves.VESSEL_NAME,dep.NAME as DEPARTMENT_NAME,req.REQUISITION_CODE,req.SHIPS_REQUISITION_NO,req.DOCUMENT_CODE, TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.ORDER_CODE,req.DELIVERY_CODE,req.INVOICE_NO,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as DELIVERY_DATE,req.DELIVERY_PORT,req.CURRENCY,req.REFERENCE,si.INVOICE_CURRENCY,si.INVOICE_RATE,TO_CHAR(si.INVOICE_FINAL_DATE,'DD-MM-YYYY') as INVOICE_FINAL_DATE,si.INVOICE_FINAL_DATE as invoice_date,req.DEPARTMENT,req.INVOICE_SUPPLIER,sup.SHORT_NAME as SUPPLIER_NAME from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE inner join DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER where  req.line_type='I' and req.ORDER_CODE in(select ORDER_CODE FROM DANAOS_REQUISITIONS where LINE_TYPE='O' and ORDER_due_date>=to_Date('10/01/2014','MM/DD/YYYY' ) and APPROVER is not null)order by invoice_date desc"
	 * ;
	 */

	public static String sGetpurchaselistValues = "select distinct req.VESSEL_CODE,ves.VESSEL_NAME as vessel,dep.NAME as DEPARTMENT_NAME,req.REQUISITION_CODE,req.SHIPS_REQUISITION_NO,req.DOCUMENT_CODE as docNo, TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as inDate,req.ORDER_CODE as orderCode,req.DELIVERY_CODE,req.INVOICE_NO as inCode,TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as delDate,req.DELIVERY_PORT as delPort,req.CURRENCY,req.REFERENCE,si.INVOICE_CURRENCY,si.INVOICE_RATE,TO_CHAR(si.INVOICE_FINAL_DATE,'DD-MM-YYYY') as INVOICE_FINAL_DATE,si.INVOICE_FINAL_DATE as invoice_date,req.DEPARTMENT,req.INVOICE_SUPPLIER,sup.SHORT_NAME as SUPPLIER_NAME from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE inner join DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER where  req.line_type='I' and  DOCUMENT_DATE>=to_Date('01/01/2016','MM/DD/YYYY' ) order by inDate desc";

	public static String viewQuery = "select distinct req.VESSEL_CODE ,ves.VESSEL_NAME as vessel,dep.NAME as department1,req.REQUISITION_CODE as reqCode,req.SHIPS_REQUISITION_NO as shipReq,"
			+ "req.DOCUMENT_CODE as docNo,TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as DOCUMENT_DATE,req.ORDER_CODE as orderCode,req.DELIVERY_CODE,req.INVOICE_NO as inCode,"
			+ "TO_CHAR(req.DELIVERY_DATE,'DD-MM-YYYY') as delDate,req.DELIVERY_PORT as delPort,req.CURRENCY,req.REFERENCE as referenceCode,si.INVOICE_CURRENCY as currency,"
			+ "si.INVOICE_RATE as exchangeRate,TO_CHAR(req.DOCUMENT_DATE,'DD-MM-YYYY') as inDate,si.INVOICE_FINAL_DATE,req.DEPARTMENT as department1,"
			+ "req.INVOICE_SUPPLIER,sup.SHORT_NAME as supplier  from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO inner join DANAOS_VESSEL_DATA ves on req.VESSEL_CODE = ves.VESSEL_CODE inner join 	DANAOS_DEL_DEPARTMENTS dep on req.DEPARTMENT = dep.CODE inner join 	DANAOS_SUPPLIER_DETAILX2 sup on req.INVOICE_SUPPLIER = sup.SUPPLIER where   req.line_type='I' and (req.INVOICE_NO is not null or  req.INVOICE_NO!='#')and req.INVOICE_NO = ?";

	/*
	 * public static String detailTableQuery =
	 * "select si.INVOICE_CODE as inCode,si.ITEM_REF_CODE ,si.ITEM_SHORT_DESC as product,SI.ITEM_FULL_DESC,si.DELIVERD_QTY as deliveryQuantity,si.INVOICE_QTY as invoiceQuantity,si.INVOICE_PRICE as unitPrice,si.INVOICE_CURRENCY,si.INVOICE_RATE,si.INVOICE_DISCOUNT as discount2,si.INVOICE_ABBREVIATION,si.DELIVERY_ABBREVIATION from DANAOS_SUPPLY_ITEMS si inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO where req.line_type='I' and (req.INVOICE_NO is not null or  req.INVOICE_NO!='#') and  INVOICE_NO=?"
	 * ;
	 */
	public static String detailTableQuery = " select si.INVOICE_CODE,si.ITEM_REF_CODE as item ,si.ITEM_SHORT_DESC as product,SI.ITEM_FULL_DESC,si.DELIVERD_QTY ,"
			+ "si.INVOICE_QTY,si.INVOICE_PRICE as unitPrice,(si.INVOICE_QTY*si.INVOICE_PRICE) as amount,si.INVOICE_DISCOUNT,((si.INVOICE_DISCOUNT/100)*(si.INVOICE_QTY*si.INVOICE_PRICE)) as discountAmount,"
			+ "si.INVOICE_CURRENCY,si.INVOICE_RATE,si.INVOICE_ABBREVIATION,si.DELIVERY_ABBREVIATION from DANAOS_SUPPLY_ITEMS si "
			+ " inner join DANAOS_REQUISITIONS req on  si.INVOICE_CODE=req.INVOICE_NO where   req.line_type='I' and (req.INVOICE_NO is not null or  req.INVOICE_NO!='#')and  INVOICE_NO=?";

}
