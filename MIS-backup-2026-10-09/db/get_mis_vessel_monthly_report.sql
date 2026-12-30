CREATE OR REPLACE FUNCTION public.get_mis_vessel_monthly_report(p_from_date text, p_to_date text)
 RETURNS text
 LANGUAGE plpgsql
AS $function$
DECLARE
    v_from DATE;
    v_to   DATE;
    v_year TEXT;
    cols TEXT := '';
    total_cols TEXT := '';
    sql  TEXT;
BEGIN
    v_from := to_date(p_from_date, 'DD/MM/YYYY');
    v_to   := to_date(p_to_date, 'DD/MM/YYYY');

    v_year := to_char(v_from, 'YYYY');

    -- Generate FIXED Jan–Dec columns, but cumulative only for months in range
    SELECT string_agg(
        format(
            'COALESCE(COUNT(*) FILTER (
                WHERE to_char(sch_end_date,''MMYYYY'') = %L
            ),0) AS "%s"',
            m || v_year,
            to_char(
                (to_date(m || v_year, 'MMYYYY') + interval '1 month - 1 day')::date,
                'DD-Mon-YY'
            )
        ),
        ', '
    ),
    -- ✅ FIX: Only sum months that fall within v_from and v_to
    string_agg(
        format(
            'COUNT(*) FILTER (
                WHERE to_char(sch_end_date,''MMYYYY'') = %L
            )',
            m || v_year
        ),
        ' + '
    )
    INTO cols, total_cols
    FROM (
        SELECT lpad(i::text,2,'0') AS m
        FROM generate_series(1,12) i
        -- ✅ Only include months within the selected date range
        WHERE to_date(lpad(i::text,2,'0') || to_char(v_from, 'YYYY'), 'MMYYYY') >= date_trunc('month', v_from)
          AND to_date(lpad(i::text,2,'0') || to_char(v_from, 'YYYY'), 'MMYYYY') <= date_trunc('month', v_to)
    ) mon;

    -- Final query (unchanged)
    sql := format(
    'SELECT
        v.vessel_name,
        %s,
        COALESCE((%s),0) AS "Cumulative"
     FROM (
        VALUES
        (''MRNEP'', ''1. Marsa Neptune''),
        (''MAVY'',  ''2. Marsa Victory''),
        (''MARZ'',  ''3. Marsa Zenith''),
        (''MARI'',  ''3. Marsa Ivy''),
        (''MRVI'',  ''3. Marsa Virgo''),
        (''OTHER'', ''4. Other 3rd Party Vessels'')
     ) v(vessel_id, vessel_name)

     LEFT JOIN voyage t
       ON (
            (v.vessel_id <> ''OTHER'' AND t.vessel_id = v.vessel_id)
            OR
            (v.vessel_id = ''OTHER'' AND t.vessel_id NOT IN (''MRNEP'',''MAVY'',''MARZ'',''MARI'',''MRVI''))
          )
      AND to_char(t.sch_end_date,''YYYY'') = %L

     GROUP BY v.vessel_name
     ORDER BY
        CASE v.vessel_name
            WHEN ''1. Marsa Neptune'' THEN 1
            WHEN ''2. Marsa Victory'' THEN 2
            WHEN ''3. Marsa Zenith'' THEN 3
            WHEN ''3. Marsa Ivy'' THEN 4
            WHEN ''3. Marsa Virgo'' THEN 5
            ELSE 6
        END;',
     cols, total_cols, v_year);

    RETURN sql;
END;
$function$

