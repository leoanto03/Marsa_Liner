package com.feedertech.reports.finance.corgCustomerWise;

public class CorgCustomerWiseQueryUtil {

	public static final String MLO_LIST = "select acct_head_code as id,acct_head_code|| ' - ' || mlo_name as text from mlo_master";

	public static final String PAYER_LIST = "select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME as text from payer_master where payer_code in ( select distinct payer_id from mlo_master_dtl where mlo_code = (select mlo_code from mlo_master where acct_head_code = ?))";

	public static final String GET_CORG_LIST = "select YR as year, wk as week, coalesce(TTL,0.0) as totalAmount, "
			+ "coalesce(CO30,0.0) as CO30,coalesce(CO30_PER,0.0) as CO30PER, "
			+ "coalesce(CO30PLUS,0.0) as CO30to45,coalesce(CO30PLUS_PER,0.0) as CO30to45Per, "
			+ "coalesce(CO45,0.0)  as CO45to60, coalesce(CO45_PER,0.0) as CO45to60Per, "
			+ "coalesce(CO60,0.0)  as CO60Plus, "
			+ "coalesce(CO60_PER,0.0) as CO60PlusPer,coalesce(remittance,0.0) as remittance,coalesce(payment_days,0.0) as payment,"
			+ " coalesce(invoice,0.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card(?,?,?) WHERE YR is not null  order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";

	public static final String GET_CORG_MLO = "select yr as year,wk as week,coalesce(ttl,0.0) as totalAmount, "
			+ "coalesce(CO30,0.0) as CO30,    coalesce(CO30PLUS,0.0) as CO30to45,   coalesce(CO45,0.0)  as CO45to60, coalesce(CO60,0.0)  as CO60Plus, "
			+ "coalesce(remittance,0.0) as remittance,coalesce(advance,0.0) as advance, coalesce(adjusted_advance,0.0) as adjusted_advance, "
			+ "   coalesce(payment_days,0.0) as payment, "
			+ "    coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card_mlo(?, ?, ?, ?) order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";

	public static final String GET_CORG_PAYER = "select YR as year, wk as week, coalesce(TTL,0.0) as totalAmount,  " + "coalesce(CO30,0.0) as CO30, "
			+ "coalesce(CO30PLUS,0.0) as CO30to45,  " + "coalesce(CO45,0.0)  as CO45to60,  " + "coalesce(CO60,0.0)  as CO60Plus,    " + "coalesce(remittance,0.0) as remittance,"
			+ "coalesce(advance,0.0) as advance, coalesce(adjusted_advance,0.0) as adjusted_advance," + "coalesce(payment_days,0.0) as payment,  "
			+ "coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card_payer(?, ?, ?, ?)  order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";

	public static final String CONSOLIDATED_VIEW = "select yr as year,wk as week,coalesce(TTL,0.0) as totalAmount,coalesce(CO30,0.0) as CO30, "
			+ "coalesce(CO30PLUS,0.0) as CO30to45,coalesce(CO45,0.0)  as CO45to60, coalesce(CO60,0.0)  as CO60Plus, "
			+ "coalesce(remittance_others,0.0) as remittance,coalesce(remittance_perma,0.0) as remittancePerma, "
			+ "coalesce(remittance_merlin,0.0) as remittanceMerlin,coalesce(advance,0.0) as advance,coalesce(adjusted_advance,0.0) as adjusted_advance, "
			+ "coalesce(payment_days,0.0) as payment,coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly "
			+ " from vw_customer_card_consolidated(?, ?,?)  order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";

	public static final String VIEW_SUPPLIER_CARD = "select yr as year,wk as week,coalesce(ttl,0.0) as totalAmount,coalesce(CO30,0.0) as CO30,coalesce(CO30PLUS,0.0) as CO30to45,coalesce(CO45,0.0)  as CO45to60"
			+ " ,coalesce(CO60,0.0)  as CO60Plus,coalesce(paid,0.0) as remittance,coalesce(advance,0.0) as advance,"
			+ " coalesce(adjusted_advance,0.0) as adjusted_advance,coalesce(payment_days,0.0) as payment,coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly "
			+ " from vw_supplier_card(?,?,?,?) ";

	public static final String VIEW_REBILL_SUM = "select wk week,trunc(coalesce(sumofcn,0),2) sumOfCN,trunc(coalesce(numberofcn,0),2) numOfCN, trunc(coalesce(sumofrebilled,0),2) sumOfRebill,trunc(coalesce(sumofgainorloss,0),2) sumOfGRL,trunc(coalesce(thc,0),2) thc,trunc(coalesce(dfswap,0),2) df from vw_rebilled_summary(?, ?";

	public static final String VIEW_REBILL = "select replace('WK-'|| to_char(wk,'00'),' ','') week,creditnoteno creditnoteNo,to_char(creditnotedt,'dd-mm-yyyy') creditnoteDt,payer payer,cnnarration narration,trunc(coalesce(cnamountbc,0),2) bcAmt,companycode cmpyCode,companyname cmpyName,createdby createdBy,to_char(createddt,'dd-mm-yyyy') createdDt,invoiceno invoiceNo,to_char(invoicedt,'dd-mm-yyyy') invoiceDt,trunc(coalesce(invamt,0),2) invoiceAmt,trunc(coalesce(cnamountbc,0),2) creditnoteAmt,rebilledinvoice rebilledInv ,trunc(coalesce(rebilledamt,0),2) rebilledAmt,trunc(coalesce(gainorloss,0),2) gainorloss,vessel vessel,voyage voyage,pol pol,pod pod,trunc(coalesce(thc,0),2) thc,trunc(coalesce(dfswap,0),2) df,cnstatus status  from vw_rebilled_details(?, ? ";

	public static final String VIEW_CUSCARD = "select cusomer mloName,payerid payer,invoiceno invoiceNo,invoicedt invoiceDt,coalesce(invoiceamt,0) invoiceAmt,coalesce(paid,0) paid,coalesce(balance,0)  balance from vw_customer_card_pending(?,?,?,?,?)";

	public static final String INVOICE_LIST = "with inv as( " + " select invoice_no as invoice_no from singleinvoice_hdr " + " union select invoice_no from generalinvoice_hdr "
			+ " union select transaction_no from transactions_in_old " + " union select invoice_no from phc_invoice_hdr "
			+ " )select invoice_no as id,invoice_no as text,(select count(*) from cn_request where cn_request.invoice_no=inv.invoice_no) as count from inv where invoice_no = ?";

	public static final String INVOICE_VIEW =
			
					 "with RI as ( "
					+ "			select A.invoice_no actual_invoice, D.invoice_no rebilled_invoice, invoice_dt rebilled_dt, total rebilled_amt,si_company_code as companyCode,ca.fc_advise_no,A.bl_no as blNumber from "
					+ "			(select invoice_no, bl_no from singleinvoice_bl_dtl where bl_no like '%A') A "
					+ "			left outer join (select bl_no, invoice_no, h.invoice_dt::date, total,si_company_code from  singleinvoice_bl_dtl "
					+ "			join singleinvoice_hdr h using (invoice_no)) D on A.bl_no = D.bl_no ||'A' "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = A.invoice_no "
					+ "				 UNION "
					+ "																        "
					+ "			select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code,ca.fc_advise_no ,gbl.bl_no as blNumber "
					+ "			from singleinvoice_bl_dtl sbl "
					+ "			join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
					+ "			join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = sbl.invoice_no "
					+ "				UNION "
					+ "																        "
					+ "			select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code,ca.fc_advise_no ,gbl.bl_no as blNumber "
					+ "			from general_invoice_bl sbl "
					+ "			join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
					+ "			join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no join generalinvoice_hdr h1 on sbl.invoice_no = h1.invoice_no "
					+ "			  LEFT JOIN correction_advise ca on ca.invoice_no = sbl.invoice_no "
					+ "			 where gbl.invoice_no <> sbl.invoice_no and h1.invoice_dt::date<h.invoice_dt::date "
					+ "																    "
					+ "			UNION "
					+ "			  "
					+ "			select  oldInv.invoice_no,array_to_string(array_agg(newInvHdr.invoice_no), ',') newinvoice_no, oldInv.invoice_dt newInvHdrinvoice_dt, "
					+ "			sum(newInvHdr.total) total,oldInv.si_company_code,ca.fc_advise_no as canumber,singleinvoice_bl_dtl.bl_no as blNumber  from correction_advise "
					+ "			inner join singleinvoice_hdr oldInv on correction_advise.invoice_no=oldInv.invoice_no "
					+ "			inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
					+ "			inner join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id "
					+ "			inner join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no "
					+ "			inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no "
					+ "			 LEFT JOIN correction_advise ca on ca.invoice_no = oldInv.invoice_no "
					+ "			where correction_advise_detail.ref_loading_id is not null  group by oldInv.invoice_no,oldInv.invoice_dt,oldInv.si_company_code,ca.fc_advise_no ,singleinvoice_bl_dtl.bl_no "
					+ "			  "
					+ "			) "
					+ "			,si as ( "
					+ "			SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
					+ "			p.payer_name payer,quotation_no quoNo, vessel_id vessel ,v.voyage_id voyage, "
					+ "			sector_id service,bill_of_lading_hdr.pol pol ,bill_of_lading_hdr.pod pod,bill_of_lading_hdr.fpod,   rebilled_invoice rebInvNo ,sh.si_company_code companyCode,to_char(ls.sailing_dt,'dd/mm/yyyy') shipDate "
					+ "			,ca.fc_advise_no as canumber,bill_of_lading_hdr.bl_no as blNumber "
					+ "			FROM singleinvoice_hdr sh "
					+ "			LEFT JOIN mlo_master m ON customer = m.acct_head_code "
					+ "			LEFT JOIN payer_master p ON agent = p.acct_head_code "
					+ "			LEFT JOIN singleinvoice_bl_dtl sb using (invoice_no) "
					+ "			LEFT JOIN voyage v ON v.voyage_id = sb.voyage "
					+ "			LEFT JOIN bill_of_lading_hdr   using (bl_no) "
					+ "			left join loading_summary ls on ls.loading_id = bill_of_lading_hdr.loading_no "
					+ "			LEFT JOIN RI on sh.invoice_no = actual_invoice "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = sh.invoice_no "
					+ "			) "
					+ "			, gi as ( "
					+ "			select gi.invoice_no, invoice_dt::DATE, m.mlo_short_name mlo ,p.payer_name payer , "
					+ "			 quotation_no ,gi.vessel ,voyage_code ,sector ,gi.pol ,gi.pod ,gi.fpod,rebilled_invoice::text rebInvNo,gi_company_code companyCode,to_char(ls.sailing_dt,'dd/mm/yyyy') "
					+ "			  as shipDate,ca.fc_advise_no as canumber , bl.bl_no  as blNumber "
					+ "			from generalinvoice_hdr gi "
					+ "			left join  mlo_master m on customer = m.acct_head_code "
					+ "			LEFT JOIN payer_master p ON mlo = p.acct_head_code "
					+ "			LEFT JOIN RI on gi.invoice_no = actual_invoice "
					+ "			left join  general_invoice_bl gb on  gb.invoice_no = gi.invoice_no "
					+ "			left join  bill_of_lading_hdr bl on gb.bl_no = bl.bl_no "
					+ "			left join  loading_summary ls on ls.loading_id = bl.loading_no "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = gi.invoice_no "
					+ "			) "
					+ "			, phc as ( "
					+ "			 select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_name, "
					+ "			 ''::text as quoNo,pb.vessel as vessel,pb.voyage as voyage,v.sector_id as service,pb.pol as pol,pb.pod as pod,pb.pod as fpod,''::text as rebInvNo,phc_company_code  companyCode, "
					+ "			 ''::text shipDate,ca.fc_advise_no as canumber,pb.bl_no as blNumber "
					+ "			from phc_invoice_hdr ph "
					+ "			left join  mlo_master m on customer = m.acct_head_code "
					+ "			LEFT JOIN payer_master p ON payer = p.acct_head_code "
					+ "			left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
					+ "			LEFT JOIN voyage v ON v.voyage_id = pb.voyage "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = ph.invoice_no "
					+ "			) "
					+ "			  "
					+ "			 , transaction as ( "
					+ "			select transaction_no, transaction_dt,m.mlo_short_name,p.payer_name, "
					+ "			 ''::text as quoNo, v.vessel_id,t.voyage,sector,t.pol,t.pod,t.pod as fpod,''::text as rebInvNo,company_code companyCode,''::text shipDate,ca.fc_advise_no as canumber ,''::text as blNumber "
					+ "			from transactions_in_old t "
					+ "			left join mlo_master m on new_mlo_code = m.acct_head_code "
					+ "			LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code "
					+ "			LEFT JOIN voyage v ON v.voyage_id = t.voyage "
					+ "			LEFT JOIN correction_advise ca on ca.invoice_no = t.transaction_no "
					+ "			 ) "
					+ "			 ,R as ( "
					+ "			 select  * from si  union  select  * from gi  union  select  * from phc union select   * from transaction "
					+ "			 ) "
					+ "			   "
					+ "			 select * from R where invoiceNo = ?";

	public static final String CN_NUM = "SELECT  CASE WHEN MAX(cn_req_no) IS NULL  THEN 'CNREQ1700001' ELSE rpad(MAX(cn_req_no),5,'CNREQ')|| ? || lpad(cast(cast((SUBSTRING(MAX(cn_req_no),8)) as int)+1  as text),5,'0') END FROM cn_request";

	public static final String SAVE_CN = "insert into cn_request(            cn_req_no, cn_type, cate_cn, detailed_exp, pri_comm, req_office,"
			+ "            department, person, approval, created_by, created_date, revised_quo,            date_raised, invoice_no,invoice_dt,currency_code,exchange_rate,account_name,company_code,cn_amount,rebill,payer_id,penalty,rebilled_invoice) values(?,?,?,?,?,?,?,?,?,?,now(),?,to_date(?,'dd-mm-yyyy'),?,to_date(?,'dd-mm-yyyy'),?,?,get_payer_account(get_payer_code(?)),?,?,?,?,?,?)";

	public static final String UPDATE_CN = "update cn_request set cn_type = ?,cate_cn = ?,detailed_exp = ?,pri_comm = ?,req_office = ?,department = ?,person = ?,approval = ?,revised_quo = ?,date_raised = to_date(?,'dd/mm/yyyy'),modified_by=?,modified_date=now(),invoice_dt = to_date(?,'dd/mm/yyyy'),currency_code=?,exchange_rate=?,account_name=get_payer_account(get_payer_code(?)) ,cn_amount=?,rebill=?,payer_id=?,penalty=?,company_code=? where cn_req_no = ?";

	public static final String UPDATE_REJECT = " update cn_request set approval = 'Rejected' where cn_req_no = ?";

	public static final String APPROVE_CN = "update cn_request set cn_type = ?,cate_cn = ?,detailed_exp = ?,pri_comm = ?,req_office = ?,department = ?,person = ?,approval = ?,revised_quo = ?,date_raised = to_date(?,'dd/mm/yyyy'),approved_by=?,approved_date=now(),invoice_dt = to_date(?,'dd/mm/yyyy'),currency_code=?,exchange_rate=?,account_name=get_payer_account(get_payer_code(?)),cn_amount=?,rebill=?,payer_id=?,penalty=?,company_code=?,rebilled_invoice= ? where cn_req_no = ?";

/*	public static final String LIST_CN =

	"select  (get_payer_account_name(account_name) ||'-'||get_full_payer_account_name(account_name)) payerName,(select simcompanyname(customer_code) from general_ledger where particulars =invoice_no and customer_code is not null limit 1) as customerCode, approval status, cn.modified_by pricingedit ,invoice_no invoiceNo,case when approve_status='Y' then credit_note_no else '' end creditNoteNo,  cn_req_no cnReqNo,to_char(cn.created_date,'dd/mm/yyyy') createdDt,emp_name createdBy, coalesce(d.dept_name,cn.department) as department,person person, "
			+ " case when upper(rebill)='YES' and cn_type='F' and approval ='Pending for Rebill'  "
			+ "then (case when (select count(rebillinvoiceNo) from fn_cn_invdetail (invoice_no))<>0 and"
			+ " (select count(*) from(select  count(newInvHdr.invoice_no)  from correction_advise   inner join correction_advise_detail"
			+ " on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl"
			+ " on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
			+ "on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no  where  correction_advise_detail.ref_loading_id is not null "
			+ " and correction_advise.invoice_no =cn.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no,"
			+ "bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no)  =0)r)=0  then 'Pending for 2nd level approval' else approval end )"
			+ " when (approve_status  like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval'   else approval  end approval "

			+ "from cn_request cn inner join employee_master e on e.emp_id = cn.created_by left join creditnote_temp_hdr on creditnote_no=credit_note_no "
			+ "left join department_master d  on d.dept_code=department";
*/
	
	/*
	public static final String LIST_CN =

			"with t as( select approval status, cn.cn_req_no,cn.created_by,cn.company_code, cn.modified_by pricingedit ,invoice_no invoiceNo,case when approve_status='Y' then credit_note_no else '' end creditNoteNo, cn_req_no cnReqNo,to_char(cn.created_date,'dd/mm/yyyy') createdDt,emp_name createdBy, coalesce(d.dept_name,cn.department) as department,person person, "
					+ "	 case when upper(rebill)='YES' and cn_type='F' and approval ='Pending for Rebill' "
					+ "	then (case when (select count(rebillinvoiceNo) from fn_cn_invdetail (invoice_no))<>0 and "
					+ "	 (select count(*) from(select count(newInvHdr.invoice_no) from correction_advise inner join correction_advise_detail "
					+ "	 on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
					+ "	left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl "
					+ "	 on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
					+ "	on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no where correction_advise_detail.ref_loading_id is not null "
					+ "	 and correction_advise.invoice_no =cn.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no, "
					+ "	bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no) =0)r)=0 then 'Pending for 2nd level approval' else approval end ) "
					+ "	 when (approve_status like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval' else approval end approval "
					+ " "
					+ "	from cn_request cn inner join employee_master e on e.emp_id = cn.created_by left join creditnote_temp_hdr on creditnote_no=credit_note_no "
					+ "	left join department_master d on d.dept_code=department) "
					+ " "
					+ "	select  (select p.payer_name from generalinvoice_hdr gh "
					+ "						 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = invoiceNo "
					+ "						 union "
					+ "					 select p.payer_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = invoiceNo "
					+ "						)  as payerName , "
					+ " "
					+ "(select m.mlo_short_name from generalinvoice_hdr gh "
					+ "						 inner join mlo_master m on m.mlo_code = gh.customer where invoice_no = invoiceNo "
					+ "						 union "
					+ "					 select m.mlo_short_name   from singleinvoice_hdr sh   inner join mlo_master m on m.acct_head_code = sh.customer   where invoice_no = invoiceNo "
					+ "						)  as customerCode "
					+ " "
					+ ",t.* from t";*/
	
	
	public static final String LIST_CN =	"with t as( select approval status, cn.cn_req_no,cn.created_by,cn.company_code, cn.modified_by pricingedit ,invoice_no invoiceNo,case when approve_status='Y' then credit_note_no else '' end creditNoteNo, cn_req_no cnReqNo,to_char(cn.created_date,'dd/mm/yyyy') createdDt,emp_name createdBy, coalesce(d.dept_name,cn.department) as department,person person, "
	+ "						 case when upper(rebill)='YES' and cn_type='F' and approval ='Pending for Rebill' "
	+ "						then ( "
	+ "						 (case when  (select count(*) from(select count(newInvHdr.invoice_no) from correction_advise inner join correction_advise_detail "
	+ "						 on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
	+ "						left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl "
	+ "						 on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
	+ "						on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no where correction_advise_detail.ref_loading_id is not null "
	+ "						 and correction_advise.invoice_no =cn.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no, "
	+ "						bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no) =0)r)=0 then 'Pending for 2nd level approval' else approval end ) ) "
	+ "						 when (approve_status like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval' else approval end approval "
	+ "					  "
	+ "						from cn_request cn inner join employee_master e on e.emp_id = cn.created_by left join creditnote_temp_hdr on creditnote_no=credit_note_no "
	+ "						left join department_master d on d.dept_code=department) "
	+ "					  "
	+ "						select  (select p.payer_name from generalinvoice_hdr gh "
	+ "											 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = invoiceNo "
	+ "											 union "
	+ "										 select p.payer_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = invoiceNo "
	+ "											)  as payerName , "
	+ "					  "
	+ "					(select m.mlo_short_name from generalinvoice_hdr gh "
	+ "											 inner join mlo_master m on m.mlo_code = gh.customer where invoice_no = invoiceNo "
	+ "											 union "
	+ "										 select m.mlo_short_name   from singleinvoice_hdr sh   inner join mlo_master m on m.acct_head_code = sh.customer   where invoice_no = invoiceNo "
	+ "											)  as customerCode "
	+ "					  "
	+ "					,t.* from t";
	
	public static final String EDIT_CN ="with RI as ( "
			+ "			  select A.invoice_no actual_invoice, D.invoice_no rebilled_invoice, invoice_dt rebilled_dt, total rebilled_amt,si_company_code as companyCode from "
			+ "			   (select invoice_no, bl_no from singleinvoice_bl_dtl where bl_no like '%A') A "
			+ "			   left outer join "
			+ "			   (select bl_no, invoice_no, h.invoice_dt::date, total,si_company_code from  singleinvoice_bl_dtl "
			+ "			  join singleinvoice_hdr h using (invoice_no)) D "
			+ "			   on A.bl_no = D.bl_no ||'A' "
			+ "			   UNION "
			+ "			     "
			+ "			   select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "			   from singleinvoice_bl_dtl sbl "
			+ "			   join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "			   join generalinvoice_hdr_draft h on gbl.invoice_no = h.invoice_no "
			+ "			   UNION "
			+ "			     "
			+ "			   select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "			   from general_invoice_bl sbl "
			+ "			   join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "			   join generalinvoice_hdr_draft h on gbl.invoice_no = h.invoice_no join generalinvoice_hdr_draft h1 on sbl.invoice_no = h1.invoice_no where gbl.invoice_no <> sbl.invoice_no and h1.invoice_dt::date<h.invoice_dt::date "
			+ "			 "
			+ "			   UNION "
			+ "			 select  oldInv.invoice_no,array_to_string(array_agg(newInvHdr.invoice_no), ',') newinvoice_no, oldInv.invoice_dt newInvHdrinvoice_dt, sum(newInvHdr.total) total,oldInv.si_company_code  from correction_advise "
			+ "			 inner join singleinvoice_hdr oldInv on correction_advise.invoice_no=oldInv.invoice_no "
			+ "			 inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "			 inner join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id "
			+ "			 inner join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no "
			+ "			 inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no "
			+ "			 									    where  correction_advise_detail.ref_loading_id is not null  group by oldInv.invoice_no,oldInv.si_company_code "
			+ "			 ) "
			+ "			 ,si as ( "
			+ "			       SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
			+ "			       p.payer_short_name payer,quotation_no quoNo, vessel_id vessel ,voyage_id voyage, "
			+ "			       sector_id service,pol pol ,pod pod, fpod,  rebilled_invoice rebInvNo ,sh.si_company_code companyCode "
			+ "			       FROM singleinvoice_hdr sh "
			+ "			       LEFT JOIN mlo_master m ON customer = m.acct_head_code "
			+ "			       LEFT JOIN payer_master p ON agent = p.acct_head_code "
			+ "			       LEFT JOIN singleinvoice_bl_dtl sb using (invoice_no) "
			+ "			       LEFT JOIN voyage v ON v.voyage_id = sb.voyage "
			+ "			       LEFT JOIN bill_of_lading_hdr using (bl_no) "
			+ "			       LEFT JOIN RI on sh.invoice_no = actual_invoice "
			+ "			 ) "
			+ "			   , gi as ( "
			+ "			       select invoice_no, invoice_dt::DATE, m.mlo_short_name mlo ,p.payer_short_name payer , "
			+ "			       quotation_no ,vessel ,voyage_code ,sector ,pol ,pod ,fpod,rebilled_invoice::text rebInvNo,gi_company_code companyCode "
			+ "			       from generalinvoice_hdr_draft gi "
			+ "			       left join  mlo_master m on customer = m.acct_head_code "
			+ "			       LEFT JOIN payer_master p ON mlo = p.acct_head_code "
			+ "			       LEFT JOIN RI on gi.invoice_no = actual_invoice "
			+ "			   ) "
			+ "			   , phc as ( "
			+ "			       select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_short_name, "
			+ "			       ''::text as quoNo,vessel as vessel,voyage as voyage,v.sector_id as service,pol as pol,pod as pod,pod fpod,''::text as rebInvNo,phc_company_code  companyCode "
			+ "			       from phc_invoice_hdr ph "
			+ "			       left join  mlo_master m on customer = m.acct_head_code "
			+ "			       LEFT JOIN payer_master p ON payer = p.acct_head_code "
			+ "			       left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
			+ "			       LEFT JOIN voyage v ON v.voyage_id = pb.voyage "
			+ "			   ) "
			+ "			   , transaction as ( "
			+ "			       select transaction_no, transaction_dt,m.mlo_short_name,p.payer_short_name, "
			+ "			       ''::text as quoNo, v.vessel_id,voyage,sector,pol,pod,pod fpod,''::text as rebInvNo,company_code companyCode "
			+ "			       from transactions_in_old t "
			+ "			       left join mlo_master m on new_mlo_code = m.acct_head_code "
			+ "			       LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code "
			+ "			       LEFT JOIN voyage v ON v.voyage_id = t.voyage "
			+ "			   ) "
			+ "			 ,R as ( "
			+ "			   select * from si  union  select * from gi  union  select * from phc union select * from transaction "
			+ "			 ) ,cnReq as( "
			+ "			   select cn_req_no cnReqNo,cn_type cnType,case when cn_type = 'F' then 'Full CN' when cn_type = 'P' then 'Partial CN' end cnType1,cate_cn catCN,case when cate_cn = 'C' then 'COD' when cate_cn = 'M' then 'INCORRECT MLO' when cate_cn = 'P' then 'INCORRECT PAYER' "
			+ "			when cate_cn = 'TI' then 'INCORRECT TDR INPUT' when cate_cn = 'DB' then 'INCORRECT DF BILLING' when cate_cn = 'RD' then 'RATE DISPUTE' "
			+ "			when cate_cn = 'SE' then 'SYSTEM ERROR' when cate_cn = 'W' then 'WAIVER' end as catCN1,detailed_exp expCN,pri_comm priCom,req_office reqFee,department department,person person,approval approval,cn_request.created_by createdby, "
			+ "			   cn_request.created_date,revised_quo revQuo,to_char(date_raised,'dd/mm/yyyy') dateRaised,invoice_no,null_or_empty(cn_amount,0) cnamount,rebill,credit_note_no creditnoteno,null_or_empty(creditnote_temp_hdr.bc_amount,0) creditNoteamount,null_or_empty(cn_request.penalty,0) penalty ,cn_request.payer_id penaltypayer,get_payer_shortname(cn_request.payer_id)  penaltypayername from cn_request "
			+ "			left join (select sum(creditnote_amountusd) bc_amount,creditnote_no from creditnote_temp_dtl group by creditnote_no) creditnote_temp_hdr  on creditnote_no =credit_note_no "
			+ "			   where cn_req_no = ?   )    select * from cnReq   left join r on invoiceNo = cnReq.invoice_no;";

	public static final String sGetInvoiceNumber = "SELECT invoiceNo as id,invoiceNo as text,invoiceNo,invoiceDate,currencyCode, exgRate,invoiceAmount "
			+ "from (With t2 as (select invoiceNo,invoiceDate,currencyCode, exgRate, "
			+ "coalesce(invoiceAmount,0) invoiceAmount, coalesce(sum(cred.bc_amount),0) creditnoteAmount "
			+ "from (select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, BC_AMOUNT invoiceAmount from generalinvoice_hdr where INVOICE_NO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount from SINGLEINVOICE_HDR where INVOICE_NO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount from PHC_INVOICE_HDR where INVOICE_NO=? UNION "
			+ "select TRANSACTION_NO as invoiceNo,TO_CHAR(TRANSACTION_DT,'DD/MM/YYYY') invoiceDate,CURRENCY as currencyCode, "
			+ "EXCHANGE_RATE as exgRate, BC_AMOUNT invoiceAmount from TRANSACTIONS_IN_OLD where TRANSACTION_NO=? UNION "
			+ " select DEBITNOTE_NO, TO_CHAR(DEBITNOTE_DATE,'DD/MM/YYYY'), DEBITNOTE_CURRENCY, DEBITNOTE_EXCHANGE_RATE,BC_AMOUNT "
			+ " from DEBITNOTE_HDR WHERE DEBITNOTE_NO=?) T1 " + "LEFT JOIN CREDITNOTE_TEMP_HDR cred on cred.creditnote_invoice_no = t1.invoiceNo "
			+ "group by invoiceNo, invoiceDate, currencyCode,exgRate,  invoiceAmount) "
			+ "select invoiceNo,invoiceDate, currencyCode, exgRate, (invoiceAmount) invoiceAmount from t2) t3 " + "where invoiceAmount>0";

	public static final String saveCreditNoteDetailData = " INSERT INTO cn_request_dtl(CREDITNOTE_NO,CREDITNOTE_ACCOUNT_HEAD,CREDITNOTE_CURRENCY,CREDITNOTE_EXCHNAGE_RATE, "
			+ " CREDITNOTE_AMOUNT,CREDITNOTE_NARRATION,CREDITNOTE_AMOUNTUSD,CREDITNOTE_SLNO ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String DELETE_CN_DTL = "delete from cn_request_dtl where CREDITNOTE_NO=?";

	public static final String GET_CN_DTL_EDIT = "select CREDITNOTE_ACCOUNT_HEAD as crdtlAccountHead,CREDITNOTE_AMOUNT as tcamount,CREDITNOTE_NARRATION as narration, "
			+ " CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as seNo,SUB_ACCOUNT_CODE as subAcctCode,EMPLOYEE as employeeCode, "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ " QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode, "
			+ " VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode FROM cn_request_dtl WHERE CREDITNOTE_NO= ? ";

	public static final String UPDATE_TC_AMOUNT = "UPDATE cn_request SET "
			+ " tc_amount = (SELECT sum (null_or_empty(CREDITNOTE_AMOUNT,0))  FROM cn_request_dtl where CREDITNOTE_NO=?),"
			+ " bc_amount = (SELECT sum (null_or_empty(CREDITNOTE_AMOUNTUSD,0)) FROM cn_request_dtl where CREDITNOTE_NO=?)" + " WHERE cn_req_no =? ";

	public static final String GET_CREDIT_NOTE = "select account_name accountName,invoice_no invoiceNo,to_char(invoice_dt,'dd/mm/YYYY') invoiceDate,currency_code currencyCode,exchange_rate exchangeRate,bc_amount totalBCAmount,tc_amount totalTCAmount,case when cate_cn='C' then 'COD' "
			+ " when cate_cn='M' then 'INCORRECT MLO'  "
			+ " when cate_cn='P' then 'INCORRECT PAYER'"
			+ " when cate_cn='TI' then 'INCORRECT TDR INPUT'"
			+ " when cate_cn='DB' then 'INCORRECT DF BILLING'"
			+ " when cate_cn='RD' then 'RATE DISPUTE'"
			+ " when cate_cn='SE' then 'SYSTEM ERROR'"
			+ " when cate_cn='W' then 'WAIVER'"
			+ "  when cate_cn='BR' then 'BAF REFUND'"
			+ " else cate_cn end narration,to_char(date_raised,'dd/mm/YYYY') creditNoteDate,company_code companyCode from cn_request where cn_req_no=?";

	public static final String DELETE_CN = "delete from cn_request where cn_req_no=?";

	public static final String DELETE_FILE = "delete from quotation_files where quotation_no=?";

	public static final String CHECK_RIGHTS = " SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID LEFT JOIN COMPANY_MAP CM on CU.COMPANY_CODE = CM.COMPANY_CODE WHERE form_code = 'F3531' and property_code in ('AU','CA') and USER_ID=? and CM.PAYMENT_COMPANY_CODE IS NOT NULL";

	public static final String UPDATE_CREDITNOTE = "update cn_request set credit_note_no  =? where cn_req_no=?";

	public static final String EMP_EMAIL_ID = " select email_id from employee_master where    emp_id =?";

	public static final String EXCEL_CN = "with RI as ( "
			+ "   select A.invoice_no actual_invoice, D.invoice_no rebilled_invoice, invoice_dt rebilled_dt, total rebilled_amt,si_company_code as companyCode from "
			+ "    (select invoice_no, bl_no from singleinvoice_bl_dtl where bl_no like '%A') A "
			+ "    left outer join "
			+ "    (select bl_no, invoice_no, h.invoice_dt::date, total,si_company_code from  singleinvoice_bl_dtl "
			+ "   join singleinvoice_hdr h using (invoice_no)) D "
			+ "    on A.bl_no = D.bl_no ||'A' "
			+ "    UNION "
			+ "     "
			+ "    select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "    from singleinvoice_bl_dtl sbl "
			+ "    join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "    join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no "
			+ "    UNION "
			+ "     "
			+ "    select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "    from general_invoice_bl sbl "
			+ "    join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "    join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no join generalinvoice_hdr h1 on sbl.invoice_no = h1.invoice_no where gbl.invoice_no <> sbl.invoice_no and h1.invoice_dt::date<h.invoice_dt::date"
			+ " "
			+ " "
			+ "    UNION "
			+ "    select oldInv.invoice_no,newInv.invoice_no, newInvHdr.invoice_dt::date, newInvHdr.total,oldInvHdr.si_company_code "
			+ "    from correction_advise_detail cad "
			+ "    inner join bill_of_lading_hdr oldbl on oldbl.loading_no=cad.loading_id inner join bill_of_lading_hdr newbl on newbl.loading_no=cad.ref_loading_id "
			+ "    inner join singleinvoice_bl_dtl oldInv on oldInv.bl_no=oldbl.bl_no inner join singleinvoice_bl_dtl newInv on newInv.bl_no=newbl.bl_no "
			+ "    inner join singleinvoice_hdr oldInvHdr on oldInvHdr.invoice_no=oldInv.invoice_no "
			+ "    inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no=newInv.invoice_no "
			+ "    left join creditnote_hdr oldCreHdr on oldCreHdr.creditnote_invoice_no =oldInv.invoice_no "
			+ "    where cad.ref_loading_id != cad.loading_id and cad.ref_loading_id is not null "
			+ ") "
			+ ",si as ( "
			+ "        SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
			+ "        p.payer_short_name payer,quotation_no quoNo, vessel_id vessel ,voyage_id voyage, "
			+ "        sector_id service,pol pol ,pod pod,   rebilled_invoice rebInvNo ,companyCode,null_or_empty(rebilled_amt,0) rebilledAmt,sh.total invoiceAmt"
			+ "        FROM singleinvoice_hdr sh "
			+ "        LEFT JOIN mlo_master m ON customer = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON agent = p.acct_head_code "
			+ "        LEFT JOIN singleinvoice_bl_dtl sb using (invoice_no) "
			+ "        LEFT JOIN voyage v ON v.voyage_id = sb.voyage "
			+ "        LEFT JOIN bill_of_lading_hdr using (bl_no) "
			+ "        LEFT JOIN RI on sh.invoice_no = actual_invoice  "
			+ ") "
			+ "    , gi as ( "
			+ "        select invoice_no, invoice_dt::DATE, m.mlo_short_name mlo ,p.payer_short_name payer , "
			+ "        quotation_no ,vessel ,voyage_code ,sector ,pol ,pod ,rebilled_invoice::text rebInvNo,gi_company_code companyCode,null_or_empty(rebilled_amt,0) rebilledAmt,gi.bc_amount "
			+ "        from generalinvoice_hdr gi "
			+ "        left join  mlo_master m on customer = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON mlo = p.acct_head_code "
			+ "        LEFT JOIN RI on gi.invoice_no = actual_invoice "
			+ "    ) "
			+ "    , phc as ( "
			+ "        select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_short_name, "
			+ "        ''::text as quoNo,vessel as vessel,voyage as voyage,v.sector_id as service,pol as pol,pod as pod,''::text as rebInvNo,phc_company_code  companyCode,0 rebilledAmt,total"
			+ "        from phc_invoice_hdr ph "
			+ "        left join  mlo_master m on customer = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON payer = p.acct_head_code "
			+ "        left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
			+ "        LEFT JOIN voyage v ON v.voyage_id = pb.voyage "
			+ "    ) "
			+ "    , transaction as ( "
			+ "        select transaction_no, transaction_dt,m.mlo_short_name,p.payer_short_name, "
			+ "        ''::text as quoNo, v.vessel_id,voyage,sector,pol,pod,''::text as rebInvNo,company_code companyCode,0 rebilledAmt,bc_amount"
			+ "        from transactions_in_old t "
			+ "        left join mlo_master m on new_mlo_code = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code "
			+ "        LEFT JOIN voyage v ON v.voyage_id = t.voyage "
			+ "    ) "
			+ ",R as ( "
			+ "    select * from si  union  select * from gi  union  select * from phc union select * from transaction "
			+ ") ,cnReq as( "
			+ "    select case when approve_status='Y' then credit_note_no else '' end creditNoteNo,cn_req_no cnReqNo,cn_type cnType,case when cn_type = 'F' then 'Full CN' when cn_type = 'P' then 'Partial CN' end cnType1,cate_cn catCN,case when cate_cn = 'C' then 'COD' when cate_cn = 'M' then 'INCORRECT MLO' when cate_cn = 'P' then 'INCORRECT PAYER'"
			+ " when cate_cn = 'TI' then 'INCORRECT TDR INPUT' when cate_cn = 'DB' then 'INCORRECT DF BILLING' when cate_cn = 'RD' then 'RATE DISPUTE'"
			+ " when cate_cn = 'SE' then 'SYSTEM ERROR' when cate_cn = 'W' then 'WAIVER' end as catCN1,detailed_exp expCN,pri_comm priCom,req_office reqFee,department department,person person, cn_request.created_by createdby, "
			+ "    cn_request.created_date,revised_quo revQuo,to_char(date_raised,'dd/mm/yyyy') dateRaised,invoice_no,"
			+ "null_or_empty(cn_amount,0) cnamount,null_or_empty(cn_request.tc_amount,0) tcamount,null_or_empty(cn_request.bc_amount,0) bcamount,"
			+ "rebill ,  case when upper(rebill)='YES' and cn_type='F' and approval ='Pending for Rebill'  "
			+ "then (case when (select count(rebillinvoiceNo) from fn_cn_invdetail (invoice_no))<>0 and"
			+ " (select count(*) from(select  count(newInvHdr.invoice_no)  from correction_advise   inner join correction_advise_detail"
			+ " on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl"
			+ " on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
			+ "on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no  where  correction_advise_detail.ref_loading_id is not null "
			+ " and correction_advise.invoice_no =cn_request.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no,"
			+ "bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no)  =0)r)=0  then 'Pending for 2nd level approval' else approval end )"
			+ " when (approve_status  like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval'   else approval  end   approval,"
			+ " case when cate_cn = 'C' then 'COD' when cate_cn = 'M' then 'INCORRECT MLO' when cate_cn = 'P' then 'INCORRECT PAYER'"
			+ " when cate_cn = 'TI' then 'INCORRECT TDR INPUT' when cate_cn = 'DB' then 'INCORRECT DF BILLING' when cate_cn = 'RD' then 'RATE DISPUTE'"
			+ " when cate_cn = 'SE' then 'SYSTEM ERROR' when cate_cn = 'W' then 'WAIVER' end as catCN1, "
			+ "currency_Code currencyCode,exchange_rate as exchangeRate,cn_request.company_code  from cn_request left join creditnote_temp_hdr on creditnote_no=credit_note_no  "
			+ "      " + ")  " + "select * from cnReq " + "left join r on invoiceNo = cnReq.invoice_no";

	public static String GET_REBILL_INVOICE = "select count(rebillinvoiceNo) from fn_cn_invdetail (?)";

	public static String GET_CHECK_REBILL_COMP = "select  count(newInvHdr.invoice_no)  from correction_advise  "
			+ " inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no"
			+ " left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id"
			+ " left join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no"
			+ " left join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no"
			+ "  where  correction_advise_detail.ref_loading_id is not null  and correction_advise.invoice_no =?"
			+ " group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no,bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no)  =0";

	public static String GET_PAYER_NAME = " select null_or_empty(payer_short_name,payer_name) from payer_master where payer_code=?";

	public static final String Get_Vessel = "select distinct vessel from cn_request_dtl where creditnote_no =?";

	public static final String Get_Voyage = "select distinct voyage from cn_request_dtl where creditnote_no =?";

	public static final String LEVEL1_APPROVE_STATUS = "select approval from cn_request  where  cn_req_no  = ?";

	public static final String Get_Rebill_payer_GI = "select mlo from generalinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_amount_GI = "select bc_amount as rebilledInvAmt from generalinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_payer_SI = "select agent from singleinvoice_hdr  where invoice_no=?";

	public static final String Get_Rebill_amount_SI = "select total as rebilledInvAmt from singleinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_payer_PHC = "select payer from phc_invoice_hdr  where invoice_no=? ";

	public static final String Get_Rebill_amount_PHC = "select total as rebilledInvAmt from phc_invoice_hdr where invoice_no=?";

	public static final String Get_Inv_amt = "select distinct total  from singleinvoice_hdr  where invoice_no  =?";

	public static final String Get_emp_id = "select created_by from cn_request where cn_req_no = ?";

	public static final String Get_emp_name = "select emp_name from employee_master where emp_id = ?";

	public static final String Get_emp_email = "select email_id from employee_master where emp_id = ?";

	public static final String getcountCA = "select count(*) from correction_advise where invoice_no = ?";

	public static final String getCANum = "select fc_advise_no from correction_advise where invoice_no = ?";

	public static final String getRefLoadingId = "select ref_loading_id from correction_advise_detail  where fc_advise_no = ?";

	public static final String getBl = "select bl_no from bill_of_lading_hdr  where loading_no = ?";

	public static final String getPol = "select pol from bill_of_lading_hdr  where loading_no = ?";

	public static final String getPod = "select pod from bill_of_lading_hdr  where loading_no = ?";

	public static final String validQuote = "select count(*) from quotation where quotation_no = ?";

	public static final String changedPayer = "select distinct shipper_id from QUOTATION_PORT_PAIR where quotation_no  = ?";

	public static final String checkPayer = "select distinct payer_name from QUOTATION_PORT_PAIR qpp inner join payer_master pa on pa.payer_code=qpp.shipper_id where quotation_no  = ?";

	public static final String VIEW_CN =  "with RI as ( "
			+ "						  select A.invoice_no actual_invoice, D.invoice_no rebilled_invoice, invoice_dt rebilled_dt, total rebilled_amt,si_company_code as companyCode from "
			+ "						   (select invoice_no, bl_no from singleinvoice_bl_dtl where bl_no like '%A') A "
			+ "						   left outer join "
			+ "						   (select bl_no, invoice_no, h.invoice_dt::date, total,si_company_code from  singleinvoice_bl_dtl "
			+ "						  join singleinvoice_hdr h using (invoice_no)) D "
			+ "						   on A.bl_no = D.bl_no ||'A' "
			+ "						   UNION "
			+ "						      "
			+ "						   select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "						   from singleinvoice_bl_dtl sbl "
			+ "						   join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "						   join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no "
			+ "						   UNION "
			+ "						      "
			+ "						   select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "						   from general_invoice_bl sbl "
			+ "						   join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "						   join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no join generalinvoice_hdr h1 on sbl.invoice_no = h1.invoice_no where gbl.invoice_no <> sbl.invoice_no and h1.invoice_dt::date<h.invoice_dt::date "
			+ "						  "
			+ "						   UNION "
			+ "						 select  oldInv.invoice_no,array_to_string(array_agg(newInvHdr.invoice_no), ',') newinvoice_no, oldInv.invoice_dt newInvHdrinvoice_dt, sum(newInvHdr.total) total,oldInv.si_company_code  from correction_advise "
			+ "						 inner join singleinvoice_hdr oldInv on correction_advise.invoice_no=oldInv.invoice_no "
			+ "						 inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "						 inner join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id "
			+ "						 inner join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no "
			+ "						 inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no "
			+ "						 									    where  correction_advise_detail.ref_loading_id is not null  group by oldInv.invoice_no,oldInv.si_company_code "
			+ "						 ) "
			+ "						 ,si as ( "
			+ "						       SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
			+ "						       p.payer_short_name payer,quotation_no quoNo, vessel_id vessel ,voyage_id voyage, "
			+ "						       sector_id service,pol pol ,pod pod, fpod,  rebilled_invoice rebInvNo ,sh.si_company_code companyCode "
			+ "						       FROM singleinvoice_hdr sh "
			+ "						       LEFT JOIN mlo_master m ON customer = m.acct_head_code "
			+ "						       LEFT JOIN payer_master p ON agent = p.acct_head_code "
			+ "						       LEFT JOIN singleinvoice_bl_dtl sb using (invoice_no) "
			+ "						       LEFT JOIN voyage v ON v.voyage_id = sb.voyage "
			+ "						       LEFT JOIN bill_of_lading_hdr using (bl_no) "
			+ "						       LEFT JOIN RI on sh.invoice_no = actual_invoice "
			+ "						 ) "
			+ "						   , gi as ( "
			+ "						       select invoice_no, invoice_dt::DATE, m.mlo_short_name mlo ,p.payer_short_name payer , "
			+ "						       quotation_no ,vessel ,voyage_code ,sector ,pol ,pod ,fpod,rebilled_invoice::text rebInvNo,gi_company_code companyCode "
			+ "						       from generalinvoice_hdr gi "
			+ "						       left join  mlo_master m on customer = m.acct_head_code "
			+ "						       LEFT JOIN payer_master p ON mlo = p.acct_head_code "
			+ "						       LEFT JOIN RI on gi.invoice_no = actual_invoice "
			+ "						   ) "
			+ "						   , phc as ( "
			+ "						       select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_short_name, "
			+ "						       ''::text as quoNo,vessel as vessel,voyage as voyage,v.sector_id as service,pol as pol,pod as pod,pod fpod,''::text as rebInvNo,phc_company_code  companyCode "
			+ "						       from phc_invoice_hdr ph "
			+ "						       left join  mlo_master m on customer = m.acct_head_code "
			+ "						       LEFT JOIN payer_master p ON payer = p.acct_head_code "
			+ "						       left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
			+ "						       LEFT JOIN voyage v ON v.voyage_id = pb.voyage "
			+ "						   ) "
			+ "						   , transaction as ( "
			+ "						       select transaction_no, transaction_dt,m.mlo_short_name,p.payer_short_name, "
			+ "						       ''::text as quoNo, v.vessel_id,voyage,sector,pol,pod,pod fpod,''::text as rebInvNo,company_code companyCode "
			+ "						       from transactions_in_old t "
			+ "						       left join mlo_master m on new_mlo_code = m.acct_head_code "
			+ "						       LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code "
			+ "						       LEFT JOIN voyage v ON v.voyage_id = t.voyage "
			+ "						   ) "
			+ "						 ,R as ( "
			+ "						   select * from si  union  select * from gi  union  select * from phc union select * from transaction "
			+ "						 ) ,cnReq as( "
			+ "						   select cn_req_no cnReqNo,cn_type cnType,case when cn_type = 'F' then 'Full CN' when cn_type = 'P' then 'Partial CN' end cnType1,cate_cn catCN,case when cate_cn = 'C' then 'COD' when cate_cn = 'M' then 'INCORRECT MLO' when cate_cn = 'P' then 'INCORRECT PAYER' "
			+ "						when cate_cn = 'TI' then 'INCORRECT TDR INPUT' when cate_cn = 'DB' then 'INCORRECT DF BILLING' when cate_cn = 'RD' then 'RATE DISPUTE' "
			+ "						when cate_cn = 'SE' then 'SYSTEM ERROR' when cate_cn = 'W' then 'WAIVER' end as catCN1,detailed_exp expCN,pri_comm priCom,req_office reqFee,department department,person person,approval approval,cn_request.created_by createdby, "
			+ "						   cn_request.created_date,revised_quo revQuo,to_char(date_raised,'dd/mm/yyyy') dateRaised,invoice_no,null_or_empty(cn_amount,0) cnamount,rebill,credit_note_no creditnoteno,null_or_empty(creditnote_temp_hdr.bc_amount,0) creditNoteamount,null_or_empty(cn_request.penalty,0) penalty ,cn_request.payer_id penaltypayer,get_payer_shortname(cn_request.payer_id)  penaltypayername from cn_request "
			+ "						left join (select sum(creditnote_amountusd) bc_amount,creditnote_no from creditnote_temp_dtl group by creditnote_no) creditnote_temp_hdr  on creditnote_no =credit_note_no "
			+ "						   where cn_req_no =?  )    select * from cnReq   left join r on invoiceNo = cnReq.invoice_no;;";
	
	public static String GET_REBILL_HDR(String invoiceno ,String quotno) {
		
		String GET_REBILL_HDR = "select sh.invoice_no as invoiceNo,currency as currencyCode,exchange_rate as exchangeRate,sbd.vessel as vesselName,sbd.voyage as voyage,sbd.bl_no as bl,sector_id as serviceName , pm.acct_head_code as mloName,mlo_code as customerName,blhdr.pol as pol,\r\n" + 
				"blhdr.pod as pod ,fpod as fpod,true as blRelated from singleinvoice_hdr sh \r\n" + 
				"inner join singleinvoice_bl_dtl sbd on sbd.invoice_no = sh.invoice_no \r\n" + 
				"inner join bill_of_lading_hdr blhdr on blhdr.bl_no = sbd.bl_no \r\n" + 
				"inner join voyage v on v.voyage_id = sbd.voyage\r\n" + 
				"inner join mlo_master mlo on mlo.acct_head_code = sh.customer\r\n" + 
				"inner join quotation_port_pair qpp on qpp.pol = blhdr.pol\r\n" + 
				"inner join payer_master pm on pm.payer_code = qpp.shipper_id\r\n" + 
				"where sh.invoice_no = '"+invoiceno+"' and qpp.quotation_no  = '"+quotno+"'";

		return GET_REBILL_HDR;
	}

	public static final String GET_QUOT_SUR = "select distinct surcharge_id from quotation_container_charges where quotation_no=?  order by surcharge_id";

	public final static String surchargeNew = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=get_inv_pol(?) and qpp.pod=get_inv_fpod(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no"
			+ " union "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=get_inv_pol(?) and qpp.pod=get_inv_fpod(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " ) as temp order by surcharge_id";
	
	public static final String GET_thc_payer = "select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(mt_monitor_payer,''),'')  mt_monitor_payer,coalesce(nullif(phc_payer,''),'') phc_payer from quotation_port_pair where quotation_no= ? and pol=? and pod=?";
	
	public final static String getLumpSumRateSector = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? and sector = ? ";
	
	public final static String getLumpSumRate = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? ";
	
	public final static String getQuotSector = "select distinct sector from QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and POL = ? and pod = ? and sector = ? ";
	
	public final static String quoteChargesNewSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " union select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? and QPP.sector = ? ";
/////to be added for trans quote	
	public final static String quoteChargesNew = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " union "
			+ " select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? ";
/////to be added for trans quote
	
	public final static String getTHCRate = "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, " +
			" sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40, sum(coalesce(D45,0)) as D45, sur_name as surchargename  from  QUOTATION_CONTAINER_CHARGES qc, quotation_port_pair qpp,surcharge_master " +
			" where qpp.QUOTATION_NO like 'Q%' and qpp.QUOTATION_NO = ? " +
			" and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ?  and sur_code=qc.SURCHARGE_ID  and qc.SURCHARGE_ID= ?   group by sur_name ";
	
	public static final String containerTEUS = "select  no_of_teus from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";
	
	public final static String containerQtyNew = "select M20,M40, M45, D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,OOG_SLOT_LOSS,LOADING_ID,special,(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_20+flexi_40+imco_20+imco_40+oog_slot_loss) tot_cont from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";

	public static final String updateStatusData = "Update dispute_correction set status = 'C',remarks=? where cn_type='A' and transaction_no in(?)";

}
