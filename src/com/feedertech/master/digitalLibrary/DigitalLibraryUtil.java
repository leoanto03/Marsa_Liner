package com.feedertech.master.digitalLibrary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

public class DigitalLibraryUtil {

	public static void saveMenu(JdbcTemplate jdbcTemplate, String code, String name, String menuName) {
		DigitalLibraryBean bean = new DigitalLibraryBean();
		try {

			int count = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_TEMP_MENU, Integer.class);
			if (count == 0) {
				saveDefaults(jdbcTemplate);
			}

			if (menuName.equalsIgnoreCase("Financial Year")) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DigitalLibraryQueryUtil.GET_FOLDER_IDS, new Object[] { "Accounts" });

				for (Map row : rows) {
					bean.setMenuId(Integer.parseInt(row.get("libId").toString()));
					bean.setMenuName(name);
					saveFolders(jdbcTemplate, bean, menuName);
				}

			} else if (menuName.equalsIgnoreCase("Branch")) {

				List<Map<String, Object>> brows = jdbcTemplate.queryForList(DigitalLibraryQueryUtil.GET_FOLDER_IDS,
						new Object[] { "Other Transactions" });

				for (Map row : brows) {
					bean.setMenuId(Integer.parseInt(row.get("libId").toString()));
					bean.setMenuName(name);
					saveFolders(jdbcTemplate, bean, menuName);
				}

			} else {
				int parentId = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_FOLDER_ID, new Object[] { menuName }, Integer.class);
				bean.setMenuId(parentId);
				bean.setMenuName(name);
				saveFolders(jdbcTemplate, bean, menuName);
			}

			// To Create Financial Years Folder for Accounts
			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(DigitalLibraryQueryUtil.GET_FOLDER_IDS,
			 * new Object[] { "Accounts" }); for (Map row : rows) {
			 * bean.setMenuId(Integer.parseInt(row.get("libId").toString()));
			 * 
			 * int iCnt =
			 * jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.CHECK_SUB_FOLDERS
			 * , new Object[] { bean.getMenuId() }, Integer.class);
			 * 
			 * if (iCnt == 0) { List<Map<String, Object>> finrow =
			 * jdbcTemplate.queryForList(DigitalLibraryQueryUtil.GET_FIN_YEARS);
			 * for (Map frow : finrow) {
			 * bean.setMenuName(frow.get("FINYEAR_SHORT_ID").toString());
			 * saveFolders(jdbcTemplate, bean, "Financial Year"); }
			 * 
			 * }
			 * 
			 * }
			 */

			// To Create Sub Folders for Other Transactions
			List<Map<String, Object>> brows = jdbcTemplate
					.queryForList(DigitalLibraryQueryUtil.GET_FOLDER_IDS, new Object[] { "Other Transactions" });

			for (Map row : brows) {
				int parent = Integer.parseInt(row.get("libId").toString());
				int iCnt = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.CHECK_SUB_FOLDERS, new Object[] { parent }, Integer.class);

				if (iCnt == 0) {
					createSubFolders(jdbcTemplate, parent, "Branch");
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void saveFolders(JdbcTemplate jdbcTemplate, DigitalLibraryBean bean, String menuName) {
		try {
			int folderId = 0;
			folderId = subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, bean.getMenuId(), bean.getMenuName(), "Y");

			createSubFolders(jdbcTemplate, folderId, menuName);
			if (menuName.equalsIgnoreCase("Company")) {
				String[] masterMenus = { "Accounts", "Other Transactions" };
				for (String menus : masterMenus) {
					int parentId = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_FOLDER_ID, new Object[] { menus }, Integer.class);
					subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, parentId, bean.getMenuName(), "Y");
				}

			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	public static void updateMenu(JdbcTemplate jdbcTemplate, String hospitalId, String companyName, String menuName) {
		try {

			int IdAvail = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.CHECK_FOLDER_AVAIL, new Object[] { companyName }, Integer.class);
			if (IdAvail == 0)
				saveMenu(jdbcTemplate, hospitalId, companyName, menuName);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void saveDefaults(JdbcTemplate jdbcTemplate) {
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
				int parenId = menuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_MENU, menu, "Y");

				if (menu.equalsIgnoreCase("HR")) {
					for (String submenu : hrMenuTemplate) {
						int childId = subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, parenId, submenu, "Y");

						if (submenu.equalsIgnoreCase("Employee Dtls")) {
							for (String submenu1 : hrMenuTemplate1) {
								subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu1, "Y");
							}
						} else if (submenu.equalsIgnoreCase("Payroll Dtls")) {
							for (String submenu2 : hrMenuTemplate2) {
								subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu2, "Y");
							}
						} else if (submenu.equalsIgnoreCase("HR Policies")) {
							for (String submenu3 : hrMenuTemplate3) {
								subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, childId, submenu3, "Y");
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

	public static void createSubFolders(JdbcTemplate jdbcTemplate, int folderId, String menuName) {
		List<String> compSubMenus = new ArrayList<String>();
		List<String> compTempSubMenus = new ArrayList<String>();
		List<String> compSecndSubMenus = new ArrayList<String>();
		int parenId = 0;
		try {
			if (menuName.equalsIgnoreCase("Company")) {
				compSubMenus.add("Documents");
				compSubMenus.add("Standards");
				compSubMenus.add("Guidlines");
				compSubMenus.add("Template");
				compTempSubMenus.add("HR");
				compTempSubMenus.add("Finance");
				compTempSubMenus.add("General");
				compTempSubMenus.add("Audit");

			} else if (menuName.equalsIgnoreCase("User")) {
				compSubMenus.add("Personal Details");
				compSubMenus.add("Details to Share");
				compSubMenus.add("Details Shared with Me");
				compSubMenus.add("Employment Details");
				compTempSubMenus.add("Certificate");
				compTempSubMenus.add("Documents Shared");
				compTempSubMenus.add("Agreements");
				compTempSubMenus.add("Work Related");

			} else if (menuName.equalsIgnoreCase("Financial Year")) {
				compSubMenus.add("Transactions");
				compSubMenus.add("Reports");
				compTempSubMenus.add("Credit Note");
				compTempSubMenus.add("Debit Note");
				compTempSubMenus.add("Invoice");
				compTempSubMenus.add("Purchase Invoice");
				compSecndSubMenus.add("Trial Balance");
				compSecndSubMenus.add("Profit and Loss");
				compSecndSubMenus.add("Balance Sheet");
				compSecndSubMenus.add("General Ledger");

			} else if (menuName.equalsIgnoreCase("Branch")) {
				compSubMenus.add("Purchase Quote");
				compSubMenus.add("Purchase Order");
				compSubMenus.add("Sales Order");
				compSubMenus.add("delivery Order");
				compSubMenus.add("Uploaded Files");
				compTempSubMenus.add("Quotes");
				compTempSubMenus.add("References");
				compTempSubMenus.add("Supporting");

			}

			for (String menu : compSubMenus) {
				parenId = subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, folderId, menu, "Y");

				if (menu.equalsIgnoreCase("Template") || menu.equalsIgnoreCase("Employment Details") || menu.equalsIgnoreCase("Transactions")
						|| menu.equalsIgnoreCase("Uploaded Files")) {
					for (String submenu : compTempSubMenus) {
						subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, parenId, submenu, "Y");
					}

				} else if (menu.equalsIgnoreCase("Reports")) {
					for (String ssubmenu : compSecndSubMenus) {
						subMenuInsert(jdbcTemplate, DigitalLibraryQueryUtil.ADD_SUB_MENU, parenId, ssubmenu, "Y");
					}
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static int menuInsert(JdbcTemplate jdbcTemplate, final String query, final String menu, final String isFolder) {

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

	public static int subMenuInsert(JdbcTemplate jdbcTemplate, final String query, final int menuId, final String menu, final String isFolder) {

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

	public static int fileInsert(JdbcTemplate jdbcTemplate, final String query, final String fileName, final String filePath, final int menuId,
			final String isFolder) {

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

	/* To Upload Transaction Based Files */

	public void saveFile(JdbcTemplate jdbcTemplate, String filePath, String userName, String fileName, String companyId, String folderName) {

		int parentId = 0;
		String str = "", companyName = "";
		try {
			companyName = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_TEMP_MENU, new Object[] { companyId }, String.class);

			parentId = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.FILE_PATH_TO_SAVE, new Object[] { "Accounts", companyName,
					financialYear(jdbcTemplate), "Transactions", folderName }, Integer.class);

			if (parentId > 0) {

				int menuId = fileInsert(jdbcTemplate, DigitalLibraryQueryUtil.UPLOAD_FILE, fileName, filePath, parentId, "N");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String financialYear(JdbcTemplate jdbcTemplate) {
		String financialYear = "";
		try {
			financialYear = jdbcTemplate.queryForObject(DigitalLibraryQueryUtil.GET_CURR_FIN_YEARS, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return financialYear;
	}

	/*
	 * private int checkFileAvailablity(String fileName, int parentId) { // TODO
	 * Auto-generated method stub boolean isSuccess = false; Connection conn =
	 * null; PreparedStatement ps = null; ResultSet rs = null; int file_id = 0;
	 * try { conn = getConnection(); ps =
	 * conn.prepareStatement(DigitalLibraryQueryUtil.CHECK_FILE_AVAILABLITY);
	 * ps.setString(1, fileName); ps.setInt(2, parentId); ps.execute(); rs =
	 * ps.getResultSet(); while (rs.next()) { file_id =
	 * rs.getInt("digital_library_id"); } } catch (Exception e) {
	 * e.printStackTrace(); } finally { close(conn, ps); } return file_id; }
	 */

}
