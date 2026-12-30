CREATE OR REPLACE FUNCTION public.fn_vye_profitability_summary_inv_wise_without_daterange(p_company_code character varying, p_vessel_code character varying, p_voyage_code character varying)
 RETURNS TABLE(serial_no bigint, invoice_no character varying, ledger_date character varying, payer_name character varying, payer_code character varying, supplier_code character varying, supplier_name character varying, vessel_code character varying, voyage_code character varying, company_code character varying, income_usd numeric, income_aed numeric, expense_usd numeric, expense_aed numeric)
 LANGUAGE sql
AS $function$

SELECT
    ROW_NUMBER() OVER (ORDER BY gl.particulars) AS serial_no, gl.particulars, TO_CHAR(gl.ledger_dt, 'dd/mm/yyyy') AS ledger_date, COALESCE(pm.payer_name, '')          AS payer_name, COALESCE(pm.acct_head_code, '')      AS payer_code, COALESCE(vm2.acct_head_code, '')     AS supplier_code, COALESCE(vm2.vendor_name, '')        AS supplier_name, gl.vessel_code, gl.voyage_code, gl.company_code,

    -- Income USD
    SUM(
        CASE
            WHEN substring(gl.account_head, 1, 1)::int IN (4, 7)
            THEN COALESCE(gl.credit, 0) - COALESCE(gl.debit, 0)
            ELSE 0
        END
    ) AS income_usd,

    -- Income AED
    SUM(
        CASE
            WHEN substring(gl.account_head, 1, 1)::int IN (4, 7)
            THEN COALESCE(gl.local_amt_credit_aed, 0) - COALESCE(gl.local_amt_debit_aed, 0)
            ELSE 0
        END
    ) AS income_aed,

    -- Expense USD
    SUM(
        CASE
            WHEN substring(gl.account_head, 1, 1)::int NOT IN (4, 7)
            THEN COALESCE(gl.debit, 0) - COALESCE(gl.credit, 0)
            ELSE 0
        END
    ) AS expense_usd,

    -- Expense AED
    SUM(
        CASE
            WHEN substring(gl.account_head, 1, 1)::int NOT IN (4, 7)
            THEN COALESCE(gl.local_amt_debit_aed, 0) - COALESCE(gl.local_amt_credit_aed, 0)
            ELSE 0
        END
    ) AS expense_aed

FROM general_ledger gl

LEFT JOIN payer_master pm ON pm.acct_head_code = gl.sub_account_code

LEFT JOIN vendor_master vm2 ON vm2.acct_head_code = gl.sub_account_code

WHERE gl.company_code = p_company_code
  AND gl.vessel_code  = p_vessel_code
  AND gl.voyage_code  = p_voyage_code
  AND substring(gl.account_head, 1, 1)::int IN (4, 5, 6, 7, 8, 9)

GROUP BY
    gl.particulars,
    TO_CHAR(gl.ledger_dt, 'dd/mm/yyyy'),
    pm.acct_head_code,
    pm.payer_name,
    vm2.vendor_name,
    vm2.acct_head_code,
    gl.vessel_code,
    gl.voyage_code,
    gl.company_code

ORDER BY TO_CHAR(gl.ledger_dt, 'dd/mm/yyyy'), gl.particulars;

$function$

