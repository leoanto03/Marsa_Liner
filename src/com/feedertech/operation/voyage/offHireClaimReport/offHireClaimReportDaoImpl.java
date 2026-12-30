package com.feedertech.operation.voyage.offHireClaimReport;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.rca.RCASupportBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveQueryUtil;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveQueryUtil;

@Repository
public class offHireClaimReportDaoImpl implements offHireClaimReportDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Value("${export.files.absolutePath}")
	private String systemPath;
	
	@Override
	public offHireClaimReportResultBean getVesselList() {
		offHireClaimReportResultBean resultBean = new offHireClaimReportResultBean();
		List<offHireClaimReportBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(offHireClaimReportQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<>(offHireClaimReportBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List<offHireClaimReportBean> getVoyageList(String vessel) {
		List<offHireClaimReportBean> offHireClaimReportBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(offHireClaimReportQueryUtil.GET_VOYAGE_LIST, new Object[] { vessel.trim() });
			for (Map row : rows) {
				offHireClaimReportBean bean = new offHireClaimReportBean();
				bean.setId((String) row.get("voyagecode"));
				bean.setText((String) row.get("voyagecode"));
				bean.setVoyageCode((String) row.get("voyagecode"));
				bean.setVesselCode(vessel);
				offHireClaimReportBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return offHireClaimReportBean;
	}

	@Override
	public List<offHireClaimReportBean> getPortList(String voyage) {
		List<offHireClaimReportBean> offHireClaimReportBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(offHireClaimReportQueryUtil.GET_PORT_LIST, new Object[] { voyage.trim() });
			for (Map row : rows) {
				offHireClaimReportBean bean = new offHireClaimReportBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortSeq(String.valueOf(row.get("portseq")));
				offHireClaimReportBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return offHireClaimReportBean;
	}

//	@Override
//	public offHireClaimReportBean getVoyagePortDetails(String voyageCode, String portCode) {
//	    try {
//	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//	        String VoyageCode = voyageCode != null ? voyageCode.trim() : "";
//	        String PortCode = portCode != null && portCode.contains("-")
//	                ? portCode.trim().split("-")[1].trim()
//	                : "";
//	        String PortSeq = portCode != null && portCode.contains("-")
//	                ? portCode.trim().split("-")[0].trim()
//	                : "";
//
//	        System.out.println("Query = " + offHireClaimReportQueryUtil.GET_VOYAGE_PORT_DETAILS);
//
//	        return jdbcTemplate.queryForObject(
//	                offHireClaimReportQueryUtil.GET_VOYAGE_PORT_DETAILS,
//	                new Object[]{  VoyageCode, PortCode,PortSeq },
//	                (rs, rowNum) -> {
//	                    offHireClaimReportBean b = new offHireClaimReportBean();
//
//	                    Timestamp fromTs = rs.getTimestamp("off_hire_from");
//	                    Timestamp toTs = rs.getTimestamp("off_hire_to");
//
//	                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.ENGLISH);
//	                    b.setValidFrom(fromTs != null ? sdf.format(fromTs) : null);
//	                    b.setValidTo(toTs != null ? sdf.format(toTs) : null);
//
//	                    if (fromTs != null && toTs != null) {
//	                        LocalDateTime from = fromTs.toLocalDateTime();
//	                        LocalDateTime to = toTs.toLocalDateTime();
//	                        Duration duration = Duration.between(from, to);
//
//	                        long totalMinutes = duration.toMinutes();
//	                        long weeks = totalMinutes / (7 * 24 * 60);
//	                        long days = (totalMinutes % (7 * 24 * 60)) / (24 * 60);
//	                        long hours = (totalMinutes % (24 * 60)) / 60;
//	                        long minutes = totalMinutes % 60;
//
//	                        b.setTotalLost(weeks + " weeks, " + days + " days, " + hours + " hours, " + minutes + " mins");
//	                    }
//
//	                    b.setCharterHireRate(rs.getString("charter_hire_amount"));
//	                    b.setOffHireAmt(rs.getString("off_hire_amt"));
//	                    b.setBunkerAmt(rs.getString("bunkeramt"));
//	                    b.setTotaloffHireAmt(rs.getString("totaloffHireAmt"));
//	                    
//	                    return b;
//	                }
//	        );
//	    } catch (DataAccessException e) {
//	        System.out.println("Error executing query: " + e.getMessage());
//	        e.printStackTrace();
//	        return null;
//	    }
//	}
	
	@Override
	public offHireClaimReportBean getVoyagePortDetails(String voyageCode, String portCode, String offHireNo) {
	    try {
	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	        String VoyageCode = voyageCode != null ? voyageCode.trim() : "";
	        String PortCode = portCode != null && portCode.contains("-")
	                ? portCode.trim().split("-")[1].trim()
	                : "";
	        String PortSeq = portCode != null && portCode.contains("-")
	                ? portCode.trim().split("-")[0].trim()
	                : "";

	        System.out.println("Query = " + offHireClaimReportQueryUtil.GET_VOYAGE_PORT_DETAILS);

	        List<offHireClaimReportBean> result = jdbcTemplate.query(
	            offHireClaimReportQueryUtil.GET_VOYAGE_PORT_DETAILS,
	            new Object[]{VoyageCode, PortCode, PortSeq, offHireNo},
	            (rs, rowNum) -> {
	                offHireClaimReportBean b = new offHireClaimReportBean();

	                Timestamp fromTs = rs.getTimestamp("off_hire_from");
	                Timestamp toTs = rs.getTimestamp("off_hire_to");

	                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.ENGLISH);
	                b.setValidFrom(fromTs != null ? sdf.format(fromTs) : null);
	                b.setValidTo(toTs != null ? sdf.format(toTs) : null);

	                if (fromTs != null && toTs != null) {
	                    LocalDateTime from = fromTs.toLocalDateTime();
	                    LocalDateTime to = toTs.toLocalDateTime();
	                    Duration duration = Duration.between(from, to);

	                    long totalMinutes = duration.toMinutes();
	                    long weeks = totalMinutes / (7 * 24 * 60);
	                    long days = (totalMinutes % (7 * 24 * 60)) / (24 * 60);
	                    long hours = (totalMinutes % (24 * 60)) / 60;
	                    long minutes = totalMinutes % 60;

	                    b.setTotalLost(weeks + " weeks, " + days + " days, " + hours + " hours, " + minutes + " mins");
	                }

	                b.setCharterHireRate(rs.getString("charter_hire_amount"));
	                b.setOffHireAmt(rs.getString("off_hire_amt"));
	                b.setBunkerAmt(rs.getString("bunkeramt"));
	                b.setTotaloffHireAmt(rs.getString("totaloffHireAmt"));

	                return b;
	            }
	        );

	        return result.isEmpty() ? null : result.get(0);

	    } catch (DataAccessException e) {
	        System.out.println("Error executing query: " + e.getMessage());
	        e.printStackTrace();
	        return null;
	    }
	}

	
	@Override
	public offHireClaimReportResultBean addOffHireClaimReport(offHireClaimReportBean objOffHireClaimReportBean,MultipartFile[] files,
			HttpServletRequest request) throws Exception {
		offHireClaimReportResultBean objoffHireClaimReportBean = new offHireClaimReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String OffHireClaimNo = "";
		try {

			OffHireClaimNo = generateOffHireCostNumber();

			jdbcTemplate.update(offHireClaimReportQueryUtil.SAVE_CLAIMCOST,
					new Object[] {
							OffHireClaimNo,
							objOffHireClaimReportBean.getVesselCode(),
							objOffHireClaimReportBean.getVoyageCode(),
							objOffHireClaimReportBean.getPortCode(),
							objOffHireClaimReportBean.getVesselIssue(),
							objOffHireClaimReportBean.getStoppage(),
							nullIfEmpty(objOffHireClaimReportBean.getValidFrom()),
							nullIfEmpty(objOffHireClaimReportBean.getValidTo()),
							nullIfEmpty(objOffHireClaimReportBean.getTotalLost()),

							parseDoubleSafe(objOffHireClaimReportBean.getCharterHireRate()),
							parseDoubleSafe(objOffHireClaimReportBean.getOffHireAmt()),
							objOffHireClaimReportBean.getBerthingDelay(),
							parseDoubleSafe(objOffHireClaimReportBean.getBunkerAmt()),
							parseDoubleSafe(objOffHireClaimReportBean.getTotaloffHireAmt()),
							parseDoubleSafe(objOffHireClaimReportBean.getCostForRecovery()),
							parseDoubleSafe(objOffHireClaimReportBean.getTtlCost()),
							parseDoubleSafe(objOffHireClaimReportBean.getAmtDifference()),

							objOffHireClaimReportBean.getOwnerApproved(),
							objOffHireClaimReportBean.getRemarks(),
							userDetails.getUserId()});
			
			// Insert into rca_support_files table
			String filepath = "";

			filepath = systemPath + "/rca_dep/" + OffHireClaimNo;

			List<String> fileNames = commonUtilityService.saveUploadFiles(files, filepath, false);

			for (String fileName : fileNames) {
				String fileSql = "INSERT INTO off_hire_claim_report_files (offhirecost_no, file_name, file_path,created_by,created_date) VALUES (?, ?, ?, ?, now());";
				jdbcTemplate.update(fileSql, OffHireClaimNo, fileName, filepath,userDetails.getUserId());
			}

			objoffHireClaimReportBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objoffHireClaimReportBean;
	}
	
	private double parseDoubleSafe(String value) {
		if (value == null || value.trim().isEmpty()) {
			return 0.0;
		}
		return Double.parseDouble(value.trim());
	}

	private String nullIfEmpty(String value) {
		return (value == null || value.trim().isEmpty()) ? null : value.trim();
	}
	
	private String generateOffHireCostNumber() {
		String OffHireClaimNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			String query1 = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_CURRENT_YEAR, new Object[] {}, String.class);
			sCurrentYear = query1.substring(2);
			sJVYearWithLike = "OHC" + sCurrentYear + "%";
			sJVYear = "OHC" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(offHireClaimReportQueryUtil.AUTO_GEN_OHCN_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
			for (Map row : rows) {
				OffHireClaimNo = (String) row.get("offhirecost_no");
				System.out.println("OffHireCost Number:" + OffHireClaimNo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return OffHireClaimNo;
	}
	
	@Override
	public List<offHireClaimReportBean> getClaimList(int limit, int offset) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<offHireClaimReportBean> lOffHireClaimReportBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lOffHireClaimReportBean = jdbcTemplate.query(offHireClaimReportQueryUtil.GET_CLAIM_COST_LIST,
					new BeanPropertyRowMapper<>(offHireClaimReportBean.class));

		} catch (DataAccessException e) {			
			e.printStackTrace();
		}
		return lOffHireClaimReportBean;
	}
	
	@Override
	public offHireClaimReportBean editClaim(String claimNo){
		offHireClaimReportBean claimBean = null;

	    try {
	    	claimBean = jdbcTemplate.queryForObject(
	    			offHireClaimReportQueryUtil.EDIT_OFFHIRE_CLAIM,
	            new Object[]{claimNo},
	            new BeanPropertyRowMapper<>(offHireClaimReportBean.class)
	        );
	    	
	    	
	    	claimBean.setFiles(getFileListByTab(claimNo));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return claimBean;
	}
	
	private List<offHireClaimReportBean> getFileListByTab(String claimNo) {
		String sql = "SELECT file_name as filename,file_path as filepath FROM off_hire_claim_report_files WHERE offhirecost_no = ?";
		return jdbcTemplate.query(sql, new Object[] { claimNo },
				new BeanPropertyRowMapper<>(offHireClaimReportBean.class));
	}
	
	@Override
	public offHireClaimReportResultBean update(offHireClaimReportBean objOffHireClaimReportBean,MultipartFile[] files) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		offHireClaimReportResultBean objBean = new offHireClaimReportResultBean();
	    try {
	    	
	        int rows = jdbcTemplate.update(offHireClaimReportQueryUtil.UPDATE_CLAIM,
	        	    nullIfEmpty(objOffHireClaimReportBean.getVesselIssue()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getStoppage()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getValidFrom()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getValidTo()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getTotalLost()),

	        	    parseDoubleSafe(objOffHireClaimReportBean.getCharterHireRate()),
	        	    parseDoubleSafe(objOffHireClaimReportBean.getOffHireAmt()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getBerthingDelay()),

	        	    parseDoubleSafe(objOffHireClaimReportBean.getBunkerAmt()),
	        	    parseDoubleSafe(objOffHireClaimReportBean.getTotaloffHireAmt()),
	        	    parseDoubleSafe(objOffHireClaimReportBean.getCostForRecovery()),
	        	    parseDoubleSafe(objOffHireClaimReportBean.getTtlCost()),
	        	    parseDoubleSafe(objOffHireClaimReportBean.getAmtDifference()),

	        	    nullIfEmpty(objOffHireClaimReportBean.getOwnerApproved()),
	        	    nullIfEmpty(objOffHireClaimReportBean.getRemarks()),
	        	    userDetails.getUserId(),
	        	    objOffHireClaimReportBean.getOffclaimNo());

			// Insert into rca_support_files table
			String filepath = "";

			filepath = systemPath + "/rca_dep/" + objOffHireClaimReportBean.getOffclaimNo();

			List<String> fileNames = commonUtilityService.saveUploadFiles(files, filepath, false);

			for (String fileName : fileNames) {
				String fileSql = "INSERT INTO off_hire_claim_report_files (offhirecost_no, file_name, file_path,created_by,created_date) VALUES (?, ?, ?, ?, now());";
				jdbcTemplate.update(fileSql, objOffHireClaimReportBean.getOffclaimNo(), fileName, filepath, userDetails.getUserId());
			}

	        objBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        objBean.setSuccess(false);
	    }
	    return objBean;
	}
	
	@Override
	public boolean delete(String claimNo) {
		boolean isDeleted = false;
		int rows = 0;
	    try {
	    	 rows = jdbcTemplate.update(offHireClaimReportQueryUtil.DELETE_Claim_files, claimNo);
	         rows = jdbcTemplate.update(offHireClaimReportQueryUtil.DELETE_Claim, claimNo);
	        return rows > 0;
	    } catch (Exception e) {
	        e.printStackTrace();;
	    }
		return isDeleted;
	}

	@Override
	public List<offHireClaimReportBean> getList(offHireClaimReportBean objOffHireClaimReportBean) {
		// TODO Auto-generated method stub
		List<offHireClaimReportBean> list = new ArrayList<>();

		String sql = "SELECT offclaimno, vesselcode, voyagecode, portcode,sectorCode, vesselissue, stoppage, "
				+ "validfrom, validto, totallost, charterhirerate, offhireamt,bunkerAmt,totaloffHireAmt, berthingdelay, "
				+ "costforrecovery, ttlcost, amtdifference, ownerapproved, remarks, createdby "
				+ "FROM vessel_tech_incident_summary(?, ?, ?)";

		try {
			list = jdbcTemplate.query(sql,
					new Object[] { objOffHireClaimReportBean.getVoyageCode(), objOffHireClaimReportBean.getValidFrom(), objOffHireClaimReportBean.getValidTo()
					}, new BeanPropertyRowMapper<>(offHireClaimReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<offHireClaimReportBean> getoffhireList(String voyageCode, String portCode) {
		List<offHireClaimReportBean> offHireClaimReportBean = new ArrayList<>();
		try {
			
			String VoyageCode = voyageCode != null ? voyageCode.trim() : "";
			String PortCode = portCode != null && portCode.contains("-") ? portCode.trim().split("-")[1].trim() : "";
			String PortSeq = portCode != null && portCode.contains("-") ? portCode.trim().split("-")[0].trim() : "";
		
			offHireClaimReportBean = jdbcTemplate.query(offHireClaimReportQueryUtil.GET_OFFHIRE_LIST, new Object[] { VoyageCode.trim(),PortCode.trim(),PortSeq.trim() },new BeanPropertyRowMapper<>(offHireClaimReportBean.class));
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return offHireClaimReportBean;
	}
}
