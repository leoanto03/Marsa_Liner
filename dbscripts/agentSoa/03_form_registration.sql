-- ############################################################################
-- Agent SOA : screen registration  (batch 03 of 04)
-- ----------------------------------------------------------------------------
-- Run order : 01_agent_soa_mapping.sql   (table)
--             02_agent_soa_functions.sql (functions)
--             03_form_registration.sql   (THIS FILE)
--             04_user_rights.sql         (grant to users)
--
-- Puts the screen in the menu and creates the rights properties it can be
-- granted on. This is a one-off deployment step -- the Agent SOA runtime
-- itself never writes to any table.
--
-- Placement : FINANCE (M0001) -> Reports (F0018) -> Receivable (F0023),
--             as a sibling of "SOA Customer As On Date" (F0024).
-- Form code : F3899 -- the next free code (max existing was F3898).
--
-- Writes 4 rows into 2 existing tables. Both inserts are NOT EXISTS guarded,
-- so the file is safe to re-run.
--
-- NOTE : after this file the screen still will not appear for anybody. Rights
--        must be granted too -- run 04_user_rights.sql, or assign them from
--        the User Rights screen. Until then the menu entry is hidden and the
--        Company drop-down comes back empty.
-- ############################################################################

-- ---- 1. menu entry ---------------------------------------------------------
INSERT INTO public.form_master_new
	(form_code, form_name, display_order, image_icon_url, module_code,
	 form_code_parent, form_url, is_parent, form_list_page_url, form_add_page_url, is_active)
SELECT 'F3899', 'Agent SOA', 14, 'M0001', 'M0001',
       'F0023', 'app.finance.reports.receivable.agentSoa', 'N',
       '/views/finance/reports/agentSoa', '', 'Y'
WHERE NOT EXISTS (SELECT 1 FROM public.form_master_new WHERE form_code = 'F3899');

-- ---- 2. rights properties : V = View, S = Search, EX = Export --------------
INSERT INTO public.form_property (form_code, property_code)
SELECT 'F3899', p.property_code
  FROM (VALUES ('V'), ('S'), ('EX')) AS p(property_code)
 WHERE NOT EXISTS (
	SELECT 1 FROM public.form_property fp
	 WHERE fp.form_code = 'F3899' AND fp.property_code = p.property_code);

-- ---- verify ----------------------------------------------------------------
-- SELECT form_code, form_name, form_code_parent, form_url, is_active
--   FROM public.form_master_new WHERE form_code = 'F3899';
-- SELECT property_code FROM public.form_property WHERE form_code = 'F3899' ORDER BY 1;
