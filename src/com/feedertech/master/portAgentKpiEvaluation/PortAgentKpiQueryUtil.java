package com.feedertech.master.portAgentKpiEvaluation;

public class PortAgentKpiQueryUtil {
	public static final String agent_list = " select emp_id as id, emp_name as text from employee_master where login_flag = 'A' ";
	
	public static final String scheme_list = "select es_code as id , es.scheme_name as text from evaluation_scheme_hdr es";

	public static final String insert_hdr = "insert into kpi_portagent_Evaluation_hdr(agent,scheme,created_by,created_date,evaluation_frequency,frequency,port_kpi_id,interpretation,action_required) values(?,?,?,now(),?,?,?,?,?)";

	public static final String insert_dtl = "insert into kpi_portagent_Evaluation_dtl(kpicategory,weight,score,remarks,port_kpi_id,port_kpi_id_details) values(?,CAST(? AS INTEGER),CAST(? AS INTEGER),?,?,?)";

	public static String details_list = "select kc.kpi_cat_code as kpiCategoryId, kc.kpi_cat_name as kpiCategoryName, ed.percentage as weight,esh.evaluation_frequency as evalFreq from evaluation_scheme_hdr esh left join \r\n"
			+ "evaluation_scheme_dtl ed on esh.es_code = ed.es_hdr_code left join kpi_categories kc \r\n"
			+ "on ed.kpi_cat_code = kc.kpi_cat_code WHERE esh.es_code  = ?";

	public static String list = "SELECT hdr.port_kpi_id AS portcode, em.emp_name AS agentName, " +
            "es.scheme_name AS schemeName, hdr.evaluation_frequency AS evalFreq, " +
            "hdr.frequency AS frequency, emc.emp_name AS createdByName, " +
            "to_char(hdr.created_date,'dd/MM/yyyy') AS created_date, " +
            "hdr.interpretation as interpretation, kpi.action_name as action_required " +
            "FROM kpi_portagent_Evaluation_hdr hdr " +
            "LEFT JOIN employee_master em ON hdr.agent = em.emp_id " +
            "LEFT JOIN evaluation_scheme_hdr es ON hdr.scheme = es.es_code " +
            "LEFT JOIN employee_master emc ON hdr.created_by = emc.emp_id " + 
            "LEFT JOIN kpi_action kpi ON kpi.action_code = hdr.action_required " +
            "ORDER BY hdr.port_kpi_id DESC";

	public static String delete = "delete from kpi_portagent_Evaluation_hdr where port_kpi_id=?";

	public static String delete_dtl = "delete from kpi_portagent_Evaluation_dtl where port_kpi_id=?";

	public static final String EDIT_DTL = "SELECT kc.kpi_cat_name as kpiCategoryName,ed.kpicategory AS kpiCategoryId,"
			+ "weight, score, remarks AS remark " + "FROM kpi_portagent_Evaluation_dtl ed join kpi_categories kc "
			+ "on ed.kpicategory = kc.kpi_cat_code " + " WHERE ed.port_kpi_id = ? ";

	public static final String edit = "SELECT hdr.agent AS agentCode, \r\n" + "	 am.agent_name AS agentName, \r\n"
			+ "					  hdr.scheme AS schemeCode, \r\n"
			+ "					    es.scheme_name AS schemeName, \r\n"
			+ "					   hdr.created_by AS createdBy, \r\n"
			+ "					    um.user_name AS createdByName,\r\n"
			+ "					   to_char( hdr.created_date,'dd/MM/yyyy') AS createdDate, \r\n"
			+ "					   hdr.evaluation_frequency AS evalFreq, \r\n"
			+ "					   hdr.frequency AS frequency, \r\n"
			+ "					    hdr.modified_by AS modifiedBy, \r\n"
			+ "					    um.user_name AS modifiedByName,\r\n"
			+ "					    to_char( hdr.modified_date,'dd/MM/yyyy') AS modifiedDate \r\n"
			+ "					FROM kpi_portagent_Evaluation_hdr hdr  \r\n"
			+ "					LEFT JOIN agent_master am \r\n"
			+ "					       ON hdr.agent = am.agent_code \r\n"
			+ "					LEFT JOIN evaluation_scheme_hdr es \r\n"
			+ "					       ON hdr.scheme = es.es_code \r\n"
			+ "					LEFT JOIN user_master um\r\n"
			+ "					       ON hdr.created_by = um.user_id\r\n" 
			+ "					WHERE port_kpi_id = ?";

	
	public static final String edit_id = "SELECT CASE\r\n"
			+ "    WHEN MAX(port_kpi_id) IS NULL THEN 'KPIE0001'   ELSE       'KPIE' ||\r\n"
			+ "        LPAD("
			+ "            (MAX(REGEXP_REPLACE(port_kpi_id, '\\D', '', 'g')::BIGINT) + 1)::TEXT,"
			+ "            GREATEST("
			+ "                LENGTH(MAX(REGEXP_REPLACE(port_kpi_id, '\\D', '', 'g'))),"
			+ "                LENGTH((MAX(REGEXP_REPLACE(port_kpi_id, '\\D', '', 'g')::BIGINT) + 1)::TEXT)"
			+ "            ),'0' )END AS port_kpi_id"
			+ " FROM kpi_portagent_evaluation_hdr";

	

	public static final String dtl_id = "SELECT\r\n" + "CASE\r\n"
			+ "    WHEN MAX(port_kpi_id_details) IS NULL THEN 'KPIED0001'\r\n" + "    ELSE\r\n"
			+ "        'KPIED' ||\r\n" + "        LPAD(\r\n"
			+ "            (MAX(REGEXP_REPLACE(port_kpi_id_details, '\\D', '', 'g')::BIGINT) + 1)::TEXT,\r\n"
			+ "            GREATEST(\r\n"
			+ "                LENGTH(MAX(REGEXP_REPLACE(port_kpi_id_details, '\\D', '', 'g'))),\r\n"
			+ "                LENGTH((MAX(REGEXP_REPLACE(port_kpi_id_details, '\\D', '', 'g')::BIGINT) + 1)::TEXT)\r\n"
			+ "            ),\r\n" + "            '0'\r\n" + "        )\r\n" + "END AS next_port_kpi_id_details\r\n"
			+ "FROM kpi_portagent_Evaluation_dtl;\r\n" + "";

	public static final String update_dtl = "UPDATE kpi_portagent_Evaluation_dtl " + "SET weight = CAST(? AS INTEGER), "
			+ "    score = CAST(? AS INTEGER), " + "    remarks = ? " + "WHERE port_kpi_id = ? "
			+ "AND kpicategory = ?";

	public static final String update_hdr = "UPDATE kpi_portagent_Evaluation_hdr " + "SET " + "    agent = ?,"
			+ "    scheme = ?," + "    evaluation_frequency = ?," + "    frequency = ?," + "    modified_by = ?,"
			+ "    modified_date = NOW(), interpretation = ?, action_required = ?" + "WHERE port_kpi_id = ?;";

	
	 public static String view = "SELECT hdr.port_kpi_id AS portcode, em.emp_name AS agentName, " +
	            "es.scheme_name AS schemeName, emc.emp_name AS createdByName, " +
	            "to_char(hdr.created_date,'dd/MM/yyyy') AS created_date, " +
	            "hdr.evaluation_frequency AS evalFreq, hdr.frequency AS frequency, " +
	            "hdr.interpretation as interpretation, kpi.action_name as action_required " +
	            "FROM kpi_portagent_Evaluation_hdr hdr " +
	            "LEFT JOIN employee_master em ON hdr.agent = em.emp_id " + 
	            "LEFT JOIN evaluation_scheme_hdr es ON hdr.scheme = es.es_code " +
	            "LEFT JOIN employee_master emc ON hdr.created_by = emc.emp_id " +
	            "LEFT JOIN kpi_action kpi ON kpi.action_code = hdr.action_required " +
	            "WHERE hdr.port_kpi_id = ?";

	public static String check_duplicate = "SELECT COUNT(*)\r\n" + "FROM kpi_portagent_evaluation_hdr\r\n"
			+ "WHERE agent = ?\r\n" + "  AND scheme = ?\r\n" + "  AND frequency = ?";
	
	
	public static String score ="SELECT\r\n" + 
			"    interpretation, \r\n" + 
			"    action_required \r\n" + 
			"FROM kpi_grade_interpretation \r\n" + 
			"WHERE ? BETWEEN score_from AND score_to \r\n" + 
			"ORDER BY kpi_cycle DESC \r\n" + 
			"LIMIT 1";
	



}
