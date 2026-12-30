-- ############################################################################
-- Agent SOA : user rights  (batch 04 of 04)
-- ----------------------------------------------------------------------------
-- Run order : 01_agent_soa_mapping.sql   (table)
--             02_agent_soa_functions.sql (functions)
--             03_form_registration.sql   (menu + rights properties)
--             04_user_rights.sql         (THIS FILE)
--
-- Requires  : form_property rows for F3899 (script 03)
--
-- Grants Agent SOA to every user who already holds the matching right on
-- SOA Customer (F0024), property for property -- V to V, S to S, EX to EX.
-- A user with no F0024 right gets no Agent SOA right.
--
-- Rights drive two things, not one:
--   * whether the menu entry is visible, and
--   * the Company drop-down, which is built from
--     company_user -> user_rights_new -> form_property.
-- So without this file (or a manual grant from the User Rights screen) the
-- screen is unreachable and its Company list is empty.
--
-- Writes to user_rights_new only. NOT EXISTS guarded, so re-running adds
-- nothing and is safe.
--
-- NOTE : user_rights_new carries a pre-existing backup trigger that writes to
--        bk.user_rights_new. Where that schema is absent the trigger raises a
--        WARNING per row and the insert still succeeds -- the warnings are not
--        from this script and can be ignored.
--
-- TO GRANT MANUALLY INSTEAD : skip this file and use the User Rights screen.
-- TO REVOKE : see the rollback block at the foot of this file.
-- ############################################################################

INSERT INTO public.user_rights_new (company_user_id, form_property_id)
SELECT DISTINCT urn.company_user_id, fp_new.form_property_id
  FROM public.user_rights_new urn
  JOIN public.form_property fp_old ON fp_old.form_property_id = urn.form_property_id
  JOIN public.form_property fp_new ON fp_new.form_code = 'F3899'
                                  AND fp_new.property_code = fp_old.property_code
 WHERE fp_old.form_code = 'F0024'
   AND NOT EXISTS (
	SELECT 1 FROM public.user_rights_new x
	 WHERE x.company_user_id = urn.company_user_id
	   AND x.form_property_id = fp_new.form_property_id);

-- ---- verify ----------------------------------------------------------------
-- Should match the same count for F0024 restricted to V, S, EX.
-- SELECT count(*) AS rights_rows, count(DISTINCT urn.company_user_id) AS users
--   FROM public.user_rights_new urn
--   JOIN public.form_property fp ON fp.form_property_id = urn.form_property_id
--  WHERE fp.form_code = 'F3899';

-- ---- rollback (revoke Agent SOA from everyone) -----------------------------
-- DELETE FROM public.user_rights_new
--  WHERE form_property_id IN (
--        SELECT form_property_id FROM public.form_property WHERE form_code = 'F3899');
