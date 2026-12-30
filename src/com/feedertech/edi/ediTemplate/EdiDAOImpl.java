package com.feedertech.edi.ediTemplate;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class EdiDAOImpl implements EdiDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(EdiDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	public String generateInvoiceEDI(String invoiceNumber, String InvoiceDate, String voyage, String exvoyage, String totalAmount, String currency) {
		StringBuffer sbedi = new StringBuffer();
		try {
			String pattern = "YYMMDD";
			String patternTime = "HHMM";
			SimpleDateFormat format = new SimpleDateFormat(pattern);

			// UNB
			sbedi.append("UNB");
			sbedi.append("+");
			sbedi.append("UNOA");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("+");
			sbedi.append("DPA");
			sbedi.append("+");
			sbedi.append("WHL");
			sbedi.append("+");
			String date = format.format(new Date());
			sbedi.append(date);
			sbedi.append("+");
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			sbedi.append(time);
			sbedi.append("+");
			sbedi.append("105612");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("WHD");
			sbedi.append("'");
			sbedi.append("\n");
			// UNH

			sbedi.append("UNH");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("+");
			sbedi.append("INVOIC");
			sbedi.append(":");
			sbedi.append("D");
			sbedi.append(":");
			sbedi.append("02A");
			sbedi.append(":");
			sbedi.append("UN");
			sbedi.append("'");
			sbedi.append("\n");

			// BGM

			sbedi.append("BGM");
			sbedi.append("+");
			sbedi.append("380");
			sbedi.append("+");
			sbedi.append(invoiceNumber);
			sbedi.append("+");
			sbedi.append("9");
			sbedi.append("'");
			sbedi.append("\n");

			// DTM

			String DTMData = "CCYYMMDD";
			format = new SimpleDateFormat(DTMData);

			sbedi.append("DTM");
			sbedi.append("+");
			sbedi.append("3");
			sbedi.append(":");
			sbedi.append(InvoiceDate);
			sbedi.append(":");
			sbedi.append("102");
			sbedi.append("'");
			sbedi.append("\n");

			// NAD

			sbedi.append("NAD");
			sbedi.append("+");
			sbedi.append("PE");
			sbedi.append("+");
			sbedi.append("SIMA TECH");
			sbedi.append("'");
			sbedi.append("\n");

			// LIN

			sbedi.append("LIN");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("'");
			sbedi.append("\n");

			// IMD
			sbedi.append("IMD");
			sbedi.append("+");
			sbedi.append("F");
			sbedi.append("'");
			sbedi.append("\n");

			// QTY
			sbedi.append("QTY");
			sbedi.append("+");
			sbedi.append("47");
			sbedi.append("+");
			sbedi.append("47");
			sbedi.append("'");
			sbedi.append("\n");

			// RFF
			sbedi.append("RFF");
			sbedi.append("+");
			sbedi.append("VN");
			sbedi.append(":");
			sbedi.append("IN VOY" + voyage);
			sbedi.append(",OUT VOY" + exvoyage);
			sbedi.append("'");
			sbedi.append("\n");

			// PRI

			sbedi.append("PRI");
			sbedi.append("+");
			sbedi.append("INV");
			sbedi.append(":");
			sbedi.append(totalAmount);
			sbedi.append("'");
			sbedi.append("\n");
			// CUX

			sbedi.append("CUX");
			sbedi.append("+");
			sbedi.append("2");
			sbedi.append(":");
			sbedi.append(currency);
			sbedi.append(":");
			sbedi.append("4");
			sbedi.append("'");
			sbedi.append("\n");

			// UNS

			sbedi.append("UNS");
			sbedi.append("+");
			sbedi.append("S");
			sbedi.append("'");
			sbedi.append("\n");

		} catch (Exception e) {

		}
		return sbedi.toString();
	}

	@Override
	public EdiBean getData(String InvoiceNumber) {
		EdiBean bean = new EdiBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EdiQueryUtil.GET_INVOICE_HDR, new Object[] { InvoiceNumber });
			for (Map row : rows) {

				bean.setInvoiceNo(String.valueOf(row.get("Invoice_no")));
				bean.setInvoiceDate(String.valueOf(row.get("InvoiceDate")));
				bean.setCustomerName(String.valueOf(row.get("customerName")));
				bean.setPayerName(String.valueOf(row.get("payerName")));
				bean.setCurrency(String.valueOf(row.get("currency")));
				bean.setExchangeRate(Double.parseDouble((String.valueOf(row.get("Exchange_rate")))));
				bean.setTotalamount(Double.parseDouble((String.valueOf(row.get("Total")))));
				bean.setTotalLocalamount(Double.parseDouble((String.valueOf(row.get("AmtTotal")))));
				List<EdiBean> dtlData = new ArrayList<>();
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(EdiQueryUtil.GET_SURCHARGES_DTL, new Object[] { InvoiceNumber });
				for (Map dtrow : dtrows) {
					EdiBean dtbean = new EdiBean();
					dtbean.setSurName(String.valueOf(dtrow.get("Sur_name")));
					dtbean.setSurDesc(String.valueOf(dtrow.get("Sur_desc")));
					dtbean.setQty(Double.parseDouble((String.valueOf(dtrow.get("qty")))));
					dtbean.setRate(Double.parseDouble((String.valueOf(dtrow.get("Rate")))));
					dtlData.add(dtbean);
				}
				bean.setInvDetailData(dtlData);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;

	}

	private String convertNullString(String value) {
		try {
			if (!value.equals("null") && value != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;
		}
		return value;
	}

	@Override
	public EdiBean getEdiData(String InvoiceNumber) {
		EdiBean bean = new EdiBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EdiQueryUtil.GET_INVOICE_HDR, new Object[] { InvoiceNumber });
			for (Map row : rows) {

				bean.setInvoiceNo(convertNullString(String.valueOf(row.get("Invoice_no"))));
				bean.setInvoiceDate(convertNullString(String.valueOf(row.get("InvoiceDate"))));
				bean.setCustomerName(convertNullString(String.valueOf(row.get("customerName"))));
				bean.setPayerName(convertNullString(String.valueOf(row.get("payerName"))));
				bean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				bean.setExchangeRate(Double.parseDouble((String.valueOf(row.get("Exchange_rate")))));
				bean.setTotalamount(Double.parseDouble((String.valueOf(row.get("Total")))));
				bean.setTotalLocalamount(Double.parseDouble((String.valueOf(row.get("AmtTotal")))));
				List<EdiBean> dtlData = new ArrayList<>();
				String INVOICE_CONTAINER = "select INVOICE_NO,to_char(INVOICE_DT,'YYYYMMDD') InvoiceDate, AGENT, CUSTOMER,mlo_short_name as CUSTOMER_short_name, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
						+ " ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,pl.port_iso_code pol_iso,pd.port_iso_code pod_iso,to_char(SAILING_DT,'yyyy.mm.dd'),"
						+ " container_type from INV_CONTNER_EDI_dtl "
						+ "left join mlo_master on mlo_code=customer left join port_master pl on POL=pl.port_code left join port_master pd on POD=pd.port_code where invoice_no =?";
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(INVOICE_CONTAINER, new Object[] { InvoiceNumber });
				for (Map dtrow : dtrows) {

					EdiBean dtbean = new EdiBean();
					bean.setPolIso(convertNullString(String.valueOf(dtrow.get("pol_iso"))));
					bean.setPodIso(convertNullString(String.valueOf(dtrow.get("pod_iso"))));
					dtbean.setQty(Double.parseDouble((String.valueOf(dtrow.get("QTY")))));
					dtbean.setRate(Double.parseDouble((String.valueOf(dtrow.get("UNIT_PRICE")))));
					List<EdiBean> contData = new ArrayList<>();
					String CONTAINER_DETAILS = "select VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE), TYPE,"
							+ " CON_TYPE,WEIGHT from SLOT_CONT_EDI_DTLS " + " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and con_type=?";
					List<Map<String, Object>> controws = jdbcTemplate.queryForList(
							CONTAINER_DETAILS,
							new Object[] { dtrow.get("VOYAGE"), dtrow.get("CUSTOMER"), dtrow.get("pol"), dtrow.get("pod"),
									dtrow.get("container_type") });
					for (Map controw : controws) {
						EdiBean contbean = new EdiBean();
						contbean.setContainerId(convertNullString(String.valueOf(controw.get("CONTAINER_NO"))));
						contbean.setWeight(convertNullString(String.valueOf(controw.get("WEIGHT"))));
						contbean.setPolIso(convertNullString(String.valueOf(controw.get("POL_ISO"))));
						contbean.setPodIso(convertNullString(String.valueOf(controw.get("POD_ISO"))));
						contbean.setSlotsize(convertNullString(String.valueOf(controw.get("SLOT_SIZE"))));

						contbean.setSlotsize(convertNullString(String.valueOf(controw.get("SLOT_SIZE"))));
						contbean.setIsocode("");
						String iso_code = "select iso_size_type from ft_ctr_dtl where container_no=? and voyage_id=? and pol_code=? and pod_code=?  and mlo=?";

						List<Map<String, Object>> ftcrdtrows = jdbcTemplate.queryForList(
								iso_code,
								new Object[] { dtrow.get("CONTAINER_NO"), dtrow.get("VOYAGE"), dtrow.get("POL_ISO"), dtrow.get("POD_ISO"),
										dtrow.get("CUSTOMER_short_name") });
						for (Map ftcrdtrow : ftcrdtrows) {
							contbean.setIsocode(convertNullString(String.valueOf(ftcrdtrow.get("iso_size_type"))));
						}
						contData.add(contbean);

					}
					System.out.println(contData.size());
					dtbean.setContainerDetails(contData);

					dtlData.add(dtbean);
				}
				bean.setInvDetailData(dtlData);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;

	}

	@Override
	public List<EdiBean> getTemplateColumn() {

		List<EdiBean> columns = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			columns = jdbcTemplate.query(EdiQueryUtil.GET_COLUMNS, new ResultSetExtractor<List<EdiBean>>() {
				@Override
				public List<EdiBean> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<EdiBean> lEDITemplate = new ArrayList<>();
					ResultSetMetaData rsmd = rs.getMetaData();
					int columnCount = rsmd.getColumnCount();
					for (int i = 1; i <= columnCount; i++) {
						EdiBean column = new EdiBean();
						column.setColumnId(String.valueOf(i));
						column.setColumnName(rsmd.getColumnName(i));
						lEDITemplate.add(column);
					}
					return lEDITemplate;
				}
			});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return columns;
	}

	@Override
	public boolean addEdiTemplateDetails(EdiBean objEDIBean) {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean result = false;
		int templateId = 0;
		try {
			templateId = jdbcTemplate.queryForObject(EdiQueryUtil.GET_TEMPLATE_ID, Integer.class);

			jdbcTemplate.update(EdiQueryUtil.INSERT_TEMPLATE, new Object[] { templateId, objEDIBean.getTemplateName() });

			addSection(objEDIBean, templateId);
			addCustomerDetails(objEDIBean, templateId);
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<EdiBean> getEdiTemplateData() {
		ArrayList<EdiBean> list = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EdiQueryUtil.GET_EDITEMPLATE);
			for (Map row : rows) {
				EdiBean clist = new EdiBean();
				clist.setId(Integer.parseInt(String.valueOf(row.get("id"))));
				clist.setTemplateName((String) row.get("edi_template_name"));
				list.add(clist);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public void addCustomerDetails(EdiBean objEDIBean, int templateId) {
		int size = objEDIBean.getCustomerData().size();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		for (int i = 0; i < size; i++) {

			final HashMap hashList = (HashMap) objEDIBean.getCustomerData().get(i);
			ArrayList<Object> rows = (ArrayList<Object>) hashList.get("rows");
			String openErpCustId = (String) hashList.get("text");
			String openErpCustName = getStringValue(hashList.get("id"));

			int detailId = jdbcTemplate.update(EdiQueryUtil.INSERT_CUSTOMER_DATA, new Object[] { openErpCustId, openErpCustName, templateId });
		}
	}

	public void addSection(final EdiBean objEdiBean, final int templateId) {
		try {
			int size = objEdiBean.getDetailData().size();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < size; i++) {

				final HashMap hashList = (HashMap) objEdiBean.getDetailData().get(i);
				ArrayList<Object> rows = (ArrayList<Object>) hashList.get("rows");
				int sectionId = 0;
				sectionId = jdbcTemplate.queryForObject(EdiQueryUtil.GET_SECTION_ID, Integer.class);

				jdbcTemplate.update(EdiQueryUtil.INSERT_SECTION, new Object[] { sectionId, templateId, (String) hashList.get("sectionname") });

				addDetails(objEdiBean, templateId, sectionId, (String) hashList.get("sectionname"), rows);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void addDetails(EdiBean objEdiBean, int templateId, int sectionId, String sectionName, ArrayList<Object> rows) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int size = rows.size();
			for (int i = 0; i < size; i++) {
				HashMap hashList = new HashMap();
				hashList = (HashMap) rows.get(i);
				int sectionDetailId = jdbcTemplate.queryForObject(EdiQueryUtil.GET_SECTION_DETAILS_ID, Integer.class);
				String description = getStringValue(hashList.get("description"));
				String source = getStringValue(hashList.get("source"));
				String textval = getStringValue(hashList.get("textval"));
				String mandatory = checkbooleanValue(hashList.get("mandatory"));
				int length = getIntegerValue(hashList.get("length"));
				String alignment_left = checkbooleanValue(hashList.get("alignment_left"));
				String padding_space = getStringValue(hashList.get("padding_space"));
				String delimiter = getStringValue(hashList.get("delimiter"));
				String end_delimiter = getStringValue(hashList.get("end_delimiter"));
				String prefix = getStringValue(hashList.get("prefix"));
				String suffix = getStringValue(hashList.get("suffix"));
				String input = checkbooleanValue(hashList.get("input"));
				String functions = getStringValue(hashList.get("functions"));
				String columnName = getStringValue(hashList.get("fields"));
				String isDate = checkbooleanValue(hashList.get("isDate"));
				String dateformat = getStringValue(hashList.get("dateformat"));

				int detailId = jdbcTemplate.update(EdiQueryUtil.INSERT_DETAILS, new Object[] { sectionDetailId, templateId, sectionId, sectionName,
						description, source, columnName, textval, functions, mandatory, input, alignment_left, length, prefix, suffix, padding_space,
						delimiter, end_delimiter, isDate, dateformat });
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int getIntegerValue(Object value) {
		int retuString = 0;
		try {
			if (value != null && value != "") {
				retuString = (Integer) value;
			} else {
				retuString = 0;
			}
		} catch (Exception e) {
			retuString = 0;
		}
		return retuString;

	}

	public boolean getBooleanValue(Object value) {
		boolean retuString = false;
		if (String.valueOf(value).equals("1")) {
			retuString = true;
		} else {
			retuString = false;
		}
		return retuString;
	}

	public String checkbooleanValue(Object value) {
		String retuString = "0";
		if (value != null && value != "" && String.valueOf(value).equals("true")) {
			retuString = "1";
		} else {
			retuString = "0";
		}
		return retuString;
	}

	public String getStringValue(Object value) {
		String retuString = "";
		try {
			if (value != null && value != "") {
				retuString = (String) value;
			} else {
				retuString = "";
			}
		} catch (Exception e) {
			try {
				retuString = String.valueOf(value);
			} catch (Exception ex) {
				try {
					retuString = String.valueOf(value);
				} catch (Exception exd) {
					retuString = String.valueOf(value);
				}
			}
		}
		return retuString;

	}

	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}

	@Override
	public boolean delete(String id) {
		boolean result = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(EdiQueryUtil.DELETE_CUSTOMER_DATA, new Object[] { id });

			jdbcTemplate.update(EdiQueryUtil.DELETE_DETAILS, new Object[] { id });

			jdbcTemplate.update(EdiQueryUtil.DELETE_SECTION, new Object[] { id });

			jdbcTemplate.update(EdiQueryUtil.DELETE_EDITEMPLATE, new Object[] { id });
			result = true;

		} catch (Exception e) {
			e.printStackTrace();

		}

		return result;
	}

	@Override
	public List<EdiBean> getEditEdiTemplateData(int id) {
		ArrayList<EdiBean> list = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int i = 0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_EDITEMPLATE, new Object[] { id });
			for (Map row : rows) {
				EdiBean clist = new EdiBean();
				clist.setId(Integer.parseInt(String.valueOf(row.get("id"))));
				clist.setTemplateName((String) row.get("edi_template_name"));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_SECTION, new Object[] { id });
				List tbList = new ArrayList();
				for (Map row1 : rows1) {
					int j = 0;
					int sectionId = Integer.parseInt(String.valueOf(row1.get("id")));
					String sectionName = (String) row1.get("section_name");
					HashMap tablemap = new HashMap();
					tablemap.put("name", "table " + i);
					tablemap.put("sectionname", sectionName);
					List rowList = new ArrayList();
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_DETAILS,
							new Object[] { id, sectionId, sectionName });
					for (Map row2 : rows2) {
						HashMap rowmap = new HashMap();
						rowmap.put("alignment_left", getBooleanValue(row2.get("alignment_left")));
						rowmap.put("delimiter", row2.get("delimiter"));
						rowmap.put("description", row2.get("description"));
						rowmap.put("end_delimiter", row2.get("end_delimiter"));
						rowmap.put("fields", row2.get("database_fields"));
						rowmap.put("functions", row2.get("function_name"));
						rowmap.put("input", getBooleanValue(row2.get("input_value")));
						rowmap.put("length", row2.get("data_length"));
						rowmap.put("mandatory", getBooleanValue(row2.get("mandatory")));
						rowmap.put("name", "row " + j);
						rowmap.put("padding_space", row2.get("padding_space"));
						rowmap.put("prefix", row2.get("prefix"));
						rowmap.put("source", row2.get("sourcedata"));
						rowmap.put("suffix", row2.get("suffix"));
						rowmap.put("textval", row2.get("static_content"));
						rowmap.put("isDate", getBooleanValue(row2.get("is_date")));
						rowmap.put("dateformat", row2.get("date_format"));

						rowList.add(rowmap);
						j++;

					}
					tablemap.put("rows", rowList);
					tbList.add(tablemap);
					i++;
				}
				clist.setDetailData(tbList);
				List customerdata = getCustomerData(id);
				clist.setCustomerData(customerdata);
				list.add(clist);
				System.out.println("-------");
				System.out.println(list.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public List getCustomerData(int templateid) {
		List customerData = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_CUSTOMER_DATA, new Object[] { templateid });
		for (Map row1 : rows1) {
			customerData.add(row1.get("customer_name"));

		}

		return customerData;
	}

	@Override
	public boolean updateEdiTemplateDetails(EdiBean objEDIBean) {
		boolean result = false;
		try {
			delete(String.valueOf(objEDIBean.getId()));
			addEdiTemplateDetails(objEDIBean);
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<EdiBean> generateEdiTemplate(int id) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<EdiBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(EdiQueryUtil.GET_EDI_TEMPLATE, new Object[] { id });
		for (Map row : rows) {
			EdiBean clist = new EdiBean();

			clist.setTemplateName((String) row.get("edi_template_name"));
			clist.setEdiInputSource((String) row.get("sourcedata"));
			if ("Database View".equals(row.get("sourcedata")))
				clist.setEdiInputTex((String) row.get("database_fields"));
			else if ("Function".equals(row.get("sourcedata")))
				clist.setEdiInputTex((String) row.get("function_name"));
			else if ("Static Content".equals(row.get("sourcedata")))
				clist.setEdiInputTex((String) row.get("static_content"));

			clist.setEdiInputDes((String) row.get("description") + "(" + clist.getEdiInputTex() + ")");

			list.add(clist);
			System.out.println(list);
		}
		return list;
	}

	@Override
	public String generateEDI(HashMap map) {
		String ediformat = "";
		StringBuffer sbHeader = new StringBuffer();
		StringBuffer sbFooter = new StringBuffer();
		StringBuffer sbdetails = new StringBuffer();
		StringBuffer sbFilename = new StringBuffer();
		System.out.println(map.containsValue("'"));
		boolean isHeader = false;
		boolean isFooter = false;

		String func = (String) map.get("func");
		String inputdata = (String) map.get("invoice");
		String customer = (String) map.get("customer");
		String sinputData[] = new String[] {};

		if (inputdata != null && !inputdata.isEmpty()) {
			if (inputdata.contains(","))
				sinputData = inputdata.split(",");

			else
				sinputData = new String[] { inputdata };
		}
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// READ HEADER DATA
		List<Map<String, Object>> edisection = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_SECTION1,
				new Object[] { (String) map.get("edi"), customer });
		for (Map row : edisection) {
			int seq1 = 1;
			int sectionId = Integer.parseInt(String.valueOf(row.get("id")));
			String sectionName = (String) row.get("section_name");
			if (sectionName.equals("Header")) {
				StringBuffer sb = sectionName.equals("Header") ? sbHeader : sbFooter;
				List<Map<String, Object>> details = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_DETAILS1, new Object[] { (String) map.get("edi"),
						customer, sectionId, sectionName });
				for (Map detailsrow : details) {

					if (sectionName.equals("Header")) {

						isHeader = true;
						if ("Database View".equals(detailsrow.get("sourcedata"))) {

							sb.append(row.get(detailsrow.get("database_fields")));
						} else if ("Static Content".equals(detailsrow.get("sourcedata"))) {
							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("static_content")) : (String) detailsrow.get("static_content");
							String padding = checkData(String.valueOf(detailsrow.get("padding_space")));

							padding = padding.replaceAll("\"", " ");
							sb.append(checlingString(input, Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), padding));

						} else if ("Function".equals(detailsrow.get("sourcedata"))) {

							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("function_name")) : (String) detailsrow.get("function_name");

							sb.append(generateDate(input, sinputData.length, seq1, String.valueOf(detailsrow.get("is_date")),
									(String) detailsrow.get("date_format"), Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), (String) detailsrow.get("padding_space"), func, inputdata,
									sbdetails, isHeader, isFooter));

						}
						String delimiter = checkData(String.valueOf(detailsrow.get("delimiter")));
						String end_delimiter = checkData(String.valueOf(detailsrow.get("end_delimiter")));
						delimiter = delimiter.replace("\\n", "\n");
						end_delimiter = end_delimiter.replace("\\n", "\n");

						sb.append(delimiter);

						sb.append(end_delimiter);

					}
				}

				sb.append("\n");
			}
			seq1++;
		}

		// READ SINGLE AND DETAIL ROW
		for (int j = 0; j < sinputData.length; j++) {
			int segement = 1;
			System.out.println(sinputData.length + ",,.." + j);
			List<Map<String, Object>> edisections = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_SECTION1, new Object[] { (String) map.get("edi"),
					customer });
			for (Map row : edisections) {
				int sectionId = Integer.parseInt(String.valueOf(row.get("id")));
				String sectionName = (String) row.get("section_name");
				if (sectionName.equals("Single Row") || sectionName.equals("Detail Row")) {
					String Query = "";

					int seq2 = 1;
					HashMap tariff = new HashMap();
					if (sectionName.equals("Single Row")) {
						seq2 = 1;

						Query = "select sh.status status, INVOICE_NO invoiceNO," + "TO_CHAR(invoice_dt,'DD-MM-YYYY') InvoiceDt,"
								+ " company_name companyname, ADDRESS1 || ADDRESS2 Address, FAX_NO, " + " OFFICE_TELEPHONE, sh.CURRENCY, "
								+ " sh.EXCHANGE_RATE, TOTAL TotalUSD,  AMTTOTAL TotalLocal, "
								+ " agent,customer from vbusiness_associate,SINGLEINVOICE_HDR SH " + " where agent = company_code and INVOICE_NO ='"
								+ sinputData[j] + "'";

					} else if (sectionName.equals("Detail Row")) {
						seq2 = 1;
						Query = " select sh.status status, SH.INVOICE_NO invoiceNO, "
								+ " TO_CHAR(invoice_dt,'DD-MM-YYYY') InvoiceDt, "
								+ " company_name companyname, ADDRESS1 || ADDRESS2 Address,  FAX_NO,SH.CURRENCY "
								+ " OFFICE_TELEPHONE, sh.CURRENCY, "
								+ " sh.EXCHANGE_RATE, TOTAL TotalUSD , AMTTOTAL TotalLocal, "
								+ " agent,customer,subtitle subtitle, "
								+ " substr(sur_desc,4,length(sur_desc)-7)  AccountHeadname , "
								+ " local localAmount , usd  AmountUSD,  POL, POD  from vbusiness_associate,SINGLEINVOICE_HDR SH,invoice_qty_description SA"
								+ " where agent = company_code  and SA.INVOICE_NO=SH.INVOICE_NO and  INVOICE_NO ='" + sinputData[j] + "'";

					}

					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(Query);
					for (Map view : rows4) {

						List<Map<String, Object>> details = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_DETAILS1,
								new Object[] { (String) map.get("edi"), customer, sectionId, sectionName });
						for (Map detailsrow : details) {

							if (sectionName.equals("Single Row") || sectionName.equals("Detail Row")) {
								if ("Database View".equals(detailsrow.get("sourcedata"))) {
									String value = "";
									if (String.valueOf(detailsrow.get("is_date")).equals("1")) {
										Timestamp st = (Timestamp) view.get(((String) detailsrow.get("database_fields")).trim());
										value = timestamp(st, (String) detailsrow.get("date_format"));
									} else {
										value = getStringValue(view.get(detailsrow.get("database_fields")));
									}

									sbdetails.append(value);

								} else if ("Static Content".equals(detailsrow.get("sourcedata"))) {
									String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
											.get("static_content")) : (String) detailsrow.get("static_content");
									String padding = checkData(String.valueOf(detailsrow.get("padding_space")));

									padding = padding.replaceAll("\"", " ");
									sbdetails.append(checlingString(input, Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
											(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
											String.valueOf(detailsrow.get("alignment_left")), padding));

								} else if ("Function".equals(detailsrow.get("sourcedata"))) {

									String input = (Boolean) detailsrow.get("input_value") ? (String) map.get(detailsrow.get("function_name"))
											: (String) detailsrow.get("function_name");

									sbdetails.append(generateDate(input, sinputData.length, seq2, String.valueOf(detailsrow.get("is_date")),
											(String) detailsrow.get("date_format"), Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
											(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
											String.valueOf(detailsrow.get("alignment_left")), (String) detailsrow.get("padding_space"), func,
											inputdata, sbdetails, isHeader, isFooter));

								}
								String delimiter = checkData(String.valueOf(detailsrow.get("delimiter")));
								String end_delimiter = checkData(String.valueOf(detailsrow.get("end_delimiter")));
								delimiter = delimiter.replace("\\n", "\n");
								end_delimiter = end_delimiter.replace("\\n", "\n");

								sbdetails.append(delimiter);

								sbdetails.append(end_delimiter);
							}

						}
						sbdetails.append("\n");
						seq2++;
					}

				}

			}

		}
		// READ FOOTER
		List<Map<String, Object>> edisection3 = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_SECTION1, new Object[] { (String) map.get("edi"),
				customer });
		for (Map row : edisection3) {
			int seq1 = 1;
			int sectionId = Integer.parseInt(String.valueOf(row.get("id")));
			String sectionName = (String) row.get("section_name");
			if (sectionName.equals("Footer")) {
				StringBuffer sb = sectionName.equals("Header") ? sbHeader : sbFooter;
				List<Map<String, Object>> details = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_DETAILS1, new Object[] { (String) map.get("edi"),
						customer, sectionId, sectionName });
				for (Map detailsrow : details) {
					if (sectionName.equals("Footer")) {
						isFooter = true;
						if ("Database View".equals(detailsrow.get("sourcedata"))) {

							sb.append(row.get(detailsrow.get("database_fields")));
						} else if ("Static Content".equals(detailsrow.get("sourcedata"))) {
							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("static_content")) : (String) detailsrow.get("static_content");
							String padding = checkData(String.valueOf(detailsrow.get("padding_space")));

							padding = padding.replaceAll("\"", " ");
							sb.append(checlingString(input, Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), padding));

						} else if ("Function".equals(detailsrow.get("sourcedata"))) {

							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("function_name")) : (String) detailsrow.get("function_name");

							sb.append(generateDate(input, sinputData.length, seq1, String.valueOf(detailsrow.get("is_date")),
									(String) detailsrow.get("date_format"), Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), (String) detailsrow.get("padding_space"), func, inputdata,
									sbdetails, isHeader, isFooter));

						}
						String delimiter = checkData(String.valueOf(detailsrow.get("delimiter")));
						String end_delimiter = checkData(String.valueOf(detailsrow.get("end_delimiter")));
						delimiter = delimiter.replace("\\n", "\n");
						end_delimiter = end_delimiter.replace("\\n", "\n");

						sb.append(delimiter);

						sb.append(end_delimiter);

					}
				}

				sb.append("\n");
			}
			seq1++;
		}

		// READ FILEFORMAT
		List<Map<String, Object>> FileFormat = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_SECTION1,
				new Object[] { (String) map.get("edi"), customer });
		for (Map row : FileFormat) {
			int seq1 = 1;
			int sectionId = Integer.parseInt(String.valueOf(row.get("id")));
			String sectionName = (String) row.get("section_name");
			if (sectionName.equals("FileFormat")) {

				List<Map<String, Object>> details = jdbcTemplate.queryForList(EdiQueryUtil.EDIT_DETAILS1, new Object[] { (String) map.get("edi"),
						customer, sectionId, sectionName });
				for (Map detailsrow : details) {
					if (sectionName.equals("Header")) {
						if ("Database View".equals(detailsrow.get("sourcedata"))) {

							sbFilename.append(row.get(detailsrow.get("database_fields")));
						} else if ("Static Content".equals(detailsrow.get("sourcedata"))) {
							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("static_content")) : (String) detailsrow.get("static_content");
							String padding = checkData(String.valueOf(detailsrow.get("padding_space")));

							padding = padding.replaceAll("\"", " ");
							sbFilename.append(checlingString(input, Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), padding));

						} else if ("Function".equals(detailsrow.get("sourcedata"))) {

							String input = String.valueOf(detailsrow.get("input_value")).equals("1") ? (String) map.get(detailsrow
									.get("function_name")) : (String) detailsrow.get("function_name");

							sbFilename.append(generateDate(input, sinputData.length, seq1, String.valueOf(detailsrow.get("is_date")),
									(String) detailsrow.get("date_format"), Integer.parseInt(String.valueOf(detailsrow.get("data_length"))),
									(String) detailsrow.get("prefix"), (String) detailsrow.get("suffix"),
									String.valueOf(detailsrow.get("alignment_left")), (String) detailsrow.get("padding_space"), func, inputdata,
									sbdetails, isHeader, isFooter));

						}
						String delimiter = checkData(String.valueOf(detailsrow.get("delimiter")));
						String end_delimiter = checkData(String.valueOf(detailsrow.get("end_delimiter")));
						delimiter = delimiter.replace("\\n", "\n");
						end_delimiter = end_delimiter.replace("\\n", "\n");

						sbFilename.append(delimiter);

						sbFilename.append(end_delimiter);

					}
				}

				sbFilename.append("\n");
			}
			seq1++;
		}

		sbHeader.append(sbdetails);
		sbHeader.append(sbFooter);
		ediformat = sbHeader.toString();

		return ediformat;
	}

	// String Padding with suffix and prefix
	public String checlingString(String value, int length, String prefix, String suffix, String left, String padding_space) {
		String checkvalue = "";
		if (value != null) {
			if (value.length() < length) {
				int len = length - value.length();
				value = addSpace(value, left, len, padding_space);
				checkvalue = checkData(prefix) + value + checkData(suffix);
			} else {
				checkvalue = checkData(prefix) + value + checkData(suffix);
			}
		}

		return checkvalue;

	}

	public String generateDate(String function, int TotalInput, int sequnce, String isdate, String format, int length, String prefix, String suffix,
			String left, String padding_space, String columndata, String inputdata, StringBuffer sbdetails, boolean isHeader, boolean isFooter) {
		String datevalue = "";
		if (function.equals("CurrentDate") && isdate.equals("1")) {
			DateFormat dateFormat = new SimpleDateFormat(format);
			Calendar cal = Calendar.getInstance();
			Date date = new Date();
			datevalue = dateFormat.format(cal.getTime());// dateFormat.format(date);
			System.out.println("datevalue" + datevalue);
		} else if (function.equals("TotalInput")) {
			datevalue = checlingString(String.valueOf(TotalInput), length, prefix, suffix, left, padding_space);
		} else if (function.equals("Sequence")) {
			datevalue = checlingString(String.valueOf(sequnce), length, prefix, suffix, left, padding_space);
		} else if (function.equals("Segements")) {
			String arr[] = sbdetails.toString().split("\n");
			datevalue = checlingString(String.valueOf(arr.length), length, prefix, suffix, left, padding_space);
		} else if (function.equals("totalnumberline")) {
			String arr[] = sbdetails.toString().split("\n");
			datevalue = checlingString(String.valueOf(arr.length), length, prefix, suffix, left, padding_space);
		} else if (function.equals("noofheader")) {
			if (isHeader) {
				datevalue = checlingString(String.valueOf(length), length, prefix, suffix, left, padding_space);
			}

		} else if (function.equals("nooffooter")) {
			if (isFooter) {
				datevalue = checlingString(String.valueOf(length), length, prefix, suffix, left, padding_space);
			}
		}

		return datevalue;
	}

	// ADDING SPACE IN OBJECT
	public String addSpace(String value, String left, int len, String padding_space) {
		for (int i = 0; i < len; i++) {
			if (!left.equals("0")) {
				value = value + getStringValue(padding_space);
			} else {
				value = getStringValue(padding_space) + value;
			}
		}
		return value;
	}

	public static String timestamp(Timestamp timestamp, String format) {
		SimpleDateFormat monthDayYearformatter = new SimpleDateFormat(format);
		if (timestamp == null) {
			return "";
		} else {
			return monthDayYearformatter.format(timestamp);
		}
	}

	@Override
	public String getUploadFile(MultipartFile file, String filepath) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPortISO(String portCode) {
		// TODO Auto-generated method stub
		String portISO = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			
			 portISO = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_PORT_ISO,new Object[]{portCode}, String.class);

			
		}catch(Exception e){
			e.getStackTrace();
			e.printStackTrace();
		}
		return portISO;
	}
	
	
	@Override
	public String getVesselCodeByName(String vesselname) {
		// TODO Auto-generated method stub
		String vesselId = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			
			vesselId = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_Vessel_ID,new Object[]{vesselname}, String.class);

			
		}catch(Exception e){
			e.getStackTrace();
			e.printStackTrace();
		}
		return vesselId;
	}


	@Override
	@Transactional
	public boolean insertintoTable(String fileName, EdiBean objEDIBean, List<HashMap<String, String>> list) {
		// TODO Auto-generated method stub
		boolean value = false;
		Integer hdrId;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			hdrId = jdbcTemplate.queryForInt(EdiQueryUtil.INSERT_BAPLIE_HDR, objEDIBean.getVessel(), objEDIBean.getVoyage(), objEDIBean.getPol(), userDetails.getUserId(), fileName);
			Map parameters = new HashMap();
			if (hdrId != null) {
				for (HashMap<String, String> bean : list) {

					Object[] paramsDtl = new Object[] { hdrId, bean.get("slot").toString(), bean.get("container").toString() , bean.get("type"), 
							bean.get("size"), bean.get("pol"), bean.get("pod"), bean.get("port"), Double.parseDouble(bean.get("weight")) };
					
					jdbcTemplate.update(EdiQueryUtil.INSERT_BAPLIE_DTL, paramsDtl);
				}
			}
			value = true;
		}catch(Exception e){
			e.getStackTrace();
			e.printStackTrace();
		}
		return value;
	}

}
