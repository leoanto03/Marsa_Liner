package com.feedertech.master.rca;

public class RCASupportQueryUtil {

	public static final String getIssueId = "SELECT ticketnumber  FROM ( SELECT ticket_number AS ticketnumber, support_id FROM it_support is2 WHERE issue_type = 'Technical Issue' and ticket_number not in (select issueid from rca_support_tab1) ORDER BY support_id desc ) sub GROUP BY ticketnumber ORDER BY MAX(support_id) DESC;";
	
	public static final String getAutoGenissueId = ""
			+ "SELECT "
			+ "    CASE "
			+ "        WHEN MAX(issueid) IS NULL THEN "
			+ "            'RCA' || TO_CHAR(CURRENT_DATE, 'YYYYMMDD') || '0001'   " //-- If no rows exist, start with 0001
			+ "        ELSE "
			+ "            'RCA' || TO_CHAR(CURRENT_DATE, 'YYYYMMDD') ||  " //-- Keep the date part intact 
			+ "            LPAD(CAST(CAST(SUBSTRING(MAX(issueid), 15) AS INT) + 1 AS TEXT), 4, '0')   " //-- Increment the sequence part
			+ "    END "
			+ "FROM rca_support_tab1 where issueid like 'RCA%';";

	public static final String GET_SUPPORT_EDIT = "select s.ticket_number as ticketNumber,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request as modeofReq,s.subject as subject,s.description as description,concat(s.raised_by,' - ',em.emp_name) as raisedBy,st.support_team_name as assignedTo,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, st.support_team_name  as empName,issueflag as issueFlag,timelinedatecomplete as timelineDateComplete,module as module,modulehead as moduleHead,regionalhead as regionalHead,attachment as files,s.fix_reason as fixReason,s.assigned_to_supportteam as assignedToSupportTeam,s.firststatusdate as firstStatusDate,s.secondstatusdate as secondStatusDate,s.thirdstatusdate as thirdStatusDate  from it_support s left join support_team st on st.support_team_id::text = s.assigned_to left join employee_master em on em.emp_id=s.raised_by where s.ticket_number=?";

}
