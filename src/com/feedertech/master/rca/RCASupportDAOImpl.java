package com.feedertech.master.rca;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.master.ITSupport.ITSupportBean;
import com.feedertech.master.ITSupport.ITSupportQueryUtil;
import com.feedertech.master.ITSupport.ITSupportResultBean;
import com.feedertech.master.distance.DistanceBean;
import com.feedertech.master.distance.DistanceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.service.serviceReport.PortRotationQueryUtil;
import com.feedertech.operations.service.serviceReport.PortRotationResultBean;

@Repository
public class RCASupportDAOImpl implements RCASupportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	CommonUtilityService commonUtilityService;

	@Value("${file.asset.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.asset.serverPath}")
	private String getFileServerPath;

	@Override
	public RCASupportResultBean getissueId() throws Exception {

		RCASupportResultBean resultBean = new RCASupportResultBean();
		List<String> IssueList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> list = jdbcTemplate.queryForList(RCASupportQueryUtil.getIssueId);
			for (Map<String, Object> row : list) {
				if (row.get("ticketnumber") != null) {
					IssueList.add(row.get("ticketnumber").toString());
				}
			}

			resultBean.setListString(IssueList);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public RCASupportResultBean getAutoGenissueId() throws Exception {

		RCASupportResultBean resultBean = new RCASupportResultBean();
		List<String> IssueList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			String getAutoGenissueId = jdbcTemplate.queryForObject(RCASupportQueryUtil.getAutoGenissueId,
					new Object[] {}, String.class);

			resultBean.setAutoGenissueId(getAutoGenissueId);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public RCASupportResultBean getTicketsDeatils(String ticketId) {
		RCASupportBean bean = new RCASupportBean();
		RCASupportResultBean resultBean = new RCASupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String countQuery = "SELECT COUNT(*) FROM it_support WHERE ticket_number = ?";
			Integer count = jdbcTemplate.queryForObject(countQuery, new Object[] { ticketId }, Integer.class);

			if (count != null && count > 0) {
				bean = jdbcTemplate.queryForObject(RCASupportQueryUtil.GET_SUPPORT_EDIT, new Object[] { ticketId },
						new BeanPropertyRowMapper<>(RCASupportBean.class));
				resultBean.setSuccess(true);
			} else {
				resultBean.setSuccess(false);
			}

//			bean = jdbcTemplate.queryForObject(RCASupportQueryUtil.GET_SUPPORT_EDIT, new Object[] { ticketId },
//					new BeanPropertyRowMapper<>(RCASupportBean.class));
			// bean.setIsAgent(userDetails.getIsVendor());
			resultBean.setSupportBean(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public RCASupportResultBean saveWithFile(RCASupportBean rcaSupportBeanobj, MultipartFile[] files) {
		RCASupportBean bean = new RCASupportBean();
		RCASupportResultBean resultBean = new RCASupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			// Insert into tab1
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab1")) {
				String tab1Sql = "INSERT INTO rca_support_tab1 (issueid, raisedby, requestdate, subject, status, module, description, assignedtosupportteam, remarks, tab, created_by, created_on) VALUES (?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?, ?, ?, ?, ?, ?, ?, now())";
				jdbcTemplate.update(tab1Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getRaisedBy(),
						rcaSupportBeanobj.getRequestDate(), rcaSupportBeanobj.getSubject(),
						rcaSupportBeanobj.getStatus(), rcaSupportBeanobj.getModule(),
						rcaSupportBeanobj.getDescription(), rcaSupportBeanobj.getAssignedToSupportTeam(),
						rcaSupportBeanobj.getRemarks(), rcaSupportBeanobj.getTab(), userDetails.getUserId());
			}

			// Insert into tab2
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab2")) {
				String tab2Sql = "INSERT INTO rca_support_tab2 (issueid, impactflag, description, tab, created_by, created_on) VALUES (?, ?, ?, ?, ?, now())";
				jdbcTemplate.update(tab2Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getImpactFlag(),
						rcaSupportBeanobj.getDescription(), rcaSupportBeanobj.getTab(), userDetails.getUserId());
			}

			// Insert into tab3
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab3")) {
				String tab3Sql = "INSERT INTO rca_support_tab3 (issueid, rootcause, issuetyped, issuetypem, techimpactd, techimpactm, timelineindate, timelinedetdate, remarks_rca, tab, created_by, created_on) VALUES (?, ?, ?, ?, ?, ?, to_timestamp(?,'dd/MM/yyyy'), to_timestamp(?,'dd/MM/yyyy'), ?, ?, ?, now())";
				jdbcTemplate.update(tab3Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getRootCause(),
						rcaSupportBeanobj.getIssueTypeD(), rcaSupportBeanobj.getIssueTypeM(),
						rcaSupportBeanobj.getTechImpactD(), rcaSupportBeanobj.getTechImpactM(),
						rcaSupportBeanobj.getTimeLineInDate(), rcaSupportBeanobj.getTimeLineDetDate(),
						rcaSupportBeanobj.getRemarks_rca(), rcaSupportBeanobj.getTab(), userDetails.getUserId());
			}

			// Insert into tab4
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab4")) {
				String tab4Sql = "INSERT INTO rca_support_tab4 (issueid, fiximplemented, changeslevel, tablechanges, functionchanges, viewchanges, codechanges, targetcomdate, tab, created_by, created_on) VALUES (?, ?, ?, ?, ?, ?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?, now())";
				jdbcTemplate.update(tab4Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getFixImplemented(),
						rcaSupportBeanobj.getChangesLevel(), rcaSupportBeanobj.getTableChanges(),
						rcaSupportBeanobj.getFunctionChanges(), rcaSupportBeanobj.getViewChanges(),
						rcaSupportBeanobj.getCodeChanges(), rcaSupportBeanobj.getTargetComDate(),
						rcaSupportBeanobj.getTab(), userDetails.getUserId());
			}

			// Insert into tab5
//			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab5")) {
//				String tab5Sql = "INSERT INTO rca_support_tab5_hdr (issueId, finalstatusAftFix, finaldateofTest, finaltestedBy, finalremarks, tab, created_by, created_on) VALUES (?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?,?,?, now())";
//				jdbcTemplate.update(tab5Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getFinalstatusAftFix(),
//						rcaSupportBeanobj.getFinaldateofTest(), rcaSupportBeanobj.getFinaltestedBy(),
//						rcaSupportBeanobj.getFinalremarks(), rcaSupportBeanobj.getTab(), userDetails.getUserId());
//				
//				
//			}
			
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab5")) {

				// Insert Header Record
				String tab5Sql = "INSERT INTO rca_support_tab5_hdr "
						+ "(issueId, finalstatusAftFix, finaldateofTest, finaltestedBy, finalremarks, tab, created_by, created_on) "
						+ "VALUES (?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?, ?, ?, now())";

				jdbcTemplate.update(tab5Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getFinalstatusAftFix(),
						rcaSupportBeanobj.getFinaldateofTest(), rcaSupportBeanobj.getFinaltestedBy(),
						rcaSupportBeanobj.getFinalremarks(), rcaSupportBeanobj.getTab(), userDetails.getUserId());

				// Insert Detail Records from the list
				String detailSql = "INSERT INTO rca_support_tab5_dlt "
						+ "(issueId, testcase, testPerformedD, testPerformedM, resultofTesting, statusAftFix, dateofTest, testedBy, tab, created_by, created_on) "
						+ "VALUES (?, ?, ?, ?, ?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?, ?, now())";

				if (rcaSupportBeanobj.getRcaTab5Details() != null) {
					for (RCASupportBean detail : rcaSupportBeanobj.getRcaTab5Details()) {
						jdbcTemplate.update(detailSql, rcaSupportBeanobj.getIssueId(), // Parent issueId
								detail.getTestcase(), detail.getTestPerformedD(), detail.getTestPerformedM(),
								detail.getResultofTesting(), detail.getStatusAftFix(), detail.getDateofTest(),
								detail.getTestedBy(), rcaSupportBeanobj.getTab(), userDetails.getUserId());
					}
				}
			}

			

			// Insert into tab6
			if (rcaSupportBeanobj.getTab().equalsIgnoreCase("tab6")) {
				String tab6Sql = "INSERT INTO rca_support_tab6 (issueid, typeofimpactd, typeofimpactm, affectedmodule, risklevel, downtimeneed, migorrollplan, userimpact, tab, created_by, created_on) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())";
				jdbcTemplate.update(tab6Sql, rcaSupportBeanobj.getIssueId(), rcaSupportBeanobj.getTypeofImpactD(),
						rcaSupportBeanobj.getTypeofImpactM(), rcaSupportBeanobj.getAffectedModule(),
						rcaSupportBeanobj.getRiskLevel(), rcaSupportBeanobj.getDownTimeNeed(),
						rcaSupportBeanobj.getMigOrrollPlan(), rcaSupportBeanobj.getUserImpact(),
						rcaSupportBeanobj.getTab(), userDetails.getUserId());
			}

			// Insert into rca_support_files table
			String filepath = "";

			filepath = ConfigurationProps.rcaFilesPath + rcaSupportBeanobj.getIssueId();

			List<String> fileNames = commonUtilityService.saveUploadFiles(files, filepath, false);

			for (String fileName : fileNames) {

				String fileSql = "INSERT INTO rca_support_files (issue_id, file_name, file_path, tab) VALUES (?, ?, ?, ?)";
				jdbcTemplate.update(fileSql, rcaSupportBeanobj.getIssueId(), fileName, filepath,
						rcaSupportBeanobj.getTab());
			}

			String checkSql = "SELECT COUNT(*) FROM rca_details WHERE issueid = ?";
			int count = jdbcTemplate.queryForObject(checkSql, Integer.class, rcaSupportBeanobj.getIssueId());

			if (count > 0) {
				// Record exists, so update
				String updateSql = "UPDATE rca_details SET created_on = now() WHERE issueid = ?";
				jdbcTemplate.update(updateSql, rcaSupportBeanobj.getIssueId());
			} else {
				// Record does not exist, so insert
				String insertSql = "INSERT INTO rca_details (issueid, created_on) VALUES (?, now())";
				jdbcTemplate.update(insertSql, rcaSupportBeanobj.getIssueId());
			}

			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<RCASupportBean> getrcaSupportTabSummary(int limit, int offset) throws Exception {
		List<RCASupportBean> resultList = new ArrayList<>();

		try {
			String sql = "SELECT issueid, raisedby, requestdate, subject, module, assignedtosupportteam, tabcompleted "
					+ "FROM v_rca_support_tab_summary LIMIT ? OFFSET ?";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			resultList = jdbcTemplate.query(sql, new Object[] { limit, offset },
					new BeanPropertyRowMapper<>(RCASupportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error fetching RCA Support Tab Summary", e);
		}

		return resultList;

	}

	@Override
	public RCASupportResultBean geteditrcaSupportTabSummary(String dNo) throws Exception {

		RCASupportResultBean resultBean = new RCASupportResultBean();

		try {
			// Tab 1
			String sql1 = "SELECT issueId,raisedBy,to_char(requestDate, 'dd/mm/yyyy'::text) as requestDate,subject,status,module,description,assignedToSupportTeam,remarks,tab FROM rca_support_tab1 WHERE issueId = ?";
			resultBean.setTab1List(
					jdbcTemplate.query(sql1, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			// Tab 2
			String sql2 = "SELECT issueId,impactFlag,description,tab FROM rca_support_tab2 WHERE issueId = ?";
			resultBean.setTab2List(
					jdbcTemplate.query(sql2, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			// Tab 3
			String sql3 = "SELECT issueId,rootCause,issueTypeD,issueTypeM,techImpactD,techImpactM,to_char(timeLineInDate, 'dd/mm/yyyy'::text) as timeLineInDate,to_char(timeLineDetDate, 'dd/mm/yyyy'::text) as timeLineDetDate,remarks_rca,tab FROM rca_support_tab3 WHERE issueId = ?";
			resultBean.setTab3List(
					jdbcTemplate.query(sql3, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			// Tab 4
			String sql4 = "SELECT issueId,fixImplemented,changesLevel,tableChanges,functionChanges,viewChanges,codeChanges,to_char(targetComDate, 'dd/mm/yyyy'::text) as targetComDate,tab FROM rca_support_tab4 WHERE issueId = ?";
			resultBean.setTab4List(
					jdbcTemplate.query(sql4, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			// Tab 5
//			String sql5 = "SELECT issueId,testPerformedD,testPerformedM,regressionTesting,regressionTestDlt,statusAftFix,to_char(dateofTest, 'dd/mm/yyyy'::text) as  dateofTest,testedBy,remarks_tested,tab FROM rca_support_tab5 WHERE issueId = ?";
//			resultBean.setTab5List(
//					jdbcTemplate.query(sql5, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			String sql5 = "SELECT issueId, finalstatusAftFix, to_char(finaldateofTest,'dd/MM/yyyy'::text) AS finaldateofTest, finaltestedBy, finalremarks,tab FROM rca_support_tab5_hdr WHERE issueId = ?";
			resultBean.setTab5List(
					jdbcTemplate.query(sql5, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			String dtlSql = "SELECT issueId,testcase, testPerformedD, testPerformedM, resultofTesting, statusAftFix, "
					+ "to_char(dateofTest, 'dd/MM/yyyy'::text) AS dateofTest, testedBy,tab "
					+ "FROM rca_support_tab5_dlt WHERE issueId = ?";

			for (RCASupportBean bean : resultBean.getTab5List()) {
				List<RCASupportBean> detailList = jdbcTemplate.query(dtlSql, new Object[] { bean.getIssueId() },
						new BeanPropertyRowMapper<>(RCASupportBean.class));
				bean.setRcaTab5Details(detailList);
			}
			
			// Tab 6
			String sql6 = "SELECT issueId,typeofImpactD,typeofImpactM,affectedModule,riskLevel,downTimeNeed,migOrrollPlan,userImpact,tab FROM rca_support_tab6 WHERE issueId = ?";
			resultBean.setTab6List(
					jdbcTemplate.query(sql6, new Object[] { dNo }, new BeanPropertyRowMapper<>(RCASupportBean.class)));

			// Fetch files tab-wise
			resultBean.setTb1_files(getFileListByTab("tab1", dNo));
			resultBean.setTb2_files(getFileListByTab("tab2", dNo));
			resultBean.setTb4_files(getFileListByTab("tab4", dNo));
			resultBean.setTb5_files(getFileListByTab("tab5", dNo));

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error retrieving RCA support data", e);
		}

		return resultBean;
	}

	private List<RCASupportBean> getFileListByTab(String tab, String issueId) {
		String sql = "SELECT file_name as fileName,file_path as filePath FROM rca_support_files WHERE tab = ? AND issue_id = ?";
		return jdbcTemplate.query(sql, new Object[] { tab, issueId },
				new BeanPropertyRowMapper<>(RCASupportBean.class));
	}

	@Override
	public RCASupportResultBean updateWithdata(RCASupportBean rcaSupportBeanobj, MultipartFile[] files) {
		RCASupportResultBean resultBean = new RCASupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String tab = rcaSupportBeanobj.getTab();
			String issueId = rcaSupportBeanobj.getIssueId();

			// Tab-wise update
			if ("tab1".equalsIgnoreCase(tab)) {
				String sql = "UPDATE rca_support_tab1 SET raisedby=?, requestdate=to_timestamp(?,'dd/MM/yyyy'), subject=?, status=?, module=?, description=?, assignedtosupportteam=?, remarks=?, modified_by=?, modified_on=now() WHERE issueid=?";
				jdbcTemplate.update(sql, rcaSupportBeanobj.getRaisedBy(), rcaSupportBeanobj.getRequestDate(),
						rcaSupportBeanobj.getSubject(), rcaSupportBeanobj.getStatus(), rcaSupportBeanobj.getModule(),
						rcaSupportBeanobj.getDescription(), rcaSupportBeanobj.getAssignedToSupportTeam(),
						rcaSupportBeanobj.getRemarks(), userDetails.getUserId(), issueId);
			}

			if ("tab2".equalsIgnoreCase(tab)) {
				String sql = "UPDATE rca_support_tab2 SET impactflag=?, description=?, modified_by=?, modified_on=now() WHERE issueid=?";
				jdbcTemplate.update(sql, rcaSupportBeanobj.getImpactFlag(), rcaSupportBeanobj.getDescription(),
						userDetails.getUserId(), issueId);
			}

			if ("tab3".equalsIgnoreCase(tab)) {
				String sql = "UPDATE rca_support_tab3 SET rootcause=?, issuetyped=?, issuetypem=?, techimpactd=?, techimpactm=?, timelineindate=to_timestamp(?,'dd/MM/yyyy'), timelinedetdate=to_timestamp(?,'dd/MM/yyyy'), remarks_rca=?, modified_by=?, modified_on=now() WHERE issueid=?";
				jdbcTemplate.update(sql, rcaSupportBeanobj.getRootCause(), rcaSupportBeanobj.getIssueTypeD(),
						rcaSupportBeanobj.getIssueTypeM(), rcaSupportBeanobj.getTechImpactD(),
						rcaSupportBeanobj.getTechImpactM(), rcaSupportBeanobj.getTimeLineInDate(),
						rcaSupportBeanobj.getTimeLineDetDate(), rcaSupportBeanobj.getRemarks_rca(),
						userDetails.getUserId(), issueId);
			}

			if ("tab4".equalsIgnoreCase(tab)) {
				String sql = "UPDATE rca_support_tab4 SET fiximplemented=?, changeslevel=?, tablechanges=?, functionchanges=?, viewchanges=?, codechanges=?, targetcomdate=to_timestamp(?,'dd/MM/yyyy'), modified_by=?, modified_on=now() WHERE issueid=?";
				jdbcTemplate.update(sql, rcaSupportBeanobj.getFixImplemented(), rcaSupportBeanobj.getChangesLevel(),
						rcaSupportBeanobj.getTableChanges(), rcaSupportBeanobj.getFunctionChanges(),
						rcaSupportBeanobj.getViewChanges(), rcaSupportBeanobj.getCodeChanges(),
						rcaSupportBeanobj.getTargetComDate(), userDetails.getUserId(), issueId);
			}

//			if ("tab5".equalsIgnoreCase(tab)) {
//				String sql = "UPDATE rca_support_tab5 SET testperformedd=?, testperformedm=?, regressiontesting=?, regressiontestdlt=?, statusaftfix=?, dateoftest=to_timestamp(?,'dd/MM/yyyy'), testedby=?, remarks_tested=?, modified_by=?, modified_on=now() WHERE issueid=?";
//				jdbcTemplate.update(sql, rcaSupportBeanobj.getTestPerformedD(), rcaSupportBeanobj.getTestPerformedM(),
//						rcaSupportBeanobj.getRegressionTesting(), rcaSupportBeanobj.getRegressionTestDlt(),
//						rcaSupportBeanobj.getStatusAftFix(), rcaSupportBeanobj.getDateofTest(),
//						rcaSupportBeanobj.getTestedBy(), rcaSupportBeanobj.getRemarks_tested(), userDetails.getUserId(),
//						issueId);
//			}

			if ("tab5".equalsIgnoreCase(tab)) {
				String updateHdrSql = "UPDATE rca_support_tab5_hdr SET " + "finalstatusAftFix = ?, "
						+ "finaldateofTest = to_timestamp(?,'dd/MM/yyyy'), " + "finaltestedBy = ?, "
						+ "finalremarks = ?, " + "modified_by = ?, " + "modified_on = now() " + "WHERE issueId = ?";

				jdbcTemplate.update(updateHdrSql, rcaSupportBeanobj.getFinalstatusAftFix(),
						rcaSupportBeanobj.getFinaldateofTest(), rcaSupportBeanobj.getFinaltestedBy(),
						rcaSupportBeanobj.getFinalremarks(), userDetails.getUserId(), rcaSupportBeanobj.getIssueId());

				// First delete existing details
				String deleteDtlSql = "DELETE FROM rca_support_tab5_dlt WHERE issueId = ?";
				jdbcTemplate.update(deleteDtlSql, rcaSupportBeanobj.getIssueId());

				// Re-insert updated list
				String insertDtlSql = "INSERT INTO rca_support_tab5_dlt "
						+ "(issueId, testcase, testPerformedD, testPerformedM, resultofTesting, statusAftFix, dateofTest, testedBy, tab, modified_by, modified_on) "
						+ "VALUES (?, ?, ?, ?, ?, ?, to_timestamp(?,'dd/MM/yyyy'), ?, ?, ?, now())";

				if (rcaSupportBeanobj.getRcaTab5Details() != null) {
					for (RCASupportBean detail : rcaSupportBeanobj.getRcaTab5Details()) {
						jdbcTemplate.update(insertDtlSql, rcaSupportBeanobj.getIssueId(), detail.getTestcase(),
								detail.getTestPerformedD(), detail.getTestPerformedM(), detail.getResultofTesting(),
								detail.getStatusAftFix(), detail.getDateofTest(), detail.getTestedBy(),
								rcaSupportBeanobj.getTab(), userDetails.getUserId());
					}
				}
			}
			
			if ("tab6".equalsIgnoreCase(tab)) {
				String sql = "UPDATE rca_support_tab6 SET typeofimpactd=?, typeofimpactm=?, affectedmodule=?, risklevel=?, downtimeneed=?, migorrollplan=?, userimpact=?, modified_by=?, modified_on=now() WHERE issueid=?";
				jdbcTemplate.update(sql, rcaSupportBeanobj.getTypeofImpactD(), rcaSupportBeanobj.getTypeofImpactM(),
						rcaSupportBeanobj.getAffectedModule(), rcaSupportBeanobj.getRiskLevel(),
						rcaSupportBeanobj.getDownTimeNeed(), rcaSupportBeanobj.getMigOrrollPlan(),
						rcaSupportBeanobj.getUserImpact(), userDetails.getUserId(), issueId);
			}

			// Remove previous files for the current tab
//			String deleteSql = "DELETE FROM rca_support_files WHERE issue_id = ? AND tab = ?";
//			jdbcTemplate.update(deleteSql, issueId, tab);

			// Save new files if provided
			if (files != null && files.length > 0) {
				String filepath = ConfigurationProps.rcaFilesPath + rcaSupportBeanobj.getIssueId();

				List<String> fileNames = commonUtilityService.saveUploadFiles(files, filepath, false);

				for (String fileName : fileNames) {

					String fileSql = "INSERT INTO rca_support_files (issue_id, file_name, file_path, tab) VALUES (?, ?, ?, ?)";
					jdbcTemplate.update(fileSql, rcaSupportBeanobj.getIssueId(), fileName, filepath,
							rcaSupportBeanobj.getTab());
				}
			}

			String rca_details = "UPDATE rca_details SET created_on = now() where issueid = ?";
			jdbcTemplate.update(rca_details, rcaSupportBeanobj.getIssueId());

			// Fetch updated file list for the tab and return
			String fileListSql = "SELECT file_name as fileName,file_path as filePath FROM rca_support_files WHERE issue_id = ? AND tab = ?";
			List<RCASupportBean> updatedFileList = jdbcTemplate.query(fileListSql, new Object[] { issueId, tab },
					new BeanPropertyRowMapper<>(RCASupportBean.class));

			// Set file list into resultBean based on tab
			switch (tab.toLowerCase()) {
			case "tab1":
				resultBean.setTb1_files(updatedFileList);
				break;
			case "tab2":
				resultBean.setTb2_files(updatedFileList);
				break;
			case "tab4":
				resultBean.setTb4_files(updatedFileList);
				break;
			case "tab5":
				resultBean.setTb5_files(updatedFileList);
				break;
			}

			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public List<RunningVoyageBean> getRunningVoyageList() throws Exception {
		
//		String query =""
//				+ "SELECT v.voyage_id as voyageNo, "
//				+ "    vm.vessel_name as vesselName, "
//				+ "    v.sector_id as sector, "
//				+ "    to_char(v.sch_start_date, 'DD/MM/YYYY HH24:MI'::text) AS startDate, "
//				+ "    to_char(v.sch_end_date, 'DD/MM/YYYY HH24:MI'::text) AS endDate, "
//				+ "    concat(sp.port_sequence, '-', sp.from_port_id) AS startPort, "
//				+ "    concat(ep.port_sequence, '-', ep.from_port_id) AS endPort "
//				+ "   FROM voyage v "
//				+ "     LEFT JOIN vessel_master vm on vm.vessel_code = v.vessel_id "
//				+ "     LEFT JOIN ( SELECT voyage_port.voyage_id, "
//				+ "            voyage_port.from_port_id, "
//				+ "            voyage_port.port_sequence "
//				+ "           FROM voyage_port "
//				+ "          WHERE voyage_port.port_sequence = 1) sp ON sp.voyage_id::text = v.voyage_id::text "
//				+ "     LEFT JOIN ( SELECT vp1.voyage_id, "
//				+ "            vp1.from_port_id, "
//				+ "            vp1.port_sequence "
//				+ "           FROM voyage_port vp1 "
//				+ "             JOIN ( SELECT voyage_port.voyage_id, "
//				+ "                    max(voyage_port.port_sequence) AS max_seq "
//				+ "                   FROM voyage_port "
//				+ "                  GROUP BY voyage_port.voyage_id) vp2 ON vp1.voyage_id::text = vp2.voyage_id::text AND vp1.port_sequence = vp2.max_seq) ep ON ep.voyage_id::text = v.voyage_id::text "
//				+ "  WHERE now()::date >= v.sch_start_date::date AND now()::date <= v.sch_end_date::date and vessel_optr = 'MARSALINER' "
//				+ "  ORDER BY v.sch_start_date;";
		
	    //String query = "select voyage_id as voyageNo,vessel_id as vesselName,sector_id as sector,sch_start_date as startDate,sch_end_date as endDate,start_port as startPort,end_port as endPort from running_voyage";
		String query = " select voyage_id as voyageNo ,current_position as currentPosition,vessel_id as vesselName,sector_id as sector,sch_start_date as startDate,sch_end_date  as endDate,start_port as startPort,end_port as endPort from get_running_voyage('');";
	    
	    List<RunningVoyageBean> runningVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(RunningVoyageBean.class));
	    
	    return runningVoyageList;
	}

	
}
