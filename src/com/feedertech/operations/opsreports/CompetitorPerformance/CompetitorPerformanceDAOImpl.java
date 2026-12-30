package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;

@Repository
public class CompetitorPerformanceDAOImpl implements CompetitorPerformanceDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselMasterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CompetitorPerformanceBean> getCompetitorPerformanceList(int limit, int offset) {
		List<CompetitorPerformanceBean> lCompetitorPerformanceBean = new ArrayList<>();

		try {
			lCompetitorPerformanceBean = jdbcTemplate.query(CompetitorPerformanceQueryUtil.sviewAllHdr,
					new BeanPropertyRowMapper<>(CompetitorPerformanceBean.class));
			
			try {
				CompetitorPerformanceBean beanLog = new CompetitorPerformanceBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompetitorPerformanceList", e);
		}
		return lCompetitorPerformanceBean;
	}

	@Override
	public CompetitorPerformanceBean getDetails(String mmrId) {
		boolean flag = false;
		List<CompetitorPerformanceBean> list = new ArrayList<>();
		CompetitorPerformanceBean lCompetitorPerformanceBean = new CompetitorPerformanceBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CompetitorPerformanceQueryUtil.sviewHeader, new Object[] { mmrId });

			for (Map row : rows) {
				lCompetitorPerformanceBean.setMmrId(mmrId);
				lCompetitorPerformanceBean.setMloName((String) row.get("CUST_NAME"));
				lCompetitorPerformanceBean.setPol((String) row.get("pol"));
				lCompetitorPerformanceBean.setPod((String) row.get("pod"));
				lCompetitorPerformanceBean.setMmrMonth((String) row.get("MMR_MONTH"));
				lCompetitorPerformanceBean.setMmrYear((String) row.get("MMR_YEAR"));
				lCompetitorPerformanceBean.setEtyCumulative(Integer.parseInt(row.get("ETY_CUMULATIVE").toString()));
				lCompetitorPerformanceBean.setLdnCumulative(Integer.parseInt(row.get("LDN_CUMULATIVE").toString()));
				lCompetitorPerformanceBean.setTotalCumulative(Integer.parseInt(row.get("TOTAL_CUMULATIVE").toString()));
				lCompetitorPerformanceBean.setTitle((String) row.get("TITLE"));
				lCompetitorPerformanceBean.setTotalJv((String) row.get("total_JV"));
				lCompetitorPerformanceBean.setNonJv((String) row.get("non_JV"));
				lCompetitorPerformanceBean.setJvShare((String) row.get("JV_SHARE"));
				lCompetitorPerformanceBean.setSsfShare((String) row.get("SSF_SHARE"));

				flag = true;
			}

			if (flag) {
				lCompetitorPerformanceBean.setDtlList(getTableDetails(mmrId, lCompetitorPerformanceBean));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return lCompetitorPerformanceBean;
	}

	public ArrayList<CompetitorPerformanceBeanDtl> getTableDetails(String mmrId, CompetitorPerformanceBean bean) {
		int fullTot = 0;
		ArrayList<CompetitorPerformanceBeanDtl> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CompetitorPerformanceQueryUtil.sviewDetail, new Object[] { mmrId });

			for (Map row : rows) {

				CompetitorPerformanceBeanDtl lCompetitorPerformanceBean = new CompetitorPerformanceBeanDtl();
				lCompetitorPerformanceBean.setSlotCode((String) row.get("SLOT_CODE"));
				lCompetitorPerformanceBean.setEty(Integer.parseInt(row.get("ETY").toString()));
				lCompetitorPerformanceBean.setLdn(Integer.parseInt(row.get("LDN").toString()));
				lCompetitorPerformanceBean.setTotal(Integer.parseInt(row.get("TOTAL").toString()));

				fullTot += Integer.parseInt(row.get("TOTAL").toString());

				list.add(lCompetitorPerformanceBean);

			}

			bean.setFullTotal(fullTot);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void delete(String mmrId) {

		jdbcTemplate.update(CompetitorPerformanceQueryUtil.sdeletedtl, new Object[] { mmrId });
		jdbcTemplate.update(CompetitorPerformanceQueryUtil.sdeleteHdr, new Object[] { mmrId });

	}

	@Override
	public void bulkDelete(CompetitorPerformanceBean objCompetitorPerformanceBean) {
		String query = "";
		try {
			String whereCond = whereCondition(objCompetitorPerformanceBean);
			List<Map<String, Object>> rows = new ArrayList();

			query = CompetitorPerformanceQueryUtil.deleteRecords + whereCond;
			rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				String mmrId = (String) row.get("MMRID");

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.sdeletedtl, new Object[] { mmrId });
				jdbcTemplate.update(CompetitorPerformanceQueryUtil.sdeleteHdr, new Object[] { mmrId });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bulkDelete", e);
		}

	}

	@Override
	public CompetitorPerformanceResultBean getPort() {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();

		List<CompetitorPerformanceResultBean> rows = new ArrayList<>();
		List<CompetitorPerformanceResultBean> mloRows = new ArrayList<>();
		List<CompetitorPerformanceResultBean> slotRows = new ArrayList<>();
		List<CompetitorPerformanceResultBean> voyageRows = new ArrayList<>();

		try {

			rows = jdbcTemplate.query(CompetitorPerformanceQueryUtil.getPort,
					new BeanPropertyRowMapper<>(CompetitorPerformanceResultBean.class));
			mloRows = jdbcTemplate.query(CompetitorPerformanceQueryUtil.getMlo,
					new BeanPropertyRowMapper<>(CompetitorPerformanceResultBean.class));
			slotRows = jdbcTemplate.query(CompetitorPerformanceQueryUtil.getSlot,
					new BeanPropertyRowMapper<>(CompetitorPerformanceResultBean.class));
			voyageRows = jdbcTemplate.query(CompetitorPerformanceQueryUtil.getVoyage,
					new BeanPropertyRowMapper<>(CompetitorPerformanceResultBean.class));
			objCompetitorPerformanceResultBean.setPolList(rows);
			objCompetitorPerformanceResultBean.setMloList(mloRows);
			objCompetitorPerformanceResultBean.setSlotList(slotRows);
			objCompetitorPerformanceResultBean.setVoyageList(voyageRows);
		} catch (Exception e) {
			//LOGGER.error("Error in getPort", e);
		}
		return objCompetitorPerformanceResultBean;
	}

	private String generateHdrId() throws SQLException {
		String hdrId = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CompetitorPerformanceQueryUtil.getMMRHdrId);
			for (Map row : rows) {
				hdrId = row.get("MMRHDRID").toString();
			}
		} catch (Exception e) {
			//LOGGER.error("Error in generateHdrId", e);
		}
		return hdrId;
	}

	private String generateDetailId() throws SQLException {
		String dtlId = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CompetitorPerformanceQueryUtil.getMMRDtlId);
			for (Map row : rows) {
				dtlId = row.get("MMRDTLID").toString();
			}
		} catch (Exception e) {
			//LOGGER.error("Error in generateDetailId", e);
		}
		return dtlId;
	}

	@Override
	public String uploadFile(CompetitorPerformanceBean objBean, List bookingList, String userId) {

		String alertMsg = "";
		boolean flag = false;
		try {
			int size = bookingList.size();

			Iterator ite = bookingList.iterator();
			int i = 1;

			String HdrId = "";
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();
				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				HdrId = generateHdrId();
				int ety = 0;
				int ldn = 0;
				int total = 0;
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = mmrBean.getEtyCumulative();
					ldn = mmrBean.getLdnCumulative();
					total = mmrBean.getTotal();
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title, userId });

				for (int j = 0; j < objPerform.getSlotMMRList().size() - 1; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();

					String slot = mmrBean.getSlot().trim();
					ety = mmrBean.getEtyCumulative();
					ldn = mmrBean.getLdnCumulative();
					total = mmrBean.getTotal();

					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, total, userId });
				}

				flag = true;

			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (Exception e) {
			//LOGGER.error("Error in uploadFile", e);
		}
		return alertMsg;

	}

	@Override
	public String uploadFileFormat1(CompetitorPerformanceBean objBean, List bookingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 1;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
				} else {
					ety = 0;
					ldn = 0;
					total = 0;
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title, userId });

				for (int j = 0; j < objPerform.getSlotMMRList().size() - 1; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();
					String slot = mmrBean.getSlot().trim();
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, total, userId });
				}

				flag = true;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat1", sqle);
		}
		return alertMsg;

	}

	@Override
	public String uploadFileFormat2(List total, List rowNum, List heading, CompetitorPerformanceBean objBean, String userId) {
		String alertMsg = null;
		boolean flag = false;
		try {
			String rowWiseValues[] = new String[total.size()];
			String HdrId = "";

			for (int i = 0; i < total.size(); i++) {
				rowWiseValues[i] = total.get(i).toString();
				String rowValues = rowWiseValues[i];
				String removeBrackets = rowValues.replaceAll("[\\[\\](){}]", "");
				String colName = "";
				String splitData[];
				splitData = removeBrackets.split(",");
				String rowName;
				rowName = (String) rowNum.get(i);
				int ety = 0;
				int ldn = 0;
				int totalData = 0;
				int totalJV = 0;
				int nonJV = 0;
				int JVshare = 0;
				int SSFshare = 0;
				int SSF = 0;
				double JV;
				double SSFs;
				double totalJV_double = 0;
				double totalData_double = 0;
				double SSF_double = 0;

				SSF = Integer.parseInt(splitData[0].trim());
				totalJV = Integer.parseInt(splitData[heading.size() - 5].trim());
				nonJV = Integer.parseInt(splitData[heading.size() - 4].trim());
				totalData = Integer.parseInt(splitData[heading.size() - 3].trim());

				totalData_double = Integer.parseInt(splitData[heading.size() - 3].trim());
				SSF_double = Integer.parseInt(splitData[0].trim());
				totalJV_double = Integer.parseInt(splitData[heading.size() - 5].trim());

				JV = (totalJV_double / totalData_double);
				SSFs = (SSF_double / totalData_double);
				JVshare = (int) Math.round(JV * 100);
				SSFshare = (int) Math.round(SSFs * 100);

				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = rowName;
				String title = objBean.getTitle().trim();
				ety = 0;
				ldn = 0;

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr1,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, totalData, title, userId, totalJV, nonJV, JVshare, SSFshare });

				for (int j1 = 0; j1 < splitData.length - 5; j1++) {

					String data1 = splitData[j1];

					String dtlId = generateDetailId();
					String slot = (String) heading.get(j1);
					int value = Integer.parseInt(data1.trim());
					ety = 0;
					ldn = 0;
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, value, userId });
				}
				flag = true;

			}
			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return alertMsg;

	}

	@Override
	public String uploadFileFormat3(List total, List rowNum, List heading, CompetitorPerformanceBean objBean, String userId) {
		String alertMsg = null;
		boolean flag = false;
		try {
			String rowWiseValues[] = new String[total.size()];
			String HdrId = "";
			Iterator ite = objBean.getRowList().iterator();
			int i = 1;
			while (ite.hasNext()) {

				CompetitorPerformanceBean obj = (CompetitorPerformanceBean) ite.next();
				int ety = 0;
				int ldn = 0;
				int totalData = 0;
				int totalJV = 0;
				int nonJV = 0;
				int JVshare = 0;
				int SSFshare = 0;
				String sailingDate = obj.getYear1();
				String splitDate[] = sailingDate.split(" ");

				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = obj.getMlo();
				String title = objBean.getTitle().trim();
				String voyage = obj.getVoyage();
				String date = splitDate[2] + "/" + splitDate[1];
				ety = 0;
				ldn = 0;
				int value = obj.getTwentys();

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr3, new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn,
						totalData, title, userId, totalJV, nonJV, JVshare, SSFshare, voyage, date });

				String dtlId = generateDetailId();
				String slot = "-";
				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, value, userId });
				flag = true;

			}
			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return alertMsg;

	}

	private String whereCondition(CompetitorPerformanceBean objCompetitorPerformanceBean) {
		String whereCond = " ";

		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getSlot())) {
			whereCond = whereCond + " and dtl.SLOT_CODE = '" + objCompetitorPerformanceBean.getSlot() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getMlo())) {
			whereCond = whereCond + " and hdr.CUST_NAME = '" + objCompetitorPerformanceBean.getMlo() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getPol())) {
			whereCond = whereCond + " and hdr.POL = '" + objCompetitorPerformanceBean.getPol() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getPod())) {
			whereCond = whereCond + " and hdr.POD = '" + objCompetitorPerformanceBean.getPod() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromMonth())) {
			whereCond = whereCond + " and to_char(to_timestamp (hdr.MMR_MONTH::text, 'MM'), 'MM') >= '" + objCompetitorPerformanceBean.getFromMonth() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getToMonth())) {
			whereCond = whereCond + " and to_char(to_timestamp (hdr.MMR_MONTH::text, 'MM'), 'MM') <= '" + objCompetitorPerformanceBean.getToMonth() + "'";
		}
//		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromYear())) {
//			whereCond = whereCond + " and hdr.MMR_year >= '" + objCompetitorPerformanceBean.getFromYear() + "'";
//		}
//		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())) {
//			whereCond = whereCond + " and hdr.MMR_year <= '" + objCompetitorPerformanceBean.getToYear() + "'";
//		}
		
		
		if(!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromYear()) && !"".equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())){
			   if((objCompetitorPerformanceBean.getFromYear()).equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())){
				   whereCond = whereCond + " and hdr.MMR_year= '" + objCompetitorPerformanceBean.getToYear() + "'";
			   }
			}
			   else if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromYear())) {
				whereCond = whereCond + " and hdr.MMR_year >= '" + objCompetitorPerformanceBean.getFromYear() + "'";
			   }
			
		if(!(objCompetitorPerformanceBean.getFromYear()).equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())){
			if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())) {
				whereCond = whereCond + " and hdr.MMR_year<= '" + objCompetitorPerformanceBean.getToYear() + "'";
			}
			}

		return whereCond;
	}

	private String whereCondition1(CompetitorPerformanceBean objCompetitorPerformanceBean) {
		String whereCond1 = " ";


		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getSlot())) {
			whereCond1 = whereCond1 + " and  SLOT_CODE = '" + objCompetitorPerformanceBean.getSlot() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getMlo())) {
			whereCond1 = whereCond1 + " and  CUST_NAME = '" + objCompetitorPerformanceBean.getMlo() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getPol())) {
			whereCond1 = whereCond1 + " and  POL = '" + objCompetitorPerformanceBean.getPol() + "'";
		}
		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getPod())) {
			whereCond1 = whereCond1 + " and  POD = '" + objCompetitorPerformanceBean.getPod() + "'";
		}
//		if (!CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getFromMonth())  ) {
//			whereCond1 = whereCond1 + " and to_char(to_timestamp (hdr.MMR_MONTH::text, 'MM'), 'MM')  >= '" + objCompetitorPerformanceBean.getFromMonth() + "'";
//		}
//		if (!CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getToMonth()) ) {
//			whereCond1 = whereCond1 + " and to_char(to_timestamp (hdr.MMR_MONTH::text, 'MM'), 'MM')  <= '" + objCompetitorPerformanceBean.getToMonth() + "'";
//		}
		
		if(  !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getFromYear()) && !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getFromMonth()) ){
		 	whereCond1 = whereCond1 + " and to_date(mmr_month||'/'||mmr_year,'mm/yyyy') >=to_date( '"+objCompetitorPerformanceBean.getFromMonth()+"'||'/'||'"+objCompetitorPerformanceBean.getFromYear()+"','mm/yyyy')";
		}else if(  !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getFromYear()) ){
		 	whereCond1 = whereCond1 + " and hdr.MMR_year >= '" + objCompetitorPerformanceBean.getFromYear() + "'";
		}
		if(  !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getToYear()) && !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getToMonth()) ){
		 	whereCond1 = whereCond1 + " and to_date(mmr_month||'/'||mmr_year,'mm/yyyy') <=to_date( '"+objCompetitorPerformanceBean.getToMonth()+"'||'/'||'"+objCompetitorPerformanceBean.getToYear()+"','mm/yyyy')";
		}else if(  !CommonExcelUtils.isEmpty(objCompetitorPerformanceBean.getToYear()) ){
		 	whereCond1 = whereCond1 + " and hdr.MMR_year <= '" + objCompetitorPerformanceBean.getToYear() + "'";
		}
		
		
//		if(!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromYear()) && !"".equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())){
//		 	whereCond1 = whereCond1 +" and hdr.MMR_year<= '" + objCompetitorPerformanceBean.getToYear() + "'"+ " and hdr.MMR_year >= '" + objCompetitorPerformanceBean.getFromYear() + "'";
//		}
//		else if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getFromYear())) {
//			whereCond1 = whereCond1 + " and hdr.MMR_year >= '" + objCompetitorPerformanceBean.getFromYear() + "'";
//		}
		
//	if(!(objCompetitorPerformanceBean.getFromYear()).equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())){
//		if (!"".equalsIgnoreCase(objCompetitorPerformanceBean.getToYear())) {
//			whereCond1 = whereCond1 + " and hdr.MMR_year<= '" + objCompetitorPerformanceBean.getToYear() + "'";
//		}
//		}

		return whereCond1;
	}

	@Override
	public CompetitorPerformanceBean generateCompetitorReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String filePath)
			throws CustomException {
		List slotList = new ArrayList();
		ArrayList mmrList = new ArrayList();
		ArrayList slotcodeList = new ArrayList();
		try {

			String whereCond1 = whereCondition1(objCompetitorPerformanceBean);

			String MMR_codequery = CompetitorPerformanceQueryUtil.MMR_codequery + whereCond1 + " ORDER BY MMR_ID ";
			String mmr_Details = CompetitorPerformanceQueryUtil.mmr_Details + whereCond1
					+ "  group by MMR_ID,CUST_NAME,POL,POD,MMR_MONTH,MMR_YEAR,SLOT_CODE,TOTAL_JV,NON_JV,JV_SHARE,SSF_SHARE,TOTAL_CUMULATIVE ORDER BY MMR_ID,CUST_NAME,SLOT_CODE ";

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(MMR_codequery);

			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(mmr_Details);

			for (Map row : rows2) {
				String mmr_id = row.get("mmr_id").toString();
				System.out.println("mmr_id :" + mmr_id);
				mmrList.add(mmr_id);
			}

			ArrayList<String> slotListt = new ArrayList<>();
			for (int i = 0; i < mmrList.size(); i++) {
				slotListt.add("'" + mmrList.get(i) + "'");
			}
			String id = slotListt.toString().replaceAll("\\[|\\]", "");
			String slot_query = CompetitorPerformanceQueryUtil.slot_query + "(" + id + ")" + " ORDER BY SLOT_CODE";

			slotList = jdbcTemplate.queryForList(slot_query);

			for (Object result : slotList) {
				HashMap map = (HashMap) result;
				for (Object key : map.keySet()) {
					System.out.println("key = " + key);
					System.out.println("val = " + map.get(key));
					slotcodeList.add(map.get(key));
				}
			}

			createCompetitorReport(slotcodeList, rows3, filePath);
			System.out.println("ResultSet" + slotList.size());
		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return null;
	}
	
	@Override
	public String uploadFileFormat5(  CompetitorPerformanceBean objBean, String userId) {
		String alertMsg = null;
		boolean flag = false;
		try {
			String HdrId = "";
			Iterator ite = objBean.getRowList().iterator();
			while (ite.hasNext()) {

				CompetitorPerformanceBean obj = (CompetitorPerformanceBean) ite.next();
				int ety = 0;
				int ldn = 0;
				int totalData = 0;
				int totalJV = 0;
				int nonJV = 0;
				int JVshare = 0;
				int SSFshare = 0;
				String sailingDate = obj.getYear1();
				String splitDate[] = sailingDate.split(" ");

				HdrId = generateHdrId();
				String pol = obj.getPol().trim();
				String pod = obj.getPod().trim();
				String month = obj.getMmrMonth().trim().toUpperCase();
				String year = obj.getMmrYear().trim();
				String mlo = obj.getMlo();
				String title = obj.getTitle().trim();
				String voyage = obj.getVoyage();
				String date = splitDate[2] + "/" + splitDate[1];
				ety = 0;
				ldn = 0;
				int value = obj.getTwentys();
				String slot = obj.getSlot();

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr5, new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn,
						totalData, title, userId, totalJV, nonJV, JVshare, SSFshare, voyage, date,"YES" });

				String dtlId = generateDetailId();
				 
				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, value, userId });
				flag = true;

			}
			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return alertMsg;

	}
	
	@Override
	public String uploadFileFormat6(CompetitorPerformanceBean objBean, List bookingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 1;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				String sailingDate="";
				String voyage = "";
				ety = 0;
				ldn = 0;
				
				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
					  sailingDate = mmrBean.getYear1();
					  voyage=mmrBean.getVoyage();
				} else {
					ety = 0;
					ldn = 0;
					total = 0;
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr6,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title, userId,voyage,sailingDate,"YES" });

				for (int j = 0; j < objPerform.getSlotMMRList().size() - 1; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();
					String slot = mmrBean.getSlot().trim();
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, total, userId });
				}

				flag = true;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat1", sqle);
		}
		return alertMsg;

	}
	
	@Override
	public String cmnRptUpload(CompetitorPerformanceBean objBean, List bookingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 1;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				String sailingDate="";
				String voyage = "";
				ety = 0;
				ldn = 0;
				
				HdrId = generateHdrId();
				String pol = objPerform.getPol().trim();
				String pod = objPerform.getPod().trim();
				String month = objPerform.getMmrMonth().trim().toUpperCase();
				String year = objPerform.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = mmrBean.getEtyCumulative();
					ldn = mmrBean.getLdnCumulative();
					total = mmrBean.getTotal();
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr_cmn,
						new Object[] { HdrId, pol, pod,objPerform.getMmrFpod(),objPerform.getMmrSector(), month, year, mlo, ety, ldn, total, title, userId });
				UserLog userLogs = userlogDao.userLogForInsert(objPerform, pol + pod+objPerform.getMmrFpod()+objPerform.getMmrSector()+ month+ year+ mlo, userId);

				for (int j = 0; j < objPerform.getSlotMMRList().size() ; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();

					String slot = mmrBean.getSlot().trim();
					ety = mmrBean.getEtyCumulative();
					ldn = mmrBean.getLdnCumulative();
					total = mmrBean.getTotal();

					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, total, userId });
					userlogDao.userLogForInsert(mmrBean, HdrId + slot , userId);
				}

				flag = true;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat1", sqle);
		}
		return alertMsg;

	}
	
	@Override
	public String milahaService(CompetitorPerformanceBean objBean, List bookingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 1;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				String sailingDate = objBean.getYear1();
				String voyage = objBean.getVoyage();
				ety = 0;
				ldn = 0;
				
				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
				} else {
					ety = 0;
					ldn = 0;
					total = 0;
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr7,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title, userId,sailingDate,voyage,"YES",objBean.getFullTotal(),
								objBean.getTeus(),objBean.getWeight()});

				for (int j = 0; j < objPerform.getSlotMMRList().size() ; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();
					String slot = mmrBean.getSlot().trim();
					//String dtlPol = mmrBean.getDtlPol().trim();
				 
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl7, new Object[] { dtlId, HdrId, "-", ety, ldn, total, userId,slot,mmrBean.getDtlTwenty().trim(),
							mmrBean.getDtlForty().trim()});
				}

				flag = true;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat1", sqle);
		}
		return alertMsg;

	}
	
	@Override
	public String galexServiceUpload(CompetitorPerformanceBean objBean, List bookingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 1;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(0);

				String sailingDate = alBean.getYear1();
				String voyage = alBean.getVoyage();
				ety = 0;
				ldn = 0;
				
				HdrId = generateHdrId();
				String pol = alBean.getPol();
				String pod = "";
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
				} else {
					ety = 0;
					ldn = 0;
					total = 0;
				}

				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr7,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title, userId,sailingDate,voyage,"YES",objBean.getFullTotal(),
								objBean.getTeus(),objBean.getWeight()});

				for (int j = 0; j < objPerform.getSlotMMRList().size() ; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();
					String slot = mmrBean.getSlot().trim();
					 String dtlPol = mmrBean.getDtlPol().trim();
				 
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl7, new Object[] { dtlId, HdrId, slot , ety, ldn, total, userId,dtlPol,Double.parseDouble(mmrBean.getDtlTwenty()),
							Double.parseDouble(mmrBean.getDtlForty())});
				}

				flag = true;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat1", sqle);
		}
		return alertMsg;

	}

	
	@Override
	public String katUpload(CompetitorPerformanceBean objBean, List<Map<String, String>>  hmList, String userId) {
		String alertMsg = "";
		String HdrId = "";
		boolean flag = false;
			
		try{
			 String[] headerArray = {"SNO", "Customer", "PIX2", "Total", "Gtotal","% SHARE"};  
		      List<String> headerList = Arrays.asList(headerArray);  
		      List<String> headerInsertList = new ArrayList<>(); 
		      List<String> dtlInsertList = new ArrayList<>();  

			String pol = objBean.getPol();
			String pod = objBean.getPod();
			String month = objBean.getMmrMonth().trim().toUpperCase();
			String year = objBean.getMmrYear().trim();
			String title = objBean.getTitle();
			
			for (Map<String, String> row : hmList) {
				String Customer="";
				String PIX2="";
				String Total="";
				String Gtotal="";
				String SHARE="";
		        for (String key : row.keySet()) {
		        {
		        	 String value = row.get(key);
		        	 if(headerList.contains(key)){
		        		 if("Customer".equalsIgnoreCase(key)){
		        			 Customer =  value;
		        		 }else if("PIX2".equalsIgnoreCase(key)){
		        			 PIX2 =  value;
		        		 }
		        		 else if("Total".equalsIgnoreCase(key)){
		        			 Total =  value;
		        		 }
		        		 else if("Gtotal".equalsIgnoreCase(key)){
		        			 Gtotal =  value;
		        		 }
		        		 else if("SHARE".equalsIgnoreCase(key)){
		        			 SHARE =  value;
		        		 }
		        		  System.out.println("Key = " + key + ", Value = " + value);
		        	 }
		         
		        	    if(!headerList.contains(key)){
		        	    	dtlInsertList.add(key+"-"+value);
		        	    	  System.out.println(key+"-"+value);
			        	 }
		        }
		        
			}
		        HdrId = generateHdrId();
		        jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr1,
						new Object[] { HdrId, pol, pod, month, year, Customer, 0, 0, Double.parseDouble(Total), title, userId,0,0,0,SHARE});

				for (int j = 0; j < dtlInsertList.size() ; j++) {
					String dtlId = generateDetailId();
					String dtl =  dtlInsertList.get(j);
					String[] dtlSplit=dtl.split("-");
					
					String slot =dtlSplit[0];
					 String dtlPol = dtlSplit[1];
					String total = dtlSplit[2];
				 
					int ety = 0;
					int ldn = 0;
				
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl7, new Object[] { dtlId, HdrId, slot , ety, ldn, Double.parseDouble(total), userId,dtlPol,0,0});
				}

				flag = true; 
		        
		        }
		 
		if (flag) {
			alertMsg = "Excel file uploaded successfully";
		}
		
		
		} catch (Exception e) {
			//LOGGER.error("Error in KCT", e);
		}
		return alertMsg;
	}
	
	
	@Override
	public String kpctUpload(CompetitorPerformanceBean objBean, List<Map<String, String>>  hmList, String userId) {
		String alertMsg = "";
		String HdrId = "";
		boolean flag = false;
			
		try{
			 String[] headerArray = {"SNO", "Customer","Total", "Gtotal","% SHARE"};  
		      List<String> headerList = Arrays.asList(headerArray);  
		      List<String> headerInsertList = new ArrayList<>(); 
		      List<String> dtlInsertList = new ArrayList<>();  

			String pol = objBean.getPol();
			String pod = objBean.getPod();
			String month = objBean.getMmrMonth().trim().toUpperCase();
			String year = objBean.getMmrYear().trim();
			String title = objBean.getTitle();
			
			for (Map<String, String> row : hmList) {
				String Customer="";
				String Total="";
				String Gtotal="";
				String SHARE="";
		        for (String key : row.keySet()) {
		        {
		        	 String value = row.get(key);
		        	 if(headerList.contains(key)){
		        		 if("Customer".equalsIgnoreCase(key)){
		        			 Customer =  value;
		        		 } 
		        		 else if("Total".equalsIgnoreCase(key)){
		        			 Total =  value;
		        		 }
		        		 else if("Gtotal".equalsIgnoreCase(key)){
		        			 Gtotal =  value;
		        		 }
		        		 else if("SHARE".equalsIgnoreCase(key)){
		        			 SHARE =  value;
		        		 }
		        		  System.out.println("Key = " + key + ", Value = " + value);
		        	 }
		         
		        	    if(!headerList.contains(key)){
		        	    	if(!key.contains("-")){
		        	    		key =key+"- ";
		        	    	}
		        	    	dtlInsertList.add(key+"-"+value);
		        	    	  System.out.println(key+"-"+value);
			        	 }
		        }
		        
			}
		        HdrId = generateHdrId();
		        jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr1,
						new Object[] { HdrId, pol, pod, month, year, Customer, 0, 0, 0, title, userId,0,0,0,SHARE});

				for (int j = 0; j < dtlInsertList.size() ; j++) {
					String dtlId = generateDetailId();
					String dtl =  dtlInsertList.get(j);
					String[] dtlSplit=dtl.split("-");
					
					String slot =dtlSplit[0];
					 String dtlPol = dtlSplit[1];
					String total = dtlSplit[2];
				 
					int ety = 0;
					int ldn = 0;
				
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl7, new Object[] { dtlId, HdrId, slot , ety, ldn, Double.parseDouble(total), userId,dtlPol,0,0});
				}

				flag = true; 
		        
		        }
		 
		if (flag) {
			alertMsg = "Excel file uploaded successfully";
		}
		
		
		} catch (Exception e) {
			//LOGGER.error("Error in KPCT", e);
		}
		return alertMsg;
	}
	
	private void createCompetitorReport(ArrayList slotcodeList, List<Map<String, Object>> rows3, String filePath) throws SQLException {

		XSSFWorkbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet("Sheet1");
		sheet.setZoom(4, 5);

		Row header = sheet.createRow( 0);
		CellStyle style = wb.createCellStyle();
		Font font = wb.createFont();

		font.setFontHeight( (short) 200);
		font.setFontName("Arial Black");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(CellStyle.ALIGN_CENTER);
		Cell cell = header.createCell( 0);
		cell.setCellStyle(style);
		cell.setCellValue("Competitor Perfomance Report");

		sheet.addMergedRegion(new CellRangeAddress(0,   0, 0,   14));

		sheet.setFitToPage(true);
		sheet.setMargin((short) 0, 0.20);
		sheet.setMargin((short) 1, 0.20);
		sheet.setMargin((short) 2, 0.20);
		sheet.setMargin((short) 3, 0.20);
		PrintSetup ps = sheet.getPrintSetup();

		Row row = sheet.createRow( 1);

		Cell cell1 = row.createCell( 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_ID");

		cell1 = row.createCell( 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("CUST_NAME");

		cell1 = row.createCell( 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("POL");

		cell1 = row.createCell( 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("POD");

		cell1 = row.createCell( 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_MONTH");

		cell1 = row.createCell( 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_YEAR");

		Row row1 = sheet.createRow( 2);
		int rowNum = 9;

		for (int i = 0; i < slotcodeList.size(); i++) {

			String slot_code = slotcodeList.get(i).toString();

			if (i == 0) {

				cell1 = row.createCell( 6);
				cell1.setCellStyle(style);
				cell1.setCellValue(slot_code);
				sheet.addMergedRegion(new CellRangeAddress(1,  1, 6,  8));

				cell1 = row1.createCell( 6);
				cell1.setCellStyle(style);
				cell1.setCellValue("ETY");

				cell1 = row1.createCell( 7);
				cell1.setCellStyle(style);
				cell1.setCellValue("LDN");

				cell1 = row1.createCell( 8);
				cell1.setCellStyle(style);
				cell1.setCellValue("TOTAL");

			} else {

				cell1 = row.createCell( rowNum);
				cell1.setCellStyle(style);
				cell1.setCellValue(slot_code);
				sheet.addMergedRegion(new CellRangeAddress(1,  1, rowNum,  rowNum + 2));

				cell1 = row1.createCell( rowNum);
				cell1.setCellStyle(style);
				cell1.setCellValue("ETY");

				cell1 = row1.createCell( rowNum + 1);
				cell1.setCellStyle(style);
				cell1.setCellValue("LDN");

				cell1 = row1.createCell( rowNum + 2);
				cell1.setCellStyle(style);
				cell1.setCellValue("TOTAL");

				rowNum += 3;
			}

		}

		cell1 = row.createCell( rowNum);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL");
		sheet.addMergedRegion(new CellRangeAddress(1,  1, rowNum,  rowNum + 2));

		cell1 = row1.createCell( rowNum);
		cell1.setCellStyle(style);
		cell1.setCellValue("ETY");

		cell1 = row1.createCell( rowNum + 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("LDN");

		cell1 = row1.createCell( rowNum + 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL");

		int colTotalJV = rowNum + 3;
		int colNonJV = rowNum + 4;
		int colJVShare = rowNum + 5;
		int colSSFShare = rowNum + 6;
		int colTotal = rowNum + 7;

		cell1 = row.createCell( colTotalJV);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL JV");

		cell1 = row.createCell( colNonJV);
		cell1.setCellStyle(style);
		cell1.setCellValue("NON JV");

		cell1 = row.createCell( colJVShare);
		cell1.setCellStyle(style);
		cell1.setCellValue("JV SHARE");

		cell1 = row.createCell( colSSFShare);
		cell1.setCellStyle(style);
		cell1.setCellValue("SSF SHARE");

		cell1 = row.createCell( colTotal);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL CUMULATIVE");

		CellStyle cellStyledf = wb.createCellStyle();
	    CreationHelper createHelper = wb.getCreationHelper();
	    short dateFormat = createHelper.createDataFormat().getFormat("MMMM");
	    cellStyledf.setDataFormat(dateFormat);
	    
		// values
		int rownum = 3;
		double etyTot = 0.0, ldnTot = 0.0, fullTot = 0.0;
		String checkId = "";

		int position = 5;
		int TotalslotSize = 0;
		HashMap<Integer, String> hm = new HashMap<>();
		for (int s = 0; s < slotcodeList.size(); s++) {
			position += 3;
			hm.put(position, slotcodeList.get(s).toString());
		}

		Row row3 = sheet.createRow( rownum);
		for (Map values : rows3) {
			if (!checkId.equalsIgnoreCase(values.get("MMR_ID").toString())) {
				++rownum;
				etyTot = 0.0;
				ldnTot = 0.0;
				fullTot = 0.0;
			}

			if (!checkId.equalsIgnoreCase(values.get("MMR_ID").toString()) || "".equalsIgnoreCase(checkId)) {
				row3 = sheet.createRow( rownum);

				Cell cell2 = row3.createCell( 0);
				cell2.setCellValue(values.get("MMR_ID").toString());

				cell2 = row3.createCell( 1);
				cell2.setCellValue(values.get("CUST_NAME").toString());

				cell2 = row3.createCell( 2);
				cell2.setCellValue(values.get("POL").toString());

				cell2 = row3.createCell( 3);
				cell2.setCellValue(values.get("POD").toString());

				cell2 = row3.createCell( 4);
				try {
					cell2.setCellValue(new SimpleDateFormat("dd/MMM/yyyy").parse("01"+"/"+values.get("MMR_MONTH").toString().trim()+"/"+(Integer.parseInt(values.get("MMR_YEAR").toString())) ));
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				cell2.setCellStyle(cellStyledf);
				
				cell2 = row3.createCell( 5);
				cell2.setCellValue(Integer.parseInt(values.get("MMR_YEAR").toString()));
			}
			for (Map.Entry m : hm.entrySet()) {
				System.out
						.println(values.get("MMR_ID").toString() + " " + m.getKey() + " " + m.getValue() + " " + values.get("slot_code").toString());
				if (values.get("slot_code").toString().equalsIgnoreCase(m.getValue().toString())) {

					int cellpostion = Integer.parseInt(m.getKey().toString());

					Cell cell2 = row3.createCell( cellpostion - 2);
					cell2.setCellValue(Double.parseDouble(values.get("ETY").toString()));

					cell2 = row3.createCell( cellpostion - 1);
					cell2.setCellValue(Double.parseDouble(values.get("LDN").toString()));

					cell2 = row3.createCell( cellpostion);
					cell2.setCellValue(Double.parseDouble(values.get("TOTAL").toString()));

					etyTot += Double.parseDouble(values.get("ETY").toString());
					ldnTot += Double.parseDouble(values.get("LDN").toString());
					fullTot += Double.parseDouble(values.get("TOTAL").toString());
				}

			}

			TotalslotSize = 6 + (slotcodeList.size() * 3);
			System.out.println("TotalslotSize = " + TotalslotSize);

			if (checkId.equalsIgnoreCase(values.get("MMR_ID").toString())) {

				Cell cell2 = row3.createCell( TotalslotSize);
				cell2.setCellValue(etyTot);

				cell2 = row3.createCell( TotalslotSize + 1);
				cell2.setCellValue(ldnTot);

				cell2 = row3.createCell( TotalslotSize + 2);
				cell2.setCellValue(fullTot);

				cell2 = row3.createCell( TotalslotSize + 3);
				cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("TOTAL_JV"))));

				cell2 = row3.createCell( TotalslotSize + 4);
				cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("NON_JV"))));

				cell2 = row3.createCell( TotalslotSize + 5);
				cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("JV_SHARE"))));

				cell2 = row3.createCell( TotalslotSize + 6);
				cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("SSF_SHARE"))));

				cell2 = row3.createCell( TotalslotSize + 7);
				cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("TOTAL_CUMULATIVE"))));

			}

			checkId = values.get("MMR_ID").toString();

		}

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);

		for (int colIndex = 0; colIndex < 100; colIndex++) {
			sheet.autoSizeColumn(colIndex);
		}

		writeExcel(wb, filePath);
	}

	@Override
	public String uploadFileFormat4(CompetitorPerformanceBean objBean, List bookingList, List headingList, String userId) {
		String alertMsg = "";
		try {
			int size = bookingList.size();
			Iterator ite = bookingList.iterator();
			int i = 0;
			int ety = 0;
			int ldn = 0;
			int total = 0;
			String HdrId = "";
			boolean flag = false;
			while (ite.hasNext()) {
				CompetitorPerformanceBean objPerform = (CompetitorPerformanceBean) ite.next();

				CompetitorPerformanceBean alBean = (CompetitorPerformanceBean) bookingList.get(i);

				HdrId = generateHdrId();
				String pol = objBean.getPol().trim();
				String pod = objBean.getPod().trim();
				String month = objBean.getMmrMonth().trim().toUpperCase();
				String year = objBean.getMmrYear().trim();
				String mlo = alBean.getMlo().trim();
				String title = objBean.getTitle();
				if (objPerform.getSlotMMRList().size() > 0) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList()
							.get(objPerform.getSlotMMRList().size() - 1);
					ety = 0;
					ldn = 0;
					total = mmrBean.getTotal();
				} else {
					ety = 0;
					ldn = 0;
					total = 0;
				}
			 
				jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRHdr5,
						new Object[] { HdrId, pol, pod, month, year, mlo, ety, ldn, total, title,userId,"0","0","0","0","","" ,"YES"  });

				for (int j = 0; j < headingList.size() - 1; j++) {
					CompetitorPerformanceBean mmrBean = (CompetitorPerformanceBean) objPerform.getSlotMMRList().get(j);
					String dtlId = generateDetailId();
					String slot = mmrBean.getSlot().trim();
					ety = mmrBean.getEtyCumulative();
					ldn = mmrBean.getLdnCumulative();
					total = ety + ldn;
					jdbcTemplate.update(CompetitorPerformanceQueryUtil.insertMMRDtl, new Object[] { dtlId, HdrId, slot, ety, ldn, total, userId });
				}

				flag = true;
				i++;
			}

			if (flag) {
				alertMsg = "Excel file uploaded successfully";
			}

		} catch (SQLException sqle) {
			//LOGGER.error("Error in uploadFileFormat4", sqle);
		}
		return alertMsg;

	}

	@Override
	public CompetitorPerformanceBean generateCompReportFLS(CompetitorPerformanceBean objCompetitorPerformanceBean, String filePath)
			throws CustomException {
		List slotList = new ArrayList();
		ArrayList mmrList = new ArrayList();
		ArrayList slotcodeList = new ArrayList();
		try {

			String whereCond1 = whereCondition1(objCompetitorPerformanceBean);

			String MMR_codequery = CompetitorPerformanceQueryUtil.MMR_codequery + whereCond1 + " ORDER BY MMR_ID ";
			String mmr_Details = CompetitorPerformanceQueryUtil.mmr_Details_fls + whereCond1 + "    ORDER BY mmr_year::integer desc,mmr_month::integer desc";

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(MMR_codequery);

			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(mmr_Details);

			for (Map row : rows2) {
				String mmr_id = row.get("mmr_id").toString();
				//System.out.println("mmr_id :" + mmr_id);
				mmrList.add(mmr_id);
			}

			System.out.println("mmr_Details :" + mmr_Details);

			ArrayList<String> slotListt = new ArrayList<>();
			for (int i = 0; i < mmrList.size(); i++) {
				slotListt.add((String) mmrList.get(i));
			}

			createCompReportFLS(rows3, filePath);
		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return null;
	}

	private void createCompReportFLS(List<Map<String, Object>> rows3, String filePath) throws SQLException {

		XSSFWorkbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet("Sheet1");
		sheet.setZoom(4, 5);

		CellStyle cellStyledf = wb.createCellStyle();
	    CreationHelper createHelper = wb.getCreationHelper();
	    short dateFormat = createHelper.createDataFormat().getFormat("MMMM");
	    cellStyledf.setDataFormat(dateFormat);
	    
		Row header = sheet.createRow( 0);
		CellStyle style = wb.createCellStyle();
		Font font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial Black");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(CellStyle.ALIGN_CENTER);
		Cell cell = header.createCell( 0);
		cell.setCellStyle(style);
		cell.setCellValue("Competitor Perfomance Report");

		sheet.addMergedRegion(new CellRangeAddress(0,  0, 0,  14));

		sheet.setFitToPage(true);
		sheet.setMargin((short) 0, 0.20);
		sheet.setMargin((short) 1, 0.20);
		sheet.setMargin((short) 2, 0.20);
		sheet.setMargin((short) 3, 0.20);
		PrintSetup ps = sheet.getPrintSetup();

		Row row = sheet.createRow( 1);

		Cell cell1 = row.createCell( 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_ID");

		cell1 = row.createCell( 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("CUST_NAME");

		cell1 = row.createCell( 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("POL");

		cell1 = row.createCell( 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("POD");

		cell1 = row.createCell( 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_MONTH");

		cell1 = row.createCell( 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_YEAR");

		cell1 = row.createCell( 6);
		cell1.setCellStyle(style);
		cell1.setCellValue("SECTOR");
		
		cell1 = row.createCell( 7);
		cell1.setCellStyle(style);
		cell1.setCellValue("SLOT_CODE");

		cell1 = row.createCell( 8);
		cell1.setCellStyle(style);
		cell1.setCellValue("ETY");

		cell1 = row.createCell( 9);
		cell1.setCellStyle(style);
		cell1.setCellValue("LDN");

		cell1 = row.createCell( 10);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL");

		cell1 = row.createCell( 11);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL_JV");

		cell1 = row.createCell( 12);
		cell1.setCellStyle(style);
		cell1.setCellValue("NON_JV");

		cell1 = row.createCell( 13);
		cell1.setCellStyle(style);
		cell1.setCellValue("JV_SHARE");

		cell1 = row.createCell( 14);
		cell1.setCellStyle(style);
		cell1.setCellValue("SSF_SHARE");

		cell1 = row.createCell( 15);
		cell1.setCellStyle(style);
		cell1.setCellValue("VSL_VOYAGE");

		cell1 = row.createCell( 16);
		cell1.setCellStyle(style);
		cell1.setCellValue("SAILING_DATE");

		// values
		int rownum = 2;

		Row row3 = sheet.createRow( rownum);
		for (Map values : rows3) {

			row3 = sheet.createRow( ++rownum);

			Cell cell2 = row3.createCell( 0);
			cell2.setCellValue(values.get("MMR_ID").toString());

			cell2 = row3.createCell( 1);
			cell2.setCellValue(values.get("CUST_NAME").toString());

			cell2 = row3.createCell( 2);
			cell2.setCellValue(values.get("POL").toString());

			cell2 = row3.createCell( 3);
			cell2.setCellValue(values.get("POD").toString());

			cell2 = row3.createCell( 4);
			try {
				cell2.setCellValue(new SimpleDateFormat("dd/MMM/yyyy").parse("01"+"/"+values.get("MMR_MONTH").toString().trim()+"/"+(Integer.parseInt(values.get("MMR_YEAR").toString())) ));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			cell2.setCellStyle(cellStyledf);

			cell2 = row3.createCell( 5);
			cell2.setCellValue(Integer.parseInt(values.get("MMR_YEAR").toString()));

			cell2 = row3.createCell( 6);
			cell2.setCellValue(values.get("mmr_sector")!=null ? values.get("mmr_sector").toString():"");
			
			cell2 = row3.createCell( 7);
			cell2.setCellValue(values.get("SLOT_CODE").toString());

			cell2 = row3.createCell( 8);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("ETY"))));

			cell2 = row3.createCell( 9);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("LDN"))));

			cell2 = row3.createCell( 10);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("TOTAL"))));

			cell2 = row3.createCell( 11);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("TOTAL_JV"))));

			cell2 = row3.createCell( 12);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("NON_JV"))));

			cell2 = row3.createCell( 13);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("JV_SHARE"))));

			cell2 = row3.createCell( 14);
			cell2.setCellValue(Double.parseDouble(String.valueOf(values.get("SSF_SHARE"))));

			cell2 = row3.createCell( 15);
			cell2.setCellValue(String.valueOf(values.get("VSL_VOYAGE")));

			cell2 = row3.createCell( 16);
			cell2.setCellValue(String.valueOf(values.get("SAILING_DATE")));

		}

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);

		for (int colIndex = 0; colIndex < 100; colIndex++) {
			sheet.autoSizeColumn(colIndex);
		}

		writeExcel(wb, filePath);
	}

	
	@Override
	public CompetitorPerformanceBean generateCompReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String filePath)
			throws CustomException {
		 
		try {

			String whereCond1 = whereCondition1(objCompetitorPerformanceBean);

			String MMR_codequery = CompetitorPerformanceQueryUtil.exportDataNew + whereCond1 +  " order by mmr_year::integer,mmr_month::integer,MMR_ID "; //" and (twenty::bigint <>0 or  FORTY::bigint <>0) "
					

			System.out.println("Query :"+MMR_codequery);
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(MMR_codequery);
			 
			createCompReport(rows2, filePath);
		} catch (Exception e) {
			//LOGGER.error("Error in uploadFileFormat2", e);
		}

		return null;
	}
	
	
	private void createCompReport(List<Map<String, Object>> rows3, String filePath) throws SQLException {

		XSSFWorkbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet("Sheet1");
		sheet.setZoom(4, 5);

		CellStyle cellStyledf = wb.createCellStyle();
	    CreationHelper createHelper = wb.getCreationHelper();
	    short dateFormat = createHelper.createDataFormat().getFormat("MMMM");
	    cellStyledf.setDataFormat(dateFormat);
	    
		Row header = sheet.createRow( 0);
		CellStyle style = wb.createCellStyle();
		Font font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial Black");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(CellStyle.ALIGN_CENTER);
		Cell cell = header.createCell( 0);
		cell.setCellStyle(style);
		cell.setCellValue("Competitor Perfomance Report");

		sheet.addMergedRegion(new CellRangeAddress(0,  0, 0,  14));

		sheet.setFitToPage(true);
		sheet.setMargin((short) 0, 0.20);
		sheet.setMargin((short) 1, 0.20);
		sheet.setMargin((short) 2, 0.20);
		sheet.setMargin((short) 3, 0.20);
		PrintSetup ps = sheet.getPrintSetup();

		try{
		Row row = sheet.createRow( 1);
		

		Cell cell1 = row.createCell( 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_ID");

		cell1 = row.createCell( 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("CUST_NAME");

		cell1 = row.createCell( 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("POL");

		cell1 = row.createCell( 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("POD");

		cell1 = row.createCell( 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_MONTH");

		cell1 = row.createCell( 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("MMR_YEAR");

		cell1 = row.createCell( 6);
		cell1.setCellStyle(style);
		cell1.setCellValue("SLOT_CODE");

		cell1 = row.createCell( 7);
		cell1.setCellStyle(style);
		cell1.setCellValue("ETY");

		cell1 = row.createCell( 8);
		cell1.setCellStyle(style);
		cell1.setCellValue("LDN");

		cell1 = row.createCell( 9);
		cell1.setCellStyle(style);
		cell1.setCellValue("TEUS");

		cell1 = row.createCell( 10);
		cell1.setCellStyle(style);
		cell1.setCellValue("TOTAL_CONATINERS");

		cell1 = row.createCell( 11);
		cell1.setCellStyle(style);
		cell1.setCellValue("WEIGHT");

		cell1 = row.createCell( 12);
		cell1.setCellStyle(style);
		cell1.setCellValue("TITLE");

		cell1 = row.createCell( 13);
		cell1.setCellStyle(style);
		cell1.setCellValue("PORT");
		
		cell1 = row.createCell( 14);
		cell1.setCellStyle(style);
		cell1.setCellValue("TWENTY");
		
		cell1 = row.createCell( 15);
		cell1.setCellStyle(style);
		cell1.setCellValue("FORTY");

		cell1 = row.createCell( 16);
		cell1.setCellStyle(style);
		cell1.setCellValue("VSL_VOYAGE");

		cell1 = row.createCell( 17);
		cell1.setCellStyle(style);
		cell1.setCellValue("SAILING_DATE");

		// values
		int rownum = 1;

		String oldid="";
		Row row3 = sheet.createRow( ++rownum);
		for (Map values : rows3) {

			row3 = sheet.createRow( ++rownum);

			Cell cell2 = row3.createCell( 0);
			cell2.setCellValue(values.get("MMR_ID").toString());

			cell2 = row3.createCell( 1);
			cell2.setCellValue(values.get("CUST_NAME").toString());

			cell2 = row3.createCell( 2);
			cell2.setCellValue(values.get("POL").toString());

			cell2 = row3.createCell( 3);
			cell2.setCellValue(values.get("POD").toString());

			cell2 = row3.createCell( 4);
			try {
				cell2.setCellValue(new SimpleDateFormat("MMMM").parse(values.get("MMR_MONTH").toString()));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			cell2.setCellStyle(cellStyledf);
			
			cell2 = row3.createCell( 5);
			cell2.setCellValue(Integer.parseInt(values.get("MMR_YEAR").toString()));

			cell2 = row3.createCell( 6);
			cell2.setCellValue(values.get("SLOT_CODE").toString());

			cell2 = row3.createCell( 7);
			cell2.setCellValue(Integer.parseInt((values.get("ETY").toString())));

			cell2 = row3.createCell( 8);
			cell2.setCellValue(Integer.parseInt(values.get("LDN").toString()));

			if(!oldid.equalsIgnoreCase(values.get("MMR_ID").toString())){

			cell2 = row3.createCell( 9);
			cell2.setCellValue(Integer.parseInt(values.get("teus").toString()));

			cell2 = row3.createCell( 10);
			cell2.setCellValue(Double.parseDouble(values.get("TOTAL_CONTAINERS").toString()));

			cell2 = row3.createCell( 11);
			cell2.setCellValue(Double.parseDouble(values.get("WEIGHT").toString()));
			}else{
				cell2 = row3.createCell( 9);
				cell2.setCellValue(0);

				cell2 = row3.createCell( 10);
				cell2.setCellValue(0);

				cell2 = row3.createCell( 11);
				cell2.setCellValue(0);
			}

			cell2 = row3.createCell( 12);
			cell2.setCellValue( String.valueOf(values.get("TITLE"))  );

			cell2 = row3.createCell( 13);
			cell2.setCellValue( String.valueOf(values.get("port") ));
			
			cell2 = row3.createCell( 14);
			cell2.setCellValue( Integer.parseInt(values.get("TWENTY").toString()) );

			cell2 = row3.createCell( 15);
			cell2.setCellValue( Integer.parseInt( values.get("FORTY").toString() )) ;

			cell2 = row3.createCell( 16);
			cell2.setCellValue(String.valueOf(values.get("VSL_VOYAGE")));

			cell2 = row3.createCell( 17);
			cell2.setCellValue(String.valueOf(values.get("SAILING_DATE")));

			oldid =values.get("MMR_ID").toString();
		}

		ps.setFitHeight((short) 1);
		ps.setFitWidth( (short)1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);

		for (int colIndex = 0; colIndex < 100; colIndex++) {
			sheet.autoSizeColumn(colIndex);
		}

		writeExcelReport(wb, filePath);
		
	}catch(Exception e)
	{
		e.printStackTrace();
	}
}
	
	private static void writeExcelReport(XSSFWorkbook myWorkBook, String filePath) {
		 String l_str_file_out = filePath + "/Competitor_Report.xlsx";
		 ////String l_str_file_out = "E:\\Excel export\\Documents" + "/Competitor_Report.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	
	private static  void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		 String l_str_file_out = filePath + "/CompetitorReport.xlsx";
		 ////  String l_str_file_out = "E:\\Excel export\\Documents\\" + "CompetitorReport.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

}
