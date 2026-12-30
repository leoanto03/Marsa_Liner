package com.feedertech.finance.offinvoice;

public class OffInvoiceQueryUtil {

	public final static String GET_SURCHARGE_NAME = "select SUR_SHORT_NAME from surcharge_master where SUR_CODE = ?";
	public final static String GET_INVOICE_SURCHARGE = "select distinct SUR_ID from invoice_con_dtl where invoice_no = ? order by SUR_ID ";

	public static String GET_INVOICE_RATE_QTY = "select QTY,RATE from invoice_con_dtl where invoice_no = ? and container_id = ? and sur_id = ?";

	public static String GET_INVOICE_VIEW_DTL = "select h.invoice_no,h.QUOTATION_NO,bl.BL_NO,bl.POL,bl.POD,bl.fpod,h.EXCHANGE_RATE from singleinvoice_hdr h , "
			+ " singleinvoice_bl_dtl d, bill_of_lading_hdr bl " + "	where d.invoice_no = h.invoice_no and bl.bl_no=d.bl_no and h.invoice_no = ? ";

	public static String GET_INVOICE_HDR = "select  Invoice_no,to_char(Invoice_dt,'YYYYMMDD') InvoiceDate,m.mlo_short_name customerName,a.mlo_short_name payerName,currency,Exchange_rate, "
			+ " Total,AmtTotal from SINGLEINVOICE_HDR h,"
			+ " mlo_master m,mlo_master a where h.customer=m.mlo_code and h.agent=a.mlo_code and  Invoice_no=?";

	public static String GETInvoiceALL = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate,c.vessel_name as Vessel, b.voyage,b.bl_no as blno,a.quotation_no as quotationNo,m.mlo_short_name as customer,p.payer_short_name as payerName from singleinvoice_hdr a, singleinvoice_bl_dtl b,vessel_master c,mlo_master m,payer_master p where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and m.mlo_code=a.CUSTOMER and p.PAYER_CODE=a.AGENT and a.SI_COMPANY_CODE in ('C0001','C0002','C0003','C0004','C0005','C0006') order by a.created_dt desc) where rownum < 1000";

	// public static String
	// GETInvoiceALL="select * from(select
	// a.INVOICE_NO,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as
	// InvoiceDate,c.vessel_name as Vessel, b.voyage from SINGLEINVOICE_HDR
	// a,singleinvoice_bl_dtl b,vessel_master c where b.vessel = c.vessel_code
	// and a.invoice_no = b.invoice_no order by a.INVOICE_NO desc) where rownum
	// < 100";

	public static String GetInvoiceAddresList = "select INVOICE_NO as invoiceno, TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, agent,GET_COMPANY_NAME(customer)  customer "
			+ "from vbusiness_associate,SINGLEINVOICE_HDR SH where agent = company_code and INVOICE_NO = ? ";

	public static String GetInvoiceAddresListNew = "select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "	company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "	sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol,"
			+ "	(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS "
			+ " from vbusiness_associate,SINGLEINVOICE_HDR SH,singleinvoice_bl_dtl BLD, bill_of_lading_hdr BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code "
			+ " and BLD.invoice_no = SH.invoice_no and BL.bl_no = BLD.BL_NO " + " and QP.quotation_no = SH.QUOTATION_NO "
			+ "	and QP.POL = BL.pol and QP.POD = (case when BL.fpod is not null then BL.FPOD else BL.POD end) and SH.INVOICE_NO = ? ";

	public static String GetInvoicePrintList = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, POL, POD from VW_INVOICE_QTY_DESC where invoice_no = ? order by sur_id, description, sur_desc";

	public static String printInvoice = "select VOYAGE, vessel_name as vessel , bl_no as blno from SINGLEINVOICE_BL_DTL, vessel_master, voyage where vessel_code = vessel_id and voyage_id = voyage and INVOICE_NO = ?";

	// public static String getCompanyAddres =
	// "select LOCATION as locationName,company_name as officeName,c.address as
	// footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail
	// ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4) as invoiceId from
	// singleinvoice_HDR g, company_master c where
	// g.SI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=?";

	public static String getCompanyAddres = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from singleinvoice_HDR g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";

	public static String viewBL = "select b.bl_no as billNo,to_char(b.bl_date,'dd/mm/yyyy'),ba.MLO_NAME, "
			+ "b.loading_no,b.shipper_refer as shipperReference,b.agent_name_refer , ba.MLO_NAME || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as address,"
			+ "ba.MLO_NAME || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as address,vm.vessel_name as vessel,vm.VESSEL_CODE,b.voyage as voyage,sm.sector_name,b.pol as pol, "
			+ "b.pod as pod,l.pre_carraige_by as carraige,b.fr_paid_at as paidAt,b.value_of_reciept, "
			+ "b.no_of_bl as noOfBill,b.marks as marks,b.no_of_pkgs as packages,b.description_of_goods as goods, "
			+ "b.gross_weight as grossWeight,b.measurement as measurement,l.total_weight as total,b.control_instrs as tempControl, "
			+ "b.freight_and_charges,b.mlo,to_char(l.SAILING_DT,'dd/mm/yyyy') as sailingDate,b.notify_party as notifyParty,b.consignee as consignee,b.BL_TEMPTOTAL,b.BL_TMPVOYAGE from bill_of_lading_hdr b, "
			+ " mlo_master ba,voyage v, vessel_master vm, " + "sector_master sm, LOADING_SUMMARY l where b.mlo = ba.MLO_CODE "
			+ " and v.voyage_id = b.voyage and v.vessel_id = vm.vessel_code and " + "v.sector_id = sm.sector_code";
	/* change */
	public static String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,WEIGHT as weight,IMCO as imco,REFER as refer,remarks FROM INV_Container_dtls where";

	public static String companyName = "select company_code as id, Location as text from company_master order by Location";

	public static String vessellistquery = "select vessel_code as id,concat(concat(vessel_name,' - '), vessel_code) as text from vessel_master order by vessel_name";

	public static String getVoyage = "select voyage_id as id, voyage_id as text from voyage where vessel_id = ? order by voyage_id";

	public static String getBlno = "SELECT distinct BL_NO as id, BL_NO as text FROM VW_BL_FOR_INVOICE_GEN where";

	public static String getService = "select sector_id,sector_name from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public static String getPortLt = "select port_Sequence as id, concat(concat(from_port_id,' - '),port_Sequence) as text from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_Sequence";

	public static String mlolistquery = "select distinct mlo_code as id, mlo_name as text from " + "VW_BL_FOR_INVOICE_GEN, mlo_master where "
			+ "MLO = mlo_code";

	public static String slotlistquery = "select distinct Slot_Ac as id ,mlo_name as text from " + "VW_BL_FOR_INVOICE_GEN, mlo_master where "
			+ "Slot_ac = mlo_code";

	public static String blnolistquery = "select distinct(a.bl_no),c.PORT_SEQUENCE,a.pod,a.mlo from VW_BL_FOR_INVOICE_GEN a, bill_of_lading_hdr b,LOADING_SUMMARY c";

	public static String getsailing_dt = "SELECT TO_CHAR(SAILING_DT,'DD/MM/YYYY') FROM LOADING_SUMMARY,BILL_OF_LADING_HDR WHERE LOADING_ID=LOADING_NO AND BL_NO=?";

	public static String quotationquery = "select distinct QUOTATION_NO as id, QUOTATION_NO as text from VW_BL_QT_DTLS_NON_SSF where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND bl_no= ? and MLO_id = ? order by QUOTATION_NO";

	public static String servicequery = "select s.sector_code as id,s.sector_name as text from voyage v,sector_master s where s.sector_code=v.sector_id and v.voyage_id= ?";

	public static String activityquery = "select activity_name as id, activity_name as text from voyage v,activity_master a where "
			+ "v.ACTIVITY_CODE=a.ACTIVITY_CODE AND voyage_ID=?";

	public static String changeBlgetPort = "select pol, pod, pot from BILL_OF_LADING_HDR where bl_no = ?";

	public static String getPayerId = "select actual_payer, slot_ac, mlo from " + "VW_BL_FOR_INVOICE_GEN where bl_no = ?";

	public static String validTill = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') from VBL_QT_DTLS VBL where "
			+ "BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String validTillNonSlot = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') from VW_BL_QT_DTLS_NON_SSF"
			+ " VBL where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String getPayer = "select company_name from vbusiness_associate where company_code = ?";

	public static String onChangeQuotation = "select MLO_ID, Shipper_id, substr(remarks,0,(case WHEN INSTR(remarks,'<>',1,1)=0 THEN length(remarks) ELSE INSTR(remarks,'<>',1,1)-1 END)) as rmks from "
			+ "quotation where quotation_no= ?";

	public static String getExchangeCurrency = "select v.CURRENCY as amount, round(value,3) as exchgRate, currency_conver_from,"
			+ "currency_conver_to from vbusiness_associate v, CURRENCY_MASTER c,exchange_rate_table e"
			+ " where  c.CURRENCY_CODE = v.CURRENCY and c.CURRENCY_CODE=e.CURRENCY and company_code=? AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public static String getContainerType = "select container_type as text from container_type order by container_type_id";

	public static String surcharge = "select distinct surcharge_id,trid from "
			+ "quotation_container_charges QC, quotation_port_pair qpp,surcharge_master sm "
			+ "where qc.qpp_id=qpp.QPP_ID and qc.SURCHARGE_ID=sm.SUR_CODE " + "and qc.quotation_no=qpp.QUOTATION_NO "
			+ "and qpp.pol=? and qpp.POD=? and " + "qc.quotation_no = ? order by sm.TRID";

	public static String checkSlotAvail = " SELECT (CASE WHEN SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) THEN 'GREEN' ELSE 'RED' END ) AS FLAG,SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) as FLS,SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) as SLT "
			+ " FROM VW_FLS_INV_SLOT_COMPARE A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD " + " where A.BL_NO= ? ";

	public static String getDi20 = "select DI20, DI40, OOG_SLOT_LOSS,mi20,mi40,flexi from LOADING_SUMMARY,bill_of_lading_hdr where "
			+ "loading_no = loading_id and bl_no = ?";
	/* change */
	public static String fetchD20Rate = "select rate,nvl(slotloss,0) from quotation_charges QC, "
			+ "quotation_port_pair qpp where qc.qpp_id=qpp.QPP_ID and " + "qc.quotation_no=qpp.QUOTATION_NO and qpp.pol=? and qpp.POD=?"
			+ " and surcharge_id='SC0001' and container_type_id=11 " + "and qc.quotation_no = ?";

	public static String getImco = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";

	public static String getImcoThc = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0090'";

	public static String getflexiImco = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0083'";

	public static String getContainerDetails = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges where QUOTATION_NO=? and  SURCHARGE_ID= ?";

	public static String surchargeName = "select sur_name from surcharge_master where sur_code = ?";

	public static String containerQty = "SELECT  LT.CONTAINER_TYPE_ID,LT.QUANTITY as qty, "
			+ "HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.FLEXI as flexi FROM "
			+ "LOADING_CONTAINER_TYPE LT, LOADING_SUMMARY HDR, BILL_OF_LADING_HDR " + "where  LT.LOADING_ID = HDR.LOADING_ID and "
			+ "HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO AND " + "LT.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO and "
			+ "BILL_OF_LADING_HDR.BL_NO = ? and container_type_id=?";
	/* end */
	public static String quoteCharges = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID  and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";

	public static String blCheck = "select * from singleinvoice_bl_dtl where BL_NO=?";

	public static String surNo = "select sur_no from surcharge_master where sur_code = ?";

	public static String getAccount = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ?";

	public static String addInvoice = "Insert into singleinvoice_hdr " + "(invoice_no, invoice_dt, customer, agent, "
			+ "currency, exchange_rate, status, total, amttotal, " + "created_by, created_dt, payment_terms, "
			+ "quotation_no, si_company_code,reason_surcharge) values (?, " + "to_date(?,'MM-DD-YYYY'), ?, ?, " + "?, ?, 'SI', ?, ?, ?, "
			+ "sysdate, 0, ?, ?,?)";

	public static String addInvoice1 = "insert into singleinvoice_bl_dtl " + "(invoice_no, invoice_dt,sl_no, bl_no, "
			+ "voyage, vessel, status) values (?, to_date(?,'MM-DD-YYYY'), " + "1, ?, ?, ?,'SI')";

	public static String addInvoice2 = "insert into invoice_con_dtl " + "(invoice_no, container_id, sur_id, qty, rate) values " + "(?, ?, ?, ?, ?)";

	public static String addInvoice3 = "insert into singleinvoice_dtl " + "(invoice_no, invoice_dt, sl_no, particulars, description, "
			+ "amount_usd, amount) values (?, to_date(?,'MM-DD-YYYY'), " + "?, ?, ?, ?, ?)";

	public static String addInvoice4 = "update BILL_OF_LADING_HDR set " + "APPROVED_BY='' where BL_NO in(select BL_NO from "
			+ "SINGLEINVOICE_BL_DTL where invoice_no = ?)";

	public static String addInvoice5 = "update quotation set approved_by = 'Y' where quotation_no = ?";

	public static final String GET_VESSEL_LIST = "select " + "vessel_code as id," + "vessel_code || '-' || vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where  VESSEL_ACTIVE='Y' " + "order by vessel_name";

	public static final String SEARCH_INVOICE_DTL = "select * from(select a.invoice_no ,a.quotation_no as quotationNo, b.bl_no as blno,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate,c.vessel_name as Vessel,"
			+ "b.voyage,m.mlo_short_name as customer,p.payer_short_name as payerName "
			+ "from "
			+ "singleinvoice_hdr a, singleinvoice_bl_dtl b,vessel_master c,mlo_master m,payer_master p "
			+ "where "
			+ "b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and m.mlo_code=a.CUSTOMER and p.PAYER_CODE=a.AGENT";

	public static final String GET_CUSTOMER_LIST = "select acct_head_code as id,mlo_short_name ||'-'|| mlo_name as text from mlo_master where mlo_code is not null and mlo_short_name is not null order by text ";

	public static final String containerQtyChangeImco = "SELECT  HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.FLEXI as flexi FROM LOADING_CONTAINER_TYPE LT, LOADING_SUMMARY HDR, BILL_OF_LADING_HDR "
			+ " where  LT.LOADING_ID = HDR.LOADING_ID and HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO AND LT.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO and BILL_OF_LADING_HDR.BL_NO = ?";

	public static String slotmessage_hdr_change = "select distinct surcharge_id,trid from  QUOTATION_CONTAINER_CHARGES QC, quotation_port_pair qpp,surcharge_master sm  where qc.qpp_id=qpp.QPP_ID and qc.SURCHARGE_ID=sm.SUR_CODE  and qc.quotation_no=qpp.QUOTATION_NO  and qpp.pol=? and qpp.POD=? and  qc.quotation_no = ? order by sm.TRID";

	public static String fetchD20RateChange = "select D20,nvl(slotloss,0) from QUOTATION_CONTAINER_CHARGES qc ,quotation_port_pair qpp where   qc.qpp_id=qpp.QPP_ID and qpp.pol=? and qpp.POD=? and  qc.quotation_no=qpp.QUOTATION_NO    and D20<>0 and surcharge_id='SC0001' and qpp.QUOTATION_NO = ?";

	public static String getImcoChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";

	public static String getImcoThcChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0090'";

	public static String getflexiImcoChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0083'";

	public static String containerQtyChange = "SELECT  HDR.M20,HDR.M40,HDR.M45,HDR.D20,HDR.D40,HDR.D45,HDR.R20,HDR.R40,HDR.OOG20,HDR.OOG40,HDR.RI20,HDR.RI40  FROM  loading_summary HDR, BILL_OF_LADING_HDR  where    HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO  and  BILL_OF_LADING_HDR.BL_NO = ? ";

	public static String containerRateChange = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID  and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";

	public static final String FILEFORMAT = "select ATTACH_FILE_FORMAT from singleinvoice_hdr ,mlo_master where agent=mlo_code and invoice_no=?";
	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select MLO_FINANCE_EMAIL from mlo_master where MLO_FINANCE_EMAIL is not null and  mlo_code =?";

	public static final String PRINTINVOICETAXLIST = "select ACCT_HEAD_NAME as invTaxAC ,sum(amount) as invTaxLocal, sum(amount_usd) as invTaxUSD  from singleinvoice_dtl,account_head_master where particulars=ACCT_HEAD_code  and  particulars  in('L061412','L061404','L061413') and invoice_no =? group by ACCT_HEAD_NAME,ACCT_HEAD_code ORDER BY ACCT_HEAD_code,ACCT_HEAD_NAME ";

	public static final String BLLISTCHECK = "select * from mlo_master where bl_related='Y' AND mlo_name=?";

	public static final String SLOTMSG_HDR = "SELECT 	slot_msg_dtl_id slot_dtl_id,vessel_name vessel,VOYAGE_NO voyageId,mlo_name mlo,POL,POD,SAILING_DT sailDate, CONTAINER_NO containerNO,SLOT_SIZE slotsize,STOWAGE stowage,WEIGHT weight,CONTR_TYPE contrType,IMCO imco,REFER refer,remarks remarks FROM INV_Container_dtls where    ";

	public static final String getVoucherNoOnDelete = "select voucher_no from VIEW_inv_link_another_tab where invoice_no=?";

	public static final String deleteGLEntry = "delete from general_ledger where particulars = ?";

	public static final String deleteInvoice = "delete from singleinvoice_hdr where invoice_no = ?";

	public static final String deleteInvoice1 = "delete from singleinvoice_dtl where invoice_no = ?";

	public static final String deleteInvoice3 = "delete from invoice_con_dtl where invoice_no = ?";

	public static final String deleteInvoice2 = "delete from singleinvoice_bl_dtl where invoice_no = ?";

	public static final String IndiadubaiRelatedpayer = "select PAYMENT_COUNTRY from singleinvoice_bl_dtl where invoice_no= ? ";
	public static final String userAccessStatus = "select ACCESS_STATUS from employee_master where emp_id =? ";

	public static final String GET_MISSED_LOADING_CONT_LIST1 = " SELECT con as QTY,LOADING_ID, case when container_type='M20' then '1' "
			+ " when container_type='M40' then '2'"
			+ " when container_type='M45'  then '3'"
			+ " when container_type='D20' then '11' "
			+ " when container_type='D40'  then '14'"
			+ " when container_type='D45' then '20' "
			+ " when container_type='R20'  then '24' "
			+ " when container_type='R40' then '26' "
			+ " when container_type='OOG20'  then '43'"
			+ " when container_type='OOG40' then '52' "
			+ " when container_type='RI20'  then '53' "
			+ " when container_type='RI40' then '54'"
			+ " when container_type='FLEXI_20' then '55'"
			+ " when container_type='FLEXI_40'  then '56'"
			+ " when container_type='IMCO_20' then '57' "
			+ " when container_type='IMCO_40'  then '58'"
			+ " when container_type='DI20' then '11' "
			+ " when container_type='DI40' then '14' "
			+ " when container_type='MI20' then '1' "
			+ " when container_type='MI40'  then '2' "
			+ " when container_type='OOG_SLOT_LOSS'  then '11' "
			+ " end as CONTAINER_TYPE_ID,container_type "
			+ " FROM ( SELECT * FROM loading_summary "
			+ " UNPIVOT (con FOR container_type IN (M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,DI20,DI40,MI20, MI40,OOG_SLOT_LOSS))) ls, "
			+ " BILL_OF_LADING_HDR BIL where BIL.LOADING_NO = LS.LOADING_ID  and  BIL.bl_no=?";
	public static final String GET_MISSED_LOADING_CONT_LIST = "select LOADING_ID,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,DI20,DI40,MI20, MI40,OOG_SLOT_LOSS from "
			+ " loading_summary ls,BILL_OF_LADING_HDR BIL where BIL.LOADING_NO = LS.LOADING_ID  and  BIL.bl_no=?";

}
