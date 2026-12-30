package com.feedertech.help;

public class FeederHelpQueryUtil {

	/**
	 * Faq
	 */
	public static final String GET_FAQ_LIST = "SELECT SL_NO AS faqSlNo, FAQ_QUESTION AS faqQuestion, FAQ_ANSWER AS faqAnswer FROM FAQ ORDER BY SL_NO ASC";
	public static final String UPDATE_FAQ = "UPDATE FAQ SET FAQ_QUESTION=?, FAQ_ANSWER=? WHERE SL_NO=? ";
	public static final String SAVE_FAQ = "insert into FAQ (SL_NO,FAQ_QUESTION,FAQ_ANSWER) values(FAQ_SEQ.nextVal,?,?)";
	public static final String DELETE_FAQ = "DELETE FROM FAQ WHERE SL_NO=?";

	/**
	 * Wiki
	 */
	public static final String GET_WIKI_LIST = "SELECT WIKI.SL_NO AS wikiSlNo, WIKI_TITLE AS wikiTitle, WIKI_DESCRIPTION AS wikiAnswer, Wiki_Dtl.Wiki_Reply_Comment AS wikiReplyComments "
			+ "FROM WIKI LEFT JOIN WIKI_DTL on Wiki_Dtl.Sl_No = Wiki.Sl_No ORDER BY WIKI.SL_NO ASC ";
	public static final String SAVE_WIKI = "insert into WIKI values(WIKI_SEQ.nextVal,?,?)";
	public static final String UPDATE_WIKI = "UPDATE WIKI SET WIKI_TITLE=?, WIKI_DESCRIPTION=? WHERE SL_NO=? ";
	public static final String DELETE_WIKI = "DELETE FROM WIKI WHERE SL_NO=?";
	public static final String INSERT_REPLY_COMMENT_WIKI = "insert into WIKI_DTL (SL_NO,Wiki_Reply_Comment) values(?,?)";
	public static final String DELETE_WIKI_REPLY_COMMENT = "DELETE FROM WIKI_DTL WHERE SL_NO=? ";
	public static final String GET_WIKI_REPLY_COMMENT_COUNT = "SELECT COUNT(SL_NO) FROM Wiki_Dtl WHERE SL_NO=? ";
	public static final String UPDATE_REPLY_COMMENT_WIKI = "UPDATE WIKI_DTL SET Wiki_Reply_Comment=? WHERE SL_NO=?";
	
	//Change Log
	
	public static final String Change_log_no = " select CASE WHEN MAX(change_log_no) IS NULL THEN 'CHL0001'  ELSE  'CHL' || lpad( (coalesce(max( substring(change_log_no, 4)::int),0)+1)::text,4,'0') END As refNo from change_log ";
	
	public static final String Insert_Change_log = " insert into change_log (change_log_no,date,release_date,module,reference,description,created_by,created_dt) values (?,?,?,?,?,?,?,now()) ";
	
	public static final String insertFiles = " insert into change_log_files (change_log_no,file_name,file_path) values (?,?,?) ";
	
	public static final String List = " select change_log_no as refNo, module, (select module_name from  module_master where module_code = change_log.module) as moduleName, to_char(date,'dd/MM/yyyy') as date1, to_char(release_date,'dd/MM/yyyy') as release, description, reference from change_log order by change_log_no desc";
	
	public static final String deleteChangeLog = " delete from change_log where change_log_no = ? ";
	
	public static final String deleteChangeLogFiles = " delete from change_log_files where change_log_no = ? ";
	
	public static final String editChangeLog = " select change_log_no as refNo, module, (select module_name from  module_master where module_code = change_log.module) as moduleName, to_char(date,'dd/MM/yyyy') as date1, to_char(release_date,'dd/MM/yyyy') as release, description, reference from change_log where change_log_no = ? ";
	
	public static final String editChangeLogFiles = " select  file_name as fileName,file_path as filePath from change_log_files where change_log_no = ? ";
	
	public static final String updateChangeLog = " update change_log  set date = ?, release_date = ?, module = ?, reference = ?, description = ?, modified_by = ?, modified_dt = now() where change_log_no = ?  ";

}
