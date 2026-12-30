package com.feedertech.master.digitalLibrary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class DigitalLibraryDAOImpl implements DigitalLibraryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DigitalLibraryDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	public int menuInsert(final String query, final String menu, final String isFolder) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(query, new String[] { "digital_library_id" });
				ps.setString(1, menu);
				ps.setString(2, isFolder);
				return ps;
			}
		}, keyHolder);

		return keyHolder.getKey().intValue();
	}

	public int subMenuInsert(final String query, final int menuId, final String menu, final String isFolder) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(query, new String[] { "digital_library_id" });
				ps.setInt(1, menuId);
				ps.setString(2, menu);
				ps.setString(3, isFolder);
				return ps;
			}
		}, keyHolder);

		return keyHolder.getKey().intValue();
	}

	public int fileInsert(final String query, final String fileName, final String filePath, final int menuId, final String isFolder) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(query, new String[] { "digital_library_id" });
				ps.setString(1, fileName);
				ps.setString(2, filePath);
				ps.setInt(3, menuId);
				ps.setString(4, isFolder);
				return ps;
			}
		}, keyHolder);

		return keyHolder.getKey().intValue();
	}

	private void saveDefaults() {
		List<String> menuTemplate = new ArrayList<String>();
		List<String> hrMenuTemplate = new ArrayList<String>();
		List<String> hrMenuTemplate1 = new ArrayList<String>();
		List<String> hrMenuTemplate2 = new ArrayList<String>();
		List<String> hrMenuTemplate3 = new ArrayList<String>();
		try {
			menuTemplate.add("Company");
			menuTemplate.add("User");
			menuTemplate.add("HR");
			menuTemplate.add("Accounts");
			menuTemplate.add("Other Transactions");
			hrMenuTemplate.add("Employee Dtls");
			hrMenuTemplate.add("Payroll Dtls");
			hrMenuTemplate.add("HR Policies");
			hrMenuTemplate1.add("Pan Cards");
			hrMenuTemplate1.add("Offer Letters");
			hrMenuTemplate1.add("Contract Agreements");
			hrMenuTemplate2.add("EPF");
			hrMenuTemplate2.add("ESI");
			hrMenuTemplate3.add("Travel Policies");
			hrMenuTemplate3.add("Leave Policies");
			hrMenuTemplate3.add("Late Policies");
			hrMenuTemplate3.add("Gratuity");

			for (String menu : menuTemplate) {
				int parenId = menuInsert(DigitalLibraryQueryUtil.ADD_MENU, menu, "Y");

				if (menu.equalsIgnoreCase("HR")) {
					for (String submenu : hrMenuTemplate) {
						int childId = subMenuInsert(DigitalLibraryQueryUtil.ADD_SUB_MENU, parenId, submenu, "Y");

						if (submenu.equalsIgnoreCase("Employee Dtls")) {
							for (String submenu1 : hrMenuTemplate1) {
								subMenuInsert(DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu1, "Y");
							}
						} else if (submenu.equalsIgnoreCase("Payroll Dtls")) {
							for (String submenu2 : hrMenuTemplate2) {
								subMenuInsert(DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu2, "Y");
							}
						} else if (submenu.equalsIgnoreCase("HR Policies")) {
							for (String submenu3 : hrMenuTemplate3) {
								subMenuInsert(DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu3, "Y");
							}
						}
					}
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<DigitalLibraryBean> menuList() {
		List<DigitalLibraryBean> lDigitalLibraryBean = new ArrayList<DigitalLibraryBean>();
		int count = 0;
		try {
			count = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_TEMP_MENU, Integer.class);
			if (count == 0) {
				saveDefaults();
			}
			lDigitalLibraryBean = jdbcTemplate.query(DigitalLibraryQueryUtil.GET_MENU, new BeanPropertyRowMapper<DigitalLibraryBean>(
					DigitalLibraryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMenuList", e);
		}
		return lDigitalLibraryBean;
	}

	@Override
	public boolean saveMenu(DigitalLibraryBean bean) {
		boolean success = false;
		try {
			int menuId = menuInsert(DigitalLibraryQueryUtil.ADD_MENU, bean.getMenuName(), "Y");

			if (menuId > 0) {
				bean.setMenuId(menuId);
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return success;
	}

	@Override
	public List<DigitalLibraryBean> subMenuList(String menuId) {
		List<DigitalLibraryBean> lDigitalLibraryBean = new ArrayList<DigitalLibraryBean>();
		try {
			lDigitalLibraryBean = jdbcTemplate.query(DigitalLibraryQueryUtil.GET_SUB_MENU, new Object[] { Integer.valueOf(menuId) },
					new BeanPropertyRowMapper<DigitalLibraryBean>(DigitalLibraryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMenuList", e);
		}
		return lDigitalLibraryBean;

	}

	@Override
	public boolean saveSubFolder(DigitalLibraryBean bean) {
		boolean success = false;
		try {
			int submenuId = subMenuInsert(DigitalLibraryQueryUtil.ADD_SUB_MENU, bean.getMenuId(), bean.getMenuName(), "Y");

			if (submenuId > 0) {
				bean.setSubMenuId(submenuId);
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return success;
	}

	@Override
	public boolean update(DigitalLibraryBean bean) {
		boolean success = false;
		try {
			int submenuId = jdbcTemplate.update(DigitalLibraryQueryUtil.UPDATE_NAME, new Object[] { bean.getMenuName(), bean.getMenuId() });
			if (submenuId > 0) {
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update", e);
		}
		return success;
	}

	@Override
	public boolean deleteFolder(int folderId) {
		boolean isDeleted = false;
		try {
			int del = jdbcTemplate.update(DigitalLibraryQueryUtil.DELETE_FOLDER, new Object[] { folderId });
			if (del > 0) {
				isDeleted = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteDesignation", e);
		}
		return isDeleted;
	}

	public int getFolderId(String folderName) {
		int parentId = 0;
		try {
			parentId = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_FOLDER_ID, new Object[] { folderName }, Integer.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteDesignation", e);
		}
		return parentId;
	}

	public Integer checkFolderId(String folderName) {
		Integer parentId = 0;
		try {
			parentId = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.CHECK_FOLDER_AVAIL, new Object[] { folderName }, Integer.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteDesignation", e);
		}
		return parentId;
	}

	@Override
	public boolean uploadFile(DigitalLibraryBean objDigitalLibraryBean) {
		boolean success = false;
		try {
			int menuId = fileInsert(DigitalLibraryQueryUtil.UPLOAD_FILE, objDigitalLibraryBean.getFileName(), objDigitalLibraryBean.getFilePath(),
					objDigitalLibraryBean.getMenuId(), "N");

			if (menuId > 0) {
				objDigitalLibraryBean.setMenuId(menuId);
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return success;
	}

	@Override
	public List<DigitalLibraryBean> getFilesAvail(String menuId) {
		List<DigitalLibraryBean> lDigitalLibraryBean = new ArrayList<DigitalLibraryBean>();
		try {
			lDigitalLibraryBean = jdbcTemplate.query(DigitalLibraryQueryUtil.FILES_AVAIL, new Object[] { Integer.valueOf(menuId) },
					new BeanPropertyRowMapper<DigitalLibraryBean>(DigitalLibraryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMenuList", e);
		}
		return lDigitalLibraryBean;

	}

	@Override
	public boolean pasteFile(int menuId, String filePath) {
		boolean success = false;
		try {

			String[] pathArray = filePath.split("/");
			String fileName = pathArray[pathArray.length - 1];

			int pasteId = fileInsert(DigitalLibraryQueryUtil.UPLOAD_FILE, fileName, filePath, menuId, "N");

			if (pasteId > 0) {
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save", e);
		}
		return success;
	}
}
