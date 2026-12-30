package com.feedertech.master.porttariffmaster;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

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
public class PortTariffMasterDAOImpl implements PortTariffMasterDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public PortTariffMasterBean add(PortTariffMasterBean porttariffData) {
		PortTariffMasterBean bean = new PortTariffMasterBean();
		String ptmid = "";
		String filepath = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			
			ptmid = jdbcTemplate.queryForObject(PortTariffMasterQueryUtil.getptmidCodeAutoIncrement, String.class);
			bean.setPtmidcode(ptmid);
			
			// ADDED BY Mohamed FILE INSERTIONS FROM MSA SCREEN
			
			filepath = ConfigurationProps.quotationFilesPath+"/"+ptmid;
		// END
			List<PortTariffMasterResultBean> alDetailList = porttariffData.getPorttariffDataDet();
			
			jdbcTemplate.update(PortTariffMasterQueryUtil.addhdr,ptmid, porttariffData.getPort(), porttariffData.getFromdate(),porttariffData.getTodate(),createdBy);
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
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetilsto, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
						bean.setSuccess(true);
					}else {
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetils, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);
					}
				}
				else {
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetilsto, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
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
	public List<PortTariffMasterBean> getList(int limit, int offset) {
		ArrayList<PortTariffMasterBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffMasterQueryUtil.sGetagencyList);

			for (Map row : rows) {
				PortTariffMasterBean bean = new PortTariffMasterBean();
				bean.setPtmidcode((String) (row.get("ptmidcode")));
				bean.setPort((String) (row.get("port")));
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				controlList.add(bean);
			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3778", "", "LIST");

		} catch (Exception ae) {
			//LOGGER.error("Error in adding list", e);
			ae.printStackTrace();
		}

		return controlList;

	}

	@Override
	public PortTariffMasterBean getRateControlEditList(String ptmidcode) {

		PortTariffMasterBean objPortTariffMasterBean = new PortTariffMasterBean();
		List<PortTariffMasterResultBean> List = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffMasterQueryUtil.sGetEditList, new Object[] { ptmidcode });

			for (Map row : rows) {
				objPortTariffMasterBean.setFromdate((String) (row.get("fromdate")));
				objPortTariffMasterBean.setTodate((String) (row.get("todate")));
				objPortTariffMasterBean.setPort((String) (row.get("port")));
				objPortTariffMasterBean.setPtmidcode((String) (row.get("ptmidcode")));
			}
			List = jdbcTemplate.query(PortTariffMasterQueryUtil.EDIT_DET, new Object[] { ptmidcode}, new BeanPropertyRowMapper<>(PortTariffMasterResultBean.class)); 

			objPortTariffMasterBean.setPorttariffDataDet(List);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objPortTariffMasterBean;

	}

	@Override
	public PortTariffMasterBean update(PortTariffMasterBean porttariffData) {
		PortTariffMasterBean bean = new PortTariffMasterBean();
		String ptmid = porttariffData.getPtmidcode();
		String filepath = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String ModifiedBy = userDetails.getUserId();
			String createdBy = userDetails.getUserId();
			
			// ADDED BY Mohamed FILE INSERTIONS FROM MSA SCREEN

			filepath = ConfigurationProps.quotationFilesPath + "/" + ptmid;
			// END
			
			List<PortTariffMasterResultBean> alDetailList = porttariffData.getPorttariffDataDet();
			
			jdbcTemplate.update(PortTariffMasterQueryUtil.updatehdr,porttariffData.getFromdate(),porttariffData.getTodate(),ModifiedBy,ptmid);
			jdbcTemplate.update(PortTariffMasterQueryUtil.updatedl, ptmid);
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
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetilsto, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
						bean.setSuccess(true);
					}else {
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetils, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
					bean.setSuccess(true);
					}
				}
				else {
					jdbcTemplate.update(PortTariffMasterQueryUtil.adddetilsto, ptmid,alDetailList.get(i).getSiNo(), alDetailList.get(i).getFromdatefile(),alDetailList.get(i).getFiles(),filepath,createdBy);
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
	public boolean delete(String ptmidcode) {
		// TODO Auto-generated method stub
		int value = 0;
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(PortTariffMasterQueryUtil.updatedl, ptmidcode);
			jdbcTemplate.update(PortTariffMasterQueryUtil.deletedr, ptmidcode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public List<PortTariffBean> getTariffNew(String port) {
		
		List<PortTariffBean> PortTariffBean = new ArrayList<>();
		
		try {
			
			String query="select * from vw_active_port_tariff('" + port + "')";
		
			
			
			PortTariffBean =jdbcTemplate.query(query,new BeanPropertyRowMapper<>(PortTariffBean.class));
			
 			 
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		
		return PortTariffBean;
	
	}

}
