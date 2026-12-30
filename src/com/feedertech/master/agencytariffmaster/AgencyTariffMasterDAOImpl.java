package com.feedertech.master.agencytariffmaster;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

@Repository
public class AgencyTariffMasterDAOImpl implements AgencyTariffMasterDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public AgencyTariffMasterBean add(AgencyTariffMasterBean agencytariffData) {
		AgencyTariffMasterBean bean = new AgencyTariffMasterBean();
		String atmid = "";
		String filepath = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			
			atmid = jdbcTemplate.queryForObject(AgencyTariffMasterQueryUtil.getatmidCodeAutoIncrement, String.class);
			bean.setAtmidcode(atmid);
			
			// ADDED BY Mohamed FILE INSERTIONS FROM MSA SCREEN
			
			filepath = ConfigurationProps.quotationFilesPath+"/"+atmid;
			
		
		// END
		
		
			
			
			
			List<AgencyTariffMasterResultBean> alDetailList = agencytariffData.getAgencytariffDataDet();
			
			if (agencytariffData.getFromdate() == null || agencytariffData.getFromdate().isEmpty()) {
				jdbcTemplate.update(AgencyTariffMasterQueryUtil.addhdr,atmid, agencytariffData.getAgentId(),agencytariffData.getPort(),null,null,createdBy);
			}
			else {
				jdbcTemplate.update(AgencyTariffMasterQueryUtil.addhdr,atmid, agencytariffData.getAgentId(),agencytariffData.getPort(), agencytariffData.getFromdate(),agencytariffData.getTodate(),createdBy);
			}
			
			
			for (int i=0;i<alDetailList.size();i++) {
				
				String path = filepath+"/"+ alDetailList.get(i).getFiles();

				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);

				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(alDetailList.get(i).getFiles().getBytes());
				fos.close();
				
				if (alDetailList.size()>1) {
					if (alDetailList.size()-1==i) {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetilsto, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
						bean.setSuccess(true);
					}else {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetils, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);
					}
				}
				else {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetilsto, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);	
				}	
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public List<AgencyTariffMasterBean> getList(int limit, int offset) {
		ArrayList<AgencyTariffMasterBean> controlList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgencyTariffMasterQueryUtil.sGetagencyList);

			for (Map row : rows) {
				AgencyTariffMasterBean bean = new AgencyTariffMasterBean();
				bean.setAtmidcode((String) (row.get("atmidcode")));
				bean.setAgentId((String) (row.get("agentId")));
				bean.setPort((String) (row.get("port")));
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				controlList.add(bean);
			}
			auditLogDao.auditLogForInsertList(new Object(), "F3779", "", "LIST");
		} catch (Exception ae) {
			//LOGGER.error("Error in adding list", e);
			ae.printStackTrace();
		}

		return controlList;

	}

	@Override
	public AgencyTariffMasterBean getRateControlEditList(String atmidcode) {

		AgencyTariffMasterBean objAgencyTariffMasterBean = new AgencyTariffMasterBean();
		List<AgencyTariffMasterResultBean> List = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgencyTariffMasterQueryUtil.sGetEditList, new Object[] { atmidcode });

			for (Map row : rows) {
				objAgencyTariffMasterBean.setFromdate((String) (row.get("fromdate")));
				objAgencyTariffMasterBean.setTodate((String) (row.get("todate")));
				objAgencyTariffMasterBean.setAgentId((String) (row.get("agentId")));
				objAgencyTariffMasterBean.setPort((String) (row.get("port")));
				objAgencyTariffMasterBean.setAtmidcode((String) (row.get("atmidcode")));
			}
			List = jdbcTemplate.query(AgencyTariffMasterQueryUtil.EDIT_DET, new Object[] { atmidcode}, new BeanPropertyRowMapper<>(AgencyTariffMasterResultBean.class)); 

			objAgencyTariffMasterBean.setAgencytariffDataDet(List);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objAgencyTariffMasterBean;

	}

	@Override
	public AgencyTariffMasterBean update(AgencyTariffMasterBean agencytariffData) {
		AgencyTariffMasterBean bean = new AgencyTariffMasterBean();
		String atmid = agencytariffData.getAtmidcode();
		String filepath = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String ModifiedBy = userDetails.getUserId();
			String createdBy = userDetails.getUserId();
			// ADDED BY Mohamed FILE INSERTIONS FROM MSA SCREEN

			filepath = ConfigurationProps.quotationFilesPath + "/" + atmid;
			// END
			
			List<AgencyTariffMasterResultBean> alDetailList = agencytariffData.getAgencytariffDataDet();
			
			if (agencytariffData.getFromdate() == null || agencytariffData.getFromdate().isEmpty()) {
			jdbcTemplate.update(AgencyTariffMasterQueryUtil.updatehdr,null,null,ModifiedBy,atmid);
			}
			else {
				jdbcTemplate.update(AgencyTariffMasterQueryUtil.updatehdr,agencytariffData.getFromdate(),agencytariffData.getTodate(),ModifiedBy,atmid);
			}
			
			jdbcTemplate.update(AgencyTariffMasterQueryUtil.updatedl, atmid);
			for (int i=0;i<alDetailList.size();i++) {
				
				String path = filepath+"/"+ alDetailList.get(i).getFiles();

				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);

				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(alDetailList.get(i).getFiles().getBytes());
				fos.close();
				
				if (alDetailList.size()>1) {
					if (alDetailList.size()-1==i) {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetilsto, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
						bean.setSuccess(true);
					}else {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetils, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);
					}
				}
				else {
					jdbcTemplate.update(AgencyTariffMasterQueryUtil.adddetilsto, atmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);
				}	
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public boolean delete(String atmidcode) {
		// TODO Auto-generated method stub
		int value = 0;
		boolean isdeleted = false;
		try {
			
			// Logic to delete files
			String filePath = jdbcTemplate.queryForObject(AgencyTariffMasterQueryUtil.GET_FILE_PATH, new Object[] { atmidcode }, String.class);
				
			if(filePath != null && !filePath.isEmpty()) {
				File file = new File(filePath);
				FileUtils.deleteDirectory(file);
			}
			
			jdbcTemplate.update(AgencyTariffMasterQueryUtil.updatedl, atmidcode);
			jdbcTemplate.update(AgencyTariffMasterQueryUtil.deletedr, atmidcode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public List<AgencyTariffMasterBean> getTariffNew(String port, String fromdate, String todate) {
		
		List<AgencyTariffMasterBean> AgencyTariffBean = new ArrayList<>();
		
		try {
			String query1 = " set datestyle to DMY";
			jdbcTemplate.execute(query1);
			
			//String query=" select Agency_charge_type as agencychargetype,MARSALINER as marsa,NON_GFS as nongfs,type as type from get_agency_tariff_master(" + port + ",'"+fromdate+"','"+todate+"')";
			String query=" select Agency_charge_type as agencychargetype,MARSALINER as marsa,NON_GFS as nongfs,type as type,portcode as port from get_agency_tariff_master_new('" + port + "','"+fromdate+"','"+todate+"')";
			
			AgencyTariffBean =jdbcTemplate.query(query,new BeanPropertyRowMapper<>(AgencyTariffMasterBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		
		return AgencyTariffBean;
	
	}

	/*
	 * @Override public List<AgencyTariffMasterBean> getportlist(String
	 * portlist) { List<AgencyTariffMasterBean> polList = new ArrayList<>(); try
	 * { // vesselList = //
	 * jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_SERVICE_ON_VESSEL,new
	 * // Object[]{sectorCode},new //
	 * BeanPropertyRowMapper<>(ScheduleSimulatorBean.class)); polList =
	 * jdbcTemplate.query(
	 * "SELECT unnest(string_to_array(port, ',')) as port FROM vendor_port_mapping WHERE vendor_code =  "
	 * + "'"+ portlist + "'" +" ", new Object[] {}, new
	 * BeanPropertyRowMapper<>(AgencyTariffMasterBean.class));
	 * 
	 * } catch (Exception e) { // LOGGER.error("Error in ", e);
	 * e.printStackTrace(); // resultBean.setMessage("failure"); } return
	 * polList; }
	 */

}
