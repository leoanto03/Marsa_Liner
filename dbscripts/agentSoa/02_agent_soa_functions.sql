-- ############################################################################
-- Agent SOA : functions  (batch 02 of 04)
-- ----------------------------------------------------------------------------
-- Run order : 01_agent_soa_mapping.sql   (table)
--             02_agent_soa_functions.sql (THIS FILE)
--             03_form_registration.sql   (menu + rights properties)
--             04_user_rights.sql         (grant to users)
--
-- Requires (all existing, none are modified):
--   vw_soa(...)                             SOA Customer engine
--   vw_supplier_ageing_report_aed(...)      Payable AgeWise engine
--   recagw_soa_base(...)                    payer statement base
--   fn_payer_soa_breakup(...)               payer statement lines
--   fn_supplier_soa_breakup_temp(...)       supplier statement lines
--   get_payable_consolidated_popup_temp(...) supplier ageing buckets
--   null_or_empty(...)                      helper
--
-- Seven functions, all read-only, all CREATE OR REPLACE so the file re-runs
-- safely:
--     1. fn_agent_soa_mapping            (p_agent)
--     2. fn_agent_soa_breakup            (company, agent, from, to)
--     3. fn_agent_soa_consolidated       (company, agent, from, to)
--     4. fn_agent_soa_payer_statement    (company, payer,    as-on)
--     5. fn_agent_soa_payer_ageing       (company, payer,    as-on)
--     6. fn_agent_soa_supplier_statement (company, supplier, as-on)
--     7. fn_agent_soa_supplier_ageing    (company, supplier, as-on)
--
-- ============================================================================
-- SIGN CONVENTION
-- ----------------------------------------------------------------------------
-- Payer and supplier rows share one table on screen, so the sign convention
-- is owned HERE and nowhere else. Java only groups and totals, and the screen
-- footer is a plain sum of whatever these functions return.
--
-- AGENT SOA CONVENTION: the payer side is returned exactly as the SOA
-- Customer engine produces it, and the payable side is NEGATED, so that
--
--     purchase invoice  (MPIN)  shows NEGATIVE  - what is owed to the agent
--     purchase credit note (MPCN) shows POSITIVE - it reduces that liability
--
-- The source engine stores MPIN positive and MPCN negative, so a single
-- negation produces both. It flips every payable document rather than only
-- those two, which is what keeps the column internally consistent - payment
-- and receipt vouchers (MBP, MBR) land on the opposite sign to an invoice.
--
-- Because the payable side is negative, the Net Agent Position is a plain
-- sum and reads as receivable MINUS payable.
--
-- The convention is one constant, repeated at three places marked:
--
--     >>> SIGN HOOK (SUPPLIER) <<<
--
-- in fn_agent_soa_breakup, fn_agent_soa_supplier_statement and
-- fn_agent_soa_supplier_ageing. They must always agree, or the popup will
-- contradict the grid row that opened it. fn_agent_soa_consolidated needs no
-- hook - it aggregates fn_agent_soa_breakup and inherits the sign.
--
-- ============================================================================
-- COMPANY FILTERING - the two sides behave differently, verified against data
-- ----------------------------------------------------------------------------
-- SUPPLIER chain: honours company AND splits a comma separated list natively
--   (view_payment_info_submit_test_new_payable applies
--    `in (select trim(cc) from unnest(string_to_array($1,',')) cc)` in all 8
--    branches). The list is passed straight through. It fails CLOSED on NULL
--    or '' - zero rows, no error - so the wrapper guards against blank.
--
-- PAYER chain: does NOT.
--   * fn_payer_soa_breakup declares p_company and never references it;
--     recagw_soa_base has no company parameter at all. So the statement
--     wrapper applies company itself, by resolving each document back to its
--     own header's company column.
--   * recagw_soa (behind the payer ageing popup) does filter, but with scalar
--     equality `company_code = companyorpc`, so a list silently matches
--     nothing and returns all zeros. The ageing wrapper therefore buckets
--     directly off recagw_soa_base with a proper ANY(...) list test instead
--     of calling the existing footer function.
--
-- ============================================================================
-- AGEING BUCKETS
-- ----------------------------------------------------------------------------
-- The existing functions return legacy column names that no longer match what
-- they hold - days0to15 actually carries 0-7, days16to30 carries 8-15, and so
-- on. Both the payer and the supplier chain use IDENTICAL boundaries:
--     0-7, 8-15, 16-30, 31-60, 61-90, 91-120, 121-150, >150
-- These wrappers return honestly named columns.
-- `unadjusted` is the sum of negative balances; it OVERLAPS the buckets and is
-- not additive with them. `total_amount` is the sum of the 8 buckets.
-- ############################################################################


-- ---- superseded ------------------------------------------------------------
-- fn_agent_soa_report was the first cut of the two-section design; it is
-- replaced by fn_agent_soa_breakup + fn_agent_soa_consolidated. Nothing else
-- references it.
DROP FUNCTION IF EXISTS public.fn_agent_soa_report(character varying, character varying, character varying, character varying);


-- ============================================================================
-- 1 of 7 : Agent SOA mapping resolver
-- ----------------------------------------------------------------------------
-- The ONLY place that reads agent_soa_mapping. Selects named columns, so new
-- columns on the mapping table never reach the report. If the mapping grain
-- ever changes (e.g. an explicit agent_code column is added), only this
-- function changes - everything below stays as it is.
--
-- Today the agent IS the supplier, and one supplier may be mapped to several
-- payers. The `agent` column is returned separately from `supplier` so that
-- when an agent_code column is added later, only the SELECT below changes.
--
-- p_agent is ALREADY a comma separated list, even though the screen currently
-- sends a single code. See "SWITCHING THE AGENT FILTER TO MULTI-SELECT" at the
-- foot of this file.
-- ============================================================================

DROP FUNCTION IF EXISTS public.fn_agent_soa_mapping(character varying);

CREATE OR REPLACE FUNCTION public.fn_agent_soa_mapping(p_agent character varying)
	RETURNS TABLE
	(
		agent    character varying,
		payer    character varying,
		supplier character varying
	)
	LANGUAGE sql
	STABLE
AS $function$
	SELECT DISTINCT
	       m.supplier AS agent,   -- <<< agent identity lives here, and only here
	       m.payer,
	       m.supplier
	  FROM agent_soa_mapping m
	 WHERE m.supplier = ANY (
	           SELECT btrim(x)
	             FROM unnest(string_to_array(COALESCE(p_agent, ''), ',')) x
	            WHERE btrim(x) <> '');
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_mapping(character varying)
	IS 'Agent SOA : resolves an agent to its mapped payer(s) and supplier(s). The only reader of agent_soa_mapping, so that table can gain columns without affecting the report. Read-only.';


-- ============================================================================
-- 2 of 7 : Agent SOA transaction breakup
-- ----------------------------------------------------------------------------
-- Every transaction of every mapped party, tagged PAYER or SUPPLIER. Feeds the
-- expandable breakup under each consolidated row, and is aggregated by
-- fn_agent_soa_consolidated so the two can never disagree.
--
-- Calls the two existing engines unchanged. vw_soa takes a single payer, so it
-- is called once per mapped payer.
--
-- p_company : comma separated company codes, e.g. 'C0001,C0002'
-- p_agent   : agent_soa_mapping.supplier
-- p_from_dt : DD-MM-YYYY or DD/MM/YYYY, lower bound of the document date range
-- p_to_dt   : upper bound AND the as-on date for allocation
-- ============================================================================

CREATE OR REPLACE FUNCTION public.fn_agent_soa_breakup
(
	p_company character varying,
	p_agent   character varying,
	p_from_dt character varying,
	p_to_dt   character varying
)
	RETURNS TABLE
	(
		partytype              character varying,
		agentcode              character varying,
		partycode              character varying,
		partyname              character varying,
		transactionno          character varying,
		transactiondate        character varying,
		referenceno            character varying,
		transactionamount      numeric,
		settledamount          numeric,
		balanceamount          numeric,
		transactionamountaed   numeric,
		settledamountaed       numeric,
		balanceamountaed       numeric,
		ageindays              integer,
		-- payer only (mirrors SOA Customer)
		vessel                 character varying,
		voyage                 character varying,
		pol                    character varying,
		pod                    character varying,
		sailingdate            character varying,
		service                character varying,
		company                character varying,
		location               character varying,
		-- supplier only (mirrors Payable - AgeWise)
		below15days            numeric,
		days30                 numeric,
		days45                 numeric,
		days90                 numeric,
		days180                numeric,
		above180days           numeric
	)
	LANGUAGE plpgsql
	STABLE
AS $function$
DECLARE
	-- same USD -> AED rate the SOA Customer consolidated report uses
	-- (SoaCustomerQueryUtil.CONSOLIDATED_CW_AED)
	v_aed_rate CONSTANT numeric := 3.6725;

	-- >>> SIGN HOOK (SUPPLIER) <<<
	-- -1 puts the payable side on the Agent SOA convention: a purchase
	-- invoice (MPIN) shows NEGATIVE because it is what the agent is owed by
	-- us, and a purchase credit note (MPCN) shows POSITIVE because it reduces
	-- that liability. The source engine stores MPIN positive and MPCN
	-- negative, so one negation produces both.
	--
	-- It flips every payable document, not only those two, which is what
	-- keeps the column internally consistent: payment / receipt vouchers
	-- (MBP, MBR) also move to the opposite sign of an invoice.
	--
	-- Set back to 1 to show the payable side exactly as the source engine
	-- returns it. fn_agent_soa_consolidated aggregates this function, so the
	-- consolidated row, the Net Agent Position and the Excel export all
	-- follow from this one constant.
	v_supplier_sign CONSTANT numeric := -1;

	-- iterated as (agent, party) pairs so every row carries the agent it
	-- actually belongs to - which is what lets p_agent hold a list
	v_rec RECORD;
BEGIN
	-- ------------------------------------------------------------------
	-- PAYER : one vw_soa() call per mapped (agent, payer)
	-- ------------------------------------------------------------------
	FOR v_rec IN
		SELECT DISTINCT m.agent, m.payer
		  FROM fn_agent_soa_mapping(p_agent) m
		 WHERE null_or_empty(m.payer) = false
		 ORDER BY 1, 2
	LOOP
		RETURN QUERY
		SELECT 'PAYER'::character varying,
		       v_rec.agent,
		       s.payercode,
		       s.payername,
		       s.transactionno,
		       s.transactiondate,
		       s.referenceno,
		       COALESCE(s.transactionamount, 0),
		       COALESCE(s.receivedamount, 0),
		       COALESCE(s.balanceamount, 0),
		       COALESCE(s.transactionamount, 0) * v_aed_rate,
		       COALESCE(s.receivedamount, 0)    * v_aed_rate,
		       COALESCE(s.balanceamount, 0)     * v_aed_rate,
		       COALESCE(s.ageindays, 0),
		       s.vessel,
		       s.voyage,
		       s.pol,
		       s.pod,
		       s.sailingdate,
		       s.service,
		       s.company,
		       s.location,
		       -- ageing buckets are a supplier-side column set
		       0::numeric, 0::numeric, 0::numeric,
		       0::numeric, 0::numeric, 0::numeric
		  FROM vw_soa('COMPANYWISE', p_company, '', v_rec.payer, p_from_dt, p_to_dt, '', '', '') s;
	END LOOP;

	-- ------------------------------------------------------------------
	-- SUPPLIER : one vw_supplier_ageing_report_aed() call per mapped
	--            (agent, supplier)
	-- ------------------------------------------------------------------
	FOR v_rec IN
		SELECT DISTINCT m.agent, m.supplier
		  FROM fn_agent_soa_mapping(p_agent) m
		 WHERE null_or_empty(m.supplier) = false
		 ORDER BY 1, 2
	LOOP
		RETURN QUERY
		SELECT 'SUPPLIER'::character varying,
		       v_rec.agent,
		       v_rec.supplier,
		       COALESCE((SELECT v.vendor_name FROM vendor_master v WHERE v.acct_head_code = v_rec.supplier), ''),
		       a.invoiceno,
		       a.invoicedate,
		       ''::character varying,
		       COALESCE(a.invoiceamount, 0)     * v_supplier_sign,
		       COALESCE(a.receivedamount, 0)    * v_supplier_sign,
		       COALESCE(a.balanceamount, 0)     * v_supplier_sign,
		       COALESCE(a.invoiceamountaed, 0)  * v_supplier_sign,
		       COALESCE(a.receivedamountaed, 0) * v_supplier_sign,
		       COALESCE(a.balanceamountaed, 0)  * v_supplier_sign,
		       COALESCE(a.age_in_days, 0),
		       -- shipping columns are a payer-side column set
		       ''::character varying, ''::character varying, ''::character varying,
		       ''::character varying, ''::character varying, ''::character varying,
		       ''::character varying, ''::character varying,
		       COALESCE(a.below15days, 0)  * v_supplier_sign,
		       COALESCE(a.days30, 0)       * v_supplier_sign,
		       COALESCE(a.days45, 0)       * v_supplier_sign,
		       COALESCE(a.days90, 0)       * v_supplier_sign,
		       COALESCE(a.days180, 0)      * v_supplier_sign,
		       COALESCE(a.above180days, 0) * v_supplier_sign
		  FROM vw_supplier_ageing_report_aed(p_company, v_rec.supplier, p_from_dt, p_to_dt) a;
	END LOOP;
END
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_breakup(character varying, character varying, character varying, character varying)
	IS 'Agent SOA : every transaction of every party mapped to an agent, tagged PAYER or SUPPLIER. Wraps vw_soa and vw_supplier_ageing_report_aed unchanged. Read-only.';


-- ============================================================================
-- 3 of 7 : Agent SOA consolidated
-- ----------------------------------------------------------------------------
-- ONE row for the agent, carrying both sides side by side: every mapped payer
-- in one cell, every mapped supplier in another, and the receivable, payable
-- and net amounts.
--
-- The party lists come from the mapping, so a payer or supplier that is mapped
-- but had no activity in the period is still shown (with the amounts simply
-- not contributing). The amounts are aggregated FROM fn_agent_soa_breakup, so
-- they always equal the breakup that expands underneath the row, and the sign
-- convention is inherited from there rather than restated here.
--
-- Rolling up to the agent, rather than emitting one row per mapping pair,
-- means an agent with several payers against one supplier cannot double count
-- that supplier's balance. netamount is therefore always the true net.
--
-- The lists are newline separated; the screen renders them with
-- white-space: pre-line so each party appears on its own line.
-- ============================================================================

-- The shape changed from one-row-per-party to one-row-per-agent, and
-- CREATE OR REPLACE cannot change a function's return type.
DROP FUNCTION IF EXISTS public.fn_agent_soa_consolidated(character varying, character varying, character varying, character varying);

CREATE OR REPLACE FUNCTION public.fn_agent_soa_consolidated
(
	p_company character varying,
	p_agent   character varying,
	p_from_dt character varying,
	p_to_dt   character varying
)
	RETURNS TABLE
	(
		agentcode           character varying,
		agentname           character varying,
		payerlist           character varying,
		supplierlist        character varying,
		receivableamount    numeric,
		payableamount       numeric,
		netamount           numeric,
		receivableamountaed numeric,
		payableamountaed    numeric,
		netamountaed        numeric,
		paymentcenter       character varying
	)
	LANGUAGE sql
	STABLE
AS $function$
	WITH m AS (
		SELECT DISTINCT x.agent, x.payer, x.supplier FROM fn_agent_soa_mapping(p_agent) x
	),
	a AS (
		SELECT DISTINCT m.agent FROM m
	),
	p AS (
		SELECT l.agent,
		       COALESCE(string_agg(l.lbl, E'\n' ORDER BY l.lbl), '')::character varying AS lst
		  FROM (SELECT DISTINCT m.agent,
		                        m.payer || ' - ' || COALESCE(pm.payer_name, '') AS lbl
		          FROM m
		          LEFT JOIN payer_master pm ON pm.acct_head_code = m.payer
		         WHERE null_or_empty(m.payer) = false) l
		 GROUP BY l.agent
	),
	s AS (
		SELECT l.agent,
		       COALESCE(string_agg(l.lbl, E'\n' ORDER BY l.lbl), '')::character varying AS lst
		  FROM (SELECT DISTINCT m.agent,
		                        m.supplier || ' - ' || COALESCE(vm.vendor_name, '') AS lbl
		          FROM m
		          LEFT JOIN vendor_master vm ON vm.acct_head_code = m.supplier
		         WHERE null_or_empty(m.supplier) = false) l
		 GROUP BY l.agent
	),
	amt AS (
		SELECT b.agentcode AS agent,
		       COALESCE(SUM(b.balanceamount)    FILTER (WHERE b.partytype = 'PAYER'),    0) AS rec,
		       COALESCE(SUM(b.balanceamount)    FILTER (WHERE b.partytype = 'SUPPLIER'), 0) AS pay,
		       COALESCE(SUM(b.balanceamount),    0)                                         AS net,
		       COALESCE(SUM(b.balanceamountaed) FILTER (WHERE b.partytype = 'PAYER'),    0) AS recaed,
		       COALESCE(SUM(b.balanceamountaed) FILTER (WHERE b.partytype = 'SUPPLIER'), 0) AS payaed,
		       COALESCE(SUM(b.balanceamountaed), 0)                                         AS netaed,
		       COALESCE(MAX(NULLIF(btrim(b.location), '')), '')::character varying          AS pc
		  FROM fn_agent_soa_breakup(p_company, p_agent, p_from_dt, p_to_dt) b
		 GROUP BY b.agentcode
	)
	SELECT a.agent,
	       COALESCE(v.vendor_name, a.agent)::character varying,
	       COALESCE(p.lst, '')::character varying,
	       COALESCE(s.lst, '')::character varying,
	       ROUND(COALESCE(amt.rec,    0), 2),
	       ROUND(COALESCE(amt.pay,    0), 2),
	       ROUND(COALESCE(amt.net,    0), 2),
	       ROUND(COALESCE(amt.recaed, 0), 2),
	       ROUND(COALESCE(amt.payaed, 0), 2),
	       ROUND(COALESCE(amt.netaed, 0), 2),
	       COALESCE(amt.pc, '')::character varying
	  FROM a
	  LEFT JOIN p   ON p.agent   = a.agent
	  LEFT JOIN s   ON s.agent   = a.agent
	  LEFT JOIN amt ON amt.agent = a.agent
	  LEFT JOIN vendor_master v ON v.acct_head_code = a.agent
	 ORDER BY a.agent;
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_consolidated(character varying, character varying, character varying, character varying)
	IS 'Agent SOA : ONE row PER AGENT with every mapped payer and supplier listed side by side, plus receivable / payable / net. Aggregated from fn_agent_soa_breakup so the amounts always equal the breakup. Returns one row per code in p_agent, so it already supports a multi-select Agent filter. Read-only.';

-- ============================================================================
-- 4 of 7 : Agent SOA payer Statement Of Account
-- ----------------------------------------------------------------------------
-- The transaction lines behind the payer popup.
--
-- fn_payer_soa_breakup does all the real work (open rows, settled rows, and
-- one row per receipt allocation) but applies NO company filter - it declares
-- p_company and never uses it, and recagw_soa_base has no company parameter.
-- So this wrapper applies company itself by resolving each document number
-- back to its own header's company column. The heavy logic is reused as is.
--
-- Documents whose company cannot be resolved are KEPT, so that a document type
-- not covered by the lookup can never silently vanish from a statement.
-- ============================================================================

CREATE OR REPLACE FUNCTION public.fn_agent_soa_payer_statement
(
	p_company   character varying,
	p_payer     character varying,
	p_as_on_dt  character varying
)
	RETURNS TABLE
	(
		invoiceno        character varying,
		invoicedate      character varying,
		invoiceamt       numeric,
		jobno            character varying,
		vessel           character varying,
		voyage           character varying,
		pol              character varying,
		pod              character varying,
		sailingdate      character varying,
		receiptvoucherno character varying,
		receiptdate      character varying,
		chequeno         character varying,
		description      character varying,
		receiptamt       numeric,
		balance          numeric
	)
	LANGUAGE plpgsql
	STABLE
AS $function$
DECLARE
	v_co      text[];
	v_as_on   date := to_date(p_as_on_dt, 'DD/MM/YYYY');
BEGIN
	SELECT array_agg(btrim(x))
	  INTO v_co
	  FROM unnest(string_to_array(COALESCE(p_company, ''), ',')) x
	 WHERE btrim(x) <> '';

	RETURN QUERY
	WITH doc_company AS (
		-- every document type recagw_soa_base and the settled branches can emit
		SELECT invoice_no::character varying      AS docno, si_company_code::character varying  AS co FROM singleinvoice_hdr
		UNION ALL
		SELECT invoice_no::character varying,      gi_company_code::character varying            FROM generalinvoice_hdr
		UNION ALL
		SELECT invoice_no::character varying,      phc_company_code::character varying           FROM phc_invoice_hdr
		UNION ALL
		SELECT creditnote_no::character varying,   company_code::character varying               FROM creditnote_hdr
		UNION ALL
		SELECT debitnote_no::character varying,    company_code::character varying               FROM debitnote_hdr
		UNION ALL
		SELECT transaction_no::character varying,  company_code::character varying               FROM transactions_in_old
		UNION ALL
		SELECT journal_no::character varying,      company::character varying                    FROM journalvoucher_dtl
		UNION ALL
		SELECT voucher_no::character varying,      company_code::character varying               FROM cashbank_receipt_hdr
	)
	SELECT b.invoice_no,
	       b.invoice_date::character varying,
	       COALESCE(b.amount, 0),
	       ''::character varying AS jobno,
	       b.vessel,
	       b.voyage,
	       b.pol,
	       b.pod,
	       b.sailing_date::character varying,
	       b.receipt_voucher_no,
	       b.receipt_date::character varying,
	       b.cheque_no,
	       b.description,
	       COALESCE(b.receipt_amt, 0),
	       COALESCE(b.balance, 0)
	  FROM fn_payer_soa_breakup(p_payer, v_as_on, COALESCE(NULLIF(p_company, ''), 'C0001')) b
	 WHERE v_co IS NULL
	    OR EXISTS (SELECT 1 FROM doc_company d
	                WHERE d.docno = b.invoice_no AND d.co = ANY(v_co))
	    -- keep anything the lookup cannot classify rather than dropping it.
	    -- EXISTS, not NOT IN: doc_company holds NULLs, and NOT IN against a
	    -- NULL-bearing subquery is never true.
	    OR NOT EXISTS (SELECT 1 FROM doc_company d
	                    WHERE d.docno = b.invoice_no);
END
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_payer_statement(character varying, character varying, character varying)
	IS 'Agent SOA : payer Statement Of Account lines. Reuses fn_payer_soa_breakup and adds the company filter that chain does not apply. Read-only.';


-- ============================================================================
-- 5 of 7 : Agent SOA payer ageing buckets
-- ----------------------------------------------------------------------------
-- The bucket footer of the payer popup.
--
-- Does NOT call fn_payer_ageing_summary. That chain filters company with
-- scalar equality (`company_code = companyorpc`), so a multi-select list
-- silently returns all zeros instead of erroring. This buckets directly off
-- recagw_soa_base with a proper list test, reproducing the same boundaries.
--
-- Column names here say what they actually hold, unlike the legacy chain.
-- ============================================================================

CREATE OR REPLACE FUNCTION public.fn_agent_soa_payer_ageing
(
	p_company   character varying,
	p_payer     character varying,
	p_as_on_dt  character varying
)
	RETURNS TABLE
	(
		days0to7     numeric,
		days8to15    numeric,
		days16to30   numeric,
		days31to60   numeric,
		days61to90   numeric,
		days91to120  numeric,
		days121to150 numeric,
		above150     numeric,
		unadjusted   numeric,
		totalamount  numeric
	)
	LANGUAGE plpgsql
	STABLE
AS $function$
DECLARE
	v_co text[];
BEGIN
	SELECT array_agg(btrim(x))
	  INTO v_co
	  FROM unnest(string_to_array(COALESCE(p_company, ''), ',')) x
	 WHERE btrim(x) <> '';

	RETURN QUERY
	SELECT COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 0   AND 7   THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 8   AND 15  THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 16  AND 30  THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 31  AND 60  THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 61  AND 90  THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 91  AND 120 THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays BETWEEN 121 AND 150 THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(CASE WHEN b.ageindays > 150               THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       -- overlaps the buckets on purpose; not additive with them
	       COALESCE(SUM(CASE WHEN b.balanceamount < 0 THEN b.balanceamount ELSE 0 END), 0)::numeric,
	       COALESCE(SUM(b.balanceamount), 0)::numeric
	  FROM recagw_soa_base(NULL, p_payer, NULL, p_as_on_dt) b
	 WHERE v_co IS NULL
	    OR b.company_code = ANY(v_co);
END
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_payer_ageing(character varying, character varying, character varying)
	IS 'Agent SOA : payer ageing buckets (0-7/8-15/16-30/31-60/61-90/91-120/121-150/>150). Buckets off recagw_soa_base with a real company list test, because the legacy chain compares company with scalar equality and returns zeros for a multi-select. Read-only.';


-- ============================================================================
-- 6 of 7 : Agent SOA supplier Statement Of Account
-- ----------------------------------------------------------------------------
-- The supplier popup lines. The payable chain already honours company AND
-- splits a comma separated list natively, so the list is passed straight
-- through - no per-company loop, no post-filter.
--
-- It fails CLOSED on a blank company (zero rows, no error), so blank is
-- rejected up front rather than silently producing an empty statement.
-- p_supplier is CSV-split by the same predicate, so several suppliers may be
-- passed at once.
-- ============================================================================

CREATE OR REPLACE FUNCTION public.fn_agent_soa_supplier_statement
(
	p_company    character varying,
	p_supplier   character varying,
	p_as_on_dt   character varying
)
	RETURNS TABLE
	(
		invoiceno        character varying,
		invoicedate      character varying,
		partyinvoiceno   character varying,
		partyinvoicedate character varying,
		currency         character varying,
		invoiceamt       numeric,
		paidamount       numeric,
		balance          numeric,
		payvoucherno     character varying,
		paydate          character varying,
		chequeno         character varying,
		description      character varying
	)
	LANGUAGE plpgsql
	STABLE
AS $function$
DECLARE
	-- >>> SIGN HOOK (SUPPLIER) <<<
	-- Must match fn_agent_soa_breakup, otherwise the popup contradicts the
	-- grid row that opened it. See the note there for what -1 means.
	v_supplier_sign CONSTANT numeric := -1;
BEGIN
	IF null_or_empty(p_company) THEN
		RAISE EXCEPTION 'Agent SOA : Company is mandatory for a supplier statement (the payable chain returns no rows for a blank company)';
	END IF;

	RETURN QUERY
	SELECT s.invoice_no,
	       s.invoice_date::character varying,
	       s.party_invoice_no,
	       s.party_invoice_date::character varying,
	       s.currency,
	       COALESCE(s.amount, 0)      * v_supplier_sign,
	       COALESCE(s.paid_amount, 0) * v_supplier_sign,
	       COALESCE(s.balance, 0)     * v_supplier_sign,
	       s.pay_voucher_no,
	       s.pay_date::character varying,
	       s.cheque_no,
	       s.description
	  FROM fn_supplier_soa_breakup_temp(p_supplier, to_date(p_as_on_dt, 'DD/MM/YYYY'), p_company) s;
END
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_supplier_statement(character varying, character varying, character varying)
	IS 'Agent SOA : supplier Statement Of Account lines. Passes the company list straight into fn_supplier_soa_breakup_temp, which already honours it. Read-only.';


-- ============================================================================
-- 7 of 7 : Agent SOA supplier ageing buckets
-- ----------------------------------------------------------------------------
-- The bucket footer of the supplier popup, with the same boundaries and the
-- same honest column names as the payer side.
--
-- get_payable_consolidated_popup_temp returns ONE ROW PER SUPPLIER, so the
-- rows are summed here - that also makes a multi-supplier agent work. Its
-- output still carries the legacy aliases, remapped below.
-- ============================================================================

CREATE OR REPLACE FUNCTION public.fn_agent_soa_supplier_ageing
(
	p_company    character varying,
	p_supplier   character varying,
	p_as_on_dt   character varying
)
	RETURNS TABLE
	(
		days0to7     numeric,
		days8to15    numeric,
		days16to30   numeric,
		days31to60   numeric,
		days61to90   numeric,
		days91to120  numeric,
		days121to150 numeric,
		above150     numeric,
		unadjusted   numeric,
		totalamount  numeric
	)
	LANGUAGE plpgsql
	STABLE
AS $function$
DECLARE
	-- >>> SIGN HOOK (SUPPLIER) <<<
	-- Must match fn_agent_soa_breakup and fn_agent_soa_supplier_statement,
	-- so the bucket footer agrees with the lines printed above it.
	--
	-- The buckets arrive already aggregated, so they cannot be re-signed per
	-- document - but negating the aggregate is arithmetically identical to
	-- negating every line that fed it. `unadjusted` is the sum of the
	-- originally negative balances; after the flip it reports that same set
	-- of documents with their new sign.
	v_supplier_sign CONSTANT numeric := -1;
BEGIN
	IF null_or_empty(p_company) THEN
		RAISE EXCEPTION 'Agent SOA : Company is mandatory for supplier ageing (the payable chain returns no rows for a blank company)';
	END IF;

	RETURN QUERY
	SELECT (COALESCE(SUM(r.days0to15),  0) * v_supplier_sign)::numeric,  -- legacy alias, really 0-7
	       (COALESCE(SUM(r.days16to30), 0) * v_supplier_sign)::numeric,  -- really 8-15
	       (COALESCE(SUM(r.days31to45), 0) * v_supplier_sign)::numeric,  -- really 16-30
	       (COALESCE(SUM(r.days46to60), 0) * v_supplier_sign)::numeric,  -- really 31-60
	       (COALESCE(SUM(r.above60),    0) * v_supplier_sign)::numeric,  -- really 61-90
	       (COALESCE(SUM(r.above90),    0) * v_supplier_sign)::numeric,  -- really 91-120
	       (COALESCE(SUM(r.above100),   0) * v_supplier_sign)::numeric,  -- really 121-150
	       (COALESCE(SUM(r.above120),   0) * v_supplier_sign)::numeric,  -- really >150
	       (COALESCE(SUM(r.unadjusted), 0) * v_supplier_sign)::numeric,
	       (COALESCE(SUM(r.balance),    0) * v_supplier_sign)::numeric
	  FROM get_payable_consolidated_popup_temp(
	           p_company,
	           p_supplier,
	           '',
	           p_as_on_dt
	       ) r;
END
$function$;

COMMENT ON FUNCTION public.fn_agent_soa_supplier_ageing(character varying, character varying, character varying)
	IS 'Agent SOA : supplier ageing buckets (0-7/8-15/16-30/31-60/61-90/91-120/121-150/>150), summed across every supplier mapped to the agent. Remaps the legacy aliases to honest names. Read-only.';


-- ############################################################################
-- SWITCHING THE AGENT FILTER TO MULTI-SELECT
-- ----------------------------------------------------------------------------
-- The database side is ALREADY DONE. Nothing in this file needs to change.
--
--   * fn_agent_soa_mapping splits p_agent on commas, so it accepts
--     'VEMI0011,VALM0004' exactly as it accepts 'VEMI0011'.
--   * fn_agent_soa_breakup iterates (agent, party) pairs, so every row is
--     tagged with the agent it really belongs to, not with the filter string.
--   * fn_agent_soa_consolidated GROUPs BY agent, so it returns ONE ROW PER
--     AGENT. One agent in, one row out - which is why today's screen is
--     unaffected.
--
-- Verified: fn_agent_soa_consolidated('C0001','VEMI0011,VALM0004',...) returns
-- two rows with the payers and suppliers correctly separated per agent.
--
-- The Java side is also already done - the grid binds to a LIST of agent rows
-- and AgentSoaServiceImpl.buildSummary / exportAgentSoaExcel both iterate it.
--
-- WHAT IS LEFT, both in the UI only:
--
--   1. webapp/views/finance/reports/agentSoa.jsp
--      Replace the <selectivity> Agent control with the same multiselect
--      markup the Company filter above it already uses - look for
--      "MULTI-SELECT SWITCH POINT" in that file.
--
--   2. webapp/js/app/finance/reports/agentSoaCtrl.js
--      Populate it and join the selection with commas into
--      agentSoa.agentCode, mirroring what the Company onChange handler does -
--      again marked "MULTI-SELECT SWITCH POINT".
--
-- NOTE on the two statement popups: fn_agent_soa_payer_statement and
-- fn_agent_soa_supplier_statement take ONE party, not an agent, so they are
-- unaffected. The screen already passes the specific payer / supplier that
-- was clicked.
-- ############################################################################
