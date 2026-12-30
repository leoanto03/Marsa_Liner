-- ############################################################################
-- Agent SOA : run the whole batch, in order
-- ----------------------------------------------------------------------------
-- Every script is idempotent (CREATE ... IF NOT EXISTS / CREATE OR REPLACE /
-- NOT EXISTS guarded inserts), so this file is safe to re-run.
--
-- Run from this directory:
--     psql -h localhost -U postgres -d marsa_02_10 -v ON_ERROR_STOP=1 -f 00_run_all.sql
--
-- To stop before granting rights to everybody, comment out script 04 and use
-- the User Rights screen instead.
-- ############################################################################

\echo '>> 01 : agent_soa_mapping table'
\i 01_agent_soa_mapping.sql

\echo '>> 02 : the 7 fn_agent_soa_* functions'
\i 02_agent_soa_functions.sql

\echo '>> 03 : form_master_new + form_property (F3899)'
\i 03_form_registration.sql

\echo '>> 04 : user_rights_new (copied from F0024)'
\i 04_user_rights.sql

\echo '>> done'
