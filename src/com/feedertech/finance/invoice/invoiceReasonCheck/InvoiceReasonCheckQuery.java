package com.feedertech.finance.invoice.invoiceReasonCheck;

/**
 * SQL for the Invoice Reason Check screen.
 *
 * The structural checks below are a faithful, distilled port of the matching
 * logic in {@code PendingBLDaoImpl.getShowList} / {@code getMessage} (the
 * Pending-BL report), reduced to a single user-supplied (BL, quotation) pair.
 *
 * NOTE — columns/functions assumed from the existing match queries
 * (samplequery / BTLQUERY in InvoiceGenerateQuery and PendingBLQueryUtil):
 *   loading_summary(pol, subslot, slot, special, billing_terms, stack_type,
 *                   sailing_dt, mlo, imco_flag, flag, loading_id)
 *   bill_of_lading_hdr(bl_no, pod, fpod, pot, voyage, loading_no)
 *   voyage(voyage_id, sector_id, vessel_id)   vessel_master(vessel_code, vessel_name)
 *   quotation(quotation_no, quotation_type, container_type, container_type_billing, sub_slot)
 *   quotation_port_pair(quotation_no, pol, pod, pot, active, sector, terms_of_shipment, qpp_id)
 *   vw_quotation_details(quotation_no, pol, pod, shipper_id, sector, valid_from, valid_till, mlo_id)
 *   subslot_payer_mapping(subslot, payer)   payer_master(payer_code, payer_active)
 *   singleinvoice_bl_dtl(bl_no)   quotation_charges(quotation_no, qpp_id, surcharge_id)
 *   functions: get_port_iso(port), get_company(subslot), get_slot_code(slot)
 * If a column/function name differs in the target DB, adjust here only.
 */
public class InvoiceReasonCheckQuery {

	/* ---------------------------------------------------------------- dropdowns */

	public static final String GET_BL_LIST =
		"select h.bl_no as id, "
		+ "       h.bl_no || ' - ' || coalesce(vm.vessel_name,'') || ' / ' || coalesce(h.voyage,'') as text "
		+ "from   bill_of_lading_hdr h "
		+ "       join loading_summary l on l.loading_id = h.loading_no "
		+ "       join voyage v on v.voyage_id = h.voyage "
		+ "       left join vessel_master vm on vm.vessel_code = v.vessel_id "
		+ "where  h.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
		+ "  and  l.sailing_dt::date >= (now()::date - 180) "
		+ "order by l.sailing_dt desc, h.bl_no desc "
		+ "limit 1000 ";

	public static final String GET_QUOTATION_LIST_BY_MLO =
		"select distinct vq.quotation_no as id, "
		+ "       vq.quotation_no || coalesce(' - ' || q.quotation_type, '') as text "
		+ "from   vw_quotation_details vq "
		+ "       join quotation q on q.quotation_no = vq.quotation_no "
		+ "where  vq.mlo_id = (select l.mlo from bill_of_lading_hdr h "
		+ "                     join loading_summary l on l.loading_id = h.loading_no "
		+ "                     where h.bl_no = ?) "
		+ "order by vq.quotation_no desc "
		+ "limit 1000 ";

	public static final String GET_QUOTATION_LIST_BY_PORT =
		"select distinct vq.quotation_no as id, "
		+ "       vq.quotation_no || coalesce(' - ' || q.quotation_type, '') as text "
		+ "from   vw_quotation_details vq "
		+ "       join quotation q on q.quotation_no = vq.quotation_no "
		+ "       join bill_of_lading_hdr h on h.bl_no = ? "
		+ "       join loading_summary l on l.loading_id = h.loading_no "
		+ "where  get_port_iso(vq.pol) = get_port_iso(l.pol) "
		+ "order by vq.quotation_no desc "
		+ "limit 1000 ";

	/* ---------------------------------------------------------------- detail rows */

	public static final String GET_BL_DETAILS =
		"select h.bl_no, l.loading_id as loading_id, "
		+ "       coalesce(vm.vessel_name,'') as vessel, "
		+ "       coalesce(h.voyage,'') as voyage, "
		+ "       coalesce(v.sector_id,'') as sector, "
		+ "       coalesce(nullif(sm.sector_name,''), v.sector_id, '') as sector_name, "
		+ "       coalesce(sm.sec_company_code,'') as company_code, "
		+ "       coalesce(l.pol,'') as pol, get_port_iso(l.pol) as pol_iso, "
		+ "       coalesce(h.pod,'') as pod, get_port_iso(h.pod) as pod_iso, "
		+ "       coalesce(nullif(trim(h.fpod),''), h.pod) as fpod, "
		+ "       get_port_iso(coalesce(nullif(trim(h.fpod),''), h.pod)) as fpod_iso, "
		+ "       coalesce(nullif(get_company(l.mlo),''), l.mlo, '') as customer, "
		+ "       coalesce(l.mlo,'') as customer_code, "
		+ "       coalesce(l.slot_code,'') as slot, "
		+ "       coalesce(get_company(l.subslot),'') as sub_slot, "
		+ "       coalesce(l.subslot,'') as subslot_raw, "
		+ "       coalesce(l.stack_type,'') as stack, "
		+ "       coalesce(l.billing_terms,'') as billing_terms, "
		+ "       coalesce(l.special,'') as special_terms, "
		+ "       coalesce(l.imco_flag,'') as imco_flag, "
		+ "       coalesce(l.flag,'') as trans_flag, "
		+ "       l.wo_no as wo_no, "
		+ "       coalesce(l.shipment,'') as ship, "
		+ "       to_char(l.sailing_dt,'dd/mm/yyyy') as sailing_date "
		+ "from   bill_of_lading_hdr h "
		+ "       join loading_summary l on l.loading_id = h.loading_no "
		+ "       join voyage v on v.voyage_id = h.voyage "
		+ "       left join vessel_master vm on vm.vessel_code = v.vessel_id "
		+ "       left join sector_master sm on sm.sector_code = v.sector_id "
		+ "where  h.bl_no = ? ";

	public static final String GET_QUOTE_HEADER =
		"select q.quotation_no, "
		+ "       coalesce(q.quotation_type,'') as quote_type, "
		+ "       coalesce(q.container_type,'') as container_type, "
		+ "       coalesce(q.container_type_billing,'') as container_type_billing, "
		+ "       coalesce(q.is_prmoc,'') as is_prmoc, "
		+ "       coalesce(q.voyage,'') as quote_voyage, "
		+ "       coalesce(q.t_s_jal_act,'') as t_s_jal_act, "
		+ "       coalesce(q.sub_slot,'') as sub_slot "
		+ "from   quotation q "
		+ "where  q.quotation_no = ? ";

	/** Port pair (+ validity, payer) for the quote that matches the BL's POL/POD by ISO. */
	public static final String GET_QUOTE_PORTPAIR_FOR_BL =
		"select qp.pol as quote_pol, get_port_iso(qp.pol) as quote_pol_iso, "
		+ "       qp.pod as quote_pod, get_port_iso(qp.pod) as quote_pod_iso, "
		+ "       coalesce(qp.pot,'') as quote_pot, get_port_iso(qp.pot) as quote_pot_iso, "
		+ "       coalesce(qp.terms_of_shipment,'') as terms, coalesce(qp.sector,'') as sector, "
		+ "       coalesce(qp.active,'') as active, "
		+ "       to_char(vq.valid_from,'dd/mm/yyyy') as valid_from, "
		+ "       to_char(vq.valid_till,'dd/mm/yyyy') as valid_till, "
		+ "       coalesce(vq.shipper_id,'') as payer "
		+ "from   quotation_port_pair qp "
		+ "       left join vw_quotation_details vq on vq.quotation_no = qp.quotation_no "
		+ "            and get_port_iso(vq.pol) = get_port_iso(qp.pol) "
		+ "            and get_port_iso(vq.pod) = get_port_iso(qp.pod) "
		+ "where  qp.quotation_no = ? "
		+ "  and  get_port_iso(qp.pol) = get_port_iso(?) "
		+ "  and  get_port_iso(qp.pod) = get_port_iso(?) "
		+ "order by qp.active desc "
		+ "limit 1 ";

	/** Fallback: any port pair of the quote (so the user can see what the quote covers). */
	public static final String GET_QUOTE_PORTPAIR_ANY =
		"select qp.pol as quote_pol, get_port_iso(qp.pol) as quote_pol_iso, "
		+ "       qp.pod as quote_pod, get_port_iso(qp.pod) as quote_pod_iso, "
		+ "       coalesce(qp.pot,'') as quote_pot, get_port_iso(qp.pot) as quote_pot_iso, "
		+ "       coalesce(qp.terms_of_shipment,'') as terms, coalesce(qp.sector,'') as sector, "
		+ "       coalesce(qp.active,'') as active, "
		+ "       to_char(vq.valid_from,'dd/mm/yyyy') as valid_from, "
		+ "       to_char(vq.valid_till,'dd/mm/yyyy') as valid_till, "
		+ "       coalesce(vq.shipper_id,'') as payer "
		+ "from   quotation_port_pair qp "
		+ "       left join vw_quotation_details vq on vq.quotation_no = qp.quotation_no "
		+ "            and get_port_iso(vq.pol) = get_port_iso(qp.pol) "
		+ "            and get_port_iso(vq.pod) = get_port_iso(qp.pod) "
		+ "where  qp.quotation_no = ? "
		+ "order by qp.active desc "
		+ "limit 1 ";

	/* ---------------------------------------------------------------- reason checks */

	public static final String CHK_ALREADY_INVOICED =
		"select count(*)::int as cnt from singleinvoice_bl_dtl where bl_no = ? ";

	/**
	 * Authoritative BL &lt;-&gt; quotation link, i.e. the same view the real Invoice
	 * Generate matches on (the primary samplequery path). A row here means the BL
	 * and quote are linked for invoicing (payer / sub-slot already reconciled by the
	 * view), so sub-slot/payer mapping must NOT be re-applied as a separate gate.
	 * params: blNo, quotno
	 */
	public static final String CHK_PRIMARY_MATCH =
		"select count(*)::int as cnt from vw_bl_qt_dtls_iso where bl_no = ? and quotation_no = ? ";

	/** Active port pair matching the BL POL/POD by ISO. params: quotno, blPol, blFpodOrPod */
	public static final String CHK_PORTPAIR_ACTIVE_MATCH =
		"select count(*)::int as cnt from quotation_port_pair qp "
		+ "where qp.quotation_no = ? and qp.active = 'Y' "
		+ "  and get_port_iso(qp.pol) = get_port_iso(?) "
		+ "  and get_port_iso(qp.pod) = get_port_iso(?) ";

	/** Any (active or not) port pair matching the BL POL/POD. params: quotno, blPol, blFpodOrPod */
	public static final String CHK_PORTPAIR_ANY_MATCH =
		"select count(*)::int as cnt from quotation_port_pair qp "
		+ "where qp.quotation_no = ? "
		+ "  and get_port_iso(qp.pol) = get_port_iso(?) "
		+ "  and get_port_iso(qp.pod) = get_port_iso(?) ";

	/** params: quotno, blPol, blFpodOrPod, sailingDate(dd/mm/yyyy) */
	public static final String CHK_VALIDITY =
		"select count(*)::int as cnt from vw_quotation_details vq "
		+ "where vq.quotation_no = ? "
		+ "  and get_port_iso(vq.pol) = get_port_iso(?) "
		+ "  and get_port_iso(vq.pod) = get_port_iso(?) "
		+ "  and to_date(?,'dd/mm/yyyy') between vq.valid_from and vq.valid_till ";

	/**
	 * Invoice-to payer for the BL = {@code loading_summary.invoice_to}, the CURRENT Marsa invoice
	 * payer source. Mirrors {@code InvoiceGenerateQuery.GET_INVOICE_TO_PAYER}, which
	 * {@code InvoiceGenerateDAOImpl.getShowList} uses (and which samplequery exposes as
	 * {@code b.invoice_to as SHIPPER_ID}). The quotation shipper is no longer the invoice payer.
	 * param: blNo
	 */
	public static final String GET_INVOICE_TO_PAYER =
		"select trim(l.invoice_to) as invoice_to from loading_summary l, bill_of_lading_hdr h "
		+ "where l.loading_id = h.loading_no and h.bl_no = ? ";

	public static final String CHK_PAYER_ACTIVE =
		"select count(*)::int as cnt from payer_master where payer_active = 'Y' and payer_code = ? ";

	/** Friendly payer name (short, else full) for a payer code. param: payer_code */
	public static final String GET_PAYER_NAME =
		"select coalesce(nullif(payer_short_name,''), nullif(payer_name,''), payer_code) as name "
		+ "from payer_master where payer_code = ? ";

	/** All payer fields the reason cascade needs, in ONE round-trip (replaces 5 separate payer_master lookups). param: payerCode */
	public static final String GET_PAYER_INFO =
		"select coalesce(nullif(payer_short_name,''), nullif(payer_name,''), payer_code) as name, "
		+ "       coalesce(payer_active,'') as payer_active, "
		+ "       coalesce(payment_center_country,'') as payment_country, "
		+ "       coalesce(payer_curr_code,'') as payer_curr_code, "
		+ "       coalesce(payer_finance_email,'') as payer_finance_email "
		+ "from payer_master where payer_code = ? ";

	/** Friendly sector name for a sector code. param: sector_code */
	public static final String GET_SECTOR_NAME =
		"select coalesce(nullif(sector_name,''), sector_code) as name from sector_master where sector_code = ? ";

	/** params: blNo, payerCode */
	public static final String CHK_SUBSLOT_PAYER_MAP =
		"select count(*)::int as cnt from bill_of_lading_hdr h "
		+ "       join loading_summary l on l.loading_id = h.loading_no "
		+ "       join subslot_payer_mapping spm on spm.subslot = l.subslot "
		+ "where  h.bl_no = ? and spm.payer = ? ";

	/** params: quotno, blPol, blFpodOrPod */
	public static final String GET_QUOTE_SECTOR_AT_PORTS =
		"select coalesce(qp.sector,'') as sector from quotation_port_pair qp "
		+ "where qp.quotation_no = ? "
		+ "  and get_port_iso(qp.pol) = get_port_iso(?) "
		+ "  and get_port_iso(qp.pod) = get_port_iso(?) "
		+ "limit 1 ";

	/**
	 * Surcharge presence (representative — IMCO; extend with the other surcharge
	 * codes from AccountsConstants the same way). params: quotno, blPol, blFpodOrPod, surchargeId
	 */
	public static final String CHK_SURCHARGE_PRESENT =
		"select count(*)::int as cnt from quotation_charges qc, quotation_port_pair qpp "
		+ "where qpp.quotation_no = ? "
		+ "  and get_port_iso(qpp.pol) = get_port_iso(?) "
		+ "  and get_port_iso(qpp.pod) = get_port_iso(?) "
		+ "  and qpp.qpp_id = qc.qpp_id and qpp.quotation_no = qc.quotation_no "
		+ "  and qc.surcharge_id = ? ";

	/** Loaded container quantities for a BL. param: blNo */
	public static final String GET_BL_CONTAINER_QTY =
		"select coalesce(l.m20,0) as m20, coalesce(l.m40,0) as m40, coalesce(l.m45,0) as m45, "
		+ "       coalesce(l.d20,0) as d20, coalesce(l.d40,0) as d40, coalesce(l.d45,0) as d45, "
		+ "       coalesce(l.r20,0) as r20, coalesce(l.r40,0) as r40, "
		+ "       coalesce(l.ri20,0) as ri20, coalesce(l.ri40,0) as ri40, "
		+ "       coalesce(l.oog20,0) as oog20, coalesce(l.oog40,0) as oog40, "
		+ "       coalesce(l.flexi_20,0) as flexi_20, coalesce(l.flexi_40,0) as flexi_40, "
		+ "       coalesce(l.imco_20,0) as imco_20, coalesce(l.imco_40,0) as imco_40, "
		+ "       coalesce(l.oog_slot_loss,0) as oog_slot_loss, "
		+ "       coalesce(l.no_of_teus,0) as no_of_teus "
		+ "from   loading_summary l join bill_of_lading_hdr b on b.loading_no = l.loading_id "
		+ "where  b.bl_no = ? ";

	/**
	 * Quote rate columns for a (quotation, POL, POD, surcharge), ISO-matched.
	 * Aggregated so it always returns one row (zeros when the surcharge is absent).
	 * params: quotno, pol, pod, surchargeId
	 */
	public static final String GET_QUOTE_RATE =
		"select coalesce(max(m20),0) as m20, coalesce(max(m40),0) as m40, coalesce(max(m45),0) as m45, "
		+ "       coalesce(max(d20),0) as d20, coalesce(max(d40),0) as d40, coalesce(max(d45),0) as d45 "
		+ "from ( "
		+ "  select qc.m20, qc.m40, qc.m45, qc.d20, qc.d40, qc.d45 "
		+ "  from quotation_container_charges qc, quotation_port_pair qpp "
		+ "  where qpp.quotation_no = ? and qpp.quotation_no = qc.quotation_no and qpp.qpp_id = qc.qpp_id "
		+ "    and get_port_iso(qpp.pol) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and qc.surcharge_id = ? "
		+ "  union all "
		+ "  select tc.m20, tc.m40, tc.m45, tc.d20, tc.d40, tc.d45 "
		+ "  from trans_quot_container_charges tc, quotation_port_pair qpp "
		+ "  where qpp.quotation_no = ? and qpp.quotation_no = tc.quotation_no and qpp.qpp_id = tc.qpp_id "
		+ "    and get_port_iso(qpp.pol) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and tc.surcharge_id = ? "
		+ ") x ";

	/** Lumpsum rate for a (quotation, POL, POD) matched on the BL's TEU count. params: teus, teus, teus, quotno, pol, pod */
	public static final String GET_LUMPSUM_RATE =
		"select case when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) "
		+ "            when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) "
		+ "            when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) "
		+ "            else 0 end as rate "
		+ "from   quotation_port_pair "
		+ "where  quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) "
		+ "limit 1 ";

	/* ---------------------------------------------------------------- pre-checks */

	public static final String GET_PAYER_PAYMENT_CENTER =
		"select payment_center_country as payment_country from payer_master where payer_code = ? ";

	public static final String GET_PAYER_CURRENCY =
		"select payer_curr_code from payer_master where payer_code = ? ";

	/** Sailing-date exchange rate for a payer. params: sailingDate(dd/MM/yyyy), payerCode */
	public static final String GET_EXRATE =
		"select v.currency as currency, round(e.value::numeric,3) as round, v.exchange_rate as rate "
		+ "from   vbusiness_associate v "
		+ "       left outer join exchange_rate_table e on v.currency = e.currency "
		+ "            and e.ex_date::date = to_date(?,'DD/MM/YYYY') "
		+ "where  v.company_code = ? ";

	/** Lanka (C0007) SLR exchange rate. param: sailingDate(dd/MM/yyyy) */
	public static final String GET_EXRATE_LANKA =
		"select e.currency as currency, round(value::numeric,3) as round "
		+ "from   exchange_rate_table e where e.currency = 'SLR' and ex_date = to_date(?,'DD/MM/YYYY') ";

	/** Payer finance email (row present only when non-null). param: payerCode */
	public static final String GET_PAYER_FINANCE_EMAIL =
		"select payer_finance_email from payer_master where payer_finance_email is not null and payer_code = ? ";

	/* ---------------------------------------------------------------- proforma */

	/** Booking-detail id when a proforma invoice exists for the BL. param: blNo */
	public static final String CHK_PROFORMA_BOOKING =
		"select pbd.bl_no from bill_of_lading_hdr bolh "
		+ "       inner join loading_summary ls on ls.loading_id = bolh.loading_no "
		+ "       inner join booking_request_detail brd on brd.book_dtl_id = ls.book_dtl_id "
		+ "       inner join proforma_invoice_bl_dtl pbd on pbd.bl_no = ls.book_dtl_id "
		+ "where  bolh.bl_no = ? ";

	/** Count of allocated receipts for a proforma booking-detail id. param: bookDtlId */
	public static final String CHK_PROFORMA_RECEIPT =
		"select count(*)::int as cnt from proforma_invoice_view() where blno = ? and allotedreceipt is not null ";

	/** Proforma invoice number for a booking-detail id. param: bookDtlId */
	public static final String GET_PROFORMA_INVOICE_NO =
		"select invoice_no from proforma_invoice_bl_dtl where bl_no = ? ";

	/* ---------------------------------------------------------------- slot variance */

	/** Whether any slot message exists for the loading's BLs. param: loadingId */
	public static final String CHK_SLOT_BLCOUNT =
		"select count(*)::int as cnt from slot_msg_dtl "
		+ "where bill_no in (select bl_no from bill_of_lading_hdr where loading_no = ?) ";

	/** Loaded-vs-allotted slot reconciliation rows (BL-message variant). param: loadingId */
	public static final String VW_SLOT_BL = "select * from vw_loading_vs_slot_bl(?) ";
	/** Loaded-vs-allotted with stack. params: loadingId, stack */
	public static final String VW_SLOT_STACK = "select * from vw_loading_vs_slot(?,?) ";
	/** Loaded-vs-allotted without stack. param: loadingId */
	public static final String VW_SLOT = "select * from vw_loading_vs_slot(?) ";
}
