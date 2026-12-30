package com.feedertech.finance.controlscreen.disbursementInvoice;

public class DisbursementInvoiceQueryUtil {
	
	public static final String LASHING_GALEX_CIX_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost(?,?,?::text) order by  bcAmountOpr desc limit 1";

	public static final String LASHING_GALEX_CIX_LOAD ="select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost_load(?,?,?::text) order by  bcAmountOpr desc limit 1";
	
	public static final String LASHING_GALEX_CIX_DISCHARGE ="select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost_discharge(?,?,?) order by  bcAmountOpr desc limit 1";


	
	public static final String AGENYC_CRC_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_crc_cost(?,?,?::text) order by  bcAmountOpr desc limit 1";
	
	public static final String TALLY_NEW = "select round(bcAmountOpr,2) as bcAmountOpr from get_tally_cost(?,?,?::text) order by  bcAmountOpr desc limit 1";
	
	
	public static final String TERMINAL_STEVEDORE_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_terminal_stevedore_cost(?,?,?::text) order by  bcAmountOpr desc limit 1";

	
	public static String amount="select coalesce(round(sum(bc_amount::double precision)::decimal,2) ,0)  from voyage_provi_alloc_dtl  where acct_code=?  and voyage = ? and   port=? and port_sequence=?";

public static String invoiceList="select ia_no as invoiceNo,bc_amount as bcAmount  from voyage_provi_alloc_dtl where acct_code=?  and voyage = ? and   port=? and port_sequence=?";
// OLD RUNNING QUERY
//	public static String GET_DISBURSEMENT_INVOICE_LIST= "with draft as "
//			+ "( select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy,get_empname(d.approved_by) as approvedBy from voyage_provi_alloc_draft d left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier where is_approved='D' and company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) ) "
//			+ ",draftapproved as "
//			+ "( select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy,get_empname(d.approved_by) as approvedBy from VOYAGE_PROVI_ALLOC d left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date where d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) ) "
//			+ ",approved as "
//			+ "( select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt , get_empname(d.created_by) as createdBy,get_empname(d.approved_by) as approvedBy from VOYAGE_PROVI_ALLOC d left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) ) "
//			+ ",res as( "
//			+ "select * from draft union select * from draftapproved union select * from approved ) select distinct * from res order by created_dt desc";
//
//public static String GET_DISBURSEMENT_INVOICE_SERACH_LIST= "with vpadraft as ( "
//+ "		(select distinct trim(description) description,max(invoice_no)invoice_no from voyage_provi_alloc_draft group by trim(description)) "
//+ "		),draft as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency, "
//+ "		d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName, "
//+ "		d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy, "
//+ "		get_empname(d.approved_by) as approvedBy,''::text as pda from 	voyage_provi_alloc_draft d "
//+ "			left join vendor_master vm on vm.acct_head_code = d.supplier "
//+ "		 left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "			where is_approved='D' and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
//+ "			)	,draftapproved as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "			to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
//+ "			d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
//+ "			COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
//+ "			d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy,get_empname(d.approved_by) as approvedBy, "
//+ "		 vpad.invoice_no as pda from VOYAGE_PROVI_ALLOC d "
//+ "		 left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "		 left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
//+ "			join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and	d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date "
//+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
//+ "		 where d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ? ) "
//+ "		),approved as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
//+ "		d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
//+ "		COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company, "
//+ "		d.created_dt , get_empname(d.created_by) as createdBy,get_empname(d.approved_by) as approvedBy,vpad.invoice_no as pda "
//+ "		 from VOYAGE_PROVI_ALLOC d  left join vendor_master vm on vm.acct_head_code = d.supplier "
//+ "			left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
//+ "		 where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) "
//+ "		 and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
//+ "		),res as( "
//+ "			select * from draft union select * from draftapproved union select * from approved "
//+ "		)	select distinct * from res where  puchaseInvoiceNo=? order by created_dt desc";

public static String GET_DISBURSEMENT_INVOICE_SERACH_LIST=""
		+ "with vpadraft as ( "
		+ "(select distinct trim(description) description,max(invoice_no)invoice_no from voyage_provi_alloc_draft group by trim(description)) "
		+ "),draft as	( "
		+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
		+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency, "
		+ "d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName, "
		+ "d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy, "
		+ "get_empname(d.approved_by) as approvedBy,''::text as pda from 	voyage_provi_alloc_draft d "
		+ "left join vendor_master vm on vm.acct_head_code = d.supplier "
		+ " left join mlo_master mlo on mlo.mlo_code=d.supplier "
		+ "where is_approved='D' "
		//+ "--and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = 'M001')  "
		+ ")	,draftapproved as	( "
		+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
		+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
		+ "d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
		+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
		+ "	d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy,get_empname(d.approved_by) as approvedBy, "
		+ " vpad.invoice_no as pda from VOYAGE_PROVI_ALLOC d "
		+ " left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
		+ " left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
		+ "	join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and	d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date "
		+ " left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
		//+ " --where d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = 'M001' )  "
		+ "),approved as	( "
		+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
		+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
		+ "d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
		+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company, "
		+ "d.created_dt , get_empname(d.created_by) as createdBy,get_empname(d.approved_by) as approvedBy,vpad.invoice_no as pda "
		+ " from VOYAGE_PROVI_ALLOC d  left join vendor_master vm on vm.acct_head_code = d.supplier "
		+ "	left join mlo_master mlo on mlo.mlo_code=d.supplier "
		+ " left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
		+ " where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) "
		//+ " --and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = 'M001')  "
		+ "),res as( "
		+ "	select * from draft union select * from draftapproved union select * from approved "
		+ ")	select distinct * from res where  puchaseInvoiceNo=? and company in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?)  order by created_dt desc;";


//public static String GET_DISBURSEMENT_INVOICE_LIST= "with vpadraft as ( "
//+ "		(select distinct trim(description) description,max(invoice_no)invoice_no from voyage_provi_alloc_draft group by trim(description)) "
//+ "		),draft as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency, "
//+ "		d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName, "
//+ "		d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy, d.created_by userId, "
//+ "		get_empname(d.approved_by) as approvedBy,''::text as pda from 	voyage_provi_alloc_draft d "
//+ "			left join vendor_master vm on vm.acct_head_code = d.supplier "
//+ "		 left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "			where is_approved='D' and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
//+ "			)	,draftapproved as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "			to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
//+ "			d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
//+ "			COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
//+ "			d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy, vdh.created_by userId,get_empname(d.approved_by) as approvedBy, "
//+ "		 vpad.invoice_no as pda from VOYAGE_PROVI_ALLOC d "
//+ "		 left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "		 left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
//+ "			join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and	d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date "
//+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
//+ "		 where d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ? ) "
//+ "		),approved as	( "
//+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
//+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
//+ "		d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
//+ "		COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company, "
//+ "		d.created_dt , get_empname(d.created_by) as createdBy, d.created_by userId,get_empname(d.approved_by) as approvedBy,vpad.invoice_no as pda "
//+ "		 from VOYAGE_PROVI_ALLOC d  left join vendor_master vm on vm.acct_head_code = d.supplier "
//+ "			left join mlo_master mlo on mlo.mlo_code=d.supplier "
//+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
//+ "		 where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) "
//+ "		 and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
//+ "		),res as( "
//+ "			select * from draft union select * from draftapproved union select * from approved "
//+ "		)	select distinct * from res where CREATED_DT::date between now()::date - 60 and now()::date  order by created_dt desc";

public static String GET_DISBURSEMENT_INVOICE_LIST= " with vpadraft as ( "
+ "		(select distinct trim(description) description,max(invoice_no)invoice_no from voyage_provi_alloc_draft where CREATED_DT::date between now()::date - 60 and now()::date group by trim(description)) "
+ "		),draft as	( "
+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency, "
+ "		d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName, "
+ "		d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy, d.created_by userId, "
+ "		get_empname(d.approved_by) as approvedBy,''::text as pda from 	voyage_provi_alloc_draft d "
+ "			left join vendor_master vm on vm.acct_head_code = d.supplier "
+ "		 left join mlo_master mlo on mlo.mlo_code=d.supplier "
+ "			where is_approved='D' and CREATED_DT::date between now()::date - 60 and now()::date and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
+ "			)	,draftapproved as	( "
+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
+ "			to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
+ "			d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
+ "			COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
+ "			d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy, vdh.created_by userId,get_empname(d.approved_by) as approvedBy, "
+ "		 vpad.invoice_no as pda from VOYAGE_PROVI_ALLOC d "
+ "		 left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
+ "		 left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
+ "			join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and	d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date "
+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
+ "		 where d.CREATED_DT::date between now()::date - 60 and now()::date and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ? ) "
+ "		),approved as	( "
+ "		 select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
+ "		to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
+ "		d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
+ "		COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company, "
+ "		d.created_dt , get_empname(d.created_by) as createdBy, d.created_by userId,get_empname(d.approved_by) as approvedBy,vpad.invoice_no as pda "
+ "		 from VOYAGE_PROVI_ALLOC d  left join vendor_master vm on vm.acct_head_code = d.supplier "
+ "			left join mlo_master mlo on mlo.mlo_code=d.supplier "
+ "		 left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
+ "		 where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) and CREATED_DT::date between now()::date - 60 and now()::date "
+ "		 and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
+ "		),res as( "
+ "			select * from draft union select * from draftapproved union select * from approved "
+ "		)	select distinct * from res order by created_dt desc ";


    public static String GET_PORT_COST_AMOUNT="SELECT slno, voyage, port, port_sequence portSequence, charge_type as chargeType,round(COALESCE(bc_amount,0) + COALESCE(tax,0),2) bcAmount, COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,case when is_approved is true then 'Approved' else '' end as status FROM public.port_tariff_charge_amount where voyage=? and port_sequence=? and (charge_type!='' and charge_type is not null)  order by slno";
	
	public static String GET_PORT_COST_AMOUNT_EXPORT="SELECT slno, voyage, port, port_sequence portSequence, charge_type chargeType, COALESCE(bc_amount,0) + COALESCE(tax,0) bcAmount, COALESCE(tc_amount,0) tcAmount, "
	+ "       is_approved, pia_no piaNo, COALESCE(exchange_rate,0)  exchangeRate, COALESCE(tax,0) as tax, draft "
	+ "  FROM port_tariff_charge_amount where voyage=? and  port_sequence=?::int order by slno";
	
	public static String GET_VESSEL_CODE="select vessel_id from voyage  where   voyage_id =? limit 1";
	
	public static String GET_APPROVE_RIGHTS= "with count as (select count(*) from view_user_rights   where user_id=? and form_code='F3650'), "
			+ "approve as (select approve from view_user_rights   where user_id=? and form_code='F3650' limit 1) "
			+ "select case when (select count from count)>0 then (case when (select approve from approve)='Y' then true else false end) else false end as status";
	
	
	public static String GET_AGENCY_COST="SELECT slno, voyage, port, port_sequence portSequence, charge_type as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,case when is_approved is true then 'Approved' else '' end as status FROM public.agency_tariff_charge_amount where voyage=? and port_sequence=? order by slno";
	
	public static String GET_AGENCY_MON_FEE="with a as (select COALESCE(SUM(CHARGES),0) as bcAmount  from ( \r\n" + 
			"select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER \r\n" + 
			"where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? \r\n" + 
			"and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ::int=? )aa),\r\n" + 
			"\r\n" + 
			"b as (select COALESCE(totaltues,'0') as bcAmountCorrected,'AGENCY MONITORING FEES' as chargeType \r\n" + 
			"from msa_agency_montoring_fee_voyage_wise(?) where port = ? and portseq::int = ?) \r\n" + 
			"\r\n" + 
			"select bcAmountCorrected, chargeType, bcAmount, case when bcAmount > 0 then 'Approved' else '' end as status from a,b";
	
//	public static String GET_OTHER_COST="SELECT slno, voyage, port, other_expenses_charge_amount.port_sequence::int, charge_type as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, \r\n" + 
//			"COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,\r\n" + 
//			"case when is_approved is true then 'Approved' \r\n" + 
//			"else '' end as status, departure_des_detail.remarks as remarks FROM public.other_expenses_charge_amount left join vessel_departure_hdr on vessel_departure_hdr.voyage_no  = other_expenses_charge_amount.voyage " + 
//			"and vessel_departure_hdr.port_id = other_expenses_charge_amount.port and vessel_departure_hdr.port_sequence::int = other_expenses_charge_amount.port_sequence " + 
//			"left join departure_des_detail on departure_des_detail.departure_id = vessel_departure_hdr.departure_id and departure_des_detail.description = other_expenses_charge_amount.charge_type where voyage=? and other_expenses_charge_amount.port_sequence=? and bc_amount>0 and charge_type not in ('ITT CHARGES','ITT COST(Budgeted)') \r\n" + 
//			"union\r\n" + 
//			"SELECT sl_no as slno, journal_voyage, port, port_sequence::int, Journal_no as chargeType,round(COALESCE(journal_creditusd,0),2) bcAmount, \r\n" + 
//			"COALESCE(journal_creditusd,0) tcAmount,0 as tax,'' draft,'' as piaNo,\r\n" + 
//			"'' as status,journal_narration as remarks FROM public.journalvoucher_dtl where journal_voyage  =? and  port_sequence=?::varchar and journal_account_head = '20050002'  and (Journal_no not like '%MJVPR%' )\r\n" + 
//			"order by slno";
	
	public static String GET_OTHER_COST= "select slno,voyage,port,port_sequence,chargetype,bcamount,tcamount,tax,draft,piano,status,remarks from GET_OTHER_COST(?,?)";
	
	public static String GET_THC_COST="SELECT slno, voyage, port, port_sequence portSequence, charge_type as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,case when is_approved is true then 'Approved' else '' end as status FROM public.thc_expenses_charge_amount where voyage=? and port_sequence=? and bc_amount>0  order by slno";
	
	public static String GET_TSTHC_COST="SELECT voyage, port, port_sequence portSequence, customer as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, 0 as tcAmount,0 as tax,draft,pia_no as piaNo,case when is_approved is true then 'Approved' else '' end as status FROM public.vw_ts_thc_tariff_charge_amount where voyage=? and port_sequence=? order by customer";
	
	public static String GET_TSTHC_COST_CORRECTED="select voyage_id as voyage,port,portseq as portSequence,customer as chargeType,sum(credit) as bcAmount "
			+ "from  jv_ts_port_cost_bk as lcost "
			+ "where   voyage_id=? and portseq=? and null_or_empty(systemnarration) = false  and account_head ='20050017' "
			+ "group by voyage_id,port,portseq ,customer order by voyage_id,port,portseq ,customer";

	
	public static String GET_CORRECTED_AGENCY_COST=
			"select distinct  voyage,port, port_sequence::int,'HUSBANDRY FEE'::text as chargeType,husbandary_fee bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
					+ "				  union "
					+ "				   select distinct  voyage,port, port_sequence::int,'COMMUNICATION'::text as chargeType,communication bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
					+ "			          union "
					+ "			  "
					+ "				   select distinct  voyage,port, port_sequence::int,'CONVEYANCE'::text as chargeType,conyeyance bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
					+ "			           union "
					+ "			  "
					+ "				   select distinct  voyage,port, port_sequence::int,'COURIER'::text as chargeType  ,courier bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
					+ "				  union "
					+ "				   select distinct  voyage,port, port_sequence::int,'OTHER'::text as chargeType,other bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
					+ "				  union "
					+ "				   select distinct  voyage,port, port_sequence::int,'BOX COMISSION'::text as chargeType, "
					+ "				  box_comission as bcAmountCorrected "
					+ "				  from view_agency_tariff_calc where voyage=? and port_sequence::int=?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'SUPERVISION FEE'::text as chargeType, "
					+ "               supervision_fees as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'STAMP DUTY AND POST STAMPS'::text as chargeType, "
					+ "               stamp_duty_post_stamps as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'CORRESPONDENCE'::text as chargeType, "
					+ "               coalesce(correspondence,0) as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'CUSTOMS CLEARANCE'::text as chargeType, "
					+ "               coalesce(customs_clearance,0) as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'CAR HIRE'::text as chargeType, "
					+ "               coalesce(car_hire,0) as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'ADMINISTRATIVE FEE'::text as chargeType, "
					+ "               administrative_fee as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ? "
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'TRANSPORTATION & SUNDRIES'::text as chargeType, "
					+ "               transportation_sundries_fee as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'GST'::text as chargeType, "
					+ "               gst as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'DARDANELLES IN'::text as chargeType, "
					+ "               dardanelles_in as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'DARDANELLES OUT'::text as chargeType, "
					+ "               dardanelles_out as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES IN'::text as chargeType, "
					+ "               communications_dardanelles_in as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES OUT'::text as chargeType, "
					+ "               communications_dardanelles_out as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'INFORMATION SERVICE FEE'::text as chargeType, "
					+ "               information_service_fees as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'BERTHING FACILITATE FEE'::text as chargeType, "
					+ "               berthing_facilitate_fees as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'SLOT KILL IMPORT'::text as chargeType, "
					+ "               slot_kill_imports as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?"
					+ "               union "
					+ "               select distinct  voyage,port, port_sequence::int,'SLOT KILL EXPORT'::text as chargeType, "
					+ "               slot_kill_exports as bcAmountCorrected from view_agency_tariff_calc where voyage = ? and port_sequence::int = ?";
				

	public static final String GET_ALLOCATION_INVOICE="select invoice_no as id,invoice_no as text from voyage_provi_alloc";
	public static String GET_DISBURSEMENT_INVOICE_LIST1="select * from ( "
			+ "select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, "
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,case when vdh.created_dt is not null then get_empname(vdh.created_by) else get_empname(d.created_by) end as createdBy from VOYAGE_PROVI_ALLOC d left join "
			+ "vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+" left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
		//	+" left join voyage_provi_alloc_dtl_draft vdd on vd.voyage = vdd.voyage and vd.port = vd.port  and vd.port_sequence = vdd.port_sequence  "
			+" left join voyage_provi_alloc_draft vdh on"
			//+ " vdd.ia_no = vdh.invoice_no  and"
			+ " d.partyinvoice_no=vdh.partyinvoice_no"
			+ " UNION "
			+ "select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, "
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy from voyage_provi_alloc_draft d left join "
			+ "vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ "where is_approved='D') temp where company in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) order by created_dt desc  ";
	
/*	public static String GET_ALLOCATION_NO= "select ? || COALESCE(lpad(to_char(max(to_number(substr(INVOICE_NO,?)))+1), "
			+ "decode(length(to_char(max(to_number(substr(INVOICE_NO,?)))+1)),1,5,2,5,3,5,4,5,5,5, "
			+ "length(to_char(max(to_number(substr(INVOICE_NO,?)))+1))),'0'),'00001') as PIN_NO "
			+ "from VOYAGE_PROVI_ALLOC where INVOICE_NO like ?";*/
	public static String GET_ALLOCATION_NO="SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN ?||'00001' ELSE ? || lpad(cast(max(cast(SUBSTRING(INVOICE_NO,7) as int)+1) as text),(case when length(SUBSTRING(MAX(INVOICE_NO),8))>5 then length(SUBSTRING(MAX(INVOICE_NO),8))-2 else 5 end),'0') END as PIN_NO from " 
			 +" VOYAGE_PROVI_ALLOC where  INVOICE_NO like ?";
	
	public static String GET_ALLOCATION_SI_NO="SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN ?||'00001' ELSE ? || lpad(cast(max(cast(SUBSTRING(INVOICE_NO,9) as int)+1) as text),(case when length(SUBSTRING(MAX(INVOICE_NO),9))>5 then length(SUBSTRING(MAX(INVOICE_NO),9))-2 else 5 end),'0') END as PIN_NO from " 
			 +" VOYAGE_PROVI_ALLOC where  INVOICE_NO like ?";

	public static String GET_ALLOCATION_NO_DRAFT="SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN ?||'00001' ELSE ? || lpad(cast(max(cast(SUBSTRING(INVOICE_NO,7) as int)+1) as text),(case when length(SUBSTRING(MAX(INVOICE_NO),8))>5 then length(SUBSTRING(MAX(INVOICE_NO),8))-2 else 5 end),'0') END as PIN_NO from " 
			 +" VOYAGE_PROVI_ALLOC_DRAFT where  INVOICE_NO like ?";
	
	public static String GET_ALLOCATION_SI_NO_DRAFT="SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN ?||'00001' ELSE ? || lpad(cast(max(cast(SUBSTRING(INVOICE_NO,9) as int)+1) as text),(case when length(SUBSTRING(MAX(INVOICE_NO),9))>5 then length(SUBSTRING(MAX(INVOICE_NO),9))-2 else 5 end),'0') END as PIN_NO from " 
			 +" VOYAGE_PROVI_ALLOC_DRAFT where  INVOICE_NO like ?";
	
	public static String ALLOCATE_INVOICE ="INSERT INTO VOYAGE_PROVI_ALLOC (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,approved_by,approved_dt )VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?"
			+ ",?,?,?,?,?,now() )";
	
	public static String ALLOCATE_INVOICE_NEW ="INSERT INTO VOYAGE_PROVI_ALLOC (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,approved_by,approved_dt,DISBURSEMENT_CODE )VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?"
			+ ",?,?,?,?,?,now(),? )";
	
	public static String ALLOCATE_INVOICE_DRAFT="INSERT INTO VOYAGE_PROVI_ALLOC_DRAFT (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,IS_APPROVED )VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,? )";
	
	public static String ALLOCATE_INVOICE_DRAFT_NEW="INSERT INTO VOYAGE_PROVI_ALLOC_DRAFT (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,IS_APPROVED,DISBURSEMENT_CODE )VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,? )";
	
	public static String UPDATE_PORT_CHARGE_TYPE1="UPDATE public.port_tariff_charge_amount SET draft=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_TSTHC_CHARGE_TYPE1="UPDATE public.ts_thc_tariff_charge_amount SET draft=?,pia_no=?  WHERE voyage=? and  port_sequence=?::int and customer=? ";
	
	public static String ADD_PORT_CHARGE_TYPE= "INSERT INTO port_tariff_charge_amount(voyage, port, port_sequence, charge_type, bc_amount, tc_amount, is_approved, pia_no, exchange_rate, tax, draft) VALUES (?, ?, ?::int, ?, '0.00', '0.00', ?, ?, ?, '0.00', ?) ";
	
	public static String ADD_TSTHC_CHARGE_TYPE= "INSERT INTO ts_thc_tariff_charge_amount(voyage, port, port_sequence, customer, bc_amount, tc_amount, is_approved, pia_no, exchange_rate, tax, draft) VALUES (?, ?, ?::int, ?, '0.00', '0.00', ?, ?, ?, '0.00', ?) ";

	public static String UPDATE_AGENCY_CHARGE_TYPE1="UPDATE public.agency_tariff_charge_amount SET draft=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_OTHER_CHARGE_TYPE1="UPDATE public.other_expenses_charge_amount SET draft=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_THC_CHARGE_TYPE1="UPDATE public.thc_expenses_charge_amount SET draft=?,pia_no=?  WHERE slno=?";
	
	public static String ALLOCATE_INVOICE_PAR ="INSERT INTO VOYAGE_PROVI_ALLOC (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,isPartial,approved_by,approved_dt,draft_no,df_quot,local_curr_exg_rate, local_amount)VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?,now(),?,?,?,?)";
	
	public static String ALLOCATE_INVOICE_DRAFT_PAR="INSERT INTO VOYAGE_PROVI_ALLOC_DRAFT (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO,IS_APPROVED,isPartial,local_curr_exg_rate, local_amount)VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?,?,?)";
	
	public static String SAVE_PROVIOSNAL_ALLOCATION_HDR ="INSERT INTO PROVIOSNAL_ALLOCATION_HDR (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE "
			+ ",SUB_GROUP_CODE,JOURNAL_NO)VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?)";


	public static String SAVE_VOYAGE_INV_ALLOCATE_DTL="INSERT INTO VOYAGE_PROVI_ALLOC_DTL (IA_NO,ACCT_CODE,CURRENCY,EXCHANGE_RATE,TC_AMOUNT,BC_AMOUNT,VOYAGE,PORT,PORT_SEQUENCE,EST_AMT,SL_NO,COMPANY,STATUS,sub_group_code,narration,remarks,sub_acct_code, corrected_est_amount, local_amount)"
													+" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,coalesce(?,0),?)";
	
	public static String UPDATE_PORT_CHARGE_TYPE="UPDATE public.port_tariff_charge_amount SET is_approved=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_TSTHC_CHARGE_TYPE="UPDATE public.ts_thc_tariff_charge_amount SET is_approved=?,pia_no=? where voyage=? and  port_sequence=?::int and customer=?";
	
	public static String UPDATE_AGENCY_CHARGE_TYPE="UPDATE public.agency_tariff_charge_amount SET is_approved=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_OTHER_CHARGE_TYPE="UPDATE public.other_expenses_charge_amount SET is_approved=?,pia_no=?  WHERE slno=?";
	
	public static String UPDATE_THC_CHARGE_TYPE="UPDATE public.thc_expenses_charge_amount SET is_approved=?,pia_no=?  WHERE slno=?";
	
	public static final String REMOVE_PIA_PORT_EXP1 ="update port_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=? and slno=?";
	
	public static final String REMOVE_PIA_TSTHC_EXP1 ="update ts_thc_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=? and voyage=? and  port_sequence=?::int and customer=? ";
	
	public static final String REMOVE_PIA_AGENCY_EXP1 ="update agency_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=? and slno=?";
	
	public static final String REMOVE_PIA_OTHER_EXP1 ="update other_expenses_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=? and slno=?";
	
	public static final String REMOVE_PIA_THC_EXP1 ="update thc_expenses_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=? and slno=?";




	
	public static String SAVE_VOYAGE_INV_ALLOCATE_DTL_DRAFT="INSERT INTO VOYAGE_PROVI_ALLOC_DTL_DRAFT (IA_NO,ACCT_CODE,CURRENCY,EXCHANGE_RATE,TC_AMOUNT,BC_AMOUNT,VOYAGE,PORT,PORT_SEQUENCE,EST_AMT,SL_NO,COMPANY,STATUS,sub_group_code,narration,remarks,sub_acct_code, corrected_est_amount, local_amount)"
			+" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String SAVE_PROVIOSNAL_ALLOCATION_DTL="INSERT INTO PROVIOSNAL_ALLOCATION_DTL (IA_NO,ACCT_CODE,CURRENCY,EXCHANGE_RATE,TC_AMOUNT,BC_AMOUNT,VOYAGE,PORT,PORT_SEQUENCE,EST_AMT,DISB_AMT,BALANCE_AMT,EXCESS_AMT,LESS_AMT,SL_NO,COMPANY,STATUS)"
			+" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String VIEW_IA_HDR= ""
			+ "select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, "
			+ "			to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,to_char(d.partyinvoice_dt,'dd/mm/yyyy') "
			+ "			partyInvoiceDate,d.currency currency,d.exchange_rate exchangeRate,d.description description,d.supplier supplier, "
			+ "			COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
			+ "			d.company_code company,cm.SHORT_NAME as companyName, d.disbursement_code as disbursementCode, "
			+ "			case when null_or_empty(d.disbursement_code)=false then 'YES' else 'NO' end as disbursementCodeNew, trade_flag as tradeFlag,coalesce(to_char(vad.created_dt,'dd/mm/yyyy'),to_char(d.created_dt,'dd/mm/yyyy')) as createdt,to_char(d.created_dt,'dd/mm/yyyy') as posteddate, d.local_amount as localAmount, d.local_curr_exg_rate as localCurrencyExchangeRate from VOYAGE_PROVI_ALLOC d "
			+ "			left join vendor_master vm on vm.acct_head_code = d.supplier "
			+ "			left join VOYAGE_PROVI_ALLOC_draft vad on vad.invoice_no=d.draft_no "
			+ "			left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ "			left join company_master cm on cm.COMPANY_CODE=d.company_code "
			+ "			where d.invoice_no=?";
	
	public static String VIEW_IA_HDR_DRAFT="select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, "
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,to_char(d.partyinvoice_dt,'dd/mm/yyyy') "
			+ "partyInvoiceDate,d.currency currency,d.exchange_rate exchangeRate,d.description description,d.supplier supplier, "
			+ "d.supplier||'-'||COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
			+ "d.company_code company,d.company_code||'-'||cm.company_name as companyName,d.created_by createdBy,d.disbursement_code as disbursementCode, "
			+ "case when null_or_empty(d.disbursement_code)=false then 'YES' else 'NO' end as disbursementCodeNew,to_char(d.created_dt,'dd/mm/yyyy') as createdt,to_char(d.created_dt,'dd/mm/yyyy') as posteddate, d.local_amount as localAmount, d.local_curr_exg_rate as localCurrencyExchangeRate  from VOYAGE_PROVI_ALLOC_DRAFT d "
			+ "left join vendor_master vm on vm.acct_head_code = d.supplier "
			+ "left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ "left join company_master cm on cm.COMPANY_CODE=d.company_code "
			+ "where invoice_no=?";
	
	public static String VIEW_IA_DTL="select ACCT_CODE as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName,VPD.CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,TC_AMOUNT as tcAmount,BC_AMOUNT as bcAmount,PORT_SEQUENCE||'-'||PORT as portCode,coalesce(EST_AMT,0) as estAmount,vpd.narration as narration, "
			+ "VOYAGE as voyageCode,VPD.COMPANY as companyCode,CM.SHORT_NAME as companyName,vpd.remarks as remarks,coalesce(corrected_est_amount,0) as sysBcAmount, sub_acct_code as subAccountCode, port_sequence as id, local_amount as localAmt from VOYAGE_PROVI_ALLOC_DTL VPD "
			+ "left join company_master CM on CM.COMPANY_CODE=VPD.COMPANY "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=ACCT_CODE "
			+ "WHERE VPD.IA_NO=?";
	
	public static String VIEW_IA_DTL2="select ACCT_CODE as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName,VPD.CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,TC_AMOUNT as tcAmount,BC_AMOUNT as bcAmount,PORT_SEQUENCE||'-'||PORT as portCode ,coalesce(EST_AMT,0) as estAmount, "
			+ "VOYAGE as voyageCode,VPD.COMPANY as companyCode,CM.SHORT_NAME as companyName, sub_acct_code as subAccountCode from VOYAGE_PROVI_ALLOC_DTL VPD "
			+ "left join company_master CM on CM.COMPANY_CODE=VPD.COMPANY "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=ACCT_CODE "
			+ "WHERE VPD.IA_NO=?";

	public static String VIEW_IA_DTL_DRAFT="select VPD.IA_NO invoiceNo,ACCT_CODE as accountHeadCode,ACCT_CODE||'-'||AH.ACCT_HEAD_NAME as accountHeadName,VPD.CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,TC_AMOUNT as tcAmount,BC_AMOUNT as bcAmount,PORT_SEQUENCE||'-'||PORT as portCode,coalesce(EST_AMT,0) as estAmount, "
			+ "VOYAGE as voyageCode,VPD.COMPANY as companyCode,VPD.COMPANY||'-'||cm.company_name as companyName ,status, (EST_AMT-BC_AMOUNT) as balanceAmount,coalesce(corrected_est_amount,0) as sysBcAmount,vpd.remarks as remarks, sub_acct_code as subAccountCode, port_sequence as id, local_amount as localAmt from VOYAGE_PROVI_ALLOC_DTL_DRAFT VPD "
			+ "left join company_master CM on CM.COMPANY_CODE=VPD.COMPANY "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=ACCT_CODE "
			+ "WHERE VPD.IA_NO=?";
	
	public static String GET_ACTUAL_EST_AMT ="select CHARGES as actualEstAmt,IS_APPROVED from ESTIMATES_DTL "
			+ "LEFT JOIN ESTIMATES ON ESTIMATES.ESTIMATE_CODE =ESTIMATES_DTL.ESTIMATECODE "
			+ "WHERE ESTIMATES_DTL.ACCT_HEAD_CODE_CR=? AND  ESTIMATES_DTL.PORT_SEQUENCE = ? AND ESTIMATES.VOYAGE_CODE=? AND CHARGES <> 0 ";
	
	//and PORT_SEQ=? 
	public static String GET_EST_AMT="select COALESCE(SUM(CHARGES),0) as CHARGES  from ( "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
			+ "			 "
			+ "			union "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=?  and   PORT_SEQ=? "
			+ " "
			+ "			union "
			+ " "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=?  and   ( PORT_SEQ is null or PORT_SEQ='') "
			+ "		 "
			+ "			union "
			+ "			 "
			+ "			select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join "
			+ "			voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
			+ "			and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	public static String GET_EST_AMT_TS="select COALESCE(SUM(CHARGES),0) as CHARGES  from ( "
			+ "	select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
			+ "	where (PARTICULARS like '%MJVT%' or PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like 'PIA%' or PARTICULARS like 'PIN%') and  account_head=? "
			+ "	and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
			+ "	union "
			+ "	select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
			+ "	where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like any(array['MJVT%','%JVPR%','MPIA%','MPIN%','PIA%','PIN%'])) and  account_head=? "
			+ "	and VOYAGE_CODE=? AND PORT_CODE=? "
			+ "	union "
			+ "	select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join "
			+ "	voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
			+ "	and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' and (invoice_no is distinct from ?) "
			+ "	union "
			+ "	select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER   where (PARTICULARS like '%MJVT%' or PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like 'PIA%' or PARTICULARS like 'PIN%') and  account_head='20050017' "
			+ "	and (VOYAGE_CODE,  PORT_CODE,  PORT_SEQ) in (  select v.voyage_id,from_port_id,port_sequence::text from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "	where v.voyage_id in "
			+ "	(select case when (select min(port_sequence::int) as no from voyage_port  where voyage_id =? and  from_port_id= ? )=?::int then "
			+ "	(select pre_voyage from voyage where voyage_id=?)  else 'NONE'::text end "
			+ "	) and from_port_id= ? and is_next_voyage='Y') ) aa";
	
	public static String GET_EST_AMT1="select COALESCE(SUM(CHARGES),0) as CHARGES  from ("
			+" select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
			+" where (PARTICULARS like '%MJV%' or PARTICULARS  like '%MJVPR%'  or PARTICULARS  like '%MPIA%' or PARTICULARS like '%JV%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  sub_group_code=? " 
			+" and VOYAGE_CODE=?  and (PORT_CODE is null or PORT_CODE='')"
			+" union "
			+" select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join   "
			+" voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=?   "
			+" and dtl.voyage=? and (PORT is null or PORT='') and hdr.is_approved='D'   and (invoice_no is distinct from ?)  "
			 +" ) aa" ; 
	
	public static String GET_EST_AMT_PORT="select COALESCE(SUM(balance),0) as balance  from ( "
			+ "select coalesce(sum(debit),0.0) as balance from GENERAL_LEDGER where  ( PARTICULARS  like '%PIA%') and account_head='20050005' and VOYAGE_CODE=?  and port_seq::int = ? "
			+ "union "
			+ "select COALESCE(SUM(dtl.bc_amount),0) as balance  from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code='20050005' "
			+ "and dtl.voyage=? and  dtl.port_sequence::int=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	public static String GET_EST_AMT_TSTHC="select COALESCE(SUM(balance),0) as balance  from ( "
			+ "select coalesce(sum(debit),0.0) as balance from GENERAL_LEDGER where  ( PARTICULARS  like '%PIA%') and account_head='20050017' and VOYAGE_CODE=?  and port_seq::int = ? "
			+ "union "
			+ "select COALESCE(SUM(dtl.bc_amount),0) as balance  from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code='20050017' "
			+ "and dtl.voyage=? and  dtl.port_sequence::int=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	public static String GET_EST_AMT_AGENCY="select COALESCE(SUM(balance),0) as balance  from ( "
			+ "select coalesce(sum(debit),0.0) as balance from GENERAL_LEDGER where  ( PARTICULARS  like '%PIA%') and account_head='20050001' and VOYAGE_CODE=?  and port_seq::int = ? "
			+ "union "
			+ "select COALESCE(SUM(dtl.bc_amount),0) as balance  from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code='20050001' "
			+ "and dtl.voyage=? and  dtl.port_sequence::int=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	public static String GET_EST_AMT_OTHER="select COALESCE(SUM(balance),0) as balance  from ( "
			+ "select coalesce(sum(debit),0.0) as balance from GENERAL_LEDGER where  ( PARTICULARS  like '%PIA%') and account_head='20050002' and VOYAGE_CODE=?  and port_seq::int = ? "
			+ "union "
			+ "select COALESCE(SUM(dtl.bc_amount),0) as balance  from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code='20050002' "
			+ "and dtl.voyage=? and  dtl.port_sequence::int=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	
	public static String GET_EST_AMT_THC="select COALESCE(SUM(balance),0) as balance  from ( "
			+ "select coalesce(sum(debit),0.0) as balance from GENERAL_LEDGER where  ( PARTICULARS  like '%PIA%') and account_head='20050004' and VOYAGE_CODE=?  and port_seq::int = ? "
			+ "union "
			+ "select COALESCE(SUM(dtl.bc_amount),0) as balance  from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code='20050004' "
			+ "and dtl.voyage=? and  dtl.port_sequence::int=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";


	
	public static String GET_EST_AMT1_TS="select COALESCE(SUM(CHARGES),0) as CHARGES  from ("
			+" select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
			+" where (PARTICULARS like '%MJV%' or PARTICULARS  like '%MJVPR%'  or PARTICULARS  like '%MPIA%' or PARTICULARS like '%JV%' or PARTICULARS like 'PIA%' or PARTICULARS like 'PIN%') and  account_head=? " 
			+" and VOYAGE_CODE=?  and (PORT_CODE is null or PORT_CODE='')"
			+" union "
			+" select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join   "
			+" voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=?   "
			+" and dtl.voyage=? and (PORT is null or PORT='') and hdr.is_approved='D'   and (invoice_no is distinct from ?)  "
			 +" ) aa" ; 
	
	public static  String GET_ACTUAL_DIS_AMT_ACCT_HEAD="select distinct DD.ACCOUNT_HEAD_CODE from DISBURSEMENT_ACCOUNTING_DTL DD "    
		     +" JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "                  
		     +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND DH.PORT_SEQUENCE||'-'||PORT_ID=? " 
		     +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? " ;
	
	public static String GET_PIA_NO="select distinct hdr.invoice_no as id, hdr.invoice_no as text from voyage_provi_alloc hdr join voyage_provi_alloc_dtl dtl on hdr.invoice_no=ia_no "
			+" where (hdr.description like 'DPA%' or hdr.description like 'DA Approval%') and hdr.supplier=? and dtl.voyage=? " 
			+" and dtl.port_sequence||'-'||dtl.port=? "
			+" and acct_code in (select distinct DD.ACCOUNT_HEAD_CODE from DISBURSEMENT_ACCOUNTING_DTL DD "     
			+" JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "                   
			+" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND DH.PORT_SEQUENCE||'-'||PORT_ID=? "
			+" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?) ";
	
	public static String GET_PDA_NO="select distinct hdr.invoice_no as id, hdr.invoice_no as text from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=ia_no "
			+" where (hdr.description like 'DPA%' or hdr.description like 'DA Approval%') and hdr.supplier=? and dtl.voyage=? "
			+" and dtl.port_sequence||'-'||dtl.port=? "
			+" and acct_code in (select distinct DD.ACCOUNT_HEAD_CODE from DISBURSEMENT_ACCOUNTING_DTL DD "
			+" JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "
			+" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND DH.PORT_SEQUENCE||'-'||PORT_ID=? "
			+" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?) and hdr.is_approved = 'D' ";
	
	public static String GET_EST_AMT_ACCTHEAD_ALL="select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
	+" where (PARTICULARS like '%MJV%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%') " 
	+" and VOYAGE_CODE=? AND PORT_SEQ||'-'||PORT_CODE=? and ACCOUNT_HEAD IN("+GET_ACTUAL_DIS_AMT_ACCT_HEAD+") ";
	
	public static String GET_EST_AMT_ACCTHEAD_DTL="select DISTINCT ACCOUNT_HEAD as accountHeadCode,voyage_code as voyageNo,port_code as portCode,port_seq as portSequence from GENERAL_LEDGER "
			+" where (PARTICULARS like '%MJV%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%')  "
			+" and VOYAGE_CODE=? and ACCOUNT_HEAD IN(?) "
			+" and narration not like '%- ST%' and narration not like '%- SBC%' and narration not like '%- KKC%' and port_seq is not null ";

	public static String APPROVE_ESTIMATE_DTL ="UPDATE ESTIMATES_DTL SET IS_APPROVED='Y' WHERE PORT=? AND PORT_SEQUENCE=? and ACCT_HEAD_CODE_CR=? AND VOYAGE_CODE=?";

	
	public static String GET_ACTUAL_DIS_AMT ="select DD.ACCOUNT_HEAD_CODE as accountHeadCode,ah.acct_head_name as acctHeadName,COALESCE(sum(DD.AMOUNT_LOCAL),0) as TCAmount,COALESCE(sum(DD.AMOUNT_USD),0) as bcAmount ," 
			    +" DH.COMPANY_CODE as companyCode,array_to_string(array_agg(distinct ex.EXP_TYPE_NAME), ',')  as expenseType from DISBURSEMENT_ACCOUNTING_DTL DD "   
			    +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE " 
                +" join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "
			    +" left join account_head_master ah on ah.acct_head_code=DD.ACCOUNT_HEAD_CODE "
			    +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			    +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA')  group by DD.ACCOUNT_HEAD_CODE,ah.acct_head_name,DH.COMPANY_CODE";
	
	
	/*public static String GET_ACTUAL_DIS_AMT_EXPENC ="select DD.ACCOUNT_HEAD_CODE as accountHeadCode,COALESCE(gst_actual,0),COALESCE(gst_local_actual,0),ah.acct_head_name as acctHeadName,COALESCE(sum(DD.actual_tc_amount),0) as TCAmount,COALESCE(sum(DD.actual_bc_amount),0) as bcAmount ," 
		    +" DH.COMPANY_CODE as companyCode,array_to_string(array_agg(distinct ex.EXP_TYPE_NAME), ',')  as expenseType,array_to_string(array_agg(DD.DESCRIPTION), ',')  as EXPENSEDESC from DISBURSEMENT_ACCOUNTING_DTL DD "   
		    +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE " 
            +" join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "
		    +" left join account_head_master ah on ah.acct_head_code=DD.ACCOUNT_HEAD_CODE "
		    +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
		    +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA')  group by DD.ACCOUNT_HEAD_CODE,ah.acct_head_name,DH.COMPANY_CODE,gst_actual,gst_local_actual";
	*/
	
	/*public static String GET_ACTUAL_DIS_AMT_EXPENC = "select accountHeadCode, sum(gst_actual) as gst_actual,sum(gst_local_actual) as gst_local_actual,acctHeadName,sum(TcAmount) as TcAmount,  sum(bcAmount) as bcAmount,  companyCode,"
			+ "array_to_string(array_agg(distinct expenseType), ',')  as expenseType, array_to_string(array_agg(EXPENSEDESC), ',')  as EXPENSEDESC from (select DD.ACCOUNT_HEAD_CODE as accountHeadCode,COALESCE(gst_actual,0) gst_actual,COALESCE(gst_local_actual,0) gst_local_actual,ah.acct_head_name as acctHeadName, "
			+ "case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.actual_tc_amount),0) * 0.18,0) + COALESCE(sum(DD.actual_tc_amount),0) else COALESCE(sum(DD.actual_tc_amount),0) end as TcAmount, "
			+ "case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.actual_bc_amount),0) * 0.18,0) + COALESCE(sum(DD.actual_bc_amount),0) else COALESCE(sum(DD.actual_bc_amount),0) end as bcAmount , "
			+ "case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.exp_bc_amount),0) * 0.18,0) + COALESCE(sum(DD.exp_bc_amount),0) else COALESCE(sum(DD.exp_bc_amount),0) end as sysbcAmount , "
			+ "DH.COMPANY_CODE as companyCode,array_to_string(array_agg(distinct ex.EXP_TYPE_NAME), ',')  as expenseType,array_to_string(array_agg(DD.DESCRIPTION), ',')  as EXPENSEDESC from DISBURSEMENT_ACCOUNTING_DTL DD "
			+ "LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "
			+ "join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "
			+ "left join account_head_master ah on ah.acct_head_code=DD.ACCOUNT_HEAD_CODE "
			+ "WHERE SUPPLIER_CODE=? AND VOYAGE_ID=?  AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			+ "and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA') "
			+ "group by DD.ACCOUNT_HEAD_CODE,ah.acct_head_name,DH.COMPANY_CODE,gst_actual,gst_local_actual,DD.istax  ) A "
			+" group by accountHeadCode,acctHeadName,companyCode";*/
	
	
	public static String GET_ACTUAL_DIS_AMT_EXPENC =  "with approvalDA as(select accountHeadCode, sum(gst_actual) as gst_actual,sum(gst_local_actual) as gst_local_actual,acctHeadName,sum(TcAmount) as TcAmount,  sum(bcAmount) as bcAmount,sum(sysbcAmount) as sysbcAmount,  companyCode, "
			+ "	 expenseType, array_to_string(array_agg(distinct EXPENSEDESC), ',')  as EXPENSEDESC from "
			+ "	(select DD.ACCOUNT_HEAD_CODE as accountHeadCode,COALESCE(gst_actual,0) gst_actual,COALESCE(gst_local_actual,0) gst_local_actual,ah.acct_head_name as acctHeadName, "
			+ "	case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.actual_tc_amount),0) * 0.18,0) + COALESCE(sum(DD.actual_tc_amount),0) else COALESCE(sum(DD.actual_tc_amount),0) end as TcAmount, "
			+ "	case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.actual_bc_amount),0) * 0.18,0) + COALESCE(sum(DD.actual_bc_amount),0) else COALESCE(sum(DD.actual_bc_amount),0) end as bcAmount , "
			+ "	case when DD.istax ='Y' then COALESCE(COALESCE(sum(DD.exp_bc_amount),0) * 0.18,0) + COALESCE(sum(DD.exp_bc_amount),0) else COALESCE(sum(DD.exp_bc_amount),0) end as sysbcAmount , "
			+ "	DH.COMPANY_CODE as companyCode,ex.EXP_TYPE_NAME as expenseType,array_to_string(array_agg(distinct DD.DESCRIPTION ), ',') as EXPENSEDESC from DISBURSEMENT_ACCOUNTING_DTL DD "
			+ "	LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "
			+ "	join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "
			+ "	left join account_head_master ah on ah.acct_head_code=DD.ACCOUNT_HEAD_CODE "
			+ "	WHERE SUPPLIER_CODE=? AND VOYAGE_ID=?  AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			+ "	and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA') "
			+ "	group by DD.ACCOUNT_HEAD_CODE,ah.acct_head_name,DH.COMPANY_CODE,gst_actual,gst_local_actual,DD.istax,ex.EXP_TYPE_NAME "
			+ "	) A "
			+ "	group by accountHeadCode,acctHeadName,companyCode,expenseType) "
			+ "        select * from approvalDA where accountHeadCode!='20050002' "
			+ "	union "
			+ "	select accountHeadCode, sum(gst_actual) as gst_actual,sum(gst_local_actual) as gst_local_actual,acctHeadName,sum(TcAmount) as TcAmount,  sum(bcAmount) as bcAmount,sum(sysbcAmount) as sysbcAmount,  companyCode, "
			+ "	array_to_string(array_agg(distinct expenseType), ',')  as expenseType, array_to_string(array_agg(distinct EXPENSEDESC), ',')  as EXPENSEDESC from approvalDA where accountHeadCode='20050002' "
			+ "        group by accountHeadCode,acctHeadName,companyCode";
	
	public static String UPDATE_DIS_DTL_STATUS="update DISBURSEMENT_ACCOUNTING_DTL DD set status=? "
			     +" from DISBURSEMENT_ACCOUNTING_HDR DH where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "                 
			     +" and SUPPLIER_CODE=? and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			     +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA') ";
	
	public static String UPDATE_DIS_DTL_STATUS_PENDING="update DISBURSEMENT_ACCOUNTING_DTL DD set status=? "
		     +" from DISBURSEMENT_ACCOUNTING_HDR DH where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "                 
		     +" and SUPPLIER_CODE=? and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
		     +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?  ";
	
	public static String GET_DIS_EXCHAGE_RATE="select exchange_rate from disbursement_accounting_hdr  where supplier_code=? and voyage_id=? and port_id=? " 
				+" and port_sequence=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? limit 1";
	
/*	public static String GET_UNALLOCCATED_LIST=" WITH X as(select DD.ACCOUNT_HEAD_CODE as accountHeadCode,nvl(sum(DD.AMOUNT_LOCAL),0) as TCAmount,nvl(sum(DD.AMOUNT_USD),0) as bcAmount ," 
			  +" DH.COMPANY_CODE as companyCode,listagg(ex.EXP_TYPE_NAME,',') within group( order by ex.EXP_TYPE_NAME ) as expenseType from DISBURSEMENT_ACCOUNTING_DTL DD " 
			  +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE  join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code " 
			  +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? " 
			  +" and to_char(DH.DISBURSEMENT_DATE, 'MON-yyyy')=? AND DD.STATUS is null " 
			  +" group by DD.ACCOUNT_HEAD_CODE,DH.COMPANY_CODE  "
			  +" ),Y as 	(select  ACCOUNT_HEAD as accountHeadCode,nvl(sum(credit)-sum(debit),0) as TCAmount,nvl(sum(credit)-sum(debit),0) as BCAmount,COMPANY_CODE from general_ledger "
			  +" where  VOYAGE_CODE=? and PORT_CODE=? and PORT_SEQ=?  and particulars like 'JV%'  group by ACCOUNT_HEAD,COMPANY_CODE " 
			  +"),W as("
			  +" select sum(DIS_TC_AMT) as DIS_TC_AMT,sum(DIS_BC_AMT) as DIS_BC_AMT,ACCOUNT_HEAD_CODE from dis_provisional_alloc "
	          +" where VOYAGE_CODE=? and PORT_CODE=? and PORT_SEQ=? and AGENT_CODE=?  and COMPANY_CODE=? GROUP BY ACCOUNT_HEAD_CODE "
	          +" ) "
			  + ", Z as (Select X.companyCode,X.accountHeadCode,(X.TCAmount-nvl(W.DIS_TC_AMT,0)) as disTcAmount,(X.bcAmount-nvl(W.DIS_BC_AMT,0)) as disBcAmount, " 
			  +" Y.TCAmount as estTcAmount,Y.BCAmount as estBcAmount,X.expenseType  from  X join Y on X.accountHeadCode =Y.accountHeadCode and x.companyCode=y.COMPANY_CODE "
			  +" left join W  on  W.ACCOUNT_HEAD_CODE=Y.accountHeadCode " 
			  +" WHERE Y.accountHeadCode like ? and y.COMPANY_CODE=? ) "
			  +" SELECT companyCode,accountHeadCode as acctHeadCode, AH.ACCT_HEAD_NAME as acctHeadName, " 
			  +" DISTCAMOUNT, DISBCAMOUNT, ESTTCAMOUNT, ESTBCAMOUNT,expenseType as expenseName  FROM Z LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=Z.accountHeadCode "
			  + " union "
			  + " select DH.COMPANY_CODE as companyCode, DD.ACCOUNT_HEAD_CODE as acctHeadCode,null as acctHeadName,nvl(sum(DD.AMOUNT_LOCAL),0) as DISTCAMOUNT,nvl(sum(DD.AMOUNT_USD),0) as DISBCAMOUNT ," 
			  +" 0 ESTTCAMOUNT,0 ESTBCAMOUNT,listagg(ex.EXP_TYPE_NAME,',') within group( order by ex.EXP_TYPE_NAME ) as expenseType from DISBURSEMENT_ACCOUNTING_DTL DD " 
			  +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE " 
			  +" join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "
			  +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? " 
	        +" and to_char(DH.DISBURSEMENT_DATE, 'MON-yyyy')=? and DH.company_code=? and DD.TYPE_OF_EXPENSES=? AND DD.STATUS is null " 
	        +" group by DD.ACCOUNT_HEAD_CODE,DH.COMPANY_CODE ";
	*/
	
	public static String GET_UNALLOCCATED_LIST=" WITH X as( "
			   +" select DD.ACCOUNT_HEAD_CODE as accountHeadCode,COALESCE(sum(DD.AMOUNT_LOCAL),0) as TCAmount,COALESCE(sum(DD.AMOUNT_USD),0) as bcAmount ," 
			   +" DH.COMPANY_CODE as companyCode,string_agg((ex.EXP_TYPE_NAME), ',' ORDER BY (ex.EXP_TYPE_NAME)) as expenseType from DISBURSEMENT_ACCOUNTING_DTL DD "  
			   +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE  join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code "  
			   +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? " 
			   +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND DD.STATUS is null "  
			   +" group by DD.ACCOUNT_HEAD_CODE,DH.COMPANY_CODE "  
			   +" ),Y as 	(select  ACCOUNT_HEAD as accountHeadCode,COALESCE(sum(credit)-sum(debit),0) as TCAmount,COALESCE(sum(credit)-sum(debit),0) as BCAmount,COMPANY_CODE from general_ledger " 
			   +" where  VOYAGE_CODE=? and PORT_CODE=? and PORT_SEQ::int=? and particulars like 'JV%'  group by ACCOUNT_HEAD,COMPANY_CODE "  
			   +" ),W as( "
			   +" select sum(DIS_TC_AMT) as DIS_TC_AMT,sum(DIS_BC_AMT) as DIS_BC_AMT,ACCOUNT_HEAD_CODE from dis_provisional_alloc " 
	           +" where VOYAGE_CODE=? and PORT_CODE=? and PORT_SEQ::int=? and AGENT_CODE=?  and COMPANY_CODE=? GROUP BY ACCOUNT_HEAD_CODE " 
	           +"), Z as (Select X.companyCode,X.accountHeadCode,(X.TCAmount-COALESCE(W.DIS_TC_AMT,0)) as disTcAmount,(X.bcAmount-COALESCE(W.DIS_BC_AMT,0)) as disBcAmount, "  
			   +" Y.TCAmount as estTcAmount,Y.BCAmount as estBcAmount,X.expenseType  from  X join Y on X.accountHeadCode =Y.accountHeadCode and x.companyCode=y.COMPANY_CODE " 
			   +" left join W  on  W.ACCOUNT_HEAD_CODE=Y.accountHeadCode "  
			   +" WHERE Y.accountHeadCode like ? and y.COMPANY_CODE=? ) " 
			   +" SELECT companyCode,accountHeadCode as acctHeadCode, AH.ACCT_HEAD_NAME as acctHeadName, "  
			   +" DISTCAMOUNT, DISBCAMOUNT, ESTTCAMOUNT, ESTBCAMOUNT,expenseType as expenseName  FROM Z LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=Z.accountHeadCode " 
			   +" union " 
			   +" select DH.COMPANY_CODE as companyCode, DD.ACCOUNT_HEAD_CODE as acctHeadCode,null as acctHeadName,COALESCE(sum(DD.AMOUNT_LOCAL),0) as DISTCAMOUNT,COALESCE(sum(DD.AMOUNT_USD),0) as DISBCAMOUNT , " 
			   +" 0 ESTTCAMOUNT,0 ESTBCAMOUNT,string_agg((ex.EXP_TYPE_NAME), ',' ORDER BY (ex.EXP_TYPE_NAME)) as expenseType from DISBURSEMENT_ACCOUNTING_DTL DD "  
			   +" LEFT JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "  
			   +" join DISBURSEMENT_ACCT_EXP_TYPE ex on DD.TYPE_OF_EXPENSES=ex.exp_code " 
			   +" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			   +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? and DH.company_code=? and DD.TYPE_OF_EXPENSES=? AND DD.STATUS is null "  
	           +" group by DD.ACCOUNT_HEAD_CODE,DH.COMPANY_CODE ";
	
	
	public static String GET_ALLOCATED_DISBURSE_AMT="select COALESCE(dtl.DISB_AMT,0) as DISB_AMT,COALESCE(dtl.BC_AMOUNT,0) as BC_AMOUNT,COALESCE(dtl.BALANCE_AMT,0) as BALANCE_AMT from PROVIOSNAL_ALLOCATION_DTL dtl "
        +" join PROVIOSNAL_ALLOCATION_Hdr hdr on hdr.INVOICE_NO=dtl.IA_NO   where dtl.VOYAGE=? and dtl.PORT=? and dtl.PORT_SEQUENCE=? "
        +" and hdr.SUPPLIER=?  and  dtl.ACCT_CODE= ? and dtl.COMPANY=?  ";
	
	public static String GET_ALLOCATED_DISBURSE_TOTAL_AMT="select COALESCE(sum(dtl.BC_AMOUNT),0) as BC_AMOUNT,COALESCE(sum(dtl.EXCESS_AMT),0) as EXCESS_AMT,COALESCE(sum(dtl.LESS_AMT),0) as LESS_AMT from PROVIOSNAL_ALLOCATION_DTL  dtl "
	        +" join PROVIOSNAL_ALLOCATION_Hdr hdr on hdr.INVOICE_NO=dtl.IA_NO   where dtl.VOYAGE=? and dtl.PORT=? and dtl.PORT_SEQUENCE=? "
	        +" and hdr.SUPPLIER=?  and  dtl.ACCT_CODE= ? and dtl.COMPANY=? ";
	
	public static String SAVE_PROVIOSNAL_ALLOCATION="INSERT INTO PROVIOSNAL_ALLOCATION(EXPENSE_CODE,EST_TC_AMT,EST_BC_AMT,DIS_TC_AMT,DIS_BC_AMT,REMARKS,PORT_CODE,"
			+ " VOYAGE_CODE,PORT_SEQ,AGENT_CODE,COMPANY_CODE,JV_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String SAVE_DIS_PROVIOSNAL_ALLOCATION="INSERT INTO dis_provisional_alloc(account_head_code,EXPENSE_CODE,EST_TC_AMT,EST_BC_AMT,DIS_TC_AMT,DIS_BC_AMT,REMARKS,PORT_CODE,"
			+ " VOYAGE_CODE,PORT_SEQ,AGENT_CODE,COMPANY_CODE,JV_NO,BALANCE_BC_AMT,CURRENCY,EX_RATE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String APPROVE_DISBURSEMENT_DTL="UPDATE DISBURSEMENT_ACCOUNTING_DTL SET STATUS='Y' WHERE PORT=? AND PORT_SEQUENCE=? and ACCOUNT_HEAD_CODE=? AND VOYAGE=?";

	public static String GET_SAVED_ALLOCATED_LIST="select PA.EST_BC_AMT as estBcAmount, PA.DIS_BC_AMT as disBcAmount, PA.REMARKS as remarks, PA.JV_NO as jvNo, "
			+ "PA.PORT_CODE as portCode,PA.VOYAGE_CODE as voyageCode,PA.AGENT_CODE as agentCode, PA.COMPANY_CODE as companyCode, "
			+ "CM.SHORT_NAME as companyName,VM.VENDOR_NAME as agentName from PROVIOSNAL_ALLOCATION PA "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE = PA.COMPANY_CODE "
			+ "LEFT JOIN VENDOR_MASTER  VM ON VM.ACCT_HEAD_CODE =PA.AGENT_CODE";
	
	public static String GET_MONTHLY_DISBURSEMENT_LIST="select SUPPLIER_CODE as supplier,v.vendor_name as supplierName,month_of_year as monthOfYear,sum(AMOUNT_LOCAL) tcAmount,sum(AMOUNT_USD) bcAmount from ("
			+"select SUPPLIER_CODE,to_char(to_date(month::text,'mm'),'MON')||'-'|| year as month_of_year,DISBURSEMENT_DATE,case when AMOUNT_LOCAL = 'NaN' then 0 else AMOUNT_LOCAL end as AMOUNT_LOCAL,case when AMOUNT_USD = 'NaN' then 0 else AMOUNT_USD end as AMOUNT_USD from DISBURSEMENT_ACCOUNTING_HDR hdr " 
			 +" join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code=hdr.company_code "
			 +" where ur.form_code = 'F0378' and ur.user_id = ? and SUPPLIER_CODE=?  order by DISBURSEMENT_DATE desc) dhdr "
			+" join VENDOR_MASTER v on v.ACCT_HEAD_CODE=dhdr.SUPPLIER_CODE "
			+" group by SUPPLIER_CODE,v.vendor_name,month_of_year order by month_of_year desc ";
	
	public static String GET_AGENT_DISBURSEMENT_LIST="select SUPPLIER_CODE as supplier,v.vendor_name as supplierName,sum(AMOUNT_LOCAL) tcAmount,sum(AMOUNT_USD) bcAmount from ("
			+"select SUPPLIER_CODE,case when AMOUNT_LOCAL = 'NaN' then 0 else AMOUNT_LOCAL end as AMOUNT_LOCAL,case when AMOUNT_USD = 'NaN' then 0 else AMOUNT_USD end as AMOUNT_USD from DISBURSEMENT_ACCOUNTING_HDR dhdr "
			 +" join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code=dhdr.company_code "
			 +" where ur.form_code = 'F0378' and ur.user_id = ? order by DISBURSEMENT_DATE desc) dhdr "
			+" join VENDOR_MASTER v on v.ACCT_HEAD_CODE=dhdr.SUPPLIER_CODE "
			+" group by SUPPLIER_CODE,v.vendor_name order by  v.vendor_name asc ";
	
	public static String GET_MONTHLY_DISB_VOYAGE_WISE_LIST="select SUPPLIER_CODE as supplierCode,v.vendor_name as supplierName,month_of_year as monthOfYear,dhdr.VESSEL_CODE as vesselCode,ves.VESSEL_NAME as vesselName,"
			+"VOYAGE_ID as voyageNo,port as portCode,to_char(VESSEL_DEPARTURE_DATE,'dd/mm/yyyy') as sailedDate,"
			+"sum(AMOUNT_LOCAL) amountLocal,sum(AMOUNT_USD) amountUsd from ("
			+" select SUPPLIER_CODE,to_char(to_date(month::text,'mm'),'MON')||'-'|| year as month_of_year,VESSEL_CODE,VOYAGE_ID,PORT_SEQUENCE||'-'||PORT_ID as port,VESSEL_DEPARTURE_DATE,case when AMOUNT_LOCAL = 'NaN' then 0 else AMOUNT_LOCAL end as AMOUNT_LOCAL,"
			+ "case when AMOUNT_USD = 'NaN' then 0 else AMOUNT_USD end as AMOUNT_USD from DISBURSEMENT_ACCOUNTING_HDR hdr join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code=hdr.company_code "
			+" where ur.form_code = 'F0378' and ur.user_id = ?) dhdr "
			+" join VESSEL_MASTER ves on dhdr.VESSEL_CODE=ves.VESSEL_CODE join VENDOR_MASTER v on v.ACCT_HEAD_CODE=dhdr.SUPPLIER_CODE " 
			+" where SUPPLIER_CODE=? and month_of_year=? group by SUPPLIER_CODE,v.vendor_name,month_of_year,dhdr.VESSEL_CODE,VESSEL_NAME,VOYAGE_ID,port,VESSEL_DEPARTURE_DATE " 
			+" order by VOYAGE_ID desc";

	public static String GET_INVOICE_HDR_VIEW= ""
			+ "select pinhdr.invoice_no puchaseInvoiceNo,to_char(pinhdr.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ "			pinhdr.purchase_no purchaseOrderNo,to_char(pinhdr.due_dt,'dd/mm/yyyy') dueDate,pinhdr.partyinvoice_no partyInvoiceNo, "
			+ "			to_char(pinhdr.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,pinhdr.currency currency, "
			+ "			pinhdr.exchange_rate as exchangeRate,pinhdr.description description,pinhdr.supplier supplierCode, supp.Vendor_Name as supplierName, "
			+ "			pinhdr.BC_AMOUNT as totalBCamount,pinhdr.TC_AMOUNT as totalTCamount, Pinhdr.company_code companyCode,comp.company_name companyName, "
			+ "			Comp.Address companyAddress, Comp.Location as companyLocation, "
			+ "			Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,get_empname(pinhdr.created_by) as createdBy,get_empname(pinhdr.approved_by) as approvedBy,coalesce(to_char(vad.created_dt,'dd/mm/yyyy'),to_char(pinhdr.created_dt,'dd/mm/yyyy')) as createdt,to_char(pinhdr.created_dt,'dd/mm/yyyy') as posteddate "
			+ "			from voyage_provi_alloc pinhdr "
			+ "			LEFT JOIN VOYAGE_PROVI_ALLOC_draft vad on vad.invoice_no = pinhdr.draft_no "
			+ "			LEFT JOIN VENDOR_MASTER supp on Supp.ACCT_HEAD_CODE = Pinhdr.Supplier "
			+ "			LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Pinhdr.COMPANY_CODE  where pinhdr.invoice_no=?";

	public static String GET_INVOICE_DTL_VIEW = "select acct_code as accountHeadCode,ah.acct_head_name as accountHeadName,case when COMPANY='C0003' then description  else narration end as shortDetail,vad.CURRENCY as currency, " 
	+ " vad.EXCHANGE_RATE as exchangeRate,vad.BC_AMOUNT as bcAmount ,vad.TC_AMOUNT as tcAmount,  "
	+ " vad.VOYAGE as voyageCode ,vad.SUB_GROUP_CODE as subGrpCode ,SL_NO as siNo ,  "
	+ " COMPANY as companyCode,CM.short_name as companyShortName,PORT_SEQUENCE as portSequence,vad.remarks as remarks, sub_acct_code as subAccountCode " 
	+ " from voyage_provi_alloc_dtl vad   "
	+ " LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=COMPANY " 
	+ " LEFT JOIN account_head_master ah on ah.acct_head_code=vad.acct_code " 
	+ " left join voyage_provi_alloc vpa on vpa.invoice_no = vad.ia_no "
	+ " where ia_no= ? order by SL_NO";
	
	public static String GET_INVOICE_HDR_DRAFT_VIEW= "select pinhdr.invoice_no puchaseInvoiceNo,to_char(invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ "purchase_no purchaseOrderNo,to_char(due_dt,'dd/mm/yyyy') dueDate,partyinvoice_no partyInvoiceNo, "
			+ "to_char(partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,pinhdr.currency currency, "
			+ "pinhdr.exchange_rate as exchangeRate,pinhdr.description description,pinhdr.supplier supplierCode, supp.Vendor_Name as supplierName, "
			+ "pinhdr.BC_AMOUNT as totalBCamount,pinhdr.TC_AMOUNT as totalTCamount, Pinhdr.company_code companyCode,comp.company_name companyName, "
			+ "Comp.Address companyAddress, Comp.Location as companyLocation, "
			+ "Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,get_empname(pinhdr.created_by) as createdBy,get_empname(pinhdr.approved_by) as approvedBy,to_char(pinhdr.created_dt,'dd/mm/yyyy') as createdt,to_char(pinhdr.created_dt,'dd/mm/yyyy') as posteddate "
			+ "from voyage_provi_alloc_draft pinhdr "
			+ "LEFT JOIN VENDOR_MASTER supp on Supp.ACCT_HEAD_CODE = Pinhdr.Supplier "
			+ "LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Pinhdr.COMPANY_CODE  where invoice_no=?";
	
	public static String GET_INVOICE_DTL_DRAFT_VIEW = "select acct_code as accountHeadCode,ah.acct_head_name as accountHeadName,case when COMPANY='C0003' then description  else narration end as shortDetail,vad.CURRENCY as currency, " 
			+ " vad.EXCHANGE_RATE as exchangeRate,vad.BC_AMOUNT as bcAmount ,vad.TC_AMOUNT as tcAmount,  "
			+ " vad.VOYAGE as voyageCode ,vad.SUB_GROUP_CODE as subGrpCode ,SL_NO as siNo ,  "
			+ " COMPANY as companyCode,CM.short_name as companyShortName,PORT_SEQUENCE as portSequence,vad.remarks as remarks, sub_acct_code as subAccountCode " 
			+ " from voyage_provi_alloc_dtl_draft vad   "
			+ " LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=COMPANY " 
			+ " LEFT JOIN account_head_master ah on ah.acct_head_code=vad.acct_code " 
			+ " left join voyage_provi_alloc vpa on vpa.invoice_no = vad.ia_no "
			+ " where ia_no= ? order by SL_NO";

	public static String GET_CREDIT_ACCOUNT ="select acct_head_code from estimates_dtl where voyage_code=? and port=? and port_sequence=? and acct_head_code_cr=?";
	
	public static String GET_CREDIT_ACCOUNT2 ="select acct_head_code from estimates_dtl where acct_head_code_cr=? limit 1";


	public static String APPROVE_PIA_DRAFT ="update voyage_provi_alloc_draft set is_approved='A' where invoice_no=?";

	public static String REJECT_PIA_DRAFT="update voyage_provi_alloc_draft set is_approved='R', description=concat(description,' - rejected'), partyinvoice_no=concat(invoice_no, ' -' ,partyinvoice_no,' - rejected') where invoice_no=?";

	
	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_VOYAGE_OPR="select third_party from voyage where voyage_id=?";
	
	
	public static final String GET_DIS_ALLOC_STATUS="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code "
			+" where hdr.SUPPLIER_CODE=? and dtl.VOYAGE=? "  
			+" and dtl.port_sequence||'-'||dtl.port=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? " 
			+" and (dtl.status='PA' or dtl.status='' or dtl.status is null or dtl.status='R') ";
	
	public static final String GET_DIS_ALLOC_STATUS_DRAFT="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code "
			+" where hdr.SUPPLIER_CODE=? and dtl.VOYAGE=? "  
			+" and dtl.port_sequence||'-'||dtl.port=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? " 
			+" and (dtl.status='DS') limit 100";
	
	public static final String GET_DIS_ALLOC_MONTHLY_STATUS="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code " 
			 +" where hdr.SUPPLIER_CODE=?  and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? "
			 +" and (dtl.status='PA' or dtl.status='' or dtl.status is null)";
	
	public static final String GET_DIS_ALLOC_AGENT_STATUS="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code " 
			 +" where hdr.SUPPLIER_CODE=?   and (dtl.status='PA' or dtl.status='' or dtl.status is null or dtl.status='R')";
	
	public static String UPDATE_ALLOCATE_INVOICE_DRAFT="UPDATE VOYAGE_PROVI_ALLOC_DRAFT SET INVOICE_DT = to_date(?,'dd-mm-yy'), PURCHASE_NO  = ?, SUPPLIER = ?, DUE_DT = to_date(?,'dd-mm-yy'), CURRENCY = ?, EXCHANGE_RATE = ?, "
			+ " MODIFIED_BY = ?, MODIFIED_DT = now(), PARTYINVOICE_NO = ?, PARTYINVOICE_DT = to_date(?,'dd-mm-yy'), BC_AMOUNT = ?, TC_AMOUNT = ?, STATUS = 'T', COMPANY_CODE = ?, DESCRIPTION = ?, MAIN_ACCOUNT_CODE = ? "
			+ ", SUB_GROUP_CODE  = ?, JOURNAL_NO  = ?, IS_APPROVED  = ?, isPartial  = ?, local_curr_exg_rate = ?, local_amount = ?   WHERE INVOICE_NO = ? ";
	public static String sGetPartyInvNo = "select invoice_no from voyage_provi_alloc  where partyinvoice_no  =?";
	
	public static final String GET_DIS_ALLOC_PENDING_STATUS="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code "
			+" where hdr.SUPPLIER_CODE=? and dtl.VOYAGE=? "  
			+" and dtl.port_sequence||'-'||dtl.port=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? " 
			+" and ((dtl.status='PA' or dtl.status<>'R') or (dtl.status='' or dtl.status<>'R') or (dtl.status is null or dtl.status<>'R')) ";
	
	public static String getCompanyCodeBasedVoyage = "select company_wise from voyage where voyage_id=?";
	
	public static String UPDATE_DIS_DTL_STATUS_REMARKS = "update DISBURSEMENT_ACCOUNTING_DTL DD set status=?,remarks=? "
			     +" from DISBURSEMENT_ACCOUNTING_HDR DH where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "                 
			     +" and SUPPLIER_CODE=? and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			     +" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA')";
	
	public static String UPDATE_REJECTED_DETAILS = "update disbursement_accounting_hdr set rejected_by = ?, rejected_date = now(), modified_by = ?, modified_date = now() "
			+ " where supplier_code = ? and voyage_id = ? and port_id = ? and port_sequence = ? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year = ? ";
	
	public static String getToMailId = "select email_id from employee_master where emp_id=(select created_by from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? group by created_by)";
	
	public static String getToMailId_count = "select count(*) from employee_master where emp_id=(select created_by from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? group by created_by)";
	
	//suresh implementation
	public static String toMailId_count = "select count(*) from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? ";
	
	public static String toMailId = "select email_id from employee_master where emp_id=(select created_by from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? group by created_by)";
	
	public static String toMailName = "select emp_name from employee_master where emp_id=(select created_by from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? group by created_by)";
	//suresh implementation
	
	
	public static String getToEmpName = "select emp_name from employee_master where emp_id=(select created_by from DISBURSEMENT_ACCOUNTING_HDR DH,DISBURSEMENT_ACCOUNTING_DTL DD where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? group by created_by)";

	public static String checkOtherExpenses = "select coalesce((select count(*) from DISBURSEMENT_ACCOUNTING_DTL DD,DISBURSEMENT_ACCOUNTING_HDR DH where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and SUPPLIER_CODE=? and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA')),0)";
	
	public static String port_charge_type_count = "select count(*) from port_tariff_charge_amount where   voyage=?  and port_sequence=? and is_approved is not true";
	
	public static String updateOtherExpenses = "update DISBURSEMENT_ACCOUNTING_DTL DD set account_head_code=? from DISBURSEMENT_ACCOUNTING_HDR DH, DISBURSEMENT_ACCT_EXP_TYPE ex where DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE and DD.TYPE_OF_EXPENSES=ex.exp_code and ex.exp_type_name=? and SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA') ";
	
	public static String getDisbursementCode = "select disbursement_code from disbursement_accounting_hdr where supplier_code=? and voyage_id=? and port_sequence||'-'||port_id = ? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?";
	
	public static String getChargesList = "select particulars as invoiceNo, case when narration='' or narration is null then (select journal_narration from journalvoucher_hdr where journal_no = gl.particulars) else narration end as remarks, COALESCE(CREDIT - DEBIT,0.0) as estBcAmountTotal from GENERAL_LEDGER gl where (PARTICULARS like '%MJV%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%') and  ACCOUNT_HEAD=? and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? and (CREDIT - DEBIT) > 0 "
			+ " union select invoice_no as invoiceNo, narration as remarks, -COALESCE(dtl.bc_amount,0) as estBcAmountTotal from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
			+ " and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' and (invoice_no is distinct from ?) and dtl.bc_amount > 0";
	
	
	public static String GETALLOCATEDCHARGESLIST ="with jvpr as (select particulars invoiceNo,narration remarks,credit estBcAmountTotal from general_ledger  where     account_head=?  and voyage_code=?  and port_seq::int=? and particulars ilike '%jvpr%') "
	+ ", pia as (select particulars invoiceNo,narration remarks,debit estBcAmountTotal from general_ledger  where  account_head=?  and voyage_code=?  and port_seq::int=? and particulars ilike '%PIA%') "
	+ "select 1 as slno,* from jvpr union select 2 as slno,* from pia union "
	+ "select 3 as slno,'NET AMOUNT' as invoiceNo,'' as remarks,((select COALESCE(sum(jvpr.estBcAmountTotal),0) from jvpr)-(select COALESCE(sum( pia.estBcAmountTotal),0) from  pia)) as   estBcAmountTotal "
	+ "order by slno";

	/*public static String getChargesListTS = ""
			+ "with a as (select from_dt, to_dt, pol , m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 from TS_PORT_COST where rate_type = 'Discharge' and pol not like 'JEA%'), 			 c as( select journal_date,dtl.journal_account_head, hdr.journal_no,case when hdr.journal_narration like '%System T/S THC cost posting for%' then 			  substring(hdr.journal_narration,35,10) end as invoiceNo ,dtl.port as port,dtl.port_sequence ,dtl.journal_voyage,dtl.journal_vessel,dtl. 			journal_credit , 			dtl.journal_creditusd , 			  hdr.journal_narration as narration,con.qty,con.rate,con.lumpsum_rate,con.pol,con.pod from journalvoucher_hdr hdr 			  left join journalvoucher_dtl  dtl on dtl.journal_no=hdr.journal_no 			  inner join invoice_con_dtl con on con.invoice_no= substring(hdr.journal_narration,35,10) where hdr.journal_no like '%MJVTS%' and dtl.port !='AEJE1' 			"
			+ "and dtl.journal_account_head='20050017'  and  journal_voyage = ? and dtl.port = ? and port_sequence = ? ),b as ( 			select invoice_no, pol ,QTY,RATE,lumpsum_rate ,container_type  from invoice_con_dtl con 			 inner join container_type type on type.container_type_id= con.container_id  where invoice_no in (select invoice_no from c)) "
			+ ", d as( "
			+ "select distinct invoice_no, container_type,b.qty,case when container_type='M20' then m20 when container_type='M40' then m40 when container_type='M45' then m45 when container_type='D20' then d20 when container_type='D40' then d40 when container_type='D45' then d45 when container_type='R20' then r20 when container_type='R40' then r40 when container_type='OOG20' then oog20 when container_type='OOG40' then oog40  when container_type='DI20' then imco_20 when container_type='DI40' then imco_40 else 0 end as rate, case when container_type='M20' then m20 *b.qty when container_type='M40' then m40 *b.qty when container_type='M45' then m45 *b.qty when container_type='D20' then d20 *b.qty when container_type='D40' then d40 *b.qty when container_type='D45' then d45 *b.qty when container_type='R20' then r20 *b.qty when container_type='R40' then r40 *b.qty  when container_type='OOG20' then oog20*b.qty  when container_type='OOG40' then oog40 *b.qty  when container_type='DI20' then imco_20*b.qty  when container_type='DI40' then imco_40 *b.qty else 0 end as amount from b  join c on c.invoiceno=b.invoice_no join a on c.port=a.pol where c.journal_date between a.from_dt and a.to_dt) "
			+ "select  invoice_no as invoiceNo, container_type as remarks, sum(qty) as qty, rate,sum(amount) as estBcAmountTotal from d group by invoice_no,container_type, rate order by invoice_no,container_type";*/

	//public static String getChargesListTS ="with t1 as (select concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId,lo.shipment,case when container_type = 'D20' then cost.d20 when container_type = 'D40' then cost.d40 when container_type = 'D45' then cost.d45 when container_type = 'OOG20' then cost.OOG20 when container_type = 'OOG40' then cost.OOG40 when container_type = 'M20' then cost.m20 when container_type = 'M40' then cost.m40 when container_type = 'M45' then cost.m45 when container_type = 'DI20' then cost.imco_20 when container_type = 'DI40' then cost.imco_40 when container_type = 'R20' then cost.r20 when container_type = 'R40' then cost.r40 when container_type = 'FLEXI_20' then cost.flexi_20 when container_type = 'FLEXI_40' then cost.flexi_40 else 0 end as rates, slot.container_no as containerNo, slot.container_type as containerType, lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoayge from jv_ts_port_cost_bk jv inner join slot_msg_dtl slot on invoice_no = status inner join slot_msg_hdr shdr on shdr.slot_msg_id=slot.slot_msg_id inner join trans_revenue_cost_jv_new_may06 lo on lo.loading_id = jv.loading_no and jv.invoice_no = lo.invoice_no inner join loading_summary loading on loading.loading_id = jv.loading_no inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and account_head = '20050017' and jv.voyage_id = ? and jv.portseq = ? and jv.port = ? and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(loading.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END),t2 as (select *, CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)* 0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as estBcAmountTotal from t1),t3 as (select *,case when shipment <> 'FIFO' then estbcamounttotal*2 else estbcamounttotal end as rate from t2)select containertype containerType, loaddischarge loadType ,shipment, count(*) qty, round(rate,3) rate, round(count(*)*rate,3) as totalAmount from t3 group by containertype, loaddischarge,rate,shipment order by loaddischarge, containertype,shipment";
	
	
	public static String getChargesListTS ="with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id=? and portseq = ? and port = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ?) and from_port_id=? and is_next_voyage='Y')), "
			+ " "
			+ "ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
			+ ",ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
			+ ",ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
			+ " "
			+ "			,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
			+ "			,slot as ( "
			+ "select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
			+ "			,t1 as ( "
			+ "			select jv.portseq,concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
			+ " "
			+ "case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
			+ " "
			+ " lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ "			,t2 as ( "
			+ " select * , CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as ratedisc from t1) , "
			+ "			t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2) "
			+ "			select voyage_id voyageNo,port,exvoyage exVoayge, loaddischarge loadType ,containerType,sum(contCount) as qty,shipment, round(rate,3) rate, round(rate*sum(contCount)*gst_tax,3) as gst ,round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) totalAmount,round(rate*sum(contCount),3) amount,vesselId1 as vesselId from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 order by voyage_id, portseq, loaddischarge,shipment";
	
	
	// ADDED BY SUGAND
//	public static String getChargesListTSTHC ="with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id=? and portseq = ? and port1 = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ?) and from_port_id=? and is_next_voyage='Y')), "
//			+ " "
//			+ "ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
//			+ ",ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
//			+ ",ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
//			+ " "
//			+ "			,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
//			+ "			,slot as ( "
//			+ "select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
//			+ "			,t1 as ( "
//			+ "			select jv.portseq,concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
//			+ " "
//			+ "case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
//			+ " "
//			+ " lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
//			+ "			,t2 as ( "
//			+ " select * , CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as ratedisc from t1) , "
//			+ "			t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2), "
//			+ "		t4 as	(select voyage_id voyageNo,port,exvoyage exVoayge, loaddischarge loadType ,containerType,sum(contCount) as qty,shipment, round(rate,3) rate, round(rate*sum(contCount)*gst_tax,3) as gst ,round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) totalAmount,round(rate*sum(contCount),3) amount,vesselId1 as vesselId from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 order by voyage_id, portseq, loaddischarge,shipment) "
//	+ "			select sum(rates) from t4 ";
	
	//END
	
	public static String getChargesListTSTHC = " with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id = ? and portseq = ? and port1 = ? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port1, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id = ?) and from_port_id = ? and is_next_voyage='Y')) "
			+ " ,ct1 as (SELECT loading_id, (each(hstore(t))).* FROM   loading_summary t where loading_id in (select loading_no from jv) ) "
			+ " ,ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
			+ " ,ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
			+ " ,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
			+ " ,slot as ( select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
			+ " ,t1 as ( select jv.portseq,concat(jv.portseq,'-',jv.port1) as port,jv.port1 as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
			+ " case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.imco_20_aed when containerType = 'di40' then cost.imco_40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
			+ " lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port1 then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port1::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port1 where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port1 like ? and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ " ,t2 as ( select * , CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as ratedisc from t1)  "
			+ " ,t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2) "
			+ " ,t4 as (select voyage_id voyageNo,port,exvoyage exVoayge, loaddischarge loadType ,containerType,sum(contCount) as qty,shipment, round(rate,3) rate, "
			+ " round(rate*sum(contCount)*gst_tax,3) as gst ,round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) totalAmount,round(rate*sum(contCount),3) amount, "
			+ " vesselId1 as vesselId from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 "
			+ " order by voyage_id, portseq, loaddischarge,shipment) " 
			+ " select containerType as containerType, loadType as loadType, qty as qty, ROUND(rate,2) as rate, amount as amount, gst as gst, totalAmount as totalAmount from t4 ";
	
	/*
	public static String getChargesListTS ="with t1 as ( "
	+ "select concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId, "
	+ "case when container_type = 'D20' then cost.d20 when container_type = 'D40' then cost.d40 when container_type = 'D45' then cost.d45 "
	+ "when container_type = 'OOG20' then cost.OOG20 when container_type = 'OOG40' then cost.OOG40 when container_type = 'M20' then cost.m20 "
	+ "when container_type = 'M40' then cost.m40 when container_type = 'M45' then cost.m45 when container_type = 'DI20' then cost.imco_20 "
	+ "when container_type = 'DI40' then cost.imco_40 when container_type = 'R20' then cost.r20 when container_type = 'R40' then cost.r40 "
	+ "when container_type = 'FLEXI_20' then cost.flexi_20 when container_type = 'FLEXI_40' then cost.flexi_40 else 0 "
	+ "end as rates, slot.container_no as containerNo, slot.container_type as containerType, lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' "
	+ "else 'Discharge' end as loadDischarge , ex_voyage as exVoayge from jv_ts_port_cost jv inner join slot_msg_dtl slot on invoice_no = status "
	+ "inner join slot_msg_hdr shdr on shdr.slot_msg_id=slot.slot_msg_id inner join trans_revenue_cost_jv_new_may06 lo on lo.loading_id = jv.loading_no and "
	+ "jv.invoice_no = lo.invoice_no inner join loading_summary loading on loading.loading_id = jv.loading_no inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and account_head = '20050017' and shdr.voyage_no = ? and jv.voyage_id = ? and jv.portseq = ? and jv.port = ? "
	+ "and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(loading.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
	+ "select *,  CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 "
	+ "WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as estBcAmountTotal from t1 "
	+ "order by containerNo";*/
	/*public static String getChargesListAgency  = ""
			+ "select 'Empty Import' as remarks, mty_imports_rate as rate,mty_imports as qty, total_mty_imports as estBcAmountTotal from agency_tariff_calc  where voyage=? and port_sequence = ? and port= ?  "
			+ "union "
			+ "select 'Empty Export' as cType, mty_exports_rate as rate,mty_exports as qty, total_mty_exports as amount from agency_tariff_calc  where voyage=? and port_sequence = ? and port= ?  "
			+ "union "
			+ "select 'Laden Import' as cType, laden_imports_rate as rate,laden_imports as qty, total_laden_imports as amount from agency_tariff_calc  where voyage=? and port_sequence = ? and port= ?  "
			+ "union "
			+ "select 'Laden Export' as cType, laden_exports_rate as rate,laden_exports as qty, total_laden_exports as amount from agency_tariff_calc  where voyage=? and port_sequence = ? and port= ?  "
			+ "union "
			+ "select 'Husbandry Fee' as cType, 0 as rate, 0 as qty, husbandary_fee as amount from agency_tariff_calc  where voyage=? and port_sequence = ? and port= ? ";*/
	
	public static String getChargesListAgency  = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "round(MTY_IMPORTS_RATE::numeric,2) as mty_imports_rate,round(MTY_EXPORTS_RATE::numeric,2)  as mty_exports_rate, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as laden_imports_rate,round(LADEN_EXPORTS_RATE::numeric,2) as laden_exports_rate, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as total_mty_imports,round(TOTAL_MTY_EXPORTS::numeric,2) as total_mty_exports, "
			+ "round(TOTAL_LADEN_IMPORTS::numeric,2) as total_laden_imports,round(TOTAL_LADEN_EXPORTS::numeric,2) as total_laden_exports, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandryFee,round(COMMUNICATION::numeric,2) as communication, "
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
			+ "(total_mty_imports+total_mty_exports+total_laden_imports+total_laden_exports) as boxcommission, total as total,service_tax as serviceTax from AGENCY_TARIFF_CALC where VOYAGE=? and port_Sequence = ? and port = ?";
	
	
	//public static String getChargesListTHC  = "select * from thc_breakup(?,?,?)";
	
	// COMMMENTED BY SUGAND - THC DIFFERECE - TSS SHAMS 0027
//	public static String getChargesListTHC  = "select port, voyage_id,coalesce(sum(cost),0) as total,trim(port_sequence) port_sequence, coalesce(sum(total_weight),0) as generalMertic ,max(General_mertic) General_mert, "
//			+ "max(mh40) mh40,         max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
//			+ "max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
//			+ "max(r20)  r20, max(r40) r40, max(oog20) oog20,         max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
//			+ " "
//			+ "max(import_mh40) mh40I,  max(import_dh40) dh40I,  max(import_rh40) rh40I,  max(import_di20) di20I, max(import_di40) di40I, "
//			+ "max(import_mi20) mi20I,  max(import_mi40) mi40I,  max(import_m20) m20I,  max(import_m40) m40I, max(import_m45) m45I, "
//			+ "max(import_d20) d20I,  max(import_d40) d40I,  max(import_d45) d45I,  max(import_r20) r20I,  max(import_r40) r40I, "
//			+ "max(import_oog20) oog20I, max(import_oog40) oog40I,  max(import_ri20) ri20I,  max(import_ri40) ri40I,   max(import_imco20) imco20I, "
//			+ "max(import_imco40) imco40I, max(import_oogi20) oogi20I, max(import_oogi40) oogi40I, "
//			+ " "
//			+ "max(export_mh40) mh40E,  max(export_dh40) dh40E,  max(export_rh40) rh40E,  max(export_di20) di20E, max(export_di40) di40E, "
//			+ "max(export_mi20) mi20E,  max(export_mi40) mi40E,  max(export_m20) m20E,  max(export_m40) m40E, max(export_m45) m45E, "
//			+ "max(export_d20) d20E,  max(export_d40) d40E,  max(export_d45) d45E,  max(export_r20) r20E,  max(export_r40) r40E, "
//			+ "max(export_oog20) oog20E, max(export_oog40) oog40E,  max(export_ri20) ri20E,  max(export_ri40) ri40E,   max(export_imco20) imco20E, "
//			+ "max(export_imco40) imco40E, max(export_oogi20) oogi20E, max(export_oogi40) oogi40E,max(service_tax)  service_tax "
//			+ ", max(qahmd_cost) muntajatCargoA , max(qahmd_cost_tc) qahmd_cost_tc, "
//			+ " "
//			+ "max(lcmh40) mh40C,         max(lcdh40) dh40C, max(lcrh40) rh40C, max(lcdi20) di20C , max(lcdi40) di40C, "
//			+ "max(lcmi20) mi20C, max(lcmi40) mi40C, max(lcm20) m20C, max(lcm40) m40C, max(lcm45) m45C, max(lcd20) d20C, max(lcd40) d40C, max(lcd45) d45C, "
//			+ "max(lcr20)  r20C, max(lcr40) r40C, max(lcoog20) oog20C,         max(lcoog40) oog40C, max(lcri20) ri20C, max(lcri40) ri40C ,  max(lcimco20) imco20C, max(lcimco40) imco40C, "
//			+ " "
//			+ "sum(lmh40) mh40T, sum(ldh40) dh40T,  sum(lrh40) rh40T,  sum( ldi20) di20T ,  sum(ldi40) di40T, "
//			+ "sum(lmi20) mi20T,  sum(lmi40) mi40T, sum( lm20) m20T,  sum(lm40) m40T,  sum(lm45) m45T, sum(ld20) d20T,  sum(ld40) d40T,  sum(ld45) d45T, "
//			+ "sum(lr20)  r20T,  sum(lr40) r40T, sum(loog20) oog20T, "
//			+ "sum(loog40) oog40T,  sum(lri20) ri20T,  sum(lri40) ri40T ,  sum(limco20) imco20T,  sum(limco40) imco40T,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) stevedore,coalesce(sum(loogi20),0) oogi20T,coalesce(sum(loogi40),0) oogi40T,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) oogi20C, "
//			+ "coalesce(max(lcoogi40),0) oogi40C,coalesce(max(exchangerate),1) exchangerate, "
//			+ " "
//			+ "(sum(lmh40)*max(lcmh40)) mh40A,(sum(ldh40)*max(lcdh40)) dh40A,(max(lcrh40)*sum(lrh40)) rh40A,(max(lcdi20)*sum( ldi20)) di20A,(max(lcdi40)*sum(ldi40)) di40A,(max(lcmi20)*sum(lmi20)) mi20A,(max(lcmi40)*sum(lmi40)) mi40A,(max(lcm20)*sum( lm20)) m20A,(max(lcm40)*sum(lm40)) m40A,(max(lcm45)*sum(lm45)) m45A,(max(lcd20)*sum(ld20)) d20A,(max(lcd40)*sum(ld40)) d40A,(max(lcd45)*sum(ld45)) d45A,(max(lcr20)*sum(lr20)) r20A,(max(lcr40)*sum(lr40)) r40A,(max(lcoog20)*sum(loog20)) oog20A,(max(lcoog40)*sum(loog40)) oog40A,(max(lcri20)*sum(lri20)) ri20A,(max(lcri40)*sum(lri40)) ri40A,(max(lcimco20)*sum(limco20)) imco20A,(max(lcimco40)*sum(limco40)) imco40A,(coalesce(sum(loogi20),0)*coalesce(max(lcoogi20),0)) oogi20A,(coalesce(sum(loogi40),0) *coalesce(max(lcoogi40),0)) oogi40A "
//			+ "from cal_thc_cost_optz(?,?,?)   group by port, voyage_id, port_sequence";
	
	// END
	
	public static String getChargesListTHC  = "select port, voyage_id,coalesce(sum(cost),0) as total,trim(port_sequence) port_sequence, coalesce(sum(total_weight),0) as generalMertic ,max(General_mertic) General_mert, "
			+ "max(mh40) mh40,         max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "max(r20)  r20, max(r40) r40, max(oog20) oog20,         max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40,max(flexi20) flexi20,max(flexi40) flexi40, "
			+ " "
			+ "max(import_mh40) mh40I,  max(import_dh40) dh40I,  max(import_rh40) rh40I,  max(import_di20) di20I, max(import_di40) di40I, "
			+ "max(import_mi20) mi20I,  max(import_mi40) mi40I,  max(import_m20) m20I,  max(import_m40) m40I, max(import_m45) m45I, "
			+ "max(import_d20) d20I,  max(import_d40) d40I,  max(import_d45) d45I,  max(import_r20) r20I,  max(import_r40) r40I, "
			+ "max(import_oog20) oog20I, max(import_oog40) oog40I,  max(import_ri20) ri20I,  max(import_ri40) ri40I,   max(import_imco20) imco20I, "
			+ "max(import_imco40) imco40I, max(import_oogi20) oogi20I, max(import_oogi40) oogi40I,max(import_flexi20) flexi20I,max(import_flexi40) flexi40I, "
			+ " "
			+ "max(export_mh40) mh40E,  max(export_dh40) dh40E,  max(export_rh40) rh40E,  max(export_di20) di20E, max(export_di40) di40E, "
			+ "max(export_mi20) mi20E,  max(export_mi40) mi40E,  max(export_m20) m20E,  max(export_m40) m40E, max(export_m45) m45E, "
			+ "max(export_d20) d20E,  max(export_d40) d40E,  max(export_d45) d45E,  max(export_r20) r20E,  max(export_r40) r40E, "
			+ "max(export_oog20) oog20E, max(export_oog40) oog40E,  max(export_ri20) ri20E,  max(export_ri40) ri40E,   max(export_imco20) imco20E, "
			+ "max(export_imco40) imco40E, max(export_oogi20) oogi20E, max(export_oogi40) oogi40E,max(export_flexi20) flexi20E,max(export_flexi40) flexi40E,max(service_tax)  service_tax "
			+ ", max(qahmd_cost) muntajatCargoA , max(qahmd_cost_tc) qahmd_cost_tc, "
			+ " "
			+ "max(lcmh40) mh40C,         max(lcdh40) dh40C, max(lcrh40) rh40C, max(lcdi20) di20C , max(lcdi40) di40C, "
			+ "max(lcmi20) mi20C, max(lcmi40) mi40C, max(lcm20) m20C, max(lcm40) m40C, max(lcm45) m45C, max(lcd20) d20C, max(lcd40) d40C, max(lcd45) d45C, "
			+ "max(lcr20)  r20C, max(lcr40) r40C, max(lcoog20) oog20C,         max(lcoog40) oog40C, max(lcri20) ri20C, max(lcri40) ri40C ,  max(lcimco20) imco20C, max(lcimco40) imco40C,max(lcflexi20) flexi20C,max(lcflexi40) flexi40C, "
			+ " "
			+ "sum(lmh40) mh40T, sum(ldh40) dh40T,  sum(lrh40) rh40T,  sum( ldi20) di20T ,  sum(ldi40) di40T, "
			+ "sum(lmi20) mi20T,  sum(lmi40) mi40T, sum( lm20) m20T,  sum(lm40) m40T,  sum(lm45) m45T, sum(ld20) d20T,  sum(ld40) d40T,  sum(ld45) d45T, "
			+ "sum(lr20)  r20T,  sum(lr40) r40T, sum(loog20) oog20T, "
			+ "sum(loog40) oog40T,  sum(lri20) ri20T,  sum(lri40) ri40T ,  sum(limco20) imco20T,  sum(limco40) imco40T,sum(lflexi20) flexi20T,sum(lflexi40) flexi40T,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) stevedore,coalesce(sum(loogi20),0) oogi20T,coalesce(sum(loogi40),0) oogi40T,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) oogi20C, "
			+ "coalesce(max(lcoogi40),0) oogi40C,coalesce(max(exchangerate),1) exchangerate, "
			+ " "
			+ "(sum(lmh40)*max(lcmh40)) mh40A,(sum(ldh40)*max(lcdh40)) dh40A,(max(lcrh40)*sum(lrh40)) rh40A,(max(lcdi20)*sum( ldi20)) di20A,(max(lcdi40)*sum(ldi40)) di40A,(max(lcmi20)*sum(lmi20)) mi20A,(max(lcmi40)*sum(lmi40)) mi40A,(max(lcm20)*sum( lm20)) m20A,(max(lcm40)*sum(lm40)) m40A,(max(lcm45)*sum(lm45)) m45A,(max(lcd20)*sum(ld20)) d20A,(max(lcd40)*sum(ld40)) d40A,(max(lcd45)*sum(ld45)) d45A,(max(lcr20)*sum(lr20)) r20A,(max(lcr40)*sum(lr40)) r40A,(max(lcoog20)*sum(loog20)) oog20A,(max(lcoog40)*sum(loog40)) oog40A,(max(lcri20)*sum(lri20)) ri20A,(max(lcri40)*sum(lri40)) ri40A,(max(lcimco20)*sum(limco20)) imco20A,(max(lcimco40)*sum(limco40)) imco40A,(coalesce(sum(loogi20),0)*coalesce(max(lcoogi20),0)) oogi20A,(coalesce(sum(loogi40),0) *coalesce(max(lcoogi40),0)) oogi40A,(max(lcflexi20)*sum(lflexi20)) flexi20A,(max(lcflexi40)*sum(lflexi40)) flexi40A, "
			+ " coalesce(sum(administrationandstampduty),0) as administrationAndStampDuty from cal_thc_cost_optz(?,?,?)   group by port, voyage_id, port_sequence";
	
//	public static final String getChargesListPsaTHC = "select * from thc_breakup_PSA(?,?,?)";
	
	public static final String getChargesTHC = "select distinct ltype as invoiceNo, ctype as remarks, qty,rate, amount as estBcAmountTotal from thc_breakup_details order by ltype,ctype ";
	
//	public static final String getChargesPsaTHC = "select distinct ltype as invoiceNo, ctype as remarks, qty,rate, amount as estBcAmountTotal from thc_breakup_details_psa order by ltype,ctype ";
	
	public static final String getChargesPsaTHC = "select load_type,port, voyage_id,coalesce(sum(cost),0) as total,trim(port_sequence) port_sequence, sum(total_weight) generalMertic,max(General_mertic) General_mert, "
			+ "  "
			+ "max(mh40) mh40,max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "max(r20)  r20, max(r40) r40, max(oog20) oog20,           max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			+ " "
			+ "max(import_mh40) mh40I,  max(import_dh40) dh40I,  max(import_rh40) rh40I,  max(import_di20) di20I, max(import_di40) di40I, "
			+ "max(import_mi20) mi20I,  max(import_mi40) mi40I,  max(import_m20) m20I,  max(import_m40) m40I, max(import_m45) m45I, "
			+ "max(import_d20) d20I,  max(import_d40) d40I,  max(import_d45) d45I,  max(import_r20) r20I,  max(import_r40) r40I, "
			+ "max(import_oog20) oog20I, max(import_oog40) oog40I,  max(import_ri20) ri20I,  max(import_ri40) ri40I,   max(import_imco20) imco20I, "
			+ "max(import_imco40) imco40I, max(import_oogi20) oogi20I, max(import_oogi40) oogi40I, "
			+ " "
			+ "max(export_mh40) mh40E,  max(export_dh40) dh40E,  max(export_rh40) rh40E,  max(export_di20) di20E, max(export_di40) di40E, "
			+ "max(export_mi20) mi20E,  max(export_mi40) mi40E,  max(export_m20) m20E,  max(export_m40) m40E, max(export_m45) m45E, "
			+ "max(export_d20) d20E,  max(export_d40) d40E,  max(export_d45) d45E,  max(export_r20) r20E,  max(export_r40) r40E, "
			+ "max(export_oog20) oog20E, max(export_oog40) oog40E,  max(export_ri20) ri20E,  max(export_ri40) ri40E,   max(export_imco20) imco20E, "
			+ "max(export_imco40) imco40E, max(export_oogi20) oogi20E, max(export_oogi40) oogi40E, "
			+ " "
			+ "max(lcmh40) mh40C,max(lcdh40) dh40C, max(lcrh40) rh40C, max(lcdi20) di20C , max(lcdi40) di40C, "
			+ "max(lcmi20) mi20C, max(lcmi40) mi40C, max(lcm20) m20C, max(lcm40) m40C, max(lcm45) m45C, max(lcd20) d20C, max(lcd40) d40C, max(lcd45) d45C, "
			+ "max(lcr20)  r20C, max(lcr40) r40C, max(lcoog20) oog20C,max(lcoog40) oog40C, max(lcri20) ri20C, max(lcri40) ri40C ,  max(lcimco20) imco20C, max(lcimco40) imco40C, "
			+ " "
			+ "sum(lmh40) mh40T, sum(ldh40) dh40T,  sum(lrh40) rh40T,  sum( ldi20) di20T ,  sum(ldi40) di40T, "
			+ "sum(lmi20) mi20T,  sum(lmi40) mi40T, sum( lm20) m20T,  sum(lm40) m40T,  sum(lm45) m45T, sum(ld20) d20T,  sum(ld40) d40T,  sum(ld45) d45T, "
			+ "sum(lr20)  r20T,  sum(lr40) r40T, sum(loog20) oog20T, "
			+ "sum(loog40) oog40T,  sum(lri20) ri20T,  sum(lri40) ri40T ,  sum(limco20) imco20T,  sum(limco40) imco40T,coalesce(sum(loogi20),0) oogi20T,coalesce(sum(loogi40),0) oogi40T,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) oogi20C, "
			+ "coalesce(max(lcoogi40),0) oogi40C, "
			+ " "
			+ "ROUND(((sum(lmh40)*max(lcmh40))/coalesce(max(exchangerate),1)),2) mh40A,ROUND(((sum(ldh40)*max(lcdh40))/coalesce(max(exchangerate),1)),2) dh40A,ROUND(((max(lcrh40)*sum(lrh40))/coalesce(max(exchangerate),1)),2) rh40A,ROUND(((max(lcdi20)*sum( ldi20))/coalesce(max(exchangerate),1)),2) di20A,ROUND(((max(lcdi40)*sum(ldi40))/coalesce(max(exchangerate),1)),2) di40A,ROUND(((max(lcmi20)*sum(lmi20))/coalesce(max(exchangerate),1)),2) mi20A,ROUND(((max(lcmi40)*sum(lmi40))/coalesce(max(exchangerate),1)),2) mi40A,ROUND(((max(lcm20)*sum( lm20))/coalesce(max(exchangerate),1)),2) m20A,ROUND(((max(lcm40)*sum(lm40))/coalesce(max(exchangerate),1)),2) m40A,ROUND(((max(lcm45)*sum(lm45))/coalesce(max(exchangerate),1)),2) m45A,ROUND(((max(lcd20)*sum(ld20))/coalesce(max(exchangerate),1)),2) d20A,ROUND(((max(lcd40)*sum(ld40))/coalesce(max(exchangerate),1)),2) d40A,ROUND(((max(lcd45)*sum(ld45))/coalesce(max(exchangerate),1)),2) d45A,ROUND(((max(lcr20)*sum(lr20))/coalesce(max(exchangerate),1)),2) r20A,ROUND(((max(lcr40)*sum(lr40))/coalesce(max(exchangerate),1)),2) r40A,ROUND(((max(lcoog20)*sum(loog20))/coalesce(max(exchangerate),1)),2) oog20A,ROUND(((max(lcoog40)*sum(loog40))/coalesce(max(exchangerate),1)),2) oog40A,ROUND(((max(lcri20)*sum(lri20))/coalesce(max(exchangerate),1)),2) ri20A,ROUND(((max(lcri40)*sum(lri40))/coalesce(max(exchangerate),1)),2) ri40A,ROUND(((max(lcimco20)*sum(limco20))/coalesce(max(exchangerate),1)),2) imco20A,ROUND(((max(lcimco40)*sum(limco40))/coalesce(max(exchangerate),1)),2) imco40A,ROUND(((coalesce(sum(loogi20),0)*coalesce(max(lcoogi20),0))/coalesce(max(exchangerate),1)),2) oogi20A,ROUND(((coalesce(sum(loogi40),0) *coalesce(max(lcoogi40),0))/coalesce(max(exchangerate),1)),2) oogi40A , "
			+ " "
			+ "coalesce(max(exchangerate),1) exchangerate,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) stevedore, "
			+ "  "
			+ " 0 as  service_tax "
			+ ",0 as muntajatCargoA ,0 as qahmd_cost_tc "
			+ "from cal_thc_cost_psa_PHC_new(?,?,?)   group by port, voyage_id, port_sequence,load_type order by load_type";
			
	public static final String getDisbursementCode1 = "select disbursement_code from disbursement_accounting_hdr where supplier_code=? and voyage_id=? and port_sequence||'-'||port_id = ? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? and company_code = ?";

	public static final String GET_CLAIM_COUNT = "select count(*) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ? and status ='A'";
	
	public static final String GET_CLAIM_COUNT_FOR_DISPALY = "";
	
	public static final String DELETE_DIS_DTL_STATUS_REMARKS = " delete from DISBURSEMENT_ACCOUNTING_DTL DD USING DISBURSEMENT_ACCOUNTING_HDR DH "
+ "WHERE DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE AND DD.STATUS = ? and SUPPLIER_CODE=? "
+ "and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
+ "and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?";
	
	public static final String CHECK_DISBURSEMENT_HDR_COUNT = "SELECT COUNT(*) FROM   DISBURSEMENT_ACCOUNTING_DTL where DISBURSEMENT_CODE = ?";
	
	public static final String Get_DISBURSEMENT_Code = "select DH.DISBURSEMENT_CODE as disbursementCode from  DISBURSEMENT_ACCOUNTING_DTL DD inner join  DISBURSEMENT_ACCOUNTING_HDR DH on DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE WHERE  SUPPLIER_CODE=? and dd.account_head_code=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=?  and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? limit 1";

	public static final String DELETE_DISBURSEMENT_HDR_COUNT = "DELETE FROM DISBURSEMENT_ACCOUNTING_HDR WHERE DISBURSEMENT_CODE=?";

	public static final String GET_MAX_PIA_NUM = "select max(invoice_no) from voyage_provi_alloc where invoice_no like 'MPIA%' ";
	public static final String GET_MAX_SIN_NUM ="select max(invoice_no) from voyage_provi_alloc where invoice_no like '%SI%'";
	public static final String GET_MAX_PDA_NUM = "	select max(invoice_no) from voyage_provi_alloc_draft where invoice_no like 'GPDA%' and is_approved ='D'";

	public static final String DELETE_PIA_GL = "delete from general_ledger where particulars=?";
	
	public static final String DELETE_PIA_DTL = "delete from voyage_provi_alloc_dtl where ia_no =? ";
	
	public static final String DELETE_PIA_HDR = "delete from voyage_provi_alloc where invoice_no = ?";
	
	public static final String REMOVE_PIA_PORT_EXP ="update port_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=?";
	
	public static final String REMOVE_PIA_AGENCY_EXP ="update agency_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=?";
	
	public static final String REMOVE_PIA_OTHER_EXP ="update other_expenses_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=?";
	
	public static final String REMOVE_PIA_THC_EXP ="update thc_expenses_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=?";
	
	public static final String REMOVE_PIA_TSTHC_EXP ="update ts_thc_tariff_charge_amount set draft=null,pia_no=null,is_approved=null  where pia_no=?";
	
	public static final String GET_DESC = "select description from voyage_provi_alloc where invoice_no=? ";
	
	public static final String DELETE_TRANS_VOYAGE_INVOICE_APPROVAL_CONT ="delete from trans_voy_invoice_approval_cont where trans_voy_invoice_appr_id in (select id from trans_voy_invoice_approval where voyage_id=? and pia_number = ?)";
	
	public static final String DELETE_TRANS_VOYAGE_INVOICE_APPROVAL ="delete from trans_voy_invoice_approval where voyage_id=? and pia_number = ?";
	
	public static final String DELETE_pia_gener_inv_appr ="delete from pia_gener_inv_appr where rotation_no =?";



	public static final String GET_PDA_NO_APPR = "select distinct hdr.invoice_no as id, hdr.invoice_no as text from voyage_provi_alloc_draft hdr join voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=ia_no "
			+" where (hdr.description like 'DPA%' or hdr.description like 'DA Approval%') and hdr.supplier=? and dtl.voyage=? "
			+" and dtl.port_sequence||'-'||dtl.port=? "
			+" and acct_code in (select distinct DD.ACCOUNT_HEAD_CODE from DISBURSEMENT_ACCOUNTING_DTL DD "
			+" JOIN DISBURSEMENT_ACCOUNTING_HDR DH ON DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "
			+" WHERE SUPPLIER_CODE=? AND VOYAGE_ID=? AND DH.PORT_SEQUENCE||'-'||PORT_ID=? "
			+" and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=?) and hdr.is_approved = 'D' ";


	/*public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST= "with provi as (select voyage ,port, port_sequence,acct_code from voyage_provi_alloc_dtl where sub_group_code ='2005' "
			+ "union "
			+ "select voyage ,port, port_sequence,acct_code from voyage_provi_alloc_dtl_draft where sub_group_code ='2005' ) "
			+ ",pending_port_charges as (select voyage,port_sequence as port_sequence1,'20050005'::text as act_head, "
			+ "case when  (select count(*) from port_tariff_charge_amount where is_approved is not  true and voyage=c.voyage and  port_sequence=c.port_sequence) >0 "
			+ "then true else false end as status "
			+ "from port_tariff_charge_amount c  group by  voyage ,port_sequence ) "
			+ ",pending as ( "
			+ "select journal_sector as journalSector, journal_vessel as journalVessel,journal_voyage as journalVoyage, "
			+ "concat(port_sequence,'-',port) as portSequence,port_sequence portseq,journal_account_head as accountHeadCode,acct_head_name "
			+ "as accountHeadName,journal_credit as journal_creditusd from journalvoucher_dtl dtl , account_head_master ah "
			+ "where dtl.journal_account_head = ah.acct_head_code and journal_no like 'MJVPR%' and journal_credit > 0 and sub_group_code ='2005' "
			+ "and (journal_voyage,port,port_sequence::numeric,journal_account_head) "
			+ "not in (select provi.voyage,provi.port, provi.port_sequence,provi.acct_code from provi  left join pending_port_charges pc on provi.voyage=pc.voyage and provi.port_sequence=pc.port_sequence1 "
			+ "where status is not true)) "
			+ ",port_pending_status as ( "
			+ "select voyage,port_sequence as port_sequence1,charge_type as chargeType,'20050005'::text as act_head,bc_amount,case when is_approved is true  then true else false end as is_approved   from port_tariff_charge_amount c where  bc_amount<>0  and is_approved is not true "
			+ ") "
			+ "select journalSector, journalVessel,journalVoyage, "
			+ "portSequence,portseq,accountHeadCode,accountHeadName,case when is_approved is false then COALESCE(bc_amount,0) else journal_creditusd end as journal_credit,voyage,port_sequence1,chargeType,act_head,is_approved from pending left join port_pending_status on journalVoyage=voyage and portseq::int=port_sequence1::int and act_head=accountHeadCode where 1=1";*/

	
	public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST= 
	
	"with est as ( select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(credit,0)) cr from general_ledger where abs(credit) >0 and sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,       voyage_code	,account_head ) "
	+ ", alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,voyage_code,account_head ) "
	+ ", b as( "
	+ "			select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
	+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
	+ "			left join account_head_master ahm on ahm.acct_head_code = est.account_head "
	+ "			left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
	+ "			union "
	+ "			select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
	+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
	+ "			left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
	+ "			left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
	+ " ) "
	+ ", c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
	+ "select vessel_code,vessel_name journalVessel,voyage_code journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head accountHeadCode,acct_head_name accountHeadName, journal_credit from b "
	+ "where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) ";
	
	
//	public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH= 
//	
//	"with est as ( select vessel_code,voyage_code,port_code, port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr from general_ledger where abs(credit) >0 and sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,       voyage_code	,account_head ) "
//	+ ", alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,voyage_code,account_head ) "
//	+ ", b as( "
//	+ "			select est.ledger_dt,est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//	+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
//	+ "			left join account_head_master ahm on ahm.acct_head_code = est.account_head "
//	+ "			left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
//	+ "			union "
//	+ "			select est.ledger_dt,alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//	+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
//	+ "			left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
//	+ "			left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
//	+ " ) "
//	+ ", c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
//	+ "select ledger_dt,vessel_code,vessel_name journalVessel,voyage_code journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head accountHeadCode,acct_head_name accountHeadName, journal_credit from b "
//	+ "where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) ";

//public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH= "select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,port_code as portSequence,account_head as accountHeadCode,acct_head_name as accountHeadName,cr,dr,journal_credit as journalCredit,ledger_dt,company_code as companycode from GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST";

//public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH= ""
//	+ "with est as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(credit,0)) cr,ledger_dt,company_code from general_ledger where abs(credit) >0 and sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head,ledger_dt,company_code order by vessel_code,       voyage_code	,account_head ) "
//	+ "	, alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr,ledger_dt,company_code from general_ledger where abs(debit) >0 and sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head,ledger_dt,company_code order by vessel_code,voyage_code,account_head ) "
//	+ "	 "
//	+ "	, b as( "
//	+ "				select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,est.company_code from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//	+ "	est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
//	+ "				left join account_head_master ahm on ahm.acct_head_code = est.account_head "
//	+ "				left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
//	+ "				 "
//	+ "				 "
//	+ "				union "
//	+ "				 "
//	+ "				 "
//	+ "				select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,alloc.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//	+ "	est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
//	+ "				left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
//	+ "				left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
//	+ "	 ) "
//	+ "	  "
//	+ "	, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
//	+ "	 "
//	+ "	 "
//	+ "	select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt,company_code from b "
//	+ "	where vessel_code<>'' and (voyage_code,account_head) in ( select * from c)";

	//abs(credit) >0 and
/*public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH= ""
		+ "with est as ( "
		+ "select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr,company_code  from general_ledger where  "
		+ "			sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null "
		+ "			 "
		+ "			group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code, voyage_code	,account_head ) 	, "
		+ "			 "
		+ "			alloc as (select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(debit,0)) dr,company_code  from general_ledger where  "
		+ "			sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code,voyage_code,account_head ) "
		+ "			 "
		+ "			, b as( "
		+ "			 "
		+ "			select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,est.company_code from est "
		+ "			left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
		+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
		+ "						left join account_head_master ahm on ahm.acct_head_code = est.account_head "
		+ "						left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
		+ "						 "
		+ "						union "
		+ "						 "
		+ "			select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
		+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
		+ "						left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
		+ "						left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0  	 ) "	
		+ "			, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
		+ "				select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt as sailingdt,company_code from b 	where vessel_code<>'' and (voyage_code,account_head) in ( select * from c)";*/
	
	/*public static final String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH(DisbursementInvoiceBean invoiceBean, String whereCond) {
		
		String sql = "with est as ( "
				+ "select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr,company_code  from general_ledger where  "
				+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' " + "			 "
				+ "			group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code, voyage_code	,account_head ) 	, "
				+ "			 "
				+ "			alloc as (select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(debit,0)) dr,company_code  from general_ledger where  "
				+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' "
				+ "         group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code,voyage_code,account_head ) "
				+ "			 " + "			, b as( " + "			 "
				+ "			select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,est.company_code from est "
				+ "			left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "						left join account_head_master ahm on ahm.acct_head_code = est.account_head "
				+ "						left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
				+ "						 " + "						union " + "						 "
				+ "			select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "						left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
				+ "						left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0  	 ) "
				+ "			, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
				+ "				select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,"
				+ " account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt as sailingdt,company_code from b 	"
				+ " where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) " + whereCond + " order by vessel_code,voyage_code,account_head,4 ";

		return sql;
		
	}*/
	
public static final String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH(DisbursementInvoiceBean invoiceBean, String whereCond) {
		
		String sql = "with est as ( "
				+ "select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr,company_code  from general_ledger where  "
				+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' " + "			 "
				+ "			group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code, voyage_code	,account_head ) 	, "
				+ "			 "
				+ "			alloc as (select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(debit,0)) dr,company_code  from general_ledger where  "
				+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' "
				+ "         group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code,voyage_code,account_head ) "
				+ "			 " + "			, b as( " + "			 "
				+ "			select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(dr,0)-coalesce(cr,0) as journal_credit,est.ledger_dt,est.company_code from est "
				+ "			left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "						left join account_head_master ahm on ahm.acct_head_code = est.account_head "
				+ "						left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(dr,0)-coalesce(cr,0)) > 0 "
				+ "						 " + "						union " + "						 "
				+ "			select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(dr,0)-coalesce(cr,0) as journal_credit,est.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "						left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
				+ "						left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(dr,0)-coalesce(cr,0)) > 0  	 ) "
				+ "			, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
				+ "				select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,"
				+ " account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt as sailingdt,company_code from b 	"
				+ " where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) " + whereCond + " order by vessel_code,voyage_code,account_head,4 ";

		return sql;
		
	}

public static final String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH1(DisbursementInvoiceBean invoiceBean, String whereCond2) {
	
	String sql = "with est as ( "
			+ "select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr,company_code  from general_ledger where  "
			+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' and account_head = '" + invoiceBean.getAccountHeadCode() + "' " + "			 "
			+ "			group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code, voyage_code	,account_head ) 	, "
			+ "			 "
			+ "			alloc as (select vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end as port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(debit,0)) dr,company_code  from general_ledger where  "
			+ "			sub_group_code = substring(account_head,0,5) and voyage_code <> '' and voyage_code is not null and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy') and company_code = '" + invoiceBean.getCompanyCode() + "' and account_head = '" + invoiceBean.getAccountHeadCode() + "' "
			+ "         group by vessel_code,voyage_code,port_code, case when null_or_empty(port_seq) then (select distinct port_sequence::varchar from voyage_port where voyage_id = voyage_code and from_port_id = port_code and is_next_voyage <> 'Y' limit 1) else port_seq end,account_head,company_code order by vessel_code,voyage_code,account_head ) "
			+ "			 " + "			, b as( " + "			 "
			+ "			select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(dr,0)-coalesce(cr,0) as journal_credit,est.ledger_dt,est.company_code from est "
			+ "			left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
			+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
			+ "						left join account_head_master ahm on ahm.acct_head_code = est.account_head "
			+ "						left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(dr,0)-coalesce(cr,0)) > 0 "
			+ "						 " + "						union " + "						 "
			+ "			select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(dr,0)-coalesce(cr,0) as journal_credit,est.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
			+ "			est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
			+ "						left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
			+ "						left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(dr,0)-coalesce(cr,0)) > 0  	 ) "
			+ "			, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
			+ "				select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,"
			+ " account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt as sailingdt,company_code from b 	"
			+ " where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) " + whereCond2 + "  order by vessel_code,voyage_code,account_head,4 ";

	return sql;
	
}

	public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE ="with est as ( "
			+ "select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(credit,0)) cr from general_ledger where account_head = '20050005' and abs(credit) >0 and sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,account_head,port_code, port_seq order by vessel_code,voyage_code,account_head,port_code, port_seq ), "
			+ " "
			+ " "
			+ "alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,voyage_code,account_head ), "
			+ " "
			+ "pending as ( "
			+ "select est.vessel_code,est.voyage_code,est.port_code,est.port_seq,est.account_head, coalesce(dr,0)-coalesce(cr,0) estd from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and est.port_code = alloc.port_code and est.port_seq = alloc.port_seq where abs(coalesce(dr,0)-coalesce(cr,0)) > 0 order by vessel_code,voyage_code,account_head), "
			+ " "
			+ "b as ( "
			+ "select vessel_code,voyage_code ,port_sequence,port_code ,account_head,acct_head_name ,charge_type, case when coalesce(charge_type, '') <> '' then case when abs(coalesce(bc_amount,0) + coalesce(tax,0)) < abs(estd) then coalesce(bc_amount,0) + coalesce(tax,0) else 0 end else estd end as journal_credit from pending pn left join port_tariff_charge_amount pt on pn.voyage_code = voyage and pn.port_code = port and pn.port_seq = port_sequence :: text "
			+ "left join account_head_master ahm on ahm.acct_head_code = account_head  where coalesce(is_approved ,false) = false and coalesce(charge_type, '') <> '' order by vessel_code,voyage_code,port_sequence,charge_type,account_head) "
			+ " "
			+ "select coalesce(vessel_code,'') journalVessel,coalesce(voyage_code,'') journalVoyage,account_head accountHeadCode,case when coalesce(port_sequence,'0') <> '0' and coalesce(port_sequence,'0')::text <> '' then concat(port_sequence,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,acct_head_name accountHeadName,coalesce(charge_type,'') as chargeType, journal_credit from b where 1=1 and abs(journal_credit) > 0 ";
	
	
	public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH = "with est as ( select vessel_code,voyage_code,port_code, port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr from general_ledger \r\n"
			+ "where account_head = '20050005' and abs(credit) >0 and sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null \r\n"
			+ "group by vessel_code,voyage_code,account_head,port_code, port_seq order by vessel_code,voyage_code,account_head,port_code, port_seq ),   \r\n"
			+ "\r\n"
			+ "alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and \r\n"
			+ "sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head \r\n"
			+ "order by vessel_code,voyage_code,account_head ), \r\n"
			+ "\r\n"
			+ "pending as ( select est.ledger_dt,est.vessel_code,est.voyage_code,est.port_code,est.port_seq,est.account_head, \r\n"
			+ "coalesce(dr,0)-coalesce(cr,0) estd from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code \r\n"
			+ "and est.account_head = alloc.account_head and est.port_code = alloc.port_code and est.port_seq = alloc.port_seq where abs(coalesce(dr,0)-coalesce(cr,0)) > 0 \r\n"
			+ "order by vessel_code,voyage_code,account_head),  \r\n"
			+ "\r\n"
			+ "b as ( select ledger_dt,vessel_code,voyage_code ,port_sequence,port_code ,account_head,acct_head_name ,charge_type, \r\n"
			+ "case when coalesce(charge_type, '') <> '' then case when abs(coalesce(bc_amount,0) + coalesce(tax,0)) < abs(estd) \r\n"
			+ "then coalesce(bc_amount,0) + coalesce(tax,0) else 0 end else estd end as journal_credit from pending pn \r\n"
			+ "left join port_tariff_charge_amount pt on pn.voyage_code = voyage and pn.port_code = port and pn.port_seq = port_sequence :: text \r\n"
			+ "left join account_head_master ahm on ahm.acct_head_code = account_head  where coalesce(is_approved ,false) = false and coalesce(charge_type, '') <> '' \r\n"
			+ "order by vessel_code,voyage_code,port_sequence,charge_type,account_head)  \r\n"
			+ "\r\n"
			+ "select ledger_dt,coalesce(vessel_code,'') journalVessel,coalesce(voyage_code,'') \r\n"
			+ "journalVoyage,account_head accountHeadCode,case when coalesce(port_sequence,'0') <> '0' and coalesce(port_sequence,'0')::text <> '' \r\n"
			+ "then concat(port_sequence,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,acct_head_name accountHeadName,\r\n"
			+ "coalesce(charge_type,'') as chargeType, journal_credit from b where 1=1 and abs(journal_credit) > 0  ";
	
	public static final String GET_DIS_ALLOC_STATUS_REJECT="select count(*) from disbursement_accounting_dtl dtl join DISBURSEMENT_ACCOUNTING_HDR hdr on dtl.disbursement_code=hdr.disbursement_code "
			+" where hdr.SUPPLIER_CODE=? and dtl.VOYAGE=? "  
			+" and dtl.port_sequence||'-'||dtl.port=? and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? " 
			+" and (dtl.status='R') ";


	public static final String checkPDA = "select count(*) from port_tariff_charge_amount where pia_no = ?";
	

	public static final String APROVE_PORT_CHARGE_TYPE="UPDATE public.port_tariff_charge_amount SET is_approved=?,pia_no=?  WHERE pia_no=?";

	public static final String INSERT_INTER_COMP_ENTR = "select * from ins_inter_company_entries_for_pia(?)";
	
	public static final String DA_CODE = "select DH.disbursement_code from DISBURSEMENT_ACCOUNTING_HDR DH inner join DISBURSEMENT_ACCOUNTING_DTL DD on DH.DISBURSEMENT_CODE=DD.DISBURSEMENT_CODE "
			+ "where SUPPLIER_CODE=? AND VOYAGE_ID=? AND PORT_ID=? AND DH.PORT_SEQUENCE=? "
			+ "and to_char(to_date(month::text,'mm'),'MON')||'-'|| year=? AND (DD.STATUS is null or DD.STATUS='' or DD.STATUS='PA') limit 1";

	public static final String GET_ACTUAL_EST_AMT_Calc = "select -COALESCE(SUM(CHARGES),0) as CHARGES  from ( "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where ( PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
			+ "			union "
			+ "			 "
			+ "			select COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join "
			+ "			voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
			+ "			and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";

	public static final String getMDAno = "select mda_no from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?";
	
	public static String GET_DISBURSEMENT_INVOICE_ALL_LIST= "with vpadraft as ("
			+ "(select distinct trim(description) description,max(invoice_no)invoice_no from voyage_provi_alloc_draft group by trim(description)) "
			+ "),draft as	( "
			+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,"
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,"
			+ "d.exchange_rate exgRate,d.description description,d.supplier supplier,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,"
			+ "d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,d.created_dt,get_empname(d.created_by) as createdBy,"
			+ "get_empname(d.approved_by) as approvedBy,''::text as pda from 	voyage_provi_alloc_draft d "
			+ "	left join vendor_master vm on vm.acct_head_code = d.supplier "
			+ " left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ "	where is_approved='D' and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?)"
			+ "	)	,draftapproved as	( "
			+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo, "
			+ "	to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,"
			+ "	d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,"
			+ "	COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,"
			+ "	d.company_code company,d.created_dt , get_empname(vdh.created_by) as createdBy,get_empname(d.approved_by) as approvedBy,"
			+ " vpad.invoice_no as pda from VOYAGE_PROVI_ALLOC d "
			+ " left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ " left join voyage_provi_alloc_dtl vd on d.invoice_no = vd.ia_no "
			+ "	join voyage_provi_alloc_draft vdh on d.partyinvoice_no=vdh.partyinvoice_no and	d.supplier = vdh.supplier and d.due_dt::date=vdh.due_dt::date "
			+ " left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
			+ " where d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ? )	"
			+ "),approved as	( "
			+ " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.JOURNAL_NO as jvNo,d.purchase_no purchaseNo,"
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,"
			+ "d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, "
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company,"
			+ "d.created_dt , get_empname(d.created_by) as createdBy,get_empname(d.approved_by) as approvedBy,vpad.invoice_no as pda "
			+ " from VOYAGE_PROVI_ALLOC d  left join vendor_master vm on vm.acct_head_code = d.supplier "
			+ "	left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ " left join vpadraft as vpad on trim(vpad.description)=trim(d.description) "
			+ " where d.invoice_no not in (select puchaseInvoiceNo from draftapproved) "
			+ " and d.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0403' and user_id = ?) "
			+ "),res as("
			+ "	select * from draft union select * from draftapproved union select * from approved "
			+ ")	select distinct * from res order by created_dt desc ";
	
	/*public static final String OTHER_COST_CALCULATION = "select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as bcAmountOpr from GENERAL_LEDGER "
			+ "where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') "
			+ "and  ACCOUNT_HEAD = ? and VOYAGE_CODE = ? AND PORT_CODE = ? and  PORT_SEQ = ?::varchar";*/
	
	public static final String OTHER_COST_CALCULATION = " select * from get_other_cost_calculation(?,?,?,?) ";

	public static final String INSERT_FILES = "insert into vpa_files(pia_no,file_name,file_path) values(?,?,?)";

	public static final String GET_FILES_COUNT = "select count(*) from vpa_files where pia_no = ?";

	public static final String GET_FILES = "select pia_no as piaNo, file_name as filename, file_path as filePath from vpa_files where pia_no = ?";

	public static final String GET_PDA_COUNT_IN_PIA = "select count(draft_no) from voyage_provi_alloc where invoice_no = ? and null_or_empty(draft_no) = false";

	public static final String GET_PDA_NO_IN_PIA = "select draft_no from voyage_provi_alloc where invoice_no = ? limit 1";

	public static final String DELETE_PDA_DTL = "delete from voyage_provi_alloc_dtl_draft where ia_no = ? ";

	public static final String DELETE_PDA_HDR = "delete from voyage_provi_alloc_draft where invoice_no = ?";

	public static final String GET_LEDGER_CNT = "select count(*) from general_ledger where particulars = ?";

	public static final String DELETE_PDA_LEDGER = "delete from general_ledger where particulars = ?";
	
	public static String GET_PORT_LIST = " select distinct from_port_id as port_code,from_port_id as port_name from voyage_port where voyage_id = ? ";

	// public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_PORT =
		//
//							"with est as ( select vessel_code,voyage_code,port_code, port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr from general_ledger where abs(credit) >0 and sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,       voyage_code	,account_head ) "
//									+ ", alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head order by vessel_code,voyage_code,account_head ) "
//									+ ", b as( "
//									+ "			select est.ledger_dt,est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//									+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq " + "			left join account_head_master ahm on ahm.acct_head_code = est.account_head "
//									+ "			left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 " + "			union "
//									+ "			select est.ledger_dt,alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0)-coalesce(dr,0) journal_credit from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
//									+ "est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
//									+ "			left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
//									+ "			left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 " + " ) "
//									+ ", c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
//									+ "select ledger_dt,vessel_code,vessel_name journalVessel,voyage_code journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head accountHeadCode,acct_head_name accountHeadName, journal_credit from b "
//									+ "where vessel_code<>'' and (voyage_code,account_head) in ( select * from c) and port_code in (?) ";

		// public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_PORT =
		// "select vessel_code,vessel_name as journalVessel,voyage_code as
		// journalVoyage,port_code as portSequence,account_head as
		// accountHeadCode,acct_head_name as accountHeadName,cr,dr,journal_credit as
		// journalCredit,ledger_dt,company_code as companycode from
		// GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST ";

		public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_PORT = ""
				+ "with est as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(credit,0)) cr,ledger_dt,company_code from general_ledger where abs(credit) >0 and sub_group_code ='2005' and 	voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head,ledger_dt,company_code order by vessel_code,       voyage_code	,account_head ) "
				+ "	, alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr,ledger_dt,company_code from general_ledger where abs(debit) >0 and sub_group_code ='2005' and 		voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head,ledger_dt,company_code order by vessel_code,voyage_code,account_head ) "
				+ "	 " + "	, b as( "
				+ "				select est.vessel_code,vm.vessel_name ,est.voyage_code,est.port_code, est.port_seq ,est.account_head,ahm.acct_head_name,coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,est.ledger_dt,est.company_code from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "	est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "				left join account_head_master ahm on ahm.acct_head_code = est.account_head "
				+ "				left join vessel_master vm on vm.vessel_code = est.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
				+ "				 " + "				 " + "				union " + "				 " + "				 "
				+ "				select alloc.vessel_code,vm.vessel_name ,alloc.voyage_code,alloc.port_code, alloc.port_seq ,alloc.account_head,ahm.acct_head_name, coalesce(cr,0) as cr, coalesce(dr,0) as dr, coalesce(cr,0)-coalesce(dr,0) as journal_credit,alloc.ledger_dt,alloc.company_code  from alloc left join est on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code and est.account_head = alloc.account_head and "
				+ "	est.port_code = alloc.port_code and est.port_seq = alloc.port_seq "
				+ "				left join account_head_master ahm on ahm.acct_head_code = alloc.account_head "
				+ "				left join vessel_master vm on vm.vessel_code = alloc.vessel_code where abs(coalesce(cr,0)-coalesce(dr,0)) > 0 "
				+ "	 ) " + "	  "
				+ "	, c as( select voyage_code ,account_head from b group by voyage_code ,account_head having abs(sum(coalesce(journal_credit,0))) > 0) "
				+ "	 " + "	 "
				+ "	select vessel_code,vessel_name as journalVessel,voyage_code as journalVoyage,case when coalesce(port_seq,'0') <> '0' and coalesce(port_seq,'0') <> '' then concat(port_seq,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,account_head as accountHeadCode,acct_head_name as  accountHeadName,cr,dr, journal_credit as journalCredit,ledger_dt,company_code from b "
				+ "	where vessel_code<>'' and (voyage_code,account_head) in ( select * from c)";
	
	public static String GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH_PORT = "with est as ( select vessel_code,voyage_code,port_code, port_seq,account_head,MAX(ledger_dt) as ledger_dt,sum(coalesce(credit,0)) cr from general_ledger \r\n"
			+ "where account_head = '20050005' and abs(credit) >0 and sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null \r\n"
			+ "group by vessel_code,voyage_code,account_head,port_code, port_seq order by vessel_code,voyage_code,account_head,port_code, port_seq ),   \r\n" + "\r\n"
			+ "alloc as (select vessel_code,voyage_code,port_code, port_seq,account_head,sum(coalesce(debit,0)) dr from general_ledger where abs(debit) >0 and \r\n"
			+ "sub_group_code ='2005' and voyage_code <> '' and voyage_code is not null group by vessel_code,voyage_code,port_code, port_seq,account_head \r\n"
			+ "order by vessel_code,voyage_code,account_head ), \r\n" + "\r\n"
			+ "pending as ( select est.ledger_dt,est.vessel_code,est.voyage_code,est.port_code,est.port_seq,est.account_head, \r\n"
			+ "coalesce(dr,0)-coalesce(cr,0) estd from est left join alloc on est.vessel_code = alloc.vessel_code and est.voyage_code = alloc.voyage_code \r\n"
			+ "and est.account_head = alloc.account_head and est.port_code = alloc.port_code and est.port_seq = alloc.port_seq where abs(coalesce(dr,0)-coalesce(cr,0)) > 0 \r\n"
			+ "order by vessel_code,voyage_code,account_head),  \r\n" + "\r\n"
			+ "b as ( select ledger_dt,vessel_code,voyage_code ,port_sequence,port_code ,account_head,acct_head_name ,charge_type, \r\n"
			+ "case when coalesce(charge_type, '') <> '' then case when abs(coalesce(bc_amount,0) + coalesce(tax,0)) < abs(estd) \r\n"
			+ "then coalesce(bc_amount,0) + coalesce(tax,0) else 0 end else estd end as journal_credit from pending pn \r\n"
			+ "left join port_tariff_charge_amount pt on pn.voyage_code = voyage and pn.port_code = port and pn.port_seq = port_sequence :: text \r\n"
			+ "left join account_head_master ahm on ahm.acct_head_code = account_head  where coalesce(is_approved ,false) = false and coalesce(charge_type, '') <> '' \r\n"
			+ "order by vessel_code,voyage_code,port_sequence,charge_type,account_head)  \r\n" + "\r\n"
			+ "select ledger_dt,coalesce(vessel_code,'') journalVessel,coalesce(voyage_code,'') \r\n"
			+ "journalVoyage,account_head accountHeadCode,case when coalesce(port_sequence,'0') <> '0' and coalesce(port_sequence,'0')::text <> '' \r\n"
			+ "then concat(port_sequence,'-', coalesce(port_code,'')) else coalesce(port_code,'') end as portSequence,acct_head_name accountHeadName,\r\n"
			+ "coalesce(charge_type,'') as chargeType, journal_credit from b where 1=1 and abs(journal_credit) > 0 and port_code in (?) ";

	public static String GET_EST_AMT_TS_THC ="select COALESCE(SUM(CHARGES),0) as CHARGES  from ( "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where (PARTICULARS like '%JVPR%' or PARTICULARS like 'MPIA%' or PARTICULARS like 'MPIN%' or PARTICULARS like '%PIA%' or PARTICULARS like '%PIN%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
			+ "			 "
			+ "			union "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_SEQ=? "
			+ " "
			+ "			union "
			+ " "
			+ "			select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "			where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD=? "
			+ "			and VOYAGE_CODE=? AND PORT_CODE=?  and   ( PORT_SEQ is null or PORT_SEQ='') "
			+ "		 "
			+ "			union "
			+ "			 "
			+ "			select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join "
			+ "			voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
			+ "			and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' and  invoice_no is distinct from ? ) aa";
	
	//public static String GET_EST_AMT_TS_THC ="select CHARGES from da_ts_thc_vpaCost(?,?,?,?,?)";
	
	public static final String GET_PORT_TARIFF_CNT = " select count(*) from port_tariff_charge_amount where pia_no = ? ";
	
	public static final String GET_AGENCY_TARIFF_CNT = " select count(*) from agency_tariff_charge_amount where pia_no = ? ";
	
	public static String UPDATE_PORT_TARIFF = " update port_tariff_charge_amount set draft = null, pia_no = null  where pia_no = ? ";
	
	public static String UPDATE_AGENCY_TARIFF = " update agency_tariff_charge_amount set draft = null , pia_no = null  where pia_no = ? ";
	
	public static final String GET_OTHER_EXPENSES_TARIFF_CNT = " select count(*) from other_expenses_charge_amount where pia_no = ? ";
	
	public static final String GET_THC_EXPENSES_TARIFF_CNT = " select count(*) from thc_expenses_charge_amount where pia_no = ? ";
	
	public static String UPDATE_OTHER_EXPENSES_TARIFF = " update other_expenses_charge_amount set draft = null, pia_no = null  where pia_no = ? ";
	
	public static String UPDATE_THC_EXPENSES_TARIFF = " update thc_expenses_charge_amount set draft = null, pia_no = null  where pia_no = ? ";
	
	public static final String GET_DA_PDA_DS_CNT = " select count(*) from voyage_provi_alloc_draft vp inner join voyage_provi_alloc_dtl_draft vpd on vp.invoice_no = vpd.ia_no where ia_no = ? and description ilike 'DA Approval(DC%' ";
	
	public static final String GET_VOYAGE_FOR_PDA = " select distinct voyage from voyage_provi_alloc_dtl_draft where ia_no = ? limit 1 ";
	
	public static final String GET_PORT_FOR_PDA = " select distinct port from voyage_provi_alloc_dtl_draft where ia_no = ? limit 1 ";
	
	public static final String GET_PORTSEQ_FOR_PDA = " select distinct port_sequence::varchar from voyage_provi_alloc_dtl_draft where ia_no = ? limit 1 ";
	
	public static String UPDATE_DA_STATUS_PDA = " update disbursement_accounting_dtl set status = '' where voyage = ? and port = ? and port_sequence = ? and status = 'DS' ";
	
	public static final String GET_DA_PDA_DS_CNT_UPDATE = " select count(*) from disbursement_accounting_dtl where voyage = ? and port = ? and port_sequence = ? and status = 'DS' ";
	
	public static final String GET_DISBURSEMENT_NO = " select distinct disbursement_code from disbursement_accounting_hdr where voyage_id = ? and port_id = ? and port_sequence = ? limit 1 ";

	public static final String getDocumentCount = " select count(*) from disbursement_files where disbursement_no = ? ";

	public static final String GET_DOCUMENT_LIST = " select disbursement_no,file_name,file_path from disbursement_files where disbursement_no = ? ";

	public static final String getChargesListTSTHCFunc = "select * from da_ts_thc_detail(?,?,?)";
	
	public static final String get_tally_edi = " select coalesce(totaltues,'0') as bcAmountOpr from da_tally_edi(?,?,?) ";
	
    public static final String GET_VPA_ATTACHMENT_CNT = " select count(*) from vpa_files where pia_no = ? ";
	
	public static final String DELETE_VPA_ATTACHMENT_FILES = " delete from vpa_files where pia_no = ? ";
	
    public static final String GET_DRAFT_COUNT_FOR_DELETED_PIA = " select count(*) from voyage_provi_alloc where invoice_no = ? and null_or_empty(draft_no) = false ";
	
	public static final String GET_DRAFT_NO_FOR_DELETED_PIA = " select draft_no from voyage_provi_alloc where invoice_no = ? ";
	
	public static String UPDATE_DRAFT_STATUS = " update voyage_provi_alloc_draft set is_approved = 'D' where invoice_no = ? ";
	
	public static final String THC_EXPENSES_NEW = " select round(coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)),0) , 2) as bcAmountOpr from cal_thc_cost_optz(?,?,?::text) ";
	
	public static final String GET_PORT_CHANGE_CHARGE_COST = " select round(port_change_charge_amount,2) as bcAmountOpr from port_change_charge_counts_da(?,?,?) ";
	
	public static final String GET_STATE_AGENT_EMPTY_MONITORING_COST = " select round(state_agent_empty_monitoring_amount,2) as bcAmountOpr from state_agent_empty_monitoring_counts_da(?,?,?,?) ";
	
	public static final String GET_ITT_CHARGES_COST = " select round(totaltues,2) as bcAmountOpr from itt_total_counts(?,?,?) ";
	
	public static final String GET_LASHING_UNLASHING_COST = " select round(lash_unlash_moves,2) as bcAmountOpr from lash_unlash_total_counts_da(?,?,?) ";
	
	public static final String GET_DARDANELLES_COST = " select round(dardanelles_amount,2) as bcAmountOpr from dardanelles_counts_da(?,?,?) ";
	
	public static final String GET_Charge_Type ="select distinct charge_type as chargeType from other_expenses_charge_amount";
	
    public static String UPDATE_PORT_TARIFF_PIA = " update port_tariff_charge_amount set is_approved = null, draft = null, pia_no = null  where pia_no = ? ";
	
	public static String UPDATE_AGENCY_TARIFF_PIA = " update agency_tariff_charge_amount set is_approved = null, draft = null , pia_no = null  where pia_no = ? ";
	
    public static String UPDATE_OTHER_EXPENSES_TARIFF_PIA = " update other_expenses_charge_amount set is_approved = null, draft = null, pia_no = null  where pia_no = ? ";
	
	public static String UPDATE_THC_EXPENSES_TARIFF_PIA = " update thc_expenses_charge_amount set is_approved = null, draft = null, pia_no = null  where pia_no = ? ";
	
	public static String GET_OTHER_COST_TERMINAL="SELECT slno, voyage, port, port_sequence::int, charge_type as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, \r\n" + 
			"COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,\r\n" + 
			"case when is_approved is true then 'Approved' \r\n" + 
			"else '' end as status FROM public.other_expenses_charge_amount where voyage=? and port_sequence=? and bc_amount>0 and charge_type in ('Terminal Stevedore') \r\n" + 
			"union\r\n" + 
			"SELECT sl_no as slno, journal_voyage, port, port_sequence::int, Journal_no as chargeType,round(COALESCE(journal_creditusd,0),2) bcAmount, \r\n" + 
			"COALESCE(journal_creditusd,0) tcAmount,0 as tax,'' draft,'' as piaNo,\r\n" + 
			"'' as status FROM public.journalvoucher_dtl where journal_voyage  =? and  port_sequence=?::varchar and journal_account_head = '20050002'  and (Journal_no not like '%MJVPR%' )\r\n" + 
			"order by slno";
	
	public static String GET_OTHER_COST_THLCH="SELECT slno, voyage, port, other_expenses_charge_amount.port_sequence::int, charge_type as chargeType,round(COALESCE(bc_amount,0),2) bcAmount, \r\n" + 
			"COALESCE(tc_amount,0) tcAmount,COALESCE(tax,0) as tax,draft,pia_no as piaNo,\r\n" + 
			"case when is_approved is true then 'Approved' \r\n" + 
			"else '' end as status, departure_des_detail.remarks as remarks FROM public.other_expenses_charge_amount left join vessel_departure_hdr on vessel_departure_hdr.voyage_no  = other_expenses_charge_amount.voyage " + 
			"and vessel_departure_hdr.port_id = other_expenses_charge_amount.port and vessel_departure_hdr.port_sequence::int = other_expenses_charge_amount.port_sequence " + 
			"left join departure_des_detail on departure_des_detail.departure_id = vessel_departure_hdr.departure_id and departure_des_detail.description = other_expenses_charge_amount.charge_type where voyage=? and other_expenses_charge_amount.port_sequence=? and bc_amount>0 and charge_type not in ('Terminal Stevedore','ITT CHARGES','ITT COST(Budgeted)') \r\n" + 
			"union\r\n" + 
			"SELECT sl_no as slno, journal_voyage, port, port_sequence::int, Journal_no as chargeType,round(COALESCE(journal_creditusd,0),2) bcAmount, \r\n" + 
			"COALESCE(journal_creditusd,0) tcAmount,0 as tax,'' draft,'' as piaNo,\r\n" + 
			"'' as status,journal_narration as remarks FROM public.journalvoucher_dtl where journal_voyage  =? and  port_sequence=?::varchar and journal_account_head = '20050002'  and (Journal_no not like '%MJVPR%' )\r\n" + 
			"order by slno";
	
	public static final String GET_PORT_CHANGE_CHARGE_APPLICABLE_PORTS = " select port from port_change_charge_applicable_ports ";


	public static final String get_Tariff_FileList = "select file_name as filename,agencyTariffId agencyTariffId from agency_tariff_files where agencyTariffId= ?";

	public static final String GET_agency_tariff_id = "SELECT max(agency_tariff_id)  as agency_tariff_id FROM agency_tariff WHERE name_of_agent = ?";

	public static final String getJV = "select coalesce(df_pur_jv_number,'') jvno from df_purchase_excess_jv_posted dpejp where df_pur_quot = ?  and supplier = ? and voyage = ?";
	
	public static final String sGetVoyageList = " select string_agg(voyage_id,',') as voyageCode from voyage where sector_id in ('SMILE','CCG SERVICE') ";
	
	public static final String GET_FREIGHT_TAX_AMOUNT_DA = " select * from fn_freight_tax_amount_da(?) ";
	
	public static final String GET_EST_JV_AMT_PORT = ""
			+ "select COALESCE((SUM(coalesce(CREDIT,0)) - sum(coalesce(DEBIT,0))),0.0) as CHARGES from GENERAL_LEDGER "
			+ "where PARTICULARS like '%JV%' and PARTICULARS not in (select distinct PARTICULARS from GENERAL_LEDGER where PARTICULARS like '%JVPR%') and  ACCOUNT_HEAD='20050005' "
			+ "and VOYAGE_CODE=? AND PORT_CODE in (select distinct from_port_id from voyage_port vp where voyage_id =? and port_sequence =?) and ( PORT_SEQ is null or PORT_SEQ='')";

	public static String GET_PORT_LIST1 = " select distinct from_port_id as port_code,from_port_id as port_name from voyage_port";
	
	public static String GET_JVPR_COUNT_CHECK = " select count(*) from general_ledger where account_head = ? and voyage_code = ? and port_code = ? and port_seq = ? and particulars ilike '%JVPR%' ";
	
	public static String GET_PIA_COUNT_CHECK = " select count(*) from general_ledger where account_head = ? and voyage_code = ? and port_code = ? and port_seq = ? and particulars ilike '%PIA%' ";
	
	public static String GET_PROVISION_STATUS = " select * from get_provision_flag_status(?,?,?,?) ";
	
	public static final String UPDATE_TRADE_FLAG_TRANSACTION = " update voyage_provi_alloc set trade_flag = true where invoice_no = ? ";
	
	public static final String UPDATE_TRADE_FLAG_LEDGER = " update general_ledger set trade_flag = true where particulars = ? ";

	public static final String GET_OPENING_BALANCE_BC_WITHOUT_ACC = "select openingbalancebc as openingBalance from fn_general_ledger(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'))";

	public static final String GET_OPENING_BALANCE_BC = "select openingbalancebc as openingBalance from fn_general_ledger(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY')) where acct_head_code =?";
	
	public static String GET_PORT_CODE = " select from_port_id from voyage_port where voyage_id = ? and port_sequence = ? limit 1";
	
	public static String GET_PORT_CHARGE_COUNT_CHECK = " select count(*) from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? and null_or_empty(pia_no) = true ";
	
	public static String GET_PORT_CHARGE = " select COALESCE(bc_amount,0) from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? and null_or_empty(pia_no) = true ";
	
	public static String GET_AGENCY_CHARGE_COUNT_CHECK = " select count(*) from agency_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? and null_or_empty(pia_no) = true ";
	
	public static String GET_AGENCY_CHARGE = " select COALESCE(bc_amount,0) from agency_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? and null_or_empty(pia_no) = true ";
	
	public static String GET_ESTIMATES_APPROVE_COUNT = " select count(*) from estimates_dtl where costtype = 'Agency Monitoring Fee' and null_or_empty(journal_no) = false and voyage_code = ? and port = ? and port_sequence = ? ";
	
	public static final String WPR_DISABLED_ACCOUNT_HEADS = "select acct_head_code from account_head_master where subgroup_acct_code like '50%' and acct_head_for = 'P' and acct_head_status = 'Y'";
	
	public static final String GET_BREAKUP_DETAILS = "select voyage, port, port_sequence as portSeq from port_tariff_charge_amount ptca where slno = ?";

	public static final String CHECK_IF_VOYAGE_EXIST = "select count(*) > 0 from voyage_provi_alloc_dtl vpad where vpad.voyage = ? and vpad.port = ? and vpad.port_sequence = ? and vpad.ia_no = ?";
	
	public static final String GET_FILE_PATH = "select coalesce((select file_path from vpa_files vf where pia_no = ? limit 1), null)";
	
	public static final String CR_REPORT_CHARGE_LIST = "select acct_head_code as accountHeadCode, acct_head_name as accountHeadName from account_head_master ahm where ahm.acct_head_code in ('20050001', '20050005', '20050017') and (? = '' OR ahm.acct_head_code = ?)";
	
	public static final String CR_REPORT_CHARGE_LIST_SCHEDULER = "select acct_head_code as accountHeadCode, acct_head_name as accountHeadName from account_head_master ahm where ahm.acct_head_code in ('20050001', '20050005') and (? = '' OR ahm.acct_head_code = ?)";
}
