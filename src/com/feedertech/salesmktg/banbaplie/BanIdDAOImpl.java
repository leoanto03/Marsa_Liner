package com.feedertech.salesmktg.banbaplie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Repository
public class BanIdDAOImpl implements BanIdDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<BanIdbean> getList(String userId) {
		List<BanIdbean> bean = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			bean = jdbcTemplate.query(BanIdQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(BanIdbean.class));
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public BanIdResultBean insertintoTable(List<BanIdbean> uploadBeanList, BanIdbean bean, String userId, String fileNameNew) {
		BanIdResultBean beanNew = new BanIdResultBean();
		Integer banId;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			banId = jdbcTemplate.queryForInt(BanIdQueryUtil.INSERT_BAPLIE_HDR, bean.getVessel(), bean.getVoyage(), userDetails.getUserId(), fileNameNew);

			if (banId != null) {
				beanNew.setBanid(banId);
				for (BanIdbean beanname : uploadBeanList) {

					Object[] paramsDtl = new Object[] { banId, beanname.getBlnumber(), beanname.getContainerno(), beanname.getType(), beanname.getShippername(),
							beanname.getShipperaddress(), beanname.getConsigneename(), beanname.getConsigneeaddress(), beanname.getNotifiername(), beanname.getNotifieraddress(),
							beanname.getOrigin(), beanname.getPol(), beanname.getPod(), beanname.getDelivery(), beanname.getHscodes(), beanname.getCommodityfull() };

					jdbcTemplate.update(BanIdQueryUtil.INSERT_BAPLIE_DTL, paramsDtl);

				}

				beanNew.setValue(true);

			}

		} catch (Exception e) {
			e.getStackTrace();
			e.printStackTrace();
		}

		return beanNew;
	}

	@Override
	public boolean checkPrefixAvailable(BanIdbean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean setvalue = false;
		try {
			int countDisTrac = jdbcTemplate.queryForObject(BanIdQueryUtil.GET_COUNT_BAN_CON_NO, new Object[] { bean.getVessel() }, Integer.class);
			if (countDisTrac > 0) {
				setvalue = true;
			}
		} catch (Exception e) {
			e.getStackTrace();
			e.printStackTrace();
		}

		return setvalue;
	}

	@Override
	public BanIdResultBean insertintoTableNew(List<BanIdbean> uploadBeanList, BanIdbean bean, String userId, String fileNameNew) {
		BanIdResultBean beanNew = new BanIdResultBean();
		Integer banId;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			banId = jdbcTemplate.queryForInt(BanIdQueryUtil.INSERT_BANNED_CON_HDR, bean.getVessel(), bean.getVoyage(), bean.getPol(), userDetails.getUserId(), fileNameNew);

			if (banId != null) {
				beanNew.setBanid(banId);
				for (BanIdbean beanname : uploadBeanList) {

					Object[] paramsDtl = new Object[] { banId, beanname.getContainerno(),  };

					jdbcTemplate.update(BanIdQueryUtil.INSERT_BANNED_CON_DTL, paramsDtl);

				}

				beanNew.setValue(true);

			}

		} catch (Exception e) {
			e.getStackTrace();
			e.printStackTrace();
		}

		return beanNew;
	}

	@Override
	public List<BanIdbean> getVoyageList(String prefixId) {
		List<BanIdbean> voyageList = new ArrayList<>();
		voyageList = jdbcTemplate.query(BanIdQueryUtil.BAN_ID, new Object[] { prefixId }, new BeanPropertyRowMapper<>(BanIdbean.class));

		return voyageList;
	}

	@Override
	public List<BanIdbean> getBanid(BanIdbean bean) {

		List<BanIdbean> list = jdbcTemplate.query(BanIdQueryUtil.GET_BANID, new Object[] {bean.getId(), bean.getVessel(), bean.getVessel() }, new BeanPropertyRowMapper<>(BanIdbean.class));

		return list;
	}

	@Override
	public List<BanIdbean> getBanConNo(BanIdbean bean) {

		List<BanIdbean> list = jdbcTemplate.query(BanIdQueryUtil.GET_BAN_CON_NO, new Object[] {bean.getId(), bean.getVessel(), bean.getVessel() }, new BeanPropertyRowMapper<>(BanIdbean.class));

		return list;
	}
	
	@Override
	public LoadingSummaryResultBean getVoyagePortList(String voyageCode, boolean isAgent, String portList) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryBean polobjbean = null;
		LoadingSummaryBean podobjbean = null;
		List<Map<String, Object>> polrows = null;
		List<Map<String, Object>> podrows = null;
		List<LoadingSummaryBean> alPolList = new ArrayList<>();
		List<LoadingSummaryBean> alPodList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (!isAgent ){
				if( portList!=null  && !portList.isEmpty() && !portList.equalsIgnoreCase("''") ){
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "";
						if (userDetails.getUserId().equalsIgnoreCase("E685")) {
							query = "and (case when (select count(*) from voyage vt where (vt.sector_id in('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','AES','SGS','ADHOC-SPICT','CSC','CUL- ADHOC','EBS','FAS') or null_or_empty(vt.mktg_flag,'')='SIN-MKTG') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						} else {
							query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX','AES','ADHOC (SIN)','SGS','ADHOC-SPICT') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						}
						polrows = jdbcTemplate.queryForList(BanIdQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}else{
						String query = "and  ( from_port_id in (" + portList + ") ) ";
						polrows = jdbcTemplate.queryForList(BanIdQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}
				}else{
					if (userDetails.getUserId().equalsIgnoreCase("E668")) {
						String query = "and  ( from_port_id in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH') ) ";
						polrows = jdbcTemplate.queryForList(BanIdQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });		
					} else {
						polrows = jdbcTemplate.queryForList(BanIdQueryUtil.getPortByVoyageId(null), new Object[] { voyageCode });							
					}
				}
				podrows = jdbcTemplate.queryForList(BanIdQueryUtil.GET_POD, new Object[] { voyageCode });	
				
				
			}else if (isAgent && !portList.equalsIgnoreCase(null) ) {
				String query = "and  ( from_port_id in (" + portList + ") ) ";
				polrows = jdbcTemplate.queryForList(BanIdQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
				podrows = jdbcTemplate.queryForList(BanIdQueryUtil.GET_POD, new Object[] { voyageCode });
			}

			for (Map row : polrows) {
				polobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row.get("from_port_id"));
				String port = from_port_id;
				polobjbean.setId(port);
				polobjbean.setText(port);
				alPolList.add(polobjbean);
			}
			objResultBean.setListPolList(alPolList);

			for (Map row1 : podrows) {
				podobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row1.get("from_port_id"));
				String port = from_port_id;
				podobjbean.setId(port);
				podobjbean.setText(port);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPodList(alPodList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}

}
