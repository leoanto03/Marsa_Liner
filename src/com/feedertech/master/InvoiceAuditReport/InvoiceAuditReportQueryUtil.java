package com.feedertech.master.InvoiceAuditReport;

public class InvoiceAuditReportQueryUtil {

	public static String GET_VESSEL = "select * from vessel_master order by vessel_name";

	public static String GET_VOYAGE = "select * from voyage where vessel_id=? order by voyage_id";


	/** Reefer Container is available in FLS but not Reefer Surcharge*/
	public static String rfcinfls=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO, LS.POL,LS.SAILING_DT, LS.POD, R20, R40, RI20, RI40  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "    SUM( case  when CONTAINER_ID = 24 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_R20, "
			+ "    SUM( case  when CONTAINER_ID = 26 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_R40, "
			+ "    SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_RI20, "
			+ "    SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod, BL.R20 AS r20, BL.R40 AS r40, BL.RI20 AS ri20, BL.RI40 AS ri40, "
			+ "  I.invoice_no AS invoice_No,I.I_R20 AS ir20,I.I_R40 AS ir40,I.I_RI20 AS iri20,I.I_RI40 AS iri40, "
			+ "to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName,"
			+ " SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') "
			+ "AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where  R20 > I_R20 or R40 > I_R40  or  RI20 > I_RI20 or  RI40 > I_RI40 "
			+ "and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ " where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                  )) t where invoice_no is not null ";
	
	
	/** Reefer Surcharge in Invoice but No Reefer Container */
	
	public static String rfSurchargeinInv=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, R20, R40, RI20, RI40  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "    SUM( case  when CONTAINER_ID = 24 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_R20, "
			+ "    SUM( case  when CONTAINER_ID = 26 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_R40, "
			+ "    SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_RI20, "
			+ "    SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0003' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt,BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod, BL.R20 AS r20, BL.R40 AS r40, BL.RI20 AS ri20, BL.RI40 AS ri40, "
			+ "  I.invoice_no AS invoice_No,I.I_R20 AS ir20,I.I_R40 AS ir40,I.I_RI20 AS iri20,I.I_RI40 AS iri40, to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "  where  R20 < I_R20 or R40 < I_R40  or  RI20 < I_RI20 or  RI40 < I_RI40  "
			+ "and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         ))t where invoice_no is not null ";
	
	
	
	/**
	 * OOG Container is available in + but no Slot Loss 
	 */
	public static String ooginflsNoslotloss=" select BL_NO as blNo, LS.LOADING_ID as loadingid, OOG20 as oog20, OOG40 as oog40, OOG_SLOT_LOSS  as oogsl   from BILL_OF_LADING_HDR BIL, Loading_summary LS   where BIL.LOADING_NO = LS.LOADING_ID and  (OOG20 + OOG40 > 0 and OOG_SLOT_LOSS =0)" ;	 
	
	/** OOG Surcharge in Invoice but No OOG Container  */
	
	public static String oogSurchargeinInv= ""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, OOG20, OOG40, OOG_SLOT_LOSS  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "     SUM( case  when CONTAINER_ID = 43 and  SUR_ID = 'SC0006' then QTY  else 0 end) I_OOG20, "
			+ "     SUM( case  when CONTAINER_ID = 52 and  SUR_ID = 'SC0006' then QTY  else 0 end) I_OOG40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.OOG20 AS oog20,BL.OOG40 AS oog40,BL.OOG_SLOT_LOSS AS oogsl, "
			+ "I.invoice_no AS invoice_No,I.I_OOG20 AS ioog20 ,I.I_OOG40 AS ioog40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where  OOG20 < I_OOG20 or OOG40 < I_OOG40 ) t where invoice_no is not null ";
	
	/**OOG Container is available in FLS but no OOG Surcharge */
	
	public static String oogSurchargeinFLS= ""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, OOG20, OOG40, OOG_SLOT_LOSS  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "     SUM( case  when CONTAINER_ID = 43 and  SUR_ID = 'SC0006' then QTY  else 0 end) I_OOG20, "
			+ "     SUM( case  when CONTAINER_ID = 52 and  SUR_ID = 'SC0006' then QTY  else 0 end) I_OOG40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.OOG20 AS OOG20,BL.OOG40 AS OOG40,BL.OOG_SLOT_LOSS AS OOGSL, "
			+ "I.invoice_no AS invoice_No,I.I_OOG20 AS IOOG20,I.I_OOG40 AS IOOG40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ " where  OOG20 > I_OOG20 or OOG40 > I_OOG40) t where invoice_no is not null ";
	
	/**IMCO Container is available in FLS but not IMCO Surcharge */
	
	public static String imcoInFls="" 
			+ "select *  from ("
			+ "with BL as "
			+ "( "
			+ "  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, DI20, DI40, RI20, RI40, MI20, MI40, IMCO_20, IMCO_40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID "
			+ "), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0002' then QTY  else 0 end) I_RI20, "
			+ "      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0002' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.DI20 AS di20,BL.DI40 AS di40,BL.RI20 AS ri20,BL.RI40 AS ri40,BL.MI20 AS mi20, BL.MI40 AS mi40,BL.IMCO_20 AS imco20,BL.IMCO_40 AS imco40,I.invoice_no AS invoice_No,I.I_RI20 AS iri20,I.I_RI40 AS iri40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt"
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where MI20 + MI40 + RI20 + RI40 + DI20 + DI40 + IMCO_20 + IMCO_40 >  I_RI20 + I_RI40 "
			+ "      and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         )) t where invoice_no is not null ";
	
	/** IMCO Surcharge in Invoice but No IMCO Container */
	
	public static String imcoSurchareinInv="" 
			+ "select *  from ("
			+ "with BL as "
			+ "( "
			+ "  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, DI20, DI40, RI20, RI40, MI20, MI40, IMCO_20, IMCO_40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID "
			+ "), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0002' then QTY  else 0 end) I_RI20, "
			+ "      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0002' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt,BL.POL AS pol, L.vessel,l.voyage,BL.POD AS pod,BL.DI20 AS di20,BL.DI40 AS di40,BL.RI20 AS ri20,BL.RI40 AS ri40,BL.MI20 AS mi20, BL.MI40 AS mi40,BL.IMCO_20 AS imco20,BL.IMCO_40 AS imco40,I.invoice_no as invoice_No,I.I_RI20 AS iri20,I.I_RI40 AS iri40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where MI20 + MI40 + RI20 + RI40 + DI20 + DI40 + IMCO_20 + IMCO_40 <  I_RI20 + I_RI40 "
			+ "      and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ " )) t where invoice_no is not null ";
	
	
	 /** MI  */
	public static String miDetails=""
			+ "select *  from ("
			+ "WITH "
			+ "BL as (select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, RI20, RI40, DI20, DI40, MI20, MI40  from BILL_OF_LADING_HDR BIL, Loading_summary LS  where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( select invoice_no, "
			+ "    SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0003' then QTY  else 0 end) R_RI40 "
			+ "  from invoice_con_dtl "
			+ "group by invoice_no "
			+ ")select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.DI20 AS di20,BL.DI40 AS di40,BL.RI20 AS ri20,BL.RI40 AS ri40,BL.MI20 AS mi20, BL.MI40 AS mi40,I.invoice_no as invoice_No,I.R_RI40 AS iri40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where MI20 >0 or MI40 >0) t where invoice_no is not null ";
	
	
	/** Gear Charges in Invoice for all containers */
	
	public static String gearChangesinInv=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO, LS.SAILING_DT,LS.POL, LS.POD, OOG20, OOG40, OOG_SLOT_LOSS  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "     SUM( case  when CONTAINER_ID = 43 and  SUR_ID = 'SC0033' then QTY  else 0 end) I_OOG20, "
			+ "     SUM( case  when CONTAINER_ID = 52 and  SUR_ID = 'SC0033' then QTY  else 0 end) I_OOG40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt,  BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.OOG20 AS OOG20,BL.OOG40 AS OOG40,BL.OOG_SLOT_LOSS AS OOGSL, "
			+ "			I.invoice_no as invoice_No,I.I_OOG20 AS IOOG20,I.I_OOG40 AS IOOG40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where ( OOG20 > I_OOG20 or OOG40 > I_OOG40 )) t where invoice_no is not null";
	
	/** Gear Charges in Invoice but not loaded */
	
	public static String gearChangesinInvNotload=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, OOG20, OOG40, OOG_SLOT_LOSS  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "     SUM( case  when CONTAINER_ID = 43 and  SUR_ID = 'SC0033' then QTY  else 0 end) I_OOG20, "
			+ "     SUM( case  when CONTAINER_ID = 52 and  SUR_ID = 'SC0033' then QTY  else 0 end) I_OOG40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.OOG20 AS OOG20,BL.OOG40 AS OOG40,BL.OOG_SLOT_LOSS AS OOGSL, "
			+ "			I.invoice_no as invoice_No ,I.I_OOG20 AS IOOG20,I.I_OOG40 AS IOOG40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where ( OOG20 < I_OOG20 or OOG40 < I_OOG40 )) as aa where invoice_no is not null ";
	
	/**  invoices for GEar Charges for other containers */
	/*public static String invoiceForGearChanges =""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "(  select * from "
			+ "  ( "
			+ "     select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master "
			+ "     where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = 'SC0033' and CONTAINER_ID not in (43,52) "
			+ "  ) "
			+ "  PIVOT (SUM(Qty) FOR CONTAINER_TYPE in ('D20' D20,'D40' D40)) "
			+ ") "
			+ "select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt,BL.POL AS pol, L.vessel,l.voyage,BL.POD AS pod,I.invoice_no as invoice_No,COALESCE(I.D20,0) AS id20,COALESCE(I.D40,0) AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) where invoice_no is not null ";*/
	
	public static String invoiceForGearChanges ="select *  from ( "
			 + "with " 
			 + "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), " 
			 + "I as " 
			 + "( SELECT * FROM crosstab('select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master " 
			 + "where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = ''SC0033'' and CONTAINER_ID not in (43,52)') AS ct(invoice_no character varying, D20 bigint, D40 bigint) "
			 + ")" 
			 + "select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt,BL.POL AS pol, L.vessel,l.voyage,BL.POD AS pod,I.invoice_no as invoice_No,COALESCE(I.D20,0) AS id20,"
			 + "COALESCE(I.D40,0) AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, "
			 + "SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			 + "from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			 + "join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO " 
			 + "left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE " 
			 + "left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) temp where invoice_no is not null ";
	
	/** IMCO THC for all containers **/
	
	public static String imcoForCont =""
			+ "select *  from ("
			+ "with BL as "
			+ "( "
			+ "  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, DI20, DI40, RI20, RI40, MI20, MI40, IMCO_20, IMCO_40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID "
			+ "), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0025' then QTY  else 0 end) I_RI20, "
			+ "      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0025' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol, L.vessel,l.voyage,BL.POD AS pod,BL.DI20 AS di20,BL.DI40 AS di40,BL.RI20 AS ri20,BL.RI40 AS ri40,BL.MI20 AS mi20, BL.MI40 AS mi40,BL.IMCO_20 AS imco20,BL.IMCO_40 AS imco40,I.invoice_no,I.I_RI20 AS iri20,I.I_RI40 AS iri40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where MI20 + MI40 + RI20 + RI40 + DI20 + DI40 + IMCO_20 + IMCO_40 >  I_RI20 + I_RI40 "
			+ "     and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         )) as dd  where invoice_no is not null ";
			
	
	/** Invoiced but not loaded  **/
	
	public static String imcoinInvbtntloaded =""
			+ "select *  from ("
			+ "with BL as "
			+ "( "
			+ "  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, DI20, DI40, RI20, RI40, MI20, MI40, IMCO_20, IMCO_40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID "
			+ "), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0025' then QTY  else 0 end) I_RI20, "
			+ "      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0025' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.DI20 AS di20,BL.DI40 AS di40,BL.RI20 AS ri20,BL.RI40 AS ri40,BL.MI20 AS mi20, BL.MI40 AS mi40,BL.IMCO_20 AS imco20,BL.IMCO_40 AS imco40,I.invoice_no as invoice_No,I.I_RI20 AS iri20,I.I_RI40 AS iri40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where MI20 + MI40 + RI20 + RI40 + DI20 + DI40 + IMCO_20 + IMCO_40 < I_RI20 + I_RI40 "
			+ "     and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         )) as aa where invoice_no is not null ";
	
	/**other containers invoices for IMCO THC **/
	/*
	public static String imcoOthrCont =""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "(  select * from "
			+ "  ( "
			+ "     select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master "
			+ "     where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = 'SC0025' and CONTAINER_ID not in (53,54) "
			+ "  ) "
			+ "  PIVOT (SUM(Qty) FOR CONTAINER_TYPE in ('D20' D20,'D40' D40)) "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,COALESCE(I.D20,0) AS id20,COALESCE(I.D40,0) AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) where invoice_no is not null ";*/
	public static String imcoOthrCont =" select *  from ( "
			 + "with "
			 + "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			 + "I as "
			 + "(   "
			 + "SELECT * FROM crosstab(' select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master " 
			 + "where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = ''SC0025'' and CONTAINER_ID not in (53,54) ') AS ct(invoice_no character varying, D20 bigint, D40 bigint) " 
			 + ") "
			 + "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,COALESCE(I.D20,0) AS id20,COALESCE(I.D40,0) AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt " 
			 + "from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			 + "join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			 + "left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE " 
			 + "left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) temp where invoice_no is not null";
	
	/**OOG THC for all containers **/
	
	public static String oogthcForAllcontainers=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, OOG20, OOG40, OOG_SLOT_LOSS  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "     SUM( case  when CONTAINER_ID = 43 and  SUR_ID = 'SC0026' then QTY  else 0 end) I_OOG20, "
			+ "     SUM( case  when CONTAINER_ID = 52 and  SUR_ID = 'SC0026' then QTY  else 0 end) I_OOG40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt,BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,BL.OOG20 AS OOG20,BL.OOG40 AS OOG40,BL.OOG_SLOT_LOSS AS OOGSL, 	I.invoice_no as invoice_No,I.I_OOG20 AS IOOG20,I.I_OOG40 AS IOOG40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "where ( OOG20 > I_OOG20 or OOG40 > I_OOG40 ) and "
			+ "(POL in (select port_code from port_master where port_ISO_code = 'IQUQR') "
			+ "or POD in (select port_code from port_master where port_ISO_code = 'IQUQR'))) as aa where invoice_no is not null ";
	
	/** other containers invoices for OOG THC **/
	/*
	public static String oogThcOtheCont=""
			+ "select *  from ("
			+ "WITH "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "(  select * from "
			+ "  ( "
			+ "     select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master "
			+ "     where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = 'SC0026' and CONTAINER_ID not in (43,52) "
			+ "  ) "
			+ "  PIVOT (SUM(Qty) FOR CONTAINER_TYPE in ('D20' D20,'D40' D40)) "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,I.D20 AS id20,I.D40 AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) where invoice_no is not null ";
	*/
	
	public static String oogThcOtheCont="select *  from ( "
			+ "WITH "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "SELECT * FROM crosstab(' select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master "
			+ "where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = ''SC0026'' and CONTAINER_ID not in (43,52)') AS ct(invoice_no character varying, D20 bigint, D40 bigint) " 
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,I.D20 AS id20,"
			+ "I.D40 AS id40,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer,"
			+ " PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE ) as aa where invoice_no is not null ";
	/**REEFER THC for all containers in UMQ-14  **/
	
	public static String referForAllCont=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, R20, R40, RI20, RI40  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "    SUM( case  when CONTAINER_ID = 24 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_R20, "
			+ "    SUM( case  when CONTAINER_ID = 26 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_R40, "
			+ "    SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_RI20, "
			+ "    SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod, BL.R20 AS r20, BL.R40 AS r40, BL.RI20 AS ri20, BL.RI40 AS ri40,I.invoice_no as invoice_No,I.I_R20 AS ir20,I.I_R40 AS ir40,I.I_RI20 AS iri20,I.I_RI40 AS iri40, to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "     where ( R20 > I_R20 or R40 > I_R40  or  RI20 > I_RI20 or  RI40 > I_RI40)  and "
			+ "      (POL in (select port_code from port_master where port_ISO_code = 'IQUQR') or POD in (select port_code from port_master where port_ISO_code = 'IQUQR')) and "
			+ "      I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         )) as aa where invoice_no is not null ";
	/** Refer thc invoices but not loaded **/
	
	public static String referThcInvoiceBtNtLoad=""
			+ "select *  from ("
			+ "with "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, R20, R40, RI20, RI40  from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "( "
			+ "   select invoice_no, "
			+ "    SUM( case  when CONTAINER_ID = 24 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_R20, "
			+ "    SUM( case  when CONTAINER_ID = 26 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_R40, "
			+ "    SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_RI20, "
			+ "    SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0027' then QTY  else 0 end) I_RI40 "
			+ "  from invoice_con_dtl  group by invoice_no "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod, BL.R20 AS r20, BL.R40 AS r40, BL.RI20 AS ri20, BL.RI40 AS ri40,I.invoice_no as invoice_No,I.I_R20 AS ir20,I.I_R40 AS ir40,I.I_RI20 AS iri20,I.I_RI40 AS iri40, to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
			+ "         where ( R20 < I_R20 or R40 < I_R40  or  RI20 < I_RI20 or  RI40 < I_RI40)   and "
			+ "      (POL in (select port_code from port_master where port_ISO_code = 'IQUQR') or POD in (select port_code from port_master where port_ISO_code = 'IQUQR')) and "
			+ "      I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
			+ "                          where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES where NIL_VAL = 'NIL') "
			+ "                         )) as aa where invoice_no is not null ";
	/** -- other containers invoices for REFER THC **/
	
/*	public static String othrContainerInvoiceforRefThc=""
			+ "select *  from ("
			+ "WITH "
			+ "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), "
			+ "I as "
			+ "(  select * from "
			+ "  ( "
			+ "     select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master "
			+ "     where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = 'SC0027' and CONTAINER_ID not in (24,26,53,54) "
			+ "  ) "
			+ "  PIVOT (SUM(Qty) FOR CONTAINER_TYPE in ('D20' D20,'D40' D40, 'OOG20' OOG20)) "
			+ ") "
			+ "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,I.D20 AS"
			+ " id20,I.D40 AS id40,I.OOG20 AS ioog20,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , "
			+ "SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName,"
			+ " SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			+ "     from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
			+ "     join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			+ "     left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
			+ "     left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE"
            + "      ) where invoice_no is not null ";*/
	
	public static String othrContainerInvoiceforRefThc="select *  from ( "
			 + "WITH "
			 + "BL as(select BL_NO,LS.SAILING_DT, LS.POL, LS.POD from BILL_OF_LADING_HDR BIL, Loading_summary LS where BIL.LOADING_NO = LS.LOADING_ID), " 
			 + "I as "
			 + "(  "
			 + "SELECT * FROM crosstab('  select INVOICE_NO, CONTAINER_TYPE, Qty from invoice_con_dtl, container_type_master " 
			 + "where CONTAINER_TYPE_ID = CONTAINER_ID and SUR_ID = ''SC0027'' and CONTAINER_ID not in (24,26,53,54) ') "
			 + "AS ct(invoice_no character varying, D20 bigint, D40 bigint, OOG20 bigint) " 
			 + ") "
			 + "select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,I.D20 AS "
			 + "id20,I.D40 AS id40,I.OOG20 AS ioog20,to_char(SI.INVOICE_DT,'dd/MM/yyyy') AS invoiceDt , "
			 + "SI.CUSTOMER, MLO_SHORT_NAME AS customerName, SI.AGENT Payer, PAYER_SHORT_NAME AS payerName, "
			 + "SI.CREATED_BY AS createdBy, to_char(SI.CREATED_DT,'dd/MM/yyyy') AS createdDt "
			 + "from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO " 
			 + "join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
			 + "left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE " 
			 + "left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
            + ") temp where invoice_no is not null ";


	
	/** Refer Imco not billed **/
	
	
	public static String ReferIncoNotBilled= ""
			+ "  select * from (with BL as"
			+ "	("
				+ "	  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, RI20, RI40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID  "
				+ "	),"
				+ "	I as"
				+ "	("
				+ "	   select invoice_no,"  
				+ "	      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0004' then QTY  else 0 end) I_RI20,"
				+ "	      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0004' then QTY  else 0 end) I_RI40 "
				+ "	  from invoice_con_dtl  group by invoice_no"
				+ "	) "
				+ "	select BL.BL_NO AS blNo, bl.SAILING_DT as sailingDt, BL.POL AS pol, SI.INVOICE_DT , SI.CUSTOMER, MLO_SHORT_NAME, SI.AGENT Payer,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,"
		  + "    PAYER_SHORT_NAME, SI.CREATED_BY, SI.CREATED_DT "
					 + "    from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
					 + "    join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
					 + "    left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
					  + "   left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
					+ "where ( RI20 > I_RI20 or RI40 > I_RI40 ) "
					 + "     and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
		           + "    where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES "
		           + "where NIL_VAL = 'NIL'))) as aa where invoice_no is not null";
	/** Refer Imco excess billed **/
	
	public static String ReferIncoExcessBilled= ""
			+ "  select * from (with BL as"
			+ "	("
				+ "	  select BL_NO,LS.SAILING_DT, LS.POL, LS.POD, RI20, RI40 from BILL_OF_LADING_HDR, Loading_summary LS where LOADING_NO = LOADING_ID  "
				+ "	),"
				+ "	I as"
				+ "	("
				+ "	   select invoice_no,"  
				+ "	      SUM( case  when CONTAINER_ID = 53 and  SUR_ID = 'SC0004' then QTY  else 0 end) I_RI20,"
				+ "	      SUM( case  when CONTAINER_ID = 54 and  SUR_ID = 'SC0004' then QTY  else 0 end) I_RI40 "
				+ "	  from invoice_con_dtl  group by invoice_no"
				+ "	) "
				+ "	select BL.BL_NO AS blNo,  bl.SAILING_DT as sailingDt, BL.POL AS pol, SI.INVOICE_DT , SI.CUSTOMER, MLO_SHORT_NAME, SI.AGENT Payer,L.vessel,l.voyage, BL.POD AS pod,I.invoice_no as invoice_No,"
		        + "    PAYER_SHORT_NAME, SI.CREATED_BY, SI.CREATED_DT "
					 + "    from BL join SINGLEINVOICE_BL_DTL L on L.BL_NO = BL.BL_NO join I on L.INVOICE_NO = I.INVOICE_NO "
					 + "    join SINGLEINVOICE_HDR SI on SI.INVOICE_NO = I.INVOICE_NO "
					 + "    left outer join MLO_MASTER M on SI.CUSTOMER = M.ACCT_HEAD_CODE "
					  + "   left outer join PAYER_MASTER P on SI.AGENT = P.ACCT_HEAD_CODE "
					+ "where ( ( RI20 < I_RI20 or RI40 < I_RI40) ) "
					 + "     and I.invoice_no not in ( select invoice_no from  singleinvoice_hdr "
		           + "    where QUOTATION_NO in (select QUOTATION_NO from QUOTATION_CONTAINER_CHARGES "
		           + "where NIL_VAL = 'NIL')))as aa where invoice_no is not null";
	
	

	public static String Consolidated_View = "select audit_info as auditInfo, vessel, voyage , bl_no as blNo, sailingdt as sailingDt,"
		  + " pol,pod,r20,r40,ri20, ri40, oog20,oog40,oog_slot_loss as oogsl,di20,di40,mi20,mi40,"
		  +	" imco_20 as imco20,imco_40 as imco40,invoice_no,"
		  + " refer_r20, refer_r40,refer_ri20,refer_ri40,"
		  + " oog_oog20,oog_oog40,"
		  + " imco_ri20, imco_ri40,"
		  + " gear_oog20,gear_oog40,"
		  +	" imcothc_ri20, imcothc_ri40,"
		  + " oogthc_oog20, oogthc_oog40 ,"
		  + " referthc_r20, referthc_r40,referthc_ri20, referthc_ri40,"
		  + " referimco_ri20, referimco_ri40,"
		  + " referthc_other, gear_other, imcothc_other, oogthc_other,"
		  + " invoicedt, customer, customername, payer,"
		  +  " payername, created_by, createddt as createdDt  from vw_audit_report_consolidated(null, null) where invoice_no is not null";
	
/*	Currently no values*/
	
/*	IMCO Surcharge in Invoice but No IMCO Container
	Gear Charges in Invoice but not loaded
	Invoiced but not loaded 
	other containers invoices for IMCO THC 
	Refer thc invoices but not loaded
	Refer Imco excess billed 
*/
}
