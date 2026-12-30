-- Schema inventory for the new-client cleanup. SELECT only; the transaction is READ ONLY.
\pset pager off
\pset format unaligned
\pset fieldsep '|'
\set ON_ERROR_STOP on
BEGIN TRANSACTION ISOLATION LEVEL REPEATABLE READ READ ONLY;

\qecho '### TABLES (schema|table|kind|exact_rows|is_partition)'
SELECT n.nspname, c.relname, c.relkind,
       CASE WHEN c.relkind = 'r' THEN
         (xpath('/row/c/text()', query_to_xml(format('SELECT count(*) AS c FROM ONLY %I.%I', n.nspname, c.relname), false, true, '')))[1]::text
       END,
       c.relispartition
FROM pg_class c JOIN pg_namespace n ON n.oid = c.relnamespace
WHERE c.relkind IN ('r','p','f','m','v')
  AND n.nspname NOT IN ('pg_catalog','information_schema') AND n.nspname NOT LIKE 'pg\_%'
ORDER BY 1, 3, 2;

\qecho '### COLUMNS (schema|table|column|type|not_null|default|identity)'
SELECT n.nspname, c.relname, a.attname, format_type(a.atttypid, a.atttypmod), a.attnotnull,
       pg_get_expr(d.adbin, d.adrelid), a.attidentity
FROM pg_attribute a
JOIN pg_class c ON c.oid = a.attrelid
JOIN pg_namespace n ON n.oid = c.relnamespace
LEFT JOIN pg_attrdef d ON d.adrelid = a.attrelid AND d.adnum = a.attnum
WHERE c.relkind IN ('r','p','f') AND a.attnum > 0 AND NOT a.attisdropped
  AND n.nspname NOT IN ('pg_catalog','information_schema') AND n.nspname NOT LIKE 'pg\_%'
ORDER BY 1, 2, a.attnum;

\qecho '### CONSTRAINTS (type|table|name|referenced_table|definition)'
SELECT contype, conrelid::regclass, conname, NULLIF(confrelid, 0)::regclass, pg_get_constraintdef(oid)
FROM pg_constraint
WHERE contype IN ('p','u','f') AND conrelid <> 0
ORDER BY 1, 2, 3;

\qecho '### SEQUENCES (schema|sequence|start|last_value|owned_by)'
SELECT s.schemaname, s.sequencename, s.start_value, s.last_value,
       (SELECT d.refobjid::regclass::text || '.' || a.attname
          FROM pg_depend d
          JOIN pg_attribute a ON a.attrelid = d.refobjid AND a.attnum = d.refobjsubid
         WHERE d.objid = format('%I.%I', s.schemaname, s.sequencename)::regclass
           AND d.deptype IN ('a','i') LIMIT 1)
FROM pg_sequences s
ORDER BY 1, 2;

\qecho '### TRIGGERS (table|trigger|enabled|definition)'
SELECT tgrelid::regclass, tgname, tgenabled, pg_get_triggerdef(oid)
FROM pg_trigger WHERE NOT tgisinternal ORDER BY 1, 2;

\qecho '### INHERITANCE (parent|child)'
SELECT inhparent::regclass, inhrelid::regclass FROM pg_inherits ORDER BY 1, 2;

\qecho '### FUNCTIONS THAT USE SEQUENCES OR TRUNCATE (schema|function|source)'
SELECT n.nspname, p.proname, regexp_replace(p.prosrc, '\s+', ' ', 'g')
FROM pg_proc p JOIN pg_namespace n ON n.oid = p.pronamespace
WHERE n.nspname NOT IN ('pg_catalog','information_schema')
  AND p.prosrc ~* '(nextval|setval|truncate)'
ORDER BY 1, 2;

ROLLBACK;
