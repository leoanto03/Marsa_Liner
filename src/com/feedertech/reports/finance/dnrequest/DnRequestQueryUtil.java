package com.feedertech.reports.finance.dnrequest;

public class DnRequestQueryUtil {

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

	public static final String VIEW_REBILL = "select replace('WK-'|| to_char(wk,'00'),' ','') week,creditnoteno creditnoteNo,to_char(creditnotedt,'dd-mm-yyyy') creditnoteDt,payer payer,cnnarration narration,trunc(coalesce(cnamountbc,0),2) bcAmt,companycode cmpyCode,companyname cmpyName,createdby createdBy,to_char(createddt,'dd-mm-yyyy') createdDt,invoiceno invoiceNo,to_char(invoicedt,'dd-mm-yyyy') invoiceDt,trunc(coalesce(invamt,0),2) invoiceAmt,trunc(coalesce(cnamountbc,0),2) creditnoteAmt,rebilledinvoice rebilledInv ,trunc(coalesce(rebilledamt,0),2) rebilledAmt,trunc(coalesce(gainorloss,0),2) gainorloss,vessel vessel,voyage voyage,pol pol,pod pod,trunc(coalesce(thc,0),2) thc,trunc(coalesce(dfswap,0),2) df,cnstatus status  from vw_rebilled_dn_details(?, ? ";

	public static final String VIEW_CUSCARD = "select cusomer mloName,payerid payer,invoiceno invoiceNo,invoicedt invoiceDt,coalesce(invoiceamt,0) invoiceAmt,coalesce(paid,0) paid,coalesce(balance,0)  balance from vw_customer_card_pending(?,?,?,?,?)";

	public static final String INVOICE_LIST = "with inv as( " + " select invoice_no as invoice_no from singleinvoice_hdr " + " union select invoice_no from generalinvoice_hdr "
			+ " union select transaction_no from transactions_in_old " + " union select invoice_no from phc_invoice_hdr "
			+ " )select invoice_no as id,invoice_no as text,(select count(*) from dn_request where dn_request.invoice_no=inv.invoice_no) as count from inv where invoice_no = ?";

	public static final String INVOICE_VIEW = "with RI as ( "
			+ "										   select A.invoice_no actual_invoice, D.invoice_no rebilled_invoice, invoice_dt rebilled_dt, total rebilled_amt,si_company_code as companyCode from "
			+ "										    (select invoice_no, bl_no from singleinvoice_bl_dtl where bl_no like '%A') A "
			+ "										    left outer join "
			+ "										    (select bl_no, invoice_no, h.invoice_dt::date, total,si_company_code from  singleinvoice_bl_dtl "
			+ "										   join singleinvoice_hdr h using (invoice_no)) D "
			+ "										    on A.bl_no = D.bl_no ||'A' "
			+ "										    UNION "
			+ "										      "
			+ "										    select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "										    from singleinvoice_bl_dtl sbl "
			+ "										    join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "										    join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no "
			+ "										    UNION "
			+ "										      "
			+ "										    select sbl.invoice_no, gbl.invoice_no, h.invoice_dt, h.bc_amount,h.gi_company_code "
			+ "										    from general_invoice_bl sbl "
			+ "										    join general_invoice_bl gbl on sbl.bl_no = gbl.bl_no "
			+ "										    join generalinvoice_hdr h on gbl.invoice_no = h.invoice_no join generalinvoice_hdr h1 on sbl.invoice_no = h1.invoice_no where gbl.invoice_no <> sbl.invoice_no and h1.invoice_dt::date<h.invoice_dt::date "
			+ "										  "
			+ "										    UNION "
			+ "										  select  oldInv.invoice_no,array_to_string(array_agg(newInvHdr.invoice_no), ',') newinvoice_no, oldInv.invoice_dt newInvHdrinvoice_dt, sum(newInvHdr.total) total,oldInv.si_company_code  from correction_advise "
			+ "										  inner join singleinvoice_hdr oldInv on correction_advise.invoice_no=oldInv.invoice_no "
			+ "							  inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "							   inner join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id "
			+ "							  inner join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no "
			+ "							  inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no "
			+ "								  									    where correction_advise_detail.ref_loading_id is not null  group by oldInv.invoice_no,oldInv.si_company_code "
			+ "								 "
			+ "										) "
			+ "										,si as ( "
			+ "										        SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
			+ "										        p.payer_name payer,quotation_no quoNo, vessel_id vessel ,v.voyage_id voyage, "
			+ "										        sector_id service,bill_of_lading_hdr.pol pol ,bill_of_lading_hdr.pod pod,bill_of_lading_hdr.fpod,   rebilled_invoice rebInvNo ,sh.si_company_code companyCode,to_char(ls.sailing_dt,'dd/mm/yyyy') shipDate "
			+ "										        FROM singleinvoice_hdr sh "
			+ "										        LEFT JOIN mlo_master m ON customer = m.acct_head_code "
			+ "										        LEFT JOIN payer_master p ON agent = p.acct_head_code "
			+ "										        LEFT JOIN singleinvoice_bl_dtl sb using (invoice_no) "
			+ "										        LEFT JOIN voyage v ON v.voyage_id = sb.voyage "
			+ "										        LEFT JOIN bill_of_lading_hdr   using (bl_no) "
			+ " "
			+ "left join loading_summary ls on ls.loading_id = bill_of_lading_hdr.loading_no "
			+ "						         "
			+ "LEFT JOIN RI on sh.invoice_no = actual_invoice "
			+ "						 "
			+ "										) "
			+ "										    , gi as ( "
			+ "										       select gi.invoice_no, invoice_dt::DATE, m.mlo_short_name mlo ,p.payer_name payer , "
			+ "										        quotation_no ,vessel ,voyage_code ,sector ,gi.pol ,gi.pod ,gi.fpod,rebilled_invoice::text rebInvNo,gi_company_code companyCode,to_char(ls.sailing_dt,'dd/mm/yyyy') as shipDate "
			+ "										        from generalinvoice_hdr gi "
			+ "										        left join  mlo_master m on customer = m.acct_head_code "
			+ "										        LEFT JOIN payer_master p ON mlo = p.acct_head_code "
			+ "										        LEFT JOIN RI on gi.invoice_no = actual_invoice "
			+ "left join  general_invoice_bl gb on  gb.invoice_no = gi.invoice_no "
			+ " "
			+ "left join  bill_of_lading_hdr bl on gb.bl_no = bl.bl_no "
			+ " "
			+ "left join  loading_summary ls on ls.loading_id = bl.loading_no "
			+ "										     "
			+ ") "
			+ "										    , phc as ( "
			+ "										        select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_name, "
			+ "										        ''::text as quoNo,vessel as vessel,voyage as voyage,v.sector_id as service,pol as pol,pod as pod,pod as fpod,''::text as rebInvNo,phc_company_code  companyCode,''::text shipDate "
			+ "										        from phc_invoice_hdr ph " + "										        left join  mlo_master m on customer = m.acct_head_code "
			+ "										        LEFT JOIN payer_master p ON payer = p.acct_head_code " + "										        left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
			+ "										        LEFT JOIN voyage v ON v.voyage_id = pb.voyage " + "										    ) " + "										    , transaction as ( "
			+ "										        select transaction_no, transaction_dt,m.mlo_short_name,p.payer_name, "
			+ "										        ''::text as quoNo, v.vessel_id,voyage,sector,pol,pod,pod as fpod,''::text as rebInvNo,company_code companyCode,''::text shipDate "
			+ "										        from transactions_in_old t " + "										        left join mlo_master m on new_mlo_code = m.acct_head_code "
			+ "										        LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code " + "										        LEFT JOIN voyage v ON v.voyage_id = t.voyage "
			+ "										    ) " + "										,R as ( " + "										    select * from si  union  select * from gi  union  select * from phc union select * from transaction "
			+ "										) " + "										select * from R where invoiceNo = ?";

	public static final String CN_NUM = "SELECT  CASE WHEN MAX(dn_req_no) IS NULL  THEN 'DNREQ1800001' ELSE rpad(MAX(dn_req_no),5,'DNREQ')|| ? || lpad(cast(cast((SUBSTRING(MAX(dn_req_no),8)) as int)+1  as text),5,'0') END FROM dn_request";

	public static final String SAVE_CN = "insert into dn_request(            dn_req_no, dn_type, cate_dn, detailed_exp, pri_comm, req_office,"
			+ "            department, person, approval, created_by, created_date, revised_quo,            date_raised, invoice_no,invoice_dt,currency_code,exchange_rate,account_name,company_code,dn_amount,rebill,payer_id,penalty,rebilled_invoice) values(?,?,?,?,?,?,?,?,?,?,now(),?,to_date(?,'dd-mm-yyyy'),?,to_date(?,'dd-mm-yyyy'),?,?,get_payer_account(get_payer_code(?)),?,?,?,?,?,?)";

	public static final String UPDATE_CN = "update dn_request set dn_type = ?,cate_dn = ?,detailed_exp = ?,pri_comm = ?,req_office = ?,department = ?,person = ?,approval = ?,revised_quo = ?,date_raised = to_date(?,'dd/mm/yyyy'),modified_by=?,modified_date=now(),invoice_dt = to_date(?,'dd/mm/yyyy'),currency_code=?,exchange_rate=?,account_name=get_payer_account(get_payer_code(?)) ,dn_amount=?,rebill=?,payer_id=?,penalty=?,company_code=? where dn_req_no = ?";

	public static final String UPDATE_REJECT = " update dn_request set approval = 'Rejected' where dn_req_no = ?";

	public static final String APPROVE_CN = "update dn_request set dn_type = ?,cate_dn = ?,detailed_exp = ?,pri_comm = ?,req_office = ?,department = ?,person = ?,approval = ?,revised_quo = ?,date_raised = to_date(?,'dd/mm/yyyy'),approved_by=?,approved_date=now(),invoice_dt = to_date(?,'dd/mm/yyyy'),currency_code=?,exchange_rate=?,account_name=get_payer_account(get_payer_code(?)),dn_amount=?,rebill=?,payer_id=?,penalty=?,company_code=? where dn_req_no = ?";

	
	public static final String LIST_CN =

			"with t as( select approval status, dn.dn_req_no,dn.created_by,dn.company_code, dn.modified_by pricingedit ,invoice_no invoiceNo,case when approve_status='Y' then debit_note_no else '' end creditNoteNo, dn_req_no cnReqNo,to_char(dn.created_date,'dd/mm/yyyy') createdDt,emp_name createdBy, coalesce(d.dept_name,dn.department) as department,person person, "
					+ "	 case when upper(rebill)='YES' and dn_type='F' and approval ='Pending for Rebill' "
					+ "	then (case when (select count(rebillinvoiceNo) from fn_dn_invdetail (invoice_no))<>0 and "
					+ "	 (select count(*) from(select count(newInvHdr.invoice_no) from correction_advise inner join correction_advise_detail "
					+ "	 on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
					+ "	left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl "
					+ "	 on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
					+ "	on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no where correction_advise_detail.ref_loading_id is not null "
					+ "	 and correction_advise.invoice_no =dn.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no, "
					+ "	bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no) =0)r)=0 then 'Pending for 2nd level approval' else approval end ) "
					+ "	 when (approve_status like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval' else approval end approval "
					+ " "
					+ "	from dn_request dn inner join employee_master e on e.emp_id = dn.created_by left join debitnote_temp_hdr on debitnote_no=debit_note_no "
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
					+ ",t.* from t";
	
	
	public static final String EDIT_CN = "with RI as ( "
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
			+ "    UNION "
			+ "  select  oldInv.invoice_no,array_to_string(array_agg(newInvHdr.invoice_no), ',') newinvoice_no, oldInv.invoice_dt newInvHdrinvoice_dt, sum(newInvHdr.total) total,oldInv.si_company_code  from correction_advise"
			+ "  inner join singleinvoice_hdr oldInv on correction_advise.invoice_no=oldInv.invoice_no"
			+ "  inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no"
			+ "  inner join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id"
			+ "  inner join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no"
			+ "  inner join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no"
			+ "  									    where  correction_advise_detail.ref_loading_id is not null  group by oldInv.invoice_no,oldInv.si_company_code"
			+ ") "
			+ ",si as ( "
			+ "        SELECT sh.invoice_no invoiceNo,sh.invoice_dt::DATE invoiceDate,m.mlo_short_name mlo, "
			+ "        p.payer_short_name payer,quotation_no quoNo, vessel_id vessel ,voyage_id voyage, "
			+ "        sector_id service,pol pol ,pod pod, fpod,  rebilled_invoice rebInvNo ,sh.si_company_code companyCode"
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
			+ "        quotation_no ,vessel ,voyage_code ,sector ,pol ,pod ,fpod,rebilled_invoice::text rebInvNo,gi_company_code companyCode "
			+ "        from generalinvoice_hdr gi "
			+ "        left join  mlo_master m on customer = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON mlo = p.acct_head_code "
			+ "        LEFT JOIN RI on gi.invoice_no = actual_invoice "
			+ "    ) "
			+ "    , phc as ( "
			+ "        select ph.invoice_no,ph.invoice_dt::date,m.mlo_short_name ,p.payer_short_name, "
			+ "        ''::text as quoNo,vessel as vessel,voyage as voyage,v.sector_id as service,pol as pol,pod as pod,pod fpod,''::text as rebInvNo,phc_company_code  companyCode"
			+ "        from phc_invoice_hdr ph "
			+ "        left join  mlo_master m on customer = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON payer = p.acct_head_code "
			+ "        left join phc_invoice_bl_dtl pb on ph.invoice_no = pb.invoice_no "
			+ "        LEFT JOIN voyage v ON v.voyage_id = pb.voyage "
			+ "    ) "
			+ "    , transaction as ( "
			+ "        select transaction_no, transaction_dt,m.mlo_short_name,p.payer_short_name, "
			+ "        ''::text as quoNo, v.vessel_id,voyage,sector,pol,pod,pod fpod,''::text as rebInvNo,company_code companyCode"
			+ "        from transactions_in_old t "
			+ "        left join mlo_master m on new_mlo_code = m.acct_head_code "
			+ "        LEFT JOIN payer_master p ON new_payer_code = p.acct_head_code "
			+ "        LEFT JOIN voyage v ON v.voyage_id = t.voyage "
			+ "    ) "
			+ ",R as ( "
			+ "    select * from si  union  select * from gi  union  select * from phc union select * from transaction "
			+ ") ,cnReq as( "
			+ "    select dn_req_no cnReqNo,dn_type cnType,case when dn_type = 'F' then 'Full CN' when dn_type = 'P' then 'Partial CN' end cnType1,cate_dn catCN,case when cate_dn = 'C' then 'COD' when cate_dn = 'M' then 'INCORRECT MLO' when cate_dn = 'P' then 'INCORRECT PAYER'"
			+ " when cate_dn = 'TI' then 'INCORRECT TDR INPUT' when cate_dn = 'DB' then 'INCORRECT DF BILLING' when cate_dn = 'RD' then 'RATE DISPUTE'"
			+ " when cate_dn = 'SE' then 'SYSTEM ERROR' when cate_dn = 'W' then 'WAIVER' end as catCN1,detailed_exp expCN,pri_comm priCom,req_office reqFee,department department,person person,approval approval,dn_request.created_by createdby, "
			+ "    dn_request.created_date,revised_quo revQuo,to_char(date_raised,'dd/mm/yyyy') dateRaised,invoice_no,null_or_empty(dn_amount,0) cnamount,rebill,debit_note_no creditnoteno,null_or_empty(debitnote_temp_hdr.bc_amount,0) creditNoteamount,null_or_empty(dn_request.penalty,0) penalty ,dn_request.payer_id penaltypayer,get_payer_shortname(dn_request.payer_id)  penaltypayername from dn_request"
			+ " left join (select sum(debitnote_amountusd) bc_amount,debitnote_no from debitnote_temp_dtl group by debitnote_no) debitnote_temp_hdr  on debitnote_no =debit_note_no"
			+ "    where dn_req_no = ? " + ")  " + "select * from cnReq " + "left join r on invoiceNo = cnReq.invoice_no";

	public static final String sGetInvoiceNumber = "SELECT invoiceNo as id,invoiceNo as text,invoiceNo,invoiceDate,currencyCode, exgRate,invoiceAmount "
			+ "from (With t2 as (select invoiceNo,invoiceDate,currencyCode, exgRate, "
			+ "coalesce(invoiceAmount,0) invoiceAmount, coalesce(sum(cred.bc_amount),0) creditnoteAmount "
			+ "from (select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, BC_AMOUNT invoiceAmount from GENERALINVOICE_HDR where INVOICE_NO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount from SINGLEINVOICE_HDR where INVOICE_NO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount from PHC_INVOICE_HDR where INVOICE_NO=? UNION "
			+ "select TRANSACTION_NO as invoiceNo,TO_CHAR(TRANSACTION_DT,'DD/MM/YYYY') invoiceDate,CURRENCY as currencyCode, "
			+ "EXCHANGE_RATE as exgRate, BC_AMOUNT invoiceAmount from TRANSACTIONS_IN_OLD where TRANSACTION_NO=? UNION "
			+ " select DEBITNOTE_NO, TO_CHAR(DEBITNOTE_DATE,'DD/MM/YYYY'), DEBITNOTE_CURRENCY, DEBITNOTE_EXCHANGE_RATE,BC_AMOUNT "
			+ " from DEBITNOTE_HDR WHERE DEBITNOTE_NO=?) T1 " + "LEFT JOIN debitnote_TEMP_HDR cred on cred.debitnote_invoice_no = t1.invoiceNo "
			+ "group by invoiceNo, invoiceDate, currencyCode,exgRate,  invoiceAmount) "
			+ "select invoiceNo,invoiceDate, currencyCode, exgRate, (invoiceAmount) invoiceAmount from t2) t3 " + "where invoiceAmount>0";

	public static final String saveCreditNoteDetailData = " INSERT INTO dn_request_dtl(debitnote_NO,debitnote_ACCOUNT_HEAD,debitnote_CURRENCY,debitnote_EXCHNAGE_RATE, "
			+ " debitnote_AMOUNT,debitnote_NARRATION,debitnote_AMOUNTUSD,debitnote_SLNO ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String DELETE_CN_DTL = "delete from dn_request_dtl where debitnote_NO=?";

	public static final String GET_CN_DTL_EDIT = "select debitnote_ACCOUNT_HEAD as crdtlAccountHead,debitnote_AMOUNT as tcamount,debitnote_NARRATION as narration, "
			+ " debitnote_AMOUNTUSD as bcamount,debitnote_SLNO as seNo,SUB_ACCOUNT_CODE as subAcctCode,EMPLOYEE as employeeCode, "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ " QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode, "
			+ " VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode FROM dn_request_dtl WHERE debitnote_NO= ? ";

	public static final String UPDATE_TC_AMOUNT = "UPDATE dn_request SET "
			+ " tc_amount = (SELECT sum (null_or_empty(debitnote_AMOUNT,0))  FROM dn_request_dtl where debitnote_NO=?),"
			+ " bc_amount = (SELECT sum (null_or_empty(debitnote_AMOUNTUSD,0)) FROM dn_request_dtl where debitnote_NO=?)" + " WHERE dn_req_no =? ";

	public static final String GET_CREDIT_NOTE = "select account_name accountName,account_name acctHeadName,invoice_no invoiceNo,to_char(invoice_dt,'dd/mm/YYYY') invoiceDate,currency_code currencyCode,exchange_rate exchangeRate,bc_amount totalBCAmount,tc_amount totalTCAmount,case when cate_dn='C' then 'COD' "
			+ " when cate_dn='M' then 'INCORRECT MLO'  "
			+ " when cate_dn='P' then 'INCORRECT PAYER'"
			+ " when cate_dn='TI' then 'INCORRECT TDR INPUT'"
			+ " when cate_dn='DB' then 'INCORRECT DF BILLING'"
			+ " when cate_dn='RD' then 'RATE DISPUTE'"
			+ " when cate_dn='SE' then 'SYSTEM ERROR'"
			+ " when cate_dn='W' then 'WAIVER'"
			+ "  when cate_dn='BR' then 'BAF REFUND'"
			+ " else cate_dn end narration,to_char(date_raised,'dd/mm/YYYY') creditNoteDate,company_code companyCode from dn_request where dn_req_no=?";

	public static final String DELETE_CN = "delete from dn_request where dn_req_no=?";

	public static final String DELETE_FILE = "delete from quotation_files where quotation_no=?";

	public static final String CHECK_RIGHTS = " SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID LEFT JOIN COMPANY_MAP CM on CU.COMPANY_CODE = CM.COMPANY_CODE WHERE form_code = 'F3531' and property_code in ('AU','CA') and USER_ID=? and CM.PAYMENT_COMPANY_CODE IS NOT NULL";

	public static final String UPDATE_CREDITNOTE = "update dn_request set debit_note_no  =? where dn_req_no=?";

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
			+ "    left join debitnote_hdr oldCreHdr on oldCreHdr.debitnote_invoice_no =oldInv.invoice_no "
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
			+ "    select case when approve_status='Y' then debit_note_no else '' end creditNoteNo,dn_req_no cnReqNo,dn_type cnType,case when dn_type = 'F' then 'Full CN' when dn_type = 'P' then 'Partial CN' end cnType1,cate_dn catCN,case when cate_dn = 'C' then 'COD' when cate_dn = 'M' then 'INCORRECT MLO' when cate_dn = 'P' then 'INCORRECT PAYER'"
			+ " when cate_dn = 'TI' then 'INCORRECT TDR INPUT' when cate_dn = 'DB' then 'INCORRECT DF BILLING' when cate_dn = 'RD' then 'RATE DISPUTE'"
			+ " when cate_dn = 'SE' then 'SYSTEM ERROR' when cate_dn = 'W' then 'WAIVER' end as catCN1,detailed_exp expCN,pri_comm priCom,req_office reqFee,department department,person person, dn_request.created_by createdby, "
			+ "    dn_request.created_date,revised_quo revQuo,to_char(date_raised,'dd/mm/yyyy') dateRaised,invoice_no,"
			+ "null_or_empty(dn_amount,0) cnamount,null_or_empty(dn_request.tc_amount,0) tcamount,null_or_empty(dn_request.bc_amount,0) bcamount,"
			+ "rebill ,  case when upper(rebill)='YES' and dn_type='F' and approval ='Pending for Rebill'  "
			+ "then (case when (select count(rebillinvoiceNo) from fn_dn_invdetail (invoice_no))<>0 and"
			+ " (select count(*) from(select  count(newInvHdr.invoice_no)  from correction_advise   inner join correction_advise_detail"
			+ " on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no "
			+ "left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id left join singleinvoice_bl_dtl"
			+ " on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no left join singleinvoice_hdr newInvHdr "
			+ "on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no  where  correction_advise_detail.ref_loading_id is not null "
			+ " and correction_advise.invoice_no =dn_request.invoice_no group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no,"
			+ "bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no)  =0)r)=0  then 'Pending for 2nd level approval' else approval end )"
			+ " when (approve_status  like 'N' or approve_status is null) and approval='Approved' then 'Pending for Final approval'   else approval  end   approval,"
			+ " case when cate_dn = 'C' then 'COD' when cate_dn = 'M' then 'INCORRECT MLO' when cate_dn = 'P' then 'INCORRECT PAYER'"
			+ " when cate_dn = 'TI' then 'INCORRECT TDR INPUT' when cate_dn = 'DB' then 'INCORRECT DF BILLING' when cate_dn = 'RD' then 'RATE DISPUTE'"
			+ " when cate_dn = 'SE' then 'SYSTEM ERROR' when cate_dn = 'W' then 'WAIVER' end as catCN1, "
			+ "currency_Code currencyCode,exchange_rate as exchangeRate,dn_request.company_code  from dn_request left join debitnote_temp_hdr on debitnote_no=debit_note_no  "
			+ "      " + ")  " + "select * from cnReq " + "left join r on invoiceNo = cnReq.invoice_no";

	public static String GET_REBILL_INVOICE = "select count(rebillinvoiceNo) from fn_dn_invdetail (?)";

	public static String GET_CHECK_REBILL_COMP = "select  count(newInvHdr.invoice_no)  from correction_advise  "
			+ " inner join correction_advise_detail on correction_advise_detail.fc_advise_no =correction_advise.fc_advise_no"
			+ " left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no =correction_advise_detail.ref_loading_id"
			+ " left join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no"
			+ " left join singleinvoice_hdr newInvHdr on newInvHdr.invoice_no =singleinvoice_bl_dtl.invoice_no"
			+ "  where  correction_advise_detail.ref_loading_id is not null  and correction_advise.invoice_no =?"
			+ " group by correction_advise_detail.ref_loading_id,correction_advise.invoice_no,bill_of_lading_hdr.bl_no having count(newInvHdr.invoice_no)  =0";

	public static String GET_PAYER_NAME = " select null_or_empty(payer_short_name,payer_name) from payer_master where payer_code=?";

	public static final String Get_Vessel = "select distinct vessel from dn_request_dtl where debitnote_no =?";

	public static final String Get_Voyage = "select distinct voyage from dn_request_dtl where debitnote_no =?";

	public static final String LEVEL1_APPROVE_STATUS = "select approval from dn_request  where  dn_req_no  = ?";

	public static final String Get_Rebill_payer_GI = "select mlo from generalinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_amount_GI = "select bc_amount as rebilledInvAmt from generalinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_payer_SI = "select agent from singleinvoice_hdr  where invoice_no=?";

	public static final String Get_Rebill_amount_SI = "select total as rebilledInvAmt from singleinvoice_hdr where invoice_no=?";

	public static final String Get_Rebill_payer_PHC = "select payer from phc_invoice_hdr  where invoice_no=? ";

	public static final String Get_Rebill_amount_PHC = "select total as rebilledInvAmt from phc_invoice_hdr where invoice_no=?";

	public static final String Get_Inv_amt = "select distinct total  from singleinvoice_hdr  where invoice_no  =?";

	public static final String Get_emp_id = "select created_by from dn_request where dn_req_no = ?";

	public static final String Get_emp_name = "select emp_name from employee_master where emp_id = ?";

	public static final String Get_emp_email = "select email_id from employee_master where emp_id = ?";

	public static final String getcountCA = "select count(*) from correction_advise where invoice_no = ?";

	public static final String getCANum = "select fc_advise_no from correction_advise where invoice_no = ?";

	public static final String getRefLoadingId = "select ref_loading_id from correction_advise_detail  where fc_advise_no = ?";

	public static final String getBl = "select bl_no from bill_of_lading_hdr  where loading_no = ?";

	public static final String getPol = "select pol from bill_of_lading_hdr  where loading_no = ?";

	public static final String getPod = "select pod from bill_of_lading_hdr  where loading_no = ?";

	public static final String validQuote = "select count(*) from quotation where quotation_no = ?";

	public static final String changedPayer = "select shipper_id from QUOTATION_PORT_PAIR where quotation_no  = ?";
}
