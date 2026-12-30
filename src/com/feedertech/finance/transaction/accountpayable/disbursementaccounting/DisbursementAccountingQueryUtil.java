package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

public class DisbursementAccountingQueryUtil {
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_DTL_OPS = "update DISBURSEMENT_ACCOUNTING_DTL set ACCOUNT_HEAD_CODE=?,DESCRIPTION=?,INV_NO=?,REF_ID=?,CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?, "
			+ "AMOUNT_USD=?,TSUBGROUP_CODE=?,DEPARTMENT=?,VESSEL =?,VOYAGE=?,SECTOR =?,SUB_ACCOUNT_CODE =?,EMPLOYEE=?,PORT=?,AGENT=?,LOCATION =?,CUSTOMER=?,SUPPLIER =?,DESIGNATION=?,COMPANY=?, "
			+ "COST_CENTER =?,QUANTITY_GO =?,QUANTITY_FO =?,PORT_SEQUENCE=?,expense_code=?,exp_tc_amount=?,exp_bc_amount=?,tax_tc_amount=?,tax_bc_amount=?,service_tax=?,swachh_bharat_tax=?,krishi_kalyan_tax=?,isTax=?, igst=?, sgst=?, cgst=?, is_inter_state=?,actual_tc_amount=?,remarks=?,actual_bc_amount where  DISBURSEMENT_CODE=? and SERIAL_NO=? and TYPE_OF_EXPENSES=?";

	//final static String GET_VESSEL = "select vessel_code as id,(vessel_code||'-'||vessel_name) as text,gt_nt as grt,net_reg_ton as nrt from vessel_master  where vessel_code not in (select distinct vessel_id from voyage where sector_id in (select distinct sector_code from sector_master where sec_company_code = 'C0028')) order by vessel_name";
	
	final static String GET_VESSEL = "select vessel_code as id,(vessel_code||'-'||vessel_name) as text,gt_nt as grt,net_reg_ton as nrt from vessel_master order by vessel_name";
	
	//final static String GET_VOYAGE = "select voyage_id as id,voyage_id as text from voyage where vessel_id = ? and sector_id in (select distinct sector_code from sector_master where sec_company_code = ?) order by voyage_id";
	
	final static String GET_VOYAGE = "select id,voyage_id as text  from get_da_voyage_list(?,?)";
	
	final static String GET_SECTORCODE ="select SECTOR_CODE as sector from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID=?)";
	final static String GET_DISBURSEMENTACCT_LIST = "select d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME,d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE,"
		+"d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,round(AMOUNT_USD :: numeric,2) AMOUNT_USD,to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear " 
		+" from   disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur " 			  
		+" where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE and d.CREATED_BY like ? and   ur.company_code=d.company_code " 
		+" and ur.form_code = 'F0170' and ur.user_id = ? order by disbursement_code desc";
	
	public static final String CHECK_DISBURSEMENT_ACCT_HDR_VALUE_EDIT = "select ''''||string_agg(disbursement_code,''',''')||''''  as disbursementCode from disbursement_accounting_hdr WHERE disbursement_code not in (select distinct disbursement_code from disbursement_accounting_dtl where coalesce(status,'DS') = 'R') and supplier_code=? and voyage_id=? and port_id=? and port_sequence=?   and year = ? and company_code = ?";

	
	final static String GET_DISBURSEMENTACCT_LIST_BY_VDRCOD = "with dd as (select COALESCE(sum(actual_bc_amount+tax_bc_amount),'0') as amount_usd_dtl,disbursement_code  from disbursement_accounting_dtl group by disbursement_code) "
			+ "	select is_submit as submit,d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME, "
			+ "	d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE, "
			+ "	d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE, "
			+ "	(amount_usd_dtl+d.gst_local_actual) as AMOUNT_USD, "
			+ "	to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear,to_char(d.SUBMITTED_DATE,'dd/mm/yyyy') as SUBMITTED_DATE "
			+ "	from   disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur ,dd "
			+ "	where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE and d.SUPPLIER_CODE  in (select acct_head_code "
			+ "	from vendor_agent_mapping where emp_id = ur.user_id)  and   ur.company_code=d.company_code  and   d.disbursement_code = dd.disbursement_code "
			+ "	and ur.form_code = 'F0170' and ur.user_id =? and d.company_code not in ('C0003') order by disbursement_code desc ";
	
	final static String GET_SUPPLIER_CODE_FOR_AGENT = "select acct_head_code as supplierCode from vendor_agent_mapping where emp_id = ?";

	final static String GET_SUPPLIER_LIST = "select ACCT_HEAD_CODE as id,vendor_name as text,VENDOR_CURR_CODE as currencyCode,CURRENCY_DEFAULT as exchangeRate from vendor_master,currency_master WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type like '%A%' order by  vendor_name ";
	final static String GET_SUPPLIER_FOR_AGENT = "select v.ACCT_HEAD_CODE as id,v.vendor_name as text,v.VENDOR_CURR_CODE as currencyCode,c.CURRENCY_DEFAULT as exchangeRate "
			+ " from vendor_master v,currency_master c,vendor_agent_mapping va "
			+ " WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type  like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE and va.EMP_ID=? order by  vendor_name ";

	final static String GET_CURRENCY_LIST = "select currency_code as id,currency_name as text,currency_default as exchangeRate,currency_conver_from,  currency_conver_to from currency_master order by currency_name";
	final static String GET_EXCHANGE_RATE = "select currency_default,currency_conver_from,"
			+ "currency_conver_to from currency_master where currency_code = ?";
	final static String GET_PORT_LIST = "select  vp.PORT_SEQUENCE||'-'||vp.from_port_id as id,pm.PORT_DESC,  vp.PORT_SEQUENCE||'-'||vp.from_port_id  as text, vp.PORT_SEQUENCE as portSequence from voyage_port vp,port_master pm "
			+ " where voyage_id= ? and pm.PORT_CODE = vp.FROM_PORT_ID and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y')  "
			+ " union select '0-PSA'::text, 'PSA'::text, '0-PSA'::text, 0::bigint  from voyage where sector_id = 'GALEX' and voyage_id= ? order by 4 ";
	/*final static String GET_PORT_LIST = "select  vp.PORT_SEQUENCE||'-'||vp.from_port_id as id,pm.PORT_DESC,  vp.PORT_SEQUENCE||'-'||vp.from_port_id  as text, vp.PORT_SEQUENCE as portSequence from voyage_port vp,port_master pm "
	+ " where voyage_id= ? and pm.PORT_CODE = vp.FROM_PORT_ID order by port_sequence";*/
	final static String GET_DISBURSEMENTACCT_CHARGES_LIST = "   select desc_id as id,exp_desc as text,exp_desc as expensedesc from disbursement_acct_exp_desc where exp_code=? order by exp_desc asc ";
	final static String GET_SUBGROUP_ACCT_HEAD_LIST = "select SUB_GROUP_ACCT_CODE as id,SUB_GROUP_ACCT_NAME as text,GROUP_HEAD_CODE,TYPE as acctType from SUB_GROUP_ACCT_MASTER order by SUB_GROUP_ACCT_NAME asc";
	final static String ExpType = "select EXP_CODE as id,EXP_TYPE_NAME as text from DISBURSEMENT_ACCT_EXP_TYPE order by EXP_TYPE_NAME";
	final static String DESC_ID = "select (CASE WHEN MAX(desc_id) IS NULL THEN 'ED001' ELSE rpad(to_char(rPAD('ED',2)),2) || lpad(to_char(MAX(TO_NUMBER(SUBSTR(desc_id,3))+1)),3,0) END) as desc_Id from DISBURSEMENT_ACCT_EXP_DESC";
	final static String SAVE_EXP_TYPE_DESC = "insert into DISBURSEMENT_ACCT_EXP_DESC(EXP_CODE,EXP_DESC,DESC_ID) values(?,?,?)";
	final static String UPDATE_EXP_TYPE_DESC = "update DISBURSEMENT_ACCT_EXP_DESC set EXP_DESC=? where DESC_ID=?";
	final static String DELETE_EXP_TYPE_DESC = "delete from DISBURSEMENT_ACCT_EXP_DESC where desc_id=?";
	final static String ExTypeList = "select a.exp_code as extype,b.exp_type_name as extypename,a.exp_desc as exdesc,a.desc_id as exdesccode from disbursement_acct_exp_desc a inner join disbursement_acct_exp_type b on a.exp_code = b.exp_code order by a.desc_id desc";
	final static String EXPENSE_TYPE_LIST = "select exp_code as id, exp_type_name as text from disbursement_acct_exp_type where exp_type_name not in('TRANSPORTATION CHARGES') order by id";
	final static String BUSSINERSS_ACCT_HEAD = "select acct_head_code as id,company_name as text from vbusiness_associate order by company_name";

	final static String EMPLOYEE_ACCT_HEAD = "select acct_head_code as id,emp_name as text from employee_master where acct_head_code is not null order by emp_name";

	final static String GENERAL_ACCT_HEAD = "select acct_head_code as id,acct_head_name as text from account_head_master where acct_head_code is not null order by acct_head_name";

	final static String VESSEL_ACCT_HEAD = "select acct_head_code as id,vessel_name as text from vessel_master where acct_head_code is not null order by vessel_name";

	final static String SLOT_ACC = "select mlo_code as id,mlo_name as text,mlo_short_name from mlo_master where SLOT_TYPE='Y'";

	final static String SAVE_DISBURSEMENT_ACCT_HDR = "insert into disbursement_accounting_hdr " + "values(?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,"
			+ "to_date(?,'dd/mm/yyyy'),?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?," + "to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,"
			+ "now(),?,null,null,null,null,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,null,?,null,null,null,?)";
//	final static String SAVE_DISBURSEMENT_ACCT_HDR = "insert into disbursement_accounting_hdr " + "values(?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,"
//			+ "to_date(?,'dd/mm/yyyy'),?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?," + "to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,"
//			+ "now(),?,null,null,null,null,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,null,?)";
	final static String SAVE_DISBURSEMENT_ACCT_DTL = "insert into disbursement_accounting_dtl(DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,"
			+ "AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER ,DESIGNATION,COMPANY,"
			+ "COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,expense_code,exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax, igst, sgst, cgst, is_inter_state,remarks,actual_tc_amount,actual_bc_amount,istax ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	final static String SAVE_DISBURSEMENT_ACCT_DTL_INTAX = "insert into disbursement_accounting_dtl(DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,"
			+ "AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER ,DESIGNATION,COMPANY,"
			+ "COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,expense_code,exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax,isTax, igst, sgst, cgst, is_inter_state,remarks,actual_tc_amount,actual_bc_amount , auto_flag ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? , ?)";

	final static String SAVE_DISBURSEMENT_ACCT_DTL_POSTPONED = "insert into disbursement_accounting_dtl_postponed(DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,"
			+ "AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER ,DESIGNATION,COMPANY,"
			+ "COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,expense_code,exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax,isTax, igst, sgst, cgst, is_inter_state,remarks,actual_tc_amount,actual_bc_amount , auto_flag ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? , ?)";
	
	final static String UPDATE_DISBURSEMENT_ACCT_HDR = "update DISBURSEMENT_ACCOUNTING_HDR set DISBURSEMENT_DATE=to_date(?,'dd/mm/yyyy'),SUPPLIER_CODE=?,VESSEL_CODE=?,VOYAGE_ID=?,PORT_ID=?,AGENT_CODE=?,DISBURSEMENT_MODE=?,"
			+ "PARTY_INVOICE_NO=?,PARTY_INVOICE_DATE=to_date(?,'dd/mm/yyyy'),PURCHASE_NO=?,DUE_DATE=to_date(?,'dd/mm/yyyy'),CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?,AMOUNT_USD=?,DESCRIPTION=?,"
			+ "VESSEL_ARRIVAL_DATE=to_date(?,'dd/mm/yyyy'),VESSEL_DEPARTURE_DATE=to_date(?,'dd/mm/yyyy'),GRT=?,NRT=?,LOADING_TOTAL_TUES=?,DISCHARGED_TOTAL_TUES=?,"
			+ "MODIFIED_DATE=now(),MODIFIED_BY=?,COMPANY_CODE=?,PORT_SEQUENCE=?,outBoundLaden=?,outBoundEmpty=?,inBoundLaden=?,inBoundEmpty=?,outBoundLaden40=?,outBoundEmpty40=?,inBoundLaden40=?,inBoundEmpty40=?, month=?, year=?,gst = ?,gst_local=?,gst_actual = ?,gst_local_actual = ? where DISBURSEMENT_CODE=?";
	
	final static String DELETE_CRD_EXP ="delete from DISBURSEMENT_ACCOUNTING_DTL  where  DISBURSEMENT_CODE  =? and  type_of_expenses not in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC020','EC021','EC022','EC023','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";
	
	final static String DELETE_OPR_EXP ="delete from DISBURSEMENT_ACCOUNTING_DTL  where  DISBURSEMENT_CODE  =? and  type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC020','EC021','EC022','EC023','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_HDR_FINAL = "update DISBURSEMENT_ACCOUNTING_HDR set IS_POSTPONED=?,DISBURSEMENT_DATE=to_date(?,'dd/mm/yyyy'),SUPPLIER_CODE=?,VESSEL_CODE=?,VOYAGE_ID=?,PORT_ID=?,AGENT_CODE=?,DISBURSEMENT_MODE=?,"
			+ "PARTY_INVOICE_NO=?,PARTY_INVOICE_DATE=to_date(?,'dd/mm/yyyy'),PURCHASE_NO=?,DUE_DATE=to_date(?,'dd/mm/yyyy'),CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?,AMOUNT_USD=?,DESCRIPTION=?,"
			+ "VESSEL_ARRIVAL_DATE=to_date(?,'dd/mm/yyyy'),VESSEL_DEPARTURE_DATE=to_date(?,'dd/mm/yyyy'),GRT=?,NRT=?,LOADING_TOTAL_TUES=?,DISCHARGED_TOTAL_TUES=?,"
			+ "MODIFIED_DATE=now(),MODIFIED_BY=?,COMPANY_CODE=?,PORT_SEQUENCE=?,outBoundLaden=?,outBoundEmpty=?,inBoundLaden=?,inBoundEmpty=?,outBoundLaden40=?,outBoundEmpty40=?,inBoundLaden40=?,inBoundEmpty40=?,is_submit='Submitted' ,gst = ?,gst_local=?,gst_actual = ?,gst_local_actual = ?,submitted_date=now(),multipostpone_flag=? where DISBURSEMENT_CODE=?";
	
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_DTL = "update DISBURSEMENT_ACCOUNTING_DTL set ACCOUNT_HEAD_CODE=?,DESCRIPTION=?,INV_NO=?,REF_ID=?,CURRENCY_CODE=?,EXCHANGE_RATE=?,"
			+ "AMOUNT_LOCAL=?,AMOUNT_USD=?,TYPE_OF_EXPENSES=?,SUBGROUP_CODE=?,DEPARTMENT=?,VESSEL=?,VOYAGE=?,SECTOR=?,SUB_ACCOUNT_CODE=?,"
			+ "EMPLOYEE=?,PORT=?,AGENT=?,LOCATION=?,CUSTOMER=?,SUPPLIER=?,DESIGNATION=?,COMPANY=?,COST_CENTER=?,QUANTITY_GO=?,QUANTITY_FO=?,"
			+ "PORT_SEQUENCE=?,EXPENSE_CODE=?,exp_tc_amount=?,exp_bc_amount=?,tax_tc_amount=?,tax_bc_amount=?,service_tax=?,swachh_bharat_tax=?,"
			+ "krishi_kalyan_tax=?,isTax = ?, igst=?, sgst=?, cgst=?, is_inter_state = ?, status = ?,actual_tc_amount = ? ,actual_bc_amount = ? "
			+ " where DISBURSEMENT_CODE=? and SERIAL_NO=? and EXPENSE_CODE=?";

/*	final static String GENERATE_DISBURSEMENT_CODE = "SELECT (CASE WHEN " + "MAX(disbursement_code) IS NULL THEN 'DC00001'  ELSE "
			+ "rpad(to_char(rPAD('DC',2)),2) ||lpad(to_char(MAX(TO_NUMBER(SUBSTR("
			+ "disbursement_code,4))+1)),5,0) END) as dis_acct_code  FROM disbursement_accounting_hdr";*/
	final static String GENERATE_DISBURSEMENT_CODE = "SELECT CASE WHEN MAX(disbursement_code) IS NULL THEN 'DC00001' ELSE rpad(MAX(disbursement_code),2,'DC')|| "
			+ "			 lpad(cast(cast((SUBSTRING(MAX(disbursement_code),3)) as int)+1 as text),5,'0') END AS dis_acct_code "
			+ "			 FROM disbursement_accounting_hdr";
	
		final static String CHECK_DISBURSEMENT_ACCT_HDR = "select count(*) as ctRow from disbursement_accounting_hdr dah left join disbursement_accounting_dtl dad on dah.disbursement_code = dad.disbursement_code  WHERE supplier_code=? and dah.voyage_id=? and dah.port_id=? and dah.port_sequence=? and dad.expense_code = ?";
		
		final static String CHECK_DISBURSEMENT_ACCT_HDR_NO_SUPPLIER = "select count(*) as ctRow from disbursement_accounting_hdr dah left join disbursement_accounting_dtl dad on dah.disbursement_code = dad.disbursement_code  WHERE dah.voyage_id=? and dah.port_id=? and dah.port_sequence=? and dad.expense_code = ?  and dad.status !='R' ";
	
		final static String CHECK_DISBURSEMENT_ACCT_HDR_Other_company = "select count(*) as ctRow from disbursement_accounting_hdr dah left join disbursement_accounting_dtl dad on dah.disbursement_code = dad.disbursement_code  WHERE supplier_code=? and dah.voyage_id=? and dah.port_id=? and dah.port_sequence=? ";

	final static String GET_COMPANY_CODE = "select COMPANY_CODE from employee_master where emp_id =?";

	/*final static String GET_DISBURSEMENT_ACCT_HDR = "select DISBURSEMENT_CODE,TO_CHAR(DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,hdr.SUPPLIER_CODE,sup.vendor_name,hdr.VESSEL_CODE,v.vessel_name,VOYAGE_ID,PORT_ID,AGENT_CODE,s.mlo_name,DISBURSEMENT_MODE,"
			+ "PARTY_INVOICE_NO,TO_CHAR(PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,PURCHASE_NO,TO_CHAR(DUE_DATE,'dd/mm/yyyy') as DUE_DATE,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,DESCRIPTION,TO_CHAR(VESSEL_ARRIVAL_DATE,'dd/mm/yyyy') as VESSEL_ARRIVAL_DATE,"
			+ "TO_CHAR(VESSEL_DEPARTURE_DATE,'dd/mm/yyyy') as VESSEL_DEPARTURE_DATE,hdr.created_by,emp.emp_name,"
			+ "GRT,NRT,LOADING_TOTAL_TUES,DISCHARGED_TOTAL_TUES,hdr.COMPANY_CODE,c.short_name as company_name,PORT_SEQUENCE,month,year,outBoundLaden,outBoundEmpty,inBoundLaden,inBoundEmpty,outBoundLaden40,outBoundEmpty40,inBoundLaden40,inBoundEmpty40,gst_actual,gst_local_actual,gst,gst_local  from disbursement_accounting_hdr hdr "
			+ " left join vessel_master v on hdr.VESSEL_CODE=v.VESSEL_CODE  "
			+ " left join employee_master emp on hdr.created_by=emp.emp_id"
			+ " left join vendor_master sup on hdr.SUPPLIER_CODE=sup.ACCT_HEAD_CODE "
			+ " left join mlo_master s on hdr.AGENT_CODE=s.mlo_code   left join company_master c on c.company_code=hdr.company_code where DISBURSEMENT_CODE=?";
*/
	

	
	final static String GET_DISBURSEMENT_ACCT_HDR =  "select hdr.DISBURSEMENT_CODE,TO_CHAR(DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,hdr.SUPPLIER_CODE,sup.vendor_name,hdr.VESSEL_CODE, "
			+ "v.vessel_name,VOYAGE_ID,PORT_ID,AGENT_CODE,s.mlo_name,DISBURSEMENT_MODE, "
			+ "PARTY_INVOICE_NO,TO_CHAR(PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,PURCHASE_NO,TO_CHAR(DUE_DATE,'dd/mm/yyyy') as DUE_DATE, "
			+ "hdr.CURRENCY_CODE,hdr.EXCHANGE_RATE,case when hdr.AMOUNT_LOCAL='NAN' or hdr.AMOUNT_LOCAL is  null then 0.00 else hdr.AMOUNT_LOCAL end as AMOUNT_LOCAL,hdr.AMOUNT_USD,hdr.DESCRIPTION,TO_CHAR(VESSEL_ARRIVAL_DATE,'dd/mm/yyyy') as VESSEL_ARRIVAL_DATE, "
			+ "TO_CHAR(VESSEL_DEPARTURE_DATE,'dd/mm/yyyy') as VESSEL_DEPARTURE_DATE,hdr.created_by,emp.emp_name, "
			+ "GRT,NRT,LOADING_TOTAL_TUES,DISCHARGED_TOTAL_TUES,hdr.COMPANY_CODE,c.short_name as company_name,hdr.PORT_SEQUENCE,month, "
			+ "year,outBoundLaden,outBoundEmpty,inBoundLaden,inBoundEmpty,outBoundLaden40,outBoundEmpty40, "
			+ "inBoundLaden40,inBoundEmpty40,gst_actual,gst_local_actual,gst,gst_local,hdr.status,hdr.is_submit, "
			+ "case when (select count(*) "
			+ " from disbursement_accounting_dtl dd "
			+ "where hdr.disbursement_code = dd.disbursement_code and (dd.status='P' or dd.status = '' or dd.status is null))>0 then 'P' else 'A' end as dtlstatus  from disbursement_accounting_hdr hdr "
			+ "left join vessel_master v on hdr.VESSEL_CODE=v.VESSEL_CODE "
			+ "left join employee_master emp on hdr.created_by=emp.emp_id "
			+ "left join vendor_master sup on hdr.SUPPLIER_CODE=sup.ACCT_HEAD_CODE "
			+ "left join mlo_master s on hdr.AGENT_CODE=s.mlo_code "
			+ "left join company_master c on c.company_code=hdr.company_code "
			+ "where hdr.DISBURSEMENT_CODE=?";
	
	/*final static String GET_DISBURSEMENT_ACCT_DTL = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId,"
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType,"
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode,"
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,"
			+ "SUPPLIER as vendorCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+" COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+" COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount"
			+ " from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses  where DISBURSEMENT_CODE=? and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015','EC016','EC017') order by serial_no asc";*/
	
	
	
	
	//COMMENTED BY SUGAND - DA RELATED CHANGES
	/*final static String GET_DISBURSEMENT_ACCT_DTL = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId, "
			+ "CURRENCY_CODE as currency,dtl.EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType, "
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,dtl.VOYAGE as voyageCode,SECTOR as sectorCode, "
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,dtl.PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "SUPPLIER as vendorCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "QUANTITY_FO as quantityFO,dtl.PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+ "COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount, COALESCE(bc_amount,0) as estBcAmt, round(COALESCE(bc_amount*dtl.EXCHANGE_RATE,0),2) as estTcAmt , true as select "
			+ ",round(COALESCE(exp_tc_amount*0.18,0),2) as tcTaxAsp,round(COALESCE(exp_bc_amount*0.18,0),2) as bcTaxAsp from DISBURSEMENT_ACCOUNTING_DTL  dtl "
			+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
			+ "left join port_tariff_charge_amount ptc on ptc.charge_type = dtl.description and ptc.voyage=dtl.voyage and ptc.port=dtl.port "
			+ "and ptc.port_sequence::character varying=dtl.port_sequence "
			+ "where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026') order by serial_no asc";*/
	
	final static String GET_DISBURSEMENT_ACCT_DTL = "select * from da_dtl(?)";
	
	final static String GET_DISBURSEMENT_ACCT_DTL_EXCLUDE_BOX = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId, "
			+ "CURRENCY_CODE as currency,dtl.EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType, "
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,dtl.VOYAGE as voyageCode,SECTOR as sectorCode, "
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,dtl.PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "SUPPLIER as vendorCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "QUANTITY_FO as quantityFO,dtl.PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+ "COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount, COALESCE(bc_amount,0) as estBcAmt, round(COALESCE(bc_amount*dtl.EXCHANGE_RATE,0),2) as estTcAmt , true as select "
			+ ",round(COALESCE(exp_tc_amount*0.18,0),2) as tcTaxAsp,round(COALESCE(exp_bc_amount*0.18,0),2) as bcTaxAsp from DISBURSEMENT_ACCOUNTING_DTL  dtl "
			+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
			+ "left join port_tariff_charge_amount ptc on ptc.charge_type = dtl.description and ptc.voyage=dtl.voyage and ptc.port=dtl.port "
			+ "and ptc.port_sequence::character varying=dtl.port_sequence "
			+ "where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034') and expense_code not in ('ED038') order by serial_no asc";
	
//	final static String GET_DISBURSEMENT_ACCT_DTL1 ="select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID "
//			+ "as refId, "
//			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType, "
//			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode, "
//			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,dtl.PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode, "
//			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
//			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) "
//			+ " as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
//			+ "COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
//			+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,actual_tc_amount "
//			+ "as actualtcAmount,actual_bc_amount as actualbcAmount "
//			+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl "
//			+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
//			+ "left join vw_port_tariff_order t on t.port=dtl.port and trim(t.port_charge_type)=trim(DESCRIPTION) "
//			+ "where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' order by expenseDesc,display_order ";
	
	
	final static String GET_DISBURSEMENT_ACCT_DTL1 ="with t as ("
			+ "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID "
			+ "as refId, "
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType, "
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode, "
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,dtl.PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) "
			+ " as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+ "COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, dtl.status status,actual_tc_amount "
			+ "as actualtcAmount,actual_bc_amount as actualbcAmount,CASE WHEN TYPE_OF_EXPENSES NOT IN ('EC005','EC001') THEN 'TERMINAL/CONTAINER' WHEN et.exp_type_name='AGENCY CHARGES' THEN 'AGENCY CHARGES' WHEN null_or_empty(pct.expense_type)= true THEN 'PORT EXPENSES' ELSE pct.expense_type end as chargeExpType "
			+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl "
			+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
			+ "left join vw_port_tariff_order t on t.port=dtl.port and trim(t.port_charge_type)=trim(DESCRIPTION) "
			+ " left join port_charge_types  pct on pct.charge_name =dtl.description "
			+ "where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' "
			+ " ) "
			+ " select * from t "
			+ " order by CASE chargeExpType WHEN 'AGENCY CHARGES' THEN 1 WHEN 'PORT EXPENSES' THEN 2 WHEN 'TERMINAL/CONTAINER' THEN 3 "
			+ "  ELSE 4 "
			+ " END ";

	final static String GET_CONTAINER_TYPES = "select container_type,container_type_id from " + "container_type order by container_type_id";

	final static String GET_IndianPorts = " select port_code from port_master where country_id ='C0017' and port_code is not null order by port_code ";
	/*
	 * select sum(M20) M20,sum(M40) M40,sum(M45) M45,sum(D20) D20,sum(D40)
	 * D40,sum(D45) D45,sum(R20) R20,sum(R40) R40,sum(OOG20) OOG20, sum(OOG40)
	 * OOG40,sum(RI20) RI20,sum(RI40) RI40,sum(FLEXI_20) FLEXI_20,sum(FLEXI_40)
	 * FLEXI_40,sum(IMCO_20) IMCO_20,sum(IMCO_40) IMCO_40, sum(NO_OF_TEUS)
	 * NO_OF_TEUS from loading_summary where approved_by is not null and
	 * voyage_id ='XPR-0010' and pod ='AEJE1' and slot_code like 'BA1000' and
	 * pod_SEQ=1
	 */
	
	final static String GET_LOADING_CONTAINERS="select 'Loading' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from loading_summary where  voyage_id =? and pol =? and slot_code like ? and subslot like ? and PORT_SEQUENCE::int=? "
			+ "and approved_by is  not null";
	
	final static String GET_DISCHARGE_CONTAINERS="select 'Discharge' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from ( select * from loading_summary where  voyage_id =? and pod =? and slot_code like ? and subslot like ? and pod_SEQ::int=? "
			+ "and approved_by is  not null ";
	
	final static String GET_LOADING_CONTAINERS_SLOTVAR="select 'Loading' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0)+ COALESCE(sum(RI40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from loading_summary where  voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
			+ "and approved_by is  not null and slot_code like ?";
	
	
	final static String GET_LOADING_CONTAINERS_SLOTVAR_GALEX="select 'Loading' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from loading_summary ls inner join voyage v on v.voyage_id = ls.voyage_id  where sector_id ='GALEX' and  ls.voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
			+ "and approved_by is  not null and slot_code like ?";
	
	final static String GET_LOADING_CONTAINERS_SLOTVAR_GALEX_PSA="select 'Loading' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0)+ COALESCE(sum(RI40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from loading_summary ls inner join voyage v on v.voyage_id = ls.voyage_id  where sector_id ='GALEX' and  ls.voyage_id =? and "
			+ "  pol in ('CNSHK','CNHUA','CNTSN','CNNGB','CNXMN','CNDCB','CNTAO','CNSHA','MYPKL','MYPKG','MYKCH','KRPUS','KRKAN','KRINC')  and "
			+ " PORT_SEQUENCE::int in (select port_sequence from  voyage_port where voyage_id = ? and is_next_voyage = 'N') "
			+ "and approved_by is  not null and slot_code like ?";
	
	
	/*final static String GET_LOADING_CONTAINERS_SLOTVAR="select 'Loading' as buttonOperation,voyage_id,get_company_name(mlo) as customer,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
	 + "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
	 + "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
	 + "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
	 + "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
	 + "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
	 + "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
	 + "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
	 + "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
	 + "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss "
	 + "from loading_summary where  voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
	 + "and approved_by is  not null and slot_code like ? group by voyage_id,get_company_name(mlo)";*/
	
	final static String GET_DISCHARGE_CONTAINERS_SLOTVAR="select 'Discharge' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(RI40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from ( select * from loading_summary where  voyage_id =? and pod =? and pod_SEQ::int=? "
			+ "and approved_by is  not null and slot_code like ?";
	
	/*final static String GET_DISCHARGE_CONTAINERS_SLOTVAR="select 'Discharge' as buttonOperation,voyage_id,get_company_name(mlo),COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
	+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
	+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
	+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
	+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
	+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
	+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
	+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
	+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
	+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss "
	+ "from (select * from loading_summary where  voyage_id =? and pod =? and pod_seq::int=? "
	+ "and approved_by is  not null and slot_code like ?";*/
	
	
	/*final static String GET_EXPORT_LOADING_CONTAINERS_SLOTVAR="select 'Load' as buttonOperation,voyage_id voyage,get_company_name(mlo) as customer,COALESCE(MI20,0) MI20,COALESCE(MI40,0) MI40,COALESCE(M20,0) M20, "
			+ "COALESCE(M40,0) M40,COALESCE(M45,0) M45,COALESCE(D20,0) D20,COALESCE(D40,0) D40,COALESCE(D45,0) D45, "
			+ "COALESCE(R20,0) R20,COALESCE(R40,0) R40,COALESCE(OOG20,0) OOG20,COALESCE(OOG40,0) OOG40,COALESCE(RI20,0) RI20, "
			+ "COALESCE(RI40,0) RI40,COALESCE(FLEXI_20,0) flexi20,COALESCE(FLEXI_40,0) flexi40,COALESCE(IMCO_20,0) im20, "
			+ "COALESCE(IMCO_40,0) im40,COALESCE( NO_OF_TEUS,0) as totalTues,COALESCE(OOG_SLOT_LOSS,0) OOG_SLOT_LOSS, "
			+ "COALESCE(MH40,0) MH40,COALESCE(DH40,0) DH40,COALESCE(RH40,0) RH40,COALESCE(DI20,0) DI20,COALESCE(DI40,0) DI40, "
			+ "COALESCE(oog_slot_loss,0) as oogslotLoss "
			+ "from loading_summary where  voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
			+ "and approved_by is  not null and slot_code like ? group by loading_summary.mlo,mi20,mi40,M20,M40,m45,d20,d40,d45,r20,r40,oog20, "
			+ "oog40,ri20,ri40,flexi_20,flexi_40,imco_20,imco_40,no_of_teus,OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,oog_slot_loss ,voyage_id";*/
	
	
	final static String GET_EXPORT_LOADING_CONTAINERS_SLOTVAR="select 'Load' as buttonOperation, voyage_id voyage,get_company_name(mlo) as customer,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
	+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
	+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
	+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
	+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
	+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
	+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
	+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
	+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0) + "
	+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss "
	+ "from loading_summary where  voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
	+ "and approved_by is  not null and slot_code like ? group by voyage_id,get_company_name(mlo) order by get_company_name(mlo)";
	
	final static String GET_EXPORT_DISCHARGE_CONTAINERS_SLOTVAR="select 'Discharge' as buttonOperation,voyage_id voyage,get_company_name(mlo) as customer,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
			+ "COALESCE(sum(M40),0) M40,COALESCE(sum(M45),0) M45,COALESCE(sum(D20),0) D20,COALESCE(sum(D40),0) D40,COALESCE(sum(D45),0) D45, "
			+ "COALESCE(sum(R20),0) R20,COALESCE(sum(R40),0) R40,COALESCE(sum(OOG20),0) OOG20,COALESCE(sum(OOG40),0) OOG40,COALESCE(sum(RI20),0) RI20, "
			+ "COALESCE(sum(RI40),0) RI40,COALESCE(sum(FLEXI_20),0) flexi20,COALESCE(sum(FLEXI_40),0) flexi40,COALESCE(sum(IMCO_20),0) im20, "
			+ "COALESCE(sum(IMCO_40),0) im40,COALESCE( sum(NO_OF_TEUS),0) as totalTues,COALESCE(sum(OOG_SLOT_LOSS),0) OOG_SLOT_LOSS, "
			+ "COALESCE(sum(MH40),0) MH40,COALESCE(sum(DH40),0) DH40,COALESCE(sum(RH40),0) RH40,COALESCE(sum(DI20),0) DI20,COALESCE(sum(DI40),0) DI40, "
			+ "(COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
			+ "+COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)) as total20, "
			+ "( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0)+ "
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from ( select * from loading_summary where  voyage_id =? and pod =? and pod_SEQ::int=? "
			+ "and approved_by is  not null and slot_code like ?";
	
	public static final String GET_MIN_VOYAGE_PORT="select coalesce(min(port_sequence),0) AS port_seq from voyage_port where voyage_id=? and from_port_id=? ";	
	
	final static String GET_LOADING_ID = "select loading_id,no_of_teus from loading_summary where  voyage_id =? and pol =? and slot_code like ? and PORT_SEQUENCE like ? and approved_by is  not null";
	final static String GET_DISCHARGE_ID = "select loading_id,no_of_teus from loading_summary where  voyage_id =? and pod =? and slot_code like ? and pod_SEQ like ? and approved_by is  not null";
	final static String GET_LOADING_CONTAINER_QTY = "select quantity from loading_container_type l," + "container_type c where l.loading_id = ? and "
			+ "c.container_type_id = ? and c.container_type_id = l.container_type_id ";
	public static final String GET_LAST_SERIAL_NO = "select max(SERIAL_NO) as serial_no from DISBURSEMENT_ACCOUNTING_DTL  where DISBURSEMENT_CODE=?";
	
	public static final String DIS_HDR_CHK = "select count(*) from disbursement_accounting_hdr    where disbursement_code =? and voyage_id=? and port_id=? and  port_sequence=? ";
	
	
	public static final String GET_LAST_SERIAL_NO_OP = "select max(SERIAL_NO) as serial_no from DISBURSEMENT_ACCOUNTING_DTL  where  DISBURSEMENT_CODE =? and  type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";
	
	
	public static final String GET_DISBURSEMENT_EXPENSE = "SELECT DESC_ID ,EXP_DESC  FROM  DISBURSEMENT_ACCT_EXP_DESC WHERE DESC_ID=?";
	public static final String UPDATE_DISBURSEMENT_HDR = "update DISBURSEMENT_ACCOUNTING_HDR set status='A',APPROVED_BY=?,APPROVED_DATE=now() where DISBURSEMENT_CODE=?";

	public static final String DELETE_DISBURSEMENT_ACCT_DTL = "delete from DISBURSEMENT_ACCOUNTING_dtl where DISBURSEMENT_CODE=? and SERIAL_NO =?";
	
	public static final String DELETE_DISBURSEMENT_ACCT_DTL_NO_OTHERS = "delete from DISBURSEMENT_ACCOUNTING_dtl where DISBURSEMENT_CODE=? and SERIAL_NO =? and  type_of_expenses in ('EC001','EC005') ";
	
	public static final String DELETE_DISBURSEMENT_ACCT_DTL1 = "delete from DISBURSEMENT_ACCOUNTING_dtl where DISBURSEMENT_CODE=? ";

	public static final String DELETE_DISBURSEMENT_ACCT_HDR = "delete from DISBURSEMENT_ACCOUNTING_HDR where DISBURSEMENT_CODE=?";
	public static final String DELETE_DISBURSEMENT_ACCT_DTL_ALL = "delete from DISBURSEMENT_ACCOUNTING_dtl where DISBURSEMENT_CODE=?";

	public static final String getPortByVoyageId(String portList) {
		if (portList != null) {
			return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? AND from_port_id in(" + portList + ") order by port_sequence";
		} else {
			return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? order by port_sequence";
		}

	}
	
	public static final String GET_SAILING_DATE="select distinct to_char(SAILING_DT,'dd/mm/yyyy') as SAILING_DT from  loading_summary "
				+" where voyage_id =? and pol =?  and PORT_SEQUENCE::int=? and approved_by is  not null";
	
	public static final String GET_ARRIVAL_DATE="select distinct to_char(VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy') as arrivalDate from VESSEL_ARRIVAL_HDR "
				+" where VOYAGE_ID=? and TO_PORT=? and PORT_SEQUENCE::int=?";
	
	public static final String GET_ETA_DATE="select distinct to_char(ETA,'dd/mm/yyyy') as ETA_DT from voyage_port "
			+" where VOYAGE_ID=? and FROM_PORT_ID=? and PORT_SEQUENCE::int=?";
	
	/*public static final String GET_AGENCY_TARIFF_AMT="select  vp.voyage_id,FROM_PORT_ID, coalesce(coalesce(a.husbandary_fee,0)+coalesce(b.husbandary_fee,0),0) as husbandary_fee ,"
			+" coalesce(coalesce(a.communication,0)+coalesce(b.communication,0),0)  as communication,"
			+" coalesce(coalesce(a.conyeyance,0)+coalesce(b.conyeyance,0),0) as conyeyance,"
			+"coalesce(coalesce(a.total_mty_exports,0)+coalesce(a.total_laden_exports,0)+coalesce(a.total_mty_imports,0)+coalesce(a.total_laden_imports,0)  +"
			+"coalesce(b.total_mty_exports,0)+coalesce(b.total_laden_exports,0)+ coalesce(b.total_mty_imports,0)+coalesce(b.total_laden_imports,0),0) as box_comission,"
			+"coalesce(coalesce(a.total,0)+coalesce(b.total,0),0)  as total "
			+" from voyage_port vp left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "  
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "   
			+" WHERE  vp.voyage_id= ?   and vp.port_sequence||'-'||FROM_PORT_ID =?";*/

	// COMMENTED BY SUGAND
//	public static final String GET_AGENCY_TARIFF_AMT="select  husbandary_fee, communication,conyeyance,courier,other, "
//	 +" (total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as box_comission ,total, coalesce(supervision_fees,0) supervision_fees, coalesce(transportation_sundries_fee,0)  transportation_sundries_fee,"
//	 +" coalesce(dardanelles_in,0) dardanelles_in,coalesce(dardanelles_out,0) dardanelles_out,coalesce(communications_dardanelles_in,0)  communications_dardanelles_in,coalesce(communications_dardanelles_out,0)  communications_dardanelles_out,coalesce(gst,0)  gst, coalesce(information_service_fees,0) as information_service_fees from agency_tariff_calc where voyage=? and port_sequence||'-'||port=? ";
	
	public static final String GET_AGENCY_TARIFF_AMT= "select  round(husbandary_fee::numeric,2) husbandary_fee, "
			+ "	round(communication::numeric,2) communication, "
			+ "	round(conyeyance::numeric,2) conyeyance, "
			+ "	round(courier::numeric,2) courier, "
			+ "	round(other::numeric,2) other, "
			+ "	  round((total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports)::numeric,2)  as box_comission , "
			+ "	  round(total::numeric,2) total, "
			+ "	  round(coalesce(supervision_fees,0)::numeric,2) supervision_fees, "
			+ "	  round(coalesce(transportation_sundries_fee,0)::numeric,2)  transportation_sundries_fee, "
			+ "	  round(coalesce(dardanelles_in,0)::numeric,2) dardanelles_in, "
			+ "	  round(coalesce(dardanelles_out,0)::numeric,2) dardanelles_out, "
			+ "	  round(coalesce(communications_dardanelles_in,0)::numeric,2)  communications_dardanelles_in, "
			+ "	  round(coalesce(communications_dardanelles_out,0)::numeric,2)  communications_dardanelles_out, "
			+ "	  round(coalesce(gst,0)::numeric,2)  gst, "
			+ "	  round(coalesce(information_service_fees,0)::numeric,2) as information_service_fees, " 
			+ "   round(coalesce(berthing_facilitate_fees,0)::numeric,2) as berthing_facilitate_fees, "
			+ "   round(coalesce(total_slot_kill_imports,0)::numeric,2) as total_slot_kill_imports, "
			+ "   round(coalesce(total_slot_kill_exports,0)::numeric,2) as total_slot_kill_exports, "
			+ "   round(coalesce(stamp_duty_post_stamps,0)::numeric,2) as stamp_duty_post_stamps, "
			+ "   round(coalesce(administrative_fee,0)::numeric,2) as administrative_fee, "
			+ "   round(coalesce(correspondence,0)::numeric,2) as correspondence, "
			+ "   round(coalesce(customs_clearance,0)::numeric,2) as customs_clearance, "
			+ "   round(coalesce(car_hire,0)::numeric,2) as car_hire "
			+ "   from agency_tariff_calc "
			+ "	  where voyage=? and port_sequence||'-'||port=?";
	
	/*public static final String GET_AGENCY_TARIFF_AMT_WITH_VAT= "select  round(husbandary_fee::numeric,2) husbandary_fee, "
			+ "	round(communication::numeric,2) communication, "
			+ "	round(conyeyance::numeric,2) conyeyance, "
			+ "	round(courier::numeric,2) courier, "
			+ "	round(other::numeric,2) other, "
			+ "	  round((total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports+service_tax)::numeric,2)  as box_comission , "
			+ "	  round(total::numeric,2) total, "
			+ "	  round(coalesce(supervision_fees,0)::numeric,2) supervision_fees, "
			+ "	  round(coalesce(transportation_sundries_fee,0)::numeric,2)  transportation_sundries_fee, "
			+ "	  round(coalesce(dardanelles_in,0)::numeric,2) dardanelles_in, "
			+ "	  round(coalesce(dardanelles_out,0)::numeric,2) dardanelles_out, "
			+ "	  round(coalesce(communications_dardanelles_in,0)::numeric,2)  communications_dardanelles_in, "
			+ "	  round(coalesce(communications_dardanelles_out,0)::numeric,2)  communications_dardanelles_out, "
			+ "	  round(coalesce(gst,0)::numeric,2)  gst, "
			+ "	  round(coalesce(information_service_fees,0)::numeric,2) as information_service_fees, " 
			+ "   round(coalesce(berthing_facilitate_fees,0)::numeric,2) as berthing_facilitate_fees,"
			+ "   round(coalesce(total_slot_kill_imports,0)::numeric,2) as total_slot_kill_imports, "
			+ "   round(coalesce(total_slot_kill_exports,0)::numeric,2) as total_slot_kill_exports, "
			+ "   round(coalesce(service_tax,0)::numeric,2) as service_tax from agency_tariff_calc "
			+ "	  where voyage=? and port_sequence||'-'||port=?";*/
	
	public static final String GET_AGENCY_TARIFF_AMT_WITH_VAT = " select * from get_agency_tariff_amt_with_vat(?,?,?) ";
	
	public static final String GET_AGENCY_TARIFF_AMT_EXCLUDE_BOX ="select  husbandary_fee, communication,conyeyance,courier,other, "
			 +" 0::double precision as box_comission ,total, coalesce(supervision_fees,0) supervision_fees, coalesce(transportation_sundries_fee,0)  transportation_sundries_fee,"
			 +" coalesce(dardanelles_in,0) dardanelles_in,coalesce(dardanelles_out,0) dardanelles_out,coalesce(communications_dardanelles_in,0)  communications_dardanelles_in, "
			 +" coalesce(communications_dardanelles_out,0)  communications_dardanelles_out,coalesce(gst,0)  gst, coalesce(information_service_fees,0) as information_service_fees, "
			 +" coalesce(berthing_facilitate_fees,0) as berthing_facilitate_fees, coalesce(total_slot_kill_imports,0) as total_slot_kill_imports, "
			 +" coalesce(total_slot_kill_exports,0) as total_slot_kill_exports, coalesce(stamp_duty_post_stamps,0) as stamp_duty_post_stamps, coalesce(administrative_fee,0) as administrative_fee, coalesce(correspondence,0) as correspondence, coalesce(customs_clearance,0) as customs_clearance, coalesce(car_hire,0) as car_hire from agency_tariff_calc where voyage=? and port_sequence||'-'||port=? ";
	
	
// COMMENTED BY SUGAND	
//	public static final String GET_AGENCY_TARIFF_AMT_PRE_VOY="select  husbandary_fee, communication,conyeyance,courier,other, "
//	  +"(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as box_comission ,total "
//	  +" from agency_tariff_calc where next_voy=? and next_seq||'-'||next_port=?";
	
	public static final String GET_AGENCY_TARIFF_AMT_PRE_VOY="select  round(husbandary_fee::numeric,2) husbandary_fee, "
			+ "	round(communication::numeric,2) communication, "
			+ "	round(conyeyance::numeric,2) conyeyance, "
			+ "	round(courier::numeric,2) courier, "
			+ "	round(other::numeric,2) other, "
			+ "	  round((total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports)::numeric,2)  as box_comission , "
			+ "	  round(total::numeric,2) total "
			+ "	   from agency_tariff_calc where next_voy=? and next_seq||'-'||next_port=?";
	
	public static final String CHECK_PORT_INIDA="select count(*) from port_master where country_id='C0017' and port_code=?";
	
	public static String INSERT_FILES="insert into disbursement_files(disbursement_no,file_name,file_path) values(?,?,?)";
	
	public static String INSERT_FILES_LOG="insert into disbursement_files_log(disbursement_no,file_name,file_path,error,created_date) values(?,?,?,?,now())";
	
	public static final String sGetslotExpensesList = "select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050003' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?),0) as tcAmountOpr";

//	public static final String GET_SLOT_COST="select coalesce(sum(total),0) as tcAmountOpr from VW_PQ_Report(?) where pol = ? ";
	
	public static final String GET_SLOT_COST="select coalesce(sum(total),0) as tcAmountOpr from VW_PQ_Report_with_sequence(?) where pol = ? and port_sequence = ? ";
	
	public static final String GET_MON_COST="select COALESCE(SUM(CHARGES),0) as CHARGES  from ( \r\n" + 
			"select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER \r\n" + 
			"where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? \r\n" + 
			"and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=?  ) aa";
	
	public static final String GET_SLOT_COST_NEW="select coalesce(sum(total),0) as tcAmountOpr from VW_PQ_Report(?) ";
	
	public static final String AgentExpenseTypeList = "select exp_id as id, (select exp_type_name from disbursement_acct_exp_type where exp_code=expense.exp_id) as text from (select regexp_split_to_table(expense_type_ids,',') as exp_id from agent_expense_type where agent_id=?) as expense";

	public static final String CHECK_Sing_voyage="select count(*) as cnt from voyage where    voyage_id=? and company_wise='C0003' ";

	public static final String getPortSeq ="select min(port_sequence) port_sequence from voyage join voyage_port using(voyage_id) where voyage_id =? and company_wise='C0003' and  from_port_id=? ";
	
	public static final String  GET_PORT_TARIFF_AMT = "select  amt_usd from port_tariff_hdr where voyage_id= ? and port_sequence||'-'||port_code= ?";
	
	public static final String  GET_EXPENSE_CODE = "select exp_code from disbursement_acct_exp_desc where exp_desc = ?";
	
	public static final String CHECK_DISBURSEMENT_MDR_COUNT = "select count(*) from MDA_HDR where supplier_code = ? and year = ? and month = ? and company_code =? and is_submit = 'Submitted'";
	
	public static final String GET_DISBURSEMENT_FILES = "select concat(file_path,'/',file_name) as files from disbursement_files  where disbursement_no = ?";
	//public static final String OperationExpenseTypeList = "select exp_code as id,exp_type_name as text from disbursement_acct_exp_type where  exp_code in('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014')";
	public static final String OperationExpenseTypeList = "select exp_code as id,exp_type_name as text from disbursement_acct_exp_type where  exp_code in('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";
	
	public static final String sGetExpensesList = "select * from coalesce((select  sum(COALESCE(nullif(debit,null),0)) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050004' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?),0) as tcAmountOpr   ";
	public static final String GET_DISBURSEMENT_ACCT_DTL_OPR = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
+ "REF_ID as refIdOpr, "
+ "CURRENCY_CODE as currencyOpr,EXCHANGE_RATE as exchangeRateOpr,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseTypeOpr, "
+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqIdOpr,SUBGROUP_CODE as subGrpCodeOpr,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode, "
+ "SECTOR as sectorCode, "
+ "SUB_ACCOUNT_CODE as  subAccountCodeOpr,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
+ "CUSTOMER as customerCode, "
+ "SUPPLIER as vendorCodeOpr,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequenceOpr,EXPENSE_CODE as expenseOpr, COALESCE(exp_tc_amount,0) as tcAmountOpr, "
+ "COALESCE(exp_bc_amount,0) as bcAmountOpr,COALESCE(tax_tc_amount,0) as tcTaxOpr, "
+ "COALESCE(tax_bc_amount,0) as bcTaxOpr,COALESCE(service_tax,0) as  serviceTaxOpr,COALESCE(swachh_bharat_tax,0) as swachhBharatTaxOpr, "
+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTaxOpr, isTax as chkIndTaxOpr, igst as igstOpr, sgst as sgstOpr, cgst as cgstOpr, is_inter_state isInterStateOpr, status statusOpr, "
+ "actual_tc_amount as actualtcAmountOpr,actual_bc_amount as actualbcAmountOpr, true as select  "
+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
+ "  where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034') order by  expenseOpr desc";
	
	
	//public static final String sGetTTHCExpensesList = "select COALESCE(debit,0) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where costtype = 'Slot Cost' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?";
	
	//public static final String sGetTTHCExpensesList = "select sum(coalesce(journal_credit,0))  as tcAmountOpr from journalvoucher_dtl where journal_account_head = '20050017' and  journal_voyage = ? and port_sequence = ? and port = ? ";
	
	//public static final String sGetTTHCExpensesList = "select sum(credit) as tcAmountOpr  from jv_ts_port_cost where account_head = '20050017' and  voyage_id = ? and portseq ::text = ? and port = ? ";
	
	// COMMENTED BY SUGAND
//	public static final String sGetTTHCExpensesList = "select sum(tcAmountOpr) as tcAmountOpr from ( "
//			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port = ? "
//			+ "union all "
//			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( "
//			+ "select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in ("
//			+ " select case when (select min(port_sequence::int) as no from voyage_port  where voyage_id =? and  from_port_id= ? )=?::int then "
//			+ " (select pre_voyage from voyage where voyage_id= ?)  else 'NONE'::text end  "
//			+ " ) and from_port_id=? and is_next_voyage='Y')) A";
	//END
	
	
	public static final String sGetTTHCExpensesList = "select sum(tcAmountOpr) as tcAmountOpr from ( "
			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port = ? "
			+ "union all "
			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( "
			+ "select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in ("
			+ " select case when (select min(port_sequence::int) as no from voyage_port  where voyage_id =? and  from_port_id= ? )=?::int then "
			+ " (select pre_voyage from voyage where voyage_id= ?)  else 'NONE'::text end  "
			+ " ) and from_port_id=? and is_next_voyage='Y')) A";
	
	public static final String DELETE_DISBURSEMENT_HDR = "DELETE from disbursement_accounting_hdr where disbursement_code = ?";
	public static final String DELETE_DISBURSEMENT_DTL = "DELETE from disbursement_accounting_dtl where disbursement_code = ?";
	public static final String DELETE_DISBURSEMENT_DOC = "delete from disbursement_files where disbursement_no = ?";

	public static final String CHECK_VESSEL_OPERATOR = "select count(*) from voyage where vessel_optr = 'MARSALINER' and voyage_id  = ?";


	public static final String getPortByVoyageId(String portList,String secCompanyCode) {
		  String whereCond="";
		 /* if("C0003".equalsIgnoreCase(secCompanyCode)){
		   whereCond="";
		  }
		  else{
		   whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  }
		  */
		  whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  if (portList != null) {
		   return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
		     + "where from_port_id = port_code  "+whereCond
		     + "and voyage_id = ? AND from_port_id in(" + portList + ") "
     		+ "union select '0-PSA'::text, '0-PSA'::text, 0::bigint  from voyage where sector_id = 'GALEX' and voyage_id= ? and 'PSA'  in(" + portList + ") order by 3";
		  } else {
		   return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
		     + "where from_port_id = port_code  "+whereCond
		     + "and voyage_id = ? "
		     + "union select '0-PSA'::text, '0-PSA'::text, 0::bigint  from voyage where sector_id = 'GALEX' and voyage_id= ? order by 3";
		  }

		 }
	
	
	public static final String  GET_EXPENSE_CODE1 = "select exp_code as expense from disbursement_acct_exp_desc where exp_desc = ?";

	public static final String  FILEPATH = "select file_path as filepath from disbursement_files where disbursement_no = ?";
	
	public static final String CHECK_DISBURSEMENT_DTL_COUNT = "";
	public static final String CHECK_DISBURSEMENT_ACCT_HDR_COUNT = "select count(*) as ctRow1 from disbursement_accounting_hdr WHERE supplier_code=? and voyage_id=? and port_id=? and port_sequence=? and month = ? and year = ? ";
	
	public static final String CHECK_DISBURSEMENT_ACCT_HDR_VALUE = "select disbursement_code as disbursementCode from disbursement_accounting_hdr WHERE supplier_code=? and voyage_id=? and port_id=? and port_sequence=?  and month = ? and year = ? ";

	public static final String EXP_NAME_COUNT = "select count (*) from disbursement_acct_exp_desc where desc_id= ?";

	public static final String EXP_NAME = "select exp_desc from disbursement_acct_exp_desc where desc_id= ?";
	
//	public static final String CHECK_VOYAGE_COUNT = "select case when EXTRACT(month from sailing_dt) <= 6 then 'true' else 'false' end as count from loading_summary where voyage_id = ? and pol = ? and port_sequence = ?  limit 1";
	

	public static final String CHECK_VOYAGE_COUNT = "select count(*) from loading_summary where voyage_id = ? and pol = ? and port_sequence = ? ";
	
	public static final String CHECK_VOYAGE_COUNT1 = "select case when (EXTRACT(month from sailing_dt) <= 6 and EXTRACT(year from sailing_dt) = 2018) then 'true' else 'false' end as count from loading_summary where voyage_id = ? and pol = ? and port_sequence = ?  limit 1";
	
	/*public static final String GET_DISBURSEMENTACCT_LIST_BY_VDRCOD_EMP = "with dd as (select COALESCE(sum(actual_bc_amount+tax_bc_amount),'0') as amount_usd_dtl,disbursement_code  from disbursement_accounting_dtl group by disbursement_code) "
			+ "		select is_submit as submit,d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME, "
			+ "		d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE, "
			+ "		d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE, "
			+ "		(amount_usd_dtl+d.gst_local_actual) as AMOUNT_USD, "
			+ "		to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear, "
			+ "		to_char(d.SUBMITTED_DATE,'dd/mm/yyyy') as SUBMITTED_DATE    from "
			+ "		disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur,dd "
			+ "		where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE   and   ur.company_code=d.company_code  and   d.disbursement_code = dd.disbursement_code "
			+ "		and ur.form_code = 'F0170' and ur.user_id =? and d.company_code not in ('C0003') order by disbursement_code desc";*/
	
	public static final String GET_DISBURSEMENTACCT_LIST_BY_VDRCOD_EMP = "  select * from get_da_list_details(?) ";
	
	public static final String GET_DISBURSEMENT_ACCT_HDR_TEMP ="select DISBURSEMENT_CODE,TO_CHAR(DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,hdr.SUPPLIER_CODE,sup.vendor_name,hdr.VESSEL_CODE,v.vessel_name,VOYAGE_ID,PORT_ID,AGENT_CODE,s.mlo_name,DISBURSEMENT_MODE,"
			+ "PARTY_INVOICE_NO,TO_CHAR(PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,PURCHASE_NO,TO_CHAR(DUE_DATE,'dd/mm/yyyy') as DUE_DATE,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,DESCRIPTION,TO_CHAR(VESSEL_ARRIVAL_DATE,'dd/mm/yyyy') as VESSEL_ARRIVAL_DATE,"
			+ "TO_CHAR(VESSEL_DEPARTURE_DATE,'dd/mm/yyyy') as VESSEL_DEPARTURE_DATE,hdr.created_by,emp.emp_name,"
			+ "GRT,NRT,LOADING_TOTAL_TUES,DISCHARGED_TOTAL_TUES,hdr.COMPANY_CODE,c.short_name as company_name,PORT_SEQUENCE,month,year,outBoundLaden,outBoundEmpty,inBoundLaden,inBoundEmpty,outBoundLaden40,outBoundEmpty40,inBoundLaden40,inBoundEmpty40 from disbursement_accounting_hdr hdr "
			+ " left join vessel_master v on hdr.VESSEL_CODE=v.VESSEL_CODE  "
			+ " left join employee_master emp on hdr.created_by=emp.emp_id"
			+ " left join vendor_master sup on hdr.SUPPLIER_CODE=sup.ACCT_HEAD_CODE "
			+ " left join mlo_master s on hdr.AGENT_CODE=s.mlo_code   left join company_master c on c.company_code=hdr.company_code where DISBURSEMENT_CODE in (?)";
	
	public static final String GET_DISBURSEMENT_ACCT_DTL_TEMP = "select DISBURSEMENT_CODE daCode,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId,"
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType,"
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode,"
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,"
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+" COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+" COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount"
			+ " from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses  ";
	public static final String GET_DISBURSEMENT_ACCT_DTL_OPR_TEMP = "select DISBURSEMENT_CODE daCodeOpr,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
			+ "REF_ID as refIdOpr, "
			+ "CURRENCY_CODE as currencyOpr,EXCHANGE_RATE as exchangeRateOpr,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseTypeOpr, "
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqIdOpr,SUBGROUP_CODE as subGrpCodeOpr,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode, "
			+ "SECTOR as sectorCode, "
			+ "SUB_ACCOUNT_CODE as  subAccountCodeOpr,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ "CUSTOMER as customerCode, "
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequenceOpr,EXPENSE_CODE as expenseOpr, COALESCE(exp_tc_amount,0) as tcAmountOpr, "
			+ "COALESCE(exp_bc_amount,0) as bcAmountOpr,COALESCE(tax_tc_amount,0) as tcTaxOpr, "
			+ "COALESCE(tax_bc_amount,0) as bcTaxOpr,COALESCE(service_tax,0) as  serviceTaxOpr,COALESCE(swachh_bharat_tax,0) as swachhBharatTaxOpr, "
			+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTaxOpr, isTax as chkIndTaxOpr, igst as igstOpr, sgst as sgstOpr, cgst as cgstOpr, is_inter_state isInterStateOpr, status statusOpr, "
			+ "actual_tc_amount as actualtcAmountOpr,actual_bc_amount as actualbcAmountOpr "
			+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses ";
	
	/*public static final String GET_AGENCY_TARIFF_LIST = "	  select mty_imports_rate as mty_imports_rate,mty_exports_rate as mty_exports_rate,laden_imports_rate as laden_imports_rate,laden_exports_rate as laden_exports_rate,mty_imports,mty_exports,laden_imports,laden_exports, total_mty_imports,total_mty_exports,total_laden_imports,total_laden_exports,	  (total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission"
	 +" from agency_tariff_calc  where voyage=? and port_sequence||'-'||port=?";*/
	
	
	//COMMENTED BY SUGAND FOR TRANSHIPMENT
//	public static final String GET_AGENCY_TARIFF_LIST = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
//			+ "port_Sequence||'-'||port as port,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
//			+ "LADEN_EXPORTS as ladenExport, "
//			+ "round(MTY_IMPORTS_RATE::numeric,2) as mty_imports_rate,round(MTY_EXPORTS_RATE::numeric,2)  as mty_exports_rate, "
//			+ "round(LADEN_IMPORTS_RATE::numeric,2) as laden_imports_rate,round(LADEN_EXPORTS_RATE::numeric,2) as laden_exports_rate, "
//			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as total_mty_imports,round(TOTAL_MTY_EXPORTS::numeric,2) as total_mty_exports, "
//			+ "round(TOTAL_LADEN_IMPORTS::numeric,2) as total_laden_imports,round(TOTAL_LADEN_EXPORTS::numeric,2) as total_laden_exports, "
//			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
//			+ "round(CONYEYANCE::numeric,2) as conveyance, "
//			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
//			+ "mty_import40 as mty_import40,mty_import20 as mty_import20, mty_export40 as mty_export40, mty_export20 as mty_export20, "
//			+ "laden_import40 as laden_import40 ,laden_import20 as laden_import20, laden_export20 as laden_exports20  ,laden_export40 as laden_exports40  , "
//			+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as total_mty_import20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as total_mty_import40, "
//			+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as total_mty_export20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(MTY_EXPORTS_RATE::numeric,2)  * 2  * round(mty_export40::numeric,2) else round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as total_mty_export40, "
//			+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as total_laden_import20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as total_laden_import40, "
//			+ "round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export20_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export20::numeric,2)   as total_laden_exports20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * 2  *round(laden_export40::numeric,2) "
//			+ "else round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export40::numeric,2)  end as total_laden_exports40,laden_export20_rate as laden_exports_rate20,laden_export40_rate laden_exports_rate40,case when port in (select port_code from port_master where country_id  ='C0002') then 'T' else 'F' end as chinaPort, "
//			+ "(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission from AGENCY_TARIFF_CALC where VOYAGE=? and port_Sequence||'-'||port = ?";
//
	
	public static final String GET_AGENCY_TARIFF_LIST = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port,port as portCode,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "round(MTY_IMPORTS_RATE::numeric,2) as mty_imports_rate,round(MTY_EXPORTS_RATE::numeric,2)  as mty_exports_rate, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as laden_imports_rate,round(LADEN_EXPORTS_RATE::numeric,2) as laden_exports_rate, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as total_mty_imports,round(TOTAL_MTY_EXPORTS::numeric,2) as total_mty_exports, "
			+ "round(TOTAL_LADEN_IMPORTS::numeric,2) as total_laden_imports,round(TOTAL_LADEN_EXPORTS::numeric,2) as total_laden_exports, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
			+ "round(CONYEYANCE::numeric,2) as conveyance, "
			
			
			
			+ "coalesce(ts_mty_import40,0) as tsmtyImports40, "
			+ "coalesce(ts_mty_import20,0) as tsmtyImports20, "
			+ "coalesce(ts_mty_export40,0) as tsmtyExports40, "
			+ "coalesce(ts_mty_export20,0) as tsmtyExports20, "
			+ "coalesce(ts_laden_import40,0) as tsladenImports40 , "
			+ "coalesce(ts_laden_import20,0) as tsladenImports20, "
			+ "coalesce(ts_laden_export20,0) as tsexportLaden20  , "
			+ "coalesce(ts_laden_export40,0) as tsexportLaden40  , "
			+ "round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_import20,0)::numeric,2)   as tstotalmtyimp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * 2 "
			+ "*round(coalesce(ts_mty_import40,0)::numeric,2) else  round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_import40,0)::numeric,                2) end as tstotalmtyimp40, "
			+ "round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_export20,0)::numeric,2)   as tstotalmtyexp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2)  * 2  * "
			+ "round(coalesce(ts_mty_export40,0)::numeric,2) else round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2) * "
			+ "round(coalesce(ts_mty_export40,0)::numeric,2) end  as tstotalmtyexp40, "
			+ "round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_laden_import20,0)::numeric,2)   as tstotalladimp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * 2   * round(coalesce(ts_laden_import40,0)::numeric,2) else round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_laden_import40,0)::numeric,2) end  as tstotalladimp40, "
			+ " "
			+ "round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) "
			+ "else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * round(coalesce(ts_laden_export20,0)::numeric,2)   as tstotalladexp20, "
			+ " "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * 2  *round(coalesce(ts_laden_export40,0)::numeric,2) "
			+ "else round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * "
			+ "round(coalesce(ts_laden_export40,0)::numeric,2)  end as tstotalladexp40, "
			+ " "
			+ "coalesce(ts_laden_exports_rate,0) as tschina20Rate, "
			+ "coalesce(ts_laden_exports_rate,0) tschina40Rate, "
			+ "round(coalesce(TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
			+ "round(coalesce(TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
			+ "round(coalesce(TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
			+ "round(coalesce(TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
			
			+ "round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) as tsemptyImportRates, "
			+ "round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2)  as tsemptyExportRates, "
			+ "round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) as tsladenImportRates, "
			+ "round(coalesce(TS_LADEN_EXPORTS_RATE,0)::numeric,2) as tsladenExportRates, "
			+ "round(coalesce(TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
			+ "round(coalesce(TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
			+ "round(coalesce(TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
			+ "round(coalesce(TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
			
            + "coalesce(GLABVA_MTY_EXPORT20,0) as glabvaEmptyExport20, " 
            + "coalesce(GLABVA_MTY_EXPORT40,0) as glabvaEmptyExport40, "
            + "coalesce(GLABVA_LADEN_EXPORT20,0) as glabvaLadenExport20, " 
            + "coalesce(GLABVA_LADEN_EXPORT40,0) as glabvaLadenExport40, " 
            + "'50' as glabvaLadenExportRate, "
            + "'25' as glabvaEmptyExportRate, "
			
			+ "round(coalesce(TOTAL::numeric,0),2) as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
			+ "mty_import40 as mty_import40,mty_import20 as mty_import20, mty_export40 as mty_export40, mty_export20 as mty_export20, "
			+ "laden_import40 as laden_import40 ,laden_import20 as laden_import20, laden_export20 as laden_exports20  ,laden_export40 as laden_exports40  , "
			+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as total_mty_import20, "
			+ "case when import_empty_basics_payment = 'Term' then round(MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as total_mty_import40, "
			+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as total_mty_export20, "
			+ "case when import_empty_basics_payment = 'Term' then round(MTY_EXPORTS_RATE::numeric,2)  * 2  * round(mty_export40::numeric,2) else round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as total_mty_export40, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as total_laden_import20, "
			+ "case when import_empty_basics_payment = 'Term' then round(LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as total_laden_import40, "
			+ "round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export20_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export20::numeric,2)   as total_laden_exports20, "
			+ "case when import_empty_basics_payment = 'Term' then round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * 2  *round(laden_export40::numeric,2) "
			+ "else round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export40::numeric,2)  end as total_laden_exports40,laden_export20_rate as laden_exports_rate20,laden_export40_rate laden_exports_rate40,case when port in (select port_code from port_master where country_id  ='C0002') then 'T' else 'F' end as chinaPort, "
			+ " round((total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports)::numeric,2) as boxcommission from AGENCY_TARIFF_CALC where VOYAGE=? and port_Sequence||'-'||port = ?";
	
	public static final String GET_AGENCY_TARIFF_LIST_EXCLUDE_BOX = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port,port as portCode,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "round(MTY_IMPORTS_RATE::numeric,2) as mty_imports_rate,round(MTY_EXPORTS_RATE::numeric,2)  as mty_exports_rate, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as laden_imports_rate,round(LADEN_EXPORTS_RATE::numeric,2) as laden_exports_rate, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as total_mty_imports,round(TOTAL_MTY_EXPORTS::numeric,2) as total_mty_exports, "
			+ "round(TOTAL_LADEN_IMPORTS::numeric,2) as total_laden_imports,round(TOTAL_LADEN_EXPORTS::numeric,2) as total_laden_exports, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
			+ "round(CONYEYANCE::numeric,2) as conveyance, "
			+ "coalesce(ts_mty_import40,0) as tsmtyImports40, "
			+ "coalesce(ts_mty_import20,0) as tsmtyImports20, "
			+ "coalesce(ts_mty_export40,0) as tsmtyExports40, "
			+ "coalesce(ts_mty_export20,0) as tsmtyExports20, "
			+ "coalesce(ts_laden_import40,0) as tsladenImports40 , "
			+ "coalesce(ts_laden_import20,0) as tsladenImports20, "
			+ "coalesce(ts_laden_export20,0) as tsexportLaden20  , "
			+ "coalesce(ts_laden_export40,0) as tsexportLaden40  , "
			+ "round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_import20,0)::numeric,2)   as tstotalmtyimp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * 2 "
			+ "*round(coalesce(ts_mty_import40,0)::numeric,2) else  round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_import40,0)::numeric,                2) end as tstotalmtyimp40, "
			+ "round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2) * round(coalesce(ts_mty_export20,0)::numeric,2)   as tstotalmtyexp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2)  * 2  * "
			+ "round(coalesce(ts_mty_export40,0)::numeric,2) else round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2) * "
			+ "round(coalesce(ts_mty_export40,0)::numeric,2) end  as tstotalmtyexp40, "
			+ "round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_laden_import20,0)::numeric,2)   as tstotalladimp20, "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * 2   * round(coalesce(ts_laden_import40,0)::numeric,2) else round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(ts_laden_import40,0)::numeric,2) end  as tstotalladimp40, "
			+ " "
			+ "round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) "
			+ "else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * round(coalesce(ts_laden_export20,0)::numeric,2)   as tstotalladexp20, "
			+ " "
			+ "case when ts_import_empty_basics_payment = 'Term' then round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * 2  *round(coalesce(ts_laden_export40,0)::numeric,2) "
			+ "else round(case when port in (select port_code from port_master where country_id  ='C0002') then coalesce(ts_laden_exports_rate,0) else coalesce(TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * "
			+ "round(coalesce(ts_laden_export40,0)::numeric,2)  end as tstotalladexp40, "
			+ " "
			+ "coalesce(ts_laden_exports_rate,0) as tschina20Rate, "
			+ "coalesce(ts_laden_exports_rate,0) tschina40Rate, "
			+ "round(coalesce(TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
			+ "round(coalesce(TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
			+ "round(coalesce(TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
			+ "round(coalesce(TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
			
			+ "round(coalesce(TS_MTY_IMPORTS_RATE,0)::numeric,2) as tsemptyImportRates, "
			+ "round(coalesce(TS_MTY_EXPORTS_RATE,0)::numeric,2)  as tsemptyExportRates, "
			+ "round(coalesce(TS_LADEN_IMPORTS_RATE,0)::numeric,2) as tsladenImportRates, "
			+ "round(coalesce(TS_LADEN_EXPORTS_RATE,0)::numeric,2) as tsladenExportRates, "
			+ "round(coalesce(TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
			+ "round(coalesce(TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
			+ "round(coalesce(TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
			+ "round(coalesce(TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
			
            + "coalesce(GLABVA_MTY_EXPORT20,0) as glabvaEmptyExport20, " 
            + "coalesce(GLABVA_MTY_EXPORT40,0) as glabvaEmptyExport40, "
            + "coalesce(GLABVA_LADEN_EXPORT20,0) as glabvaLadenExport20, " 
            + "coalesce(GLABVA_LADEN_EXPORT40,0) as glabvaLadenExport40, " 
            + "'50' as glabvaLadenExportRate, "
            + "'25' as glabvaEmptyExportRate, "
			
			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
			+ "mty_import40 as mty_import40,mty_import20 as mty_import20, mty_export40 as mty_export40, mty_export20 as mty_export20, "
			+ "laden_import40 as laden_import40 ,laden_import20 as laden_import20, laden_export20 as laden_exports20  ,laden_export40 as laden_exports40  , "
			+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as total_mty_import20, "
			+ "case when import_empty_basics_payment = 'Term' then round(MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as total_mty_import40, "
			+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as total_mty_export20, "
			+ "case when import_empty_basics_payment = 'Term' then round(MTY_EXPORTS_RATE::numeric,2)  * 2  * round(mty_export40::numeric,2) else round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as total_mty_export40, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as total_laden_import20, "
			+ "case when import_empty_basics_payment = 'Term' then round(LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as total_laden_import40, "
			+ "round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export20_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export20::numeric,2)   as total_laden_exports20, "
			+ "case when import_empty_basics_payment = 'Term' then round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * 2  *round(laden_export40::numeric,2) "
			+ "else round(case when port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export40::numeric,2)  end as total_laden_exports40,laden_export20_rate as laden_exports_rate20,laden_export40_rate laden_exports_rate40,case when port in (select port_code from port_master where country_id  ='C0002') then 'T' else 'F' end as chinaPort, "
			+ "0::double precision as boxcommission from AGENCY_TARIFF_CALC where VOYAGE=? and port_Sequence||'-'||port = ?";
	
	public static final String GET_AGENCY_TARIFF_LIST_CHINA ="select mty_imports_rate as mty_imports_rate,mty_exports_rate as mty_exports_rate,laden_imports_rate as laden_imports_rate,laden_export20_rate as laden_exports_rate20,laden_export40_rate as laden_exports_rate40,mty_imports,mty_exports,laden_imports,laden_export20 as laden_exports20,laden_export40 as laden_exports40 ,total_mty_imports,total_mty_exports,total_laden_imports,total_laden_exports,(laden_export20 * laden_export20_rate) as total_laden_exports20, (laden_export40 * laden_export40_rate) as total_laden_exports40,(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission "
	+ "from agency_tariff_calc  where voyage=? and port_sequence||'-'||port=?";
	
	public static final String CHECK_MSA_SUBMITTED_FOR_DA_DATE ="select count(is_submit) from mda_hdr  where supplier_code =? and month=? and year =? and company_code = ? and is_submit ='Submitted'";

	public static final String CHECK_AGENT_COUNT ="select count(*) from mda_hdr where supplier_code =? and company_code =?";
	
	public static final String CHECK_MSA_SUBMITTED_CNT = "select count(*) from mda_hdr  where supplier_code =? and year =? and company_code =?";
	
	public static final String CHECK_MSA_SUBMITTED_MONTH = "select max(month) from mda_hdr  where supplier_code = ? and year = ? and company_code =? group by supplier_code";
	
	public static final String CHECK_MSA_SUBMITTED_YEAR = "select max(year) from mda_hdr where supplier_code = ? and company_code =?";
	
	public static final String CHECK_MSA_FOR_DA = "select count(*) from mda_hdr where supplier_code = ? and (month, year) in (select month , year from disbursement_accounting_hdr where supplier_code = ? and company_code =?  order by year desc, month desc  limit 1) and company_code =?";


	public static final String GET_THC_AT_UQR_COST = "select  round(coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)),0) , 2) as bcAmountOpr, round( coalesce((sum(coalesce(costTC,0)+(coalesce(costTC,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost_tc)+max(administrationandstampduty)),0) , 2) as tcAmountOpr from cal_thc_cost_optz(?,?,?)";

	// ADDED BY SUGAND
	public final static String GET_THC_AT_UQR_COST1 = "select port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) general_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "

			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "

			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) stevedore,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
			" max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
			"         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
			" max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
			" max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
			" max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
			" max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
			" max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
			" max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40,max(service_tax)  service_tax"+
			", max(qahmd_cost) qahmd_cost , max(qahmd_cost_tc) qahmd_cost_tc, max(administrationandstampduty) as administrationAndStampDuty, max(administrationandstampdutytc) as administrationAndStampDutyTc "+
			"	                from cal_thc_cost(?,?,?)   group by port, voyage_id, port_sequence";
	
	
	
	public static final String GET_THC_AT_UQR_COST_PSA = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr,round( coalesce(sum(coalesce(costTC,0)),0) ,2) as tcAmountOpr from cal_thc_cost_psa_new(?,?,?) ";

	public static final String GET_THC_AT_UQR_COST_PSA_PHC = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr,round( coalesce(sum(coalesce(costTC,0)),0) ,2) as tcAmountOpr from cal_thc_cost_psa_PHC_new(?,?,?) "; //exchangerate
	
	
	public static final String GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD = "with t as (select 'Load' ::text lType, coalesce(export_m20*lcm20 + export_m40*lcm40 + export_m45*lcm45 + export_d20*lcd20 + export_d40*lcd40 + export_d45*lcd45 + export_r20*lcr20 + export_r40*lcr40 + export_oog20*lcoog20 + export_oog40*lcoog40 + export_ri20*lcri20 + export_ri40*lcri40 + export_imco20 * lcimco20 + export_imco40*lcimco40 + export_oogi20*lcoogi20 + export_oogi40*lcoogi40 + export_mi20*lcmi20 + export_mi40*lcmi40 + export_di20*lcdi20 + export_di40*lcdi40 , 0) as amount from cal_thc_cost_psa_PHC_new(?,?,?) "
			+" ) "
			+" select lType, round(sum(amount),2) as tcAmountOpr from t group by lType ";
	
	public static final String GET_THC_AT_UQR_COST_PSA_SPLIT_DIS = "with t as ( select 'Discharge' ::text lType, coalesce(import_m20*lcm20 + import_m40*lcm40 + import_m45*lcm45 + import_d20*lcd20 + import_d40*lcd40 + import_d45*lcd45 + import_r20*lcr20 + import_r40*lcr40 + import_oog20*lcoog20 + import_oog40*lcoog40 + import_ri20*lcri20 + import_ri40*lcri40 + import_imco20 * lcimco20 + import_imco40*lcimco40 + import_oogi20*lcoogi20 + import_oogi40*lcoogi40 + import_mi20*lcmi20 + import_mi40*lcmi40 + import_di20*lcdi20 + import_di40*lcdi40,0) as amount from cal_thc_cost_psa_PHC_new(?,?,?)) "
			+" select lType, round(sum(amount),2) as tcAmountOpr from t group by lType ";

	
	public static String sGetExpensesListAudit="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Audit Fee' "
	           +"  and ed.voyage_code = ? limit 1),0) as tcAmountOpr";

	public static String sGetExpensesListTerminal="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Terminal Stevedore' "
	           +"  and ed.voyage_code = ? limit 1),0) as tcAmountOpr";

	public static String sGetExpensesListTally="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Tally' "
	           +"  and ed.voyage_code = ? limit 1),0) as tcAmountOpr";

	public static String sGetExpensesListAgency="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002'  and costtype='Agency Crc'"
	           +"  and ed.voyage_code = ? limit 1),0) as tcAmountOpr";

	public static String deleteuploadfiles ="delete from disbursement_files where disbursement_no = ?";
	
	
	public static final String AUDIT_COST = "select case when (select count(*) from voyage left join voyage_port using (voyage_id)"
			+ " where voyage_id=? "
            +" and vessel_optr not in ('MARSALINER') and from_port_id in ('NSICT','GTI','IJNPT', 'BMCT','NSIGT'))>0 then true else false end status";
	
	
	public static final String TERMINAL_STEVEDORE ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as(with t as ( select 'Load' as load_type,sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge',sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq =? "
			+ "and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge',sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> ''), "
			+ "t1 as ( "
			+ "select pol,voyage_id,sailing_dt,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 )) as d20, sum((d40 )) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 )) as d20, sum((d40 )) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type  "
			+ "union all " 
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40) "
			+ ", t2 as ("
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ " "
			+ "select pol,voyage_id,sailing_dt,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 ) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+flexi_20+ di20+di40),'0') as tcAmountOpr from c";
	
	
	
	public static final String TERMINAL_STEVEDORE_NEW ="select round(tcAmountOpr,2) as tcAmountOpr from get_terminal_stevedore_cost(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String TERMINAL_STEVEDORE_NEW_THLCH ="select round(tcAmountOpr,2) as tcAmountOpr from get_terminal_stevedore_cost_thlch(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String TERMINAL_STEVEDORE_NEW_CNSHA ="select round(tcAmountOpr,2) as tcAmountOpr from get_terminal_stevedore_cost_cnsha(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String TERMINAL_STEVEDORE_NEW_CNTAG ="select round(tcAmountOpr,2) as tcAmountOpr from get_terminal_stevedore_cost_cntag(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String IPA_STEVEDORING_NEW ="select round(tcAmountOpr,2) as tcAmountOpr from get_IPA_stevedoring_cost(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String TERMINAL_STEVEDORE_NEW_FOR_ESBCN = " select 4719.50 as tcAmountOpr ";
	
	public static final String TERMINAL_STEVEDORE_NEW_FOR_ESBST = " select 8045.36 as tcAmountOpr ";
	
	public static final String TERMINAL_STEVEDORE_NEW_FOR_INCCU = " select 9440.00 as tcAmountOpr ";

	public static final String TERMINAL_STEVEDORE_NEW_THAI ="select round(tcAmountOpr,2) as tcAmountOpr from get_terminal_stevedore_cost_thai(?,?,?) order by  tcAmountOpr desc limit 1";


	String varname11 = ""
	+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ flexi_20+di20+di40),'0') as tcAmountOpr from c) )";


	String varname12 = ""
	+ "select sum(t1.tcamountopr+t2.tcamountopr) as tcAmountOpr from t1, t2";

	
	public static final String TALLY_NEW = "select round(tcAmountOpr,2) as tcAmountOpr from get_tally_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String TALLY_NEW_CNTAG = "select round(tcAmountOpr,2) as tcAmountOpr from get_tally_cost_cntag(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String AGENYC_CRC_NEW ="select round(tcAmountOpr,2) as tcAmountOpr from get_crc_cost(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String AGENYC_CRC_CNDCB_NEW = " select 0.0 as tcAmountOpr ";
	
	public static final String AGENYC_CRC_NEW_CNTAG ="select round(tcAmountOpr,2) as tcAmountOpr from get_crc_cost_cntag(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String getExchangeRateCountSailed = "select count(*) from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateCountSailedDA = "select count(*) from disbursement_accounting_hdr where currency_code=?  and voyage_id=? and port_sequence=?::int  and is_submit='Submitted'";
	
	public static final String getExchangeRateWithSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateWithSailedDA = "select COALESCE(max(COALESCE(exchange_rate,0)),0) from disbursement_accounting_hdr where currency_code=?  and voyage_id=? and port_sequence=?::int  and is_submit='Submitted'";
	
	public static final String getExchangeRateWithOutSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? order by ex_date desc limit 1";
	
	public static String fileuploadinvoicelist = "select file_name as filename,file_path as filepath from disbursement_files where disbursement_no  =? ";
	
	public static String GET_MDA = "select month_year from mda_hdr where supplier_code = ? and company_code = ? and is_submit = 'Submitted' order by year desc, month desc limit 1" ;
	
	public static String GET_MDA_CNT = "select count(*) from mda_hdr where supplier_code = ? and company_code = ? and is_submit = 'Submitted'" ;
	
	public static final String OpetExpenseTypeList = "select et.exp_code as expenseTypeOpr,et.exp_type_name as expenseDescOpr, at.desc_id as expenseOpr, at.exp_desc acctTypeOpr from disbursement_acct_exp_type et inner join disbursement_acct_exp_desc at on et.exp_code = at.exp_code  where  et.exp_code in('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034') ";
	
	public static String GET_Galex_Cix = "select count(sector_id) from voyage where (sector_id = 'GALEX' or sector_id = 'CIX') and voyage_id = ? " ;

	public static String DELETE_TS_PORT_COST = "Drop table jv_ts_port_cost_Bk" ;

	public static String INSERT_TS_PORT_COST = "CREATE TABLE jv_ts_port_cost_Bk AS  select * from jv_ts_port_cost";
	
	
	public static final String LASHING_GALEX_CIX_NEW ="select round(tcAmountOpr,2) as tcAmountOpr from get_lashing_cost(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String LASHING_GALEX_CIX_LOAD ="select round(tcAmountOpr,2) as tcAmountOpr from get_lashing_cost_load(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String LASHING_GALEX_CIX_DISCHARGE ="select round(tcAmountOpr,2) as tcAmountOpr from get_lashing_cost_discharge(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String TALLY_Berth_Date = "select to_char(berthed,'DD/MM/YYYY hh24:mi') berthed_date from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ?";
	
	public static final String TALLY_Berth_Count = "select count(berthed) from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ?";
	
	
	public static final String Agency_Crc_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40 from "
			+ "	other_port_cost where rate_type = 'AGENCY CRC' and pol = ? ), "
			+ "	b as(  select "
			+ " "
			+ "	'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and "
			+ "	coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40, "
			+ "	imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
			+ "	and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40, "
			+ "	di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			+ "	 from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) "
			+ "	  and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	) "
			+ "	,c as ( "
			+ "	select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "	from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType "
			+ "	), "
			+ "	d as ( "
			+ "	  "
			+ "	select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "	  "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "	di40C*imco_40R as di40A "
			+ "	from c ) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
	public static final String Agency_Crc_CNTAG_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40 from "
			+ "	other_port_cost where rate_type = 'AGENCY CRC' and pol = ? ), "
			+ "	b as(  select "
			+ " "
			+ "	'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and "
			+ "	coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40, "
			+ "	imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
			+ "	and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40, "
			+ "	di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			+ "	 from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) "
			+ "	  and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "	) "
			+ "	,c as ( "
			+ "	select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "	from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType "
			+ "	), "
			+ "	d as ( "
			+ "	  "
			+ "	select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "	  "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "	di40C*imco_40R as di40A "
			+ "	from c ) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	

	public static final String Tally_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where load_type = 'REGULAR' and rate_type = 'Tally' and pol = ? ), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '') "
			+ "			,c as ( "
			+ "			select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "			max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "			sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType), "
			+ "			d as ( "
			+ "			select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "			m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "			  "
			+ "			m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "			d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "			oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "			flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "			di40C*imco_40R as di40A "
			+ "			from c) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
	public static final String Tally_CNTAG_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where load_type = 'REGULAR' and rate_type = 'Tally' and pol = ? ), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' ) "
			+ "			,c as ( "
			+ "			select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "			max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "			sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType), "
			+ "			d as ( "
			+ "			select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "			m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "			  "
			+ "			m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "			d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "			oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "			flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "			di40C*imco_40R as di40A "
			+ "			from c) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
	public static final String Tally_SOBBO_breakup ="with a as (select from_dt , to_dt, pol,COALESCE(m20,0) m20,COALESCE(m40,0) m40,COALESCE(m45,0) m45,COALESCE(d20,0) d20,COALESCE(d40,0)d40, "
			+ "   COALESCE(d45,0) d45,COALESCE(r20,0) r20, "
                       + "    COALESCE(r40,0) r40,COALESCE(oog20,0) oog20,COALESCE(oog40,0) oog40,COALESCE(imco_20,0) imco_20,COALESCE(imco_40,0) imco_40, " 
                       + " COALESCE(flexi_20,0) flexi_20,COALESCE(flexi_40,0) flexi_40,COALESCE(di20,0) di20,COALESCE(di40,0) di40 from "
			+ "	other_port_cost where load_type = 'REGULAR' and rate_type = 'Tally' and pol = ? ), "
			+ "	b as( "
			+ " "
			+ "	select 'Load'::text as loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20) as d20,(d40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "	where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "	and mlo not in (select customer from thc_at_uqr_cost "
			+ "	where port=trim(?) and "
			+ "	sailing_dt between valid_from and coalesce(valid_till,now()) ) and approved_by is not null and approved_by<>'' "
			+ "	union all "
			+ " "
			+ "	select 'Discharge'::text as loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20) as d20,(d40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "	where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ?    and mlo not in (select customer from thc_at_uqr_cost "
			+ "	where port=trim(?) and "
			+ "	sailing_dt between valid_from and coalesce(valid_till,now()) ) and approved_by is not null and approved_by<>'' "
			+ "	union all "
			+ " "
			+ "	select 'Discharge'::text as loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20) as d20,(d40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "	where approved_by is not null and  (voyage_id,pod,pod_seq::int) "
			+ "	in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "	where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y') "
			+ "	AND SLOT_CODE='BA1000'   and mlo not in (select customer from thc_at_uqr_cost "
			+ "	where port=trim(?) and "
			+ "	sailing_dt between valid_from and coalesce(valid_till,now()) ) and approved_by is not null and approved_by<>'' "
			+ " "
			+ "	) "
			+ "	,c as ( "
			+ "	select b.pol,b.voyage_id,PORT_SEQUENCE, loadType, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(a.di20) di20R,max(a.di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(b.di20) di20C,sum(b.di40) di40C "
			+ "	from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.loadType "
			+ "	), "
			+ "	d as ( "
			+ "	select c.pol,c.voyage_id,c.PORT_SEQUENCE,loadType,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ " "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*di20R as di20A, "
			+ "	di40C*di40R as di40A "
			+ "	from c) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
	
	public static final String Tally_KRPUS_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40 from "
			+ "	other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "	b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE =? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK'and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '') "
			+ "	,c as ( "
			+ "	select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "	from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType), "
			+ "	d as ( "
			+ "	select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "	  "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "	di40C*imco_40R as di40A "
			+ "	from c) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
//	public static final String Terminal_Stevedore_breakup_THLCH ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
//			+ "flexi_20,flexi_40 from "
//			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
//			+ "b as( "
//			+ " with t as( "
//			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and shipment = 'HK/FO' "
//			+ "union all "
//			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
//			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
//			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
//			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
//			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
//			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and shipment = 'HK/FO' "
//			+ "union all "
//			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
//			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
//			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
//			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
//			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment = 'HK/FO' "
//			+ ")dis  group by load_type,pod "
//			+ ") "
//			+ ",t1 as ( "
//			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
//			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
//			+ "union all "
//			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
//			+ "union all "
//			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
//			+ "union all "
//			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
//			+ ") "
//			+ ", t2 as ( "
//			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
//			+ ",t3 as( "
//			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
//			+ "union all "
//			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
//			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
//			+ "  "
//			+ ") "
//			+ ",c as ( "
//			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
//			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
//			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
//			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
//			+ ",d as ( "
//			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
//			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
//			+ "  "
//			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
//			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
//			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
//			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
//			+ "di40C*imco_40R as di40A "
//			+ "from c) "
//			+ "select load_type as voyageNo,pol, "
//			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
//			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
//			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
//			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
//			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
//			+ "	GROUP BY d.pol,load_type order by load_type desc";
	
	public static final String Terminal_Stevedore_breakup_THLCH = " select voyageno as voyageNo, pol as pol, m20c as m20C, m40c as m40C, m45c as m45C, d20c as d20C, "
			+ " d40c as d40C, d45c as d45C, r20c as r20C, r40c as r40C, oog20c as oog20C, oog40c as oog40C, imco_20c as imco_20C, imco_40c as imco_40C, "
			+ " flexi_20c as flexi_20C, flexi_40c as flexi_40C, di20c as di20C, di40c as di40C, m20r as m20R, m40r as m40R, m45r as m45R, d20r as d20R, "
			+ " d40r as d40R, d45r as d45R, r20r as r20R, r40r as r40R, oog20r as oog20R, oog40r as oog40R, imco_20r as imco_20R, imco_40r as imco_40R, "
			+ " flexi_20r as flexi_20R, flexi_40r as flexi_40R, di20r as di20R, di40r as di40R, m20a as m20A, m40a as m40A, m45a as m45A, d20a as d20A, "
			+ " d40a as d40A, d45a as d45A, r20a as r20A, r40a as r40A, oog20a as oog20A, oog40a as oog40A, imco_20a as imco_20A, imco_40a as imco_40A, "
			+ " flexi_20a as flexi_20A, flexi_40a as flexi_40A, di20a as di20A, di40a as di40A, tcamount as tcAmount from get_terminal_stevedore_cost_thlch_pop_up (?,?,?) ";
	
	// ADDED BY SUGAND
	
	public static final String Terminal_Stevedore_breakup_THAI ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where subslot = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where subslot = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? "
			+ "union all "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND subslot='BA1000' "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "select load_type as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,load_type order by load_type desc";
	
	public static final String Terminal_Stevedore_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and load_type='REGULAR' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,CASE WHEN (? = 'ELDA-02318' and ? = 'CNDCB' and ? = '6') THEN '2023-05-01 00:00:00' ELSE sailing_dt END AS sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge' as load_type,CASE WHEN (? = 'ELDA-02318' and ? = 'CNDCB' and ? = '6') THEN '2023-05-01 00:00:00' ELSE sailing_dt END AS sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "select load_type as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,load_type order by load_type desc";
	
	public static final String Terminal_Stevedore_breakup_SOBBO ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and case when sailing_dt::date >= '2023-04-01' then mlo not in ('C00042') else mlo not in ('C00042','C00756') end "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and case when sailing_dt::date >= '2023-04-01' then mlo not in ('C00042') else mlo not in ('C00042','C00756') end "
			+ "union all "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and case when sailing_dt::date >= '2023-04-01' then mlo not in ('C00042') else mlo not in ('C00042','C00756') end "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "select load_type as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,load_type order by load_type desc";
	
	public static final String Terminal_Stevedore_CNTAG_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ "union all "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,d20 as d20,d40 as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and shipment <> 'FI/CY' "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "select load_type as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,load_type order by load_type desc";
	
	public static final String Terminal_Stevedore_VPA_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "		select pol,voyage_id,PORT_SEQUENCE, "
			+ "		max(m20C) import_m20,max(m40C) import_m40,max(m45C) import_m45,max(d20C) import_d20,max(d40C) import_d40,max(d45C) import_d45,max(r20C) import_r20,max(r40C) import_r40,max(oog20C) import_oog20,max(oog40C) import_oog40,max(imco_20C) import_imco20,max(imco_40C) import_imco40,max(flexi_20C) import_flexi20,max(flexi_40C) import_flexi40,max(di20C) import_di20,max(di40C) import_di40, "
			+ "		  "
			+ "		max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, "
			+ "		  "
			+ "		max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "		  "
			+ "		COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "		GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	public static final String Terminal_Stevedore_THLCH_VPA_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as( "
			+ " with t as( "
			+ " select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and shipment like 'HK%' "
			+ "union all "
			+ "select 'Discharge' as load_type,max(sailing_dt) sailing_dt,max(voyage_id) voyage_id,pod,'0'::text as pod_seq,''::text as pol,''::text as fpod, "
			+ "sum(m20) as m20,sum(m40) as m40,sum(m45) as m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) as d45,sum(r20) as r20,sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40,sum(imco_20) as imco_20,sum(imco_40) as imco_40, "
			+ "sum(flexi_20) as flexi_20,sum(flexi_40) as flexi_40,sum(di20) as di20,sum(di40) as di40 from ( "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ "where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge' as load_type,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,di20,di40 from loading_summary "
			+ " where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ ")dis  group by load_type,pod "
			+ ") "
			+ ",t1 as ( "
			+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
			+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ "union all "
			+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
			+ "union all "
			+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
			+ ") "
			+ ", t2 as ( "
			+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
			+ ",t3 as( "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
			+ "union all "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
			+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
			+ "  "
			+ ") "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
			+ ",d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "  "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "		select pol,voyage_id,PORT_SEQUENCE, "
			+ "		max(m20C) import_m20,max(m40C) import_m40,max(m45C) import_m45,max(d20C) import_d20,max(d40C) import_d40,max(d45C) import_d45,max(r20C) import_r20,max(r40C) import_r40,max(oog20C) import_oog20,max(oog40C) import_oog40,max(imco_20C) import_imco20,max(imco_40C) import_imco40,max(flexi_20C) import_flexi20,max(flexi_40C) import_flexi40,max(di20C) import_di20,max(di40C) import_di40, "
			+ "		  "
			+ "		max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, "
			+ "		  "
			+ "		max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "		  "
			+ "		COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "		GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Lashing_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "	flexi_20,flexi_40 from "
			+ "	other_port_cost where rate_type = 'Lashing' and pol = ? ), "
			+ "	b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "	union all "
			+ "	 select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in ( select case when (select min(port_sequence::int) as no from voyage_port  where voyage_id =?  and  from_port_id=?)=?::int then "
			+ "     (select pre_voyage from voyage where voyage_id=?)  else 'NONE'::text end  as  pre_voyage) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK'and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '') "
			+ "	,c as ( "
			+ "	select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "	from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType "
			+ "	),d as ( "
			+ "	  "
			+ "	select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "	  "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "	di40C*imco_40R as di40A "
			+ "	from c ) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";
	
	
	public static final String Lashing_galexCix_breakup ="with a as (select '01/01/2018' , now(), ?, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
			+ "	3 as flexi_20,3 as flexi_40 ), "
			+ "	b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
			+ "	union all "
			+ "	select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in ( select case when (select min(port_sequence::int) as no from voyage_port  where voyage_id =?  and  from_port_id=?)=?::int then "
			+ "     (select pre_voyage from voyage where voyage_id=?)  else 'NONE'::text end  as  pre_voyage) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
			+ "	,c as ( "
			+ "	select loadType,b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "	max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "	sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "	from b inner join a on ? = b.pol where coalesce(sailing_dt , now()) between '01/01/2018' and now() GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,loadType) "
			+ "	, "
			+ "	d as ( "
			+ "	  "
			+ "	select loadType,c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "	m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ "	  "
			+ "	m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "	d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "	oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "	flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "	di40C*imco_40R as di40A "
			+ "	from c ) "
			+ "select loadType as voyageNo,pol, "
			+ "	max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C, "
			+ "	max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ "	max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ "	max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ "        COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "	GROUP BY d.pol,loadType order by loadType desc";

	public static final String Terminal_Stevedore_CNNGB_breakup = "with t1 as ( "
			+ "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'REGULAR' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type ='REGULAR'), "
			+ "b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=?  and flag ='0' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag ='0' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			+ " from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ " where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id='CNNGB' and is_next_voyage='Y') "
			+ " AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag ='0') "
			+ ",c as ( "
			+ "select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select loadType voyageNo, pol,port_sequence, "
			+ "sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ "  "
			+ "t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type <>'REGULAR'), "
			+ "b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=? and flag :: numeric > 0 and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag :: numeric > 0 "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag :: numeric > 0) "
			+ ",c as ( "
			+ "select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select loadType as voyageNo, pol,port_sequence, "
			+ "sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol,port_sequence asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ "  "
			+ ",CNNGB as ( "
			+ "select t1.voyageNo, t1.pol, t1.port_sequence, "
			+ "sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "   "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'REGULAR' as loadType from t1 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "union all "
			+ "  "
			+ "select t2.voyageNo, t2.pol,t2.port_sequence, "
			+ "sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'TRANSHIPMENT' as loadType from t2 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t2.m20A,t2.m40A,t2.m45A,t2.d20A,t2.d40A,t2.d45A,t2.r20A,t2.r40A,t2.oog20A,t2.oog40A,t2.imco20A,t2.imco40A,t2.flexi20A,t2.flexi40A,t2.di20A,t2.di40A  order by voyageNo, pol asc "
			+ ") "
			+ "select voyageno,sum(m20c) m20c,max(m20r) m20r,sum(m20a) m20a,sum(m40c) m40c,max(m40r) m40r,sum(m40a) m40a,sum(m45c) m45c,max(m45r) m45r,sum(m45a) m45a,  "
			+ "sum(d20c) d20c,max(d20r) d20r,sum(d20a) d20a,sum(d40c) d40c, "
			+ "max(d40r) d40r,sum(d40a) d40a,sum(d45c) d45c,max(d45r) d45r,sum(d45a) d45a,sum(r20c) r20c,max(r20r) r20r,sum(r20a) r20a,sum(r40c) r40c, "
			+ "max(r40r) r40r,sum(r40a) r40a,sum(oog20c) oog20c,max(oog20r) oog20r, "
			+ "sum(oog20a) oog20a,sum(oog40c) oog40c,max(oog40r) oog40r,sum(oog40a) oog40a,sum(imco_20c) imco_20c,max(imco_20r) imco_20r,sum(imco20a) imco20a, "
			+ "sum(imco_40c) imco_40c,max(imco_40r) imco_40r,sum(imco40a) imco40a, "
			+ "sum(flexi_20c) flexi_20c,max(flexi_20r) flexi_20r,sum(flexi20a) flexi20a,sum(flexi_40c) flexi_40c,max(flexi_40r) flexi_40r,sum(flexi40a) flexi40a,sum(di20c) di20c, "
			+ "max(di20r) di20r,sum(di20a) di20a,sum(di40c) di40c,sum(di40r) di40r,sum(di40a) di40a,sum(tcamount) tcamount "
			+ " from CNNGB  group by voyageno  order by voyageno desc";
	
	
	
	public static final String Terminal_Stevedore_CNNGB_breakup_VPA = "with t1 as ( "
			+ "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'REGULAR' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type ='REGULAR'), "
			+ "b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=?  and flag ='0' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag ='0' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			+ " from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ " where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id='CNNGB' and is_next_voyage='Y') "
			+ " AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag ='0') "
			+ ",c as ( "
			+ "select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select loadType voyageNo, pol,port_sequence, "
			+ "sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ "  "
			+ "t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type <>'REGULAR'), "
			+ "b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=? and flag :: numeric > 0 and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag :: numeric > 0 "
			+ "union all "
			+ "select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' and flag :: numeric > 0) "
			+ ",c as ( "
			+ "select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select loadType as voyageNo, pol,port_sequence, "
			+ "sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol,port_sequence asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ "  "
			+ ",CNNGB as ( "
			+ "select t1.voyageNo, t1.pol, t1.port_sequence, "
			+ "sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "   "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'REGULAR' as loadType from t1 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "union all "
			+ "  "
			+ "select t2.voyageNo, t2.pol,t2.port_sequence, "
			+ "sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'TRANSHIPMENT' as loadType from t2 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t2.m20A,t2.m40A,t2.m45A,t2.d20A,t2.d40A,t2.d45A,t2.r20A,t2.r40A,t2.oog20A,t2.oog40A,t2.imco20A,t2.imco40A,t2.flexi20A,t2.flexi40A,t2.di20A,t2.di40A  order by voyageNo, pol asc "
			+ " ) "
			+ " select voyageNo, "
			+ " sum(m20C) import_m20,sum(m40C) import_m40,sum(m45C) import_m45,sum(d20C) import_d20,sum(d40C) import_d40,sum(d45C) import_d45,sum(r20C) import_r20,sum(r40C) import_r40,sum(oog20C) import_oog20,sum(oog40C) import_oog40,sum(imco_20C) import_imco20,sum(imco_40C) import_imco40,sum(flexi_20C) import_flexi20,sum(flexi_40C) import_flexi40,sum(di20C) import_di20,sum(di40C) import_di40, " 
			+ " max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, " 
			+ " sum(m20A) m20A,sum(m40A) m40A,sum(m45A) m45A,sum(d20A) d20A,sum(d40A) d40A,sum(d45A) d45A,sum(r20A) r20A,sum(r40A) r40A,sum(oog20A) oog20A,sum(oog40A) oog40A,sum(imco20A) imco_20A,sum(imco40A) imco_40A,sum(flexi20A) flexi_20A,sum(flexi40A) flexi_40A,sum(di20A) di20A,sum(di40A) di40A,  "
			+ " COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco40A+imco20A+flexi20A+flexi40A+ di20A+di40A),'0') as tcAmount from CNNGB  group by voyageNo  order by voyageNo desc ";
	
	
	
	
	public static final String Terminal_Stevedore_CNSHK_breakup = "with t1 as ( "
			+ "			with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40,'REGULAR' from "
			+ "			other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type ='REGULAR'), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=?  and flag ='0' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag ='0' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
			+ "			,c as ( "
			+ "			select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "			b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "			b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "			a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "			b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "			d as (select loadType,case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
			+ "			sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "			sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "			sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "			sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "			sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "			sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "			sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "			sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "			sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "			sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "			sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "			sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "			sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "			sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "			sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "			sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "			from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol asc) "
			+ "			select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ "			  "
			+ "			t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "			other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type <>'REGULAR'), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=? and flag :: numeric > 0 "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag :: numeric > 0 "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
			+ "			,c as ( "
			+ "			select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "			b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "			b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "			a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "			b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "			d as (select loadType,case when voyage_id =? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
			+ "			sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "			sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "			sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "			sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "			sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "			sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "			sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "			sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "			sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "			sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "			sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "			sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "			sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "			sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "			sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "			sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "			from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol,port_sequence asc) "
			+ "			select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ "			  "
			+ "			,CNSHK as ( "
			+ "			select t1.voyageNo, t1.pol, t1.port_sequence, "
			+ "			sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "			sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "			sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "			sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "			sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "			sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "			sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "			sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "			sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "			sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "			sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "			sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "			sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "			sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "			sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "			sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "			   "
			+ "			(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "			'REGULAR' as loadType from t1 "
			+ "			group by voyageNo,pol,port_sequence "
			+ "			,t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "			union all "
			+ "			  "
			+ "			select t2.voyageNo, t2.pol,t2.port_sequence, "
			+ "			sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "			sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "			sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "			sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "			sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "			sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "			sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "			sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "			sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "			sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "			sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "			sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "			sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "			sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "			sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "			sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "			(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "			'TRANSHIPMENT' as loadType from t2 "
			+ "			group by voyageNo,pol,port_sequence "
			+ "			,t2.m20A,t2.m40A,t2.m45A,t2.d20A,t2.d40A,t2.d45A,t2.r20A,t2.r40A,t2.oog20A,t2.oog40A,t2.imco20A,t2.imco40A,t2.flexi20A,t2.flexi40A,t2.di20A,t2.di40A  order by voyageNo, pol asc "
			+ "			) "
			+ "select voyageno,sum(m20c) m20c,max(m20r) m20r,sum(m20a) m20a,sum(m40c) m40c,max(m40r) m40r,sum(m40a) m40a,sum(m45c) m45c,max(m45r) m45r,sum(m45a) m45a,  "
			+ "sum(d20c) d20c,max(d20r) d20r,sum(d20a) d20a,sum(d40c) d40c, "
			+ "max(d40r) d40r,sum(d40a) d40a,sum(d45c) d45c,max(d45r) d45r,sum(d45a) d45a,sum(r20c) r20c,max(r20r) r20r,sum(r20a) r20a,sum(r40c) r40c, "
			+ "max(r40r) r40r,sum(r40a) r40a,sum(oog20c) oog20c,max(oog20r) oog20r, "
			+ "sum(oog20a) oog20a,sum(oog40c) oog40c,max(oog40r) oog40r,sum(oog40a) oog40a,sum(imco_20c) imco_20c,max(imco_20r) imco_20r,sum(imco20a) imco20a, "
			+ "sum(imco_40c) imco_40c,max(imco_40r) imco_40r,sum(imco40a) imco40a, "
			+ "sum(flexi_20c) flexi_20c,max(flexi_20r) flexi_20r,sum(flexi20a) flexi20a,sum(flexi_40c) flexi_40c,max(flexi_40r) flexi_40r,sum(flexi40a) flexi40a,sum(di20c) di20c, "
			+ "max(di20r) di20r,sum(di20a) di20a,sum(di40c) di40c,sum(di40r) di40r,sum(di40a) di40a,sum(tcamount) tcamount "
			+ " from CNSHK  group by voyageno  order by voyageno desc";
	
	
	public static final String Terminal_Stevedore_CNSHK_VPA_breakup = "with t1 as ( "
			+ "			with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40,'REGULAR' from "
			+ "			other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type ='REGULAR'), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=?  and flag ='0' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag ='0' "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
			+ "			,c as ( "
			+ "			select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "			b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "			b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "			a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "			b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "			d as (select loadType,case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
			+ "			sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "			sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "			sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "			sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "			sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "			sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "			sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "			sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "			sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "			sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "			sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "			sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "			sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "			sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "			sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "			sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "			from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol asc) "
			+ "			select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ "			  "
			+ "			t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "			other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type <>'REGULAR'), "
			+ "			b as(  select 'Load'::text loadType,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=? and flag :: numeric > 0 "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag :: numeric > 0 "
			+ "			union all "
			+ "			select 'Discharge'::text loadType,sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
			+ "			,c as ( "
			+ "			select loadType,concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "			b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "			b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "			a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "			b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "			from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "			d as (select loadType,case when voyage_id =? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
			+ "			sum(m20cnt)as m20C,max(m20)as m20R,sum(m20cnt) * max(m20) as m20A, "
			+ "			sum(m40cnt)as m40C,max(m40)as m40R,sum(m40cnt) * max(m40) as m40A, "
			+ "			sum(m45cnt)as m45C,max(m45)as m45R,sum(m45cnt) * max(m45) as m45A, "
			+ "			sum(d20cnt)as d20C,max(d20)as d20R,sum(d20cnt) * max(d20) as d20A, "
			+ "			sum(d40cnt)as d40C,max(d40)as d40R,sum(d40cnt) * max(d40) as d40A, "
			+ "			sum(d45cnt)as d45C,max(d45)as d45R,sum(d45cnt) * max(d45) as d45A, "
			+ "			sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt) * max(r20) as r20A, "
			+ "			sum(r40cnt)as r40C,max(r40)as r40R,sum(r40cnt) * max(r40) as r40A, "
			+ "			sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt) * max(oog20) as oog20A, "
			+ "			sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt) * max(oog40) as oog40A, "
			+ "			sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt) * max(imco_20) as imco20A, "
			+ "			sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt) * max(imco_40) as imco40A, "
			+ "			sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt) * max(flexi_20) as flexi20A, "
			+ "			sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt) * max(flexi_40) as flexi40A, "
			+ "			sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt) * max(di20) as di20A, "
			+ "			sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt) * max(di40) as di40A "
			+ "			from c group by voyage_id,pol,port_sequence,loadType order by voyage_id, pol,port_sequence asc) "
			+ "			select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ "			  "
			+ "			,CNSHK as ( "
			+ "			select t1.voyageNo, t1.pol, t1.port_sequence, "
			+ "			sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "			sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "			sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "			sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "			sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "			sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "			sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "			sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "			sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "			sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "			sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "			sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "			sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "			sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "			sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "			sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "			   "
			+ "			(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "			'REGULAR' as loadType from t1 "
			+ "			group by voyageNo,pol,port_sequence "
			+ "			,t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "			union all "
			+ "			  "
			+ "			select t2.voyageNo, t2.pol,t2.port_sequence, "
			+ "			sum(m20C)as m20C,max(m20R)as m20R,sum(m20C) * max(m20R) as m20A, "
			+ "			sum(m40C)as m40C,max(m40R)as m40R,sum(m40C) * max(m40R) as m40A, "
			+ "			sum(m45C)as m45C,max(m45R)as m45R,sum(m45C) * max(m45R) as m45A, "
			+ "			sum(d20C)as d20C,max(d20R)as d20R,sum(d20C) * max(d20R) as d20A, "
			+ "			sum(d40C)as d40C,max(d40R)as d40R,sum(d40C) * max(d40R) as d40A, "
			+ "			sum(d45C)as d45C,max(d45R)as d45R,sum(d45C) * max(d45R) as d45A, "
			+ "			sum(r20C)as r20C,max(r20R)as r20R,sum(r20C) * max(r20R) as r20A, "
			+ "			sum(r40C)as r40C,max(r40R)as r40R,sum(r40C) * max(r40R) as r40A, "
			+ "			sum(oog20C)as oog20C,max(oog20R)as oog20R,sum(oog20C) * max(oog20R) as oog20A, "
			+ "			sum(oog40C)as oog40C,max(oog40R)as oog40R,sum(oog40C) * max(oog40R) as oog40A, "
			+ "			sum(imco_20C)as imco_20C,max(imco_20R)as imco_20R,sum(imco_20C) * max(imco_20R) as imco20A, "
			+ "			sum(imco_40C)as imco_40C,max(imco_40R)as imco_40R,sum(imco_40C) * max(imco_40R) as imco40A, "
			+ "			sum(flexi_20C)as flexi_20C,max(flexi_20R)as flexi_20R,sum(flexi_20C) * max(flexi_20R) as flexi20A, "
			+ "			sum(flexi_40C)as flexi_40C,max(flexi_40R)as flexi_40R,sum(flexi_40C) * max(flexi_40R) as flexi40A, "
			+ "			sum(di20C)as di20C,max(di20R)as di20R,sum(di20C) * max(di20R) as di20A, "
			+ "			sum(di40C)as di40C,max(di40R)as di40R,sum(di40C) * max(di40R) as di40A, "
			+ "			(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "			'TRANSHIPMENT' as loadType from t2 "
			+ "			group by voyageNo,pol,port_sequence "
			+ "			,t2.m20A,t2.m40A,t2.m45A,t2.d20A,t2.d40A,t2.d45A,t2.r20A,t2.r40A,t2.oog20A,t2.oog40A,t2.imco20A,t2.imco40A,t2.flexi20A,t2.flexi40A,t2.di20A,t2.di40A  order by voyageNo, pol asc "
			+ "			) "
			+ " select voyageNo, "
			+ " sum(m20C) import_m20,sum(m40C) import_m40,sum(m45C) import_m45,sum(d20C) import_d20,sum(d40C) import_d40,sum(d45C) import_d45,sum(r20C) import_r20,sum(r40C) import_r40,sum(oog20C) import_oog20,sum(oog40C) import_oog40,sum(imco_20C) import_imco20,sum(imco_40C) import_imco40,sum(flexi_20C) import_flexi20,sum(flexi_40C) import_flexi40,sum(di20C) import_di20,sum(di40C) import_di40, " 
			+ " max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, " 
			+ " sum(m20A) m20A,sum(m40A) m40A,sum(m45A) m45A,sum(d20A) d20A,sum(d40A) d40A,sum(d45A) d45A,sum(r20A) r20A,sum(r40A) r40A,sum(oog20A) oog20A,sum(oog40A) oog40A,sum(imco20A) imco_20A,sum(imco40A) imco_40A,sum(flexi20A) flexi_20A,sum(flexi40A) flexi_40A,sum(di20A) di20A,sum(di40A) di40A,  "
			+ " COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco40A+imco20A+flexi20A+flexi40A+ di20A+di40A),'0') as tcAmount from CNSHK  group by voyageNo  order by voyageNo desc ";
	
	
	
	public static final String Tally_KRPUS_Additional_Charge = "with a as (select description,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "vw_krpus_tally_additional_rate ), "
	+ "b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=?  group by voyage,port,description) "
	+ ",c as ( "
	+ "select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
	+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
	+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40, "
	+ "b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description) "
	+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c";
	
	
	public static final String Lashing_KRPUS_Additional_Charge = "with a as (select description,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "vw_krpus_lashing_additional_rate), "
	+ "b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=?  group by voyage,port,description) "
	+ ",c as ( "
	+ "select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
	+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
	+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40, "
	+ "b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description) "
	+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c";

	public static final String CNSHA_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges tc where \r\n" + 
			" description = rate_type and pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;


	public static final String CNDCB_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_DCB tc where \r\n" + 
			" description = rate_type and pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;

	public static final String CNNGB_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_NGB tc where \r\n" + 
			" description = rate_type and pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;
	public static final String CNTAO_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_TAO tc where \r\n" + 
			" description = rate_type and pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;
	public static final String CNXMN_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_XMN tc where \r\n" + 
			" description = rate_type and pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;
//	public static final String CNDCB_Additional_Charge = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_DCB tc where \r\n" + 
//			" pol = ?),     b as(  select voyage,port,description,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence= ?  group by voyage,port,description)   ,c as (  select b.port,b.voyage,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20,   b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40,   b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco20 * a.imco_20 as imco_20,b.imco40*a.imco_40 as imco_40,    b.flexi20*a.flexi_40 as flexi_20,b.flexi40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40     from b inner join a on a.pol= b.port where a.description=b.description) 	 	  select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c " 	;



	public static final String Additional_Charge_Tally_Load_breakup = "with a as (select tally_id,description,additional_charges,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "vw_krpus_tally_additional_rate where ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt)), "
			+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=? and load_type = 'Load' and cost_type='Tally' group by voyage,port,description,port_seq,load_type,cost_type ) "
			+ ",c as ( select a.tally_id,b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges,load_type,cost_type costType, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_seq,description,additional_charges,load_type,cost_type,tally_id order by tally_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String Additional_Charge_Tally_Discharge_breakup = "with a as (select tally_id,description,additional_charges,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "vw_krpus_tally_additional_rate where ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt)), "
			+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=? and load_type = 'Discharge' and cost_type='Tally' group by voyage,port,description,port_seq,load_type,cost_type ) "
			+ ",c as ( select a.tally_id,b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges,load_type,cost_type costType, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_seq,description,additional_charges,load_type,cost_type,tally_id order by tally_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String Additional_Charge_Lashing_Load_breakup = "with a as (select lashing_id,description,additional_charges,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "vw_krpus_lashing_additional_rate where ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt)), "
	+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=? and load_type = 'Load' and cost_type='Lashing' group by voyage,port,description,port_seq,load_type,cost_type ) "
	+ ",c as ( select a.lashing_id,b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges,load_type,cost_type costType, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_seq,description,additional_charges,load_type,cost_type,lashing_id order by lashing_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String Additional_Charge_Lashing_Discharge_breakup = "with a as (select lashing_id,description,additional_charges,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "vw_krpus_lashing_additional_rate where ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt)), "
			+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_seq=? and load_type = 'Discharge' and cost_type='Lashing' group by voyage,port,description,port_seq,load_type,cost_type ) "
			+ ",c as ( select a.lashing_id,b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges,load_type,cost_type costType, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_seq,description,additional_charges,load_type,cost_type,lashing_id order by lashing_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNSHA_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges tc where "
	+ "description = rate_type and pol = ?  and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt)), "
	+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
	+ ",c as ( select a.china_additional_charges_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_id order by china_additional_charges_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNSHA_AC_Stevedore_Discharge_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Discharge' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_id order by china_additional_charges_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNDCB_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_dcb_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_dcb tc where "
	+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt) ), "
	+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
	+ ",c as ( select a.china_additional_charges_dcb_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_dcb_id order by china_additional_charges_dcb_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNDCB_AC_Stevedore_Discharge_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_dcb_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_dcb tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Discharge' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_dcb_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_dcb_id order by china_additional_charges_dcb_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNNGB_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_ngb_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_ngb tc where "
	+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt) ), "
	+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
	+ ",c as ( select a.china_additional_charges_ngb_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_ngb_id order by china_additional_charges_ngb_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	public static final String CNSHK_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_ngb_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_ngb tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_ngb_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_ngb_id order by china_additional_charges_ngb_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	
	public static final String CNNGB_AC_Stevedore_Discharge_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_ngb_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_ngb tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Discharge' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_ngb_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_ngb_id order by china_additional_charges_ngb_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	
	public static final String CNTAO_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_tao_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_tao tc where "
	+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt) ), "
	+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
	+ ",c as ( select a.china_additional_charges_tao_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_tao_id order by china_additional_charges_tao_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNTAO_AC_Stevedore_Discharge_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_tao_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_tao tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Discharge' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_tao_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_tao_id order by china_additional_charges_tao_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNXMN_AC_Stevedore_Load_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_xmn_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_xmn tc where "
			+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pol = ? and port_sequence=?) between from_dt and to_dt) ), "
			+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Load' group by voyage,port,description,port_sequence ) "
			+ ",c as ( select a.china_additional_charges_xmn_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
			+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
			+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
			+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
			+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
			+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.port where a.description=b.description), "
			+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
			+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
			+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
			+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
			+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
			+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
			+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
			+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
			+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
			+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
			+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
			+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
			+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
			+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
			+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
			+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
			+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
			+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_xmn_id order by china_additional_charges_xmn_id) "
			+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	
	public static final String CNXMN_AC_Stevedore_Discharge_breakup ="with a as (select from_dt , to_dt, pol,description,additional_charges,china_additional_charges_xmn_id, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_xmn tc where "
	+ "description = rate_type and pol = ? and ((select max(sailing_dt) from loading_summary where voyage_id=? and pod = ? and pod_seq=?) between from_dt and to_dt) ), "
	+ "b as(select voyage,port,description,'','',port_sequence,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence=? and load_type = 'Discharge' group by voyage,port,description,port_sequence ) "
	+ ",c as ( select a.china_additional_charges_xmn_id,b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
	+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
	+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
	+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
	+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
	+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
	+ "from b inner join a on a.pol= b.port where a.description=b.description), "
	+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges, "
	+ "sum(m20Cnt)as m20C,max(m20)as m20R,sum(m20Cnt)*max(m20) as m20A, "
	+ "sum(m40Cnt)as m40C,max(m40)as m40R,sum(m40Cnt)*max(m40) as m40A, "
	+ "sum(m45Cnt)as m45C,max(m45)as m45R,sum(m45Cnt)*max(m45) as m45A, "
	+ "sum(d20Cnt)as d20C,max(d20)as d20R,sum(d20Cnt)*max(d20) as d20A, "
	+ "sum(d40Cnt)as d40C,max(d40)as d40R,sum(d40Cnt)*max(d40)as d40A, "
	+ "sum(d45Cnt)as d45C,max(d45)as d45R,sum(d45Cnt)*max(d45)as d45A, "
	+ "sum(r20cnt)as r20C,max(r20)as r20R,sum(r20cnt)*max(r20)as r20A, "
	+ "sum(r40cnt)as r40C,max(r40)as r40R,sum(r40Cnt)*max(r40)as r40A, "
	+ "sum(oog20cnt)as oog20C,max(oog20)as oog20R,sum(oog20cnt)*max(oog20) as oog20A, "
	+ "sum(oog40cnt)as oog40C,max(oog40)as oog40R,sum(oog40cnt)*max(oog40)as oog40A, "
	+ "sum(imco_20cnt)as imco_20C,max(imco_20)as imco_20R,sum(imco_20cnt)*max(imco_20)as imco20A, "
	+ "sum(imco_40cnt)as imco_40C,max(imco_40)as imco_40R,sum(imco_40cnt)*max(imco_40)as imco40A, "
	+ "sum(flexi_20cnt)as flexi_20C,max(flexi_20)as flexi_20R,sum(flexi_20cnt)*max(flexi_20)as flexi20A, "
	+ "sum(flexi_40cnt)as flexi_40C,max(flexi_40)as flexi_40R,sum(flexi_40cnt)*max(flexi_40)as flexi40A, "
	+ "sum(di20cnt)as di20C,max(di20)as di20R,sum(di20cnt)*max(di20)as di20A, "
	+ "sum(di40cnt)as di40C,max(di40)as di40R,sum(di40cnt)*max(di40)as di40A "
	+ "from c group by voyage,pol,port_sequence,description,additional_charges,china_additional_charges_xmn_id order by china_additional_charges_xmn_id) "
	+ "select *,d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A total from d";
	
	public static final String Ts_THC_Cost_Count =   "select sum(cnt) from ( "
			+ "select  count(*) cnt from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port = ? "
			+ "union all "
			+ "select  count(*) cnt from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( "
			+ "select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) " 
			+ " and from_port_id=? and is_next_voyage='Y')) A";
	
	public static final String Ts_THC_Cost_Count_DA =   "select sum(cnt) from ( "
			+ "select  count(*) cnt from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port1 = ? "
			+ "union all "
			+ "select  count(*) cnt from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( "
			+ "select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) " 
			+ " and from_port_id=? and is_next_voyage='Y')) A";
	
	
	public static final String slot_Cost_Count = "select count(*) from voyage voy INNER JOIN sector_master sm on sm.sector_code=voy.sector_id "
	+ "where voy.third_party='T' and sm.sec_CompaNy_Code in(select distinct company_code from company_master order by company_code asc) and "
	+ "voy.activity_Code='A0003' and upper(trim(voy.vessel_optr)) not in ('IWS') and voy.voyage_id= ?";
	
	public static final String getExpense_count = "select count(*) from disbursement_acct_exp_desc where desc_id = ? ";

	public static final String getExpense_description = "select exp_desc from disbursement_acct_exp_desc where desc_id = ? ";

	public static final String Import_Empty_Lift_on_Charge = "with a as (select from_dt , to_dt, pol,m20,m40,m45 from other_port_cost where rate_type = 'Import Empty Lift on Charge' and pol = ? ), "
	+ "b as( "
	+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45 from loading_summary where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '') "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45 "
	+ "from b inner join a on a.pol= b.pod where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
	+ "select COALESCE(sum(m20+m40+m45),'0') as tcAmountOpr from c";

	public static final String GET_DEBITNOTENUM  = "select hdr.pur_creditnote_no as debitNoteNumber  from purchase_creditnote_hdr hdr inner join purchase_creditnote_dtl dtl on hdr.pur_creditnote_no = dtl.pur_creditnote_no  where UPPER(dtl.pur_creditnote_narration) like ?    and  hdr.pur_creditnote_narration like ? order by hdr.pur_creditnote_no desc limit 1";

	public static final String GET_DEBITNOTENUM_COUNT  = "select count(*)  from purchase_creditnote_hdr hdr inner join purchase_creditnote_dtl dtl on hdr.pur_creditnote_no = dtl.pur_creditnote_no  where UPPER(dtl.pur_creditnote_narration) like ?    and  hdr.pur_creditnote_narration like ? ";

	public static final String GET_EXPENSE  = "select exp_desc from disbursement_acct_exp_desc where UPPER(desc_id) = ? or UPPER(exp_desc) =? ";
	
	public static final String Import_Empty_break_up  = "with a as (select from_dt , to_dt, pol,m20,m40,m45 from other_port_cost where rate_type = 'Import Empty Lift on Charge' and pol = ? ), "
			+ "b as(select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,pod_seq from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,pod_seq from loading_summary where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select check_pre_voy_discharge(?,?,?)) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '') "
			+ ",c as ( "
			+ "select b.pod , "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C "
			+ "from b inner join a on a.pol= b.pod where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pod), "
			+ "d as ( "
			+ "select c.pod,m20C, m40C, m45C, "
			+ "m20R, m40R, m45R, "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A "
			+ "from c) "
			+ "select pod, "
			+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C, "
			+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R, "
			+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A, "
			+ "COALESCE(sum(m20A+m40A+m45A),'0') as tcAmount from d "
			+ "GROUP BY d.pod";
	
// COMMENTED BY SUGAND	
//public static final String Check_Credittable = "select disbursement_code daCode,type_of_expenses expenseType,description expenseDesc,expense_code expense,account_head_code accountHeadCode,actual_bc_amount actualbcAmount,actual_tc_amount actualtcAmount,COALESCE(exp_bc_amount,0) bcAmount,currency_code currency,isTax chkIndTax,SERIAL_NO dtlSeqId,EXCHANGE_RATE exchangeRate,INV_NO invoiceNo,COALESCE(exp_tc_amount,0) tcAmount,COALESCE(tax_bc_amount,0) bcTax,"
//		+ "COALESCE(tax_tc_amount,0) tcTax,remarks remarks from disbursement_accounting_dtl where disbursement_code in (select disbursement_code from disbursement_accounting_hdr where voyage_id=? and port_id=? and port_sequence=?) and coalesce(status,'DS') <> 'R'";

	public static final String Check_Credittable = "select * from check_credit_table(?,?,?)";
	
//public static final String Check_Oprtable = "select DISBURSEMENT_CODE daCodeOpr,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
//+ "REF_ID as refIdOpr, "
//+ "CURRENCY_CODE as currencyOpr,EXCHANGE_RATE as exchangeRateOpr,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseTypeOpr, "
//+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqIdOpr,SUBGROUP_CODE as subGrpCodeOpr,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode, "
//+ "SECTOR as sectorCode, "
//+ "SUB_ACCOUNT_CODE as subAccountCodeOpr,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
//+ "CUSTOMER as customerCode, "
//+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
//+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequenceOpr,EXPENSE_CODE as expenseOpr, COALESCE(exp_tc_amount,0) as tcAmountOpr, "
//+ "COALESCE(exp_bc_amount,0) as bcAmountOpr,COALESCE(tax_tc_amount,0) as tcTaxOpr, "
//+ "COALESCE(tax_bc_amount,0) as bcTaxOpr,COALESCE(service_tax,0) as serviceTaxOpr,COALESCE(swachh_bharat_tax,0) as swachhBharatTaxOpr, "
//+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTaxOpr, isTax as chkIndTaxOpr, igst as igstOpr, sgst as sgstOpr, cgst as cgstOpr, is_inter_state isInterStateOpr, status statusOpr, "
//+ "actual_tc_amount as actualtcAmountOpr,actual_bc_amount as actualbcAmountOpr "
//+ "from DISBURSEMENT_ACCOUNTING_DTL dtl "
//+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
//+ " where coalesce(dtl.status,'DS') <> 'R' and DISBURSEMENT_CODE IN (select disbursement_code from disbursement_accounting_hdr where voyage_id=? and port_id=? and port_sequence=?) and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025') order by expenseOpr desc";

public static final String Check_Oprtable = "select * from check_operation_table(?,?,?)";

public static String GET_EST_AMT="select COALESCE(SUM(CHARGES),0) as CHARGES  from ( "
		+ "			select COALESCE((SUM(coalesce(CREDIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
		+ "			where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? "
		+ "			and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
		+ "			 "
		+ "			union "
		+ "			select COALESCE((SUM(coalesce(CREDIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
		+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
		+ "			and VOYAGE_CODE=? AND PORT_CODE=?  and   PORT_SEQ=? "
		+ " "
		+ "			union "
		+ " "
		+ "			select COALESCE((SUM(coalesce(CREDIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
		+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
		+ "			and VOYAGE_CODE=? AND PORT_CODE=?  and   ( PORT_SEQ is null or PORT_SEQ='') "
		+ "		 "
		+ ") aa";

public static String GET_EST_AMT_OPR = "select coalesce(sum(approved_amount),0) from estimates_dtl where voyage_code =? and port =? and port_sequence::character varying =? and costtype=? and journal_no<>''";


public static final String CHK_NEXT_VOYAGE = "select coalesce(is_next_voyage,'N') from voyage_port  where voyage_id = ? and port_sequence :: character varying = ?";


public static final String GET_THC_AT_UQR_COST_USD = "select  round(coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)),0) , 2) as bcAmountOpr from cal_thc_cost_optz(?,?,?)";

public static final String GET_THC_AT_UQR_COST_PSA_USD = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr from cal_thc_cost_psa_new(?,?,?) ";

public static final String GET_THC_AT_UQR_COST_PSA_PHC_USD = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr from cal_thc_cost_psa_PHC_new(?,?,?) "; //exchangerate


public static final String FILE_CHECK_COUNT = "select count(*) count from disbursement_files where disbursement_no =?";

public static final String FILE_CHECK_UPDATE ="update disbursement_accounting_hdr set is_submit = 'Pending' where disbursement_code = ?";

public static final String FILE_CHECK_SUBMIT ="select count(*) count from disbursement_accounting_hdr where is_submit='Submitted' and disbursement_code =?";

final static String SAVE_SUBMIT_DATE = "update DISBURSEMENT_ACCOUNTING_HDR set submitted_date=now(), submitted_by = ?, modified_date=now(), modified_by = ? where DISBURSEMENT_CODE=?";


public static final String CHECK_COMPANY ="select company_wise from voyage where voyage_id = ? limit 1";

public static final String CHECK_COMPANY1 ="select sec_company_code from sector_master where sector_code  = (select sector_id from voyage where voyage_id=?) limit 1";


final static String GET_VOYAGE_CMPY = "select voyage_id as id,voyage_id as text from voyage where sector_id in (select distinct sector_code from sector_master where sec_company_code = ?) order by voyage_id";

public static final String VESSEL_DA ="select sum(dd.amount_local) totalLocalAmount,sum(dd.amount_usd) totalUsdAmount,sum(actual_tc_amount) totalLocalAmount1,sum(actual_bc_amount) totalUsdAmount1,sum(dd.amount_local)-sum(actual_tc_amount) totalLocalAmount2,sum(dd.amount_usd)-sum(actual_bc_amount) totalUsdAmount2,is_submit status,vessel_name,ls.voyage_id voyageNo,ls.port_sequence||'-'||ls.pol portCode,to_char(sailing_dt,'dd/MM/yyyy') sailedDate, to_char(sailing_dt,'MM') mon, to_char(sailing_dt,'YYYY') yr,vm.vessel_code vesselCode from loading_summary ls "
		+ "inner join voyage vy on vy.voyage_id = ls.voyage_id "
		+ "left join vessel_master vm on vm.vessel_code = SPLIT_PART(ls.voyage_id, '-', 1) "
		+ "left join disbursement_accounting_hdr dh on dh.voyage_id = ls.voyage_id "
		+ "inner join disbursement_accounting_dtl dd on dd.disbursement_code = dh.disbursement_code "
		+ "where pol = ? and to_char(sailing_dt,'MM')=? and to_char(sailing_dt,'YYYY')=? and supplier_code =? and company_wise = ? group by ls.voyage_id,ls.pol,ls.port_sequence,sailing_dt,vessel_name,is_submit,vm.vessel_code order by ls.voyage_id,ls.port_sequence";

public static final String Agency_Monitoring_break_up = "with a as (select 'PSA'::text as pol,1 as m20,2 as m40,2 as m45 ), "
+ "b as("
	+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,pod_seq from loading_summary where "
	+ "slot_code ='BA1000' and voyage_id=? and "
	 + " pol in ('CNSHK','CNHUA','CNTSN','CNNGB','CNXMN','CNDCB','CNTAO','CNSHA','MYPKL','MYPKG','MYKCH','KRPUS','KRKAN','KRINC') "
	 + "),"
	 + "c as ( select b.pod , max(a.m20) m20R,max(a.m40) "
	+ " m40R,max(a.m45) m45R, sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C from b inner join a on 1=1"
	 + "GROUP BY b.pod), d as "
	 + "( select c.pod,m20C, m40C, m45C, m20R, m40R, m45R, m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A from c) "
	 + "select  max(m20C) m20C,max(m40C) m40C,max(m45C) m45C, max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,"
	  + "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A, COALESCE(sum(m20A+m40A+m45A),'0') as tcAmount from d "	;

public static final String GET_COMPANY_SHORT_NAME = "select short_name from company_master where company_code = ? limit 1";

public static final String GET_DISBURSEMENT_ACCT_DTL_POSTPONED_COUNT = "select count(*) from DISBURSEMENT_ACCOUNTING_DTL_POSTPONED  dtl "
		+ "			join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
		+ "			left join port_tariff_charge_amount ptc on ptc.charge_type = dtl.description and ptc.voyage=dtl.voyage and ptc.port=dtl.port "
		+ "			and ptc.port_sequence::character varying=dtl.port_sequence "
		+ "			where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";

public static final String GET_DISBURSEMENT_ACCT_DTL_POSTPONED = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId, "
		+ "CURRENCY_CODE as currency,dtl.EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType, "
		+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,dtl.VOYAGE as voyageCode,SECTOR as sectorCode, "
		+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,dtl.PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode, "
		+ "SUPPLIER as vendorCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
		+ "QUANTITY_FO as quantityFO,dtl.PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
		+ "COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
		+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount, COALESCE(bc_amount,0) as estBcAmt, round(COALESCE(bc_amount*dtl.EXCHANGE_RATE,0),2) as estTcAmt , true as select "
		+ ",round(COALESCE(exp_tc_amount*0.18,0),2) as tcTaxAsp,round(COALESCE(exp_bc_amount*0.18,0),2) as bcTaxAsp from DISBURSEMENT_ACCOUNTING_DTL_POSTPONED  dtl "
		+ "join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
		+ "left join port_tariff_charge_amount ptc on ptc.charge_type = dtl.description and ptc.voyage=dtl.voyage and ptc.port=dtl.port "
		+ "and ptc.port_sequence::character varying=dtl.port_sequence "
		+ "where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034') order by serial_no asc";

public static final String GET_DISBURSEMENT_ACCT_DTL_POSTPONED_OPR_COUNT = "select count(*) "
		+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
		+ "  where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";

public static final String GET_DISBURSEMENT_ACCT_DTL_OPR_POSTPONED = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
+ "REF_ID as refIdOpr, "
+ "CURRENCY_CODE as currencyOpr,EXCHANGE_RATE as exchangeRateOpr,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseTypeOpr, "
+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqIdOpr,SUBGROUP_CODE as subGrpCodeOpr,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode, "
+ "SECTOR as sectorCode, "
+ "SUB_ACCOUNT_CODE as  subAccountCodeOpr,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
+ "CUSTOMER as customerCode, "
+ "SUPPLIER as vendorCodeOpr,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequenceOpr,EXPENSE_CODE as expenseOpr, COALESCE(exp_tc_amount,0) as tcAmountOpr, "
+ "COALESCE(exp_bc_amount,0) as bcAmountOpr,COALESCE(tax_tc_amount,0) as tcTaxOpr, "
+ "COALESCE(tax_bc_amount,0) as bcTaxOpr,COALESCE(service_tax,0) as  serviceTaxOpr,COALESCE(swachh_bharat_tax,0) as swachhBharatTaxOpr, "
+ "COALESCE(krishi_kalyan_tax,0) as krishiKalyanTaxOpr, isTax as chkIndTaxOpr, igst as igstOpr, sgst as sgstOpr, cgst as cgstOpr, is_inter_state isInterStateOpr, status statusOpr, "
+ "actual_tc_amount as actualtcAmountOpr,actual_bc_amount as actualbcAmountOpr, true as select  "
+ "from DISBURSEMENT_ACCOUNTING_DTL_POSTPONED  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
+ "  where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034') order by  expenseOpr desc";

	public static final String GET_TS_THC_SAMEPORT_COUNT = " select count(*) from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port1 = ? and port = ? ";

//	public static final String sGetTTHCExpensesList1 = " select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost_Bk where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port1 = ? ";
	
	public static final String sGetTTHCExpensesList1 = " with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id = ? and portseq::text = ? and port1 = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id = ?) and from_port_id = ? and is_next_voyage='Y')) "
			+ " ,ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
			+ " ,ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
			+ " ,ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) " + ""
			+ " ,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric "
			+ " ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax "
			+ " WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) " + ""
			+ " ,slot as ( "
			+ " select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
			+ " ,t1 as ( "
			+ " select jv.portseq,concat(jv.portseq,'-',jv.port1) as port,jv.port1 as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
			+ " case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
			+ " lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port1 then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port1::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port1 where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port1 like ? and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ " ,t2 as ( "
			+ " select * , CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as ratedisc from t1)  "
			+ " ,t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2) "
			+ " ,t4 as (select voyage_id voyageNo,port,exvoyage exVoayge, loaddischarge loadType ,containerType,sum(contCount) as qty,shipment, round(rate,3) rate, "
			+ " round(rate*sum(contCount)*gst_tax,3) as gst ,round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) totalAmount,round(rate*sum(contCount),3) amount,"
			+ " vesselId1 as vesselId from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 "
			+ " order by voyage_id, portseq, loaddischarge,shipment) " 
			+ " select coalesce(sum(totalAmount),0) as tcAmountOpr from t4 ";

//	public static final String sGetTTHCExpensesListForEstimatedAmount = "with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id=? and portseq = ? and port1 = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ?) and from_port_id=? and is_next_voyage='Y')), "
//			+ "	trcjniv as		  "
//			+ "	(select * from jv,trans_revenue_cost_jv_non_invoice_vpa(jv.loading_no) ),		  "
//			+ "			ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
//			+ "			,ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
//			+ "			,ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
//			+ "			  "
//			+ "						,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
//			+ "						,slot as ( "
//			+ "			select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
//			+ "						,t1 as ( "
//			+ "						select lo.sailing_dt,jv.portseq,concat(jv.portseq,'-',jv.port1) as port,jv.port1 as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
//			+ "			  "
//			+ "			case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
//			+ "			  "
//			+ "			 lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port1 then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,jv.vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trcjniv lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port1::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port1 where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port1 like ? and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
//			+ " "
//			+ " "
//			+ " "
//			+ " "
//			+ "			  "
//			+ "						,t2 as ( "
//			+ "			 select * , coalesce(rates,0) ratedisc from t1) "
//			+ " "
//			+ " "
//			+ " "
//			+ "			 , "
//			+ "						t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2), "
//			+ "					t4 as (	select round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) rates from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 order by voyage_id, portseq, loaddischarge,shipment) "
//			+" select sum(rates) from t4 ";
	
	public static final String sGetTTHCExpensesListForEstimatedAmount = "select * from da_ts_thc(?,?,?)";
	
	public static final String sGetTTHCExpensesListForEstimatedAmountDA = "select * from da_ts_thc_da(?,?,?)";
	
	
	
	public static final String sGetTTHCExpensesListForEstimatedAmountforDA = "with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id=? and portseq = ? and port1 = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ?) and from_port_id=? and is_next_voyage='Y')), "
			+ "	trcjniv as		  "
			+ "	(select * from jv,trans_revenue_cost_jv_non_invoice_vpa(jv.loading_no) ),		  "
			+ "			ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
			+ "			,ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
			+ "			,ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
			+ "			  "
			+ "						,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
			+ "						,slot as ( "
			+ "			select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
			+ "						,t1 as ( "
			+ "						select lo.sailing_dt,jv.portseq,concat(jv.portseq,'-',jv.port1) as port,jv.port1 as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
			+ "			  "
			+ "			case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
			+ "			  "
			+ "			 lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port1 then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,jv.vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trcjniv lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port1::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port1 where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port1 like ? and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ " "
			+ " "
			+ " "
			+ " "
			+ "			  "
			+ "						,t2 as ( "
			+ "			 select * , coalesce(rates,0) ratedisc from t1) "
			+ " "
			+ " "
			+ " "
			+ "			 , "
			+ "						t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2), "
			+ "					t4 as (	select round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) rates from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 order by voyage_id, portseq, loaddischarge,shipment) "
			+" select coalesce(sum(rates),0) tcAmountOpr from t4 ";

	public static final String GET_DISBURSEMENT_IND_TAX = "select sum(COALESCE(tax_tc_amount,0)) indTaxTCAmt, sum(COALESCE(tax_bc_amount,0)) indTaxBCAmt from DISBURSEMENT_ACCOUNTING_DTL  dtl "
			+ "				join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
			+ "				left join port_tariff_charge_amount ptc on ptc.charge_type = dtl.description and ptc.voyage=dtl.voyage and ptc.port=dtl.port "
			+ "				and ptc.port_sequence::character varying=dtl.port_sequence "
			+ "				where DISBURSEMENT_CODE=? and coalesce(dtl.status,'DS') <> 'R' and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC020','EC021','EC022','EC023','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC024','EC025','EC026','EC027','EC028','EC029','EC030','EC031','EC032','EC033','EC034')";

	public static final String GET_SAILING_DATE_PRIDE2215 = "select distinct to_char(bosp_dt,'dd/mm/yyyy') as SAILING_DT from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence::int = ?";

	public static final String GET_POSTPONE_COUNT = "select count(*) from disbursement_accounting_hdr_postponed where voyage_id = ? and port_id = ? and port_sequence = ?";

	public static final String get_tally_edi = "select * from da_tally_edi(?,?,?)";

	public static final String getIPAStevedoringCorrectedEstAmt = "select round(bcAmountOpr,2)::double precision from get_IPA_stevedoring_cost(?,?,?)";

	public static final String GET_MALAYSIAN_PORT = "select * from vw_malaysia_port_list";
	
	public static String GET_AGENCY_TARIFF_COUNT = " select count(*) from agency_tariff_calc where voyage = ? and port_sequence||'-'||port = ? ";
	
	public static String GET_BOX_EXLCUDE_COUNT = " select case when husbandary_fee > (total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) then 'YES' else 'NO' end as box_comission from agency_tariff_calc where voyage = ? and port_sequence||'-'||port = ? ";
	
	public static final String GET_ITT_CHARGES_COST = " select round(totaltues,2) as bcAmountOpr from itt_total_counts(?,?,?) ";
	
	public static final String GET_ITT_CHARGES_JEA_COST = " select round(totaltues,2) as tcAmountOpr from itt_total_counts(?,?,?) ";
	
	public static final String GET_ITT_CHARGES_BREAKUP = " select * from itt_total_counts_da_breakup(?,?,?) ";
	
	public static final String GET_LASHING_UNLASHING_COST = " select round(lash_unlash_moves,2) as bcAmountOpr from lash_unlash_total_counts_da(?,?,?) ";
	
	public static final String GET_LASHING_UNLASHING_BREAKUP = " select * from lash_unlash_da_breakup(?,?) ";
	
	public static final String GET_DARDANELLES_COST = " select round(dardanelles_amount,2) as bcAmountOpr from dardanelles_counts_da(?,?,?) ";
	
	public static final String GET_AGENCY_CURRENCY = "select currency_code from agency_tariff where port = ? and (null_or_empty(effective_to::text)=true or effective_to= (select MAX(effective_to) from agency_tariff where port = ? group by effective_to order by effective_to desc limit 1) ) limit 1";
	
	public static final String GET_AGENCY_CURRENCY_COUNT_CHECK = "select count(*) from agency_tariff where port = ? and (null_or_empty(effective_to::text)=true or effective_to= (select MAX(effective_to) from agency_tariff where port = ? group by effective_to order by effective_to desc limit 1) ) limit 1";

	public static final String getCountSupplier = "select count(*) vendor_count from da_restriction_mapping where acct_head_code = ?";
	
	public static final String getCountCharges = "select case when null_or_empty(charges) = true then 0 else count(*) end charges from da_restriction_mapping where acct_head_code = ? group by charges";

	public static final String GET_DA_RESTRICTION_LIST = "select DISTINCT unnest(string_to_array( charges, ',')) list from da_restriction_mapping where acct_head_code = ?";
	
	public static final String GET_PORT_CHANGE_CHARGE_COST = " select round(port_change_charge_amount,2) as bcAmountOpr from port_change_charge_counts_da(?,?,?) ";
	
	public static final String GET_PORT_CHANGE_CHARGES_BREAKUP = " select * from port_change_change_total_counts_da_breakup(?,?,?) ";

	public static final String GET_SLOT_Count = "select count(*)  from estimates_dtl where voyage_code = ? and  port = ? and port_sequence = ? and acct_head_code_cr = '20050003' and narration not ilike '%system generated%' and costtype <> 'Slot Cost' and null_or_empty(journal_no) = false ";

	public static final String GET_addtionalslot_COST = "select coalesce(sum(charges),0) from estimates_dtl where voyage_code = ? and  port = ? and port_sequence =? and acct_head_code_cr = '20050003' and narration not ilike '%system generated%' and costtype <> 'Slot Cost' and null_or_empty(journal_no) = false ";
	
	public static final String GET_vendor_code = "select vendor_code  from vendor_master where acct_head_code = ? ";

	public static final String GET_agency_tariff_id = "SELECT max(agency_tariff_id)  as agency_tariff_id FROM agency_tariff WHERE name_of_agent = ? and port = ? ;";

	public static final String GET_FreightTax_List = "select pol,pod,loading_id,twenty_s,forty_s,no_of_teus,rate,sector_wise_rate from get_Freight_Tax_Amt_Split(?)";

	public static final String GET_FreightTax_invoiceamt = "select null_or_empty(sum(debit),0)  from general_ledger  where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0";

	
	
	public static String GET_APPROVED_COUNT_MISC = " select count(*) from estimates_dtl where costtype = 'Misc Cost' and null_or_empty(journal_no) = false and voyage_code = ? and port = ? and port_sequence = ? ";
	
	public static final String GET_Red_SLOT_Count = "select count(*) from estimates_dtl where voyage_code = ? and  port = ?  and port_sequence = ?  and acct_head_code_cr = '50000003' and narration not ilike '%system generated%' and costtype <> 'Slot Cost' and null_or_empty(journal_no) = false";

	public static final String GET_Reducedslot_COST = "select coalesce(sum(charges),0) from estimates_dtl where voyage_code = ? and  port = ?  and port_sequence = ?  and acct_head_code_cr = '50000003' and narration not ilike '%system generated%' and costtype <> 'Slot Cost' and null_or_empty(journal_no) = false";

	public static final String GET_jvRed_SLOT_Count = "select count(*) from journalvoucher_dtl jd where journal_voyage = ? and port =? and journal_account_head = '50000003' and journal_narration not ilike '%system generated%' and journal_narration not ilike '%Revers%' and journal_no not ilike '%JVPR%' ";

	public static final String GET_jvreducedslot_COST = "select coalesce(sum(journal_debit),0) as charges from journalvoucher_dtl jd where journal_voyage = ? and port =? and journal_account_head = '50000003' and journal_narration not ilike '%system generated%' and journal_narration not ilike '%Revers%' and journal_no not ilike '%JVPR%'";
	
	public static String GET_PCN_RELATED_AUTO_TRANSFER_ENTRY_COUNT = " select count(*) from purchase_creditnote_dtl where pur_creditnote_no in "
			+ " (select pur_creditnote_no from purchase_creditnote_hdr where pur_creditnote_narration ilike ?) and pur_creditnote_acct_head = '20020033' ";
	
	public static final String CHECK_DISBURSEMENT_ACCT_DTL_AVAILABLE = "select count(*) > 0 from disbursement_accounting_dtl dad where dad.disbursement_code = ? and expense_code = ? and type_of_expenses = ? and description = ? and amount_usd = ?";
	
	public static String GET_TARIFF_COUNT_CHECK = " select count(*) from view_port_agency_cost where voyage_id = ? and port = ? and port_seq = ? ";
	
	public static String GET_AGENCY_TARIFF_AMOUNT = " select coalesce(agency_tariff_usd,'0') as agency_tariff from view_port_agency_cost where voyage_id = ? and port = ? and port_seq = ? ";
	
	public static String GET_PORT_TARIFF_AMOUNT = " select coalesce(port_tariff_usd,'0') as port_tariff from view_port_agency_cost where voyage_id = ? and port = ? and port_seq = ? ";
	
	public static String GET_TERMINAL_STEVEDORE_PORT_LIST = " select distinct pol from other_port_cost where rate_type = 'TERMINAL STEVEDORE' and now()::date between from_dt::date and to_dt::date ";
	
	public static String GET_TERMINAL_STEVEDORE_COUNT = " select count(*) from get_terminal_stevedore_cost(?,?,?) ";
	
	public static final String GET_STATE_AGENT_EMPTY_MONITORING_COUNT = " select count(*) from state_agent_empty_monitoring_counts_da(?,?,?,?) ";
	
	public static final String GET_STATE_AGENT_EMPTY_MONITORING_COST = " select round(state_agent_empty_monitoring_amount,2) as bcAmountOpr from state_agent_empty_monitoring_counts_da(?,?,?,?) ";
	
	public static final String GET_STATE_AGENT_EMPTY_MONITORING_BREAKUP = " select * from state_agent_empty_monitoring_counts_da_breakup(?,?,?,?) ";

	public static final String GET_SAILING_DATE_POD = "select distinct to_char(SAILING_DT,'dd/mm/yyyy') as SAILING_DT from  loading_summary  where voyage_id =? and  pod = ?  and  pod_seq::int = ? and approved_by is not null;";
	
	public static String GET_TERMINAL_STEVEDORE_THLCH_COUNT = " select count(*) from get_terminal_stevedore_cost_thlch(?,?,?) ";
	
	public static String GET_PORT_TARIFF_STATE_AGENT_COUNT = " select count(*) from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? ";
	
	public static String GET_PORT_TARIFF_STATE_AGENT_AMOUNT = " select coalesce(sum(bc_amount),'0') as port_tariff from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? ";
	
	public static String GET_SUBMITTED_DETAILS = "select to_char(dah.disbursement_date, 'dd/MM/yyyy') as disbursement_date,supplier_code || '-' || vendor_name AS supplier,dah.voyage_id,port_id || '-' || port_sequence AS port_info,\r\n"
			+ "    TRIM(UPPER(TO_CHAR(TO_DATE(month::text, 'MM'), 'Month'))) || '-' || year AS month_year,TO_CHAR(submitted_date, 'DD/MM/YYYY') AS submitted_on,\r\n"
			+ "    emp_name AS submitted_by FROM disbursement_accounting_hdr dah LEFT JOIN vendor_master vm ON vm.acct_head_code = supplier_code\r\n"
			+ "    LEFT JOIN employee_master em ON em.emp_id = submitted_by WHERE dah.disbursement_code = ? ";
}


