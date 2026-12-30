package com.feedertech.master.legal;

public class LegalQueryUtil {

	public static final String GET_HDR_DTL = " select ob.bl_no as blNo, ob.pol as pol, ob.fpod as pod, ob.voyage_code as voyage, ob.pol_agent as polAgent, ob.delivery_agent as podAgent, ob.consigneecode as consigneeId, ob.shippercode as shipperId, ob.shippername as shipperName, obn.notify1_id as notifyParty, ob.client_id as bookingParty from outward_bls ob left join outward_bls_names obn using(bl_no) where bl_no = ?  ";
	
	public static final String GET_VESSEL_LIST = " select * from fn_get_legal_claim_vessel_dropdown(?) ";
	
	public static final String GET_VOYAGE_LIST = " select * from fn_get_legal_claim_voyage_dropdown(?, ?) ";

	public static final String GET_CONTAINER_DETAILS = " select * from fn_get_legal_claim_container_details(?, ?, ?) ";

	public static final String GET_CUSTOMER_LIST = " select distinct client_id as id, cust_short_name || '-' || cust_name as text from outward_bls ob join customer_master cm on cm.cust_code = ob.client_id where ob.bl_no = ? ";
	
	public static final String GET_CLAIM_TYPE_LIST = " select ct_name as id, ct_name as text from claim_type where ct_name is not null order by ct_name ";
	
	public static final String GET_TERMINAL_LIST = " select port_code as id, port_code || '-' || port_name as text from port_master ";	
	// tariff
	public static final String GENERATE_LEGAL_TARIFF_CODE = " SELECT CASE WHEN MAX(lctc_code) IS NULL THEN 'LCTC000001' ELSE 'LCTC' || LPAD(CAST((MAX(SUBSTRING(TRIM(lctc_code), 5)::INTEGER) + 1) AS TEXT), 6, '0') END AS lctc_code FROM legal_claims_tariff_hdr ";
	
	public static final String SAVE_HDR_TARIFF = " insert into legal_claims_tariff_hdr (lctc_code, agent_id, terminal, valid_from, valid_till, created_date, created_by) values (?, ?, ?, to_date(?, 'dd/MM/yyyy'), to_date(?, 'dd/MM/yyyy'), now(), ?) returning lctc_code ";
	
	public static final String SAVE_DTL_TARIFF = " insert into legal_claims_tariff_dtl (lctc_code, container_type, claim_type, currency, free_days, rate) values (?, ?, ?, ?, ?, ?) returning id";

	public static final String CHECK_OVERLAP_TARIFF = " select * from fn_check_overlap_legal_claim_tariff(?, ?, ?, ?, ?) ";
	
	public static final String GET_OVERLAP_TARIFF = " select * from fn_get_overlap_legal_claim_tariff(?, ?, ?, ?, ?) ";

	
	// legal claim
	// Item D (2026-05-08): added payout + payout_doc_path for Request-to-Close workflow
	// Item 10 (Option A, 2026-05-08): added insurance_policy_no
	// Manager approval routing (2026-05-08): added approver_id + approval_status
	public static final String SAVE_HDR = " insert into legal_claims_hdr(claims_code,claims_blno,policy_deductible,claim_type,claimable_container,incident_date,ves_voy,pol,pod,shipper,consignee,notify_party,pol_agent,pod_agent,remarks,created_date,created_by, damage_situation_desc, currency, policy_deductable_amount, policy_deductable_amount_usd, booking_party,claiming_id,ex_rate,claim_amount, claim_amount_usd, expected_pay_out, payout, payout_doc_path, insurance_policy_no, approver_id, approval_status) values (?, ?, ?, ?, ?, to_date(?,'dd/MM/yyyy'), ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), ?, ?, ?, ?, ?, ?,?,?,?,?,?,?,?,?,?,?) returning claims_id ";
	
	public static final String SAVE_DTL = " insert into legal_claims_dtl(claims_code,proximate_cause,liable_party,description,incedent_summary,storage_startdate,freedays,legal_stage,tot_claimable_container,days_accrued,is_survey,survey_type) values (?, ?, ?, ?, ?, to_date(?, 'dd/MM/yyyy'), ?, ?, ?, ?, ?, ?) returning claims_dtl_id ";

//	public static final String SAVE_CONTAINER_DTL = " insert into legal_claims_condtl(claims_code, container_number, container_id, container_type, cargo_desc, slot_operator, stc_date, rvc_date, claim_type, storage_date, cost_perday, total_cost, total_days, return_date) values (?, ?, ?, ?, ?, ?, to_date(?, 'dd/MM/yyyy'), to_date(?, 'dd/MM/yyyy'), ?, to_date(?, 'dd/MM/yyyy'), ?, ?, ?, to_date(?, 'dd/MM/yyyy')) returning claims_condtl_id ";
	
	public static final String SAVE_CONTAINER_DTL = "insert into legal_claims_condtl(claims_code, container_number, container_id, container_type, cargo_desc, slot_operator, stc_date, rvc_date, claim_type, storage_date, cost_perday, return_date, valid_till, total_days, free_days, currency, exg_rate, total_cost, total_cost_usd,current_status) values (?, ?, ?, ?, ?, ?, to_date(?, 'dd/MM/yyyy'), to_date(?, 'dd/MM/yyyy'), ?, to_date(?, 'dd/MM/yyyy'), ?, to_date(?, 'dd/MM/yyyy'), to_date(?, 'dd/MM/yyyy'), ?, ?, ?, ?, ?, ?,?) returning claims_condtl_id ";

	public static final String GENERATE_LEGAL_CODE = "SELECT 'SFS/LEGAL/' || EXTRACT(YEAR FROM NOW()) || '/' || LPAD(COALESCE(MAX(RIGHT(claims_code, 5))::int + 1, 1)::varchar, 5, '0' ) AS lctc_code FROM legal_claims_hdr WHERE claims_code ILIKE 'SFS/LEGAL/' || EXTRACT(YEAR FROM NOW()) || '/%';";

	public static final String SAVE_DOCUMENT_DTL = " insert into legal_claims_doc(claims_code, document_type, file_name, file_path, category, uploaded_by, uploaded_date, notes) values(?, ?, ?, ?, ?, ?, now(), ?) returning claims_follow_id ";
	
	public static final String SAVE_FOLLOW_UP_DTL = " insert into legal_claims_followup(claims_code, followup_date, remarks, next_action, followed_by, exposure) values (?, to_timestamp(?, 'dd/MM/yyyy hh:mi'), ?, ?, ?, ?) returning claims_follow_id ";

	public static final String UPDATE_FOLLOW_UP_DTL = " update legal_claims_followup set followup_date = to_timestamp(?,'dd/MM/yyyy hh:mi'), remarks = ?, next_action = ?, followed_by = ?, exposure = ? where claims_follow_id = ?";

	// Item D (2026-05-08): added payout + payout_doc_path for Request-to-Close workflow
	// Item 10 (Option A, 2026-05-08): added insurance_policy_no
	// Manager approval routing (2026-05-08): added approver_id, approver name, approval_status, approval_remarks, approval_date
	// 2026-05-08: also return created_by so the front-end can gate the Generate Receipt button to the claim creator (User A) only.
	public static final String EDIT_HDR = " select claims_blno as blNo, split_part(ves_voy, '-', 1) as vessel, ves_voy as voyage, pol as pol, pod as pod, shipper as shipperId, shippername as shipperName, consignee as consigneeId, notify_party as notifyParty, pol_agent as polAgent, pod_agent as podAgent, damage_situation_desc as damageDescription, currency as currency, policy_deductable_amount as policyDeductableAmount, policy_deductable_amount_usd as policyDeductableAmountUsd, proximate_cause as proximateCause, liable_party as partyLiable, description as descriptionOfClaim, incedent_summary as briefSummaryOfClaim, to_char(storage_startdate, 'dd/MM/yyyy') storageStartDate, freedays as freeDays, legal_stage as legalStage, tot_claimable_container as totalContainers, days_accrued as dateAccured, is_survey as survey, survey_type as surveyType, claim_type as claimType,to_char(incident_date, 'dd/MM/yyyy') as incidentDate,legal_stage as legalStage, booking_party as bookingParty,lch.ex_rate exchangeRate, claim_amount as claimedAmount, claim_amount_usd as claimedAmountUsd, expected_pay_out as expectedPayOut, payout as payout, payout_doc_path as payoutDocPath, insurance_policy_no as insurancePolicyNo, lch.approver_id as approverId, em_appr.emp_name as approverName, lch.approval_status as approvalStatus, lch.approval_remarks as approvalRemarks, to_char(lch.approval_date,'dd/MM/yyyy hh24:mi') as approvalDate, lch.created_by as createdBy from legal_claims_hdr lch left join legal_claims_dtl lcd using(claims_code) left join shippers s on shippercode = lch.shipper left join employee_master em_appr on em_appr.emp_id = lch.approver_id where claims_code = ?  ";
	
	public static final String EDIT_CONTAINER_DTL = " select container_number as containerNo, container_id as containerId, container_type as containerType, cargo_desc as cargoDescription, slot_operator as slotOperator, to_char(stc_date, 'dd/MM/yyyy') as stcDate, to_char(rvc_date, 'dd/MM/yyyy') as rvcDate, claim_type as claimType, to_char(storage_date, 'dd/MM/yyyy') as storageStartDate, cost_perday as dailyCost, total_days as totalDays, to_char(return_date, 'dd/MM/yyyy') as returnDate, to_char(valid_till, 'dd/MM/yyyy') as validTill, currency as currency, exg_rate as exchangeRate, total_cost_usd as accruedCostbc, total_cost as accruedCost, free_days as freeDays ,current_status as currentStatus from legal_claims_condtl where claims_code = ?";
	
	public static final String EDIT_DOCUMENT = " select false as isNew, document_type as documentType, file_name as uploadFileName, file_path || '/' || file_name as filePath, category as category, lcd.uploaded_by || ' - ' || um.user_name as uploadedBy, to_char(uploaded_date, 'dd/MM/yyyy hh24:mi') as uploadedDate, notes from legal_claims_doc lcd left join user_master um on um.user_id = lcd.uploaded_by where claims_code = ? ";
	
	public static final String EDIT_FOLLOW_UP = " select claims_follow_id as id, to_char(followup_date, 'dd/MM/yyyy hh:mi') as followUpDate, remarks as remarks, next_action as nextAction, followed_by as followedBy, exposure as exposureAmount from legal_claims_followup where claims_code = ? order by followup_date ";

	public static final String GET_LIST = " select claims_code as claimCode, claims_blno as blNo, pod as pod from legal_claims_hdr order by created_date desc";
	
	public static final String GET_TARIFF_LIST = " select lch.lctc_code as lctcCode, lch.agent_id || '-' || em.emp_name as agent, lch.terminal as terminal, to_char(lch.valid_from, 'dd/MM/yyyy') as validFrom, to_char(lch.valid_till, 'dd/MM/yyyy') as validTill from legal_claims_tariff_hdr lch left join employee_master em on em.emp_id = lch.agent_id order by lch.lctc_code desc ";
	
	public static final String GET_DOCUMENT_TYPE_LIST = " select dt.document_id as lctcCode, dt.document_type as documentType, ct.ct_name as claimType, " +
		    " case when dt.is_mandatory then 'Yes' else 'No' end as mandatory, " +
		    " emc.emp_name as createdBy, to_char(dt.created_date, 'dd/MM/yyyy HH24:mi') as createdDate, " +
		    " emm.emp_name as modifiedBy, to_char(dt.modified_date, 'dd/MM/yyyy HH24:mi') as modifiedDate " +
		    " from document_type dt " +
		    " left join claim_type ct on ct.ct_id::varchar = dt.claim_type " +
		    " left join employee_master emc on emc.emp_id = dt.created_by " + 
		    " left join employee_master emm on emm.emp_id = dt.modified_by " + 
		    " order by dt.document_id desc ";
	
	public static final String EDIT_TARIFF = "select lch.lctc_code as lctcCode, lch.agent_id as agent, lch.agent_id || '-' || em.emp_name as agentName, lch.terminal as terminal, lch.terminal || '-' || pm.port_name as terminalName, to_char(lch.valid_from, 'dd/MM/yyyy') as validFrom, to_char(lch.valid_till, 'dd/MM/yyyy') as validTill from legal_claims_tariff_hdr lch left join employee_master em on em.emp_id = lch.agent_id left join port_master pm on pm.port_code = lch.terminal where lch.lctc_code = ? ";
	
	public static final String EDIT_DOCUMENT_TYPE = " select dt.document_id as lctcCode, dt.document_type as documentType, dt.claim_type as claimType, " +
		    " dt.is_mandatory as isMandatory, ct.ct_name as claimTypeName, " +
		    " case when dt.is_mandatory then 'Yes' else 'No' end as mandatory, " +
		    " emc.emp_name as createdBy, to_char(dt.created_date, 'dd/MM/yyyy HH24:mi') as createdDate, " +
		    " emm.emp_name as modifiedBy, to_char(dt.modified_date, 'dd/MM/yyyy HH24:mi') as modifiedDate " +
		    " from document_type dt " +
		    " left join claim_type ct on ct.ct_id::varchar = dt.claim_type " +
		    " left join employee_master emc on emc.emp_id = dt.created_by " +
		    " left join employee_master emm on emm.emp_id = dt.modified_by " +
		    " where dt.document_id = ? ";
	
	public static final String EDIT_TARIFF_DTL = " select id as id, lctc_code as lctcCode, container_type as containerType, currency as currency, free_days as freeDays, rate as rate, claim_type as claimType from legal_claims_tariff_dtl where lctc_code = ? ";

	public static final String DELETE_TARIFF_DTL = " delete from legal_claims_tariff_dtl where id::varchar in (select unnest(string_to_array(?,','))) ";
	
	public static final String UPDATE_TARIFF_HDR = " update legal_claims_tariff_hdr set agent_id = ?, terminal = ?, valid_from = to_date(?, 'dd/MM/yyyy'), valid_till = to_date(?, 'dd/MM/yyyy'), modified_by = ?, modified_date = now() where lctc_code = ? ";
	
	public static final String UPDATE_TARIFF_DTL = " update legal_claims_tariff_dtl set container_type = ?, claim_type =?, currency = ?, free_days = ?::int, rate = ?  where id = ? ";
	
	public static final String GET_CONTAINER_COST = " select lcd.currency as currency, lcd.free_days as freeDays, lcd.rate as dailyCost from legal_claims_tariff_hdr lch  inner join legal_claims_tariff_dtl lcd using(lctc_code) where lcd.container_type = ? and lcd.claim_type = ? and to_date(?, 'dd/MM/yyyy') >= lch.valid_from and to_date(?, 'dd/MM/yyyy') <= lch.valid_till and lch.terminal = ? and lch.agent_id = ? ";
	
	// Item D (2026-05-08): added payout + payout_doc_path for Request-to-Close workflow
	// Item 10 (Option A, 2026-05-08): added insurance_policy_no
	// Manager approval routing (2026-05-08): roundtrip approver_id + approval_status.
	// On a resubmit after rejection, the JS sets approval_status back to PENDING.
	public static final String UPDATE_HDR = " update legal_claims_hdr set policy_deductable_amount_usd=?, modified_by = ?, modified_date = now(), claim_amount = ?, claim_amount_usd = ?, expected_pay_out = ?, payout = ?, payout_doc_path = ?, insurance_policy_no = ?, approver_id = ?, approval_status = ? where claims_code = ? ";
	
	public static final String UPDATE_DTL = " update legal_claims_dtl set legal_stage = ? where claims_code = ? ";

	public static final String GET_BL_LIST = " select bl_no as blno,bl_no as id,bl_no as text from outward_bls ";

	public static final String GET_LEGAL_STAGE = "select legal_code as id,legal_name as text from legal_stage order by flow_order_no asc";

	public static final String GET_old_FlowOrder = "select ls.flow_order_no from legal_claims_dtl lc left join legal_stage ls on ls.legal_code = lc.legal_stage where claims_code =?";

	public static final String GET_new_FlowOrder = "select flow_order_no from legal_stage where legal_code =?";

	public static final String GET_BL_DTL = "select distinct on (ob.bl_no)  to_char(dtl_date,'dd/mm/yyyy HH24:MI')  as incidentDate,dtl.currency currency,split_part(voyage_code, '-', 1) vessel,ob.bl_no as blNo, ob.pol as pol, ob.fpod as pod, ob.voyage_code as voyage, ob.pol_agent as polAgent, ob.delivery_agent as podAgent, ob.consigneecode as consigneeId, ob.shippercode as shipperId, ob.shippername as shipperName, obn.notify1_id as notifyParty, ob.client_id as bookingParty,'1' as claimType,dtl.remarks damageDescription,invoice_to partyLiable,exchange_rate exchangeRate from outward_bls ob left join outward_bls_names obn using(bl_no)  " + 
			"			join damage_total_loss dtl on dtl.bl_no=ob.bl_no" + 
			"			where dtl_code=ANY(string_to_array(?, ','))";

	public static final String GET_CONTAINER_DETAILS_FRM_DTL = "select * from fn_get_legal_claim_container_details_dtl(?)";

	public static final String UPDATE_CONTAINER_DTL =" update legal_claims_condtl set total_cost = ?, total_cost_usd = ?, current_status = ? where claims_code = ? and container_number = ?";

	public static final String GET_EXCEL_REPORT_LIST =  "select  h.claims_code as claimCode, h.claims_blno as blNo, "
			+ "    h.pol as pol,h.pod as pod, ct.ct_name as claimType, "
			+ "    to_char(h.incident_date, 'dd/MM/yyyy') as incidentDate, ls.legal_name as legalStage "
			+ "	from legal_claims_hdr h left join legal_claims_dtl d  on h.claims_code::text = d.claims_code "
			+ "	left join legal_stage ls on ls.legal_code::text = d.legal_stage "
			+ "	left join claim_type ct  on ct.ct_id::text = h.claim_type  order by h.created_date desc";
	
	public static final String GET_BL_DTL_BY_BLNO = "select distinct on (ob.bl_no)  to_char(discharge_date,'dd/mm/yyyy HH24:MI')  as incidentDate,\r\n" + 
			"am.agent_curr_code currency,split_part(voyage_code, '-', 1) vessel,ob.bl_no as blNo, ob.pol as pol, ob.fpod as pod, ob.voyage_code as voyage, ob.pol_agent as polAgent, ob.delivery_agent as podAgent, ob.consigneecode as consigneeId, ob.shippercode as shipperId, ob.shippername as shipperName, obn.notify1_id as notifyParty, ob.client_id as bookingParty,'1' as claimType --dtl.remarks damageDescription,\r\n" + 
			"--invoice_to partyLiable,exchange_rate exchangeRate \r\n" + 
			"from outward_bls ob \r\n" + 
			"left join outward_bls_names obn using(bl_no)\r\n"
			+ "left join discharge_dtl dd on dd.bl_no = ob.bl_no\r\n" + 
			"left join discharge d on d.discharge_id = dd.discharge_id " + 
			"left join agent_master am on am.agent_code = ob.delivery_agent\r\n" + 
			"where ob.bl_no=?";
	
	public static final String GET_CONTAINER_DETAILS_FRM_DTL_BY_BLNO = "select * from fn_get_legal_claim_container_details_dtl_by_bl(?, ?)";

	public static final String GET_EVIDENCE_READINESS_TRACKER_LIST = "select * from fn_get_evidence_readiness_tracker_list(?, ?) ";

	public static final String SAVE_HDR_DOCUMENT_TYPE = " insert into document_type(document_type, claim_type, is_mandatory, created_by, created_date) values (?, ?, ?, ?, now()) ";
	
	public static final String UPDATE_DOCUMENT_TYEPE_HDR = " update document_type set claim_type = ?, document_type = ?, is_mandatory = ?, modified_by = ?, modified_date = now() where document_id = ? ";

	public static final String DELETE_DOCUMENT_TYPE = "delete from document_type where document_id = ? ";

	public static final String GET_AGENT_LIST = " select emp_id as id, emp_id || '-' || emp_name as text from employee_master where login_flag = 'A' ";

	// Item 12: lookup container info by container number for the manual + Add Container flow on Legal Claim
	public static final String GET_CONTAINER_INFO_BY_NO =
		" select c.container_number as containerNo, "
		+ " c.container_type as containerType, "
		+ " case when c.is_own = true then 'OWN' else 'SOC' end as ownerType "
		+ " from container c where upper(c.container_number) = upper(?) limit 1 ";

	// Item 10 (Option A, 2026-05-08):
	// Insurance policy dropdown for Legal Claim — only currently-valid policies.
	// 2026-05-22 (UAT review): the Insurance Master screen was merged into
	// Insurance Documents Register, so the policy header now lives in
	// insurance_documents_register and the deductibles in *_register_dtl.
	public static final String GET_INSURANCE_POLICY_LIST =
		" select policy_number as id, "
		+ " policy_number || ' - ' || coalesce(insurance_type,'') || ' (' || coalesce(insurance_company,'') || ')' as text "
		+ " from insurance_documents_register "
		+ " where upper(coalesce(policy_status,'ACTIVE')) = 'ACTIVE' "
		+ " order by policy_number ";

	// 2026-05-22: lookup deductible by (policy_number, claim_type) from the merged tables.
	// nil_deductible flips the amount to 0.
	public static final String GET_DEDUCTIBLE_BY_POLICY_AND_CLAIM_TYPE =
		" select case when coalesce(imd.nil_deductible,false) = true then 0 "
		+ "             else coalesce(imd.deductible_amount_usd, 0) end as deductibleUsd "
		+ " from insurance_documents_register idr "
		+ " join insurance_documents_register_dtl imd on imd.ins_doc_id = idr.ins_doc_id "
		+ " where idr.policy_number = ? and imd.claim_type = ? "
		+ " limit 1 ";

	// Manager approval routing (2026-05-08)
	// Employee dropdown for choosing the approver.  login_flag='A' = active user.
	public static final String GET_EMPLOYEE_LIST =
		" select emp_id as id, emp_id || ' - ' || emp_name as text "
		+ " from employee_master where login_flag = 'A' order by emp_name ";

	// Find the legal_stage code whose legal_name = ? (used to resolve "Closed" at runtime
	// from inside the approveClaim() service so we never hardcode L0003).
	public static final String GET_LEGAL_STAGE_CODE_BY_NAME =
		" select legal_code from legal_stage where legal_name = ? limit 1 ";

	// On approve: status APPROVED + date now; UI uses the resolved Closed stage code on legal_claims_dtl.
	public static final String APPROVE_CLAIM =
		" update legal_claims_hdr set approval_status = 'APPROVED', approval_remarks = ?, approval_date = now(), modified_by = ?, modified_date = now() "
		+ " where claims_code = ? and approver_id = ? and approval_status = 'PENDING' ";

	// On approve: also flip the legal_stage in legal_claims_dtl to "Closed".
	public static final String APPROVE_CLAIM_STAGE =
		" update legal_claims_dtl set legal_stage = ? where claims_code = ? ";

	// On reject: REJECTED + remarks; stage stays at "Request to Close" so the user can revise.
	public static final String REJECT_CLAIM =
		" update legal_claims_hdr set approval_status = 'REJECTED', approval_remarks = ?, approval_date = now(), modified_by = ?, modified_date = now() "
		+ " where claims_code = ? and approver_id = ? and approval_status = 'PENDING' ";
	
	public static final String GET_CURRENCY_LIST = " select currency_code as id, currency_code || '-' || currency_name as text from currency_master ";

	public static final String GET_CONTAINER_TYPE_LIST = " select container_type as id, container_type as text from container_type_master ";

	// Tracking tab (2026-07-27): stage-history log backing the timeline widget.
	// One row is inserted per legal_stage transition (see save()/update()/approveClaim() in
	// LegalDaoImpl) so the tab can show who moved the claim to each stage and when.
	public static final String SAVE_STAGE_LOG =
		" insert into legal_claims_stage_log(claims_code, legal_stage, changed_by, remarks) values (?, ?, ?, ?) ";

	public static final String GET_STAGE_LOG =
		" select ls.legal_code as stageCode, ls.legal_name as stageName, ls.flow_order_no as flowOrder, "
		+ "   log.changed_by || ' - ' || um.user_name as changedBy, "
		+ "   to_char(log.changed_date, 'dd/mm/yyyy hh12:mi AM') as changedDate, log.remarks as remarks "
		+ " from legal_claims_stage_log log "
		+ " left join legal_stage ls on ls.legal_code = log.legal_stage "
		+ " left join user_master um on um.user_id = log.changed_by "
		+ " where log.claims_code = ? "
		+ " order by log.changed_date asc ";


}
