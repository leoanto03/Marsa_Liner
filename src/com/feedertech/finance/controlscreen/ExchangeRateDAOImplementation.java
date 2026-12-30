package com.feedertech.finance.controlscreen;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ExchangeRateDAOImplementation implements ExchangeRateDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ExchangeRateDAOImplementation.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<ExchangeRateBean> getExchangeRateList(int limit, int offset) {
		List<ExchangeRateBean> lExchangeRateBean = new ArrayList<>();
		try {

			lExchangeRateBean = jdbcTemplate.query(ExchangeRateQueryUtil.GET_EXCHANGE_RATE_LIST, new BeanPropertyRowMapper<>(
					ExchangeRateBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
		}finally {
			try {
				ExchangeRateBean beanLog = new ExchangeRateBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return lExchangeRateBean;
	}

	@Override
	public ExchangeRateResultBean getCurrencyList() {
		ExchangeRateResultBean resultBean = new ExchangeRateResultBean();
		List<ExchangeRateBean> lCurrencyList = new ArrayList<>();
		try {
			lCurrencyList = jdbcTemplate.query(ExchangeRateQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(
					ExchangeRateBean.class));
			resultBean.setCurrencyList(lCurrencyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get Currency List", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public ExchangeRateResultBean getBookCurrencyList() {
		ExchangeRateResultBean resultBean = new ExchangeRateResultBean();
		List<ExchangeRateBean> lCurrencyList = new ArrayList<>();
		try {
			lCurrencyList = jdbcTemplate.query(ExchangeRateQueryUtil.GET_BOOK_CURRENCY_LIST, new Object[] { true },
					new BeanPropertyRowMapper<>(ExchangeRateBean.class));
			resultBean.setCurrencyList(lCurrencyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get Book Currency List", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public boolean saveExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId) {
		boolean isSuccess = false;
		String exRateCode = "";
		
		try {
			//exRateCode = generateExchangeRateNo();
			
			int iExgRateCount = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.CHECK_EXCHANGE_RATE, new Object[] { objExchangeRateBean.getExchangeRateDate(),
					objExchangeRateBean.getCurrencyCode() }, Integer.class);
			
			if(iExgRateCount == 0){
				exRateCode = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.GET_EXCHANGE_RATE_CODE, new Object[] { "ER","ER" },
						String.class);
				exRateCode = "ER" + exRateCode;
				objExchangeRateBean.setExchangeRateCode(exRateCode);
				
				System.out.println("check exchange rate increment+++++++++++++++" +exRateCode );
				int iExgSave = jdbcTemplate.update(ExchangeRateQueryUtil.SAVE_EXCHANGE_RATE, new Object[] { objExchangeRateBean.getExchangeRateDate(),
						objExchangeRateBean.getCurrencyCode(), "USD", objExchangeRateBean.getExchangeRateValue(), exRateCode, userId });
				if (iExgSave > 0) {
					isSuccess = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForInsert(objExchangeRateBean, objExchangeRateBean.getExchangeRateCode(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objExchangeRateBean, userLog, null);
				}
			}
			

		} catch (Exception e) {
			//LOGGER.error("Error in Insert", ae);
			e.printStackTrace();
		}
		return isSuccess;
	}

	private String generateExchangeRateNo() {
		String exRateCode = "";
		try {
			String erDefaultCode = "ER00001", erPrefixCode = "ER";
			exRateCode = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.GET_EXCHANGE_RATE_CODE, new Object[] { erDefaultCode, erPrefixCode },
					String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in generate Exchange Rate No", e);
		}

		return exRateCode;
	}

	@Override
	public ExchangeRateBean getExchangeRateEditList(String exchangeRateCode) {

		ExchangeRateBean objExchangeRateBean = new ExchangeRateBean();
		try {
			objExchangeRateBean = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.GET_EXCHANGE_RATE_LIST_ON_EDIT,
					new Object[] { exchangeRateCode }, new BeanPropertyRowMapper<>(ExchangeRateBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Exchange Rate List", e);
		}
		return objExchangeRateBean;
	}

	@Override
	public boolean updateExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId) {

		boolean isSuccess = false;
		try {
			ExchangeRateBean objExchangeRateBeanOld = getExchangeRateEditList(objExchangeRateBean.getExchangeRateCode());

			int iExgUpd = jdbcTemplate.update(
					ExchangeRateQueryUtil.UPDATE_EXCHANGE_RATE_DATA,
					new Object[] { objExchangeRateBean.getExchangeRateDate(), objExchangeRateBean.getCurrencyCode(),
							objExchangeRateBean.getExchangeRateValue(), userId, objExchangeRateBean.getExchangeRateCode() });

			if (iExgUpd > 0) {
				isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objExchangeRateBeanOld, objExchangeRateBean,objExchangeRateBean.getExchangeRateCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objExchangeRateBeanOld, objExchangeRateBean, userLog, null);
			}

		} catch (DataAccessException ae) {
			//LOGGER.error("Error in Update", ae);
		}
		return isSuccess;
	}

	@Override
	public boolean copyExchangeRate(ExchangeRateBean objExchangeRateBean, String userId) {
		boolean issucces = false;
		int value = 0;
		String exRateCode = "";
		try {
			List<ExchangeRateBean> lExchangeRateBean = jdbcTemplate.query(ExchangeRateQueryUtil.GET_EXCHANGE_RATE_WITH_SOURCE,
					new Object[] { objExchangeRateBean.getSourceDate() }, new BeanPropertyRowMapper<>(ExchangeRateBean.class));
			for (ExchangeRateBean objERBean : lExchangeRateBean) {
				exRateCode = generateExchangeRateNo();
				value = jdbcTemplate.update(ExchangeRateQueryUtil.SAVE_EXCHANGE_RATE,
						new Object[] { objExchangeRateBean.getCopyDate(), objERBean.getCurrencyCode(), "USD", objERBean.getExchangeRateValue(),
								exRateCode, userId });
				if (value > 0)
					issucces = true;

			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Copy Exchange Rate", ae);
		}

		return issucces;
	}

	@Override
	public boolean deleteExchangeRate(String eRCode) {

		boolean issucces = false;
		int value = 0;
		ExchangeRateBean objExchangeRateBean ;
		objExchangeRateBean = getExchangeRateEditList(eRCode);
		try {
			value = jdbcTemplate.update(ExchangeRateQueryUtil.sDeleteExchangeRate, eRCode);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objExchangeRateBean, eRCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objExchangeRateBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return issucces;
	}

	@Override
	public void uploadFile(MultipartFile file) {
		ArrayList<ExchangeRateBean> alExgRateBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		ExchangeRateBean objExchangeRateBean = null;
		String fileName = file.getOriginalFilename();
		SimpleDateFormat formater = new SimpleDateFormat("dd/M/yyyy");
		Iterator<Row> rowIterator = null;
		String datestring = "";
		int stopExec = 0;
		Workbook workbook = null;
		String exchangeDate = null;

		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);

				Row row = sheet.getRow(0);
				Date date = row.getCell((short) 2).getDateCellValue();
				exchangeDate = formater.format(date);

				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);

				Row row = sheet.getRow(0);
				Date date = row.getCell((short) 2).getDateCellValue();
				exchangeDate = formater.format(date);

				rowIterator = sheet.rowIterator();
			} else {
				System.out.println("Not a valid file format");
			}

			int rowCnt = 0;
			while (rowIterator.hasNext()) {

				Row row = rowIterator.next();
				rowCnt += 1;
				if (stopExec != 0) {
					break;
				}

				if (rowCnt >= 3) {
					Iterator<Cell> cellIterator = row.cellIterator();
					String sDateCheck = "";
					objExchangeRateBean = new ExchangeRateBean();
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();

						switch (cell.getCellType()) {

						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								objExchangeRateBean.setCurrencyCode(cell.getStringCellValue().trim());
							}

						case Cell.CELL_TYPE_NUMERIC:
							if (cell.getColumnIndex() == 2) {
								objExchangeRateBean.setExchangeRateValue(String.valueOf(cell.getNumericCellValue()));
							}
						}

						if (sDateCheck.startsWith("*")) {
							stopExec = rowCnt;
							break;
						}

					}// end of cell iterator
					if (exchangeDate != "") {
						alExgRateBean.add(objExchangeRateBean);
					}

				} else {
					// do nothing
				}

			}

			uploadExchangeRateData(alExgRateBean, exchangeDate, userId);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	/**
	 * upload exchange rate value with currencycode..
	 * 
	 * @param alExgRateBean
	 * @param exchangeDate
	 * @param userId
	 * @throws CustomException
	 */
	private void uploadExchangeRateData(ArrayList<ExchangeRateBean> alExgRateBean, String exchangeDate, String userId) throws CustomException {
		String exRateCode = "";
		String CodeExists = "";
		try {
			for (ExchangeRateBean objExchangeRateBean : alExgRateBean) {
				exRateCode = generateExchangeRateNo();
				if (objExchangeRateBean.getCurrencyCode() != null && objExchangeRateBean.getExchangeRateValue() != null) {
					int iCurrCount = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.CHECK_CURRENCY_CODE,
							new Object[] { objExchangeRateBean.getCurrencyCode() }, Integer.class);

					int iExgRate = jdbcTemplate.queryForObject(ExchangeRateQueryUtil.CHECK_EXCHANGE_RATE, new Object[] { exchangeDate,
							objExchangeRateBean.getCurrencyCode() }, Integer.class);

					if (iCurrCount > 0) {
						if (iExgRate == 0) {
							int iExgSave = jdbcTemplate.update(ExchangeRateQueryUtil.SAVE_EXCHANGE_RATE, new Object[] { exchangeDate,
									objExchangeRateBean.getCurrencyCode(), "USD", objExchangeRateBean.getExchangeRateValue(), exRateCode, userId });
						} else {
							CodeExists = "Exchange Rate Already Exists!";
						}
					} else {
						CodeExists = "Check Currency Code!";
					}
				}

			}

		} catch (DataAccessException ae) {
			//LOGGER.error("Error in Insert", ae);
			throw new CustomException(CodeExists);
		}
	}
	
	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(ExchangeRateQueryUtil.Excel);
		return rows;
	}
}