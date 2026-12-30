package com.feedertech.mobileApp;

public class MobileAppQueryUtil {

	public static final String INSERT_EMPLOYEE_DEVICE = "INSERT " + "INTO " + "emp_device(employee_id, device_id) " + "values(?, ?)";

	public static final String UPDATE_EMPLOYEE_DEVICE = "UPDATE " + "emp_device " + "set " + "device_id = ? " + "where " + "employee_id = ?";

	public static final String CHECK_EMPLOYEE_DEVICE_COUNT = "SELECT " + "count(*) " + "from " + "emp_device " + "where " + "employee_id = ?";

	public static final String CHECK_EMPLOYEE_COUNT = "SELECT " + "count(emp_id) " + "from " + "EMPLOYEE_MASTER " + "where " + "emp_id = ?";

	public static final String customerList = "select MLO_CODE id,MLO_SHORT_NAME ||'-'||MLO_NAME as text from MLO_MASTER";

	public static final String GET_SHORT_NAME = "SELECT MLO_SHORT_NAME FROM MLO_MASTER WHERE upper(MLO_CODE)=upper(?)";

	public static final String GET_LAST_INVOICE_DATE = "SELECT to_char(MAX(INVOICE_DT),'DD/MM/YYYY') FROM SINGLEINVOICE_HDR WHERE "
			+ "CUSTOMER IN (SELECT ACCT_HEAD_CODE FROM  MLO_MASTER WHERE upper(MLO_CODE)=upper(?))";

	public static final String GET_TOTAL_TEUS_OF_YEAR = "SELECT  coalesce(sum(NO_OF_TEUS),0)  FROM LOADING_SUMMARY where "
			+ "EXTRACT (year from CREATED_DT) = EXTRACT (year from now()) and upper(mlo)=upper(?)";

	public static final String GET_RANK = " select rnk from ( " + "select rownum as rnk, mlo from (select mlo,sum(no_of_teus) as tot from "
			+ "loading_summary group by mlo order by tot desc))rnktbl where mlo=?";

	public static final String GET_CURRENT_OUTSTANDING = /*
														 * "select  sum(bc_amount-RCD_AMT_USD) as balanceAmt "
														 * +
														 * "from (select gih.invoice_no,(select acct_head_code from mlo_master where mlo_code=gih.customer) customer, "
														 * +
														 * "gih.bc_amount, sum(rcptinvdtl.RCD_AMT_USD) RCD_AMT_USD "
														 * +
														 * "from generalinvoice_hdr gih, Cb_Receipt_Invoice_Dtl rcptinvdtl "
														 * +
														 * "where  invoice_no=invoice group by gih.invoice_no, gih.customer, gih.bc_amount "
														 * +"union " +
														 * "select sih.invoice_no, sih.customer, sih.TOTAL, sum(rcptinvdtl.RCD_AMT_USD) RCD_AMT_USD "
														 * +
														 * "from singleinvoice_hdr sih, Cb_Receipt_Invoice_Dtl rcptinvdtl "
														 * +
														 * "where  invoice_no=invoice group by sih.invoice_no, sih.customer, sih.TOTAL "
														 * +"union " +
														 * "select pih.invoice_no, pih.customer, pih.TOTAL, sum(rcptinvdtl.RCD_AMT_USD) RCD_AMT_USD "
														 * +
														 * "from Phc_Invoice_Hdr pih, Cb_Receipt_Invoice_Dtl rcptinvdtl "
														 * +
														 * "where pih.invoice_no=invoice group by pih.invoice_no, pih.customer, pih.TOTAL) t1 "
														 * +
														 * "where customer in (select acct_head_code from mlo_master where upper(mlo_code)=upper(?))"
														 * ;
														 */
	"select sum(os_amt) from vw_corg_by_sector_dxb('C', ?, ?,  true) where name=get_company(upper(?))";

	public static final String GET_TEUS_RANK = "select * from (select  SAILING_DT,mlo,TEUS,rank() OVER (PARTITION BY SAILING_DT ORDER BY TEUS DESC, mlo) rankteus from ( "
			+ "select sum(TEUS) TEUS,mlo,SAILING_DT from ( " + "select (D20+M20+R20+RI20+IMCO_20+FLEXI_20)+2*(D40+D45+M40+M45+R40+RI40+FLEXI_40+IMCO_40) TEUS,MLO, "
			+ "TO_CHAR(SAILING_DT,'YYYY') SAILING_DT "
			+ "FROM LOADING_SUMMARY ) a group by mlo,SAILING_DT) b  where SAILING_DT=to_char(now(),'YYYY') ) r  where upper(mlo)=upper(?)";

	public static final String GET_MOST_ACTIVE_PORT_PAIR = "select port from ( " + "SELECT pol ||' - ' ||pod port,sum(NO_OF_TEUS) sot FROM LOADING_SUMMARY where "
			+ "EXTRACT (year from CREATED_DT) = EXTRACT (year from now()) " + "and upper(mlo)=upper(?) " + "group by pol,pod order by sot desc) temp1 limit 1 ";

	public static final String GET_QUOTATION_COUNT = "select count(*) from QUOTATION where "
			+ "EXTRACT (year from QUOTATION_DT) = EXTRACT (year from now()) and upper(mlo_id)=upper(?) and ACTIVE='Y'";

	public static final String GET_PAYER_LIST = "select PORT_CODE pol,pod,pm.payer_name from mlo_master_dtl dtl,PAYER_MASTER pm where upper(MLO_CODE)=upper(?) and dtl.payer_id=pm.payer_code";

	public static final String GET_PAYER_ISO_LIST = "select  distinct polmaster.port_iso_code as polIsoCode, podmaster.port_iso_code as podIsoCode,port_payer.payer_name from "
			+ "(select PORT_CODE pol,pod,pm.payer_name from mlo_master_dtl dtl,PAYER_MASTER pm where upper(MLO_CODE)=upper(?) "
			+ "and dtl.payer_id=pm.payer_code) port_payer inner join port_master polmaster on polmaster.port_code=port_payer.pol "
			+ "inner join port_master podmaster on podmaster.port_code=port_payer.pod order by polIsoCode";

	public static final String GET_ADDRESS = "SELECT MLO_ADDRESS || MLO_ADDRESS1 FROM MLO_MASTER WHERE upper(MLO_CODE)=upper(?)";

	public static final String GET_NAME = "SELECT MLO_NAME FROM MLO_MASTER WHERE upper(MLO_CODE)=upper(?)";

	public static final String GET_CATEGORY = "select MLO_CATEGORY as CATEGORY from MLO_MASTER where upper(mlo_code)=upper(?)";

	public static final String PORT_TO_PORT_RATE = "select port,rate from  (SELECT pol ||' - '||pod as port,sum(rate) as rate FROM VW_MIS_SALES_PORT_TO_PORT WHERE MLO_ID=?";

	/*
	 * public static final String GET_MIN_RATE=
	 * "   select distinct a.rate,a.MLO_SHORT_NAME from VW_MIS_SALES_PORT_TO_PORT a "
	 * + " Inner join(" +
	 * " select min(RATE) RATE from VW_MIS_SALES_PORT_TO_PORT WHERE " +
	 * " QUOTATION_DATE >= add_months(TRUNC(SYSDATE) + 1, -3) and pol=? and pod=?) b "
	 * + " on a. rate=b.RATE where rownum=1";
	 * 
	 * public static final String GET_MAX_RATE=
	 * "   select distinct a.rate,a.MLO_SHORT_NAME from VW_MIS_SALES_PORT_TO_PORT a "
	 * + " Inner join(" +
	 * " select max(RATE) RATE from VW_MIS_SALES_PORT_TO_PORT WHERE " +
	 * " QUOTATION_DATE >= add_months(TRUNC(SYSDATE) + 1, -3) and pol=? and pod=?) b "
	 * + " on a. rate=b.RATE where rownum=1";
	 */

	public static final String GET_MIN_RATE = " select rate,MLO_SHORT_NAME from " + "(select  * from VW_MIS_SALES_PORT_TO_PORT  WHERE"
			+ " QUOTATION_DATE >= ((now() + interval '1 day')-interval '3 month') and pol=? and pod=? and RATE>0 " + " order by rate,MLO_SHORT_NAME)as temtbl limit 1 ";

	public static final String GET_MAX_RATE = " select rate,MLO_SHORT_NAME from " + "(select  * from VW_MIS_SALES_PORT_TO_PORT  WHERE"
			+ " QUOTATION_DATE >= ((now() + interval '1 day')-interval '3 month') and pol=? and pod=? and RATE>0 " + " order by rate desc,MLO_SHORT_NAME) t1 limit 1 ";

	public static final String GET_CURRENT_RATE = "select round(avg(rate)) from VW_MIS_SALES_PORT_TO_PORT where MLO_ID=? and pol=? and pod=?";
	
	public static final String GET_CURRENT_JV_RATE = "select round(avg(rate)) from vw_mis_sales_jv_port_to_port where customer=? and pol=? and pod=?";

	public static final String GET_AVG_RATE = "SELECT D20 FROM average_rate_master WHERE POL=? AND POD=? limit 1";

	public static final String GET_PORT_LIST = "select distinct port_code as id,port_code as text from port_master where port_status='Y' order by port_code";

	public static final String GET_PORT_ISO_CODE_LIST = "select distinct port_iso_code as id,port_iso_code as text from port_master where port_status='Y' order by port_iso_code";

	public static final String DELETE_EMP_DEVICE = "delete from emp_device where device_id=?";

	public static final String CHECK_DEVICE_COUNT = "SELECT " + "count(*) " + "from " + "emp_device " + "where " + "device_id = ?";

	public static final String TOTAL_INVOICE_AMOUNT = " select  round(SUM(bc_amount)) invoiceAmount " + "from (select gih.invoice_no, "
			+ "(select acct_head_code from mlo_master where mlo_code=gih.customer) customer, " + "gih.bc_amount from generalinvoice_hdr gih union select sih.invoice_no, "
			+ "sih.customer, sih.TOTAL from singleinvoice_hdr sih union select pih.invoice_no, " + "pih.customer, pih.TOTAL from Phc_Invoice_Hdr pih) t1 "
			+ "where customer in (select acct_head_code from mlo_master where mlo_code=?)";

	public static final String GET_TOT_INVOICE_AMOUNT = "select  SUM(bc_amount) invoiceAmount "
			+ "from (select gih.invoice_no, (select acct_head_code from mlo_master where mlo_code=gih.customer) customer," + "gih.bc_amount from generalinvoice_hdr gih "
			+ "union " + "select sih.invoice_no, sih.customer, sih.TOTAL from singleinvoice_hdr sih " + "union "
			+ "select pih.invoice_no, pih.customer, pih.TOTAL from Phc_Invoice_Hdr pih) t1 "
			+ "where customer in (select acct_head_code from mlo_master where upper(mlo_code)=upper(?))";

	public static final String GET_EMP_ID = "select employee_id from " + "emp_device where " + "device_id=?";

	public static final String INSERT_CUST_COMMENTS = "INSERT INTO " + "MLO_COMMUNICATION_DTL "
			+ "(MLO_COMM_ID,MLO_CODE,CREATED_BY,MLO_MESSAGE,MLO_MEET_CALL_DATE,MLO_NEXT_FOLLOWUP_DATE,MLO_ASSIGNED_TO,PERSON_MET) "
			+ "VALUES(?,?,?,?,now(),to_timestamp(?,'dd/mm/yyyy hh24:mi'),?,?)";

	public static final String SELECT_CUST_COMMENTS = "select " + "CREATED_BY AS employeeId," + "GET_EMPNAME(CREATED_BY) employeeName," + "MLO_MESSAGE AS COMMENTS,"
			+ "to_char(MLO_MEET_CALL_DATE,'dd/mm/yyyy hh24:mi') createdDate," + "to_char(MLO_NEXT_FOLLOWUP_DATE,'dd/mm/yyyy hh24:mi') followUpDate,"
			+ "MLO_ASSIGNED_TO assignedTo," + "GET_EMPNAME(MLO_ASSIGNED_TO) assignedToName,person_met personmet " + " from " + "MLO_COMMUNICATION_DTL where " + "MLO_CODE=? "
			+ "order by MLO_MEET_CALL_DATE desc";

	public static final String GET_MOST_ACTIVE_PORT_ISO_PAIR = "select portisocode from ( " + "select pol_iso_code ||' - ' ||pod_iso_code portisocode,sum(NO_OF_TEUS) sot from( "
			+ "SELECT polmaster.PORT_ISO_CODE pol_iso_code, podmaster.PORT_ISO_CODE pod_iso_code,NO_OF_TEUS FROM LOADING_SUMMARY lsmry "
			+ "inner join port_master polmaster on polmaster.port_code=lsmry.pol " + "inner join port_master podmaster on podmaster.port_code=lsmry.pod where "
			+ "EXTRACT (year from lsmry.CREATED_DT) = EXTRACT (year from now()) and upper(mlo)=upper(?) ) isolsummry "
			+ "group by pol_iso_code,pod_iso_code order by sot desc ) as temptbl limit 1 ";

	public static final String GET_MIN_RATE_BY_ISO = " select rate,MLO_SHORT_NAME from (select  rate,MLO_SHORT_NAME from VW_MIS_SALES_PORT_TO_PORT vspp inner join port_master polmaster on polmaster.port_code=vspp.pol "
			+ "inner join port_master podmaster on podmaster.port_code=vspp.pod   WHERE "
			+ "QUOTATION_DATE >= ((now() + interval '1 day')-interval '3 month') and polmaster.port_iso_code=? and "
			+ "podmaster.port_iso_code=? and RATE>0 "
			+ "order by rate,MLO_SHORT_NAME) tt limit 1";

	public static final String GET_MAX_RATE_BY_ISO = " select rate,MLO_SHORT_NAME from (select  rate,MLO_SHORT_NAME from VW_MIS_SALES_PORT_TO_PORT vspp "
			+ "inner join port_master polmaster on polmaster.port_code=vspp.pol " + "inner join port_master podmaster on podmaster.port_code=vspp.pod   WHERE "
			+ "QUOTATION_DATE >= ((now() + interval '1 day')-interval '3 month') and polmaster.port_iso_code=? and " + "podmaster.port_iso_code=? and RATE>0  "
			+ "order by rate desc,MLO_SHORT_NAME)tt limit 1";

	public static final String GET_CURRENT_RATE_BY_ISO = "  select round(avg(rate)) from VW_MIS_SALES_PORT_TO_PORT vw "
			+ "inner join port_master polmaster on polmaster.port_code=vw.pol " + "inner join port_master podmaster on podmaster.port_code=vw.pod "
			+ "where MLO_ID=? AND polmaster.port_iso_code=? and " + "podmaster.port_iso_code=?";
	
	public static final String GET_CURRENT_JV_RATE_BY_ISO = "  select round(avg(rate)) from vw_mis_sales_jv_port_to_port vw "
			+ "inner join port_master polmaster on polmaster.port_code=vw.pol " + "inner join port_master podmaster on podmaster.port_code=vw.pod "
			+ "where customer=? AND polmaster.port_iso_code=? and " + "podmaster.port_iso_code=?";

	public static final String GET_AVG_BY_RATE = "SELECT D20 FROM average_rate_master  avrg " + "inner join port_master polmaster on polmaster.port_code=avrg.pol "
			+ "inner join port_master podmaster on podmaster.port_code=avrg.pod " + "where  polmaster.port_iso_code=? and " + "podmaster.port_iso_code=? limit 1";

	public static final String SELECT_EMP_LIST = "select emp_id as id,emp_name as text from EMPLOYEE_MASTER where status='Y'";

	public static String GET_MLOCOMMID = "select GET_SEQ(?,5,'MLO_COMM_ID','MLO_COMMUNICATION_DTL') as mloCommId";

	public static final String SELECT_MAX_MLO_COMM_ID = "SELECT MAX(MLO_COMM_ID) FROM MLO_COMMUNICATION_DTL ";

	public static final String INSERT_MLO_COMM_NOTIFICATION = "insert into "
			+ "EMP_MLO_COMM_NOTIFICATION (MLO_COMM_ID,NOTIF_DT,NOTIF_READ_STATUS,NOTIFY_TO,CREATED_ON,CREATED_BY) " + "values(?,to_date(?,'dd/mm/yyyy hh24:mi'),?,?,now(),?)";

	public static final String SELECT_MLO_COMM_NOTIFICATION = "select " + "mlo_notif.MLO_COMM_ID mloCommId," + "MLO.MLO_SHORT_NAME mloShortName,"
			+ "to_char(mlo_notif.NOTIF_DT,'dd/mm/yyyy hh24:mi') notificationDate, " + "mlo_dtl.MLO_MESSAGE as comments," + "mlo_notif.NOTIF_READ_STATUS notificationStatus ,"
			+ "to_char(mlo_notif.NOTIFIED_ON,'dd/mm/yyyy hh24:mi') notifiedOn," + "GET_EMPNAME(mlo_notif.NOTIFY_TO) notifyTo ,"
			+ "to_char(mlo_notif.CREATED_ON,'dd/mm/yyyy hh24:mi') createdOn ," + "GET_EMPNAME(mlo_notif.CREATED_BY) createdBy ,"
			+ "to_char(mlo_notif.READ_ON,'dd/mm/yyyy hh24:mi') readOn," + "GET_EMPNAME(mlo_notif.READ_BY) readBy,person_met personmet "
			+ "from EMP_MLO_COMM_NOTIFICATION mlo_notif " + "inner join MLO_COMMUNICATION_DTL mlo_dtl on " + "MLO_NOTIF.MLO_COMM_ID=MLO_DTL.MLO_COMM_ID "
			+ "inner join  mlo_master mlo on " + "mlo_dtl.MLO_CODE=mlo.mlo_code " + "where NOTIF_DT >=now() and " + "NOTIFY_TO=? and mlo_notif.NOTIF_READ_STATUS='0'";

	public static final String UPDATE_MLO_COMM_NOTIFICATION = "update " + "EMP_MLO_COMM_NOTIFICATION set " + "NOTIF_READ_STATUS=1, " + "NOTIFIED_ON=now()," + "READ_ON=now(),"
			+ "READ_BY=? " + "where NOTIFY_TO=? and MLO_COMM_ID=?";

	public static final String GET_EMP_NAME = "select emp_name from employee_master where emp_id=?";

	public static final String CHECK_IS_AGENT = "select COUNT(emp_id) from employee_master where emp_id=? and login_flag='A'";

	public static final String GET_CASHBANK_AMOUNT_COST = "select to_char(cashbank_receipt_hdr.voucher_dt,'dd/mm/yyyy') lastRemittanceDate"
			+ ",round(cashbank_receipt_hdr.tc_amount,2) lastRemittanceUSDAmount,round(cashbank_receipt_hdr.bc_amount,2) lastRemittanceAmount from cashbank_receipt_dtl"
			+ " inner join cashbank_receipt_hdr on cashbank_receipt_dtl.voucher_no=cashbank_receipt_hdr.voucher_no"
			+ " inner join payer_master on cashbank_receipt_dtl.sub_account_code=acct_head_code"
			+ " inner join mlo_master_dtl on payer_id=payer_code    where upper(mlo_master_dtl.mlo_code) =upper(?) order by voucher_dt desc limit 1";

	public static final String SELECT_CUSTOMER_COMM_DETAIL = "select temp.*,get_Company(customId) custname from (select MLO_MEET_CALL_DATE,MLO_COMM_ID as customCommId,MLO_CODE as customId , 	case when MLO_COMM_MEDIUM = '0' then  'Phone'  	when MLO_COMM_MEDIUM = '1' then 'In Person'	when MLO_COMM_MEDIUM = '2' then 'General Feedback' when MLO_COMM_MEDIUM = '3' then 'Email' else '' end customCommunicate, 	case when MLO_INBOUND_OUTBOUND = '0' then  'In Bound'  	when MLO_INBOUND_OUTBOUND = '1' then 'Out Bound'  else '' end as customBound,MLO_SUBJECT as subject,MLO_MESSAGE as message, to_char(MLO_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,MLO_REFERRAL as referral , to_char(MLO_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,MLO_ASSIGNED_TO as assignedTo ,e.EMP_NAME as assignedName,person_met personmet from MLO_COMMUNICATION_DTL Inner join employee_master e on e.EMP_ID = MLO_COMMUNICATION_DTL.MLO_ASSIGNED_TO   UNION (select MLO_MEET_CALL_DATE,MLO_COMM_ID as customCommId,MLO_CODE as customId , 	case when MLO_COMM_MEDIUM = '0' then  'Phone'  	when MLO_COMM_MEDIUM = '1' then 'In Person'	when MLO_COMM_MEDIUM = '2' then 'General Feedback' when MLO_COMM_MEDIUM = '3' then 'Email' else '' end MLO_COMM_MEDIUM,case when MLO_INBOUND_OUTBOUND = '0' then  'In Bound'  	when MLO_INBOUND_OUTBOUND = '1' then 'Out Bound'  else '' end as customBound,MLO_SUBJECT as subject,MLO_MESSAGE as message, to_char(MLO_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,MLO_REFERRAL as referral , to_char(MLO_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,MLO_ASSIGNED_TO as assignedTo , MLO_ASSIGNED_TO as assignedName,person_met personmet from MLO_COMMUNICATION_DTL    where (mlo_assigned_to is null or mlo_assigned_to='')) ) as temp where 1=1";
	
	public static final String  COMPANY_CODE =" select STRING_AGG(chr(39)||temp||chr(39), ',' order by temp) as category  from "
			+ " ( select distinct company_code as temp from company_user a inner join user_rights_new c on  a.company_user_id=c.company_user_id "+
			" inner join form_property b on b.form_property_id=c.form_property_id  where form_code = ?) t ";

	public static String GET_DISBURSEMENT_INVOICE_LIST= "select distinct d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy from voyage_provi_alloc_draft d left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier where is_approved='D' order by d.invoice_no ";
	
	public static String sAddEmpMaster = "INSERT INTO employee_master(emp_id, emp_name,dt_of_join,dt_of_birth,password,  company_code,designation,dept, "
			+ " contact_no,email_id ,status,login_flag,created_by,created_dt,profile_img,sa_right,basic_pay )"
			+ " VALUES (?,?,now(),now(), ?, ?,'DS073',?,?,?,'Y','A','MobileAPPLE',now(),?,'N',0 )";
	
	public static final String getExtraDetEmp = " select created_by createdBy from employee_master where emp_id=? ";
}
