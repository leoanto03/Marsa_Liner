package com.feedertech.operations.loading.transhipmentLoadingSummary;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TransshipmentLoadingSummaryDaoImpl implements TransshipmentLoadingSummaryDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransshipmentLoadingSummaryDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public TransshipmentLoadingSummaryResultBean getVessel() {
		TransshipmentLoadingSummaryResultBean resultBean = new TransshipmentLoadingSummaryResultBean();
		List<TransshipmentLoadingSummaryBean> vesselList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(TransshipmentLoadingSummaryQueryUtil.GET_VESSEL,
					new BeanPropertyRowMapper<>(TransshipmentLoadingSummaryBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in getvessel", e);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getvoyage(String vessel) {
		TransshipmentLoadingSummaryResultBean resultBean = new TransshipmentLoadingSummaryResultBean();
		List<TransshipmentLoadingSummaryBean> voyageList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(TransshipmentLoadingSummaryQueryUtil.GET_VOYAGE,
					new BeanPropertyRowMapper<>(TransshipmentLoadingSummaryBean.class), new Object[] { vessel });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in getvessel", e);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getPort() {
		TransshipmentLoadingSummaryResultBean resultBean = new TransshipmentLoadingSummaryResultBean();
		List<TransshipmentLoadingSummaryBean> portList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			portList = jdbcTemplate.query(TransshipmentLoadingSummaryQueryUtil.GET_Port, new BeanPropertyRowMapper<>(
					TransshipmentLoadingSummaryBean.class));
			resultBean.setPortList(portList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in getvessel", e);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getCustomer() {
		TransshipmentLoadingSummaryResultBean resultBean = new TransshipmentLoadingSummaryResultBean();
		List<TransshipmentLoadingSummaryBean> customerList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerList = jdbcTemplate.query(TransshipmentLoadingSummaryQueryUtil.GET_Customer,
					new BeanPropertyRowMapper<>(TransshipmentLoadingSummaryBean.class));
			resultBean.setCustomerList(customerList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in getCustomer", e);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public String getDpwEdiTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path) {
		TransshipmentLoadingSummaryResultBean resultBean = new TransshipmentLoadingSummaryResultBean();

		int BolCount = 0;
		int contCount = 0;
		String BOLTextString = "";
		String number = "";
		ArrayList<String> BolList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			StringBuffer FinalText = new StringBuffer("");

			int value = jdbcTemplate.update(TransshipmentLoadingSummaryQueryUtil.insertSeqNo);

			String Voyresulttxt = getVoy(objTranshipmentLoadingSummaryDTO);

			FinalText.append(Voyresulttxt);

			System.out.println("Voy Tetxt" + FinalText.toString());
			int FpodnumColumns = 4;

			System.out.println("FpodnumColumns=" + FpodnumColumns);
			BolList = getFpod(objTranshipmentLoadingSummaryDTO);
			System.out.println("BolCount =" + BolCount);
			if (BolList.size() > 0) {

				for (int BLList = 0; BLList < BolList.size(); BLList++) {

					String Bolvalue = BolList.get(BLList).toString();

					BOLTextString = getBOL(objTranshipmentLoadingSummaryDTO, Bolvalue);

					if (BOLTextString != null && BOLTextString.length() > 0) {
						BolCount++;

						FinalText.append(BOLTextString);
						FinalText.append("\n");
						String CONresultset = getCON(objTranshipmentLoadingSummaryDTO, Bolvalue);
						if (CONresultset != null && CONresultset.length() > 0) {

							FinalText.append(CONresultset);

						}
					}

				}
			}
			contCount = getCONCount(objTranshipmentLoadingSummaryDTO);
			// FinalText.append(
			String Text1 = FinalText.toString().trim();

			Text1 = Text1.replace('=', '"');
			StringBuffer Finalstr = new StringBuffer();
			Finalstr.append(Text1);
			Finalstr.append("\n");
			Finalstr.append("\"END\",\"" + contCount + "\",\"" + BolCount + "\",\"Marsa Ocean Manifest Version no:1\"");
			System.out.println("TextValue" + Text1);
			FinalText.toString().toString();
			System.out.println("textvalue=" + Finalstr.toString().trim());
			number = createtextfile(Finalstr.toString(), path);
			System.out.println(number);

		} catch (Exception e) {
			//LOGGER.error("Error in getCustomer", e);
			resultBean.setMessage("failure");
		}

		return number;
	}

	public String getVoy(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO) throws SQLException {
		String voyQuery = null;
		String voyString = null;
		String DpwSeq = null;
		Connection connection = null;
		ResultSet voyresultset = null;
		Statement st = null;

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();

			DpwSeq = jdbcTemplate.queryForObject(TransshipmentLoadingSummaryQueryUtil.SeqQry, String.class);

			voyQuery = "Select 'VOY'as voy,LINECODE as lineCode,VOYAGENTCODE as voyAgentCode,VESSEL_ID as vesselId, "
					+ "VOYAGE_NO AS voyageNo,port, SAILING_DT as sailingDt,rotation_no, "
					+ "MESSAGE_TYPE as messageType, NO_OF_INSTALMENT as noofinstallment,'"
					+ DpwSeq 
					+ "' AS dpw_seq_no, "
					+ "'' as dp2 FROM TS_DPW_EDI_MANIFEST_VIEW_NEW";
			voyQuery = voyQuery + " WHERE voyage_no ='" + objTranshipmentLoadingSummaryDTO.getVoyage() + "' AND NO_OF_INSTALMENT = "
					+ objTranshipmentLoadingSummaryDTO.getNoofinstallment();

			if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
				voyQuery = voyQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') limit 1 ";
			}

			st = connection.createStatement();
			voyresultset = st.executeQuery(voyQuery);
			ResultSetMetaData resultSetMetaData = voyresultset.getMetaData();
			int voynumColumns = resultSetMetaData.getColumnCount();
			StringBuffer VoySb = new StringBuffer();
			if (voyresultset != null) {

				if (voyresultset.next()) {

					for (int i = 1; i < (voynumColumns); i++) {

						String voyResultsetText = voyresultset.getString(i);

						if (voyResultsetText != null) {
							voyResultsetText = voyResultsetText.trim();
							if (voyResultsetText.length() > 0) {
								if (voynumColumns != i)
									VoySb.append("=" + voyResultsetText + "=,");
								else
									VoySb.append("=" + voyResultsetText + "=");
							} else
								VoySb.append("=" + "" + "=,");
						} else
							VoySb.append("=" + "" + "=,");
					}

					VoySb.setLength(VoySb.length() - 1);
					// System.out.println("Manifest=" +
					// VoySb.toString().substring(1));
					VoySb.append("\n");
					voyString = VoySb.toString();
				}
			}
		} catch (SQLException sqle) {
			// System.out.println("Query Exception =" + sqle);
			//LOGGER.error("Query Exception = ", sqle);
			sqle.printStackTrace();

			throw sqle;
		} finally {
			try {
				if (voyresultset != null && !voyresultset.isClosed()) {
					voyresultset.close();
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Result set closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Result set closing failed", e);
			}
			try {
				if (st != null)
					st.close();
			} catch (NullPointerException e) {
				//LOGGER.error("Statement closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Statement closing failed", e);
			}
			try {
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Database connection closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Database connection closing failed", e);
			}
		}
		return voyString;
	}

	public ArrayList getFpod(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO) throws SQLException {
		ResultSet Fpodresultset = null;
		String FpodQuery = null;
		ArrayList BOlList = new ArrayList();
		Connection connection = null;
		Statement st = null;

		FpodQuery = "select  bol_no  from TS_DPW_EDI_MANIFEST_VIEW_NEW ";

		FpodQuery = FpodQuery + " WHERE  voyage_no='" + objTranshipmentLoadingSummaryDTO.getVoyage() + "' AND NO_OF_INSTALMENT="
				+ objTranshipmentLoadingSummaryDTO.getNoofinstallment() ;

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			FpodQuery = FpodQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "')  group by bol_no ";
		}

		System.out.println("BOL count query=" + FpodQuery);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();

			st = connection.createStatement();

			Fpodresultset = st.executeQuery(FpodQuery);
			while (Fpodresultset.next()) {
				BOlList.add(Fpodresultset.getString(1));
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		} finally {
			try {
				if (Fpodresultset != null && !Fpodresultset.isClosed()) {
					Fpodresultset.close();
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Result set closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Result set closing failed", e);
			}
			try {
				if (st != null)
					st.close();
			} catch (NullPointerException e) {
				//LOGGER.error("Statement closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Statement closing failed", e);
			}
			try {
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Database connection closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Database connection closing failed", e);
			}
		}

		return BOlList;
	}

	public String getBOL(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String BolNo) throws SQLException {
		ResultSet BOLresultset = null;
		String BOLQuery = null;
		ResultSet BOLcountresultset = null;
		String BolCountqry = null;
		int container_count = 0;
		int case_count = 0;
		String FinalBolText = null;
		Connection connection = null;
		ResultSet ContSizeRs = null;
		ResultSet Cont_countresultset = null;
		Statement stmt = null;
		Statement st = null;

		BolCountqry = " select count(*) from TS_DPW_EDI_MANIFEST_VIEW_NEW ";
		BolCountqry = BolCountqry + " WHERE   FPOD = '" + BolNo + "' AND voyage_no= '" + objTranshipmentLoadingSummaryDTO.getVoyage() + "'";

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			BolCountqry = BolCountqry + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') ";
		}

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();

			stmt = connection.createStatement();
			BOLcountresultset = stmt.executeQuery(BolCountqry);
			while (BOLcountresultset.next()) {
				container_count = BOLcountresultset.getInt(1);
				// System.out.println("Container count =" + container_count);
				case_count = container_count * 37;
			}
			// System.out.println("BolCountqry =" + BolCountqry);
		} catch (SQLException ex) {
		}

		String ContCountqry = null;
		String Countcont = "0";
		int contSize = 0;
		ContCountqry = "SELECT COUNT(*) from TS_DPW_EDI_MANIFEST_VIEW_NEW ";
		ContCountqry = ContCountqry + " WHERE pol=(SELECT TRIM(PORT_ISO_CODE) FROM PORT_MASTER WHERE TRIM(PORT_CODE)=TRIM('"
				+ objTranshipmentLoadingSummaryDTO.getPol() + "')) AND FPOD = '" + BolNo + "' AND voyage_no= '"
				+ objTranshipmentLoadingSummaryDTO.getVoyage() + "'";
		// System.out.println("CountcONTAINERqRY = " + ContCountqry);

		String ContSizeQry = "SELECT COUNT(*) from TS_DPW_EDI_MANIFEST_VIEW_NEW ";
		ContSizeQry = ContSizeQry + " WHERE   FPOD = '" + BolNo + "' AND voyage_no= '" + objTranshipmentLoadingSummaryDTO.getVoyage() + "'";

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			ContSizeQry = ContSizeQry + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') ";
		}
		// System.out.println("ContSize = " + ContSizeQry);

		try {
			stmt = dataSource.getConnection().createStatement();
			Cont_countresultset = stmt.executeQuery(ContCountqry);
			while (Cont_countresultset.next()) {
				contSize = Cont_countresultset.getInt(1);
				// System.out.println("Countcont =" + contSize);

			}

			ContSizeRs = stmt.executeQuery(ContSizeQry);
			while (ContSizeRs.next()) {
				Countcont = ContSizeRs.getString(1);
				// System.out.println("Countcont =" + Countcont);

			}

		} catch (SQLException ex) {
			// System.out.println("Container Exception =" + ex);
			//LOGGER.error("Container Exception ", ex);
		}

		BOLQuery = " SELECT 'BOL',BOL_NO,PART_LINE_CODE,VOYAGENTCODE,POL_ORGIN,POL_LOADING,POL,FPOD,DATE_OF_LOADING, "
				+ " MANIFES_REG_NO,TRADE_CODE,TRANSHIP_MODE,BOL_OWNER_NAME,BOL_OWNER_ADD,CARGO_CODE,CONS_CARGO_IND, "
				+ " STORAGE_REQ_CODE,CONT_SER_TYPE,COUNTRY_OF_ORGIN,ORG_CNEE_NAME,ORG_CNEE_ADD,ORG_VESSEL_NAME,ORG_VOY_NO, "
				+ " ORGINAL_BOL_NO,ORG_SHIPPER_NAME,ORG_SHIPPER_ADD,SHIPPER_NAME,SHIPPER_ADD,SHIPPER_COUNTRY_CODE,CNEE_CODE, "
				+ " CNEE_NAME,CNEE_ADD,NOTIFY1CODE,NOTIFY1NAME,NOTIFY1ADD,NOTIFY2CODE,NOTIFY2NAME,NOTIFY2ADD,NOTIFY3CODE,NOTIFY3NAME, "
				+ "  NOTIFY3ADD,MARKS_NUMBERS,COMMODITY_CODE,COMMODITY_DESCRIPTION,PACKAGES,PACKAGE_TYPE,PACKAGE_TYPE_CODE,CONTAINER_NUMBER,"
				+ " CHECKDIGIT_NO,NO_OF_CONTAINERS,NO_OF_TEUS,TOTAL_TARE_WEIGHT,TOTAL_NET_WEIGHT,TOTAL_NET_WEIGHT, "
				+ " CARGO_VOLUME_CUBE,TOTAL_QTY,FRIGHT_TONNE,NO_OF_PALLETS ,SLAC_IND,CARR_COND,REMARKS,''as dpw1 FROM TS_DPW_EDI_MANIFEST_VIEW_NEW ";
		BOLQuery = BOLQuery + " WHERE BOL_NO = '" + BolNo + "' AND voyage_no= '" + objTranshipmentLoadingSummaryDTO.getVoyage()
				+ "' AND NO_OF_INSTALMENT=" + objTranshipmentLoadingSummaryDTO.getNoofinstallment();

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			BOLQuery = BOLQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') limit 1";
		}
		StringBuffer BolText = new StringBuffer();
		try {

			// System.out.println("BOL=" + BOLQuery);
			st = dataSource.getConnection().createStatement();

			try {

				BOLresultset = st.executeQuery(BOLQuery);
				// System.out.println("BOLresultset" + BOLresultset);

				ResultSetMetaData BOlresultSetMetaData = BOLresultset.getMetaData();
				int BolnumColumns = BOlresultSetMetaData.getColumnCount();
				if (BOLresultset != null) {

					if (BOLresultset.next()) {

						for (int j = 1; j < BolnumColumns; j++) {
							String BolResultsetText = BOLresultset.getString(j);
							// System.out.println("BolResultsetText=" +
							// BolResultsetText);
							if (BolResultsetText == null) {
								BolText.append("=" + "" + "=,");
							} else {

								if (BolResultsetText != null) {
									BolResultsetText = BolResultsetText.trim();

									if (BolResultsetText.length() > 0) {
										// System.out.println("BOL ResultText" +
										// BolResultsetText);

										if (BolnumColumns != j)
											BolText.append("=" + BolResultsetText + "=,");
										else
											BolText.append("=" + BolResultsetText + "=");
									} else {
										BolText.append("=" + "" + "=");
									}
								} else {
									BolText.append("=" + "" + "=,");
								}
							}
						}
						BolText.setLength(BolText.length() - 1);
						FinalBolText = BolText.toString();
						// FinalText.append(BolString);

						// System.out.println("BOL Tetxt" +
						// FinalBolText.toString());
					}
				}

			} catch (SQLException sqle) {
				// System.out.println("Exception of the BOL Query =" + sqle);

				sqle.printStackTrace();
				throw sqle;
			}
		} catch (SQLException sqle) {
			// System.out.println("Exception of the BOL Query1 =" + sqle);
			//LOGGER.error("Exception of the BOL Query1 = ", sqle);
		} finally {
			try {
				if (BOLresultset != null && !BOLresultset.isClosed()) {
					BOLresultset.close();
				}
				if (BOLcountresultset != null && !BOLcountresultset.isClosed()) {
					BOLcountresultset.close();
				}
				if (ContSizeRs != null && !ContSizeRs.isClosed()) {
					ContSizeRs.close();
				}
				if (Cont_countresultset != null && !Cont_countresultset.isClosed()) {
					Cont_countresultset.close();
				}
					if (connection != null)
						try {
							connection.close();
						} catch (SQLException e) {
							e.printStackTrace();
						}
			} catch (NullPointerException e) {
				//LOGGER.error("Result set closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Result set closing failed", e);
			}
			try {
				if (st != null)
					st.close();
				if (stmt != null)
					st.close();
			} catch (NullPointerException e) {
				//LOGGER.error("Statement closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Statement closing failed", e);
			}
			try {
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Database connection closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Database connection closing failed", e);
			}
		}

		return BolText.toString();
	}

	public String getCON(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String bolNo) throws SQLException {
		ResultSet CONresultset = null;
		String voyQuery = null;
		Connection connection = null;
		String FinalConText = null;
		Statement st = null;
		voyQuery = " SELECT 'CTR' AS CTR ,CONTAINER_NUMBER1,CHECK_DIGIT,TARE_WEIGHT,SEAL_NO,'CON' AS CON, "
				+ " ROW_NUMBER() OVER(ORDER BY CONTAINER_NUMBER1 DESC)SEARIALNO,MARKS_NUMBERS1,CARGO_DESC,NEW_INDICATOR, "
				+ " COMMODITY_CODE1,CONSMENT_PACKAGE,PACKAGE_TYPE1,PACKAGE_TYPE_CODE1,NO_OF_PALLETS1,CONS_WEIGHT_KG, "
				+ " CONS_VOLUME_CUBE,DANG_GOODS_IND,IMO_CLASS_NO,NO_OF_DANG_GOODS,FLASH_POINT,TEMP_UNIT,STORAGE_REQ_CODE1, "
				+ " REFG_REQ,MIN_TEMP_REFG,MAX_TEMP_REG,TEMP_UNIT1,''AS SP1 FROM TS_DPW_EDI_MANIFEST_VIEW_NEW ";
		voyQuery = voyQuery + " WHERE  BOL_NO ='" + bolNo + "' AND voyage_no= '" + objTranshipmentLoadingSummaryDTO.getVoyage()
				+ "'AND NO_OF_INSTALMENT=" + objTranshipmentLoadingSummaryDTO.getNoofinstallment();

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			voyQuery = voyQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') ";
		}

		StringBuffer FinalText = new StringBuffer();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();
			st = connection.createStatement();
			// System.out.println("voyQuery=" + voyQuery);

			CONresultset = st.executeQuery(voyQuery);
			ResultSetMetaData CONresultSetMetaData = CONresultset.getMetaData();

			int CONnumColumns = CONresultSetMetaData.getColumnCount();
			while (CONresultset.next()) {
				for (int j = 1; j < CONnumColumns; j++) {
					String CONResultsetText = CONresultset.getString(j);
					// System.out.println("CONResultsetText =" +
					// CONResultsetText);
					if (j != 5) {
						if (CONResultsetText == null) {
							FinalText.append("=" + "" + "=,");
						}
					}
					if (CONResultsetText != null) {
						CONResultsetText = CONResultsetText.trim();
						if (CONResultsetText.length() > 0) {
							if (CONnumColumns != j) {
								FinalText.append("=" + CONResultsetText + "=,");
							}

							if (j == 5) {
								FinalText.setLength(FinalText.length() - 1);
								// FinalText.append("=" + CONResultsetText +
								// "=");
								FinalText.append("\n");
							}

						} else {
							if (j == 5) {
								FinalText.setLength(FinalText.length() - 1);
								FinalText.append("\n");
							}
							FinalText.append("=" + "" + "=");
						}

					} else {
						if (j == 5) {
							FinalText.append("=" + "" + "=,");
							FinalText.setLength(FinalText.length() - 1);
						}

					}

				}
				FinalText.setLength(FinalText.length() - 1);
				FinalText.append("\n");
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		} finally {
			try {
				if (CONresultset != null && !CONresultset.isClosed()) {
					CONresultset.close();
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Result set closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Result set closing failed", e);
			}
			try {
				if (st != null)
					st.close();
			} catch (NullPointerException e) {
				//LOGGER.error("Statement closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Statement closing failed", e);
			}
			try {
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Database connection closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Database connection closing failed", e);
			}
		}

		return FinalText.toString();
	}

	public int getCONCount(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO) throws SQLException {
		Statement st = null;
		int contCount = 0;
		ResultSet Contresultset = null;
		String ContQuery = null;
		Connection connection = null;
		ContQuery = "select  Count(*)  from TS_DPW_EDI_MANIFEST_VIEW_NEW ";

		ContQuery = ContQuery + " WHERE  voyage_no= '" + objTranshipmentLoadingSummaryDTO.getVoyage() + "' AND NO_OF_INSTALMENT = "
				+ objTranshipmentLoadingSummaryDTO.getNoofinstallment();
		// pol=(SELECT TRIM(PORT_ISO_CODE) FROM PORT_MASTER WHERE
		// TRIM(PORT_CODE)=TRIM('"+ objTranshipmentLoadingSummaryDTO.getPol() +
		// "'))
		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			ContQuery = ContQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') ";
		}
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();
			st = connection.createStatement();
			// System.out.println("Container Count =" + ContQuery);

			Contresultset = st.executeQuery(ContQuery);
			while (Contresultset.next()) {
				contCount = Contresultset.getInt(1);
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		} finally {
			try {
				if (Contresultset != null && !Contresultset.isClosed()) {
					Contresultset.close();
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Result set closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Result set closing failed", e);
			}
			try {
				if (st != null)
					st.close();
			} catch (NullPointerException e) {
				//LOGGER.error("Statement closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Statement closing failed", e);
			}
			try {
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (NullPointerException e) {
				//LOGGER.error("Database connection closing failed", e);
			} catch (SQLException e) {
				//LOGGER.error("Database connection closing failed", e);
			}
		}

		return contCount;
	}

	public String createtextfile(String text1, String path) throws IOException {
		Random r = new Random();
		String number = String.valueOf(r.nextInt()).substring(1, 3);
		String l_str_file_out = path + "/" + "Transhipmentreport.txt";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			fileOut = new FileOutputStream(l_str_file_out);
			fileOut.write(text1.getBytes());
			fileOut.close();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return "Transhipmentreport.txt";
	}

	@Override
	public String getDischargeTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path) {
		String dischargenumber = null;
		try {
			StringBuffer DischargeText = new StringBuffer("");
			ArrayList DischargeList = new ArrayList();
			DischargeList = getDischargelist(objTranshipmentLoadingSummaryDTO);
			StringBuilder DischargeSb = new StringBuilder();
			for (int i = 0; i < DischargeList.size(); i++) {
				DischargeSb.append(DischargeList.get(i));
				DischargeSb.append("\n");
				break;
			}
			String DischargeFnlTxt = DischargeSb.toString();
			// DischargeFnlTxt = DischargeFnlTxt.replace('=', '"');
			System.out.println("DischargeFnlTxt=" + DischargeFnlTxt);

			dischargenumber = createtextfile1(DischargeFnlTxt, path);

		} catch (Exception ex) {
			System.out.println("Exception of the discharge list =" + ex);
			ex.printStackTrace();
		}
		return dischargenumber;
	}

	public ArrayList getDischargelist(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO) throws SQLException {
		ResultSet Dischargeresultset = null;
		String DisChargeQuery = null;
		ArrayList finialDischargelist = new ArrayList();
		Connection connection = null;

		DisChargeQuery = "select *  from TS_EDI_DISCHARGE_LIST";
		System.out.println("********************* " + objTranshipmentLoadingSummaryDTO.getPol());
		DisChargeQuery = DisChargeQuery + " WHERE  voyage_no='" + objTranshipmentLoadingSummaryDTO.getVoyage() + "'";

		if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
			DisChargeQuery = DisChargeQuery + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "') ";
		}
		System.out.println("Discharge  query List=" + DisChargeQuery);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();
			Statement st = connection.createStatement();

			Dischargeresultset = st.executeQuery(DisChargeQuery);
			ResultSetMetaData resultSetMetaData = Dischargeresultset.getMetaData();
			int voynumColumns = resultSetMetaData.getColumnCount();
			System.out.println("voynumColumns" + voynumColumns);
			StringBuilder Dischargelist = new StringBuilder();
			while (Dischargeresultset.next()) {

				for (int i = 1; i < (voynumColumns); i++) {
					String DischargeText = Dischargeresultset.getString(i);
					System.out.println("DischargeText=" + DischargeText);
					if (DischargeText != null)
						Dischargelist.append(DischargeText + ",");
					else
						Dischargelist.append("" + "" + ",");
					System.out.println("Dischargelist =" + Dischargelist.toString());
				}
				Dischargelist.setLength(Dischargelist.length() - 1);
				Dischargelist.append("\n");
				finialDischargelist.add(Dischargelist);
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return finialDischargelist;

	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	public String createtextfile1(String text1, String path) throws IOException {
		Random r = new Random();
		String number = String.valueOf(r.nextInt()).substring(1, 3);
		String l_str_file_out = path + "/" + "Transhipmentdischargereport.txt";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			fileOut = new FileOutputStream(l_str_file_out);
			fileOut.write(text1.getBytes());
			fileOut.close();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return "Transhipmentdischargereport.txt";
	}

	@Override
	public String exportCSV(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, FileWriter writer) {
		try {

			String query = TransshipmentLoadingSummaryQueryUtil.exportcsv;
			query = query + " WHERE  voyage_no='" + objTranshipmentLoadingSummaryDTO.getVoyage() + "'";

			if (!"".equalsIgnoreCase(checkNullString(objTranshipmentLoadingSummaryDTO.getPol()))) {
				query = query + " and pol=TRIM('" + objTranshipmentLoadingSummaryDTO.getPol() + "')) ";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				writer.append(checkNullString(String.valueOf(row.get("ROTATION_NO"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("PART_LINE_CODE"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("CONTAINER_NUMBER1"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("CHECK_DIGIT"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("ISOCODE"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("TRANS_TYPE"))));
				writer.append(',');
				writer.append(",");
				writer.append(",");
				writer.append(checkNullString(String.valueOf(row.get("constant"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("POL_ORGIN"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("POL_LOADING"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("POL"))));
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("FPOD"))));
				writer.append(',');
				writer.append(",");
				writer.append(checkNullString(String.valueOf(row.get("Total_Gross_Weight"))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("cons_cargo_ind"))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(checkNullString(String.valueOf(row.get("rotation_no"))));
				writer.append(',');
				writer.append('\n');

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
