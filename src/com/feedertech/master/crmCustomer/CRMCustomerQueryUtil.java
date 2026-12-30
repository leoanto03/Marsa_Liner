package com.feedertech.master.crmCustomer;

import org.springframework.jdbc.core.PreparedStatementCreator;

public class CRMCustomerQueryUtil {
	
	
	public static final String Check_Customer ="select count(*) from customer_master where cust_code = ?";
	public static final String Check_GST_Exist ="select count(*) from customer_master where  tax_no=? and tax_no='null' and tax_no='undefined' and tax_no='NA' and tax_no='na' and tax_no='' and tax_no='N/A' and tax_no='n/a' and tax_no='NILL' and tax_no='nill' and tax_no='-' and tax_no='N.A.' and tax_no='n.a.' and tax_no='N.A' and tax_no='n.a' ";
	public static final String Check_GST_Exist_Update ="select count(*) from customer_master where  tax_no=? and cust_code!= ? and tax_no='null' and tax_no='undefined' and tax_no='NA' and tax_no='na' and tax_no='' and tax_no='N/A' and tax_no='n/a' and tax_no='NILL' and tax_no='nill' and tax_no='-' and tax_no='N.A.' and tax_no='n.a.' and tax_no='N.A' and tax_no='n.a' ";

	
	public static final String INSERT ="insert into customer_master (cust_code,cust_name,cust_short_name,address,office_no,state,telex_no,"
			+ "country_name,cr_limit,fax_no,exchange_rate,"
			+ "email,currency,booking_person_email,booking_person,sales_person_email,sales_person,operation_person_email,operation_person,finance_person_email,finance_person,"
			+ "fax_num,invoice_email,tel_num,cust_category,finance_attn,subslot,shipper,consignee,notify_party,agreement_party,"
			+ "jv_partner,cust_type,credit_cust,payment_center,company_type,active,slot_operator,related_party,Booking,"
			+ "pricing,operations,finance,vat_no,bl_related,city,attached_file,is_vessel,"
			+ "payer,acct_head_code,trade_name,code_no,tax_no,license_no,director_name,director_no,"
			+ "director_id,author_name,author_no,author_id,address1,comp_cons,date,reg_no,"
			+ "nat_of_business,prop_name,prop_no,prop_id,acct_incharge_name,acct_incharge_no,"
			+ "acct_incharge_id,bank_name,branch_name,bank_address,cust_acc_no,iban_no,gen_cargo,ref_cargo,category,both_u,"
			+ "date_of_birth,cr_days,other_category,other_comp_cons,other_nature_of_business,ie_code,hau_code,tan,terr_code,key_name,website,trade,"
			+ "created_by,tax_exemption,is_block,is_nongst,nongst_remarks,pan_no,notify_email,pin_code,company_reg_date,apprv_days,apprv_value,credit_apprv_by,credit_valid_till,credit_approved_level1,credit_approved_level2,created_on,is_sezcustomer,sezwp,tend_ExRcheck,cust_tend_exrate,inactive_reason,cust_cat_type, vendor_code_map ) "
			+ "values(?,upper(?),upper(?),upper(?),?,?,?,?,?,?,"
			+ "?,?,?,?,?,?,?,?,?,?,"
			+ "?,?,?,?,?,?,?,?,?,?,"
			+ "?,?,?,?,?,?,?,?,?,"
			+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
			+ "to_date(?,'dd/mm/yyyy'),"
			+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,to_date(?,'dd/mm/yyyy'),?,?,now(),?,?,?,?,?,?,?) returning cust_code";
	
	public static String list="select cust_code as custCode,upper(cust_name) as custname,upper(cust_short_name) as custshortname,country_name as countryname,payment_center as paymentcenter, active as active,user_name as createdby ,a.acct_head_code as acctHead, (select country_name from country_master where country_code  = a.country_name ) as countryname ,(select country_name from country_master where country_code  = a.payment_center ) as paymentcenter , case when is_vessel is null then 'No' else 'Yes' end vesselOpr,  case when active is false then 'No' else 'Yes' end activeStatus  from customer_master a left join user_master b on a.created_by=user_id  where 1=1";
	
	
	public static final String delete="delete from customer_master where cust_code=?";
	
	public static final String DELETE_CUSTOMER_CREDENTIALS="delete from customer_website_credentials where webuid=?";

	
	public static final String GET_CUSTOMER= "select cust_code as custCode,upper(cust_name) as custname,upper(cust_short_name) as custshortname , "
			+ "			upper(c.address) as address ,office_no as officeno,state as state,telex_no as telexno,pan_no as panNo, "
			+ "			country_name as countryname, coalesce(cr_limit,0.0) as crlimit,fax_no as faxno,exchange_rate as exchangerate, "
			+ "			email as email,currency as currency,booking_person_email as bookingemail,booking_person as bookingperson, "
			+ "			sales_person_email as salesemail,case when is_block='t' then 'Yes' WHEN is_block='f' then 'No' else 'N.A' end as isblockView, "
			+ "			case when is_nongst is false then 'No' when is_nongst is true then 'Yes' else is_nongst end  as nongst,nongst_remarks as nonGstRemarks, "
			+ "			case when is_nongst='t' then 'Yes' WHEN is_nongst='f' then 'No' else 'N.A' end as nongstView, "
			+ "			sales_person as salesperson,u2.user_name as salesname,operation_person_email as operationemail,ie_code as iecode,hau_code as haucode, "
			+ "			operation_person as operationperson,finance_person_email as financeemail, "
			+ "			finance_person as financeperson,fax_num as faxnum,invoice_email as invoiceEmail, "
			+ "			tel_num as telnum,cust_category as custcategory,finance_attn as financeattn, "
			+ "			subslot as subslot,shipper as shipper,consignee as consignee,notify_email as notifyEmail,apprv_days as approvedDays,apprv_value as approvedValue,credit_approved_level1 as level1,credit_approved_level2 as level2,credit_apprv_by as creditAprovedBy,to_char(credit_valid_till,'dd/MM/yyyy') as validTill,pin_code as pinCode "
			+ "			,notify_party as notifyParty,agreement_party as agreementParty, "
			+ "			(select customer_type_name  from customer_type where customer_type.customer_type_code=c.cust_category ) as custTypeName, "
			+ "			jv_partner as jvPartner,cust_type as custType,tan as tan, "
			+ "			credit_cust as creditcust,payment_center as paymentcenter,c.is_block as isblock, "
			+ "			case when is_credit_approved is true then 'Approved' when is_credit_approved is false then 'Rejected' else 'Except' end as isCreditApp,  "
			+ "			company_type as companytype,active as active,slot_operator as slotoperator,related_party as relatedparty,booking as booking,pricing as pricing,operations as operations, "
			+ "			finance as finance,vat_no as vatno,bl_related as bl,city as city,attached_file as attachedfile,is_vessel as isvessel,payer as payer, c.acct_head_code as acctHead, trade_name as tradename,iban_no as IbanNo, cust_acc_no as  custAcNo, bank_address  as bankAdd, branch_name as branchName, "
			+ "			bank_name  as bankName,acct_incharge_name  as acctInName, acct_incharge_no as acctInNameNo, acct_incharge_id  as acctInNameId, prop_name as propName,prop_id as propid,prop_no  as propNo, nat_of_business as natureofBusiness,reg_no as regNo, to_char(date,'dd/mm/yyyy')  as fromDate, comp_cons as compcons, "
			+ "			address1  as address1, trade as trade,author_name as authorName, author_no as authorNo,author_id as authorId, director_name as directorName, director_id  as directorId, director_no  as directorNo, license_no as licenseNo, tax_no  as taxNo,code_no  as codeNo,case when gen_cargo is true then 'GENERAL CARGO' when ref_cargo is true then 'REEFER CARGO' when both_u is true then 'HAZ' end  as cargoView,gen_cargo as gencargo ,ref_cargo as refercargo,category as category,both_u as both , "
			+ "			case when attached_file ='P' then 'PDF' when attached_file ='E' then 'EDI' when attached_file='H' then 'HTML'  end as fileformat  , "
			+ "			case when booking='t' then 'Booking' when pricing='t' then 'Pricing' when operations='t' then 'Operations' when finance='t' then 'Finance' end as depttype, "
			+ "			case when cust_type='C' then 'Credit' when cust_type='P' then 'Prior Loading' when cust_type='D' then 'Deposit Cheque' end ctype,to_char(date_of_birth,'dd/mm/yyyy')  as dateofbirth, "
			+ "			cr_days as crdays ,other_category as category1,other_comp_cons as compcons1, "
			+ "			other_nature_of_business as natureofBusiness1,state as state,case when active='t' then 'Yes' WHEN ACTIVE='f' then 'No' else 'N.A' end as activeName,terr_code as territoryCode,inactive_reason, "
			+ "			key_name as keyName,website as website ,case when related_party='t' then 'Yes' WHEN related_party='f' then 'No' else 'N.A' end as rpName  , "
			+"			u.user_name as createdby,to_char(c.created_on,'dd/mm/yyyy') as createdon  , "
			+"			u1.user_name as modifiedby,to_char(c.modified_on,'dd/mm/yyyy')   as modifiedon,tax_exemption as excemption,is_sezcustomer as sezCustomer,sezwp as sezWp,tend_ExRcheck as istendExRcheck ,cust_tend_exrate as tenderExrate,"
			+"	(select cust_name from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as nop,"
			+"	(select to_char(date_of_birth,'dd/mm/yyyy') from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1)  as dob1,"
			+"	(select designation from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as designation,"
			+"	(select department from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as department,"
			+"	(select mobile_no from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as mobileNo,"
			+"	(select tel_no from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as telNo,"
			+"	(select email_id from customer_master_mge_details  where customer_master_mge_details.cust_code=c.cust_Code limit 1) as emailId,"
			+"to_char(c.company_reg_date,'dd/mm/yyyy') as companyRegDate,(select count(*) from website_credentials_customer where cust_id =cust_code limit 1) as checkExistCount,c.cust_cat_type as customerCatType,c.vendor_code_map as vendor,case when (select count(*) from outward_bls ob where ob.client_id=c.cust_code)>0 then true else false end as blcreationcheck    "
			+"			from customer_master c left join user_master u on u.user_id=c.created_by "
			+"			left join user_master u1 on u1.user_id=c.modified_by "
			+"			left join user_master u2 on u2.user_id=c.sales_person   where 1=1  ";
			
			
	
	public static final String GENERATE_CUSTOMER_CODE ="SELECT  case when (select max(cust_code )from customer_master where cust_code~*?) is null then '0001' ELSE   lpad(cast(cast((SUBSTRING((select max(cust_code) from customer_master where cust_code~*?),3)) as int)+1  as text),4,'0')  END";
	
	//public static final String GENERATE_CUSTOMER_CODE = "   SELECT  case when (select max(cust_code )from customer_master where cust_code~*?) is " 
	//+ " null then '0001' ELSE   cast(cast(((select max(SUBSTRING(cust_code, 3)::int) from customer_master where cust_code~*?)) as int)+1  as text)  END";

	public static final String UPDATE = "update customer_master set cust_name=upper(?),cust_short_name=upper(?),address=upper(?),"
			+ "office_no=?,state=?,telex_no=?,country_name=?,cr_limit=?,fax_no=?,exchange_rate=?,"
			+ "email=?,currency=?,booking_person_email=?,booking_person=?,sales_person_email=?,"
			+ "sales_person=?,operation_person_email=?,operation_person=?,finance_person_email=?,finance_person=?,"
			+ "fax_num=?,invoice_email=?,tel_num=?,cust_category=?,finance_attn=?,subslot=?,shipper=?,consignee=?,notify_party=?,agreement_party=?,"
			+ "jv_partner=?,cust_type=?,credit_cust=?,payment_center=?,company_type=?,active=?,slot_operator=?,related_party=?,Booking=?,"
			+ "pricing=?,operations=?,finance=?,vat_no=?,bl_related=?,city=?,attached_file=?,is_vessel=?,payer=?, "
			+ "trade_name=?,code_no=?,tax_no=?,license_no=?,director_name=?,director_no=?,"
			+ "director_id=?,author_name=?,author_no=?,author_id=?,address1=?,comp_cons=?,date=to_date(?,'dd/mm/yyyy'),reg_no=?,"
			+ "nat_of_business=?,prop_name=?,prop_no=?,prop_id=?,acct_incharge_name=?,acct_incharge_no=?,"
			+ "acct_incharge_id=?,bank_name=?,branch_name=?,bank_address=?,cust_acc_no=?,iban_no=?,gen_cargo=?,ref_cargo=?,category=?,both_u=?,"
			+ "date_of_birth=to_date(?,'dd/mm/yyyy'),cr_days=?,other_category=?,other_comp_cons=?,other_nature_of_business=?,"
			+ "ie_code=?,hau_code=?,"
			+ "tan=?,terr_code=?,key_name=?,website=?,trade=?,tax_exemption=?,modified_by=?,is_block=?,is_nongst=?,nongst_remarks=?,pan_no=?,notify_email=?,pin_code = ?,company_reg_date=to_date(?,'dd/mm/yyyy'),modified_on=now()"
			+ ""
			+ ""
			+ ""
			+ ""
			+ " ,apprv_days = ?,apprv_value = ?,credit_apprv_by = ?,credit_approved_level1 = ?,credit_approved_level2 = ?,credit_valid_till =to_date(?,'dd/mm/yyyy'),is_sezcustomer=?,sezwp=?, tend_ExRcheck =?,cust_tend_exrate = ?,inactive_reason=?,cust_cat_type =? , vendor_code_map=?  where cust_code=?";

	public static final String UPDATE_INACTIVE_CUSTOMER = "update customer_master set active=?, inactive_reason=?, modified_by=?,modified_on=now() where cust_code=?"; 
/*	public static final String INSERTKYC ="insert into customer_kyc (cust_code,cust_name,cust_short_name,call_date,source,communication,"
			+ "direction,subject,message,follow_date,assigned_to,person_met) values(?,?,?,?,?,?,?,?,?,?,?,?)";
	
	
	public static final String GET_CUSTOMERKYC = "select cust_code as custCode,cust_name as custName,cust_short_name as custshortName,call_date as callDate,source as source,communication as communication,"
			+ "direction as direction,subject as subject,message as message1,follow_date as followDate,assigned_to as assignedto,person_met as personmet from customer_kyc where cust_code=?";
	
	public static final String UPDATEKYC = "update customer_kyc set cust_name=?,cust_short_name=?,call_date=?,source=?,communication=?," 
			+ "direction=?,subject=?,message=?,follow_date=?,assigned_to=?,person_met=? where cust_code=?";

	public static final String select_count = "select count(*) from customer_kyc where cust_code=?";
*/
	public static final String COUNTRYDROPDOWN = "select distinct country_code as id,  (coalesce(country_code,'-')|| '-' || coalesce(country_name,'-')) as text  from country_master order by text";

	public static final String CURRENCYDROPDOWN = "select currency_code as id,CONCAT(currency_code, '-' ,currency_name) as text from currency_master ORDER BY currency_code ASC";

	public static final String STATEDROPDOWN ="select state_code as id,CONCAT(state_code,'-',state_name) as text from state ORDER BY state_code ASC";

	public static final String PAYERDROPDOWN ="select cust_code as id,CONCAT(cust_code, '-' ,cust_name) as text from customer_master ORDER BY cust_code ASC";

	public static final String GET_Quotation_list ="select * from customer_quotation_view(?,?,?)";
	
	public static final String creditAprrovedByList =" select regional_code as id,head_name as text  from vw_get_regional_head()";

	public static final String GET_BOOKING_list ="select * from customer_booking_view(?,?,?)";


	public static final String INSERT_FILES = "insert into customer_CA_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String INSERT_FILES_KYC = "insert into customer_KYC_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String GET_FILE_PATH = "select cust_code,file_path,file_name from customer_ca_files where cust_code=?";

	public static final String GET_FILE_PATH1 ="select cust_code,file_path,file_name from customer_kyc_files where cust_code=?";

	public static final String GET_RATE_list =	 "select quotation_no as quotationNo,pol_id as pol,pod_id as pod, "
			+ "to_char(quotation_date,'dd/mm/yyyy') as quotationDate, "
			+ "to_char(valid_till,'dd/mm/yyyy') as validDate, status as status from quotation_hdr where agre_party_id=? and status='Pending'";


	public static final String GET_INVOICE_list = "select * from vw_customer_invoice(?,?,?)";
	
	public static final String GET_customer_Name = "select cust_name as custName from customer_master where cust_code =?";

	public static final String INSERT_DTL = " insert into customer_master_mge_details(cust_code,cust_name,designation,department,"
			+ "mobile_no,tel_no,email_id,date_of_birth,created_by,created_on) values(?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,now())";

	public static final String INSERT_DTL_REP =  " insert into customer_master_rep_details(cust_code,cust_name,"
			+ "mobile_no,tel_no,email_id,created_by,created_on) values(?,?,?,?,?,?,now())";

	public static String CHECK_CUSTOMER_ACCT_HEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from customer_master where acct_head_code ~*?) IS NULL  THEN '0001' ELSE  lpad(cast(MAX(SUBSTRING(acct_head_code,5)::integer) + 1 as text),4,'0') END FROM customer_master ";
			
	//public static String CHECK_CUSTOMER_ACCT_HEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from customer_master where acct_head_code ~*?) IS NULL \r\n" + 
	//		"THEN '0001' ELSE  (select cast(MAX(SUBSTRING(acct_head_code,5)::integer) + 1 as text) from customer_master where acct_head_code ~*?) END ";

	public static String get_customer_mrge = ""
			+ "select cust_code as custCode,cust_name as name,designation as designation,department as department, mobile_no as mobileNo, tel_no as telNo,email_id as emailId, "
			+ "to_char(date_of_birth,'dd/mm/yyyy') as dob ,department_master.dept_name as deptName,designation_master.desgn_name as desgnName from customer_master_mge_details left join department_master on customer_master_mge_details.department=department_master.dept_code left join designation_master on  customer_master_mge_details.designation= designation_master.desgn_code where cust_code=?";

	public static String get_customer_rep="select cust_code as custCode,cust_name as name, mobile_no as mobileNo,"
			+ " tel_no as telNo,email_id as emailId from customer_master_rep_details  where cust_code=?";
			

	public static final String DELETE_DTL1_ROW = "delete from customer_master_mge_details where cust_code=?";
	public static final String DELETE_DTL2_ROW = "delete from customer_master_rep_details where cust_code=?";

	public static final String INSERT_ADDRESS = "insert into customer_address_proof_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String GET_FILE_PATH2 = "select cust_code,file_path,file_name from customer_address_proof_files where cust_code=?";
	
	public static final String GET_FILE_taxpath ="select cust_code,file_path,file_name from customer_exs_support_files where cust_code=?";
	
	public static final String TERRITORY = "select territory_code as id ,territory_code as text from territory";

	public static final String GET_SALES = "select territory_person as id,e.user_name as text  from territory  t left join  user_master e on e.user_id=t.territory_person where territory_code=?";
			
	public static final String GET_COUNT = "select count (*) from territory where territory_head =(select  user_ref_id_emp from user_master where user_id=?)";

	public static final String TERRITORY_LIST = "select territory_code as id ,territory_code as text from territory  where territory_head =(select  user_ref_id_emp from user_master where user_id=? limit 1)";

	public static final String INSERT_GST_DOCUMENT= "insert into customer_gst_document_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String GET_FILE_PATH3 ="select cust_code,file_path,file_name from customer_gst_document_files where cust_code=?";
			
	public static final String GET_CUSTOMER_COUNT ="select * from check_customer_active (?)";
	
	public static final String GET_WEBCUSTOMER_COUNT ="select count(*) from customer_website_credentials where webuid=?";

	public static final String GET_SHRT_NAME_DUPLICATE = "select count(*) from customer_master where upper(cust_short_name)=upper(trim(?))";
	
	public static final String INSERT_WEBSITE_CUSTOMER_REGISTER ="insert into  customer_website_credentials(cust_id,user_name,password,emailid,created_by,created_date) values(?,?,?,?,?,now())";
	
	public static final String CHECK_EXIST_CUSTOMER_CREDENTIALS="select count(*) as checkExistCount from website_credentials_customer where cust_id =?";
	
	public static final String INSERT_WEBSITE ="insert into  website_credentials_customer(cust_id,first_name,password,emailid,webuid,created_by,created_date) values(?,?,?,?,?,?,now())";

	public static final String INSERT_FILES_TAX = "insert into customer_exs_support_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String INSERT_FILES_GST = "insert into customer_nongst_support_files (cust_code, file_name , file_path) values(?,?,?)";

	public static final String GET_FILE_taxpath_GST = "select cust_code,file_path,file_name from customer_nongst_support_files where cust_code=?";

	public static final String GET_BOOKINGCANCEL_list = "select * from customer_booking_cancel_view(?)";
	
	public static final String GET_SalesCall_list = "select * from salescall_list() where customer =?";


	public static final String GET_WEB_CUSTOMER_REGISTER_DETAILS = "select webuid as webRegUniqId,cust_id as customerID,user_name as userName,emailid as emailID,password as password from customer_website_credentials where cust_id=?";

	public static final String GET_CUSTOMER_BOOKING_COUNT = "select count(*) from booking where customer =?";


	public static final String GET_details_list = "  select cmd.cust_code as custCode , cmd.cust_name as nop ,department as department , designation as designation  , mobile_no as mobileNo ,email_id as emailId ,  tel_no as telNo ,case when to_char(cmd.date_of_birth,'dd/mm/yyyy') = '01/01/0001' then null else to_char(cmd.date_of_birth,'dd/mm/yyyy') end as dob1   ,cust_short_name  as  custshortname , acct_head_code as acctHead , a.cust_name as custname  , (select country_name from country_master where country_code  = a.country_name )  as countryname   from customer_master_mge_details cmd left join   customer_master a  on  a.cust_code =  cmd.cust_code  where 1=1  ";

	public static final String updateCreditApprove = "update customer_master set is_credit_approved = true  where cust_code = ? ";	
	
	public static final String updateCreditReject = "update customer_master set is_credit_approved = false where cust_code = ? ";
	
	public static String Search_List = " select cust_code as custCode, cust_name  as custname, cust_short_name  as custshortname,  payment_center as paymentcenter, p.portname as custLocation,active as active,user_name as createdby ,a.acct_head_code as acctHead, \r\n"
			+ "cm.country_name as countryname ,  cm1.country_name as paymentcenter ,  case when is_vessel is null then 'No' else 'Yes' end vesselOpr,  case when active is false then 'No' else 'Yes' end activeStatus   \r\n"
			+ "from customer_master a   left outer join user_master b on a.created_by=user_id    left join territory t on territory_code = terr_code   \r\n"
			+ "left join  country_master cm on cm.country_code = a.country_name left join  country_master cm1 on cm1.country_code = a.payment_center\r\n"
			+ "left join port_master p on(portisocode = t.location and p.porttype = 'Port' and p.isactive = 'Y' and a.country_name=p.country_code) where 1=1 ";
	public static String get_invType = "select case\r\n" + 
			"when invoice_type in ('FreightInv','LocalsOnly','FreightOnly','TP') then 'Freight Invoice'\r\n" + 
			"when invoice_type in ('InvImp','ImpFreightOnly','ImpLocalsOnly') then 'Import Invoice' end \r\n" + 
			"from invoice_hdr where invoice_no = ?";
	
	public static String cust_agent_list = "select * from vw_get_custlist_agent(?)";
	
	
	public static final String GET_CUSTOMER_EXCEL= "select cust_code as custCode,upper(cust_name) as custname,upper(cust_short_name) as custshortname , "
			+ "			upper(a.address) as address ,office_no as officeno,state as state,telex_no as telexno,pan_no as panNo, "
			+ "			country_name as countryname, coalesce(cr_limit,0.0) as crlimit,fax_no as faxno,exchange_rate as exchangerate, "
			+ "			email as email,currency as currency,booking_person_email as bookingemail,booking_person as bookingperson, "
			+ "			sales_person_email as salesemail,case when is_block='t' then 'True' WHEN is_block='f' then 'False' end as isblockView, "
			+ "			case when is_nongst is null then 'f' else is_nongst end  as nongst,nongst_remarks as nonGstRemarks, "
			+ "			case when is_nongst='t' then 'True' WHEN is_nongst='f' then 'False' end as nongstView, "
			+ "			sales_person as salesperson,u2.user_name as salesname,operation_person_email as operationemail,ie_code as iecode,hau_code as haucode, "
			+ "			operation_person as operationperson,finance_person_email as financeemail, "
			+ "			finance_person as financeperson,fax_num as faxnum,invoice_email as invoiceEmail, "
			+ "			tel_num as telnum,cust_category as custcategory,finance_attn as financeattn, "
			+ "			subslot as subslot,shipper as shipper,consignee as consignee,notify_email as notifyEmail,pin_code as pinCode "
			+ "			,notify_party as notifyParty,agreement_party as agreementParty, "
			+ "			(select customer_type_name  from customer_type where customer_type.customer_type_code=a.cust_category ) as custTypeName, "
			+ "			jv_partner as jvPartner,cust_type as custType,tan as tan, "
			+ "			credit_cust as creditcust,payment_center as paymentcenter,a.is_block as isblock, "
			+ "			company_type as companytype,active as active,slot_operator as slotoperator,related_party as relatedparty,booking as booking,pricing as pricing,operations as operations, "
			+ "			finance as finance,vat_no as vatno,bl_related as bl,city as city,attached_file as attachedfile,is_vessel as isvessel,payer as payer, a.acct_head_code as acctHead, trade_name as tradename,iban_no as IbanNo, cust_acc_no as  custAcNo, bank_address  as bankAdd, branch_name as branchName, "
			+ "			bank_name  as bankName,acct_incharge_name  as acctInName, acct_incharge_no as acctInNameNo, acct_incharge_id  as acctInNameId, prop_name as propName,prop_id as propid,prop_no  as propNo, nat_of_business as natureofBusiness,reg_no as regNo, to_char(date,'dd/mm/yyyy')  as fromDate, comp_cons as compcons, "
			+ "			address1  as address1, trade as trade,author_name as authorName, author_no as authorNo,author_id as authorId, director_name as directorName, director_id  as directorId, director_no  as directorNo, license_no as licenseNo, tax_no  as taxNo,code_no  as codeNo,gen_cargo as gencargo,ref_cargo as refcargo,category as category,both_u as both , "
			+ "			case when attached_file ='P' then 'PDF' when attached_file ='E' then 'EDI' when attached_file='H' then 'HTML'  end as fileformat  , "
			+ "			case when booking='t' then 'Booking' when pricing='t' then 'Pricing' when operations='t' then 'Operations' when finance='t' then 'Finance' end as depttype, "
			+ "			case when cust_type='C' then 'Credit' when cust_type='P' then 'Prior Loading' when cust_type='D' then 'Deposit Cheque' end ctype,to_char(date_of_birth,'dd/mm/yyyy')  as dateofbirth, "
			+ "			coalesce(cr_days,0.0) as crdays ,other_category as category1,other_comp_cons as compcons1, "
			+ "			other_nature_of_business as natureofBusiness1,state as state,case when active='t' then 'True' WHEN ACTIVE='f' then 'False' end as activeName,terr_code as territoryCode, "
			+ "			key_name as keyName,website as website ,case when related_party='t' then 'True' WHEN related_party='f' then 'False' end as rpName  , "
			+"			u.user_name as createdby,to_char(a.created_on,'dd/mm/yyyy') as createdon  , "
			+"			u1.user_name as modifiedby,to_char(a.modified_on,'dd/mm/yyyy')   as modifiedon,tax_exemption as excemption,"
			+"	(select cust_name from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as nop,"
			+"	(select to_char(date_of_birth,'dd/mm/yyyy') from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1)  as dob1,"
			+"	(select designation from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as designation,"
			+"	(select department from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as department,"
			+"	(select mobile_no from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as mobileNo,"
			+"	(select tel_no from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as telNo,"
			+"	(select email_id from customer_master_mge_details  where customer_master_mge_details.cust_code=a.cust_Code limit 1) as emailId,"
			+"to_char(a.company_reg_date,'dd/mm/yyyy') as companyRegDate "
			+"			from customer_master a left join user_master u on u.user_id=a.created_by "
			+"			left join user_master u1 on u1.user_id=a.modified_by "
			+"			left join user_master u2 on u2.user_id=a.sales_person   where 1=1  ";
	public static final String GET_DETENTION_list = "select quotationNo,blNo,tues,\r\n" + 
			"DemFreeDaysPOL as demFTPOL, DemwevierAmtAtPOL as demWPOL, DemInvNoAtPOL as demINPOL, DemInvAmtAtPOL demIAPOL,\r\n" + 
			"             DetFreeDaysPOL as detFTPOL, DetwevierAmtAtPOL as detWPOL, DetInvNoAtPOL as detINPOL, DetInvAmtAtPOL as detIAPOL,\r\n" + 
			"             DemFreeDaysPOD as demFTPOD, DemwevierAmtAtPOD as demWPOD, DemInvNoAtPOD as demINPOD, DemInvAmtAtPOD as demIAPOD,\r\n" + 
			"             DetFreeDaysPOD as detFTPOD, DetwevierAmtAtPOD as detWPOD, DetInvNoAtPOD as detINPOD, DetInvAmtAtPOD as detIAPOD\r\n" + 
			" from vw_customer_detention_report_new(?)";
			
	public static final String GET_Customer_name ="select e.emp_name as name1 from region r inner join employee_master e on e.emp_id = r.regional_head \r\n" + 
			"inner join port_master p on p.region_code = r.reg_code where country_code = ? limit 1";
	
	public static final String GET_Customer_creditLimit ="select cr_limit as creditlimit from customer_master where cust_code =?";
	public static final String GET_Customer_apprvdays ="select coalesce(apprv_days,0::text) as apprvdays from customer_master where cust_code =?";
	public static final String GET_Customer_apprvvalue ="select  coalesce(apprv_value,0::text) as apprvalue from customer_master where cust_code =?";
	public static final String chech_ter_head ="select * from  vw_check_terr_head(?)";

public static final String CHECK_SALES_PERSON = " select count(*) from  territory  where territory_head  =? ";
public static final String Check_GST_Exist_IN = "select count(*) from customer_master where  tax_no=? and  pin_code= ? and active = true";
public static final String Check_GST_ExistNew = "select count(*) from customer_master where  tax_no=?";

public static final String Check_VAT =  "select count(*) from customer_master where  vat_no=? and active = true";

public static final String Check_VAT_For_Update =  "select count(*) from customer_master where  vat_no=? and cust_code not in (?) and active = true";


public static final String Check_GST_Exist_IN_UPDT = "select count(*) from customer_master where  tax_no=? and  pin_code= ? and cust_code not in (?) and active = true";
  
	
}
