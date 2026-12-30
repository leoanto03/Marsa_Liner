package com.feedertech.finance.transaction.accountpayable.additionalChargesDA;

public class AdditionalChargesDAQueryUtil {
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_DTL_OPS = "update DISBURSEMENT_ACCOUNTING_DTL set ACCOUNT_HEAD_CODE=?,DESCRIPTION=?,INV_NO=?,REF_ID=?,CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?, "
			+ "AMOUNT_USD=?,TSUBGROUP_CODE=?,DEPARTMENT=?,VESSEL =?,VOYAGE=?,SECTOR =?,SUB_ACCOUNT_CODE =?,EMPLOYEE=?,PORT=?,AGENT=?,LOCATION =?,CUSTOMER=?,SUPPLIER =?,DESIGNATION=?,COMPANY=?, "
			+ "COST_CENTER =?,QUANTITY_GO =?,QUANTITY_FO =?,PORT_SEQUENCE=?,expense_code=?,exp_tc_amount=?,exp_bc_amount=?,tax_tc_amount=?,tax_bc_amount=?,service_tax=?,swachh_bharat_tax=?,krishi_kalyan_tax=?,isTax=?, igst=?, sgst=?, cgst=?, is_inter_state=?,actual_tc_amount=?,remarks=?,actual_bc_amount where  DISBURSEMENT_CODE=? and SERIAL_NO=? and TYPE_OF_EXPENSES=?";

	final static String GET_VESSEL = "select vessel_code as id,(vessel_code||'-'||vessel_name) as text,gt_nt as grt,net_reg_ton as nrt from vessel_master order by vessel_name";
	final static String GET_VOYAGE = "select voyage_id as id,voyage_id as text from voyage where vessel_id = ? order by voyage_id";
	final static String GET_SECTORCODE ="select SECTOR_CODE as sector from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID=?)";
	final static String GET_DISBURSEMENTACCT_LIST = "select d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME,d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE,"
		+"d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,round(AMOUNT_USD :: numeric,2) AMOUNT_USD,to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear " 
		+" from   disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur " 			  
		+" where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE and d.CREATED_BY like ? and   ur.company_code=d.company_code " 
		+" and ur.form_code = 'F0170' and ur.user_id = ? order by disbursement_code desc";
	
	public static final String CHECK_DISBURSEMENT_ACCT_HDR_VALUE_EDIT = "select ''''||string_agg(disbursement_code,''',''')||''''  as disbursementCode from disbursement_accounting_hdr WHERE supplier_code=? and voyage_id=? and port_id=? and port_sequence=?   and year = ? and company_code = ?";

	
	final static String GET_DISBURSEMENTACCT_LIST_BY_VDRCOD = "select is_submit as submit,d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME,d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE,"
			+"d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,(select COALESCE(sum(actual_bc_amount+tax_bc_amount),'0')+d.gst_local_actual  from disbursement_accounting_dtl dd  where d.disbursement_code = dd.disbursement_code ) as AMOUNT_USD,to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear " 
			+" from   disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur " 			  
			+" where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE and d.SUPPLIER_CODE  in (select acct_head_code   from vendor_agent_mapping where emp_id = ur.user_id)  and   ur.company_code=d.company_code " 
			+" and ur.form_code = 'F0170' and ur.user_id = ? and d.company_code not in ('C0003') order by disbursement_code desc";
	
	final static String GET_SUPPLIER_CODE_FOR_AGENT = "select acct_head_code as supplierCode from vendor_agent_mapping where emp_id = ?";

	final static String GET_SUPPLIER_LIST = "select ACCT_HEAD_CODE as id,vendor_name as text,VENDOR_CURR_CODE as currencyCode,CURRENCY_DEFAULT as exchangeRate from vendor_master,currency_master WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type like '%A%' order by  vendor_name ";
	final static String GET_SUPPLIER_FOR_AGENT = "select v.ACCT_HEAD_CODE as id,v.vendor_name as text,v.VENDOR_CURR_CODE as currencyCode,c.CURRENCY_DEFAULT as exchangeRate "
			+ " from vendor_master v,currency_master c,vendor_agent_mapping va "
			+ " WHERE VENDOR_CURR_CODE=CURRENCY_CODE and vendor_type  like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE and va.EMP_ID=? order by  vendor_name ";

	final static String GET_CURRENCY_LIST = "select currency_code as id,currency_name as text,currency_default as exchangeRate,currency_conver_from,  currency_conver_to from currency_master order by currency_name";
	final static String GET_EXCHANGE_RATE = "select currency_default,currency_conver_from,"
			+ "currency_conver_to from currency_master where currency_code = ?";
	final static String GET_PORT_LIST = "select  vp.PORT_SEQUENCE||'-'||vp.from_port_id as id,pm.PORT_DESC,  vp.PORT_SEQUENCE||'-'||vp.from_port_id  as text, vp.PORT_SEQUENCE as portSequence from voyage_port vp,port_master pm "
			+ " where voyage_id= ? and pm.PORT_CODE = vp.FROM_PORT_ID and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y')  order by port_sequence";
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
			+ "now(),?,null,null,null,null,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	final static String SAVE_DISBURSEMENT_ACCT_DTL = "insert into disbursement_accounting_dtl(DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,"
			+ "AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER ,DESIGNATION,COMPANY,"
			+ "COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,expense_code,exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax, igst, sgst, cgst, is_inter_state,remarks,actual_tc_amount,actual_bc_amount ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	final static String SAVE_DISBURSEMENT_ACCT_DTL_INTAX = "insert into disbursement_accounting_dtl(DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,"
			+ "AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER ,DESIGNATION,COMPANY,"
			+ "COST_CENTER ,QUANTITY_GO ,QUANTITY_FO ,PORT_SEQUENCE,expense_code,exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax,isTax, igst, sgst, cgst, is_inter_state,remarks,actual_tc_amount,actual_bc_amount ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	final static String UPDATE_DISBURSEMENT_ACCT_HDR = "update DISBURSEMENT_ACCOUNTING_HDR set DISBURSEMENT_DATE=to_date(?,'dd/mm/yyyy'),SUPPLIER_CODE=?,VESSEL_CODE=?,VOYAGE_ID=?,PORT_ID=?,AGENT_CODE=?,DISBURSEMENT_MODE=?,"
			+ "PARTY_INVOICE_NO=?,PARTY_INVOICE_DATE=to_date(?,'dd/mm/yyyy'),PURCHASE_NO=?,DUE_DATE=to_date(?,'dd/mm/yyyy'),CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?,AMOUNT_USD=?,DESCRIPTION=?,"
			+ "VESSEL_ARRIVAL_DATE=to_date(?,'dd/mm/yyyy'),VESSEL_DEPARTURE_DATE=to_date(?,'dd/mm/yyyy'),GRT=?,NRT=?,LOADING_TOTAL_TUES=?,DISCHARGED_TOTAL_TUES=?,"
			+ "MODIFIED_DATE=now(),MODIFIED_BY=?,COMPANY_CODE=?,PORT_SEQUENCE=?,outBoundLaden=?,outBoundEmpty=?,inBoundLaden=?,inBoundEmpty=?,outBoundLaden40=?,outBoundEmpty40=?,inBoundLaden40=?,inBoundEmpty40=?, month=?, year=?,gst = ?,gst_local=?,gst_actual = ?,gst_local_actual = ? where DISBURSEMENT_CODE=?";
	
	
	final static String DELETE_OPR_EXP ="delete from DISBURSEMENT_ACCOUNTING_DTL  where  DISBURSEMENT_CODE  =? and  type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015')";
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_HDR_FINAL = "update DISBURSEMENT_ACCOUNTING_HDR set DISBURSEMENT_DATE=to_date(?,'dd/mm/yyyy'),SUPPLIER_CODE=?,VESSEL_CODE=?,VOYAGE_ID=?,PORT_ID=?,AGENT_CODE=?,DISBURSEMENT_MODE=?,"
			+ "PARTY_INVOICE_NO=?,PARTY_INVOICE_DATE=to_date(?,'dd/mm/yyyy'),PURCHASE_NO=?,DUE_DATE=to_date(?,'dd/mm/yyyy'),CURRENCY_CODE=?,EXCHANGE_RATE=?,AMOUNT_LOCAL=?,AMOUNT_USD=?,DESCRIPTION=?,"
			+ "VESSEL_ARRIVAL_DATE=to_date(?,'dd/mm/yyyy'),VESSEL_DEPARTURE_DATE=to_date(?,'dd/mm/yyyy'),GRT=?,NRT=?,LOADING_TOTAL_TUES=?,DISCHARGED_TOTAL_TUES=?,"
			+ "MODIFIED_DATE=now(),MODIFIED_BY=?,COMPANY_CODE=?,PORT_SEQUENCE=?,outBoundLaden=?,outBoundEmpty=?,inBoundLaden=?,inBoundEmpty=?,outBoundLaden40=?,outBoundEmpty40=?,inBoundLaden40=?,inBoundEmpty40=?,is_submit='Submitted' ,gst = ?,gst_local=?,gst_actual = ?,gst_local_actual = ? where DISBURSEMENT_CODE=?";
	
	
	
	final static String UPDATE_DISBURSEMENT_ACCT_DTL = "update DISBURSEMENT_ACCOUNTING_DTL set ACCOUNT_HEAD_CODE=?,DESCRIPTION=?,INV_NO=?,REF_ID=?,CURRENCY_CODE=?,EXCHANGE_RATE=?,"
			+ "AMOUNT_LOCAL=?,AMOUNT_USD=?,TYPE_OF_EXPENSES=?,SUBGROUP_CODE=?,DEPARTMENT=?,VESSEL=?,VOYAGE=?,SECTOR=?,SUB_ACCOUNT_CODE=?,"
			+ "EMPLOYEE=?,PORT=?,AGENT=?,LOCATION=?,CUSTOMER=?,SUPPLIER=?,DESIGNATION=?,COMPANY=?,COST_CENTER=?,QUANTITY_GO=?,QUANTITY_FO=?,"
			+ "PORT_SEQUENCE=?,EXPENSE_CODE=?,exp_tc_amount=?,exp_bc_amount=?,tax_tc_amount=?,tax_bc_amount=?,service_tax=?,swachh_bharat_tax=?,"
			+ "krishi_kalyan_tax=?,isTax = ?, igst=?, sgst=?, cgst=?, is_inter_state = ?, status = ?,actual_tc_amount = ? ,actual_bc_amount = ? "
			+ " where DISBURSEMENT_CODE=? and SERIAL_NO=? and EXPENSE_CODE=?";

/*	final static String GENERATE_DISBURSEMENT_CODE = "SELECT (CASE WHEN " + "MAX(disbursement_code) IS NULL THEN 'DC00001'  ELSE "
			+ "rpad(to_char(rPAD('DC',2)),2) ||lpad(to_char(MAX(TO_NUMBER(SUBSTR("
			+ "disbursement_code,4))+1)),5,0) END) as dis_acct_code  FROM disbursement_accounting_hdr";*/
	final static String GENERATE_DISBURSEMENT_CODE = "SELECT CASE WHEN MAX(disbursement_code) IS NULL THEN 'DC00001' ELSE rpad(MAX(disbursement_code),3,'DC')||" 
			+" lpad(cast(cast((SUBSTRING(MAX(disbursement_code),3)) as int)+1 as text),4,'0') END AS dis_acct_code " 
			+" FROM disbursement_accounting_hdr ";
	
		final static String CHECK_DISBURSEMENT_ACCT_HDR = "select count(*) as ctRow from disbursement_accounting_hdr dah left join disbursement_accounting_dtl dad on dah.disbursement_code = dad.disbursement_code  WHERE supplier_code=? and dah.voyage_id=? and dah.port_id=? and dah.port_sequence=? and dad.expense_code = ?";
	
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
			+ "hdr.CURRENCY_CODE,hdr.EXCHANGE_RATE,hdr.AMOUNT_LOCAL,hdr.AMOUNT_USD,hdr.DESCRIPTION,TO_CHAR(VESSEL_ARRIVAL_DATE,'dd/mm/yyyy') as VESSEL_ARRIVAL_DATE, "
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
	
	final static String GET_DISBURSEMENT_ACCT_DTL = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId,"
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType,"
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode,"
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,"
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+" COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+" COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount"
			+ " from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses  where DISBURSEMENT_CODE=? and type_of_expenses not in ('EC007','EC002','EC003','EC004','EC006','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015') order by serial_no asc";
	
	
	final static String GET_DISBURSEMENT_ACCT_DTL1 = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId,"
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType,"
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode,"
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,"
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+" COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+" COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount"
			+ " from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses  where DISBURSEMENT_CODE=?";
	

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
			+ "COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40,COALESCE(sum(oog_slot_loss),0) as oogslotLoss  "
			+ "from loading_summary where  voyage_id =? and pol =? and PORT_SEQUENCE::int=? "
			+ "and approved_by is  not null and slot_code like ?";
	
	final static String GET_DISCHARGE_CONTAINERS_SLOTVAR="select 'Discharge' as buttonOperation,COALESCE(sum(MI20),0) MI20,COALESCE(sum(MI40),0) MI40,COALESCE(sum(M20),0) M20, "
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
	
	
	public static final String GET_LAST_SERIAL_NO_OP = "select max(SERIAL_NO) as serial_no from DISBURSEMENT_ACCOUNTING_DTL  where  DISBURSEMENT_CODE =? and  type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015')";
	
	
	public static final String GET_DISBURSEMENT_EXPENSE = "SELECT DESC_ID ,EXP_DESC  FROM  DISBURSEMENT_ACCT_EXP_DESC WHERE DESC_ID=?";
	public static final String UPDATE_DISBURSEMENT_HDR = "update DISBURSEMENT_ACCOUNTING_HDR set status='A',APPROVED_BY=?,APPROVED_DATE=now() where DISBURSEMENT_CODE=?";

	public static final String DELETE_DISBURSEMENT_ACCT_DTL = "delete from DISBURSEMENT_ACCOUNTING_dtl where DISBURSEMENT_CODE=? and SERIAL_NO =?";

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
	
	/*public static final String GET_AGENCY_TARIFF_AMT="select  vp.voyage_id,FROM_PORT_ID, coalesce(coalesce(a.husbandary_fee,0)+coalesce(b.husbandary_fee,0),0) as husbandary_fee ,"
			+" coalesce(coalesce(a.communication,0)+coalesce(b.communication,0),0)  as communication,"
			+" coalesce(coalesce(a.conyeyance,0)+coalesce(b.conyeyance,0),0) as conyeyance,"
			+"coalesce(coalesce(a.total_mty_exports,0)+coalesce(a.total_laden_exports,0)+coalesce(a.total_mty_imports,0)+coalesce(a.total_laden_imports,0)  +"
			+"coalesce(b.total_mty_exports,0)+coalesce(b.total_laden_exports,0)+ coalesce(b.total_mty_imports,0)+coalesce(b.total_laden_imports,0),0) as box_comission,"
			+"coalesce(coalesce(a.total,0)+coalesce(b.total,0),0)  as total "
			+" from voyage_port vp left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "  
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "   
			+" WHERE  vp.voyage_id= ?   and vp.port_sequence||'-'||FROM_PORT_ID =?";*/

	
	public static final String GET_AGENCY_TARIFF_AMT="select  husbandary_fee, communication,conyeyance,courier,other, "
	 +" (total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as box_comission ,total "
	 +" from agency_tariff_calc where voyage=? and port_sequence||'-'||port=? ";
	
	public static final String GET_AGENCY_TARIFF_AMT_PRE_VOY="select  husbandary_fee, communication,conyeyance,courier,other, "
	  +"(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as box_comission ,total "
	  +" from agency_tariff_calc where next_voy=? and next_seq||'-'||next_port=?";
	
	public static final String CHECK_PORT_INIDA="select count(*) from port_master where country_id='C0017' and port_code=?";
	
	public static String INSERT_FILES="insert into disbursement_files(disbursement_no,file_name,file_path) values(?,?,?)";
	
	public static final String sGetslotExpensesList = "select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050003' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?),0) as tcAmountOpr";

	public static final String GET_SLOT_COST="select coalesce(sum(total),0) as tcAmountOpr from VW_PQ_Report(?) where pol = ? ";
	
	public static final String AgentExpenseTypeList = "select exp_id as id, (select exp_type_name from disbursement_acct_exp_type where exp_code=expense.exp_id) as text from (select regexp_split_to_table(expense_type_ids,',') as exp_id from agent_expense_type where agent_id=?) as expense";

	public static final String CHECK_Sing_voyage="select count(*) as cnt from voyage where    voyage_id=? and company_wise='C0003' ";

	public static final String getPortSeq ="select min(port_sequence) port_sequence from voyage join voyage_port using(voyage_id) where voyage_id =? and company_wise='C0003' and  from_port_id=? ";
	
	public static final String  GET_PORT_TARIFF_AMT = "select  amt_usd from port_tariff_hdr where voyage_id= ? and port_sequence||'-'||port_code= ?";
	
	public static final String  GET_EXPENSE_CODE = "select exp_code from disbursement_acct_exp_desc where exp_desc = ?";
	
	public static final String CHECK_DISBURSEMENT_MDR_COUNT = "select count(*) from MDA_HDR where supplier_code = ? and year = ? and month = ? and  is_submit = 'Submitted'";
	
	public static final String GET_DISBURSEMENT_FILES = "select concat(file_path,'/',file_name) as files from disbursement_files  where disbursement_no = ?";
	//public static final String OperationExpenseTypeList = "select exp_code as id,exp_type_name as text from disbursement_acct_exp_type where  exp_code in('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014')";
	public static final String OperationExpenseTypeList = "select exp_code as id,exp_type_name as text from disbursement_acct_exp_type where  exp_code in('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015')";
	
	public static final String sGetExpensesList = "select * from coalesce((select  sum(COALESCE(nullif(debit,null),0)) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050004' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?),0) as tcAmountOpr   ";
	public static final String GET_DISBURSEMENT_ACCT_DTL_OPR = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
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
+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
+ "  where DISBURSEMENT_CODE=? and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015') order by  expenseOpr desc";
	
	
	//public static final String sGetTTHCExpensesList = "select COALESCE(debit,0) as tcAmountOpr from estimates_dtl ed left join estimates e on e.estimate_code = ed.estimatecode where costtype = 'Slot Cost' and ed.voyage_code = ? and ed.port_sequence = ? and ed.port = ?";
	
	//public static final String sGetTTHCExpensesList = "select sum(coalesce(journal_credit,0))  as tcAmountOpr from journalvoucher_dtl where journal_account_head = '20050017' and  journal_voyage = ? and port_sequence = ? and port = ? ";
	
	//public static final String sGetTTHCExpensesList = "select sum(credit) as tcAmountOpr  from jv_ts_port_cost where account_head = '20050017' and  voyage_id = ? and portseq ::text = ? and port = ? ";
	
	public static final String sGetTTHCExpensesList = "select sum(tcAmountOpr) as tcAmountOpr from ( "
			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost where account_head = '20050017' and voyage_id = ? and portseq ::text = ? and port = ? "
			+ "union all "
			+ "select coalesce(sum(credit),0) as tcAmountOpr from jv_ts_port_cost where account_head = '20050017' and (voyage_id,port, portseq) in ( "
			+ "select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where "
			+ "voyage_id=?) and from_port_id=? and is_next_voyage='Y')) A";
	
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
		     + "and voyage_id = ? AND from_port_id in(" + portList + ") order by port_sequence";
		  } else {
		   return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
		     + "where from_port_id = port_code  "+whereCond
		     + "and voyage_id = ? order by port_sequence";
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
	

	public static final String CHECK_VOYAGE_COUNT = "select case when (EXTRACT(month from sailing_dt) <= 6 and EXTRACT(year from sailing_dt) = 2018) then 'true' else 'false' end as count from loading_summary where voyage_id = ? and pol = ? and port_sequence = ?  limit 1";
	
	public static final String GET_DISBURSEMENTACCT_LIST_BY_VDRCOD_EMP = "select is_submit as submit,d.disbursement_code,to_char(d.DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,d.VESSEL_CODE, vm.VENDOR_NAME,d.VOYAGE_ID,d.PORT_SEQUENCE||'-'||d.PORT_ID as port_id,d.DISBURSEMENT_MODE,status,d.SUPPLIER_CODE,"
			+"d.PARTY_INVOICE_NO, to_char(d.PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,(select COALESCE(sum(actual_bc_amount+tax_bc_amount),'0')+d.gst_local_actual  from disbursement_accounting_dtl dd  where d.disbursement_code = dd.disbursement_code ) as AMOUNT_USD,to_char(to_date(month::text,'mm'),'MON')||'-'||year as monthOfYear " 
			+" from   disbursement_accounting_hdr d,vendor_master vm,VIEW_USER_RIGHTS_FOR_LIST ur " 			  
			+" where vm.ACCT_HEAD_CODE = d.SUPPLIER_CODE   and   ur.company_code=d.company_code " 
			+" and ur.form_code = 'F0170' and ur.user_id = ? and d.company_code not in ('C0003') order by disbursement_code desc";
	
	public static final String GET_DISBURSEMENT_ACCT_HDR_TEMP ="select DISBURSEMENT_CODE,TO_CHAR(DISBURSEMENT_DATE,'dd/mm/yyyy') as DISBURSEMENT_DATE,hdr.SUPPLIER_CODE,sup.vendor_name,hdr.VESSEL_CODE,v.vessel_name,VOYAGE_ID,PORT_ID,AGENT_CODE,s.mlo_name,DISBURSEMENT_MODE,"
			+ "PARTY_INVOICE_NO,TO_CHAR(PARTY_INVOICE_DATE,'dd/mm/yyyy') as PARTY_INVOICE_DATE,PURCHASE_NO,TO_CHAR(DUE_DATE,'dd/mm/yyyy') as DUE_DATE,CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,DESCRIPTION,TO_CHAR(VESSEL_ARRIVAL_DATE,'dd/mm/yyyy') as VESSEL_ARRIVAL_DATE,"
			+ "TO_CHAR(VESSEL_DEPARTURE_DATE,'dd/mm/yyyy') as VESSEL_DEPARTURE_DATE,hdr.created_by,emp.emp_name,"
			+ "GRT,NRT,LOADING_TOTAL_TUES,DISCHARGED_TOTAL_TUES,hdr.COMPANY_CODE,c.short_name as company_name,PORT_SEQUENCE,month,year,outBoundLaden,outBoundEmpty,inBoundLaden,inBoundEmpty,outBoundLaden40,outBoundEmpty40,inBoundLaden40,inBoundEmpty40 from disbursement_accounting_hdr hdr "
			+ " left join vessel_master v on hdr.VESSEL_CODE=v.VESSEL_CODE  "
			+ " left join employee_master emp on hdr.created_by=emp.emp_id"
			+ " left join vendor_master sup on hdr.SUPPLIER_CODE=sup.ACCT_HEAD_CODE "
			+ " left join mlo_master s on hdr.AGENT_CODE=s.mlo_code   left join company_master c on c.company_code=hdr.company_code where DISBURSEMENT_CODE in (?)";
	
	public static final String GET_DISBURSEMENT_ACCT_DTL_TEMP = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCode,DESCRIPTION as shortDetail,et.exp_type_name as expenseDesc,INV_NO as invoiceNo,REF_ID as refId,"
			+ "CURRENCY_CODE as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_LOCAL,AMOUNT_USD,TYPE_OF_EXPENSES as expenseType,"
			+ "ACCOUNT_TYPE,SERIAL_NO as dtlSeqId,SUBGROUP_CODE as subGrpCode,DEPARTMENT,VESSEL as vesselCode,VOYAGE as voyageCode,SECTOR as sectorCode,"
			+ "SUB_ACCOUNT_CODE as  subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,"
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ "QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,EXPENSE_CODE as expense, COALESCE(exp_tc_amount,0) as tcAmount,COALESCE(exp_bc_amount,0) as bcAmount,COALESCE(tax_tc_amount,0) as tcTax, "
			+" COALESCE(tax_bc_amount,0) as bcTax,COALESCE(service_tax,0) as  serviceTax,COALESCE(swachh_bharat_tax,0) as swachhBharatTax, "
			+" COALESCE(krishi_kalyan_tax,0) as krishiKalyanTax, isTax as chkIndTax, igst, sgst, cgst, is_inter_state isInterState, status status,remarks remarks,actual_tc_amount as actualtcAmount,actual_bc_amount as actualbcAmount"
			+ " from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses  ";
	public static final String GET_DISBURSEMENT_ACCT_DTL_OPR_TEMP = "select DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE as accountHeadCodeOpr,DESCRIPTION as shortDetail,et.exp_type_name as expenseDescOpr,INV_NO as invoiceNoOpr, "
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
			+ "from DISBURSEMENT_ACCOUNTING_DTL  dtl join disbursement_acct_exp_type et on et.exp_code=dtl.type_of_expenses "
			+ "  where DISBURSEMENT_CODE IN (?) and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015') order by  expenseOpr desc";
	
	/*public static final String GET_AGENCY_TARIFF_LIST = "	  select mty_imports_rate as mty_imports_rate,mty_exports_rate as mty_exports_rate,laden_imports_rate as laden_imports_rate,laden_exports_rate as laden_exports_rate,mty_imports,mty_exports,laden_imports,laden_exports, total_mty_imports,total_mty_exports,total_laden_imports,total_laden_exports,	  (total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission"
	 +" from agency_tariff_calc  where voyage=? and port_sequence||'-'||port=?";*/
	
	public static final String GET_AGENCY_TARIFF_LIST = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "round(MTY_IMPORTS_RATE::numeric,2) as mty_imports_rate,round(MTY_EXPORTS_RATE::numeric,2)  as mty_exports_rate, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as laden_imports_rate,round(LADEN_EXPORTS_RATE::numeric,2) as laden_exports_rate, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as total_mty_imports,round(TOTAL_MTY_EXPORTS::numeric,2) as total_mty_exports, "
			+ "round(TOTAL_LADEN_IMPORTS::numeric,2) as total_laden_imports,round(TOTAL_LADEN_EXPORTS::numeric,2) as total_laden_exports, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
			+ "round(CONYEYANCE::numeric,2) as conveyance, "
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
			+ "(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission from AGENCY_TARIFF_CALC where VOYAGE=? and port_Sequence||'-'||port = ?";
	
	public static final String GET_AGENCY_TARIFF_LIST_CHINA ="select mty_imports_rate as mty_imports_rate,mty_exports_rate as mty_exports_rate,laden_imports_rate as laden_imports_rate,laden_export20_rate as laden_exports_rate20,laden_export40_rate as laden_exports_rate40,mty_imports,mty_exports,laden_imports,laden_export20 as laden_exports20,laden_export40 as laden_exports40 ,total_mty_imports,total_mty_exports,total_laden_imports,total_laden_exports,(laden_export20 * laden_export20_rate) as total_laden_exports20, (laden_export40 * laden_export40_rate) as total_laden_exports40,(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission "
	+ "from agency_tariff_calc  where voyage=? and port_sequence||'-'||port=?";
	
	public static final String CHECK_MSA_SUBMITTED_FOR_DA_DATE ="select count(is_submit) from mda_hdr  where supplier_code =? and month=? and year =? and is_submit ='Submitted'";

	public static final String CHECK_AGENT_COUNT ="select count(*) from mda_hdr where supplier_code =?";
	
	public static final String CHECK_MSA_SUBMITTED_CNT = "select count(*) from mda_hdr  where supplier_code =? and year =?";
	
	public static final String CHECK_MSA_SUBMITTED_MONTH = "select max(month) from mda_hdr  where supplier_code = ? and year = ? group by supplier_code";
	
	public static final String CHECK_MSA_SUBMITTED_YEAR = "select max(year) from mda_hdr where supplier_code = ? ";
	
	public static final String CHECK_MSA_FOR_DA = "select count(*) from mda_hdr where supplier_code = ? and (month, year) in (select month , year from disbursement_accounting_hdr where supplier_code = ? order by year desc, month desc  limit 1)";


	public static final String GET_THC_AT_UQR_COST = "select  round(coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)),0) , 2) as bcAmountOpr, round( coalesce((sum(coalesce(costTC,0)+(coalesce(costTC,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost_tc)),0) , 2) as tcAmountOpr from cal_thc_cost(?,?,?)";

	public static final String GET_THC_AT_UQR_COST_PSA = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr,round( coalesce(sum(coalesce(costTC,0)),0) ,2) as tcAmountOpr from cal_thc_cost_psa_new(?,?,?) ";

	public static final String GET_THC_AT_UQR_COST_PSA_PHC = "select round(coalesce(sum(coalesce(cost,0)),0) ,2) as bcAmountOpr,round( coalesce(sum(coalesce(costTC,0)),0) ,2) as tcAmountOpr from cal_thc_cost_psa_PHC_new(?,?,?) "; //exchangerate

	

	
	public static String sGetExpensesListAudit="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Audit Fee' "
	           +"  and ed.voyage_code = ? ),0) as tcAmountOpr";

	public static String sGetExpensesListTerminal="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Terminal Stevedore' "
	           +"  and ed.voyage_code = ? ),0) as tcAmountOpr";

	public static String sGetExpensesListTally="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002' and costtype='Tally' "
	           +"  and ed.voyage_code = ? ),0) as tcAmountOpr";

	public static String sGetExpensesListAgency="select * from coalesce((select  COALESCE(nullif(debit,null),0) as tcAmountOpr from estimates_dtl ed "
	           +" left join estimates e on e.estimate_code = ed.estimatecode where  acct_head_code_cr = '20050002'  and costtype='Agency Crc'"
	           +"  and ed.voyage_code = ? ),0) as tcAmountOpr";

	public static String deleteuploadfiles ="delete from disbursement_files where disbursement_no = ?";
	
	
	public static final String AUDIT_COST = "select case when (select count(*) from voyage left join voyage_port using (voyage_id)"
			+ " where voyage_id=? "
            +" and vessel_optr not in ('MARSALINER') and from_port_id in ('NSICT','GTI','IJNPT','BMCT','NSIGT'))>0 then true else false end status";
	/*public static final String TERMINAL_STEVEDORE = "with a as (select pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,"
			+ "flexi_20,flexi_40 from "
			+ "  other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol in('CNSHA','CNNGB','CNXMN','CNDCB')), "
            + " b as( select voyage_id,pol,pod,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 "
            + " from loading_summary where voyage_id=?  and pol in('CNSHA','CNNGB','CNXMN','CNDCB')), "
            + " c as (select distinct b.pol,b.voyage_id,b.m20,b.m40,b.m45,b.d20,b.d40,b.d45,b.r20,b.r40,b.oog20,b.oog40,b.imco_20,b.imco_40,"
            + " b.flexi_20,b.flexi_40 "
            + "  from b left join a on a.pol= b.pol) "
            + " select "
            + " voyage_id from c "
            + " group by voyage_id,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 ";*/

	public static final String TERMINAL_STEVEDORE ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "union all"
			+ "  select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' ) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c ";
	
	public static final String TERMINAL_STEVEDORE_CNNGB ="with t1 as ( (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ? and load_type ='REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =  ? and pod_seq = ? and shipment='FI/CY' and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c)  ), "
			+ " "
			+ "t2 as ((with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ? and load_type <>'REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =  ? and pod_seq = ? and shipment='FI/CY' and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c) ) "
			+ " "
			+ "select sum(t1.tcamountopr+t2.tcamountopr) as tcAmountOpr from t1, t2";

	public static final String TALLY = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+" union all "
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c ";

	public static final String AGENYC_CRC = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'AGENCY CRC' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+"union all "
			+ "  select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c";

	
	
	public static final String LASHING = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'Lashing' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  "
			+" union all "
			+ "  select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
			+ " union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c";
	
	public static final String getExchangeRateCountSailed = "select count(*) from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateWithSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateWithOutSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? order by ex_date desc limit 1";
	
	public static String fileuploadinvoicelist = "select file_name as filename,file_path as filepath from disbursement_files where disbursement_no  =? ";
	
	public static String GET_MDA = "select month_year from mda_hdr where supplier_code = ? and is_submit = 'Submitted' order by year desc, month desc limit 1" ; 
	
	public static final String OpetExpenseTypeList = "select et.exp_code as expenseTypeOpr,et.exp_type_name as expenseDescOpr, at.desc_id as expenseOpr, at.exp_desc acctTypeOpr from disbursement_acct_exp_type et inner join disbursement_acct_exp_desc at on et.exp_code = at.exp_code  where  et.exp_code in('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015') and at.desc_id <> 'ED015'";
	
	public static String GET_Galex_Cix = "select count(sector_id) from voyage where (sector_id = 'GALEX' or sector_id = 'CIX') and voyage_id = ? " ; 
	
	public static final String LASHING_Galex_Cix = "with a as (select '01/01/2018' , now(), ?, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
			+ "3 as flexi_20,3 as flexi_40 ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ?  "
			+" union all "
			+ "  select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
			+ " union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on ? = b.pol where coalesce(sailing_dt , now()) between '01/01/2018' and now() ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c";
	
	public static final String TALLY_KRPUS = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+" union all "
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40),'0') as tcAmountOpr from c ";
	
	public static final String TALLY_Berth_Date = "select to_char(berthed,'DD/MM/YYYY hh24:mi') berthed_date from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ?";
	
	public static final String TALLY_Berth_Count = "select count(berthed) from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ?";
	
	public static final String TALLY_Imco = "with a as (select from_dt , to_dt, pol,imco_20,imco_40 "
			+ " from "
			+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,imco_20,imco_40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+" union all "
			+ " select sailing_dt,voyage_id,pod,pol,fpod,imco_20,imco_40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,imco_20,imco_40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id, "
			+ "b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(imco_20+imco_40),'0') as tcAmountOpr from c ";
	
	public static final String TALLY_Reefer = "with a as (select from_dt , to_dt, pol,r20,r40 "
			+ " from "
			+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,r20,r40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+" union all "
			+ " select sailing_dt,voyage_id,pod,pol,fpod,r20,r40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
			+ "union all"
			+ " select sailing_dt,voyage_id,pod,pol,fpod,r20,r40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id, "
			+ "b.r20*a.r20 as r20,b.r40*a.r40 as r40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(r20+r40),'0') as tcAmountOpr from c ";
	
	
	public static final String Agency_Crc_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "other_port_cost where rate_type = 'AGENCY CRC' and pol = ? ), "
	+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY' "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' "
	+ ") "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
	+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
	+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
	+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE "
	+ "), "
	+ "d as ( "
	+ " "
	+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
	+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
	+ " "
	+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
	+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
	+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
	+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
	+ "di40C*imco_40R as di40A "
	+ "from c ) "
	+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
	+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
	+ " "
	+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
	+ " "
	+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
	+ " "
	+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
	+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Tally_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
			+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
			+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
			+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE), "
			+ "d as ( "
			+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
			+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
			+ " "
			+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
			+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
			+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
			+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
			+ "di40C*imco_40R as di40A "
			+ "from c) "
			+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
			+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
			+ " "
			+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
			+ " "
			+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
			+ " "
			+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
			+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Tally_KRPUS_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
	+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE =? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
	+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
	+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
	+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE), "
	+ "d as ( "
	+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
	+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
	+ " "
	+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
	+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
	+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
	+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
	+ "di40C*imco_40R as di40A "
	+ "from c) "
	+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
	+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
	+ " "
	+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
	+ " "
	+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
	+ " "
	+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
	+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Terminal_Stevedore_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
	+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and shipment='FI/CY' "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' ) "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
	+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
	+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
	+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE), "
	+ "d as ( "
	+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
	+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
	+ " "
	+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
	+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
	+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
	+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
	+ "di40C*imco_40R as di40A "
	+ "from c) "
	+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
	+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
	+ " "
	+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
	+ " "
	+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
	+ " "
	+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
	+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Lashing_breakup ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "flexi_20,flexi_40 from "
	+ "other_port_cost where rate_type = 'Lashing' and pol = ? ), "
	+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
	+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
	+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
	+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE "
	+ "),d as ( "
	+ " "
	+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
	+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
	+ " "
	+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
	+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
	+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
	+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
	+ "di40C*imco_40R as di40A "
	+ "from c ) "
	+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
	+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
	+ " "
	+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
	+ " "
	+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
	+ " "
	+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
	+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";
	
	
	public static final String Lashing_galexCix_breakup ="with a as (select '01/01/2018' , now(), ?, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
	+ "3 as flexi_20,3 as flexi_40 ), "
	+ "b as(  select sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
	+ "union all "
	+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
	+ ",c as ( "
	+ "select b.pol,b.voyage_id,PORT_SEQUENCE, "
	+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
	+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
	+ "from b inner join a on ? = b.pol where coalesce(sailing_dt , now()) between '01/01/2018' and now() GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE) "
	+ ", "
	+ "d as ( "
	+ " "
	+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
	+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
	+ " "
	+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
	+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
	+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
	+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
	+ "di40C*imco_40R as di40A "
	+ "from c ) "
	+ "select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
	+ "max(m20C) m20C,max(m40C) m40C,max(m45C) m45C,max(d20C) d20C,max(d40C) d40C,max(d45C) d45C,max(r20C) r20C,max(r40C) r40C,max(oog20C) oog20C,max(oog40C) oog40C,max(imco_20C) imco_20C,max(imco_40C) imco_40C,max(flexi_20C) flexi_20C,max(flexi_40C) flexi_40C,max(di20C) di20C,max(di40C) di40C, "
	+ " "
	+ "max(m20R) m20R,max(m40R) m40R,max(m45R) m45R,max(d20R) d20R,max(d40R) d40R,max(d45R) d45R,max(r20R) r20R,max(r40R) r40R,max(oog20R) oog20R,max(oog40R) oog40R,max(imco_20R) imco_20R,max(imco_40R) imco_40R,max(flexi_20R) flexi_20R,max(flexi_40R) flexi_40R,max(di20R) di20R,max(di40R) di40R, "
	+ " "
	+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
	+ " "
	+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
	+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE order by PORT_SEQUENCE desc";


	public static final String Terminal_Stevedore_CNNGB_breakup = "with t1 as ( "
			+ "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'REGULAR' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type ='REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=?  and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and shipment='FI/CY' and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
			+ ",c as ( "
			+ "select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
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
			+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ " "
			+ "t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type <>'REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and port_sequence=? and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and pod_seq=? and shipment='FI/CY' and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
			+ ",c as ( "
			+ "select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select case when voyage_id =? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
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
			+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol,port_sequence asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ " "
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
			+ "  "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'REGULAR' as loadType from t1 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "union all "
			+ " "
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
			+ ")"
			+ "select * from CNNGB order by PORT_SEQUENCE desc";
	
	
	public static final String Terminal_Stevedore_CNSHK_breakup = "with t1 as ( "
			+ "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'REGULAR' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type ='REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=?  and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag ='0' "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
			+ ",c as ( "
			+ "select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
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
			+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'REGULAR' as loadType from d), "
			+ " "
			+ "t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40,'TRANSHIPMENT' from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNSHK' and load_type <>'REGULAR'), "
			+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNSHK' and port_sequence=? and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNSHK' and pod_seq=? and shipment='FI/CY' and flag :: numeric > 0 "
			+ "union all "
			+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNSHK' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
			+ ",c as ( "
			+ "select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
			+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
			+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
			+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
			+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT',b.port_sequence "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
			+ "d as (select case when voyage_id =? then 'Load' else 'Discharge' end as voyageNo, pol,port_sequence, "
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
			+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol,port_sequence asc) "
			+ "select *,(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount,'TRANSHIPMENT' as loadType from d) "
			+ " "
			+ ",CNSHK as ( "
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
			+ "  "
			+ "(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco20A+imco40A+flexi20A+flexi40A+di20A+di40A) tcAmount, "
			+ "'REGULAR' as loadType from t1 "
			+ "group by voyageNo,pol,port_sequence "
			+ ",t1.m20A,t1.m40A,t1.m45A,t1.d20A,t1.d40A,t1.d45A,t1.r20A,t1.r40A,t1.oog20A,t1.oog40A,t1.imco20A,t1.imco40A,t1.flexi20A,t1.flexi40A,t1.di20A,t1.di40A "
			+ "union all "
			+ " "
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
			+ ")"
			+ "select * from CNSHK order by PORT_SEQUENCE desc";
	
	
	public static final String Tally_Charges_List = "select description as description, additional_charges as additionalCharge, m20 as m20,"
			+ "m40 as m40,m45 as m45,d20 as d20,d40 as d40, d45 as d45,r20 as r20,r40 as r40,oog20 as oog20,oog40 as oog40,imco20 as imco20,"
			+ "imco40 as imco40,flexi20 as flexi20,flexi40 as flexi40,di20 as di20,di40 as di40 from tally_charges";
	
	public static final String Lashing_Charges_List = "select description as description, additional_charges as additionalCharge, m20 as m20,"
			+ "m40 as m40,m45 as m45,d20 as d20,d40 as d40, d45 as d45,r20 as r20,r40 as r40,oog20 as oog20,oog40 as oog40,imco20 as imco20,"
			+ "imco40 as imco40,flexi20 as flexi20,flexi40 as flexi40,di20 as di20,di40 as di40 from lashing_charges";
	
	public static final String Insert_Additional_Charges_Hdr = "INSERT INTO additional_charge_da_hdr(ach_id, vessel, voyage, port, cost_type, created_by, created_date,port_seq)"
											+ "VALUES (?, ?, ?, ?, ?, ?, now(),?)";
	
	
	public static final String Insert_Additional_Charges_dtl = "INSERT INTO additional_charge_da_dtl(acdtl_id, ach_id, description, additional_charges, m20, m40,m45, d20, d40, d45, r20, r40, oog20, oog40, imco20, imco40, flexi20,flexi40, di20, di40,load_type) "
								+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	

	public static final String Additional_Charges_Hdr_PIN = "SELECT CASE WHEN MAX(ach_id) IS NULL THEN 'AC00001' ELSE rpad(MAX(ach_id),2,'AC')|| lpad(cast(cast((SUBSTRING(MAX(ach_id),4)) as int) + 1 as text),5,'0') END ach_id FROM additional_charge_da_hdr";

	public static final String Additional_Charges_dtl_PIN = "SELECT CASE WHEN MAX(acdtl_id) IS NULL THEN 'ACD000001' ELSE rpad(MAX(acdtl_id),3,'ACD')|| lpad(cast(cast((SUBSTRING(MAX(acdtl_id),5)) as int) + 1 as text),6,'0') END acdtl_id FROM additional_charge_da_dtl";

	public static final String Additional_Charges_List = "select ach_id as acId,vessel as vesselCode ,voyage as voyageNo, port as portCode,cost_type as costType from additional_charge_da_hdr order by ach_id desc";

	public static final String Additional_Charges_Edit_Hdr = "select vessel as vesselCode ,voyage as voyageNo, concat(TRIM(port_seq),'-',port) as portCode,cost_type as costType from additional_charge_da_hdr where ach_id = ?";

	public static final String Additional_Charges_Edit_Dtl1 = "select  description as description, additional_charges as additionalCharge, m20 as m20,"
			+ "m40 as m40,m45 as m45,d20 as d20,d40 as d40, d45 as d45,r20 as r20,r40 as r40,oog20 as oog20,oog40 as oog40,imco20 as imco20,"
			+ "imco40 as imco40,flexi20 as flexi20,flexi40 as flexi40,di20 as di20,di40 as di40 from additional_charge_da_dtl where ach_id = ? and load_type = 'Load'";
	
	public static final String Additional_Charges_Edit_Dtl2 = "select  description as description, additional_charges as additionalCharge, m20 as m20D,"
			+ "m40 as m40D,m45 as m45D,d20 as d20D,d40 as d40D, d45 as d45D,r20 as r20D,r40 as r40D,oog20 as oog20D,oog40 as oog40D,imco20 as imco20D,"
			+ "imco40 as imco40D,flexi20 as flexi20D,flexi40 as flexi40D,di20 as di20D,di40 as di40D from additional_charge_da_dtl where ach_id = ? and load_type = 'Discharge'";

	public static final String Additional_Charges_Update_Hdr = "UPDATE additional_charge_da_hdr SET  vessel=?, voyage=?, port=?, cost_type=?, modified_by=?, modified_date=now(),port_seq=? WHERE ach_id=?";
			
	public static final String Additional_Charges_Update_Dtl = "UPDATE additional_charge_da_dtl SET  description=?, additional_charges=?, m20=?, m40=?, m45=?, d20=?, d40=?, d45=?, r20=?, r40=?, oog20=?, oog40=?, imco20=?, imco40=?, flexi20=?, flexi40=?, di20=?, di40=? ";

	public static final String Additional_Charges_Delete_Hdr = "DELETE FROM additional_charge_da_hdr WHERE ach_id=?";
			
	public static final String Additional_Charges_Delete_Dtl = 	"DELETE FROM additional_charge_da_dtl WHERE ach_id=?";
	
	public static final String Load_List = 	"SELECT  sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20-di20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 FROM loading_summary where port_sequence=? and pol=? and voyage_id=? and slot_code='BA1000' group by voyage_id,pol,port_sequence";

//	public static final String Discharge_List = "SELECT  sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 FROM loading_summary where port_sequence=? and pod=? and voyage_id=? and slot_code='BA1000' group by voyage_id,pol,port_sequence";

	/*public static final String Discharge_List = "SELECT  sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20-di20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 FROM loading_summary where pod_seq=? and pod=? and voyage_id=? and slot_code='BA1000' group by voyage_id,pod,pod_seq "
	+ "union "
	+ "select sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20-di20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 from  loading_summary where approved_by is  not null and slot_code like 'BA1000' and voyage_id in( "
	+ "select voyage_id from voyage_port where voyage_id in(  select pre_voyage from voyage where voyage_id= ? ) and is_next_voyage='Y' "
	+ "and from_port_id=?) and pod=? and pod_seq::int =(select max(port_sequence) as pod_seq from voyage_port where voyage_id in(select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y'  and from_port_id=?)";*/
	
	public static final String Discharge_List ="with t as ( "
	+ "SELECT  sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20-di20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 FROM loading_summary where pod_seq=? and pod=? and voyage_id=? and slot_code='BA1000' group by voyage_id,pod,pod_seq "
	+ "union "
	+ "select sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20-di20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40 from  loading_summary where approved_by is  not null and slot_code like 'BA1000' and voyage_id in( "
	+ "select voyage_id from voyage_port where voyage_id in(  select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y' "
	+ "and from_port_id=?) and pod=? and pod_seq::int =(select max(port_sequence) as pod_seq from voyage_port where voyage_id in(select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y'  and from_port_id=?)) "
	+ "SELECT  sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40-di40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco20) as imco20,sum(imco40) as imco40,sum(flexi20) as flexi20,sum(flexi40) as flexi40,sum(di20) as di20,sum(di40) as di40 from t";
	
}