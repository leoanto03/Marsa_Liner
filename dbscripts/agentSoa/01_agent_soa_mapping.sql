-- ============================================================================
-- Agent SOA : mapping table
-- ----------------------------------------------------------------------------
-- Holds the Agent -> Payer / Supplier relationship that Agent SOA is built on.
--
--   Agent
--     +---- Payer      (receivable side -- SOA Customer)
--     +---- Supplier   (payable side    -- Payable Ageing)
--
-- The Agent itself is identified by SUPPLIER (see the Agent drop-down below),
-- and one supplier may be mapped to more than one payer, so the table holds
-- one row per (supplier, payer) link.
--
-- payer    -> payer_master.acct_head_code   (e.g. PBLU0022)
-- supplier -> vendor_master.acct_head_code  (e.g. VSIM0001)
-- emp      -> employee_master.emp_id        (informational only, not filtered on)
--
-- Columns may be added later. Nothing in the Agent SOA report reads this table
-- directly -- it goes through fn_agent_soa_mapping() (script 02), which selects
-- named columns only, so new columns have no impact on the report.
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.agent_soa_mapping
(
	agent_soa_mapping_no serial                 NOT NULL,
	payer                character varying(50),
	supplier             character varying(50),
	emp                  character varying(50),
	CONSTRAINT pk_agent_soa_mapping PRIMARY KEY (agent_soa_mapping_no)
);

CREATE INDEX IF NOT EXISTS idx_agent_soa_mapping_supplier ON public.agent_soa_mapping (supplier);
CREATE INDEX IF NOT EXISTS idx_agent_soa_mapping_payer    ON public.agent_soa_mapping (payer);

COMMENT ON TABLE  public.agent_soa_mapping           IS 'Agent SOA : maps an agent (supplier) to its payer(s). Read-only source for the Agent SOA report.';
COMMENT ON COLUMN public.agent_soa_mapping.payer     IS 'payer_master.acct_head_code';
COMMENT ON COLUMN public.agent_soa_mapping.supplier  IS 'vendor_master.acct_head_code -- also the Agent key used by the Agent drop-down';
COMMENT ON COLUMN public.agent_soa_mapping.emp       IS 'employee_master.emp_id -- informational only';
