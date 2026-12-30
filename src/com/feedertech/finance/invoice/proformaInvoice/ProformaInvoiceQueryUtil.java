package com.feedertech.finance.invoice.proformaInvoice;

public class ProformaInvoiceQueryUtil {

	// Issuer (Marsa Ocean / Agent / Marsa Express) is decided by the proforma's creator, same rule as the actual invoice.
	public static final String GET_PROFORMA_ISSUER_PROFILE = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.header_sub_title, p.footer_address, p.footer_telephone, p.footer_fax, "
			+ "p.footer_email, p.website, p.issuer_declaration, p.display_company_code, p.agent_profile "
			+ "from proforma_invoice_hdr h join invoice_issuer_profile p on p.profile_code = "
			+ "get_invoice_issuer_profile(h.created_by) where h.invoice_no = ?";

	// Footer e-mail of the proforma print: the user who created the invoice.
	public static final String GET_INVOICE_CREATOR_EMAIL = "select e.email_id from proforma_invoice_hdr h "
			+ "join employee_master e on e.emp_id = h.created_by where h.invoice_no = ?";

	public final static String UPDATE_MAIL_SENT_INVOICE ="update MAIL_SENT_INVOICE set SENT_DT = now(),error_log='SENT SUCCESS' where MAIL_SENT_ID = ?";
	
	public final static String UPDATE_MAIL_ERROR_INVOICE = "update MAIL_SENT_INVOICE set error_log = ? where MAIL_SENT_ID = ?";


	public final static String INSERT_MAIL_SENT_INVOICE = "insert into MAIL_SENT_INVOICE (MAIL_SENT_ID,INVOICE_NO,SEND_DT,SEND_BY,FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE ) "
			+ " values (?,?,now(),?,?,?,?)";
	public final static String GET_MAIL_SENT_INVOICE_SEQ = " select nextVal('mail_sent_seq') as SEQ_NO";
	
	public static final String PAYER_NAME = "select payer_code as id,payer_name as text from PAYER_MASTER ORDER BY payer_name";
	
	

	public final static String GET_SURCHARGE_NAME = "select SUR_SHORT_NAME from surcharge_master where SUR_CODE = ?";
	public final static String GET_INVOICE_SURCHARGE = "select distinct SUR_ID from proforma_invoice_con_dtl where invoice_no = ? order by SUR_ID ";

	public static String GET_INVOICE_RATE_QTY = "select QTY,RATE,lumpsum_rate from proforma_invoice_con_dtl where invoice_no = ? and container_id = ? and sur_id = ?";

	public static String GET_INVOICE_VIEW_DTL = "select h.invoice_no,h.QUOTATION_NO,bl.book_dtl_id as BL_NO,bl.POL,bl.POD,bl.fpod,h.EXCHANGE_RATE from proforma_invoice_hdr h , "
			+ " proforma_invoice_bl_dtl d, booking_request_detail bl " + "	where d.invoice_no = h.invoice_no and bl.book_dtl_id = d.bl_no and h.invoice_no = ? ";

	public static String GET_INVOICE_HDR = "select  Invoice_no,to_char(Invoice_dt,'YYYYMMDD') InvoiceDate,GET_CUSTOMER_ACCOUNT_NAME(h.customer) customerName"
			+ ",GET_PAYER_ACCOUNT_NAME(h.agent) payerName,currency,Exchange_rate, "
			+ " Total,AmtTotal from proforma_invoice_hdr h"
			+ " where  Invoice_no=?";

	public static String GETInvoiceALL = " select invoice_no,invoicedate,vessel,inv.voyage,blno,quotationno,m.mlo_short_name as customer,p.payer_short_name as payerName,"
			+ "bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont "
			+ "from ( "
			+ "select a.invoice_no,a.quotation_no as quotationno,a.customer,a.agent,TO_CHAR(b.invoice_dt,'DD-MM-YYYY')as invoicedate,b.vessel,b.bl_no as blno,b.voyage,a.created_dt from "
			+ "(select invoice_no,quotation_no,customer,agent,created_dt from proforma_invoice_hdr where si_company_code in "
			+ "(select c.company_code from company_user c, user_rights_new u where user_id = ?  "
			+ "and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725')) a inner join proforma_invoice_bl_dtl b on  a.invoice_no = b.invoice_no)inv  inner join "
			+ "vessel_master c on inv.vessel = c.vessel_code inner join mlo_master m on inv.customer=m.acct_head_code "
			+ "inner join payer_master p on inv.agent=p.acct_head_code  left outer join  bill_of_lading_hdr bl on inv.blno=bl.bl_no ";
	
	public static String GETInvoiceALL_Fltr_PC = " select invoice_no,invoicedate,vessel,inv.voyage,blno,quotationno,m.mlo_short_name as customer,p.payer_short_name as payerName,"
			+ "bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont,si_company_code,payment_country "
			+ "from ( "
			+ "select a.invoice_no,a.quotation_no as quotationno,a.customer,a.agent,TO_CHAR(b.invoice_dt,'DD-MM-YYYY')as invoicedate,b.vessel,b.bl_no as blno,b.voyage,a.created_dt,a.si_company_code,b.payment_country from "
			+ "(select invoice_no,quotation_no,customer,agent,created_dt,si_company_code from proforma_invoice_hdr) a inner join proforma_invoice_bl_dtl b on  a.invoice_no = b.invoice_no)inv  inner join "
			+ "vessel_master c on inv.vessel = c.vessel_code inner join mlo_master m on inv.customer=m.acct_head_code "
			+ "inner join payer_master p on inv.agent=p.acct_head_code  left outer join  bill_of_lading_hdr bl on inv.blno=bl.bl_no ";

	public static String GET_EDI_INVOICE = "select INVOICE_NO,to_char(INVOICE_DT,'yyyy.mm.dd') INVOICEDT, GET_PAYER_ACCOUNT_CODE(AGENT) AGENT,GET_PAYER_ACCOUNT_NAME(AGENT) payershortname, GET_CUSTOMER_ACCOUNT_CODE(CUSTOMER) CUSTOMER,GET_CUSTOMER_ACCOUNT_NAME(CUSTOMER) custshortname, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
			+ "ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,to_char(SAILING_DT,'yyyy.mm.dd') SAILINGDT,container_type,slot,stack_type,port_sequence from INV_CONTNER_EDI_dtl where invoice_no =?";

	public static String getVoyagewithdirslot = "select distinct v.VOYAGE_ID ||case when LEG_DEC='.' or LEG_DEC='01' then '' else upper (substr(trim(sp.LEG_DEC),0,1))end as type from sector_master sm, sector_port sp , voyage v ,bill_of_lading_hdr bl where sm.SECTOR_CODE=sp.SECTOR_ID and v.SECTOR_ID=sm.SECTOR_CODE and bl.voyage= v.VOYAGE_ID and bl.pol=sp.PORT_ID  and bl.VOYAGE=? and bl.pol=?";

	public static String slotEDIdtl = "select  VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE) uppCONTR_TYPE, TYPE, CON_TYPE,dg from SLOT_CONT_EDI_DTLS "
			+ " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=?  and slot=? AND PORT_SEQUENCE=?";

	public static String acctEDImapping = "select SIMATECH_CODE, SIMATECH_NAME, COST_CODE, COST_DESCRIPTION from  ACCT_HEAD_EDI_MAPPING where PAYER_CODE=? and INV_ACCOUNT_CODE=? and CONTAINER_TYPE=? ";

	// public static String
	// GETInvoiceALL="select * from(select
	// a.INVOICE_NO,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as
	// InvoiceDate,c.vessel_name as Vessel, b.voyage from proforma_invoice_hdr
	// a,proforma_invoice_bl_dtl b,vessel_master c where b.vessel = c.vessel_code
	// and a.invoice_no = b.invoice_no order by a.INVOICE_NO desc) where rownum
	// < 100";

	public static String GetInvoiceAddresList = "select  invoiceno,referenceNo, InvoiceDate,slInvLocation,get_company_master_name(slInvLocation) companyName,company_name as officeName,ADDRESS1,ADDRESS2,faxno,officeTelephone,CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser,customerId,taxNo "
			+ " from (select INVOICE_NO as invoiceno,ref_no as referenceNo,TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,case when find_Cosco_loading(INVOICE_NO) >0 then GET_COMPANY_NAME(GET_CUST_GEN_CODE('CTEH0001')) else GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer)) end  customer,vbusiness_associate.company_code,e.emp_name,customer as customerId,coalesce(vbusiness_associate.tax_no,' - ') as taxNo "
			+ "from vbusiness_associate,proforma_invoice_hdr SH, employee_master e where e.emp_id = SH.created_by ) temp where agent = company_code and invoiceno = ? ";

	public static String GetInvoiceAddresListNew = "select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "	company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "	sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol,"
			+ "	(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS "
			+ " from vbusiness_associate,proforma_invoice_hdr SH,proforma_invoice_bl_dtl BLD, booking_request_detail BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code "
			+ " and BLD.invoice_no = SH.invoice_no and BL.book_dtl_id = BLD.BL_NO " + " and QP.quotation_no = SH.QUOTATION_NO "
			+ "	and QP.POL = BL.pol and QP.POD = (case when BL.fpod is not null then BL.FPOD else BL.POD end) and SH.INVOICE_NO = ? "
			+ " union "
			+ "select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol, "
			+ "(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS  "
			+ "from vbusiness_associate,proforma_invoice_hdr SH,proforma_invoice_bl_dtl BLD, booking_request_detail BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code  "
			+ "and BLD.invoice_no = SH.invoice_no and BL.book_dtl_id = BLD.BL_NO    and QP.quotation_no = SH.QUOTATION_NO "
			+ "and QP.POL = BL.pol and BL.mlo='C00167' and (qp.POL = 'AEJE1' or qp.POL = 'AEJE2' or qp.POL = 'AEJE3' or qp.POL = 'AEKLF')AND qp.POT = 'SOBBO' "
			+ "and (qp.POD = 'AEJE1' or qp.POD = 'AEJE2' or qp.POD = 'AEJE3' or qp.POD = 'AEKLF') and SH.INVOICE_NO = ? limit 1";

	//Row wise Tax
	//public static String GetInvoicePrintList = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from VW_PRO_INVOICE_QTY_DESC where invoice_no = ? order by sl_no,sur_id, description, sur_desc";
	
	//Column wise Tax
	public static String GetInvoicePrintList = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd from VW_PRO_INVOICE_QTY_DESC where invoice_no = ? order by sl_no,sur_id, description, sur_desc";

	
	/*public static String GetInvoicePrintList = 
			" select (prefix || postfix) voyageIdwithhdr,accountHead,amountaed,amountusd,pol,pod from (select (((qty::text || '  X  '::text) "+
            " ||description::text) || ' @ USD '::text) prefix,  rate::character varying(5)::text AS postfix,subtitle as voyageIdwithhdr,"
            + " substr(sur_desc,4,length(sur_desc)-7)  as accountHead, local as amountaed , usd  as amountusd , sur_name as surid, "
            + " GET_PORT_ISO(POL) as pol,GET_PORT_ISO(POD) as pod from VW_PRO_INVOICE_QTY_DESC where invoice_no = ? "
            + " group by pol,pod,description,prefix,rate,subtitle,sur_desc,sur_name,local,usd order by   description, sur_desc) t1  ";
	*/
	public static String GetInvoicePrintListLumpSum = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_pro_invoice_qty_lsum where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSum_BRKBLK = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_pro_invoice_qty_lsum_breakbulk where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetBBOInvoicePrintList = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_bbo_pro_invoice_qty_desc where invoice_no = ? order by sur_id, description, sur_desc";

	public static String printInvoice = "select bldtl.VOYAGE, vessel_name as vessel, sector_id as sectorCode, bldtl.bl_no as blno, bldtl.other_bl as otherblno, "
			+ " wo_no as woNo, (case when bl.fpod is not null then bl.fpod else bl.pod end) as podChk, " + " GET_PORT_ISO(bl.pol) as pol, GET_PORT_ISO(bl.pod) as pod, GET_PORT_ISO(bl.fpod) as fpod "
			+ "from proforma_invoice_bl_dtl bldtl, vessel_master vm, "
			+ "voyage, booking_request_detail bl "
			+ "where vm.vessel_code = voyage.vessel_id and voyage.voyage_id = bldtl.voyage and bl.book_dtl_id = bldtl.bl_no "
			+ "and INVOICE_NO = ? order by bl.polseq limit 1";

	// public static String getCompanyAddres =
	// "select LOCATION as locationName,company_name as officeName,c.address as
	// footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail
	// ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4) as invoiceId from
	// proforma_invoice_hdr g, company_master c where
	// g.SI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=?";

	public static String getCompanyAddres = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from proforma_invoice_hdr g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";
	
	public static String getCompanyAddres2 = "select (CASE WHEN g.sI_COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE LOCATION END) as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,(CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'C0001' ELSE 'C0003' END) ELSE c.COMPANY_CODE END) as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from proforma_invoice_hdr g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";

	
	public static String viewBL = "select b.bl_no as billNo,to_char(b.bl_date,'dd/mm/yyyy'),ba.MLO_NAME, "
			+ "b.loading_no,b.shipper_refer as shipperReference,b.agent_name_refer , ba.MLO_NAME ||'  ' || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as shipperDetail,"
			+ "ba.MLO_NAME || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as address,vm.vessel_name as vessel,vm.VESSEL_CODE,b.voyage as voyage,sm.sector_name,GET_PORT_ISO(b.pol) as pol, "
			+ "GET_PORT_ISO(b.pod) as pod, GET_PORT_ISO(b.fpod) as fpod,l.pre_carraige_by as carraige,b.fr_paid_at as paidAt,b.value_of_reciept, "
			+ "b.no_of_bl as noOfBill,b.marks as marks,b.no_of_pkgs as packages,b.description_of_goods as goods, "
			+ "l.total_weight as grossWeight,b.measurement as measurement,l.total_weight as total,b.control_instrs as tempControl, "
			+ "b.freight_and_charges,b.mlo,to_char(l.SAILING_DT,'dd/mm/yyyy') as sailingDate,b.notify_party as notifyParty,b.consignee as consignee,b.BL_TEMPTOTAL,b.BL_TMPVOYAGE,"
			+ "l.shipment "
			+ " from bill_of_lading_hdr b, "
			+ " mlo_master ba,voyage v, vessel_master vm, " + "sector_master sm, LOADING_SUMMARY l where b.mlo = ba.MLO_CODE "
			+ " and v.voyage_id = b.voyage and v.vessel_id = vm.vessel_code and " + "v.sector_id = sm.sector_code";
	/* change */
	public static String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,"
			+ "CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco,"
			+ "REFER as refer,remarks,COALESCE(slot_loss,'') as slotloss FROM INV_Container_dtls where";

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

	public static String getsailing_dt = "SELECT TO_CHAR(SAILING_DT,'DD/MM/YYYY') SAILING_DT FROM LOADING_SUMMARY,BILL_OF_LADING_HDR WHERE LOADING_ID=LOADING_NO AND BL_NO=?";

	public static String quotationquery = "select distinct QUOTATION_NO as id, QUOTATION_NO as text from VW_BL_QT_DTLS_NON_SSF where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND bl_no= ? and MLO_id = ? order by QUOTATION_NO";

	public static String servicequery = "select s.sector_code as id,s.sector_name as text from voyage v,sector_master s where s.sector_code=v.sector_id and v.voyage_id= ?";

	public static String activityquery = "select activity_name as id, activity_name as text from voyage v,activity_master a where "
			+ "v.ACTIVITY_CODE=a.ACTIVITY_CODE AND voyage_ID=?";

	public static String changeBlgetPort = "select pol, pod, pot from BILL_OF_LADING_HDR where bl_no = ?";

	public static String getPayerId = "select actual_payer, slot_ac, mlo from " + "VW_BL_FOR_INVOICE_GEN where bl_no = ?";

	public static String validTill = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') valid_till from VW_BL_QT_DTLS VBL where "
			+ "BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String validTillNonSlot = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') valid_till from VW_BL_QT_DTLS_NON_SSF"
			+ " VBL where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String getPayer = "select company_name from vbusiness_associate where company_code = ?";

	public static String onChangeQuotation = "select MLO_ID, Shipper_id, "
			+ "substr(remarks,0,"
			+ "(case WHEN position('<>' in remarks)=0 THEN length(remarks) ELSE position('<>' in remarks) END)) as rmks from "
			+ "quotation where quotation_no=?";

	public static String getExchangeCurrency = "select v.CURRENCY as amount, round(value::NUMERIC,4) as exchgRate, currency_conver_from,"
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

	public static String getDi20 = "select DI20, DI40, OOG_SLOT_LOSS,mi20,mi40,flexi_20 from LOADING_SUMMARY,bill_of_lading_hdr where "
			+ "loading_no = loading_id and bl_no = ?";
	/* change */
	public static String fetchD20Rate = "select d20,coalesce(slotloss,0) slotloss from quotation_container_charges QC, "
			+ "quotation_port_pair qpp where qc.qpp_id=qpp.QPP_ID and " + "qc.quotation_no=qpp.QUOTATION_NO and qpp.pol=? and qpp.POD=?"
			+ " and surcharge_id='SC0001' and qc.quotation_no = ?";

	public static String getImco = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";

	public static String getImcoThc = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0025'";

	public static String getflexiImco = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0020'";

	public static String getContainerDetails = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges where QUOTATION_NO=? and  SURCHARGE_ID= ?";

	public static String surchargeName = "select sur_name from surcharge_master where sur_code = ?";

	public static String containerQty = "SELECT  LT.CONTAINER_TYPE_ID,LT.QUANTITY as qty, "
			+ "HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.flexi_20 as flexi FROM "
			+ "LOADING_CONTAINER_TYPE LT, LOADING_SUMMARY HDR, BILL_OF_LADING_HDR " + "where  LT.LOADING_ID = HDR.LOADING_ID and "
			+ "HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO AND " + "LT.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO and "
			+ "BILL_OF_LADING_HDR.BL_NO = ? and container_type_id=?";
	/* end */
	public static String quoteCharges = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID  and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";

	public static String blCheck = "select * from proforma_invoice_bl_dtl where BL_NO=?";

	public static String surNo = "select sur_no from surcharge_master where sur_code = ?";

	public static String getAccount = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ?";

	public static String addInvoice = "Insert into proforma_invoice_hdr " + "(invoice_no, invoice_dt, customer, agent, "
			+ "currency, exchange_rate, status, total, amttotal, " + "created_by, created_dt, payment_terms, "
			+ "quotation_no, si_company_code,reason_surcharge) values (?, " + "to_date(?,'MM-DD-YYYY'), ?, ?, " + "?, ?, 'SI', ?, ?, ?, "
			+ "now(), 0, ?, ?,?)";

	public static String addInvoice1 = "insert into proforma_invoice_bl_dtl " + "(invoice_no, invoice_dt,sl_no, bl_no, "
			+ "voyage, vessel, status, payment_country) values (?, to_date(?,'MM-DD-YYYY'), " + "1, ?, ?, ?,'SI', ?)";

	public static String addInvoice2 = "insert into proforma_invoice_con_dtl " + "(invoice_no, container_id, sur_id, qty, rate) values " + "(?, ?, ?, ?, ?)";

	public static String addInvoice3 = "insert into proforma_invoice_dtl " + "(invoice_no, invoice_dt, sl_no, particulars, description, "
			+ "amount_usd, amount) values (?, to_date(?,'MM-DD-YYYY'), " + "?, ?, ?, ?, ?)";

	//public static String addInvoice4 = "update BILL_OF_LADING_HDR set " + "APPROVED_BY='' where BL_NO in(select BL_NO from "
			//+ "proforma_invoice_bl_dtl where invoice_no = ?)";

	//public static String addInvoice5 = "update quotation set approved_by = 'Y' where quotation_no = ?";

	public static final String GET_VESSEL_LIST = "select " + "vessel_code as id," + "vessel_code||'-'||vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where  VESSEL_ACTIVE='Y' " + "order by vessel_name";
	
	public static final String GET_VESSEL_LIST_SIN_USER = "select " + "vessel_code as id," + "vessel_code||'-'||vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where vessel_code in (select distinct vessel_id from voyage where voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))) "
			+ " and VESSEL_ACTIVE='Y' " + "order by vessel_name";
	
	public static final String GET_VESSEL_LIST_MY_USER = "select " + "vessel_code as id," + "vessel_code||'-'||vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where vessel_code in (select distinct vessel_id from voyage where voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))) "
			+ " and VESSEL_ACTIVE='Y' " + "order by vessel_name";


	public static String SEARCH_INVOICE_DTL = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate, c.vessel_name as Vessel, b.voyage, " +
			" b.bl_no as blno,a.quotation_no as quotationNo,m.mlo_short_name as customer,p.payer_short_name as payerName, " +
			" bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont, wo_no woNo from proforma_invoice_hdr a, " +
			" vessel_master c,mlo_master m,payer_master p,proforma_invoice_bl_dtl b left outer join  bill_of_lading_hdr bl on bl.bl_no = b.bl_no inner join loading_summary loadsum on loadsum.loading_id = bl.loading_no " +
			" where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  and m.mlo_code=get_cust_gen_code(a.CUSTOMER) and p.PAYER_CODE=get_payer_gen_code(a.AGENT) " +
			" and a.SI_COMPANY_CODE in (select c.COMPANY_CODE from company_user c, user_rights_new u where user_id = ? " +
			" and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725') ";
	
	public static String SEARCH_INVOICE_DTL_PAYMENT_CNTR = "select *,get_freight_invoice(blno) as freightInvoice from (select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate, c.vessel_name as Vessel, b.voyage, " +
			" b.bl_no as blno,a.quotation_no as quotationNo,m.mlo_short_name as customer,p.payer_short_name as payerName, " +
			" bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont, wo_no woNo,a.ref_no,v.sector_id,case when currency='MYR' then total   end as usdamount,case when currency='MYR' then amttotal   end as myramount from proforma_invoice_hdr a, " +
			" vessel_master c,mlo_master m,payer_master p,proforma_invoice_bl_dtl b left outer join  bill_of_lading_hdr bl on bl.bl_no = b.bl_no inner join loading_summary loadsum on loadsum.loading_id = bl.loading_no " +
			" inner join voyage v on v.voyage_id=loadsum.voyage_id where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  and m.mlo_code=get_cust_gen_code(a.CUSTOMER) and p.PAYER_CODE=get_payer_gen_code(a.AGENT) " +
			"  ";

	public static final String SEARCH_INVOICE_DTLOLD = "select * from(select a.invoice_no ,a.quotation_no as quotationNo, b.bl_no as blno,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate,c.vessel_name as Vessel,"
			+ "b.voyage,m.mlo_short_name as customer,p.payer_short_name as payerName "
			+ "from "
			+ "proforma_invoice_hdr a, proforma_invoice_bl_dtl b,vessel_master c,mlo_master m,payer_master p "
			+ "where "
			+ "b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and m.mlo_code=a.CUSTOMER and p.PAYER_CODE=a.AGENT";

	public static final String GET_CUSTOMER_LIST = "select mlo_code as id,MLO_SHORT_NAME || '-' || mlo_name as text from mlo_master where mlo_code is not null and mlo_short_name is not null order by MLO_SHORT_NAME";

	public static final String containerQtyChangeImco = "SELECT  HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.flexi_20 as flexi  "
			+ "FROM  LOADING_SUMMARY HDR, BILL_OF_LADING_HDR "
			+ "where   HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO "
			+ "AND  BILL_OF_LADING_HDR.BL_NO =?";

	public static String slotmessage_hdr_change = "select distinct surcharge_id,trid from  QUOTATION_CONTAINER_CHARGES QC, quotation_port_pair qpp,surcharge_master sm  where qc.qpp_id=qpp.QPP_ID and qc.SURCHARGE_ID=sm.SUR_CODE  and qc.quotation_no=qpp.QUOTATION_NO  and qpp.pol=? and qpp.POD=? and  qc.quotation_no = ? order by sm.TRID";

	public static String fetchD20RateChange = "select D20,coalesce(slotloss,0) from QUOTATION_CONTAINER_CHARGES qc ,quotation_port_pair qpp where   qc.qpp_id=qpp.QPP_ID and qpp.pol=? and qpp.POD=? and  qc.quotation_no=qpp.QUOTATION_NO    and D20<>0 and surcharge_id='SC0001' and qpp.QUOTATION_NO = ?";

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

	public static final String FILEFORMAT = "select ATTACH_FILE_FORMAT from proforma_invoice_hdr, payer_master where agent=acct_head_code and invoice_no= ? ";
	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code = ?";
	
	public static final String GET_REQUESTED_USER = "select e.email_id||','||e1.email_id ::text  from  proforma_invoice_request r inner join proforma_invoice_bl_dtl b on r.book_dtl_id = b.bl_no inner join employee_master e on  e.emp_id = r.created_by inner join booking_request_detail brd on brd.book_dtl_id=r.book_dtl_id  inner join employee_master e1  on e1.emp_id = brd.created_by where b.invoice_no =  ? limit 1 ";

	public static final String GETPAYERNAME = "select PAYER_SHORT_NAME from payer_master where  payer_code = ?";

	public static final String PRINTINVOICETAXLIST = "select ACCT_HEAD_NAME as invTaxAC ,sum(amount) as invTaxLocal, sum(amount_usd) as invTaxUSD  from proforma_invoice_dtl,account_head_master where particulars=ACCT_HEAD_code  and  particulars  in('L061412','L061404','L061413') and invoice_no =? group by ACCT_HEAD_NAME,ACCT_HEAD_code ORDER BY ACCT_HEAD_code,ACCT_HEAD_NAME ";

	public static final String BLLISTCHECKOLD = "select * from mlo_master where bl_related='Y' AND mlo_name=?";

	public static final String BLLISTCHECK = "select * from payer_master where bl_related='Y' AND PAYER_NAME = ?";

	public static final String SLOTMSG_HDR = "SELECT 	slot_msg_dtl_id slot_dtl_id,vessel_name vessel,VOYAGE_NO voyageId,mlo_name mlo,POL,POD,SAILING_DT sailDate, CONTAINER_NO containerNO,SLOT_SIZE slotsize,STOWAGE stowage,WEIGHT weight,CONTR_TYPE contrType,IMCO imco,REFER refer,remarks remarks FROM INV_Container_dtls where    ";

	public static final String getVoucherNoOnDelete = "select voucher_no from VIEW_inv_link_another_tab where invoice_no=?";

	public static final String updateProInvoiceReqStatus = "update proforma_invoice_request set status = 'P',modified_by = ?, modified_date = now() where book_dtl_id in (select bl_no from proforma_invoice_bl_dtl where invoice_no = ? union select other_bl  from proforma_invoice_bl_dtl where invoice_no =?)";
	
	public static final String deleteRegenInvoicedtl = "delete from proforma_invoice_regen_dtl where invoice_no = ?";

	public static final String deleteInvoice = "delete from proforma_invoice_hdr where invoice_no = ?";

	public static final String deleteInvoice1 = "delete from proforma_invoice_dtl where invoice_no = ?";

	public static final String deleteInvoice3 = "delete from proforma_invoice_con_dtl where invoice_no = ?";

	public static final String deleteInvoice2 = "delete from proforma_invoice_bl_dtl where invoice_no = ?";

	public static final String IndiadubaiRelatedpayer = "select PAYMENT_COUNTRY from proforma_invoice_bl_dtl where invoice_no= ? ";

	public static final String getPayerPaymentCenter = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join proforma_invoice_hdr on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";

	public static final String getinvoiceListUserWise = /*"  select h.invoice_no as invoiceNo,TO_char(h.INVOICE_DT, 'DD/MM/YYYY')  invoiceDate,get_company(get_cust_gen_code(h.Customer)) as mloCode,  "+
			 " get_company(get_payer_gen_code(h.agent)) as actualPayer ,h.CREATED_BY createdBy,b.bl_no as blno,c.pol as pol,c.pod as pod  "
						+ " from proforma_invoice_hdr h inner join  T_COCHIN_INV t on h.invoice_no=t.invoice_no inner join proforma_invoice_bl_dtl b  "
						+ " on h.invoice_no=b.invoice_no inner join bill_of_lading_hdr c on  b.bl_no=c.bl_no   and h.CREATED_BY  =? order by h.invoice_no ";
	*/
			

" select h.invoice_no as invoiceNo,TO_char(h.INVOICE_DT, 'DD/MM/YYYY')  invoiceDate,get_company(get_cust_gen_code(h.Customer)) as mloCode,  "+
 " get_company(get_payer_gen_code(h.agent)) as actualPayer ,h.CREATED_BY createdBy,b.bl_no as blno,c.pol as pol,c.pod as pod    "+
 " from proforma_invoice_hdr h   inner join proforma_invoice_bl_dtl b  on h.invoice_no=b.invoice_no inner join bill_of_lading_hdr c on  "+
  " b.bl_no=c.bl_no   and h.INVOICE_DT::date  >=to_date(?,'dd/mm/yyyy')   ";
  		
	//public static final String deleteTempInvoice = "delete from temp_reverse_inv";
	//public static final String insertTempInvoice = "insert into temp_reverse_inv values (?)";

	public static final String GENERATE_INVOICE_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 8)::int),0)+1)::text,5,'0') invoice_no from proforma_invoice_hdr "
			+ "where invoice_no like ?";
	
	public static final String GENERATE_INVOICE_NO_SINGAPORE = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from proforma_invoice_hdr "
			+ "where ref_no like ?";
	
	public static final String GENERATE_INVOICE_NO_MALAYSIA = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from proforma_invoice_hdr "
			+ "where ref_no like ?";
	
	public static final String GENERATE_SIN_INVOICE_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 6)::int),0)+1)::text,5,'0') invoice_no from proforma_invoice_hdr "
			+ "where invoice_no like ?";

	public static final String SELECT_ALL_IN_RATE = "select q.all_in_rate from proforma_invoice_hdr hdr inner join quotation q on hdr.quotation_no=q.quotation_no     where invoice_no = ?";

	
	
//	public static final String GetInvoicePrintListForAllRate = "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,	 	1 as sl_no from ( "
//			+ " select service_type,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,container_id,(((qty::text || '  X  '::text) 		 	 ||description::text) || ' @ USD '::text) prefix, 		 rate::numeric::character varying(5)::text AS postfix, 		 	 cast(local as numeric) as amountaed ,cast(usd as numeric)  as amountusd , 		 GET_PORT_ISO(POL) as pol,	 	  GET_PORT_ISO(POD) as pod, vat_code as vatcode,case when cast(vat_aed as numeric) > 0 then round(coalesce((cast(local as numeric) * 5) /100,0),2) else coalesce(cast(vat_aed as numeric),0) end as vataed , case when cast(vat_usd as numeric) > 0 then round(coalesce((cast(usd as numeric) * 5) /100,0),2) else coalesce(cast(vat_usd as numeric),0) end   as vatusd 	 		 from (select vw.*,case when service_type = 'Freight Related Service' then 'THC' else vw.acct_head_name end as service_type from vw_pro_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type != 'THC' " 
//			+ " ) t1" 	
//			+ " union " 	
//			+ " select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,2 as sl_no from " 
//			+ " ( "
//			+ " select service_type,'THC' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*,case when service_type = 'Freight Related Service' then 'THC' else vw.acct_head_name end as service_type from vw_pro_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024','40000030')) aa where invoice_no = ? and aa.service_type = 'THC' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead "
//			+ " ) t1 "  
//			+ " union " 
//			+ " select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,3 as sl_no from " 
//			+ " ( "
//			+ " select service_type,service_type as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*, vw.acct_head_name::text as service_type from vw_pro_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code  where vw.sur_no in('40010015','40000024','40000030')) aa where invoice_no = ? and aa.service_type != 'OF' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead "
//			+ " ) t1 "  
//			+ " order by sl_no,service_type ,container_id,amountusd desc ";
	
	public static final String GetInvoicePrintListForAllRate = "SELECT  'OF'::text AS inditype, 'VOYAGE FREIGHT'::text AS service_type,  'OCEAN FREIGHT'::text AS accountHead, 'VOYAGE FREIGHT'::text AS voyageIdwithhdr, SUM(CAST(local AS numeric)) AS amountaed, SUM(CAST(usd AS numeric)) AS amountusd,  GET_PORT_ISO(MIN(pol)) AS pol, GET_PORT_ISO(MIN(pod)) AS pod,  MAX(vat_code) AS vatcode,  COALESCE(SUM(CAST(vat_aed AS numeric)),0) AS vataed,  COALESCE(SUM(CAST(vat_usd AS numeric)),0) AS vatusd,  MIN(container_id) AS container_id,   1 AS sl_no,  MIN( pol) AS  pol,  MIN( pod) AS  pod FROM vw_pro_invoice_qty_desc_allrate vw INNER JOIN account_head_master ah  ON vw.sur_no = ah.acct_head_code WHERE vw.invoice_no =? ";
	
	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?,?,?,?,?,?,?,?,?,GET_PAYER_ACCOUNT(?),?,?,?,?)";

	public static final String CHECK_BL_RELATED_WITH_PAYER_CODE = "select * from payer_master where bl_related='Y' AND PAYER_CODE = ?";

	public static final String INVOICE_BL_COUNT = "select count(other_bl) from proforma_invoice_bl_dtl where invoice_no =?";

	public static final String SELECT_BBO_POL = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from proforma_invoice_con_dtl dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? and pod='SOBBO' group by port_iso_code) t1";
	
	public static final String SELECT_HAP_POL = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from proforma_invoice_con_dtl dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? group by port_iso_code) t1";

	public static final String SELECT_INV_BILL_NO = "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no from proforma_invoice_bl_dtl where invoice_no =?";

	public static final String SELECT_CREDIT_DAYS = "select credit_days creditDays from proforma_invoice_hdr hdr inner join payer_master pm on hdr.agent=pm.acct_head_code where hdr.invoice_no=?";

	public static final String SELECT_OTHER_BLS = "select other_bl from proforma_invoice_bl_dtl where invoice_no = ?";

	//public static final String DELETE_REVENUE_COMP = "DELETE from revenue_completion_close bc where bl_no =?";
	
	
	public static String GetInvoiceDtl = "select INVOICE_NO as invoiceno, TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer "
			+ "from vbusiness_associate,proforma_invoice_hdr SH where GET_PAYER_GEN_CODE(agent) = company_code and INVOICE_NO = ? ";

	public static String printInvoice2 = "select VOYAGE, vessel_name as vessel , bl_no as blno from proforma_invoice_bl_dtl, vessel_master, voyage where vessel_code = vessel_id and voyage_id = voyage and INVOICE_NO = ?";
	
	public static String GetInvoicePrintReverse = "select  '' as voyageIdwithhdr,ah.ACCT_HEAD_NAME  as accountHead,AMOUNT as amountaed , " +
			" AMOUNT_USD  as amountusd , '' as surid, '' as pol, '' as pod " +
			" from proforma_invoice_dtl s, account_head_master ah where ah.ACCT_HEAD_CODE = s.PARTICULARS and invoice_no = ? order by ah.ACCT_HEAD_CODE";

	public static String SELECT_CUSTOMER_INVOICE_DTL = "select  h.Invoice_no,to_char(h.Invoice_dt,'YYYYMMDD') InvoiceDate, "
			+ "h.currency,h.Exchange_rate, h.Total,h.AmtTotal , e.emp_name as customerName, d.dept_name as deptName, e.email_id as email, ls.wo_no woNo, "
			+ "ib.voyage, ib.vessel, pl.port_iso_code as pol, pd.port_iso_code as pod, to_char(ls.sailing_dt,'YYYYMMDD') sailingdate, to_char(v.vessel_arrived_harbour,'YYYYMMDD') dischargeDate "
			+ "from proforma_invoice_hdr h "
			+ "inner join employee_master e on e.emp_id = h.created_by "
			+ "inner join department_master d on d.dept_code = e.dept "
			+ "inner join proforma_invoice_bl_dtl ib on ib.invoice_no = h.invoice_no "
			+ "inner join bill_of_lading_hdr bh on bh.bl_no = ib.bl_no "
			+ "inner join port_master pl on pl.port_code = bh.pol "
			+ "inner join port_master pd on pd.port_code = bh.pod "
			+ "inner join loading_summary ls on ls.loading_id = bh.loading_no "
			+ "inner join booking_request_detail brd on brd.book_dtl_id = ls.book_dtl_id "
			+ "left join vessel_arrival_hdr v on v.voyage_id = ib.voyage and v.to_port = bh.pol and v.port_sequence = ls.port_sequence "
			+ "where  h.invoice_no = ? limit 1";
			
	public static String SELECT_CONTAINER_DETAILS = "select * from invoice_slot_details(?) where 1=1";
	
	public static String getContainerCharges(boolean isDimco, boolean isOog){
		String SELECT_CONTAINER_CHARGES = "select  container_id::text,    sum(rate) rate, 'FRT' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id  in ('SC0001','SC0003') group by container_id   ";//and container_id = :containerTypeId
		//		+ " UNION "
			//	+ " select container_id::text, sum(rate) rate, 'FRT' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id  in ('SC0001','SC0003') group by container_id ";
		if(isOog){
			SELECT_CONTAINER_CHARGES += " UNION "
					+ " select container_id::text, rate*(select coalesce(slot_loss,'0')::numeric from slot_msg_dtl  where container_no  =:containerNo and slot_msg_dtl_id  =:slot_msg_dtl_id), 'OOG' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = (select container_type_id from container_type_master where container_type ='D20')  and sur_id = 'SC0006' ";
		}
		if(!isDimco){
			SELECT_CONTAINER_CHARGES += "UNION "
					+ " select container_id::text, rate, 'BAF' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id = 'SC0011' "
					+ " union "
					+ " select container_id::text, sum(rate) as rate, 'OTH' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id not in ('SC0006','SC0001','SC0003','SC0011','SC0002','SC0025') group by container_id ";	
		}else{
			SELECT_CONTAINER_CHARGES += "UNION "
					+ " select container_id::text, rate, 'DGS' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id = 'SC0002' "
			   		+ " UNION "
					+ " select container_id::text, rate, 'BAF' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id = 'SC0011' "
					+ " union "
					+ " select container_id::text, sum(rate) as rate, 'OTH' as curType from proforma_invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id not in ('SC0006','SC0001','SC0003','SC0011','SC0002','SC0014')  group by container_id ";
		}
		
	
		return SELECT_CONTAINER_CHARGES;
	}
	
	
	public static final String getPayerCountry = " select payer_country_id from payer_master inner join proforma_invoice_hdr on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";
	
	public static final String getQuotationPayer = " select terms_of_shipment from quotation_port_pair  where quotation_no in (select quotation_no from proforma_invoice_hdr   where invoice_no=?) limit 1 ";

	public final static String getGST = "select particulars from proforma_invoice_dtl where invoice_no = ? and particulars='10090011'";
	
	public final static String getTax = "select particulars, amount, amount_usd from proforma_invoice_dtl where invoice_no = ? and particulars in ('10090011','10090020','20020011','20020021','20020022','10090022','10090023','10090024','10090025','10090026','10090027','10090028','20020023','20020024','20020025','20020026')";

	public final static String SELECT_MLO_OF_INVOICE = "select mlo_short_name from mlo_master where mlo_code  in (select mlo from booking_request_detail where book_dtl_id in (select bl_no from proforma_invoice_bl_dtl where invoice_no  =?))";
	
	public final static String GET_SPECIAL_OF_LOADING = "select special from booking_request_detail where book_dtl_id  in (select bl_no from proforma_invoice_bl_dtl where invoice_no=?)";
	
	//print preview 
	
	public static final String GENERATE_INVOICE_PREVIEW_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 6)::int),0)+1)::text,5,'0') invoice_no from proforma_invoice_hdr_draft "
			+ "where invoice_no like ?";
	
	public static final String GENERATE_INVOICE_PREVIEW_NO_SINGAPORE = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from proforma_invoice_hdr_draft "
			+ "where ref_no like ?";
	
	public static final String GENERATE_INVOICE_PREVIEW_NO_MALAYSIA = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from proforma_invoice_hdr_draft "
			+ "where ref_no like ?";
	
	public static final String IndiadubaiRelatedpayerPreview = "select PAYMENT_COUNTRY from proforma_invoice_bl_dtl_draft where invoice_no= ? ";
	
	public static final String getPayerPaymentCenterPreview = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join proforma_invoice_hdr_draft on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";


	public static String GetInvoiceAddresListPreview = "select  invoiceno,referenceNo, InvoiceDate,slInvLocation,get_company_master_name(slInvLocation) companyName,company_name as officeName,ADDRESS1,ADDRESS2,faxno,officeTelephone,CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser,customerId,taxNo "
			+ " from (select INVOICE_NO as invoiceno,ref_no as referenceNo,TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,case when find_Cosco_loading(INVOICE_NO) >0 then GET_COMPANY_NAME(GET_CUST_GEN_CODE('CTEH0001')) else GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer)) end  customer,vbusiness_associate.company_code,e.emp_name,customer as customerId,coalesce(vbusiness_associate.tax_no,' - ') as taxNo "
			+ "from vbusiness_associate,proforma_invoice_hdr_DRAFT SH, employee_master e where e.emp_id = SH.created_by ) temp where agent = company_code and invoiceno = ? ";

	public static final String getPayerCountryPreview = " select payer_country_id from payer_master inner join proforma_invoice_hdr_draft on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";

	public static String printInvoicePreview = "select bldtl.VOYAGE, vessel_name as vessel, sector_id as sectorCode, bldtl.bl_no as blno, wo_no as woNo, (case when bl.fpod is not null then bl.fpod else bl.pod end) as podChk "
			+ "from proforma_invoice_bl_dtl_DRAFT bldtl, vessel_master vm, "
			+ "voyage, Bill_Of_Lading_Hdr bl, loading_summary ls "
			+ "where vm.vessel_code = voyage.vessel_id and voyage.voyage_id = bldtl.voyage and bl.bl_no = bldtl.bl_no and bl.loading_no = ls.loading_id "
			+ "and INVOICE_NO = ? order by ls.port_sequence limit 1";
	
	public static String getCompanyAddresPreview = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from proforma_invoice_hdr_DRAFT g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";
	
	public static final String SELECT_ALL_IN_RATE_PREVIEW = "select q.all_in_rate from proforma_invoice_hdr_draft hdr inner join quotation q on hdr.quotation_no=q.quotation_no     where invoice_no = ?";

	public static final String INVOICE_BL_COUNT_PREVIEW = "select count(other_bl) from proforma_invoice_bl_dtl_draft where invoice_no =?";
	
	public final static String SELECT_MLO_OF_INVOICE_PREVIEW = "select mlo_short_name from mlo_master where mlo_code  in(select mlo from bill_of_lading_hdr where bl_no in(select bl_no from proforma_invoice_bl_dtl_draft where invoice_no  =?))";

	public final static String GET_SPECIAL_OF_LOADING_PREVIEW = "select special from loading_summary where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  in(select bl_no from proforma_invoice_bl_dtl_draft where invoice_no=?))";

	
	public static final String SELECT_BBO_POL_PREVIEW = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from proforma_invoice_con_dtl_draft dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? and pod='SOBBO' group by port_iso_code) t1";
	
	public static final String SELECT_HAP_POL_PREVIEW = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from proforma_invoice_con_dtl_draft dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? group by port_iso_code) t1";
	
	public static final String SELECT_CREDIT_DAYS_PREVIEW = "select credit_days creditDays from proforma_invoice_hdr_DRAFT hdr inner join payer_master pm on hdr.agent=pm.acct_head_code where hdr.invoice_no=?";

	public static final String SELECT_INV_BILL_NO_PREVIEW = "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no from proforma_invoice_bl_dtl_draft where invoice_no =?";

	public static String GetInvoicePrintListPreview = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd from vw_invoice_preview_qty_desc where invoice_no = ? order by sl_no,sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSumPreview = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_invoice_preview_qty_lsum where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSum_BRKBLKPreview = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_invoice_preview_qty_lsum_breakbulk where invoice_no = ? order by sur_id, description, sur_desc";

	public static final String GetInvoicePrintListForAllRatePreview = "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,	 "
			+ "	1 as sl_no from (select service_type,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,container_id,(((qty::text || '  X  '::text) 		 "
	+ "	 ||description::text) || ' @ USD '::text) prefix, 		 rate::numeric::character varying(5)::text AS postfix, 		 "
	 	+ "	 cast(local as numeric) as amountaed ,cast(usd as numeric)  as amountusd , 		 GET_PORT_ISO(POL) as pol,	 "
	 	+ "	  GET_PORT_ISO(POD) as pod, vat_code as vatcode,case when cast(vat_aed as numeric) > 0 then round(coalesce((cast(local as numeric) * 5) /100,0),2) else coalesce(cast(vat_aed as numeric),0) end as vataed , case when cast(vat_usd as numeric) > 0 then round(coalesce((cast(usd as numeric) * 5) /100,0),2) else coalesce(cast(vat_usd as numeric),0) end   as vatusd 	 "
			+ "		 from (select vw.*,case when service_type = 'Freight Service' then 'OF' else 'THC' end as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type = 'OF' ) t1 "
			+ "	union "
			+ "	select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,2 as sl_no from (select service_type,'THC' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 "
			+ "sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		"
			+ " from (select vw.*,case when service_type = 'Freight Service' then 'OF' else 'THC' end as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type = 'THC' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1 "
			+ " union "
			+ "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,3 as sl_no from (select service_type,'PHC AT UMMQASR' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		"
			+ " sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*, 'PHC'::text as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code "
			+ " where vw.sur_no in('40010015')) aa where invoice_no = ? and aa.service_type != 'OF' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1  "
			+ "union "
			+ "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,4 as sl_no from (select service_type,'EMPTY MONITORING FEE' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		"
			+ " GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*, 'MT CONTAINER MONITORING FEE'::text as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no in('40000024')) aa where invoice_no = ? and aa.service_type!= 'OF' "
			+ "group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1 order by sl_no,service_type ,container_id,amountusd desc";
	
	public final static String GET_ref_count = "select count(ref_no) from proforma_invoice_hdr where invoice_no =? and ref_no is not null and ref_no !=''";
	
	
	public static final String GET_BOOKING_ID = "select bl_no from proforma_invoice_bl_dtl where invoice_no= ? ";
	
	
	public final static String INSERT_DELETED_PROFORMA_DTL = "INSERT INTO proforma_invoice_delete_dtl VALUES (?,now(),?,?,?,?)";
	
	
	
	public static final String INSERT_Invoice_DA = "INSERT INTO proforma_invoice_hdr_da select * from proforma_invoice_hdr where invoice_no = ?";

	public static final String INSERT_Invoice1_DA = "INSERT INTO proforma_invoice_dtl_da select * from proforma_invoice_dtl where invoice_no = ?";

	public static final String INSERT_Invoice2_DA = "INSERT INTO proforma_invoice_bl_dtl_da select * from proforma_invoice_bl_dtl where invoice_no = ?";

	public static final String INSERT_Invoice3_DA = "INSERT INTO proforma_invoice_con_dtl_da select * from proforma_invoice_con_dtl where invoice_no = ?";

	

}
