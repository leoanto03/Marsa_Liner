package com.feedertech.help;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class FeederHelpDAOImpl implements FeederHelpDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FeederHelpDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Value("${export.files.serverPath}")
	private String server;

	@Override
	public List<FeederHelpBean> getFAQList(String formCode, String userId) {
		List<FeederHelpBean> lList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lList = jdbcTemplate.query(FeederHelpQueryUtil.GET_FAQ_LIST, new BeanPropertyRowMapper<>(FeederHelpBean.class));
		} catch (DataAccessException ae) {
			//LOGGER.error("Error In Get FAQ List", ae);
		}
		return lList;
	}

	@Override
	public boolean updateFaq(FeederHelpBean objFeederHelpBean) {

		boolean isSuccess = false;
		try {

			int i = jdbcTemplate.update(FeederHelpQueryUtil.UPDATE_FAQ,
					new Object[] { objFeederHelpBean.getFaqQuestion(), objFeederHelpBean.getFaqAnswer(), objFeederHelpBean.getFaqSlNo() });
			if (i > 0)
				isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update", e);
		}
		return isSuccess;
	}

	@Override
	public boolean saveFaq(FeederHelpBean objFeederHelpBean) {

		boolean isSuccess = false;
		try {

			int i = jdbcTemplate.update(FeederHelpQueryUtil.SAVE_FAQ,
					new Object[] { objFeederHelpBean.getFaqQuestion(), objFeederHelpBean.getFaqAnswer() });
			if (i > 0)
				isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return isSuccess;
	}

	@Override
	public boolean deleteFaq(String faqSlNo) {

		boolean isSuccess = false;
		try {

			int i = jdbcTemplate.update(FeederHelpQueryUtil.DELETE_FAQ, new Object[] { faqSlNo });
			if (i > 0)
				isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return isSuccess;
	}

	@Override
	public List<FeederWikiBean> getWikiList(String formCode, String userId) {
		List<FeederWikiBean> lList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lList = jdbcTemplate.query(FeederHelpQueryUtil.GET_WIKI_LIST, new BeanPropertyRowMapper<>(FeederWikiBean.class));
		} catch (DataAccessException ae) {
			//LOGGER.error("Error In Get FAQ List", ae);
		}
		return lList;
	}

	@Override
	public boolean saveWiki(FeederWikiBean objFeederWikiBean) {

		boolean isSuccess = false;
		try {

			int i = jdbcTemplate.update(FeederHelpQueryUtil.SAVE_WIKI,
					new Object[] { objFeederWikiBean.getWikiTitle(), objFeederWikiBean.getWikiAnswer() });
			if (i > 0) {
				if (!objFeederWikiBean.getWikiReplyComments().isEmpty()) {
					isSuccess = sendReplyWiki(objFeederWikiBean);
				} else {
					isSuccess = true;
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return isSuccess;
	}

	@Override
	public boolean updateWiki(FeederWikiBean objFeederWikiBean) {
		boolean isSuccess = false;
		try {
			int i = jdbcTemplate.update(FeederHelpQueryUtil.UPDATE_WIKI,
					new Object[] { objFeederWikiBean.getWikiTitle(), objFeederWikiBean.getWikiAnswer(), objFeederWikiBean.getWikiSlNo() });
			if (i > 0) {
				jdbcTemplate.update(FeederHelpQueryUtil.DELETE_WIKI_REPLY_COMMENT, new Object[] { objFeederWikiBean.getWikiSlNo() });
				isSuccess = sendReplyWiki(objFeederWikiBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update", e);
		}
		return isSuccess;
	}

	@Override
	public boolean deleteWiki(String wikiSlNo) {
		boolean isSuccess = false;
		try {
			int i = jdbcTemplate.update(FeederHelpQueryUtil.DELETE_WIKI, new Object[] { wikiSlNo });
			if (i > 0)
				isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return isSuccess;
	}

	@Override
	public boolean sendReplyWiki(FeederWikiBean objFeederWikiBean) {
		boolean isSuccess = false;
		try {
			int reCount = jdbcTemplate.queryForObject(FeederHelpQueryUtil.GET_WIKI_REPLY_COMMENT_COUNT,
					new Object[] { objFeederWikiBean.getWikiSlNo() }, Integer.class);
			if (reCount > 0) {
				int reupd = jdbcTemplate.update(FeederHelpQueryUtil.UPDATE_REPLY_COMMENT_WIKI,
						new Object[] { objFeederWikiBean.getWikiReplyComments(), objFeederWikiBean.getWikiSlNo() });
				if (reupd > 0)
					isSuccess = true;
			} else {
				int reIns = jdbcTemplate.update(FeederHelpQueryUtil.INSERT_REPLY_COMMENT_WIKI, new Object[] { objFeederWikiBean.getWikiSlNo(),
						objFeederWikiBean.getWikiReplyComments() });
				if (reIns > 0) {
					isSuccess = true;
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in send Reply Comment", e);
		}
		return isSuccess;
	}

	@Override
	public List<FeederHelpBean> saveChangeLog(FeederHelpBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String changerefNo = generateBookingRefNo();
		List<FeederHelpBean> list = new ArrayList<>();
		try {
			String userId = userDetails.getUserId();

			String date1 = bean.getDate1();
			String module = bean.getModule();
			String reference = bean.getReference();
			String desc = bean.getDescription();
			String releaseDate = bean.getRelease();
			
			
			Date date2=new SimpleDateFormat("dd/MM/yyyy").parse(date1); 
			
			Date date3=new SimpleDateFormat("dd/MM/yyyy").parse(releaseDate); 

			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);


			jdbcTemplate.update(FeederHelpQueryUtil.Insert_Change_log, new Object[] { changerefNo, date2, date3, module, reference, desc, userId});
			bean.setRefNo(changerefNo);;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(bean);
		return list;
	}
	
	public String generateBookingRefNo() {

		String quotationNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FeederHelpQueryUtil.Change_log_no);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("refNo");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public void insertFiles(String truckId, String filename, String path) {
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(FeederHelpQueryUtil.insertFiles, new Object[] { truckId, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

	@Override
	public List<FeederHelpBean> getRefList(int limit, int offset) throws Exception {
		List<FeederHelpBean> RefBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			RefBean = jdbcTemplate.query(FeederHelpQueryUtil.List, new BeanPropertyRowMapper<>(FeederHelpBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return RefBean;
	}

	@Override
	public List<FeederHelpBean> searchChangeLog(FeederHelpBean transQuotBean) {
		List<FeederHelpBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String module = transQuotBean.getModule();
			String date1 = transQuotBean.getDate1();
			String release = transQuotBean.getRelease();
			String query = " select change_log_no as refNo, module, (select module_name from  module_master where module_code = change_log.module) as moduleName, to_char(date,'dd/MM/yyyy') as date1, to_char(release_date,'dd/MM/yyyy') as release, description, reference from change_log ";

			String whereCode = "";

			if (!"".equals(module) && module != null) {
				if (!"".equals(whereCode) && whereCode != null) {
					whereCode = whereCode + " and module = '" + module + "'";
				} else {
					whereCode = whereCode + " where module = '" + module + "'";
				}

			}

			if (!"".equals(date1) && date1 != null) {
				if (!"".equals(whereCode) && whereCode != null) {
					whereCode = whereCode + " and to_char(date,'dd/MM/yyyy') = '" + date1 + "'";
				} else {
					whereCode = whereCode + " where to_char(date,'dd/MM/yyyy') = '" + date1 + "'";
				}
			}

			if (!"".equals(release) && release != null) {
				if (!"".equals(whereCode) && whereCode != null) {
					whereCode = whereCode + " and to_char(release_date,'dd/MM/yyyy') = '" + release + "'";
				} else {
					whereCode = whereCode + " where to_char(release_date,'dd/MM/yyyy') = '" + release + "'";
				}
			}

			query = query + whereCode + " order by change_log_no desc";
			//System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(FeederHelpBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Override
	public void deleteChangeLog(String bookingrefNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(FeederHelpQueryUtil.deleteChangeLog, new Object[] { bookingrefNo });
		jdbcTemplate.update(FeederHelpQueryUtil.deleteChangeLogFiles, new Object[] { bookingrefNo });

	}

	@Override
	public List<FeederHelpBean> editChangeLog(String bookingRef) {
		List<FeederHelpBean> list = new ArrayList<>();
		List<FeederHelpBean> lBean = new ArrayList<>();
		FeederHelpBean lQuotationBean = new FeederHelpBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FeederHelpQueryUtil.editChangeLog, new Object[] { bookingRef });

			for (Map row : rows) {
				lQuotationBean.setRefNo(checkData(bookingRef));
				lQuotationBean.setModule(checkData((String) row.get("module")));
				lQuotationBean.setModuleName(checkData((String) row.get("moduleName")));
				lQuotationBean.setDate1(checkData((String) row.get("date1")));
				lQuotationBean.setRelease(checkData((String) row.get("release")));
				lQuotationBean.setReference(checkData((String) row.get("reference")));
				lQuotationBean.setDescription(checkData((String) row.get("description")));

			}

			lBean = jdbcTemplate.query(FeederHelpQueryUtil.editChangeLogFiles, new BeanPropertyRowMapper<>(FeederHelpBean.class), bookingRef);
			lQuotationBean.setlBean(lBean);
			lQuotationBean.setFilePath(server + "/" + bookingRef);

			list.add(lQuotationBean);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}

	@Override
	public List<FeederHelpBean> updateChangeLog(FeederHelpBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String bookrefNo = bean.getRefNo();
		List<FeederHelpBean> list = new ArrayList<>();
		try {
			//List<FeederHelpBean> old = editBookingRef(bookrefNo);
			String userId = userDetails.getUserId();

			String refNo = bean.getRefNo();
			String date1 = bean.getDate1();
			String module = bean.getModule();
			String reference = bean.getReference();
			String desc = bean.getDescription();
			String releaseDate = bean.getRelease();
			
			
			Date date2=new SimpleDateFormat("dd/MM/yyyy").parse(date1); 
			
			Date date3=new SimpleDateFormat("dd/MM/yyyy").parse(releaseDate); 
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(FeederHelpQueryUtil.updateChangeLog,
					new Object[] { date2, date3, module, reference, desc, userId, bookrefNo });

			bean.setRefNo(bookrefNo);

		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(bean);
		return list;
	}

	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		try {

			String quote = null;
			if (truckId.contains(",")) {
				String[] quotearray = truckId.split(",");
				quote = quotearray[0];
			} else {
				quote = truckId;
			}
			String fName = "";

			for (int i = 0; i < filepaths.size(); i++) {

				if (fName == "") {
					fName = "'" + filepaths.get(i) + "'";

				} else {
					fName = fName + "," + "'" + filepaths.get(i) + "'";
				}
			}

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String delete_query = "delete from change_log_files where change_log_no='" + quote + "' and file_name not in (" + fName + ")";
			int test = jdbcTemplate.update(delete_query);
			System.out.println(test);
			for (String listName : filename) {
				jdbcTemplate.update(FeederHelpQueryUtil.insertFiles, new Object[] { quote, listName, path });

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

}
